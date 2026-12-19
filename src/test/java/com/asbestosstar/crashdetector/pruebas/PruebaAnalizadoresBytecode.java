package com.asbestosstar.crashdetector.pruebas;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.function.Supplier;

import org.junit.jupiter.api.Assumptions;
import org.junit.jupiter.api.Test;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import com.asbestosstar.crashdetector.analizador.apps.minecraft.ErrorCargaFatalNeoForge;
import com.asbestosstar.crashdetector.buscar.AnalizadorBytecodeASM;
import com.asbestosstar.crashdetector.buscar.AnalizadorBytecodeJavassist;
import com.asbestosstar.crashdetector.buscar.AnalizadorBytecodeJDK25;
import com.asbestosstar.crashdetector.buscar.ArchivoDeMod;

@PruebaDe(valor = {
        "com.asbestosstar.crashdetector.buscar.AnalizadorBytecodeASM",
        "com.asbestosstar.crashdetector.buscar.AnalizadorBytecodeJavassist",
        "com.asbestosstar.crashdetector.buscar.AnalizadorBytecodeJDK25" },
        nota = "Cubre los backends ASM, Javassist y JDK Class-File")
class PruebaAnalizadoresBytecode {

    private static final String DESCRIPTOR_SIN_ARGUMENTOS = "()V";
    private static volatile int resultadosDeMedicion;

    @Test
    void ambosBackendsDetectanMixinsYExtraenSuInformacion() throws Exception {
        ArchivoDeMod mod = crearMod(MixinFixture.class);

        assertTrue(AnalizadorBytecodeASM.esClaseMixin(mod, nombreInterno(MixinFixture.class)));
        assertTrue(AnalizadorBytecodeJavassist.esClaseMixin(mod, nombreInterno(MixinFixture.class)));

        verificarInfoMixin(AnalizadorBytecodeASM.obtenerInfoMixin(mod, nombreInterno(MixinFixture.class)));
        verificarInfoMixin(AnalizadorBytecodeJavassist.obtenerInfoMixin(mod, nombreInterno(MixinFixture.class)));
    }

    @Test
    void ambosBackendsRechazanClasesAusentesNoMixinYBytesInvalidos() throws Exception {
        ArchivoDeMod mod = crearMod(MetodosFixture.class);
        assertFalse(AnalizadorBytecodeASM.esClaseMixin(mod, nombreInterno(MetodosFixture.class)));
        assertFalse(AnalizadorBytecodeJavassist.esClaseMixin(mod, nombreInterno(MetodosFixture.class)));
        assertFalse(AnalizadorBytecodeASM.esClaseMixin(mod, "missing/Class"));
        assertFalse(AnalizadorBytecodeJavassist.esClaseMixin(mod, "missing/Class"));
        assertNull(AnalizadorBytecodeASM.obtenerInfoMixin(mod, "missing/Class"));
        assertNull(AnalizadorBytecodeJavassist.obtenerInfoMixin(mod, "missing/Class"));

        ArchivoDeMod invalid = crearMod("broken/Class", new byte[] { 1, 2, 3 });
        assertFalse(AnalizadorBytecodeASM.esClaseMixin(invalid, "broken/Class"));
        assertFalse(AnalizadorBytecodeJavassist.esClaseMixin(invalid, "broken/Class"));
        assertNull(AnalizadorBytecodeASM.obtenerInfoMixin(invalid, "broken/Class"));
        assertNull(AnalizadorBytecodeJavassist.obtenerInfoMixin(invalid, "broken/Class"));
    }

    @Test
    void ambosBackendsEnumeranConstructoresYMetodosPrivadosConSusReferencias() throws Exception {
        ArchivoDeMod mod = crearMod(MetodosFixture.class);

        List<ArchivoDeMod.InfoMetodo> metodosASM = AnalizadorBytecodeASM.analizarMetodos(mod,
                nombreInterno(MetodosFixture.class));
        List<ArchivoDeMod.InfoMetodo> metodosJavassist = AnalizadorBytecodeJavassist.analizarMetodos(mod,
                nombreInterno(MetodosFixture.class));

        assertTieneMetodo(metodosASM, "<init>");
        assertTieneMetodo(metodosASM, "metodoPrivado");
        assertTieneMetodo(metodosASM, "metodoPublico");
        assertTieneMetodo(metodosJavassist, "<init>");
        assertTieneMetodo(metodosJavassist, "metodoPrivado");
        assertTieneMetodo(metodosJavassist, "metodoPublico");

        List<ArchivoDeMod.Referencia> referenciasASM = AnalizadorBytecodeASM.analizarReferenciasEnMetodo(mod,
                nombreInterno(MetodosFixture.class), "metodoPrivado", DESCRIPTOR_SIN_ARGUMENTOS);
        List<ArchivoDeMod.Referencia> referenciasJavassist = AnalizadorBytecodeJavassist
                .analizarReferenciasEnMetodo(mod, nombreInterno(MetodosFixture.class), "metodoPrivado",
                        DESCRIPTOR_SIN_ARGUMENTOS);

        assertTieneReferencia(referenciasASM, "metodoObjetivo", true);
        assertTieneReferencia(referenciasASM, "contador", false);
        assertTieneReferencia(referenciasJavassist, "metodoObjetivo", true);
        assertTieneReferencia(referenciasJavassist, "contador", false);

        List<ArchivoDeMod.Referencia> llamadasASM = AnalizadorBytecodeASM.analizarReferenciasAMetodo(mod,
                nombreInterno(MetodosFixture.class), "metodoPrivado", DESCRIPTOR_SIN_ARGUMENTOS);
        List<ArchivoDeMod.Referencia> llamadasJavassist = AnalizadorBytecodeJavassist.analizarReferenciasAMetodo(mod,
                nombreInterno(MetodosFixture.class), "metodoPrivado", DESCRIPTOR_SIN_ARGUMENTOS);

        assertTrue(llamadasASM.stream().anyMatch(r -> "<init>".equals(r.obtenerMetodoOrigen())));
        assertTrue(llamadasASM.stream().anyMatch(r -> "metodoPublico".equals(r.obtenerMetodoOrigen())));
        assertTrue(llamadasJavassist.stream().anyMatch(r -> "<init>".equals(r.obtenerMetodoOrigen())));
        assertTrue(llamadasJavassist.stream().anyMatch(r -> "metodoPublico".equals(r.obtenerMetodoOrigen())));
    }

    @Test
    void ambosBackendsEnumeranCamposYConstantes() throws Exception {
        ArchivoDeMod mod = crearMod(MetodosFixture.class);

        assertTrue(AnalizadorBytecodeASM.analizarCampos(mod, nombreInterno(MetodosFixture.class)).stream()
                .anyMatch(c -> "contador".equals(c.obtenerNombre())));
        assertTrue(AnalizadorBytecodeJavassist.analizarCampos(mod, nombreInterno(MetodosFixture.class)).stream()
                .anyMatch(c -> "contador".equals(c.obtenerNombre())));

        assertTrue(AnalizadorBytecodeASM.analizarConstantesEnMetodo(mod, nombreInterno(MetodosFixture.class),
                "metodoPrivado", DESCRIPTOR_SIN_ARGUMENTOS).stream().anyMatch(c -> Integer.valueOf(1).equals(c.obtenerValor())));
        assertTrue(AnalizadorBytecodeJavassist.analizarConstantesEnMetodo(mod, nombreInterno(MetodosFixture.class),
                "metodoPrivado", DESCRIPTOR_SIN_ARGUMENTOS).stream().anyMatch(c -> Integer.valueOf(1).equals(c.obtenerValor())));
    }

    @Test
    void backendJdk25CoincideConAsmEnMixinsMetodosCamposYReferencias() throws Exception {
        Assumptions.assumeTrue(ArchivoDeMod.JDK25_DISPONIBLE,
                "La API Class-File solo está disponible desde JDK 24");
        ArchivoDeMod modMixin = crearMod(MixinFixture.class);
        ArchivoDeMod modMetodos = crearMod(MetodosFixture.class);

        assertTrue(AnalizadorBytecodeJDK25.esClaseMixin(modMixin, nombreInterno(MixinFixture.class)));
        verificarInfoMixin(AnalizadorBytecodeJDK25.obtenerInfoMixin(modMixin, nombreInterno(MixinFixture.class)));
        assertNull(AnalizadorBytecodeJDK25.obtenerInfoMixin(modMetodos, nombreInterno(MetodosFixture.class)));

        assertEquals(nombresMetodos(AnalizadorBytecodeASM.analizarMetodos(modMetodos,
                nombreInterno(MetodosFixture.class))), nombresMetodos(AnalizadorBytecodeJDK25.analizarMetodos(
                        modMetodos, nombreInterno(MetodosFixture.class))));
        assertEquals(nombresCampos(AnalizadorBytecodeASM.analizarCampos(modMetodos,
                nombreInterno(MetodosFixture.class))), nombresCampos(AnalizadorBytecodeJDK25.analizarCampos(
                        modMetodos, nombreInterno(MetodosFixture.class))));

        List<ArchivoDeMod.Referencia> referencias = AnalizadorBytecodeJDK25.analizarReferenciasEnMetodo(modMetodos,
                nombreInterno(MetodosFixture.class), "metodoPrivado", DESCRIPTOR_SIN_ARGUMENTOS);
        assertTieneReferencia(referencias, "metodoObjetivo", true);
        assertTieneReferencia(referencias, "contador", false);
        assertTrue(AnalizadorBytecodeJDK25.analizarReferenciasAMetodo(modMetodos,
                nombreInterno(MetodosFixture.class), "metodoPrivado", DESCRIPTOR_SIN_ARGUMENTOS).stream()
                .anyMatch(r -> "<init>".equals(r.obtenerMetodoOrigen())));
        assertTrue(AnalizadorBytecodeJDK25.analizarConstantesEnMetodo(modMetodos,
                nombreInterno(MetodosFixture.class), "metodoPrivado", DESCRIPTOR_SIN_ARGUMENTOS).stream()
                .anyMatch(c -> Integer.valueOf(1).equals(c.obtenerValor())));
    }

    @Test
    void backendJdk25ToleraClasesAusentesYBytecodeInvalido() {
        Assumptions.assumeTrue(ArchivoDeMod.JDK25_DISPONIBLE,
                "La API Class-File solo está disponible desde JDK 24");
        ArchivoDeMod mod = crearMod("broken/Class", new byte[] { 1, 2, 3 });

        assertFalse(AnalizadorBytecodeJDK25.esClaseMixin(mod, "missing/Class"));
        assertNull(AnalizadorBytecodeJDK25.obtenerInfoMixin(mod, "missing/Class"));
        assertFalse(AnalizadorBytecodeJDK25.esClaseMixin(mod, "broken/Class"));
        assertNull(AnalizadorBytecodeJDK25.obtenerInfoMixin(mod, "broken/Class"));
        assertTrue(AnalizadorBytecodeJDK25.analizarMetodos(mod, "broken/Class").isEmpty());
    }

    @Test
    void backendJdk25ExtraeNombreDeModuleInfo() {
        Assumptions.assumeTrue(ArchivoDeMod.JDK25_DISPONIBLE,
                "La API Class-File solo está disponible desde JDK 24");
        ClassWriter writer = new ClassWriter(0);
        writer.visit(Opcodes.V9, Opcodes.ACC_MODULE, "module-info", null, null, null);
        writer.visitModule("fixture.mod", 0, null).visitEnd();
        writer.visitEnd();

        assertEquals(Arrays.asList("fixture.mod"), AnalizadorBytecodeJDK25.obtenerNombreModuloInfo(writer.toByteArray()));
    }

    @Test
    void comparaThroughputAsmYApiClassFileDelJdk() throws Exception {
        Assumptions.assumeTrue(ArchivoDeMod.JDK25_DISPONIBLE,
                "La API Class-File solo está disponible desde JDK 24");
        Class<?>[] clases = { AnalizadorBytecodeASM.class, AnalizadorBytecodeJavassist.class,
                ArchivoDeMod.MixinInfo.class, ErrorCargaFatalNeoForge.class };
        ArchivoDeMod mod = crearMod(clases);
        Supplier<Integer> asm = () -> contarMetodos(mod, clases, false);
        Supplier<Integer> jdk = () -> contarMetodos(mod, clases, true);

        int metodos = asm.get();
        assertTrue(metodos > 0);
        assertEquals(metodos, jdk.get());
        for (int i = 0; i < 100; i++) {
            asm.get();
            jdk.get();
        }

        int repeticiones = 200;
        long[] tiemposASM = new long[5];
        long[] tiemposJDK = new long[5];
        for (int ronda = 0; ronda < tiemposASM.length; ronda++) {
            if ((ronda & 1) == 0) {
                tiemposASM[ronda] = medir(asm, repeticiones);
                tiemposJDK[ronda] = medir(jdk, repeticiones);
            } else {
                tiemposJDK[ronda] = medir(jdk, repeticiones);
                tiemposASM[ronda] = medir(asm, repeticiones);
            }
        }
        Arrays.sort(tiemposASM);
        Arrays.sort(tiemposJDK);
        double lecturas = (double) clases.length * repeticiones;
        double opsASM = lecturas * 1000000000.0 / tiemposASM[tiemposASM.length / 2];
        double opsJDK = lecturas * 1000000000.0 / tiemposJDK[tiemposJDK.length / 2];
        String prioridad = opsJDK > opsASM ? "JDK Class-File API" : "ASM";
        System.out.println(String.format(Locale.ROOT,
                "Class-File throughput (%d project classes, %d methods, median of 5 rounds): ASM %.1f parses/s; JDK API %.1f parses/s; faster backend: %s",
                clases.length, metodos, opsASM, opsJDK, prioridad));
    }

    private int contarMetodos(ArchivoDeMod mod, Class<?>[] clases, boolean usarJdk) {
        int total = 0;
        for (Class<?> clase : clases) {
            List<ArchivoDeMod.InfoMetodo> metodos = usarJdk
                    ? AnalizadorBytecodeJDK25.analizarMetodos(mod, nombreInterno(clase))
                    : AnalizadorBytecodeASM.analizarMetodos(mod, nombreInterno(clase));
            total += metodos.size();
        }
        return total;
    }

    private long medir(Supplier<Integer> analizador, int repeticiones) {
        long inicio = System.nanoTime();
        int total = 0;
        for (int i = 0; i < repeticiones; i++) {
            total += analizador.get();
        }
        resultadosDeMedicion = total;
        return System.nanoTime() - inicio;
    }

    private List<String> nombresMetodos(List<ArchivoDeMod.InfoMetodo> metodos) {
        List<String> nombres = new ArrayList<>();
        for (ArchivoDeMod.InfoMetodo metodo : metodos) {
            nombres.add(metodo.obtenerNombre() + metodo.obtenerDescriptor());
        }
        return nombres;
    }

    private List<String> nombresCampos(List<ArchivoDeMod.InfoCampo> campos) {
        List<String> nombres = new ArrayList<>();
        for (ArchivoDeMod.InfoCampo campo : campos) {
            nombres.add(campo.obtenerNombre() + campo.obtenerDescriptor());
        }
        return nombres;
    }

    private void verificarInfoMixin(ArchivoDeMod.MixinInfo info) {
        assertNotNull(info);
        assertEquals(nombrePunto(MixinFixture.class), info.obtenerNombreClase());
        assertEquals("fixture.jar", info.obtenerJarOrigen());
        assertEquals(Arrays.asList("fixture.Target", "fixture.OtherTarget"), info.obtenerTargets());
        assertEquals(Arrays.asList("draw", "tick", "overwrite()V", "shadowed"), info.obtenerTargetsInject());

        List<ArchivoDeMod.MixinMetodoInfo> metodos = info.obtenerMetodosMixin();
        assertEquals(2, metodos.size());
        ArchivoDeMod.MixinMetodoInfo inyectado = metodos.stream().filter(m -> "onDraw".equals(m.obtenerNombre()))
                .findFirst().orElse(null);
        assertNotNull(inyectado);
        assertEquals(Arrays.asList("draw", "tick"), inyectado.obtenerTargets());
        ArchivoDeMod.MixinMetodoInfo sobrescrito = metodos.stream().filter(ArchivoDeMod.MixinMetodoInfo::esOverwrite)
                .findFirst().orElse(null);
        assertNotNull(sobrescrito);
        assertEquals("overwrite", sobrescrito.obtenerNombre());

        List<ArchivoDeMod.MixinCampoInfo> campos = info.obtenerCamposMixin();
        assertEquals(1, campos.size());
        assertEquals("shadowed", campos.get(0).obtenerNombre());
        assertEquals("I", campos.get(0).obtenerDescriptor());
    }

    private void assertTieneMetodo(List<ArchivoDeMod.InfoMetodo> metodos, String nombre) {
        assertTrue(metodos.stream().anyMatch(m -> nombre.equals(m.obtenerNombre())),
                "No se encontró el método " + nombre + " en " + metodos.size() + " resultados");
    }

    private void assertTieneReferencia(List<ArchivoDeMod.Referencia> referencias, String nombre, boolean esMetodo) {
        assertTrue(referencias.stream().anyMatch(r -> nombre.equals(r.obtenerNombre()) && r.esMetodo() == esMetodo),
                "No se encontró la referencia " + nombre);
    }

    private static ArchivoDeMod crearMod(Class<?>... clases) throws IOException {
        Map<String, byte[]> bytecode = new HashMap<>();
        for (Class<?> clase : clases) {
            bytecode.put(nombreInterno(clase), bytesDe(clase));
        }
        return crearMod(bytecode);
    }

    private static ArchivoDeMod crearMod(String nombreClase, byte[] bytes) {
        Map<String, byte[]> clases = new HashMap<>();
        clases.put(nombreClase, bytes);
        return crearMod(clases);
    }

    private static ArchivoDeMod crearMod(Map<String, byte[]> clases) {
        return (ArchivoDeMod) Proxy.newProxyInstance(ArchivoDeMod.class.getClassLoader(),
                new Class<?>[] { ArchivoDeMod.class }, (proxy, metodo, argumentos) -> {
                    switch (metodo.getName()) {
                    case "obtenerBytesClase":
                        return clases.get(argumentos[0]);
                    case "obtenerTodosLosNombresDeClases":
                        return new ArrayList<>(clases.keySet());
                    case "ubicacion":
                        return "fixture.jar";
                    case "toString":
                        return "ArchivoDeMod de prueba";
                    default:
                        throw new UnsupportedOperationException(metodo.getName());
                    }
                });
    }

    private static byte[] bytesDe(Class<?> clase) throws IOException {
        String recurso = "/" + nombreInterno(clase) + ".class";
        try (InputStream entrada = clase.getResourceAsStream(recurso);
                ByteArrayOutputStream salida = new ByteArrayOutputStream()) {
            if (entrada == null) {
                throw new IOException("No se encontró el bytecode de " + clase.getName());
            }
            byte[] buffer = new byte[4096];
            int leidos;
            while ((leidos = entrada.read(buffer)) != -1) {
                salida.write(buffer, 0, leidos);
            }
            return salida.toByteArray();
        }
    }

    private static String nombreInterno(Class<?> clase) {
        return clase.getName().replace('.', '/');
    }

    private static String nombrePunto(Class<?> clase) {
        return clase.getName();
    }

    @Mixin(targets = { "fixture.Target", "fixture/OtherTarget" })
    private static class MixinFixture {
        @Shadow
        private int shadowed;

        @Inject(method = { "draw", "tick" }, at = @At("HEAD"))
        private void onDraw(CallbackInfo callbackInfo) {
            shadowed++;
        }

        @Overwrite
        private void overwrite() {
        }
    }

    private static class MetodosFixture {
        private int contador;

        public MetodosFixture() {
            metodoPrivado();
        }

        private void metodoPrivado() {
            Helper.metodoObjetivo();
            contador++;
        }

        public void metodoPublico() {
            metodoPrivado();
        }
    }

    static class Helper {
        static void metodoObjetivo() {
        }
    }
}