package com.asbestosstar.crashdetector.gui.tipos.waifu;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.JLabel;

import com.asbestosstar.crashdetector.Config;
import com.asbestosstar.crashdetector.MonitorDePID;
import com.asbestosstar.crashdetector.config.ConfigColor;
import com.asbestosstar.crashdetector.config.ElementoConfig;
import com.asbestosstar.crashdetector.gui.CrashDetectorGUI;

/** Variante de ancho completo con una nota de mascota en el pie. */
public class NeoForgeWaifuGUISinMascota extends NeoForgeWaifuGUI {

	private static final long serialVersionUID = 1L;

	public static final String ID = "sin_mascota";

	public final ConfigColor colorFondo = colorDeSuperficie("fondo", "282828", "222222");

	public final ConfigColor colorPanel = colorDeSuperficie("panel", "3C3C3C", "303030");

	public final ConfigColor colorTexto = ConfigColor.de("tema.neoforge_waifu.sin_mascota.texto",
			Config.convertirAColor(Config.obtenerInstancia().obtenerColorTexto()));

	public final ConfigColor colorBoton = ConfigColor.de("tema.neoforge_waifu.sin_mascota.boton",
			Config.convertirAColor(Config.obtenerInstancia().obtenerColorBoton()));

	public final ConfigColor colorBotonTexto = ConfigColor.de("tema.neoforge_waifu.sin_mascota.boton_texto",
			Config.convertirAColor(Config.obtenerInstancia().obtenerColorTexto()));

	public final ConfigColor colorCajaTexto = ConfigColor.de("tema.neoforge_waifu.sin_mascota.caja_texto",
			Config.convertirAColor(Config.obtenerInstancia().obtenerColorCajaTexto()));

	public final ConfigColor colorBorde = ConfigColor.de("tema.neoforge_waifu.sin_mascota.borde",
			Config.convertirAColor(Config.obtenerInstancia().obtenerColorEnlace()));

	private static ConfigColor colorDeSuperficie(String superficie, String anterior, String nuevo) {
		String clave = "tema.neoforge_waifu.sin_mascota." + superficie;
		Config config = Config.obtenerInstancia();
		Color color = Config.convertirAColor(nuevo);
		if (anterior.equalsIgnoreCase(config.propiedadesConfig.getProperty(clave))) {
			config.propiedadesConfig.setProperty(clave, nuevo);
			config.guardar();
		}
		return ConfigColor.de(clave, color);
	}

	private JLabel etiquetaSinMascota;

	public NeoForgeWaifuGUISinMascota() {
		colorFondo.establecerNombreParaMostrar(() -> MonitorDePID.idioma.colorFondo());
		colorPanel.establecerNombreParaMostrar(() -> MonitorDePID.idioma.colorPanel());
		colorTexto.establecerNombreParaMostrar(() -> MonitorDePID.idioma.colorTexto());
		colorBoton.establecerNombreParaMostrar(() -> MonitorDePID.idioma.colorBoton());
		colorBotonTexto.establecerNombreParaMostrar(() -> MonitorDePID.idioma.colorBotonTexto());
		colorCajaTexto.establecerNombreParaMostrar(() -> MonitorDePID.idioma.colorCajaTexto());
		colorBorde.establecerNombreParaMostrar(() -> MonitorDePID.idioma.colorBorde());
	}

	@Override
	public String id() {
		return ID;
	}

	@Override
	protected JLabel crearNotaMascota() {
		etiquetaSinMascota = new JLabel(MonitorDePID.idioma.neoforgeWaifuSinMascota());
		return etiquetaSinMascota;
	}

	@Override
	protected void aplicarApariencia() {
		getContentPane().setBackground(colorFondo.obtener());

		if (panelRaiz != null) {
			panelRaiz.setBackground(colorFondo.obtener());
		}

		if (panelCabecera != null) {
			panelCabecera.setBackground(colorPanel.obtener());
			panelCabecera.setBorder(
					BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(colorBorde.obtener(), 1),
							BorderFactory.createEmptyBorder(10, 10, 10, 10)));
		}

		if (panelTrabajo != null) {
			panelTrabajo.setBackground(colorFondo.obtener());
		}

		if (panelBotones != null) {
			panelBotones.setBackground(colorFondo.obtener());
		}

		Color textoCabecera = CrashDetectorGUI.colorConContraste(colorPanel.obtener(), colorTexto.obtener());
		if (etiquetaTitulo != null) {
			etiquetaTitulo.setForeground(textoCabecera);
		}
		if (areaDescripcion != null) {
			areaDescripcion.setForeground(textoCabecera);
		}
		if (etiquetaSinMascota != null) {
			etiquetaSinMascota.setForeground(
					CrashDetectorGUI.colorConContraste(colorFondo.obtener(), colorTexto.obtener()));
		}

		estilizarFormulario(colorPanel.obtener(), colorFondo.obtener(), colorTexto.obtener());
		aplicarCajaTexto(areaResultados);

		aplicarBoton(botonEjecutar);
		aplicarBoton(botonCopiar);
		aplicarBoton(botonCerrar);

		if (scrollResultados != null) {
			scrollResultados.getViewport().setBackground(colorCajaTexto.obtener());
		}
	}

	private void aplicarCajaTexto(javax.swing.JTextArea area) {
		if (area == null) {
			return;
		}
		area.setBackground(colorCajaTexto.obtener());
		area.setForeground(colorTexto.obtener());
		area.setCaretColor(colorTexto.obtener());
		area.setBorder(BorderFactory.createEmptyBorder(6, 6, 6, 6));
	}

	private void aplicarBoton(javax.swing.JButton boton) {
		if (boton == null) {
			return;
		}
		CrashDetectorGUI.estilizarBoton(boton, colorBoton.obtener(), colorBotonTexto.obtener());
		boton.setFocusPainted(false);
	}


	@Override
	public List<ElementoConfig> obtenerElementosConfigs() {
		List<ElementoConfig> elementos = new ArrayList<ElementoConfig>(super.obtenerElementosConfigs());
		elementos.add(colorFondo);
		elementos.add(colorPanel);
		elementos.add(colorTexto);
		elementos.add(colorBoton);
		elementos.add(colorBotonTexto);
		elementos.add(colorCajaTexto);
		elementos.add(colorBorde);
		return elementos;
	}
}
