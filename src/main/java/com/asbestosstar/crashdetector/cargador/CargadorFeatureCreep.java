package com.asbestosstar.crashdetector.cargador;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Properties;

import com.asbestosstar.crashdetector.buscar.ArchivoDeMod;

/**
 * Cargador de FeatureCreep.
 *
 * Soporta: - Loader clasico de FeatureCreep - FlatLoader de FeatureCreep -
 * Metadata de FeatureCreep 12 module.xml - Metadata de JBoss modules.xml
 * (legado) - Metadata de HOI4 .mod - Metadata de FlatMods en fcflat.properties
 */
public class CargadorFeatureCreep implements Cargador {

	private static final String[] RECURSOS = {
			"featurecreep/loader/FCLoaderBasic.class", "featurecreep/loader/flat/FCLoaderFlat.class",
			"asbestosstar/bootstrap/FeatureCreepMain.class", "asbestosstar/fc/bridge/Payload.class",
			"fc/bridge/Payload.class" };

	@Override
	public boolean modEsDeCargador(ArchivoDeMod mod) {
		if (mod instanceof com.asbestosstar.crashdetector.buscar.ModPKZip
				&& ((com.asbestosstar.crashdetector.buscar.ModPKZip) mod).declaraFeatureCreep()) return true;
		for (String archivo : mod.archivos()) {
			if (archivo.equals("fcflat.properties") || LectorModuleXmlFC12.esRutaDescriptor(archivo)
					|| archivo.endsWith("modules.xml") || archivo.endsWith(".mod")
					|| archivo.equals("META-INF/featurecreep/game.list")) return true;
		}
		for (String recurso : RECURSOS) {
			if (mod.archivos().contains(recurso)) return true;
		}
		return false;
	}

	/** Comprueba las dos capas sin inicializar clases del juego ni del puente. */
	public static boolean estaPresente() {
		for (ClassLoader cargador : new ClassLoader[] { CargadorFeatureCreep.class.getClassLoader(),
				Thread.currentThread().getContextClassLoader() }) {
			if (cargador == null) continue;
			for (String recurso : RECURSOS) {
				if (cargador.getResource(recurso) != null) return true;
			}
		}
		return false;
	}

	@Override
	public boolean cargadorEsActivado() {
		return estaPresente();
	}

	@Override
	public String id() {
		return "featurecreep";
	}

	/**
	 * Nombres de un descriptor module.xml de FeatureCreep 12: el identificador
	 * FeatureCreep y, si difiere, el nombre del modulo JBoss. Si el XML no se puede
	 * interpretar, usa el parser heredado.
	 */
	public static List<String> parsearNombresDescriptorFC12(byte[] contenido) throws IOException {
		Optional<LectorModuleXmlFC12.Descriptor> descriptor = LectorModuleXmlFC12.leer(contenido);
		if (!descriptor.isPresent()) {
			return parsearNombreModuloJBoss(contenido);
		}
		List<String> nombres = new ArrayList<>();
		nombres.add(descriptor.get().getIdMod());
		if (!descriptor.get().getNombre().equals(descriptor.get().getIdMod())) {
			nombres.add(descriptor.get().getNombre());
		}
		return nombres;
	}

	/**
	 * Version de un descriptor module.xml de FeatureCreep 12. Si el XML no se puede
	 * interpretar, usa el parser heredado.
	 */
	public static String parsearVersionDescriptorFC12(byte[] contenido) throws IOException {
		Optional<LectorModuleXmlFC12.Descriptor> descriptor = LectorModuleXmlFC12.leer(contenido);
		if (!descriptor.isPresent()) {
			return parsearVersionModuloJBoss(contenido);
		}
		return descriptor.get().getVersion();
	}

	/**
	 * Extrae el nombre del modulo de un archivo modules.xml de JBoss.
	 */
	public static List<String> parsearNombreModuloJBoss(byte[] contenido) throws IOException {
		String xml = new String(contenido, StandardCharsets.UTF_8);
		String clave = "name=\"";
		int pos = xml.indexOf(clave);
		if (pos < 0)
			return java.util.Collections.emptyList();
		int inicio = pos + clave.length();
		int fin = xml.indexOf("\"", inicio);
		if (fin < 0)
			return java.util.Collections.emptyList();
		String nombre = xml.substring(inicio, fin).trim();
		if (nombre.isEmpty())
			return java.util.Collections.emptyList();
		return java.util.Collections.singletonList(nombre);
	}

	/**
	 * Extrae el nombre del mod de un archivo HOI4 con extension .mod.
	 * https://hoi4.paradoxwikis.com/Mod_structure
	 */
	public static List<String> parsearNombreModHOI4(byte[] contenido) throws IOException {
		String texto = new String(contenido, StandardCharsets.UTF_8);
		String clave = "name=\"";
		int pos = texto.indexOf(clave);
		if (pos < 0)
			return java.util.Collections.emptyList();
		int inicio = pos + clave.length();
		int fin = texto.indexOf("\"", inicio);
		if (fin < 0)
			return java.util.Collections.emptyList();
		String nombre = texto.substring(inicio, fin).trim();
		if (nombre.isEmpty())
			return java.util.Collections.emptyList();
		return java.util.Collections.singletonList(nombre);
	}

	/**
	 * Extrae la version (slot) de un archivo modules.xml de JBoss. Devuelve cadena
	 * vacia si no existe.
	 */
	public static String parsearVersionModuloJBoss(byte[] contenido) throws IOException {

		String xml = new String(contenido, StandardCharsets.UTF_8);

		String clave = "slot=\"";
		int pos = xml.indexOf(clave);

		if (pos < 0)
			return "";

		int inicio = pos + clave.length();
		int fin = xml.indexOf("\"", inicio);

		if (fin < 0)
			return "";

		String version = xml.substring(inicio, fin).trim();

		return version.isEmpty() ? "" : version;
	}

	/**
	 * Extrae la version de un archivo HOI4 (.mod). Devuelve cadena vacia si no
	 * existe.
	 */
	public static String parsearVersionModHOI4(byte[] contenido) throws IOException {

		String texto = new String(contenido, StandardCharsets.UTF_8);

		String clave = "version=\"";
		int pos = texto.indexOf(clave);

		if (pos < 0)
			return "";

		int inicio = pos + clave.length();
		int fin = texto.indexOf("\"", inicio);

		if (fin < 0)
			return "";

		String version = texto.substring(inicio, fin).trim();

		return version.isEmpty() ? "" : version;
	}

	/**
	 * Extrae el modid de un archivo fcflat.properties.
	 *
	 * Segun FlatModMetadata, la clave usada es "modid".
	 */
	public static List<String> parsearIdModFlat(byte[] contenido) throws IOException {

		Properties props = new Properties();

		try (java.io.ByteArrayInputStream in = new java.io.ByteArrayInputStream(contenido)) {
			props.load(in);
		}

		String modid = props.getProperty("FeatureCreep-Mod-Id", props.getProperty("modid", "")).trim();

		if (modid.isEmpty()) {
			return java.util.Collections.emptyList();
		}

		List<String> salida = new ArrayList<>();
		salida.add(modid);
		return salida;
	}

	/**
	 * Extrae la version de un archivo fcflat.properties.
	 *
	 * FlatModMetadata no expone campo de version, asi que por compatibilidad se
	 * devuelve vacio cuando no exista una clave util.
	 */
	public static String parsearVersionModFlat(byte[] contenido) throws IOException {

		Properties props = new Properties();

		try (java.io.ByteArrayInputStream in = new java.io.ByteArrayInputStream(contenido)) {
			props.load(in);
		}

		// Por si en el futuro algun flat mod la incluye
		String version = props.getProperty("version", "").trim();

		return version;
	}

	/**
	 * Alias mas descriptivo por si quieres mantener separado el nombre "FlatMod".
	 */
	public static List<String> parsearIdFlatMod(byte[] contenido) throws IOException {
		return parsearIdModFlat(contenido);
	}

	/**
	 * Alias mas descriptivo por si quieres mantener separado el nombre "FlatMod".
	 */
	public static String parsearVersionFlatMod(byte[] contenido) throws IOException {
		return parsearVersionModFlat(contenido);
	}

	@Override
	public boolean suporteModsDeCarpetas() {
		return true;
	}

}