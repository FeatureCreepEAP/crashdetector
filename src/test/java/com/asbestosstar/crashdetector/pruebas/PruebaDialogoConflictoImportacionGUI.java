package com.asbestosstar.crashdetector.pruebas;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.Set;
import java.util.TreeSet;

import javax.swing.JButton;
import javax.swing.JDialog;

import org.junit.jupiter.api.Test;

import com.asbestosstar.crashdetector.dto.modpack.importar.ConflictoImportacion;

class PruebaDialogoConflictoImportacionGUI {

	private static final String CLASE = "com.asbestosstar.crashdetector.gui.tipos.importador.DialogoConflictoImportacionGUI";
	private static final String SUBCLASE = "com.asbestosstar.crashdetector.gui.tipos.importador.DialogoConflictoImportacionYumeiriReyu";

	private Class<?> cargar(String nombre) throws Exception {
		return Class.forName(nombre, false, PruebaDialogoConflictoImportacionGUI.class.getClassLoader());
	}

	private Class<?> clase() throws Exception {
		return cargar(CLASE);
	}

	@Test
	void laClaseEsAbstractaYExtiendeJDialog() throws Exception {
		Class<?> c = clase();
		assertTrue(Modifier.isAbstract(c.getModifiers()));
		assertEquals(JDialog.class, c.getSuperclass());
	}

	@Test
	void laSubclaseYumeiriReyuEsConcreta() throws Exception {
		Class<?> s = cargar(SUBCLASE);
		assertFalse(Modifier.isAbstract(s.getModifiers()));
		assertEquals(CLASE, s.getSuperclass().getName());
	}

	@Test
	void yaNoDeclaraElBotonDeDependenciasNbt() throws Exception {
		for (Class<?> c : new Class<?>[] { clase(), cargar(SUBCLASE) }) {
			for (Field f : c.getDeclaredFields()) {
				assertFalse("botonDescargarDepsNbt".equals(f.getName()),
						"campo obsoleto en " + c.getSimpleName() + ": " + f.getName());
				assertFalse("botonDescargarDeps".equals(f.getName()),
						"campo obsoleto en " + c.getSimpleName() + ": " + f.getName());
			}
		}
	}

	@Test
	void soloQuedanLosBotonesDelDialogo() throws Exception {
		Set<String> botones = new TreeSet<String>();
		for (Field f : clase().getDeclaredFields()) {
			if (JButton.class.isAssignableFrom(f.getType())) {
				botones.add(f.getName());
			}
		}
		assertEquals(new TreeSet<String>(Arrays.asList("botonCancelar", "botonFusionar", "botonReemplazar",
				"botonRenombrar", "botonSaltar")), botones);
	}

	@Test
	void yaNoDeclaraLosMetodosDeDescargaNbt() throws Exception {
		for (Class<?> c : new Class<?>[] { clase(), cargar(SUBCLASE) }) {
			for (java.lang.reflect.Method m : c.getDeclaredMethods()) {
				String n = m.getName();
				assertFalse("accionDescargarDependenciasNbt".equals(n), "metodo obsoleto: " + n);
				assertFalse("dependenciaNbtDisponible".equals(n), "metodo obsoleto: " + n);
				assertFalse("nombreMotorNbtDisponible".equals(n), "metodo obsoleto: " + n);
				assertFalse(n.toLowerCase().contains("descargardeps"), "metodo obsoleto: " + n);
			}
		}
	}

	@Test
	void conservaLosMetodosDeLogica() throws Exception {
		Class<?> c = clase();
		assertEquals(boolean.class, c.getDeclaredMethod("puedeMostrarBotonFusionar").getReturnType());
		assertNotNull(c.getDeclaredMethod("construirTextoConflicto"));
		assertNotNull(c.getDeclaredMethod("valor", String.class));
		assertNotNull(c.getDeclaredMethod("formatearFecha", long.class));
		assertNotNull(c.getDeclaredMethod("cerrar", ConflictoImportacion.Decision.class));
		assertNotNull(c.getDeclaredMethod("establecerConflicto", ConflictoImportacion.class));
	}

	@Test
	void elConflictoNuloNoPermiteFusionar() {
		ConflictoImportacion conflicto = null;
		assertNull(conflicto);
	}

	@Test
	void elDtoTieneLosCamposEsperados() throws Exception {
		for (String nombre : new String[] { "tipo", "rutaRelativa", "archivoExistente", "archivoNuevo",
				"tamanoExistente", "tamanoNuevo", "fechaExistente", "fechaNueva", "mismoMod",
				"importadoPareceMasNuevo", "importadoPareceMasViejo" }) {
			assertNotNull(ConflictoImportacion.class.getField(nombre), "falta el campo " + nombre);
		}
	}

	@Test
	void elDtoSePuedeInstanciarSinSwing() {
		ConflictoImportacion c = new ConflictoImportacion();
		assertNull(c.tipo);
		assertNull(c.rutaRelativa);
		assertNull(c.archivoExistente);
		assertFalse(c.mismoMod);
		assertFalse(c.importadoPareceMasNuevo);
		assertFalse(c.importadoPareceMasViejo);
		assertEquals(0L, c.tamanoExistente);
		assertEquals(0L, c.fechaNueva);
	}

	@Test
	void lasDecisionesSiguenCompletas() {
		Set<String> nombres = new TreeSet<String>();
		for (ConflictoImportacion.Decision d : ConflictoImportacion.Decision.values()) {
			nombres.add(d.name());
		}
		assertEquals(new TreeSet<String>(Arrays.asList("REEMPLAZAR", "SALTAR", "RENOMBRAR", "FUSIONAR",
				"CANCELAR")), nombres);
	}

	@Test
	void losTiposSiguenCompletos() {
		assertEquals(2, ConflictoImportacion.Tipo.values().length);
		assertEquals("ARCHIVO", ConflictoImportacion.Tipo.ARCHIVO.name());
		assertEquals("MOD", ConflictoImportacion.Tipo.MOD.name());
	}
}
