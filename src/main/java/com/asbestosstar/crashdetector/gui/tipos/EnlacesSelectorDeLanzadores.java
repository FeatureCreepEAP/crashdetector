package com.asbestosstar.crashdetector.gui.tipos;

import java.awt.Dialog.ModalExclusionType;
import java.awt.FlowLayout;
import java.util.function.Consumer;

import javax.swing.JButton;
import javax.swing.JPanel;

import com.asbestosstar.crashdetector.MonitorDePID;
import com.asbestosstar.crashdetector.gui.tipos.docs.LectadorDeDocumentosGUI;
import com.asbestosstar.crashdetector.gui.tipos.docs.LectadorDeDocumentosStudyJuche;

/** Referencias compartidas por los dos selectores corporativos. */
public final class EnlacesSelectorDeLanzadores extends JPanel {
	private static final long serialVersionUID = 1L;

	public EnlacesSelectorDeLanzadores(Consumer<String> abrirURL) {
		super(new FlowLayout(FlowLayout.LEADING, 6, 0));
		setOpaque(false);
		agregarEnlace(MonitorDePID.idioma.guiaDeLanzadoresRecomendados(),
				EnlacesSelectorDeLanzadores::abrirGuiaDeLanzadores);
		agregarEnlace(MonitorDePID.idioma.comparadorDeLanzadores(), () -> abrirURL.accept(
				"https://launcher.9minecraft.net/compare/?l=9minecraft%2Cprism%2Cmodrinth%2Clunar#tool"));
		setVisible(getComponentCount() > 0);
	}

	private void agregarEnlace(String etiqueta, Runnable abrir) {
		if (!etiqueta.isEmpty()) {
			JButton boton = new JButton(etiqueta);
			boton.addActionListener(evento -> abrir.run());
			add(boton);
		}
	}

	public void estilizar(Consumer<JButton> estilo) {
		for (java.awt.Component componente : getComponents()) {
			if (componente instanceof JButton) {
				estilo.accept((JButton) componente);
			}
		}
	}

	private static void abrirGuiaDeLanzadores() {
		String enlace = "en".equals(MonitorDePID.idioma.codigo())
				? "docs://en/minecraft/Launchers.md" : "docs://es/minecraft/Lanzeres.md";
		LectadorDeDocumentosGUI lector = TipoGUI.DOCS.obtenerGUIPredeterminado(
				LectadorDeDocumentosStudyJuche.ID, LectadorDeDocumentosStudyJuche::new);
		// El visor es un JFrame y debe poder usarse mientras el selector sigue abierto.
		lector.setModalExclusionType(ModalExclusionType.APPLICATION_EXCLUDE);
		lector.init();
		lector.setVisible(true);
		lector.procesarHipervinculo(enlace);
	}
}
