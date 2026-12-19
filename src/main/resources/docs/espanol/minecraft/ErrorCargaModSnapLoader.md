# Error al cargar un mod de SnapLoader

## Qué indica

SnapLoader informa que no pudo cargar una clase de tweak o resolver las dependencias de un mod. El mod afectado puede quedar desactivado aunque Minecraft continúe iniciando.

El diagnóstico reconoce estos errores del registro:

- `is missing the following dependencies:`: el registro identifica el mod y las dependencias ausentes.
- `Couldn't load tweak class`: no se encontró la clase de tweak declarada por el mod.
- `Couldn't initialize TweakClass`: el constructor de la clase de tweak lanzó una excepción.

## Cómo investigarlo

1. Instala las dependencias que aparezcan junto al nombre del mod y verifica que sus versiones sean compatibles.
2. Comprueba que los JAR de los mods estén en la carpeta `snapmod/` que utiliza SnapLoader.
3. Si se muestra una clase, revisa el manifiesto del JAR y confirma que la clase de tweak exista y sea compatible con Minecraft y Launchwrapper.
4. Para un error de inicialización, revisa las excepciones inmediatamente anteriores para encontrar la causa original.