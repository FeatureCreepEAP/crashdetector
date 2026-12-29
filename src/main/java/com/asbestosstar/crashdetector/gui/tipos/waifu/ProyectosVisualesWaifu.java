package com.asbestosstar.crashdetector.gui.tipos.waifu;

import java.awt.Desktop;
import java.awt.Image;
import java.awt.image.BufferedImage;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URI;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
import javax.swing.SwingWorker;

import com.asbestosstar.crashdetector.CrashDetectorLogger;
import com.asbestosstar.crashdetector.config.json.Json.Nodo;
import com.asbestosstar.crashdetector.dto.modpack.curseforge.ImportadorModpackCurseForge;
import com.asbestosstar.crashdetector.dto.modpack.modrinth.MRModDesdeJar;
import com.asbestosstar.crashdetector.dto.modpack.tlmods.SolicitudBusquedaModsTlmods;

/** Construye enlaces directos y consulta los iconos y TLMods fuera del hilo de Swing. */
final class ProyectosVisualesWaifu {
	private static final int TAMANO = 20;
	private final Map<String, Proyecto> proyectos = new LinkedHashMap<String, Proyecto>(64, .75f, true) {
		@Override
		protected boolean removeEldestEntry(Map.Entry<String, Proyecto> entrada) {
			return size() > 256;
		}
	};
	private SwingWorker<Proyecto, Void> carga;

	static String id(boolean curseforge, Object valor) {
		String id = valor == null ? "" : valor.toString().trim();
		return "null".equalsIgnoreCase(id) || !(curseforge ? id.matches("[1-9][0-9]{0,17}")
				: id.matches("[A-Za-z0-9_-]{1,64}")) ? null : id;
	}

 	static URI enlace(boolean curseforge, Object valor) {
		String id = id(curseforge, valor);
		if (id == null) {
			return null;
		}
		return URI.create((curseforge ? "https://waifu.neoforged.net/api/mod_url/"
				: "https://modrinth.com/mod/") + id);
	}

	URI enlaceTlmods(Object valor) {
		String id = id(true, valor);
		Proyecto proyecto = id == null ? null : proyectos.get("tl:" + id);
		return proyecto == null ? null : proyecto.enlace;
	}

	void cargarTlmods(Object valor, String nombre, Runnable repintar) {
		String id = id(true, valor);
		if (id != null && nombre != null && !nombre.trim().isEmpty()) {
			cargarProyecto("tl:" + id, () -> new Proyecto(
					enlaceTlmods(id, SolicitudBusquedaModsTlmods.buscarDatos("en", 0, nombre)), null), repintar);
		}
	}

	static URI enlaceTlmods(String id, Nodo respuesta) {
		Nodo contenido = respuesta == null ? null : respuesta.obtener("content");
		if (id == null || contenido == null || !contenido.esArreglo()) {
			return null;
		}
		for (int i = 0; i < contenido.tamano(); i++) {
			Nodo mod = contenido.en(i);
			if (mod == null || !mod.esObjeto()) {
				continue;
			}
			Nodo identificador = mod.obtener("id");
			Nodo fuente = mod.obtener("linkProject");
			Nodo ruta = mod.obtener("lanName");
			if (identificador != null && id.equals(identificador.comoCadena()) && fuente != null
					&& enlaceCurseForge(fuente.comoCadena()) != null && ruta != null) {
				String segmento = ruta.comoCadena();
				if (segmento != null && !"null".equalsIgnoreCase(segmento)
						&& segmento.matches("[A-Za-z0-9_-]{1,150}")) {
					return URI.create("https://tlmods.org/en/mods/" + segmento);
				}
			}
		}
		return null;
	}

	static URI enlaceCurseForge(String valor) {
		try {
			URI enlace = URI.create(valor);
			return "https".equals(enlace.getScheme()) && "www.curseforge.com".equals(enlace.getHost())
					&& enlace.getUserInfo() == null && enlace.getPort() == -1
					&& enlace.getPath().startsWith("/minecraft/") ? enlace : null;
		} catch (IllegalArgumentException | NullPointerException ex) {
			return null;
		}
	}

	static void abrir(URI enlace) {
		if (enlace == null) {
			return;
		}
		try {
			if (Desktop.isDesktopSupported() && Desktop.getDesktop().isSupported(Desktop.Action.BROWSE)) {
				Desktop.getDesktop().browse(enlace);
			}
		} catch (Exception ex) {
			CrashDetectorLogger.logException(ex);
		}
	}

	ImageIcon obtenerIcono(Object curseforge, Object modrinth, Runnable repintar) {
		String idCf = id(true, curseforge);
		String idMr = id(false, modrinth);
		cargar(false, idMr, repintar);
		cargar(true, idCf, repintar);
		Proyecto mr = proyectos.get("mr:" + idMr);
		Proyecto cf = proyectos.get("cf:" + idCf);
		return mr != null && mr.icono != null ? mr.icono : cf == null ? null : cf.icono;
	}

	private void cargar(boolean curseforge, String id, Runnable repintar) {
		String clave = (curseforge ? "cf:" : "mr:") + id;
		if (id != null) {
			cargarProyecto(clave, () -> consultar(curseforge, id), repintar);
		}
	}

	private void cargarProyecto(String clave, Callable<Proyecto> consulta, Runnable repintar) {
		if (carga != null || proyectos.containsKey(clave)) {
			return;
		}
		carga = new SwingWorker<Proyecto, Void>() {
			@Override
			protected Proyecto doInBackground() throws Exception {
				return consulta.call();
			}

			@Override
			protected void done() {
				try {
					proyectos.put(clave, get());
				} catch (Exception ex) {
					proyectos.put(clave, new Proyecto(null, null));
				} finally {
					carga = null;
					repintar.run();
				}
			}
		};
		carga.execute();
	}

	private static Proyecto consultar(boolean curseforge, String id) {
		ImageIcon icono = null;
		try {
			Nodo nodo;
			if (curseforge) {
				Nodo datos = ImportadorModpackCurseForge.solicitarModCurseForge(Long.parseLong(id)).obtener("data");
				nodo = datos.obtener("logo").obtener("thumbnailUrl");
			} else {
				nodo = MRModDesdeJar.solicitarProyectoModrinth(id).obtener("icon_url");
			}
			URI url = URI.create(nodo.comoCadena());
			String host = url.getHost();
			if (!"https".equals(url.getScheme()) || host == null
					|| !(host.equals("cdn.modrinth.com") || host.endsWith(".forgecdn.net"))) {
				return new Proyecto(null, null);
			}
			HttpURLConnection conexion = (HttpURLConnection) url.toURL().openConnection();
			conexion.setInstanceFollowRedirects(false);
			conexion.setConnectTimeout(3000);
			conexion.setReadTimeout(3000);
			try (InputStream flujo = conexion.getInputStream()) {
				BufferedImage imagen = ImageIO.read(flujo);
				if (imagen != null) {
					double escala = (double) TAMANO / Math.max(imagen.getWidth(), imagen.getHeight());
					icono = new ImageIcon(imagen.getScaledInstance(Math.max(1, (int) (imagen.getWidth() * escala)),
							Math.max(1, (int) (imagen.getHeight() * escala)), Image.SCALE_SMOOTH));
				}
			} finally {
				conexion.disconnect();
			}
		} catch (Exception ignorada) {
			// Un icono ausente no impide consultar WAIFU ni abrir los enlaces.
		}
		return new Proyecto(null, icono);
	}

	private static final class Proyecto {
		final URI enlace;
		final ImageIcon icono;

		Proyecto(URI enlace, ImageIcon icono) {
			this.enlace = enlace;
			this.icono = icono;
		}
	}
}
