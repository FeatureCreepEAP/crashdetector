package com.asbestosstar.crashdetector.config.snbt;

import com.asbestosstar.crashdetector.pruebas.ProbadoPor;
import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;

import com.asbestosstar.crashdetector.config.nbt.Nbt;

/**
 * Punto de entrada para SNBT.
 *
 * SNBT usa el mismo motor que NBT, pero con lectura/escritura textual. Esta
 * clase NO toca directamente Querz.
 */
@ProbadoPor(valor = { "com.asbestosstar.crashdetector.pruebas.PruebaSnbt", "com.asbestosstar.crashdetector.pruebas.PruebaSnbtQuerz" })
public class Snbt extends Nbt {

	private static final String NOMBRE_NBT_PURO = "nbt-puro";

	/**
	 * Motor SNBT puro, usado solo cuando NBT ya eligio su motor puro (el de menor
	 * prioridad). Con otros motores se delega en el motor activo de NBT.
	 */
	private static final SnbtPuro MOTOR_PURO = seleccionarMotorPuro();

	private static SnbtPuro seleccionarMotorPuro() {
		String actual = Nbt.nombreMotor();
		if (actual != null && actual.indexOf(NOMBRE_NBT_PURO) >= 0) {
			return new SnbtPuro();
		}
		return null;
	}

	public Snbt() {
		super();
	}

	public static Nodo leer(String snbt) {
		if (MOTOR_PURO != null) {
			return MOTOR_PURO.leerSnbt(snbt);
		}
		return Nbt.leerSnbt(snbt);
	}

	public static Nodo leerArchivo(File archivo) {
		if (archivo == null)
			throw new IllegalArgumentException("archivo no puede ser null");

		try {
			byte[] datos = Files.readAllBytes(archivo.toPath());
			return leer(new String(datos, StandardCharsets.UTF_8));
		} catch (IOException e) {
			throw new IllegalArgumentException("No se pudo leer archivo SNBT: " + archivo, e);
		}
	}

	public static String escribir(Nodo nodo) {
		if (MOTOR_PURO != null) {
			return MOTOR_PURO.escribirSnbt(nodo);
		}
		return Nbt.escribirSnbt(nodo);
	}

	public static void escribirArchivo(Nodo nodo, File archivo) {
		if (archivo == null)
			throw new IllegalArgumentException("archivo no puede ser null");

		try {
			Files.write(archivo.toPath(), escribir(nodo).getBytes(StandardCharsets.UTF_8));
		} catch (IOException e) {
			throw new IllegalArgumentException("No se pudo escribir archivo SNBT: " + archivo, e);
		}
	}

	public static String nombreMotor() {
		return "snbt-sobre-" + Nbt.nombreMotor();
	}
}
