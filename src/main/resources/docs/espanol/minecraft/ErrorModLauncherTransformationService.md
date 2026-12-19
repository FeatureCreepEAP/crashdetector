# Proveedor de transformación de ModLauncher no pudo iniciarse

## Qué indica

ModLauncher no pudo instanciar un proveedor de `ITransformationService`. El registro puede incluir el nombre de la clase proveedora, que permite identificar el mod o servicio que revisar; el error puede detener el arranque.

## Cómo investigarlo

1. Comprueba el nombre del proveedor mostrado y busca su excepción de causa en las líneas siguientes.
2. Verifica que el JAR que lo contiene y sus dependencias sean compatibles con las versiones instaladas de Forge/ModLauncher y Minecraft.
3. Actualiza o retira el mod que aporta el proveedor; informa al autor con la clase y el stacktrace completos si continúa fallando.