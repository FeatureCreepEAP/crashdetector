# Fallo de inicialización de un mod de Fabric

Fabric no pudo ejecutar un entrypoint de un mod durante la inicialización. El ID que aparece después de `provided by` es el proveedor que Fabric relacionó con el fallo; la excepción interna explica qué componente falló. Puede impedir que el juego termine de arrancar.

## Qué hacer

- Revisa `latest.log` desde el primer `Caused by` para identificar la clase o dependencia que falló.
- Comprueba la compatibilidad del mod indicado con las versiones de Minecraft, Fabric Loader y Fabric API.
- Actualiza o retira temporalmente el mod indicado para confirmar si el arranque se recupera.
- Si la excepción señala otro mod o una dependencia, revisa también ese componente; no atribuyas el error solo al entrypoint.