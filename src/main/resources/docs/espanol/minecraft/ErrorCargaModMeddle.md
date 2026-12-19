# Error al cargar un mod de Meddle

## Qué indica

Meddle informa que no pudo cargar una clase de mod o resolver sus dependencias. El mod afectado puede quedar desactivado aunque Minecraft continúe iniciando.

El diagnóstico reconoce estos errores del registro:

- `is missing the following dependencies:`: el registro identifica el mod y las dependencias ausentes.
- `Couldn't load tweak class` o `Couldn't load transformer class`: no se encontró una clase declarada por el mod.
- `Couldn't initialize TweakClass`: el constructor de la clase de tweak lanzó una excepción.

## Cómo investigarlo

1. Instala las dependencias que aparezcan junto al nombre del mod y comprueba que sus versiones sean compatibles.
2. Si se muestra una clase, localiza el JAR que la declara y verifica las entradas `TweakClass` o `TransformerClass` de su manifiesto.
3. Para un error de inicialización, revisa las excepciones inmediatamente anteriores y confirma la compatibilidad con Minecraft y Launchwrapper.
4. Meddle puede imprimir `null` al fallar la carga de un transformador por un error en su propio registro; en ese caso, comprueba manualmente `TransformerClass` en el manifiesto del JAR.