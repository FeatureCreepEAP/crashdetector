# Error al analizar sobrescrituras de dependencias de Fabric

`Error parsing dependency overrides!` significa que Fabric no pudo analizar las sobrescrituras de dependencias y abortó la carga de mods. La configuración se guarda en `config/fabric_loader_dependencies.json` dentro de la carpeta de la instancia; no es necesariamente un fallo de un mod.

## Qué hacer

- Abre `config/fabric_loader_dependencies.json` y valida su sintaxis JSON, los IDs de mod y las reglas de dependencias.
- Si no configuraste sobrescrituras, mueve el archivo fuera de la carpeta `config` como prueba; haz una copia antes si el modpack lo necesita.
- Si el archivo es válido, revisa las líneas cercanas en `latest.log` para localizar la regla que Fabric no pudo aplicar.
- Comparte el archivo (sin datos privados) y el registro completo si el error continúa.