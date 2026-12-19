# Fabric no pudo iniciar Minecraft

`Failed to start Minecraft!` indica que Fabric no pudo invocar correctamente el punto de entrada del juego. Es un resultado fatal del arranque; el error más profundo puede proceder de Minecraft, un mod, el cargador o el entorno Java.

## Qué hacer

- Sigue la cadena de excepciones hasta la causa más profunda y revisa los primeros marcos de código ajeno a Java.
- Si el registro identifica un mod, comprueba su compatibilidad con las versiones instaladas; no culpes a Fabric solo porque aparezca en la traza.
- Verifica que la versión de Java sea compatible con Minecraft y que las dependencias de Fabric estén completas.
- Comparte `latest.log` y el informe de error completos si no se identifica una causa.