package com.asbestosstar.crashdetector.gui.tipos.waifu;

import java.net.URL;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

import javax.swing.DefaultListCellRenderer;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.UIManager;
import javax.swing.JComboBox;
import javax.swing.JLabel;

import com.asbestosstar.crashdetector.Idioma;
import com.asbestosstar.crashdetector.waifu.ConsultasGuiadasWaifu.Campo;
import com.asbestosstar.crashdetector.waifu.VersionIndexadaWaifu;

/** Selector de alcance para las consultas que admiten versión y cargador. */
final class SelectorVersionWaifu extends JComboBox<SelectorVersionWaifu.Opcion> {
	private static final long serialVersionUID = 1L;
	private static final Icon ICONO_FABRIC = cargarIcono("fabric");
	private static final Icon ICONO_FORGE = cargarIcono("forge");
	private static final Icon ICONO_NEOFORGE = cargarIcono("neoforge");

	SelectorVersionWaifu(List<VersionIndexadaWaifu> catalogo, boolean obligatorio,
			Map<Campo, String> borrador, Idioma idioma) {
		addItem(new Opcion("", "", obligatorio ? idioma.neoforgeWaifuElegirVersion()
				: idioma.neoforgeWaifuTodasLasVersiones()));
		if (!obligatorio) {
			Set<String> cargadores = new LinkedHashSet<>();
			for (VersionIndexadaWaifu fila : catalogo) {
				if (cargadores.add(fila.cargador)) {
					addItem(new Opcion(fila.cargador, "", idioma.neoforgeWaifuTodasLasVersiones() + " — " + fila.cargador));
				}
			}
		}
		for (VersionIndexadaWaifu fila : catalogo) {
			String texto = fila.version + " — " + fila.cargador;
			if (!fila.activa) {
				texto += " — " + idioma.neoforgeWaifuVersionSinActualizaciones();
			}
			addItem(new Opcion(fila.cargador, fila.version, texto));
		}
		DefaultListCellRenderer pintor = new DefaultListCellRenderer();
		setRenderer((lista, opcion, indice, seleccionado, foco) -> {
			JLabel etiqueta = (JLabel) pintor.getListCellRendererComponent(lista,
					opcion == null ? "" : opcion.texto, indice, seleccionado, foco);
			etiqueta.setIcon(opcion == null ? null : opcion.icono);
			return etiqueta;
		});
		if (borrador != null) {
			String cargador = borrador.getOrDefault(Campo.CARGADOR, "").trim();
			String version = borrador.getOrDefault(Campo.VERSION, "").trim();
			for (int indice = 0; indice < getItemCount(); indice++) {
				Opcion opcion = getItemAt(indice);
				if (opcion.cargador.equals(cargador) && opcion.version.equals(version)) {
					setSelectedIndex(indice);
					break;
				}
			}
		}
	}

	void aplicar(Map<Campo, String> valores) {
		Opcion opcion = (Opcion) getSelectedItem();
		if (opcion != null) {
			valores.put(Campo.CARGADOR, opcion.cargador);
			valores.put(Campo.VERSION, opcion.version);
		}
	}

	static final class Opcion {
		final String cargador;
		final String version;
		final String texto;
		final Icon icono;

		Opcion(String cargador, String version, String texto) {
			this.cargador = cargador;
			this.version = version;
			this.texto = texto;
			icono = cargador.isEmpty() ? null : iconoCargador(cargador);
		}
	}

	private static Icon cargarIcono(String nombre) {
		URL recurso = SelectorVersionWaifu.class.getResource("/imagenes/cargador_waifu_" + nombre + ".png");
		return recurso == null ? null : new ImageIcon(recurso);
	}

	private static Icon iconoCargador(String cargador) {
		Icon icono;
		switch (cargador.toLowerCase(Locale.ROOT)) {
		case "fabric": icono = ICONO_FABRIC; break;
		case "forge": icono = ICONO_FORGE; break;
		case "neoforge": icono = ICONO_NEOFORGE; break;
		default: icono = null; break;
		}
		return icono == null ? UIManager.getIcon("FileView.computerIcon") : icono;
	}
}
