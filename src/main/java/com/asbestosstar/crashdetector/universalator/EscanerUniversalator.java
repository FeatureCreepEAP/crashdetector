package com.asbestosstar.crashdetector.universalator;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.StringReader;
import java.nio.charset.StandardCharsets;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

import com.asbestosstar.crashdetector.Statics;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;

/** Escáner orientativo de mods que parecen ser solamente del cliente. */
public class EscanerUniversalator {

	private static final int LIMITE_METADATOS = 1024 * 1024;
	private static final String[] HEURISTICAS_NOMBRE = { "modmenu", "embeddiumplus", "oculus", "sodium", "iris",
			"journeymap", "xaeros_minimap", "xaeros_worldmap", "xaerosminimap", "xaerosworldmap", "inventoryhud",
			"appleskin", "neat", "controlling", "shulkerboxtooltip", "entityculling", "reeses_sodium_options",
			"lambdynamiclights", "fancymenu", "drippyloading", "notenoughanimations", "roughlyenoughitems",
			"justenoughitems", "emi", "rei", "jei" };

	public List<ResultadoEscaneoUniversalator> escanear() throws IOException {
		return escanear(Statics.carpetas_de_mods);
	}

	List<ResultadoEscaneoUniversalator> escanear(Iterable<Path> carpetas) throws IOException {
		List<ResultadoEscaneoUniversalator> resultados = new ArrayList<>();
		Set<Path> visitados = new HashSet<>();
		if (carpetas == null) {
			return resultados;
		}
		for (Path carpeta : carpetas) {
			if (carpeta == null || !Files.isDirectory(carpeta) || !visitados.add(carpeta.toRealPath())) {
				continue;
			}
			try (DirectoryStream<Path> archivos = Files.newDirectoryStream(carpeta)) {
				for (Path archivo : archivos) {
					String nombre = archivo.getFileName().toString().toLowerCase(Locale.ROOT);
					if (!nombre.endsWith(".jar") || !Files.isRegularFile(archivo, LinkOption.NOFOLLOW_LINKS)) {
						continue;
					}
					ResultadoEscaneoUniversalator resultado = analizarMod(archivo.toAbsolutePath().normalize());
					if (resultado != null) {
						resultados.add(resultado);
					}
				}
			}
		}

		Collections.sort(resultados);
		return resultados;
	}

	ResultadoEscaneoUniversalator analizarMod(Path archivo) {
		String nombre = archivo.getFileName().toString();
		ResultadoEscaneoUniversalator resultado = new ResultadoEscaneoUniversalator(archivo, nombre);
		String nombreBase = nombre.substring(0, nombre.length() - ".jar".length()).toLowerCase(Locale.ROOT);

		for (String patron : HEURISTICAS_NOMBRE) {
			if (coincideNombre(nombreBase, patron)) {
				resultado.agregarRazon(ResultadoEscaneoUniversalator.RAZON_HEURISTICA_NOMBRE);
				resultado.incrementarConfianza(25);
				break;
			}
		}

		try (ZipFile jar = new ZipFile(archivo.toFile())) {
			boolean fabricCliente = declaraCliente(jar, "fabric.mod.json", false);
			boolean quiltCliente = declaraCliente(jar, "quilt.mod.json", true);
			if (fabricCliente || quiltCliente) {
				resultado.agregarRazon(ResultadoEscaneoUniversalator.RAZON_ENTORNO_CLIENTE);
				resultado.incrementarConfianza(55);
			}
		} catch (IOException e) {
			// No sugerir el traslado de un archivo que no se pudo abrir como JAR.
			return null;
		}

		return resultado.tieneRazones() ? resultado : null;
	}

	private boolean coincideNombre(String nombre, String patron) {
		if (!nombre.startsWith(patron)) {
			return false;
		}
		if (nombre.length() == patron.length()) {
			return true;
		}
		char separador = nombre.charAt(patron.length());
		return separador == '-' || separador == '_' || separador == '.';
	}

	private boolean declaraCliente(ZipFile jar, String nombreEntrada, boolean quilt) {
		ZipEntry entrada = jar.getEntry(nombreEntrada);
		if (entrada == null || entrada.isDirectory() || entrada.getSize() > LIMITE_METADATOS) {
			return false;
		}
		try {
			String contenido = leerEntrada(jar, entrada);
			if (contenido == null) {
				return false;
			}
			try (JsonReader lector = new JsonReader(new StringReader(contenido))) {
				if (lector.peek() != JsonToken.BEGIN_OBJECT) {
					return false;
				}
				boolean cliente = leerEntorno(lector, quilt);
				return lector.peek() == JsonToken.END_DOCUMENT && cliente;
			}
		} catch (IOException | IllegalStateException e) {
			// Los metadatos ilegibles o mal formados no aportan indicios.
			return false;
		}
	}

	private boolean leerEntorno(JsonReader lector, boolean quilt) throws IOException {
		boolean cliente = false;
		lector.beginObject();
		while (lector.hasNext()) {
			String campo = lector.nextName();
			if (quilt && "minecraft".equals(campo)) {
				if (lector.peek() == JsonToken.BEGIN_OBJECT) {
					cliente = leerEntorno(lector, false);
				} else {
					lector.skipValue();
					cliente = false;
				}
			} else if (!quilt && "environment".equals(campo)) {
				if (lector.peek() == JsonToken.STRING) {
					cliente = "client".equals(lector.nextString());
				} else {
					lector.skipValue();
					cliente = false;
				}
			} else {
				lector.skipValue();
			}
		}
		lector.endObject();
		return cliente;
	}

	private String leerEntrada(ZipFile jar, ZipEntry entrada) throws IOException {
		try (InputStream flujo = jar.getInputStream(entrada)) {
			ByteArrayOutputStream salida = new ByteArrayOutputStream();
			byte[] bloque = new byte[4096];
			while (salida.size() < LIMITE_METADATOS) {
				int leidos = flujo.read(bloque, 0, Math.min(bloque.length, LIMITE_METADATOS - salida.size()));
				if (leidos < 0) {
					return new String(salida.toByteArray(), StandardCharsets.UTF_8);
				}
				salida.write(bloque, 0, leidos);
			}
			return flujo.read() == -1 ? new String(salida.toByteArray(), StandardCharsets.UTF_8) : null;
		}
	}
}
