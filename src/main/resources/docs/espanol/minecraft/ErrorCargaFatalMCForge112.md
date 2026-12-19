# Error fatal al cargar mods en Forge 1.12

## Qué indica

Forge 1.12 informó explícitamente que un mod lanzó una excepción personalizada y que el juego se detendría. El mensaje identifica el tipo de fallo, pero no basta para decidir qué mod lo causó.

## Cómo investigarlo

1. Revisa la excepción y los bloques `Caused by:` cercanos para encontrar el error lanzado por el mod.
2. Si el registro identifica un mod, clase o JAR, comprueba su compatibilidad con Minecraft, Forge y los demás mods.
3. Prueba a retirar o actualizar el componente identificado; conserva el registro completo si no se identifica el origen.

La comprobación solo reconoce el mensaje de excepción personalizada. Los resúmenes genéricos de carga fallida o de eventos de inicio no activan este diagnóstico.