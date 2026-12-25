package com.asbestosstar.crashdetector;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/** Vigila la captura de Log4j2 en segundo plano, sin intervenir en cada mensaje. */
final class VigilanteDeCaptura {

	private static final long INTERVALO_SEGUNDOS = 5;
	private static final ScheduledExecutorService EJECUTOR = Executors.newSingleThreadScheduledExecutor(tarea -> {
		Thread hilo = new Thread(tarea, "CrashDetector-VigilanteDeCaptura");
		hilo.setDaemon(true);
		return hilo;
	});

	private VigilanteDeCaptura() {
	}

	static void registrar(Runnable comprobacion) {
		EJECUTOR.scheduleWithFixedDelay(() -> {
			try {
				comprobacion.run();
			} catch (RuntimeException | LinkageError ignorado) {
				// El entorno puede estar reconfigurándose. Reintentar sin escribir en la consola.
			}
		}, INTERVALO_SEGUNDOS, INTERVALO_SEGUNDOS, TimeUnit.SECONDS);
	}
}
