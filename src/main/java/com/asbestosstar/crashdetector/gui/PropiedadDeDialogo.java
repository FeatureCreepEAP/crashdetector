package com.asbestosstar.crashdetector.gui;

import java.awt.Window;
import java.util.function.Supplier;

/** Pasa el propietario al constructor sin cambiar el contrato de los proveedores de GUI. */
public final class PropiedadDeDialogo {
	private static final ThreadLocal<Window> propietario = new ThreadLocal<>();

	private PropiedadDeDialogo() {
	}

	public static Window propietarioActual() {
		return propietario.get();
	}

	public static <T> T construir(Window ventana, Supplier<T> proveedor) {
		Window anterior = propietario.get();
		propietario.set(ventana);
		try {
			return proveedor.get();
		} finally {
			if (anterior == null) {
				propietario.remove();
			} else {
				propietario.set(anterior);
			}
		}
	}
}
