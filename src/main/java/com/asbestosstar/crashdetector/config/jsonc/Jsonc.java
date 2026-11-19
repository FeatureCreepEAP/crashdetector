package com.asbestosstar.crashdetector.config.jsonc;

import com.asbestosstar.crashdetector.pruebas.ProbadoPor;
import com.asbestosstar.crashdetector.config.json.Json;
import com.asbestosstar.crashdetector.config.json.JsonPuro;

/**
 * Punto de entrada para JSONC.
 *
 * JSONC = JSON con comentarios. Internamente solo limpia comentarios y luego
 * usa el sistema JSON normal.
 */
@ProbadoPor(valor = { "com.asbestosstar.crashdetector.pruebas.PruebaJsonc", "com.asbestosstar.crashdetector.pruebas.PruebaJsoncProveedor" })
public class Jsonc extends Json {

	public Jsonc() {
	}

	/**
	 * Motor JSONC puro, usado solo cuando JSON ya eligio su motor puro (el de
	 * menor prioridad). Con otros motores se limpian los comentarios y se delega.
	 */
	private static final Json.Motor MOTOR_PURO = seleccionarMotorPuro();

	private static Json.Motor seleccionarMotorPuro() {
		if ("json-puro".equals(Json.nombreMotor())) {
			return new MotorJsoncPuro();
		}
		return null;
	}

	/**
	 * Adaptador que lee con JsoncPuro y reutiliza el modelo de JsonPuro.
	 */
	private static final class MotorJsoncPuro extends JsonPuro {
		@Override
		public String nombre() {
			return "jsonc-puro";
		}

		@Override
		public Json.Nodo leer(String texto) {
			return new Json.Nodo(JsoncPuro.analizar(texto), this);
		}
	}

	public static Json.Nodo leer(String jsonc) {
		if (MOTOR_PURO != null) {
			return MOTOR_PURO.leer(jsonc);
		}
		return Json.leer(quitarComentarios(jsonc));
	}

	public static Json.Nodo crearObjeto() {
		return Json.crearObjeto();
	}

	public static String escribir(Json.Nodo nodo) {
		return Json.escribir(nodo);
	}

	public static String nombreMotor() {
		return "jsonc-sobre-" + Json.nombreMotor();
	}

	/**
	 * Quita comentarios tipo // y /* ... * / sin tocar texto dentro de cadenas.
	 */
	public static String quitarComentarios(String texto) {
		if (texto == null)
			return null;

		StringBuilder salida = new StringBuilder(texto.length());

		boolean enCadena = false;
		boolean escape = false;
		boolean enComentarioLinea = false;
		boolean enComentarioBloque = false;

		for (int i = 0; i < texto.length(); i++) {
			char c = texto.charAt(i);
			char sig = (i + 1 < texto.length()) ? texto.charAt(i + 1) : '\0';

			if (enComentarioLinea) {
				if (c == '\n' || c == '\r') {
					enComentarioLinea = false;
					salida.append(c);
				}
				continue;
			}

			if (enComentarioBloque) {
				if (c == '*' && sig == '/') {
					enComentarioBloque = false;
					i++;
				} else if (c == '\n' || c == '\r') {
					// Conserva saltos de linea para que los errores mantengan numeros parecidos
					salida.append(c);
				}
				continue;
			}

			if (enCadena) {
				salida.append(c);

				if (escape) {
					escape = false;
				} else if (c == '\\') {
					escape = true;
				} else if (c == '"') {
					enCadena = false;
				}

				continue;
			}

			if (c == '"') {
				enCadena = true;
				salida.append(c);
				continue;
			}

			if (c == '/' && sig == '/') {
				enComentarioLinea = true;
				i++;
				continue;
			}

			if (c == '/' && sig == '*') {
				enComentarioBloque = true;
				i++;
				continue;
			}

			salida.append(c);
		}

		return salida.toString();
	}
}
