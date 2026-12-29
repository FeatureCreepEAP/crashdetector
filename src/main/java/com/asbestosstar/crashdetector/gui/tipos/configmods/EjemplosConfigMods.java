package com.asbestosstar.crashdetector.gui.tipos.configmods;

import java.nio.charset.StandardCharsets;

import com.asbestosstar.crashdetector.config.nbt.Nbt;

/** Ejemplos editables en memoria; las extensiones equivalentes comparten formato. */
enum EjemplosConfigMods {
	JSON("json", "JSON", "{\n"
			+ "  \"nombre\": \"Aventura en la montaña\",\n"
			+ "  \"interfaz\": {\n"
			+ "    \"mostrar_consejos\": true,\n"
			+ "    \"escala\": 1.25,\n"
			+ "    \"idioma\": \"español\"\n"
			+ "  },\n"
			+ "  \"mundo\": {\n"
			+ "    \"distancia_de_renderizado\": 12,\n"
			+ "    \"semilla\": 1234567890123,\n"
			+ "    \"biomas_favoritos\": [\"bosque\", \"montaña\", \"llanura\"],\n"
			+ "    \"puntos_de_interes\": [\n"
			+ "      {\"nombre\": \"Refugio\", \"coordenadas\": [120, 72, -40]},\n"
			+ "      {\"nombre\": \"Río\", \"coordenadas\": [85, 63, -12]}\n"
			+ "    ]\n"
			+ "  }\n"
			+ "}\n"),
	JSONC("jsonc", "JSONC", "{\n  // Ajustes de la interfaz\n  \"interfaz\": {\"escala\": 1.25, \"mostrar_consejos\": true},\n"
			+ "  \"biomas\": [\"bosque\", \"montaña\"]\n}"),
	JSON5("json5", "JSON5", "{\n  // Claves sin comillas y comas finales\n"
			+ "  interfaz: {idioma: 'español', escala: 1.25,},\n  biomas: ['bosque', 'montaña',],\n}"),
	YAML("yaml", "YAML (.yaml, .yml)", "interfaz:\n  mostrar_consejos: true\n  escala: 1.25\n"
			+ "mundo:\n  biomas:\n    - bosque\n    - montaña\n  refugio:\n    altura: 72\n"),
	TOML("toml", "TOML", "[interfaz]\nmostrar_consejos = true\nescala = 1.25\n\n"
			+ "[mundo]\nbiomas = [\"bosque\", \"montaña\"]\n\n[mundo.refugio]\naltura = 72\n"),
	INI("ini", "INI (.ini, .cfg)", "[Interfaz]\nidioma=español\nescala=1.25\n\n"
			+ "[Mundo]\nbioma=montaña\naltura_del_refugio=72\n"),
	HOCON("hocon", "HOCON (.hocon, .conf)", "interfaz {\n  mostrar_consejos = true\n  escala = 1.25\n}\n"
			+ "mundo.biomas = [\"bosque\", \"montaña\"]\nmundo.refugio.altura = 72\n"),
	DMR("dmr", "DMR", "{\"interfaz\" => {\"escala\" => 1.25, \"mostrar_consejos\" => true}, "
			+ "\"biomas\" => [\"bosque\", \"montaña\"]}"),
	XML("xml", "XML", "<configuracion>\n  <interfaz idioma=\"español\"><escala>1.25</escala></interfaz>\n"
			+ "  <refugio altura=\"72\">Refugio de montaña</refugio>\n</configuracion>"),
	PROPIEDADES("properties", ".properties", "# Ajustes de la aventura\ninterfaz.idioma=español\n"
			+ "interfaz.escala=1.25\nmundo.bioma=montaña\nmundo.altura_del_refugio=72\n"),
	NBT("nbt", "NBT (.nbt, .dat)", "{mundo:{nombre:\"Refugio de montaña\",altura:72s,visitas:1234567890123L},"
			+ "biomas:[\"bosque\",\"montaña\"],coordenadas:[I;120,72,-40]}"),
	SNBT("snbt", "SNBT", "{interfaz:{mostrar_consejos:1b,escala:1.25f},"
			+ "biomas:[\"bosque\",\"montaña\"],coordenadas:[I;120,72,-40]}");

	final String extension;
	private final String formato;
	private final String contenido;

	EjemplosConfigMods(String extension, String formato, String contenido) {
		this.extension = extension;
		this.formato = formato;
		this.contenido = contenido;
	}

	byte[] datos() {
		if (this == NBT) {
			return Nbt.escribirBytes(Nbt.leerSnbt(contenido));
		}
		return contenido.getBytes(StandardCharsets.UTF_8);
	}

	@Override
	public String toString() {
		return formato;
	}
}
