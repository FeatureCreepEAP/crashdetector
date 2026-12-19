# Error fatal durante el arranque de ModLauncher

## Qué indica

Una excepción fatal llegó a `Launcher.run`, `Launcher.main` o al constructor de ModLauncher. Esto confirma que el lanzamiento se interrumpió, pero no que ModLauncher sea la causa raíz: el error puede originarse en un mod, Forge, Minecraft o un servicio del cargador.

El diagnóstico requiere que el registro incluya tanto la excepción como el marco correspondiente de ModLauncher. Los fallos concretos de servicios, rutas y mods duplicados también pueden tener diagnósticos más específicos.

## Cómo investigarlo

1. Revisa la primera excepción y todos los bloques `Caused by:` cercanos al enlace del registro; la causa más profunda suele ser más informativa.
2. Si el registro nombra un mod, proveedor o archivo, identifica el JAR que lo contiene y comprueba su compatibilidad con las versiones instaladas.
3. Comprueba que el servicio o el objetivo de lanzamiento requerido esté instalado y sea compatible con Minecraft, ModLauncher y el cargador.
4. Si el registro no identifica la causa, comparte el registro completo y el informe de error con el autor del mod o del cargador.