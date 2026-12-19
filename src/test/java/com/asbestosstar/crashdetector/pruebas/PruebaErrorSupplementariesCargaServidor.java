package com.asbestosstar.crashdetector.pruebas;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.asbestosstar.crashdetector.Consola;
import com.asbestosstar.crashdetector.MonitorDePID;
import com.asbestosstar.crashdetector.analizador.Criticalidad;
import com.asbestosstar.crashdetector.analizador.apps.minecraft.ErrorSupplementariesCargaServidor;
import com.asbestosstar.crashdetector.idioma.Espanol;

@PruebaDe(valor = { "com.asbestosstar.crashdetector.analizador.apps.minecraft.ErrorSupplementariesCargaServidor" },
		nota = "Evita atribuir errores genéricos de datapacks a Supplementaries")
class PruebaErrorSupplementariesCargaServidor {

	@BeforeEach
	void preparar() {
		MonitorDePID.idioma = new Espanol();
	}

	@Test
	void ignoraUnFalloGenericoDeCargaDeDatapacks() throws IOException {
		String linea = "Failed to load datapacks, can't proceed with server load";
		ErrorSupplementariesCargaServidor verificacion = new ErrorSupplementariesCargaServidor();

		verificacion.verificarPorLinea(ConsolaPrueba.crearConLineas(linea), linea, 0);

		assertFalse(verificacion.activado());
	}

	@Test
	void ignoraElFrameAisladoDelRegistroDeComportamientos() throws IOException {
		String linea = "at net.mehvahdjukaar.supplementaries.common.block.fire_behaviors.FireBehaviorsManager.registerBehaviors(FireBehaviorsManager.java:42)";
		ErrorSupplementariesCargaServidor verificacion = new ErrorSupplementariesCargaServidor();

		verificacion.verificarPorLinea(ConsolaPrueba.crearConLineas(linea), linea, 0);

		assertFalse(verificacion.activado());
	}

	@Test
	void noRelacionaElFrameConUnNullPointerExceptionDeOtroTrazo() throws IOException {
		String[] lineas = {
			"java.lang.NullPointerException: unrelated failure",
			"at example.OtherClass.run(OtherClass.java:12)",
			"[Render thread/ERROR]: another failure started",
			"at net.mehvahdjukaar.supplementaries.common.block.fire_behaviors.FireBehaviorsManager.registerBehaviors(FireBehaviorsManager.java:42)"
		};
		ErrorSupplementariesCargaServidor verificacion = new ErrorSupplementariesCargaServidor();
		Consola consola = ConsolaPrueba.crearConLineas(lineas);

		for (int i = 0; i < lineas.length; i++) {
			verificacion.verificarPorLinea(consola, lineas[i], i);
		}

		assertFalse(verificacion.activado());
	}

	@Test
	void detectaElFrameDeRegistroDeComportamientosDeFuego() throws IOException {
		String[] lineas = {
			"java.lang.NullPointerException: Cannot invoke a method because a value is null",
			"at net.mehvahdjukaar.supplementaries.common.block.fire_behaviors.FireBehaviorsManager.registerBehaviors(FireBehaviorsManager.java:42)"
		};
		ErrorSupplementariesCargaServidor verificacion = new ErrorSupplementariesCargaServidor();
		Consola consola = ConsolaPrueba.crearConLineas(lineas);

		for (int i = 0; i < lineas.length; i++) {
			verificacion.verificarPorLinea(consola, lineas[i], i);
		}

		assertTrue(verificacion.activado());
	}

	@Test
	void conservaIdentidadYDocumentacionFatal() {
		ErrorSupplementariesCargaServidor verificacion = new ErrorSupplementariesCargaServidor();

		assertTrue("error_supplementaries_carga_servidor".equals(verificacion.id()));
		assertTrue("minecraft/ErrorSupplementariesCargaServidor.md".equals(verificacion.docs().DOCS.get("es")));
		assertTrue("minecraft/SupplementariesServerLoadError.md".equals(verificacion.docs().DOCS.get("en")));
		assertTrue(verificacion.nueva() instanceof ErrorSupplementariesCargaServidor);
		assertTrue(verificacion.nivel_de_criticalidad() == Criticalidad.FATAL);
	}
}