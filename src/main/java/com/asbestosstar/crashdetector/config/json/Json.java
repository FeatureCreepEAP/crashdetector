package com.asbestosstar.crashdetector.config.json;

import com.asbestosstar.crashdetector.pruebas.ProbadoPor;
import java.nio.charset.StandardCharsets;

import com.asbestosstar.crashdetector.CrashDetectorLogger;

/**
 * Punto de entrada para leer y escribir datos tipo JSON. Detecta Gson o JBoss
 * DMR por clases disponibles. Expone una API estilo ModelNode con nombres en
 * español.
 */
@ProbadoPor(valor = { "com.asbestosstar.crashdetector.pruebas.PruebaJson" })
public class Json {

	private static final Motor motor = seleccionarMotor();

	public Json() {
	}

	public static Nodo leer(String json) {
		if (motor == null)
			throw new IllegalStateException("No se encontro Gson ni JBoss DMR");
		return motor.leer(json);
	}

	public static Nodo crearObjeto() {
		if (motor == null)
			throw new IllegalStateException("No se encontro Gson ni JBoss DMR");
		return motor.crearObjeto();
	}

	public static String escribir(Nodo nodo) {
		if (motor == null)
			throw new IllegalStateException("No se encontro Gson ni JBoss DMR");
		return motor.escribir(nodo);
	}

	public static String nombreMotor() {
		if (motor == null)
			return "ninguno";
		return motor.nombre();
	}

	private static Motor seleccionarMotor() {
		if (claseExiste("com.google.gson.JsonElement"))
			return new JsonGson();
		if (claseExiste("org.jboss.dmr.ModelNode"))
			return new JsonDMR();
//		if (claseExiste("com.fasterxml.jackson.databind.ObjectMapper"))
//		    return new JsonJackson();

		if (claseExiste("org.json.simple.parser.JSONParser"))
			return new JsonSimple();

		// Respaldo en Java puro, sin dependencias (prioridad mas baja)
		return new JsonPuro();
	}

	private static boolean claseExiste(String cn) {
		try {
			Class.forName(cn, false, Json.class.getClassLoader());
			CrashDetectorLogger.log("JSON clase " + cn);
			return true;
		} catch (Throwable t) {
			return false;
		}
	}

	/**
	 * Nodo inspirado en ModelNode con nombres en español. Puede representar objeto,
	 * arreglo o valor.
	 */
	public static class Nodo {
		/**
		 * Referencia interna del motor (Gson / DMR). Nota: se mantiene publico por
		 * compatibilidad, pero se recomienda NO usarlo directamente fuera de este
		 * paquete. Use los metodos de Nodo/Motor.
		 */
		public Object interno;

		final Motor motorRef;

		// contexto para operaciones del tipo obtener y agregar
		Object padre; // objeto padre o arreglo padre
		String claveEnPadre; // clave si el padre es objeto
		Integer indiceEnPadre; // indice si el padre es arreglo

		public Nodo(Object interno, Motor motorRef) {
			this.interno = interno;
			this.motorRef = motorRef;
		}

		// constructor con contexto
		public Nodo(Object interno, Motor motorRef, Object padre, String clave, Integer indice) {
			this.interno = interno;
			this.motorRef = motorRef;
			this.padre = padre;
			this.claveEnPadre = clave;
			this.indiceEnPadre = indice;
		}

		public boolean esObjeto() {
			return motorRef.esObjeto(this);
		}

		public boolean esArreglo() {
			return motorRef.esArreglo(this);
		}

		/**
		 * Devuelve las claves de un objeto JSON sin exponer clases internas (Gson/DMR).
		 * Si el nodo no es objeto, devuelve una lista vacia.
		 */
		public void quitarElemento(int indice) {
			motorRef.quitarElemento(this, indice);
		}

		public void agregarElemento(Object valor) {
			motorRef.agregarElemento(this, valor);
		}

		public java.util.List<String> claves() {
			return motorRef.claves(this);
		}

		// objeto
		public Nodo obtener(String nombre) {
			return motorRef.obtener(this, nombre);
		}

		/**
		 * Elimina una propiedad del objeto. Si el nodo no es objeto, lanza
		 * IllegalStateException.
		 */
		public void crearSubnodo(String clave, boolean lista) {
			obtener(clave).poner(motorRef.leer(lista ? "[]" : "{}"));
		}

		public boolean eliminar(String nombre) {
			return motorRef.eliminar(this, nombre);
		}

		// poner sobre el nodo actual
		public Nodo poner(String valor) {
			return motorRef.poner(this, valor);
		}

		public Nodo poner(int valor) {
			return motorRef.poner(this, Integer.valueOf(valor));
		}

		public Nodo poner(long valor) {
			return motorRef.poner(this, Long.valueOf(valor));
		}

		public Nodo poner(boolean valor) {
			return motorRef.poner(this, Boolean.valueOf(valor));
		}

		public Nodo poner(double valor) {
			return motorRef.poner(this, Double.valueOf(valor));
		}

		public Nodo poner(Nodo valorNodo) {
			return motorRef.poner(this, valorNodo);
		}

		// arreglo sobre el nodo actual
		public Nodo agregar(String valor) {
			return motorRef.agregar(this, valor);
		}

		public Nodo agregar(int valor) {
			return motorRef.agregar(this, Integer.valueOf(valor));
		}

		public Nodo agregar(long valor) {
			return motorRef.agregar(this, Long.valueOf(valor));
		}

		public Nodo agregar(boolean valor) {
			return motorRef.agregar(this, Boolean.valueOf(valor));
		}

		public Nodo agregar(double valor) {
			return motorRef.agregar(this, Double.valueOf(valor));
		}

		public Nodo agregar(Nodo nodo) {
			return motorRef.agregarNodo(this, nodo);
		}

		public int tamano() {
			return motorRef.tamano(this);
		}

		public Nodo en(int indice) {
			return motorRef.en(this, indice);
		}

		// conversiones
		public Object valorOriginal() {
			return motorRef.valorOriginal(this);
		}

		public String comoCadena() {
			return motorRef.comoCadena(this);
		}

		public int comoEntero() {
			return motorRef.comoEntero(this);
		}

		public long comoLargo() {
			return motorRef.comoLargo(this);
		}

		public boolean comoBooleano() {
			return motorRef.comoBooleano(this);
		}

		public double comoDouble() {
			return motorRef.comoDouble(this);
		}

		// serializacion del nodo actual
		public String escribir() {
			return motorRef.escribir(this);
		}

		public byte[] aBytesUtf8() {
			return escribir().getBytes(StandardCharsets.UTF_8);
		}

		public Nodo ponerValorFlexible(Object valor) {
			if (valor instanceof Boolean)
				return poner(((Boolean) valor).booleanValue());
			if (valor instanceof Integer)
				return poner(((Integer) valor).intValue());
			if (valor instanceof Long)
				return poner(((Long) valor).longValue());
			if (valor instanceof Double)
				return poner(((Double) valor).doubleValue());
			if (valor instanceof Number)
				return poner(((Number) valor).doubleValue());
			return poner(valor == null ? "" : String.valueOf(valor));
		}

	}

	/**
	 * Contrato de motores.
	 */
	public interface Motor {

		default void quitarElemento(Nodo nodo, int indice) {
			((java.util.List<?>) nodo.interno).remove(indice);
		}

		default void agregarElemento(Nodo nodo, Object valor) {
			agregar(nodo, valor);
		}

		String nombre();

		Nodo leer(String json);

		Nodo crearObjeto();

		String escribir(Nodo nodo);

		boolean esObjeto(Nodo nodo);

		boolean esArreglo(Nodo nodo);

		/**
		 * Devuelve claves de un objeto JSON. Para nodos que no son objeto, debe
		 * devolver lista vacia.
		 */
		java.util.List<String> claves(Nodo objeto);

		Nodo obtener(Nodo actual, String nombre);

		/**
		 * Elimina una propiedad de un objeto JSON. Devuelve true si existia y fue
		 * eliminada, false si no existia.
		 */
		boolean eliminar(Nodo actual, String nombre);

		// poner actua sobre el nodo actual
		Nodo poner(Nodo actual, Object valor);

		// agregar actua sobre el nodo actual
		Nodo agregar(Nodo actual, Object valor);

		Nodo agregarNodo(Nodo actual, Nodo valorNodo);

		int tamano(Nodo arreglo);

		Nodo en(Nodo arreglo, int indice);

		default Object valorOriginal(Nodo nodo) {
			return nodo.interno;
		}

		String comoCadena(Nodo nodo);

		int comoEntero(Nodo nodo);

		long comoLargo(Nodo nodo);

		boolean comoBooleano(Nodo nodo);

		double comoDouble(Nodo nodo);
	}
}
