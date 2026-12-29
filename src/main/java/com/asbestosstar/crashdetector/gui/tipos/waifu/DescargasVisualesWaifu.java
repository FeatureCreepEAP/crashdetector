package com.asbestosstar.crashdetector.gui.tipos.waifu;

import java.awt.Component;
import java.awt.Graphics;
import java.net.URI;
import java.net.URL;
import java.util.Arrays;
import javax.swing.BorderFactory;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JTable;
import javax.swing.table.DefaultTableCellRenderer;

/** Agrupa los destinos de descarga en una sola celda con tres posiciones fijas. */
final class DescargasVisualesWaifu {
	private static final int PASO = 28;
	private static final int MARGEN = 3;
	static final int ANCHO = 3 * PASO + 2 * MARGEN + 1;
	private static final String[] PROVEEDORES = {"Modrinth", "CurseForge", "TLMods"};
	private static final Icon[] LOGOTIPOS = {cargarLogotipo("mr"), cargarLogotipo("cf"), cargarLogotipo("tl")};

	private static Icon cargarLogotipo(String proveedor) {
		URL recurso = DescargasVisualesWaifu.class.getResource("/imagenes/descarga_waifu_" + proveedor + ".png");
		return recurso == null ? null : new ImageIcon(recurso);
	}
	private final String curseforge;
	private final String modrinth;
	private final String nombre;

	private DescargasVisualesWaifu(String curseforge, String modrinth, String nombre) {
		this.curseforge = curseforge;
		this.modrinth = modrinth;
		this.nombre = nombre;
	}

	static Object[] combinar(String[] fila, int columna, int columnaMod) {
		if (fila.length <= columna + 1) {
			return fila;
		}
		Object[] celdas = Arrays.copyOf(fila, fila.length - 1, Object[].class);
		celdas[columna] = new DescargasVisualesWaifu(fila[columna], fila[columna + 1], fila[columnaMod]);
		System.arraycopy(fila, columna + 2, celdas, columna + 1, fila.length - columna - 2);
		return celdas;
	}

	ImageIcon iconoMod(ProyectosVisualesWaifu proyectos, Runnable repintar) {
		return proyectos.obtenerIcono(curseforge, modrinth, repintar);
	}

	URI enlaceEn(ProyectosVisualesWaifu proyectos, int x) {
		return x < MARGEN || x >= MARGEN + 3 * PASO ? null : enlace(proyectos, (x - MARGEN) / PASO);
	}

	private URI enlace(ProyectosVisualesWaifu proyectos, int proveedor) {
		switch (proveedor) {
		case 0: return ProyectosVisualesWaifu.enlace(false, modrinth);
		case 1: return ProyectosVisualesWaifu.enlace(true, curseforge);
		case 2: return proyectos.enlaceTlmods(curseforge);
		default: return null;
		}
	}

	static final class Renderizador extends DefaultTableCellRenderer {
		private final ProyectosVisualesWaifu proyectos;

		Renderizador(ProyectosVisualesWaifu proyectos) {
			this.proyectos = proyectos;
		}

		@Override
		public Component getTableCellRendererComponent(JTable tabla, Object valor, boolean seleccionada,
				boolean foco, int fila, int columna) {
			super.getTableCellRendererComponent(tabla, "", seleccionada, foco, fila, columna);
			setBorder(BorderFactory.createEmptyBorder(0, MARGEN, 0, MARGEN));
			setToolTipText(null);
			setIcon(null);
			if (!(valor instanceof DescargasVisualesWaifu)) {
				return this;
			}
			DescargasVisualesWaifu descargas = (DescargasVisualesWaifu) valor;
			descargas.iconoMod(proyectos, tabla::repaint);
			proyectos.cargarTlmods(descargas.curseforge, descargas.nombre, tabla::repaint);
			boolean[] disponibles = new boolean[3];
			StringBuilder nombres = new StringBuilder();
			for (int i = 0; i < disponibles.length; i++) {
				disponibles[i] = descargas.enlace(proyectos, i) != null;
				if (disponibles[i]) {
					if (nombres.length() > 0) {
						nombres.append(" · ");
					}
					nombres.append(PROVEEDORES[i]);
				}
			}
			if (nombres.length() > 0) {
				setToolTipText(nombres.toString());
				setIcon(new Insignias(disponibles));
			}
			return this;
		}
	}

	private static final class Insignias implements Icon {
		private final boolean[] disponibles;

		Insignias(boolean[] disponibles) {
			this.disponibles = disponibles;
		}

		@Override
		public int getIconWidth() {
			return 3 * PASO;
		}

		@Override
		public int getIconHeight() {
			return 18;
		}

		@Override
		public void paintIcon(Component componente, Graphics graficos, int x, int y) {
			for (int i = 0; i < disponibles.length; i++) {
				Icon logotipo = LOGOTIPOS[i];
				if (disponibles[i] && logotipo != null) {
					logotipo.paintIcon(componente, graficos, x + i * PASO + (PASO - logotipo.getIconWidth()) / 2,
							y + (getIconHeight() - logotipo.getIconHeight()) / 2);
				}
			}
		}
	}
}
