package com.asbestosstar.crashdetector.gui.tipos.universalator;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assumptions.assumeFalse;

import java.awt.Color;
import java.awt.Container;
import java.awt.Graphics2D;
import java.awt.GraphicsEnvironment;
import java.awt.Point;
import java.awt.image.BufferedImage;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.NoSuchFileException;
import java.util.Collections;

import javax.swing.JTextArea;
import javax.swing.SwingUtilities;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import com.asbestosstar.crashdetector.MonitorDePID;
import com.asbestosstar.crashdetector.Idioma;
import com.asbestosstar.crashdetector.idioma.Ingles;
import com.asbestosstar.crashdetector.universalator.ResultadoEscaneoUniversalator;

class PruebaUniversalatorGUI {
	@TempDir
	Path carpeta;

	@Test
	void mueveElArchivoSinSobrescribirRespaldos() throws Exception {
		Path respaldo = Files.createDirectory(carpeta.resolve("respaldo"));
		Path anterior = Files.write(respaldo.resolve("mod.jar"), new byte[] {1});
		Path origen = Files.write(carpeta.resolve("mod.jar"), new byte[] {2});
		Path destino = UniversalatorGUI.moverARespaldo(origen, respaldo);
		assertEquals(respaldo.resolve("1_mod.jar"), destino);
		assertArrayEquals(new byte[] {1}, Files.readAllBytes(anterior));
		assertArrayEquals(new byte[] {2}, Files.readAllBytes(destino));
		assertFalse(Files.exists(origen));
		assertThrows(NoSuchFileException.class, () -> UniversalatorGUI.moverARespaldo(origen, respaldo));
	}

	@Test
	void laIlustracionPermaneceFijaMientrasSeDesplazaElTexto() throws Exception {
		SwingUtilities.invokeAndWait(() -> {
			BufferedImage ilustracion = new BufferedImage(100, 100, BufferedImage.TYPE_INT_RGB);
			UniversalatorGUIJellyStara.VisorJelly visor = new UniversalatorGUIJellyStara.VisorJelly(ilustracion);
			visor.setBackground(Color.WHITE);
			visor.setSize(320, 240);
			JTextArea texto = new JTextArea(String.join("\n", Collections.nCopies(50, "Detalle")));
			texto.setOpaque(false);
			visor.setView(texto);
			visor.doLayout();
			BufferedImage inicial = pintar(visor);
			assertEquals(Color.WHITE.getRGB(), inicial.getRGB(100, 200));
			assertNotEquals(Color.WHITE.getRGB(), inicial.getRGB(300, 200));
			visor.setViewPosition(new Point(0, 100));
			assertEquals(100, visor.getViewPosition().y);
			assertEquals(inicial.getRGB(300, 200), pintar(visor).getRGB(300, 200));
		});
	}

	@Test
	void muestraElDetalleYActivaElRespaldoSoloConSeleccion() throws Exception {
		assumeFalse(GraphicsEnvironment.isHeadless());
		SwingUtilities.invokeAndWait(() -> {
			Idioma anterior = MonitorDePID.idioma;
			UniversalatorGUIJellyStara ventana = new UniversalatorGUIJellyStara();
			try {
				MonitorDePID.idioma = new Ingles();
				ventana.construirInterfaz();
				ventana.recargarApariencia();
				ventana.setSize(ventana.getMinimumSize());
				ventana.addNotify();
				ventana.validate();
				assertTrue(ventana.botonEscanear.isEnabled());
				assertFalse(ventana.botonEliminar.isEnabled());
				assertTrue(ventana.desplazamientoReporte.getViewport().getWidth() > 200);
				assertTrue(ventana.desplazamientoReporte.getViewport().getHeight() > 100);
				Path archivo = carpeta.resolve("candidato.jar");
				ventana.resultados.add(new ResultadoEscaneoUniversalator(archivo, "Candidato"));
				ventana.refrescarVista();
				ventana.listaResultados.setSelectedIndex(0);
				assertTrue(ventana.botonEliminar.isEnabled());
				assertTrue(ventana.areaReporte.getText().contains(archivo.toString()));
				ventana.listaResultados.clearSelection();
				assertFalse(ventana.botonEliminar.isEnabled());
			} finally {
				ventana.dispose();
				MonitorDePID.idioma = anterior;
			}
		});
	}

	private static BufferedImage pintar(Container componente) {
		BufferedImage imagen = new BufferedImage(componente.getWidth(), componente.getHeight(), BufferedImage.TYPE_INT_RGB);
		Graphics2D graficos = imagen.createGraphics();
		try {
			componente.printAll(graficos);
		} finally {
			graficos.dispose();
		}
		return imagen;
	}
}
