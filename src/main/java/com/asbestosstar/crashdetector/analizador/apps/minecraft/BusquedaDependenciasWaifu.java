package com.asbestosstar.crashdetector.analizador.apps.minecraft;

import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Set;

import com.asbestosstar.crashdetector.MonitorDePID;
import com.asbestosstar.crashdetector.analizador.QuickFix;
import com.asbestosstar.crashdetector.gui.tipos.TipoGUI;
import com.asbestosstar.crashdetector.gui.tipos.waifu.NeoForgeWaifuGUISinMascota;

/** Conserva los IDs de dependencias que el registro declara ausentes. */
public final class BusquedaDependenciasWaifu {
	private final Set<String> ids = new LinkedHashSet<>();

	BusquedaDependenciasWaifu() {
	}

	/** Busca un ID de dependencia legado en un cargador indexado. */
	public static QuickFix paraIdLegado(String titulo, String id) {
		if (id == null || "featurecreep".equalsIgnoreCase(id) || "featurecreep-loader".equalsIgnoreCase(id)) {
			return QuickFix.NINGUN;
		}
		BusquedaDependenciasWaifu busqueda = new BusquedaDependenciasWaifu();
		busqueda.agregarIdLegado(id);
		return busqueda.construir(titulo);
	}

	void agregar(String texto) {
		if (texto == null) {
			return;
		}
		String id = texto.trim();
		if (id.isEmpty() || Arrays.asList("minecraft", "java", "forge", "neoforge", "fabricloader", "quilt_loader").contains(id)) {
			return;
		}
		for (int i = 0; i < id.length(); i++) {
			char c = id.charAt(i);
			if (!(c >= 'a' && c <= 'z') && !(i > 0 && ((c >= '0' && c <= '9') || c == '_' || c == '-'))) {
				return;
			}
		}
		ids.add(id);
	}

	void agregarIdLegado(String id) {
		agregar(id.toLowerCase(Locale.ROOT));
	}

	QuickFix construir(String titulo) {
		QuickFix.Builder constructor = new QuickFix.Builder(titulo);
		return agregarBoton(constructor) ? constructor.construir() : QuickFix.NINGUN;
	}

	boolean agregarBoton(QuickFix.Builder constructor) {
		if (ids.isEmpty()) {
			return false;
		}
		String lista = String.join(", ", ids);
		constructor.agregarBotonDeNavegacion(MonitorDePID.idioma.neoforgeWaifuBuscarDependencias(),
				() -> TipoGUI.NEOFORGE_WAIFU.obtenerGUIPredeterminado(NeoForgeWaifuGUISinMascota.ID,
						NeoForgeWaifuGUISinMascota::new).abrirBusquedaDeDependencias(lista));
		return true;
	}
}
