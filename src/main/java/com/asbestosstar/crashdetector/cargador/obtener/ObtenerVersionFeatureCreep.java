package com.asbestosstar.crashdetector.cargador.obtener;

import com.asbestosstar.crashdetector.Statics;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.FileVisitResult;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.SimpleFileVisitor;
import java.nio.file.attribute.BasicFileAttributes;
import java.io.InputStream;
import java.util.Locale;
import java.util.Properties;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/** Distingue la versión del cargador de la versión del juego y del clasificador. */
public class ObtenerVersionFeatureCreep {
	public static final String ID_CARGADOR = "featurecreep";
	public static final String INDICE = "META-INF/featurecreep/game.list";
	public static final String PROPIEDADES = "META-INF/maven/com.asbestosstar/featurecreep-loader/pom.properties";

	public static class ResultadoFeatureCreep {
		public String versionFeatureCreep;
		public String archivo;
		public String fuente;

		public boolean encontrado() {
			return versionFeatureCreep != null && !versionFeatureCreep.trim().isEmpty();
		}

		@Override
		public String toString() {
			return "ResultadoFeatureCreep{" + "versionFeatureCreep='" + versionFeatureCreep + '\'' + ", archivo='"
					+ archivo + '\'' + ", fuente='" + fuente + '\'' + '}';
		}
	}

	public static ResultadoFeatureCreep detectarDesdeDirectorioActual() throws IOException {
		return detectarDesdeInstancia(Statics.CARPETA_DE_APP.toPath());
	}

	public static ResultadoFeatureCreep detectarDesdeSistema() throws IOException {
		ResultadoFeatureCreep r = detectarDesdeClasspath();
		if (r.encontrado()) {
			return r;
		}

		return detectarDesdeDirectorioActual();
	}

	public static ResultadoFeatureCreep detectarDesdeInstancia(Path carpetaInstancia) throws IOException {
		ResultadoFeatureCreep r;

		r = detectarDesdeClasspath();
		if (r.encontrado()) {
			return r;
		}

		r = detectarDesdeMods(carpetaInstancia);
		if (r.encontrado()) {
			return r;
		}

		r = detectarDesdeLibraries(carpetaInstancia);
		if (r.encontrado()) {
			return r;
		}

		return nuevoVacio("No encontrado");
	}

	public static ResultadoFeatureCreep detectarDesdeClasspath() {
		String cp = System.getProperty("java.class.path", "");
		ResultadoFeatureCreep r = detectarDesdeTexto(cp, "classpath");
		if (r.encontrado()) {
			return r;
		}

		String comando = System.getProperty("sun.java.command", "");
		return detectarDesdeTexto(comando, "sun.java.command");
	}

	public static ResultadoFeatureCreep detectarDesdeMods(Path carpetaInstancia) throws IOException {
		Path mods = carpetaInstancia.resolve("mods");
		return detectarDesdeCarpeta(mods, "mods");
	}

	public static ResultadoFeatureCreep detectarDesdeLibraries(Path carpetaInstancia) throws IOException {
		Path libraries = carpetaInstancia.resolve("libraries");
		return detectarDesdeCarpeta(libraries, "libraries");
	}

	public static ResultadoFeatureCreep detectarDesdeCarpeta(Path carpeta, final String fuente) throws IOException {
		final ResultadoFeatureCreep[] encontrado = new ResultadoFeatureCreep[] { nuevoVacio(fuente) };

		if (!Files.isDirectory(carpeta)) {
			return encontrado[0];
		}

		Files.walkFileTree(carpeta, new SimpleFileVisitor<Path>() {
			@Override
			public FileVisitResult visitFile(Path archivo, BasicFileAttributes attrs) {
				String texto = archivo.getFileName().toString();

				ResultadoFeatureCreep r = detectarDesdeTexto(texto, fuente);
				if (texto.toLowerCase(Locale.ROOT).endsWith(".jar") && (r.encontrado() || "mods".equals(fuente))) {
					try {
						r = detectarDesdeArchivoSiExiste(archivo, fuente);
					} catch (IOException ignorada) {
						// Un archivo dañado no impide revisar los demás.
					}
				}
				if (r.encontrado()) {
					encontrado[0] = r;
					return FileVisitResult.TERMINATE;
				}

				return FileVisitResult.CONTINUE;
			}
		});

		return encontrado[0];
	}

	public static ResultadoFeatureCreep detectarDesdeArchivoSiExiste(Path archivo, String fuente) throws IOException {
		if (!Files.isRegularFile(archivo)) {
			return nuevoVacio(fuente);
		}

		String nombre = archivo.getFileName().toString();
		if (!nombre.toLowerCase(Locale.ROOT).endsWith(".jar")) {
			return detectarDesdeTexto(leerArchivo(archivo), fuente);
		}
		try (ZipFile paquete = new ZipFile(archivo.toFile())) {
			for (String ruta : new String[] { INDICE, PROPIEDADES }) {
				ZipEntry entrada = paquete.getEntry(ruta);
				if (entrada != null && entrada.getSize() <= 65536) {
					try (InputStream datos = paquete.getInputStream(entrada)) {
						String version = versionDeMetadatos(ruta, datos);
						if (!version.isEmpty()) {
							return resultado(nombre, version, fuente);
						}
					}
				}
			}
		}
		return detectarDesdeTexto(nombre, fuente);
	}

	/** El índice del puente enumera los JAR del juego, no el instalador vanilla.bin. */
	public static String versionDeMetadatos(String ruta, InputStream datos) throws IOException {
		if (INDICE.equals(ruta)) {
			BufferedReader lector = new BufferedReader(new java.io.InputStreamReader(datos, StandardCharsets.UTF_8));
			String linea;
			while ((linea = lector.readLine()) != null) {
				ResultadoFeatureCreep r = detectarDesdeTexto(linea, ruta);
				if (r.encontrado()) {
					return r.versionFeatureCreep;
				}
			}
		} else if (PROPIEDADES.equals(ruta)) {
			Properties propiedades = new Properties();
			try {
				propiedades.load(datos);
				return propiedades.getProperty("version", "").trim();
			} catch (IllegalArgumentException ignorada) {
				// Secuencia de escape inválida.
			}
		}
		return "";
	}

	/** Prioriza el cargador explícito frente a los módulos y el nombre FPM. */
	public static ResultadoFeatureCreep detectarDesdeTexto(String texto, String fuente) {
		ResultadoFeatureCreep mejor = nuevoVacio(fuente);
		if (texto == null) return mejor;
		int inicio = 0;
		for (int i = 0; i <= texto.length(); i++) {
			if (i < texto.length() && !Character.isWhitespace(texto.charAt(i))
					&& "/\\;:\"'!=,[]".indexOf(texto.charAt(i)) < 0) continue;
			String nombre = texto.substring(inicio, i);
			inicio = i + 1;
			String clave = nombre.toLowerCase(Locale.ROOT);
			if (!clave.startsWith("featurecreep") || !clave.endsWith(".jar")) continue;
			int fin = nombre.length() - 4;
			int desde;
			boolean cargador = clave.startsWith("featurecreep-loader-");
			if (cargador || clave.startsWith("featurecreep-bootstrap-")) {
				desde = clave.indexOf('-', 13) + 1;
			} else if (clave.startsWith("featurecreep-") && clave.endsWith(".fpm.jar")) {
				desde = "featurecreep-".length();
				fin = clave.indexOf('-', desde);
			} else if (clave.startsWith("featurecreepmc-") || clave.startsWith("featurecreepdz-")
					|| clave.startsWith("featurecreeptc-") || clave.startsWith("featurecreepnxopen-")
					|| clave.startsWith("featurecreepl2dcubism-")) {
				for (String sufijo : new String[] { "-forge", "-neoforge", "-jar-with-dependencies" }) {
					if (clave.endsWith(sufijo + ".jar")) fin -= sufijo.length();
				}
				desde = clave.lastIndexOf('-', fin - 1) + 1;
				if (desde <= clave.indexOf('-') + 1) continue;
			} else continue;
			if (desde >= fin || !Character.isDigit(nombre.charAt(desde))) continue;
			if (cargador) return resultado(nombre, nombre.substring(desde, fin), fuente);
			if (!mejor.encontrado()) mejor = resultado(nombre, nombre.substring(desde, fin), fuente);
		}
		return mejor;
	}

	private static ResultadoFeatureCreep resultado(String nombre, String version, String fuente) {
		ResultadoFeatureCreep r = nuevoVacio(fuente);
		r.archivo = nombre;
		r.versionFeatureCreep = version;
		return r;
	}

	private static ResultadoFeatureCreep nuevoVacio(String fuente) {
		ResultadoFeatureCreep r = new ResultadoFeatureCreep();
		r.fuente = fuente;
		return r;
	}

	private static String leerArchivo(Path archivo) throws IOException {
		StringBuilder sb = new StringBuilder();

		try (BufferedReader br = Files.newBufferedReader(archivo, StandardCharsets.UTF_8)) {
			String linea;
			while ((linea = br.readLine()) != null) {
				sb.append(linea).append('\n');
			}
		}

		return sb.toString();
	}

	public static void main(String[] args) throws Exception {
		Path carpeta = args.length > 0 ? java.nio.file.Paths.get(args[0]) : Statics.CARPETA_DE_APP.toPath();
		ResultadoFeatureCreep r = detectarDesdeInstancia(carpeta);

		System.out.println("FeatureCreep: " + r.versionFeatureCreep);
		System.out.println("Archivo: " + r.archivo);
		System.out.println("Fuente: " + r.fuente);
	}
}