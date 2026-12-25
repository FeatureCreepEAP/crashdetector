package com.asbestosstar.crashdetector.gui.tipos.corpo;

import java.awt.Window;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;

import javax.swing.JDialog;

import com.asbestosstar.crashdetector.Idioma;
import com.asbestosstar.crashdetector.Statics;
import com.asbestosstar.crashdetector.analizador.apps.minecraft.PirataMC;
import com.asbestosstar.crashdetector.buscar.Buscador;
import com.asbestosstar.crashdetector.config.ConfigBoolean;
import com.asbestosstar.crashdetector.gui.CrashDetectorGUI;
import com.asbestosstar.crashdetector.gui.PropiedadDeDialogo;
import com.asbestosstar.crashdetector.gui.elementos.BotonDeBarraLateralDerecha;
import com.asbestosstar.crashdetector.gui.tipos.TipoGUI;
import com.asbestosstar.crashdetector.gui.tipos.antimanipulacion.AntiManipulacionGUIPanko;
import com.asbestosstar.crashdetector.gui.tipos.deshablicarverificaciones.DeshabilitarVerificacionesAmaneKanata;
import com.asbestosstar.crashdetector.gui.tipos.editor.EditorCodiceGUIIronMouse;
import com.asbestosstar.crashdetector.gui.tipos.lanzeresbuenos.LanzerBuenoGUIMaidMint;
import com.asbestosstar.crashdetector.gui.tipos.lanzeresmalos.LanzerMaloGUISylentBell;
import com.asbestosstar.crashdetector.gui.tipos.miranda.DerechosPiratasGUIOnePiece;
import com.asbestosstar.crashdetector.gui.tipos.modsbuenas.ModsBuenasGUIReiBubbles;
import com.asbestosstar.crashdetector.gui.tipos.modsmalas.GUIModsMalasRimaEvenstar;
import com.asbestosstar.crashdetector.gui.tipos.hardware.PoliticaHardwareGUIVallure;

public abstract class CorpoBase extends JDialog implements CrashDetectorGUI, BotonDeBarraLateralDerecha {
	public static Map<String, Supplier<CorpoBase>> GUIS = new HashMap<String, Supplier<CorpoBase>>();

	public static void escribirIdiomaRespaldo(String codigo) {
		Idioma.idioma_respaldo.escribir(codigo);
	}

	public static String obtenerIdiomaRespaldo() {
		return Idioma.idioma_respaldo.obtener();
	}

	public static void escribirBuscardorHablicar(boolean valor) {
		Buscador.hablicar.escribir(valor);
	}

	public static boolean obtenerBuscardorHablicar() {
		return Buscador.hablicar.obtener();
	}

	public static void escribirNombreCD(String valor) {
		Statics.nombre_cd.escribir(valor);
	}

	public static String obtenerNombreCD() {
		return Statics.nombre_cd.obtener();
	}

	public static void escribirCondenarPirata(boolean valor) {
		PirataMC.config.escribir(valor);
	}

	public static boolean obtenerCondenarPirata() {
		return PirataMC.config.obtener();
	}

	public static void abrirEditorCodice() {
		abrirEditorCodice(null);
	}

	public static void abrirEditorCodice(Window propietario) {
		PropiedadDeDialogo.construir(propietario, () ->
				TipoGUI.EDITOR_FIRMAS
				.obtenerGUIPredeterminado(EditorCodiceGUIIronMouse.ID, () -> new EditorCodiceGUIIronMouse())).init();
	}

	public static void abrirVerificaciones() {
		abrirVerificaciones(null);
	}

	public static void abrirVerificaciones(Window propietario) {
		PropiedadDeDialogo.construir(propietario, () ->
				TipoGUI.DESHABLICAR_VERIFICACIONES.obtenerGUIPredeterminado(DeshabilitarVerificacionesAmaneKanata.ID,
				() -> new DeshabilitarVerificacionesAmaneKanata())).init();
	}

	public static void abrirLanzeresMalos() {
		abrirLanzeresMalos(null);
	}

	public static void abrirLanzeresMalos(Window propietario) {
		PropiedadDeDialogo.construir(propietario, () ->
				TipoGUI.LANZER_MALO.obtenerGUIPredeterminado(LanzerMaloGUISylentBell.ID, () -> new LanzerMaloGUISylentBell())).init();
	}

	public static void abrirLanzeresBuenos() {
		abrirLanzeresBuenos(null);
	}

	public static void abrirLanzeresBuenos(Window propietario) {
		PropiedadDeDialogo.construir(propietario, () ->
				TipoGUI.LANZER_BUENO.obtenerGUIPredeterminado(LanzerBuenoGUIMaidMint.ID, () -> new LanzerBuenoGUIMaidMint())).init();
	}

	public static void abrirModsMalas() {
		abrirModsMalas(null);
	}

	public static void abrirModsMalas(Window propietario) {
		PropiedadDeDialogo.construir(propietario, () ->
				TipoGUI.MODS_MALAS.obtenerGUIPredeterminado(GUIModsMalasRimaEvenstar.ID, () -> new GUIModsMalasRimaEvenstar())).init();
	}

	public static void abrirModsBuenas() {
		abrirModsBuenas(null);
	}

	public static void abrirModsBuenas(Window propietario) {
		PropiedadDeDialogo.construir(propietario, () ->
				TipoGUI.MODS_BUENAS.obtenerGUIPredeterminado(ModsBuenasGUIReiBubbles.ID, () -> new ModsBuenasGUIReiBubbles())).init();
	}

	public static void abrirMiranda() {
		abrirMiranda(null);
	}

	public static void abrirMiranda(Window propietario) {
		PropiedadDeDialogo.construir(propietario, () ->
				TipoGUI.MIRANDA.obtenerGUIPredeterminado(DerechosPiratasGUIOnePiece.ID, () -> new DerechosPiratasGUIOnePiece())).init();
	}

	public static void abrirAntiManipulacion() {
		abrirAntiManipulacion(null);
	}

	public static void abrirAntiManipulacion(Window propietario) {
		PropiedadDeDialogo.construir(propietario, () ->
				TipoGUI.ANTI_MANIPULACION
				.obtenerGUIPredeterminado(AntiManipulacionGUIPanko.ID, () -> new AntiManipulacionGUIPanko())).init();
	}

	public static void abrirPoliticaHardware() {
		abrirPoliticaHardware(null);
	}

	public static void abrirPoliticaHardware(Window propietario) {
		PropiedadDeDialogo.construir(propietario, () ->
				TipoGUI.POLITICA_HARDWARE
				.obtenerGUIPredeterminado(PoliticaHardwareGUIVallure.ID, PoliticaHardwareGUIVallure::new)).init();
	}

	public static void escribirSuprimirConsolaCD(boolean valor) {
		ConfigBoolean.de("suprimir_consola_cd", false).escribir(valor);
	}

	public static boolean obtenerSuprimirConsolaCD() {
		return ConfigBoolean.de("suprimir_consola_cd", false).obtener();
	}

	public static void escribirSuprimirVerificacionDeStacktrazos(boolean valor) {
		ConfigBoolean.de("suprimir_verificacion_de_stacktrazos", false).escribir(valor);
	}

	public static boolean obtenerSuprimirVerificacionDeStacktrazos() {
		return ConfigBoolean.de("suprimir_verificacion_de_stacktrazos", false).obtener();
	}

	public static void escribirMostrarSelectorAplicacionPrincipal(boolean valor) {
		ConfigBoolean.de("principal.mostrar_selector_aplicacion", true).escribir(valor);
	}

	public static boolean obtenerMostrarSelectorAplicacionPrincipal() {
		return ConfigBoolean.de("principal.mostrar_selector_aplicacion", true).obtener();
	}

	public static void escribirMostrarBotonCDLauncherPrincipal(boolean valor) {
		ConfigBoolean.de("principal.mostrar_boton_cdlauncher", true).escribir(valor);
	}

	public static boolean obtenerMostrarBotonCDLauncherPrincipal() {
		return ConfigBoolean.de("principal.mostrar_boton_cdlauncher", true).obtener();
	}

	public static void escribirMostrarBotonCDModsPrincipal(boolean valor) {
		ConfigBoolean.de("principal.mostrar_boton_cdmods", true).escribir(valor);
	}

	public static boolean obtenerMostrarBotonCDModsPrincipal() {
		return ConfigBoolean.de("principal.mostrar_boton_cdmods", true).obtener();
	}

	public static void escribirMostrarBotonIAPrincipal(boolean valor) {
		ConfigBoolean.de("principal.mostrar_boton_ia", true).escribir(valor);
	}

	public static boolean obtenerMostrarBotonIAPrincipal() {
		return ConfigBoolean.de("principal.mostrar_boton_ia", true).obtener();
	}

	@Override
	public TipoGUI tipo() {
		return TipoGUI.CORPO;
	}

	@Override
	public void recargarApariencia() {
		aplicarApariencia();
	}

	/**
	 * Aplica la apariencia a todos los componentes de la GUI
	 */
	public abstract void aplicarApariencia();

}