package com.asbestosstar.crashdetector.buscar;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

import com.asbestosstar.crashdetector.CrashDetectorLogger;
import com.asbestosstar.crashdetector.buscar.ArchivoDeMod.MixinCampoInfo;
import com.asbestosstar.crashdetector.buscar.ArchivoDeMod.MixinInfo;
import com.asbestosstar.crashdetector.buscar.ArchivoDeMod.MixinMetodoInfo;
import com.asbestosstar.crashdetector.pruebas.ProbadoPor;

/** Analizador opcional basado en la API Class-File incluida desde JDK 24. */
@ProbadoPor(valor = { "com.asbestosstar.crashdetector.pruebas.PruebaAnalizadoresBytecode" },
		nota = "Cubre el backend opcional basado en la API Class-File del JDK")
public class AnalizadorBytecodeJDK25 {

	private static final String ANOTACION_MIXIN = "org.spongepowered.asm.mixin.Mixin";
	private static final String ANOTACION_INJECT = "org.spongepowered.asm.mixin.injection.Inject";
	private static final String ANOTACION_OVERWRITE = "org.spongepowered.asm.mixin.Overwrite";
	private static final String ANOTACION_SHADOW = "org.spongepowered.asm.mixin.Shadow";
	private static final Api API = Api.crear();

	private AnalizadorBytecodeJDK25() {
	}

	public static boolean esClaseMixin(ArchivoDeMod mod, String nombreClase) {
		byte[] bytes = mod.obtenerBytesClase(nombreClase);
		if (bytes == null || API == null) {
			return false;
		}
		try {
			return buscarAnotacion(parsear(bytes), ANOTACION_MIXIN) != null;
		} catch (Throwable t) {
			CrashDetectorLogger.logException(t);
			return false;
		}
	}

	public static MixinInfo obtenerInfoMixin(ArchivoDeMod mod, String nombreClase) {
		byte[] bytes = mod.obtenerBytesClase(nombreClase);
		if (bytes == null || API == null) {
			return null;
		}
		try {
			Object clase = parsear(bytes);
			Object anotacion = buscarAnotacion(clase, ANOTACION_MIXIN);
			if (anotacion == null) {
				return null;
			}

			List<String> targets = new ArrayList<>();
			agregarTargets(anotacion, "targets", targets, true);
			agregarTargets(anotacion, "value", targets, true);

			List<MixinMetodoInfo> metodos = new ArrayList<>();
			for (Object metodo : lista(llamar(clase, "methods"))) {
				String nombre = utf8(llamar(metodo, "methodName"));
				String descriptor = utf8(llamar(metodo, "methodType"));
				Object inject = buscarAnotacion(metodo, ANOTACION_INJECT);
				if (inject != null) {
					List<String> targetsMetodo = new ArrayList<>();
					agregarTargets(inject, "method", targetsMetodo, false);
					metodos.add(new MixinMetodoInfo(nombre, descriptor, targetsMetodo, false));
				} else if (buscarAnotacion(metodo, ANOTACION_OVERWRITE) != null) {
					metodos.add(new MixinMetodoInfo(nombre, descriptor, new ArrayList<String>(), true));
				}
			}

			List<MixinCampoInfo> campos = new ArrayList<>();
			for (Object campo : lista(llamar(clase, "fields"))) {
				if (buscarAnotacion(campo, ANOTACION_SHADOW) != null) {
					campos.add(new MixinCampoInfo(utf8(llamar(campo, "fieldName")),
							utf8(llamar(campo, "fieldType"))));
				}
			}

			List<String> targetsInject = new ArrayList<>();
			for (MixinMetodoInfo metodo : metodos) {
				for (String target : metodo.obtenerTargets()) {
					agregarSinDuplicados(targetsInject, target);
				}
				if (metodo.esOverwrite()) {
					agregarSinDuplicados(targetsInject, metodo.obtenerNombre() + metodo.obtenerDescriptor());
				}
			}
			for (MixinCampoInfo campo : campos) {
				agregarSinDuplicados(targetsInject, campo.obtenerNombre());
			}

			return new MixinInfo(nombreClase.replace('/', '.'), mod.ubicacion(), targets, metodos, campos, targetsInject,
					new HashMap<String, String>(), new HashMap<String, String>());
		} catch (Throwable t) {
			CrashDetectorLogger.logException(t);
			return null;
		}
	}

	public static List<ArchivoDeMod.InfoMetodo> analizarMetodos(ArchivoDeMod mod, String nombreClase) {
		byte[] bytes = mod.obtenerBytesClase(nombreClase);
		if (bytes == null || API == null) {
			return new ArrayList<>();
		}
		try {
			Object clase = parsear(bytes);
			String origen = nombreInterno(llamar(clase, "thisClass"));
			List<ArchivoDeMod.InfoMetodo> resultados = new ArrayList<>();
			for (Object metodo : lista(llamar(clase, "methods"))) {
				String nombre = utf8(llamar(metodo, "methodName"));
				String descriptor = utf8(llamar(metodo, "methodType"));
				List<ArchivoDeMod.Referencia> metodos = new ArrayList<>();
				List<ArchivoDeMod.Referencia> campos = new ArrayList<>();
				recorrerReferencias(metodo, origen, nombre, descriptor, metodos, campos);
				resultados.add(new ArchivoDeMod.InfoMetodo(nombre, descriptor, metodos, campos));
			}
			return resultados;
		} catch (Throwable t) {
			CrashDetectorLogger.logException(t);
			return new ArrayList<>();
		}
	}

	public static List<ArchivoDeMod.InfoCampo> analizarCampos(ArchivoDeMod mod, String nombreClase) {
		byte[] bytes = mod.obtenerBytesClase(nombreClase);
		if (bytes == null || API == null) {
			return new ArrayList<>();
		}
		try {
			List<ArchivoDeMod.InfoCampo> resultados = new ArrayList<>();
			for (Object campo : lista(llamar(parsear(bytes), "fields"))) {
				resultados.add(new ArchivoDeMod.InfoCampo(utf8(llamar(campo, "fieldName")),
						utf8(llamar(campo, "fieldType"))));
			}
			return resultados;
		} catch (Throwable t) {
			CrashDetectorLogger.logException(t);
			return new ArrayList<>();
		}
	}

	public static List<ArchivoDeMod.Referencia> analizarReferenciasEnMetodo(ArchivoDeMod mod, String nombreClase,
			String nombreMetodo, String descriptor) {
		byte[] bytes = mod.obtenerBytesClase(nombreClase);
		if (bytes == null || API == null) {
			return new ArrayList<>();
		}
		try {
			Object clase = parsear(bytes);
			String origen = nombreInterno(llamar(clase, "thisClass"));
			for (Object metodo : lista(llamar(clase, "methods"))) {
				if (nombreMetodo.equals(utf8(llamar(metodo, "methodName")))
						&& descriptor.equals(utf8(llamar(metodo, "methodType")))) {
					return extraerReferencias(metodo, origen, nombreMetodo, descriptor);
				}
			}
			return new ArrayList<>();
		} catch (Throwable t) {
			CrashDetectorLogger.logException(t);
			return new ArrayList<>();
		}
	}

	public static List<ArchivoDeMod.Referencia> analizarReferenciasAMetodo(ArchivoDeMod mod, String claseObjetivo,
			String metodoObjetivo, String descriptorObjetivo) {
		List<ArchivoDeMod.Referencia> resultados = new ArrayList<>();
		if (API == null) {
			return resultados;
		}
		String objetivoInterno = claseObjetivo.replace('.', '/');
		for (String nombreClase : mod.obtenerTodosLosNombresDeClases()) {
			byte[] bytes = mod.obtenerBytesClase(nombreClase);
			if (bytes == null) {
				continue;
			}
			try {
				Object clase = parsear(bytes);
				String origen = nombreInterno(llamar(clase, "thisClass"));
				for (Object metodo : lista(llamar(clase, "methods"))) {
					String nombre = utf8(llamar(metodo, "methodName"));
					String descriptor = utf8(llamar(metodo, "methodType"));
					for (ArchivoDeMod.Referencia referencia : extraerReferencias(metodo, origen, nombre, descriptor)) {
						if (referencia.esMetodo() && objetivoInterno.equals(referencia.obtenerClase())
								&& metodoObjetivo.equals(referencia.obtenerNombre())
								&& descriptorObjetivo.equals(referencia.obtenerDescriptor())) {
							resultados.add(new ArchivoDeMod.Referencia(objetivoInterno, metodoObjetivo,
									descriptorObjetivo, true, origen, nombre, descriptor));
						}
					}
				}
			} catch (Throwable t) {
				CrashDetectorLogger.logException(t);
			}
		}
		return resultados;
	}

	public static List<ArchivoDeMod.Constante> analizarConstantesEnMetodo(ArchivoDeMod mod, String nombreClase,
			String nombreMetodo, String descriptor) {
		byte[] bytes = mod.obtenerBytesClase(nombreClase);
		if (bytes == null || API == null) {
			return new ArrayList<>();
		}
		try {
			Object clase = parsear(bytes);
			for (Object metodo : lista(llamar(clase, "methods"))) {
				if (!nombreMetodo.equals(utf8(llamar(metodo, "methodName")))
						|| !descriptor.equals(utf8(llamar(metodo, "methodType")))) {
					continue;
				}
				List<ArchivoDeMod.Constante> constantes = new ArrayList<>();
				Optional<?> codigo = (Optional<?>) llamar(metodo, "code");
				if (!codigo.isPresent()) {
					return constantes;
				}
				for (Object elemento : lista(llamar(codigo.get(), "elementList"))) {
					if (API.constantInstruction.isInstance(elemento)) {
						Object valor = llamar(elemento, "constantValue");
						if (valor != null) {
							constantes.add(new ArchivoDeMod.Constante(nombreClase, nombreMetodo, descriptor, valor,
									valor.getClass().getSimpleName()));
						}
					}
				}
				return constantes;
			}
			return new ArrayList<>();
		} catch (Throwable t) {
			CrashDetectorLogger.logException(t);
			return new ArrayList<>();
		}
	}

	public static List<String> obtenerNombreModuloInfo(byte[] classBytes) {
		List<String> resultados = new ArrayList<>();
		if (classBytes == null || API == null) {
			return resultados;
		}
		try {
			Object clase = parsear(classBytes);
			for (Object atributo : lista(llamar(clase, "attributes"))) {
				if ("Module".equals(utf8(llamar(atributo, "attributeName")))) {
					Object nombre = llamar(llamar(atributo, "moduleName"), "name");
					agregarSinDuplicados(resultados, utf8(nombre));
				}
			}
		} catch (Throwable t) {
			CrashDetectorLogger.logException(t);
		}
		return resultados;
	}

	private static List<ArchivoDeMod.Referencia> extraerReferencias(Object metodo, String origen, String nombre,
			String descriptor) throws Exception {
		List<ArchivoDeMod.Referencia> metodos = new ArrayList<>();
		List<ArchivoDeMod.Referencia> campos = new ArrayList<>();
		recorrerReferencias(metodo, origen, nombre, descriptor, metodos, campos);
		metodos.addAll(campos);
		return metodos;
	}

	private static void recorrerReferencias(Object metodo, String origen, String nombre, String descriptor,
			List<ArchivoDeMod.Referencia> metodos, List<ArchivoDeMod.Referencia> campos) throws Exception {
		Optional<?> codigo = (Optional<?>) llamar(metodo, "code");
		if (!codigo.isPresent()) {
			return;
		}
		for (Object elemento : lista(llamar(codigo.get(), "elementList"))) {
			if (API.invokeInstruction.isInstance(elemento)) {
				Object instruccion = llamar(elemento, "method");
				metodos.add(new ArchivoDeMod.Referencia(nombreInterno(llamar(instruccion, "owner")),
						utf8(llamar(instruccion, "name")), utf8(llamar(instruccion, "type")), true, origen, nombre,
						descriptor));
			} else if (API.fieldInstruction.isInstance(elemento)) {
				Object instruccion = llamar(elemento, "field");
				campos.add(new ArchivoDeMod.Referencia(nombreInterno(llamar(instruccion, "owner")),
						utf8(llamar(instruccion, "name")), utf8(llamar(instruccion, "type")), false, origen, nombre,
						descriptor));
			}
		}
	}

	private static Object buscarAnotacion(Object elemento, String nombreAnotacion) throws Exception {
		for (Object atributo : lista(llamar(elemento, "attributes"))) {
			String nombre = utf8(llamar(atributo, "attributeName"));
			if (!"RuntimeVisibleAnnotations".equals(nombre) && !"RuntimeInvisibleAnnotations".equals(nombre)) {
				continue;
			}
			for (Object anotacion : lista(llamar(atributo, "annotations"))) {
				String nombreClase = utf8(llamar(anotacion, "className"));
				if (nombreAnotacion.equals(normalizarNombreAnotacion(nombreClase))) {
					return anotacion;
				}
			}
		}
		return null;
	}

	private static void agregarTargets(Object anotacion, String nombreElemento, List<String> targets,
			boolean normalizarNombresClase)
			throws Exception {
		for (Object elemento : lista(llamar(anotacion, "elements"))) {
			if (nombreElemento.equals(utf8(llamar(elemento, "name")))) {
				agregarValorTarget(llamar(elemento, "value"), targets, normalizarNombresClase);
			}
		}
	}

	private static void agregarValorTarget(Object valor, List<String> targets, boolean normalizarNombresClase)
			throws Exception {
		if (API.annotationArray.isInstance(valor)) {
			for (Object item : lista(llamar(valor, "values"))) {
				agregarValorTarget(item, targets, normalizarNombresClase);
			}
		} else if (API.annotationString.isInstance(valor)) {
			String texto = (String) API.annotationString.getMethod("stringValue").invoke(valor);
			agregarSinDuplicados(targets, normalizarNombresClase ? texto.replace('/', '.') : texto);
		} else if (API.annotationClass.isInstance(valor)) {
			Object className = API.annotationClass.getMethod("className").invoke(valor);
			agregarSinDuplicados(targets, normalizarNombreClase(utf8(className)));
		}
	}

	private static String normalizarNombreAnotacion(String nombre) {
		String resultado = nombre;
		if (resultado.startsWith("L") && resultado.endsWith(";")) {
			resultado = resultado.substring(1, resultado.length() - 1);
		}
		return resultado.replace('/', '.');
	}

	private static String normalizarNombreClase(String nombre) {
		String resultado = nombre;
		if (resultado.startsWith("L") && resultado.endsWith(";")) {
			resultado = resultado.substring(1, resultado.length() - 1);
		}
		return resultado.replace('/', '.');
	}

	private static void agregarSinDuplicados(List<String> valores, String valor) {
		if (valor != null) {
			String limpio = valor.trim();
			if (!limpio.isEmpty() && !valores.contains(limpio)) {
				valores.add(limpio);
			}
		}
	}

	private static String nombreInterno(Object classEntry) throws Exception {
		return (String) llamar(classEntry, "asInternalName");
	}

	private static String utf8(Object entrada) throws Exception {
		return (String) llamar(entrada, "stringValue");
	}

	private static List<Object> lista(Object valor) {
		@SuppressWarnings("unchecked")
		List<Object> resultados = (List<Object>) valor;
		return resultados;
	}

	private static Object parsear(byte[] bytes) throws Exception {
		if (API == null) {
			throw new IllegalStateException("La API Class-File del JDK no está disponible");
		}
		try {
			return API.parse.invoke(API.classFile, bytes);
		} catch (InvocationTargetException e) {
			Throwable causa = e.getCause();
			if (causa instanceof Exception) {
				throw (Exception) causa;
			}
			if (causa instanceof Error) {
				throw (Error) causa;
			}
			throw new Exception(causa);
		}
	}

	private static Object llamar(Object objeto, String nombre) throws Exception {
		if (objeto == null) {
			throw new IllegalArgumentException("No se puede invocar " + nombre + " en null");
		}
		String clave = objeto.getClass().getName() + '#' + nombre;
		Method metodo = API.metodos.get(clave);
		if (metodo == null) {
			metodo = buscarMetodoInterfaz(objeto.getClass(), nombre);
			Method previo = API.metodos.putIfAbsent(clave, metodo);
			if (previo != null) {
				metodo = previo;
			}
		}
		try {
			return metodo.invoke(objeto);
		} catch (InvocationTargetException e) {
			Throwable causa = e.getCause();
			if (causa instanceof Exception) {
				throw (Exception) causa;
			}
			if (causa instanceof Error) {
				throw (Error) causa;
			}
			throw new Exception(causa);
		}
	}

	private static Method buscarMetodoInterfaz(Class<?> clase, String nombre) throws NoSuchMethodException {
		if (API != null) {
			if (API.annotationArray.isAssignableFrom(clase)) {
				return API.annotationArray.getMethod(nombre);
			}
			if (API.annotationString.isAssignableFrom(clase)) {
				return API.annotationString.getMethod(nombre);
			}
			if (API.annotationClass.isAssignableFrom(clase)) {
				return API.annotationClass.getMethod(nombre);
			}
		}
		for (Class<?> interfaz : clase.getInterfaces()) {
			try {
				return interfaz.getMethod(nombre);
			} catch (NoSuchMethodException e) {
				try {
					return buscarMetodoInterfaz(interfaz, nombre);
				} catch (NoSuchMethodException ignorada) {
					// Probar las otras interfaces implementadas.
				}
			}
		}
		Class<?> padre = clase.getSuperclass();
		if (padre != null) {
			return buscarMetodoInterfaz(padre, nombre);
		}
		throw new NoSuchMethodException(clase.getName() + '.' + nombre);
	}

	private static final class Api {
		private final Object classFile;
		private final Method parse;
		private final Class<?> invokeInstruction;
		private final Class<?> fieldInstruction;
		private final Class<?> constantInstruction;
		private final Class<?> annotationArray;
		private final Class<?> annotationString;
		private final Class<?> annotationClass;
		private final Map<String, Method> metodos = new ConcurrentHashMap<>();

		private Api(Object classFile, Method parse, Class<?> invokeInstruction, Class<?> fieldInstruction,
				Class<?> constantInstruction, Class<?> annotationArray, Class<?> annotationString,
				Class<?> annotationClass) {
			this.classFile = classFile;
			this.parse = parse;
			this.invokeInstruction = invokeInstruction;
			this.fieldInstruction = fieldInstruction;
			this.constantInstruction = constantInstruction;
			this.annotationArray = annotationArray;
			this.annotationString = annotationString;
			this.annotationClass = annotationClass;
		}

		private static Api crear() {
			try {
				Class<?> classFileType = Class.forName("java.lang.classfile.ClassFile", false,
						AnalizadorBytecodeJDK25.class.getClassLoader());
				Object classFile = classFileType.getMethod("of").invoke(null);
				return new Api(classFile, classFileType.getMethod("parse", byte[].class),
						Class.forName("java.lang.classfile.instruction.InvokeInstruction"),
						Class.forName("java.lang.classfile.instruction.FieldInstruction"),
						Class.forName("java.lang.classfile.instruction.ConstantInstruction"),
						Class.forName("java.lang.classfile.AnnotationValue$OfArray"),
						Class.forName("java.lang.classfile.AnnotationValue$OfString"),
						Class.forName("java.lang.classfile.AnnotationValue$OfClass"));
			} catch (Throwable e) {
				return null;
			}
		}
	}
}