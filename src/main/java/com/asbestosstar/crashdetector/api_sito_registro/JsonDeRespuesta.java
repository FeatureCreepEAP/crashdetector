package com.asbestosstar.crashdetector.api_sito_registro;

import com.asbestosstar.crashdetector.config.json.Json;

/**
 * Utilidades para leer las respuestas JSON de los servicios de registros
 * (log sharers) usando el motor JSON del proyecto en lugar de parseo manual
 * con indexOf/substring.
 *
 * Toda la clase es defensiva: nunca propaga excepciones. Si el texto no es
 * JSON valido, si no es un objeto, o si el campo pedido no existe o tiene un
 * tipo inesperado, se devuelve el valor por defecto indicado.
 */
final class JsonDeRespuesta {

	private JsonDeRespuesta() {
	}

	/**
	 * Parsea el texto y devuelve la raiz solo si es un objeto JSON. Devuelve
	 * null en cualquier otro caso (texto nulo, vacio, mal formado, arreglo,
	 * escalar, o motor JSON no disponible).
	 */
	static Json.Nodo leer(String texto) {

		if (texto == null)
			return null;

		String limpio = texto.trim();

		if (limpio.isEmpty())
			return null;

		try {

			Json.Nodo raiz = Json.leer(limpio);

			if (raiz == null || !raiz.esObjeto())
				return null;

			return raiz;

		} catch (Throwable t) {

			return null;
		}
	}

	/**
	 * Devuelve el nodo hijo, o null si la raiz o el hijo no son utilizables.
	 */
	static Json.Nodo campo(Json.Nodo raiz, String clave) {

		if (raiz == null || clave == null)
			return null;

		try {

			if (!raiz.esObjeto())
				return null;

			return raiz.obtener(clave);

		} catch (Throwable t) {

			return null;
		}
	}

	/**
	 * Lee un campo de texto. Devuelve el valor por defecto si no existe, si es
	 * JSON null o si no se puede convertir.
	 */
	static String campoCadena(Json.Nodo raiz, String clave, String porDefecto) {

		Json.Nodo nodo = campo(raiz, clave);

		if (nodo == null)
			return porDefecto;

		try {

			String valor = nodo.comoCadena();

			return (valor == null) ? porDefecto : valor;

		} catch (Throwable t) {

			return porDefecto;
		}
	}

	/**
	 * Lee un campo numerico largo. Si el valor llega como texto numerico
	 * tambien se acepta. Devuelve el valor por defecto en cualquier otro caso.
	 */
	static long campoLargo(Json.Nodo raiz, String clave, long porDefecto) {

		Json.Nodo nodo = campo(raiz, clave);

		if (nodo == null)
			return porDefecto;

		try {

			return nodo.comoLargo();

		} catch (Throwable t) {

			// puede estar guardado como texto: se intenta abajo
		}

		try {

			String valor = nodo.comoCadena();

			if (valor == null)
				return porDefecto;

			return Long.parseLong(valor.trim());

		} catch (Throwable t) {

			return porDefecto;
		}
	}

	/**
	 * Lee un campo booleano. Si el valor llega como texto "true"/"false"
	 * tambien se acepta. Devuelve el valor por defecto en cualquier otro caso.
	 */
	static boolean campoBooleano(Json.Nodo raiz, String clave, boolean porDefecto) {

		Json.Nodo nodo = campo(raiz, clave);

		if (nodo == null)
			return porDefecto;

		try {

			return nodo.comoBooleano();

		} catch (Throwable t) {

			// puede estar guardado como texto: se intenta abajo
		}

		try {

			String valor = nodo.comoCadena();

			if (valor == null)
				return porDefecto;

			String limpio = valor.trim();

			if ("true".equalsIgnoreCase(limpio))
				return true;

			if ("false".equalsIgnoreCase(limpio))
				return false;

			return porDefecto;

		} catch (Throwable t) {

			return porDefecto;
		}
	}
}
