package com.asbestosstar.crashdetector.config.yaml;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import com.asbestosstar.crashdetector.pruebas.ProbadoPor;

/**
 * Motor YAML en Java puro, sin dependencias externas y compatible con Java 8.
 * Se usa como ultima opcion cuando no esta SnakeYAML. Soporta un subconjunto
 * de YAML: mapas y listas en bloque, escalares, cadenas entre comillas, listas
 * y mapas en linea ({@code [a, b]} y {@code {a: 1}}), comentarios, bloques
 * literales ({@code |}) y plegados ({@code >}). No soporta anclas, alias,
 * etiquetas ni multiples documentos.
 */
@ProbadoPor(valor = { "com.asbestosstar.crashdetector.pruebas.PruebaYamlPuro" })
public class YamlPuro implements Yaml.Motor {

	@Override
	public String nombre() {
		return "yaml-puro";
	}

	@Override
	public Yaml.Nodo leer(String texto) {
		Object obj;
		try {
			obj = new LectorYaml(texto == null ? "" : texto).leerDocumento();
		} catch (IllegalArgumentException e) {
			throw new IllegalStateException("No se pudo leer YAML", e);
		}
		if (obj == null)
			obj = new LinkedHashMap<String, Object>();
		return new Yaml.Nodo(obj, this);
	}

	@Override
	public Yaml.Nodo crearObjeto() {
		return new Yaml.Nodo(new LinkedHashMap<String, Object>(), this);
	}

	@Override
	public Yaml.Nodo crearArreglo() {
		return new Yaml.Nodo(new ArrayList<Object>(), this);
	}

	@Override
	public String escribir(Yaml.Nodo nodo) {
		return EscritorYaml.escribir(nodo.interno);
	}

	@Override
	public boolean esObjeto(Yaml.Nodo nodo) {
		return nodo.interno instanceof Map;
	}

	@Override
	public boolean esArreglo(Yaml.Nodo nodo) {
		return nodo.interno instanceof List;
	}

	@Override
	public List<String> claves(Yaml.Nodo nodo) {
		List<String> resultado = new ArrayList<String>();
		if (nodo.interno instanceof Map) {
			for (Object clave : ((Map<?, ?>) nodo.interno).keySet()) {
				resultado.add(String.valueOf(clave));
			}
		}
		return resultado;
	}

	@Override
	@SuppressWarnings("unchecked")
	public Yaml.Nodo obtener(Yaml.Nodo actual, String nombre) {
		if (actual.interno == null) {
			actual.interno = new LinkedHashMap<String, Object>();
			actualizarPadre(actual);
		}
		if (!(actual.interno instanceof Map)) {
			throw new IllegalStateException("No es objeto");
		}
		Map<String, Object> mapa = (Map<String, Object>) actual.interno;
		return new Yaml.Nodo(mapa.get(nombre), this, mapa, nombre, null);
	}

	@Override
	public boolean eliminar(Yaml.Nodo actual, String nombre) {
		if (!(actual.interno instanceof Map)) {
			throw new IllegalStateException("No es objeto");
		}
		Map<?, ?> mapa = (Map<?, ?>) actual.interno;
		boolean existia = mapa.containsKey(nombre);
		mapa.remove(nombre);
		return existia;
	}

	@Override
	public Yaml.Nodo poner(Yaml.Nodo actual, Object valor) {
		if (valor instanceof Yaml.Nodo) {
			valor = ((Yaml.Nodo) valor).interno;
		}
		actual.interno = valor;
		actualizarPadre(actual);
		return actual;
	}

	@Override
	@SuppressWarnings("unchecked")
	public Yaml.Nodo agregar(Yaml.Nodo actual, Object valor) {
		if (valor instanceof Yaml.Nodo) {
			valor = ((Yaml.Nodo) valor).interno;
		}
		if (actual.interno == null) {
			actual.interno = new ArrayList<Object>();
			actualizarPadre(actual);
		}
		if (!(actual.interno instanceof List)) {
			throw new IllegalStateException("No es arreglo");
		}
		List<Object> lista = (List<Object>) actual.interno;
		lista.add(valor);
		return new Yaml.Nodo(valor, this, lista, null, lista.size() - 1);
	}

	@Override
	public Yaml.Nodo agregarNodo(Yaml.Nodo actual, Yaml.Nodo valor) {
		return agregar(actual, valor);
	}

	@Override
	public int tamano(Yaml.Nodo nodo) {
		if (nodo.interno instanceof List) {
			return ((List<?>) nodo.interno).size();
		}
		if (nodo.interno instanceof Map) {
			return ((Map<?, ?>) nodo.interno).size();
		}
		return 0;
	}

	@Override
	public Yaml.Nodo en(Yaml.Nodo nodo, int indice) {
		if (!(nodo.interno instanceof List)) {
			throw new IllegalStateException("No es arreglo");
		}
		List<?> lista = (List<?>) nodo.interno;
		return new Yaml.Nodo(lista.get(indice), this, lista, null, indice);
	}

	@Override
	public String comoCadena(Yaml.Nodo nodo) {
		return nodo.interno == null ? null : String.valueOf(nodo.interno);
	}

	@Override
	public int comoEntero(Yaml.Nodo nodo) {
		if (nodo.interno instanceof Number) {
			return ((Number) nodo.interno).intValue();
		}
		return Integer.parseInt(String.valueOf(nodo.interno).trim());
	}

	@Override
	public long comoLargo(Yaml.Nodo nodo) {
		if (nodo.interno instanceof Number) {
			return ((Number) nodo.interno).longValue();
		}
		return Long.parseLong(String.valueOf(nodo.interno).trim());
	}

	@Override
	public boolean comoBooleano(Yaml.Nodo nodo) {
		if (nodo.interno instanceof Boolean) {
			return ((Boolean) nodo.interno).booleanValue();
		}
		return Boolean.parseBoolean(String.valueOf(nodo.interno));
	}

	@Override
	public double comoDouble(Yaml.Nodo nodo) {
		if (nodo.interno instanceof Number) {
			return ((Number) nodo.interno).doubleValue();
		}
		return Double.parseDouble(String.valueOf(nodo.interno).trim());
	}

	@SuppressWarnings("unchecked")
	private void actualizarPadre(Yaml.Nodo nodo) {
		if (nodo.padre instanceof Map && nodo.claveEnPadre != null) {
			((Map<String, Object>) nodo.padre).put(nodo.claveEnPadre, nodo.interno);
		} else if (nodo.padre instanceof List && nodo.indiceEnPadre != null) {
			((List<Object>) nodo.padre).set(nodo.indiceEnPadre.intValue(), nodo.interno);
		}
	}

	/**
	 * Lector YAML por lineas y sangria. Soporta el subconjunto documentado en la clase.
	 */
	static final class LectorYaml {

		static final char B = (char) 92;
		static final char NL = (char) 10;
		static final char Q = (char) 39;

		private final String[] lineas;
		private int pos = 0;

		LectorYaml(String texto) {
			String t = texto.replace("" + (char) 13 + NL, "" + NL).replace((char) 13, NL);
			this.lineas = t.split("" + NL, -1);
		}

		private IllegalArgumentException error(String mensaje, int indice) {
			return new IllegalArgumentException(mensaje + " (linea " + (indice + 1) + ")");
		}

		Object leerDocumento() {
			saltarVacias();
			if (pos < lineas.length && lineas[pos].trim().equals("---")) {
				pos++;
				saltarVacias();
			}
			if (pos >= lineas.length) {
				return new LinkedHashMap<String, Object>();
			}
			Object resultado = leerBloque(sangria(lineas[pos]));
			saltarVacias();
			if (pos < lineas.length) {
				throw error("Contenido inesperado o documento multiple no soportado", pos);
			}
			return resultado;
		}

		private int sangria(String linea) {
			int n = 0;
			while (n < linea.length() && linea.charAt(n) == ' ') {
				n++;
			}
			if (n < linea.length() && linea.charAt(n) == (char) 9) {
				throw error("Tabulacion en la sangria", pos);
			}
			return n;
		}

		private void saltarVacias() {
			while (pos < lineas.length) {
				String t = lineas[pos].trim();
				if (t.isEmpty() || t.charAt(0) == '#') {
					pos++;
				} else {
					break;
				}
			}
		}

		private String contenido(String linea) {
			return quitarComentario(linea.trim());
		}

		/** Quita el comentario final (# precedido de espacio) respetando las comillas. */
		static String quitarComentario(String s) {
			char comilla = 0;
			char ultimo = 0;
			for (int i = 0; i < s.length(); i++) {
				char c = s.charAt(i);
				if (comilla != 0) {
					if (comilla == '"' && c == B) {
						i++;
					} else if (c == comilla) {
						if (comilla == Q && i + 1 < s.length() && s.charAt(i + 1) == Q) {
							i++;
						} else {
							comilla = 0;
							ultimo = c;
						}
					}
					continue;
				}
				if ((c == '"' || c == Q) && (ultimo == 0 || ":-[{,".indexOf(ultimo) >= 0)) {
					comilla = c;
					continue;
				}
				if (c == '#' && (i == 0 || s.charAt(i - 1) == ' ' || s.charAt(i - 1) == (char) 9)) {
					return s.substring(0, i).trim();
				}
				if (c != ' ' && c != (char) 9) {
					ultimo = c;
				}
			}
			return s.trim();
		}

		static String espacios(int n) {
			StringBuilder sb = new StringBuilder();
			for (int i = 0; i < n; i++) {
				sb.append(' ');
			}
			return sb.toString();
		}

		private static void repetir(StringBuilder sb, int n) {
			for (int i = 0; i < n; i++) {
				sb.append(NL);
			}
		}

		private static void saltarEspacios(String f, int[] p) {
			while (p[0] < f.length() && (f.charAt(p[0]) == ' ' || f.charAt(p[0]) == (char) 9)) {
				p[0]++;
			}
		}

		private boolean esItemDeLista(String c) {
			return c.equals("-") || c.startsWith("- ");
		}

		private Object leerBloque(int sangria) {
			saltarVacias();
			String c = contenido(lineas[pos]);
			int numero = pos;
			if (esItemDeLista(c)) {
				return leerLista(sangria);
			}
			if (posicionDosPuntos(c) >= 0) {
				return leerMapa(sangria);
			}
			pos++;
			return valorEnLinea(c, numero);
		}

		/** Posicion del ':' separador de clave (seguido de espacio o fin), o -1. */
		private int posicionDosPuntos(String s) {
			if (s.isEmpty() || s.charAt(0) == '[' || s.charAt(0) == '{') {
				return -1;
			}
			int i = 0;
			if (s.charAt(0) == '"' || s.charAt(0) == Q) {
				int[] p = { 0 };
				try {
					if (s.charAt(0) == '"') {
						leerDobles(s, p, 0);
					} else {
						leerSimples(s, p, 0);
					}
				} catch (IllegalArgumentException e) {
					return -1;
				}
				i = p[0];
				while (i < s.length() && s.charAt(i) == ' ') {
					i++;
				}
				if (i < s.length() && s.charAt(i) == ':' && (i + 1 == s.length() || s.charAt(i + 1) == ' ')) {
					return i;
				}
				return -1;
			}
			for (; i < s.length(); i++) {
				if (s.charAt(i) == ':' && (i + 1 == s.length() || s.charAt(i + 1) == ' ')) {
					return i;
				}
			}
			return -1;
		}

		private String clave(String k, int numero) {
			if (k.length() > 0 && (k.charAt(0) == '"' || k.charAt(0) == Q)) {
				int[] p = { 0 };
				String r = k.charAt(0) == '"' ? leerDobles(k, p, numero) : leerSimples(k, p, numero);
				return r;
			}
			return k;
		}

		private Map<String, Object> leerMapa(int sangria) {
			Map<String, Object> mapa = new LinkedHashMap<String, Object>();
			while (true) {
				saltarVacias();
				if (pos >= lineas.length) {
					break;
				}
				int s = sangria(lineas[pos]);
				if (s < sangria) {
					break;
				}
				if (s > sangria) {
					throw error("Sangria inesperada", pos);
				}
				String c = contenido(lineas[pos]);
				if (esItemDeLista(c)) {
					break;
				}
				int idx = posicionDosPuntos(c);
				if (idx < 0) {
					throw error("Se esperaba 'clave: valor'", pos);
				}
				int numero = pos;
				String nombre = clave(c.substring(0, idx).trim(), numero);
				String resto = c.substring(idx + 1).trim();
				pos++;
				if (mapa.containsKey(nombre)) {
					throw error("Clave duplicada: " + nombre, numero);
				}
				mapa.put(nombre, valorDeClave(resto, sangria, numero));
			}
			return mapa;
		}

		private Object valorDeClave(String resto, int sangriaPadre, int numero) {
			if (resto.isEmpty()) {
				saltarVacias();
				if (pos >= lineas.length) {
					return null;
				}
				int s = sangria(lineas[pos]);
				if (s > sangriaPadre) {
					return leerBloque(s);
				}
				if (s == sangriaPadre && esItemDeLista(contenido(lineas[pos]))) {
					return leerLista(s);
				}
				return null;
			}
			char p = resto.charAt(0);
			if (p == '|' || p == '>') {
				return escalarDeBloque(resto, sangriaPadre, numero);
			}
			return valorEnLinea(resto, numero);
		}

		private List<Object> leerLista(int sangria) {
			List<Object> lista = new ArrayList<Object>();
			while (true) {
				saltarVacias();
				if (pos >= lineas.length) {
					break;
				}
				int s = sangria(lineas[pos]);
				if (s < sangria) {
					break;
				}
				if (s > sangria) {
					throw error("Sangria inesperada", pos);
				}
				String c = contenido(lineas[pos]);
				if (!esItemDeLista(c)) {
					break;
				}
				int numero = pos;
				int k = 1;
				while (k < c.length() && c.charAt(k) == ' ') {
					k++;
				}
				String resto = c.substring(k);
				if (resto.isEmpty()) {
					pos++;
					saltarVacias();
					if (pos < lineas.length && sangria(lineas[pos]) > s) {
						lista.add(leerBloque(sangria(lineas[pos])));
					} else {
						lista.add(null);
					}
				} else if (resto.charAt(0) == '|' || resto.charAt(0) == '>') {
					pos++;
					lista.add(escalarDeBloque(resto, s, numero));
				} else if (esItemDeLista(resto) || posicionDosPuntos(resto) >= 0) {
					lineas[pos] = espacios(s + k) + resto;
					lista.add(leerBloque(s + k));
				} else {
					pos++;
					lista.add(valorEnLinea(resto, numero));
				}
			}
			return lista;
		}

		private Object valorEnLinea(String s, int numero) {
			char p = s.charAt(0);
			if (p == '&' || p == '*' || p == '!') {
				throw error("Anclas, alias y etiquetas no soportados", numero);
			}
			int[] q = { 0 };
			Object r;
			if (p == '[' || p == '{') {
				r = valorFlujo(s, q, numero, 0);
			} else if (p == '"') {
				r = leerDobles(s, q, numero);
			} else if (p == Q) {
				r = leerSimples(s, q, numero);
			} else {
				return tiparPlano(s);
			}
			saltarEspacios(s, q);
			if (q[0] < s.length()) {
				throw error("Texto inesperado tras el valor", numero);
			}
			return r;
		}

		/** Lee un escalar de bloque ('|' literal o '>' plegado, con chomping '-' o '+'). */
		private String escalarDeBloque(String cab, int sangriaPadre, int numero) {
			boolean plegado = cab.charAt(0) == '>';
			boolean quitar = false;
			boolean mantener = false;
			for (int i = 1; i < cab.length(); i++) {
				char c = cab.charAt(i);
				if (c == '-') {
					quitar = true;
				} else if (c == '+') {
					mantener = true;
				} else {
					throw error("Indicador de bloque no soportado: " + cab, numero);
				}
			}
			List<String> cuerpo = new ArrayList<String>();
			int bi = -1;
			while (pos < lineas.length) {
				String raw = lineas[pos];
				if (raw.trim().isEmpty()) {
					cuerpo.add("");
					pos++;
					continue;
				}
				int s = sangria(raw);
				if (s <= sangriaPadre) {
					break;
				}
				if (bi < 0) {
					bi = s;
				}
				if (s < bi) {
					throw error("Sangria inconsistente en bloque", pos);
				}
				cuerpo.add(raw.substring(bi));
				pos++;
			}
			int finales = 0;
			while (!cuerpo.isEmpty() && cuerpo.get(cuerpo.size() - 1).isEmpty()) {
				cuerpo.remove(cuerpo.size() - 1);
				finales++;
			}
			if (cuerpo.isEmpty()) {
				return "";
			}
			StringBuilder sb = new StringBuilder();
			if (!plegado) {
				for (int i = 0; i < cuerpo.size(); i++) {
					if (i > 0) {
						sb.append(NL);
					}
					sb.append(cuerpo.get(i));
				}
			} else {
				String previa = null;
				int blancos = 0;
				for (String l : cuerpo) {
					if (l.isEmpty()) {
						blancos++;
						continue;
					}
					if (previa == null) {
						repetir(sb, blancos);
					} else if (l.charAt(0) == ' ' || previa.charAt(0) == ' ') {
						repetir(sb, blancos + 1);
					} else if (blancos == 0) {
						sb.append(' ');
					} else {
						repetir(sb, blancos);
					}
					sb.append(l);
					previa = l;
					blancos = 0;
				}
			}
			if (!quitar) {
				sb.append(NL);
				if (mantener) {
					repetir(sb, finales);
				}
			}
			return sb.toString();
		}

		/** Lee una cadena entre comillas dobles; p[0] apunta a la comilla de apertura. */
		private String leerDobles(String s, int[] p, int numero) {
			StringBuilder sb = new StringBuilder();
			int i = p[0] + 1;
			while (i < s.length()) {
				char c = s.charAt(i);
				if (c == '"') {
					p[0] = i + 1;
					return sb.toString();
				}
				if (c != B) {
					sb.append(c);
					i++;
					continue;
				}
				i++;
				if (i >= s.length()) {
					break;
				}
				char e = s.charAt(i);
				switch (e) {
					case 'n': sb.append(NL); break;
					case 't': sb.append((char) 9); break;
					case 'r': sb.append((char) 13); break;
					case '0': sb.append((char) 0); break;
					case 'a': sb.append((char) 7); break;
					case 'b': sb.append((char) 8); break;
					case 'f': sb.append((char) 12); break;
					case 'v': sb.append((char) 11); break;
					case 'e': sb.append((char) 27); break;
					case ' ': sb.append(' '); break;
					case '/': sb.append('/'); break;
					case '"': sb.append('"'); break;
					case 'x':
					case 'u': {
						int n = e == 'x' ? 2 : 4;
						if (i + n >= s.length()) {
							throw error("Escape incompleto", numero);
						}
						try {
							sb.append((char) Integer.parseInt(s.substring(i + 1, i + 1 + n), 16));
						} catch (NumberFormatException ex) {
							throw error("Escape invalido", numero);
						}
						i += n;
						break;
					}
					default:
						if (e == B) {
							sb.append(B);
						} else {
							throw error("Escape no soportado: " + e, numero);
						}
				}
				i++;
			}
			throw error("Comillas dobles sin cerrar", numero);
		}

		/** Lee una cadena entre comillas simples ('' es una comilla literal). */
		private String leerSimples(String s, int[] p, int numero) {
			StringBuilder sb = new StringBuilder();
			int i = p[0] + 1;
			while (i < s.length()) {
				char c = s.charAt(i);
				if (c == Q) {
					if (i + 1 < s.length() && s.charAt(i + 1) == Q) {
						sb.append(Q);
						i += 2;
						continue;
					}
					p[0] = i + 1;
					return sb.toString();
				}
				sb.append(c);
				i++;
			}
			throw error("Comillas simples sin cerrar", numero);
		}

		/** Lee un valor en estilo de flujo: [a, b] o {k: v}. */
		private Object valorFlujo(String f, int[] p, int numero, int prof) {
			if (prof > 200) {
				throw error("Anidamiento excesivo", numero);
			}
			saltarEspacios(f, p);
			if (p[0] >= f.length()) {
				throw error("Valor de flujo incompleto", numero);
			}
			char c = f.charAt(p[0]);
			if (c == '[') {
				List<Object> lista = new ArrayList<Object>();
				p[0]++;
				while (true) {
					saltarEspacios(f, p);
					if (p[0] >= f.length()) {
						throw error("Falta ']'", numero);
					}
					if (f.charAt(p[0]) == ']') {
						p[0]++;
						return lista;
					}
					lista.add(valorFlujo(f, p, numero, prof + 1));
					saltarEspacios(f, p);
					if (p[0] < f.length() && f.charAt(p[0]) == ',') {
						p[0]++;
					} else if (p[0] >= f.length() || f.charAt(p[0]) != ']') {
						throw error("Se esperaba ',' o ']'", numero);
					}
				}
			}
			if (c == '{') {
				Map<String, Object> mapa = new LinkedHashMap<String, Object>();
				p[0]++;
				while (true) {
					saltarEspacios(f, p);
					if (p[0] >= f.length()) {
						throw error("Falta '}'", numero);
					}
					if (f.charAt(p[0]) == '}') {
						p[0]++;
						return mapa;
					}
					String nombre;
					char k = f.charAt(p[0]);
					if (k == '"') {
						nombre = leerDobles(f, p, numero);
					} else if (k == Q) {
						nombre = leerSimples(f, p, numero);
					} else {
						nombre = textoPlanoDeFlujo(f, p, true);
					}
					saltarEspacios(f, p);
					Object valor = null;
					if (p[0] < f.length() && f.charAt(p[0]) == ':') {
						p[0]++;
						saltarEspacios(f, p);
						if (p[0] < f.length() && f.charAt(p[0]) != ',' && f.charAt(p[0]) != '}') {
							valor = valorFlujo(f, p, numero, prof + 1);
						}
					}
					mapa.put(nombre, valor);
					saltarEspacios(f, p);
					if (p[0] < f.length() && f.charAt(p[0]) == ',') {
						p[0]++;
					} else if (p[0] >= f.length() || f.charAt(p[0]) != '}') {
						throw error("Se esperaba ',' o '}'", numero);
					}
				}
			}
			if (c == '"') {
				return leerDobles(f, p, numero);
			}
			if (c == Q) {
				return leerSimples(f, p, numero);
			}
			return tiparPlano(textoPlanoDeFlujo(f, p, false));
		}

		private String textoPlanoDeFlujo(String f, int[] p, boolean esClave) {
			int inicio = p[0];
			int i = inicio;
			while (i < f.length()) {
				char c = f.charAt(i);
				if (c == ',' || c == ']' || c == '}' || (esClave && c == ':')) {
					break;
				}
				i++;
			}
			p[0] = i;
			return f.substring(inicio, i).trim();
		}


		/**
		 * Convierte un escalar plano al tipo Java correspondiente: null, Boolean, Integer,
		 * Long, BigInteger (si no cabe en long), Double o String.
		 */
		static Object tiparPlano(String s) {
			if (s.isEmpty() || s.equals("~") || s.equals("null") || s.equals("Null") || s.equals("NULL")) {
				return null;
			}
			if (s.equals("true") || s.equals("True") || s.equals("TRUE")) {
				return Boolean.TRUE;
			}
			if (s.equals("false") || s.equals("False") || s.equals("FALSE")) {
				return Boolean.FALSE;
			}
			if (s.equals(".inf") || s.equals(".Inf") || s.equals(".INF") || s.equals("+.inf")) {
				return Double.valueOf(Double.POSITIVE_INFINITY);
			}
			if (s.equals("-.inf") || s.equals("-.Inf") || s.equals("-.INF")) {
				return Double.valueOf(Double.NEGATIVE_INFINITY);
			}
			if (s.equals(".nan") || s.equals(".NaN") || s.equals(".NAN")) {
				return Double.valueOf(Double.NaN);
			}
			try {
				if (s.length() > 2 && s.startsWith("0x")) {
					return ajustarEntero(new java.math.BigInteger(s.substring(2), 16));
				}
				if (s.length() > 2 && s.startsWith("0o")) {
					return ajustarEntero(new java.math.BigInteger(s.substring(2), 8));
				}
				if (esEnteroDecimal(s)) {
					return ajustarEntero(new java.math.BigInteger(s));
				}
				if (esFlotante(s)) {
					return Double.valueOf(Double.parseDouble(s));
				}
			} catch (NumberFormatException e) {
				return s;
			}
			return s;
		}

		private static Object ajustarEntero(java.math.BigInteger v) {
			if (v.bitLength() < 32) {
				return Integer.valueOf(v.intValue());
			}
			if (v.bitLength() < 64) {
				return Long.valueOf(v.longValue());
			}
			return v;
		}

		private static boolean esEnteroDecimal(String s) {
			int i = 0;
			if (s.charAt(0) == '+' || s.charAt(0) == '-') {
				i = 1;
			}
			if (i >= s.length()) {
				return false;
			}
			for (; i < s.length(); i++) {
				char c = s.charAt(i);
				if (c < '0' || c > '9') {
					return false;
				}
			}
			return true;
		}

		/** Comprueba la forma [+-]digitos[.digitos][(e|E)[+-]digitos] con punto o exponente. */
		private static boolean esFlotante(String s) {
			int i = 0;
			int n = s.length();
			if (s.charAt(0) == '+' || s.charAt(0) == '-') {
				i = 1;
			}
			int digitos = 0;
			boolean marca = false;
			while (i < n && s.charAt(i) >= '0' && s.charAt(i) <= '9') {
				i++;
				digitos++;
			}
			if (i < n && s.charAt(i) == '.') {
				marca = true;
				i++;
				while (i < n && s.charAt(i) >= '0' && s.charAt(i) <= '9') {
					i++;
					digitos++;
				}
			}
			if (digitos == 0) {
				return false;
			}
			if (i < n && (s.charAt(i) == 'e' || s.charAt(i) == 'E')) {
				marca = true;
				i++;
				if (i < n && (s.charAt(i) == '+' || s.charAt(i) == '-')) {
					i++;
				}
				int expo = 0;
				while (i < n && s.charAt(i) >= '0' && s.charAt(i) <= '9') {
					i++;
					expo++;
				}
				if (expo == 0) {
					return false;
				}
			}
			return marca && i == n;
		}
	}

	/** Escritor YAML en estilo de bloque con sangria de dos espacios. */
	static final class EscritorYaml {

		static final char B = (char) 92;
		static final char NL = (char) 10;
		static final char Q = (char) 39;

		static String escribir(Object valor) {
			StringBuilder sb = new StringBuilder();
			if (esContenedorNoVacio(valor)) {
				escribirBloque(sb, valor, 0);
			} else {
				sb.append(escalar(valor)).append(NL);
			}
			return sb.toString();
		}

		private static boolean esContenedorNoVacio(Object v) {
			if (v instanceof Map) {
				return !((Map<?, ?>) v).isEmpty();
			}
			if (v instanceof List) {
				return !((List<?>) v).isEmpty();
			}
			return false;
		}

		private static void escribirBloque(StringBuilder sb, Object v, int nivel) {
			StringBuilder ind = new StringBuilder();
			for (int i = 0; i < nivel * 2; i++) {
				ind.append(' ');
			}
			String sangria = ind.toString();
			if (v instanceof Map) {
				for (Map.Entry<?, ?> e : ((Map<?, ?>) v).entrySet()) {
					sb.append(sangria).append(cadena(String.valueOf(e.getKey()))).append(':');
					Object h = e.getValue();
					if (esContenedorNoVacio(h)) {
						sb.append(NL);
						escribirBloque(sb, h, nivel + 1);
					} else {
						sb.append(' ').append(escalar(h)).append(NL);
					}
				}
			} else {
				for (Object h : (List<?>) v) {
					if (esContenedorNoVacio(h)) {
						StringBuilder sub = new StringBuilder();
						escribirBloque(sub, h, nivel + 1);
						sb.append(sangria).append("- ").append(sub.substring(sangria.length() + 2));
					} else {
						sb.append(sangria).append("- ").append(escalar(h)).append(NL);
					}
				}
			}
		}

		/** Escribe un valor no contenedor (o un contenedor vacio) en una sola linea. */
		private static String escalar(Object v) {
			if (v == null) {
				return "null";
			}
			if (v instanceof Map) {
				return "{}";
			}
			if (v instanceof List) {
				return "[]";
			}
			if (v instanceof Double || v instanceof Float) {
				double d = ((Number) v).doubleValue();
				if (Double.isNaN(d)) {
					return ".nan";
				}
				if (Double.isInfinite(d)) {
					return d > 0 ? ".inf" : "-.inf";
				}
				return String.valueOf(v);
			}
			if (v instanceof Number || v instanceof Boolean) {
				return String.valueOf(v);
			}
			return cadena(String.valueOf(v));
		}

		/** Devuelve la cadena en texto plano o entre comillas dobles si hace falta. */
		private static String cadena(String s) {
			if (!necesitaComillas(s)) {
				return s;
			}
			StringBuilder sb = new StringBuilder();
			sb.append('"');
			for (int i = 0; i < s.length(); i++) {
				char c = s.charAt(i);
				if (c == B || c == '"') {
					sb.append(B).append(c);
				} else if (c == NL) {
					sb.append(B).append('n');
				} else if (c == 13) {
					sb.append(B).append('r');
				} else if (c == 9) {
					sb.append(B).append('t');
				} else if (c < 32 || c == 127) {
					sb.append(B).append('u').append(String.format("%04x", Integer.valueOf(c)));
				} else {
					sb.append(c);
				}
			}
			sb.append('"');
			return sb.toString();
		}

		private static boolean necesitaComillas(String s) {
			if (s.isEmpty() || !(LectorYaml.tiparPlano(s) instanceof String)) {
				return true;
			}
			char p = s.charAt(0);
			char u = s.charAt(s.length() - 1);
			if (p == ' ' || u == ' ' || u == ':' || p == '"' || p == Q) {
				return true;
			}
			if ("-?:,[]{}#&*!|>%@`".indexOf(p) >= 0) {
				return true;
			}
			if (s.indexOf(": ") >= 0 || s.indexOf(" #") >= 0) {
				return true;
			}
			for (int i = 0; i < s.length(); i++) {
				char c = s.charAt(i);
				if (c < 32 || c == 127) {
					return true;
				}
			}
			return false;
		}
	}
}
