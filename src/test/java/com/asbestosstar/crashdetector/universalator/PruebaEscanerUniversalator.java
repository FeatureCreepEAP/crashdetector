package com.asbestosstar.crashdetector.universalator;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.Collections;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

class PruebaEscanerUniversalator {

	private static final int MEBIBYTE = 1024 * 1024;
	private static final String ENTORNO_CLIENTE = "{\"environment\":\"client\"}";
	private static final String ENTORNO_QUILT_CLIENTE = "{\"minecraft\":{\"environment\":\"client\"}}";

	@TempDir
	Path carpeta;

	private final EscanerUniversalator escaner = new EscanerUniversalator();

	@Test
	void reconoceNombresCompletosOPrefijosDelimitados() throws IOException {
		for (String nombre : Arrays.asList("EMI.jar", "JEI-1.20.1-forge.jar", "Sodium_Fabric.jar",
				"iris.1.7.jar", "Xaeros_Minimap_24.2.0_Forge.jar", "RoughlyEnoughItems-12.0.jar")) {
			ResultadoEscaneoUniversalator resultado = escaner.analizarMod(crearJar(nombre));
			assertNotNull(resultado, nombre);
			assertEquals(Collections.singleton(ResultadoEscaneoUniversalator.RAZON_HEURISTICA_NOMBRE),
					resultado.getRazones(), nombre);
			assertEquals(25, resultado.getConfianza(), nombre);
		}
	}

	@Test
	void ignoraCoincidenciasParcialesOInternasEnElNombre() throws IOException {
		for (String nombre : Arrays.asList("chemistry.jar", "reimagined.jar", "jeintegration.jar",
				"sodiumextras.jar", "mimod-sodium-compat.jar", "neatly.jar")) {
			assertNull(escaner.analizarMod(crearJar(nombre)), nombre);
		}
	}

	@Test
	void reconoceEntornosDeclaradosEnFabricYQuiltSinDuplicarConfianza() throws IOException {
		for (Path archivo : Arrays.asList(crearJar("fabric.jar", "fabric.mod.json", ENTORNO_CLIENTE),
				crearJar("quilt.jar", "quilt.mod.json", ENTORNO_QUILT_CLIENTE),
				crearJar("ambos.jar", "fabric.mod.json", ENTORNO_CLIENTE, "quilt.mod.json", ENTORNO_QUILT_CLIENTE))) {
			ResultadoEscaneoUniversalator resultado = escaner.analizarMod(archivo);
			assertNotNull(resultado, archivo.toString());
			assertEquals(Collections.singleton(ResultadoEscaneoUniversalator.RAZON_ENTORNO_CLIENTE),
					resultado.getRazones(), archivo.toString());
			assertEquals(55, resultado.getConfianza(), archivo.toString());
		}
	}

	@Test
	void ignoraReferenciasAlClienteFueraDelCampoOficial() throws IOException {
		assertNull(escaner.analizarMod(crearJar("fabric-ambos.jar", "fabric.mod.json",
				"{\"environment\":\"*\",\"entrypoints\":{\"client\":[\"ejemplo.Cliente\"]},"
						+ "\"depends\":{\"jei\":\"*\"},\"mixins\":[{\"environment\":\"client\"}]}")));
		assertNull(escaner.analizarMod(crearJar("quilt-ambos.jar", "quilt.mod.json",
				"{\"environment\":\"client\",\"minecraft\":{\"environment\":\"*\"},"
						+ "\"quilt_loader\":{\"metadata\":{\"environment\":\"client\"}}}")));
		assertNull(escaner.analizarMod(crearJar("forge.jar", "META-INF/mods.toml",
				"displayTest=\"IGNORE_SERVER_VERSION\"\n[[dependencies.ejemplo]]\nside=\"CLIENT\"")));
	}

	@Test
	void ignoraValoresInvalidosYMetadatosMalFormados() throws IOException {
		for (String contenido : Arrays.asList("{\"environment\":\"client-server\"}",
				"{\"environment\":{\"side\":\"client\"}}", "{\"environment\":[\"client\"]}",
				"{\"environment\":\"client\",", ENTORNO_CLIENTE + " {}")) {
			assertNull(escaner.analizarMod(crearJar("invalido.jar", "fabric.mod.json", contenido)), contenido);
		}
		assertNotNull(escaner.analizarMod(crearJar("alternativo.jar", "fabric.mod.json", "{",
				"quilt.mod.json", ENTORNO_QUILT_CLIENTE)));
	}

	@Test
	void noInterpretaMetadatosQueExcedenElLimite() throws IOException {
		char[] relleno = new char[MEBIBYTE - ENTORNO_CLIENTE.length()];
		Arrays.fill(relleno, ' ');
		String contenido = ENTORNO_CLIENTE + new String(relleno);
		assertNotNull(escaner.analizarMod(crearJar("justo.jar", "fabric.mod.json", contenido)));
		assertNull(escaner.analizarMod(crearJar("demasiado.jar", "fabric.mod.json", contenido + " ")));
	}

	private Path crearJar(String nombre, String... metadatos) throws IOException {
		Path archivo = carpeta.resolve(nombre);
		try (ZipOutputStream salida = new ZipOutputStream(Files.newOutputStream(archivo))) {
			for (int i = 0; i < metadatos.length; i += 2) {
				salida.putNextEntry(new ZipEntry(metadatos[i]));
				salida.write(metadatos[i + 1].getBytes(StandardCharsets.UTF_8));
				salida.closeEntry();
			}
		}
		return archivo;
	}
}
