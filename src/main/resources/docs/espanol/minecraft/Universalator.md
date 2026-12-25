# Universalator

Universalator ayuda a identificar mods que podrían ser exclusivos del cliente antes de preparar una instancia para un servidor. El escaneo no cambia ningún archivo.

1. Pulsa el botón de escaneo para revisar los JAR de las carpetas de mods de la instancia.
2. Selecciona uno o varios candidatos. El informe muestra la ruta y los motivos de cada sugerencia. Una declaración de entorno de cliente en los metadatos de Fabric o Quilt es una señal más sólida que una coincidencia de nombre. Comprueba la documentación y las dependencias del mod antes de moverlo. Una lista vacía no garantiza que todos los mods sean compatibles con servidores.
3. Si quieres retirar los archivos seleccionados, revísalos en el cuadro de confirmación y acepta el traslado. Los archivos se guardan en `universalator_eliminados` dentro de la carpeta de datos de Crash Detector, sin sobrescribir respaldos anteriores. Para restaurar un archivo, devuélvelo a su carpeta de mods original y recupera su nombre original si se le añadió un prefijo numérico.

En la variante Jelly Stara, la ilustración permanece fija detrás del informe mientras se desplaza el texto.
