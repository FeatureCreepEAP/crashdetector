# Ruta no válida para ModLauncher

## Qué indica

ModLauncher encontró un escape de URI no válido al procesar una ruta; en el caso detectado, el stacktrace apunta al manejo de URI de archivos de Unix. Rutas con caracteres especiales o codificación inesperada pueden impedir el arranque.

## Cómo investigarlo

1. Revisa las rutas del juego, del launcher y de los mods que aparecen alrededor del error.
2. Como prueba reversible, mueve la instancia a una ruta sencilla sin caracteres especiales y vuelve a iniciar.
3. Si la ruta nueva resuelve el problema, actualiza el launcher o informa al proyecto correspondiente con el stacktrace; no renombres archivos del sistema.