# Clases de mod y metadatos de Forge inconsistentes

## Qué indica

Forge encontró clases o declaraciones de mod que no coinciden con `mods.toml`: puede faltar una clase declarada, o puede haber clases de mod sin su metadato correspondiente. El registro puede incluir las clases o los IDs afectados.

## Cómo investigarlo

1. Revisa las clases e IDs que aparecen después del mensaje de error y localiza el JAR implicado.
2. Vuelve a descargar o actualiza ese mod para que el JAR y `META-INF/mods.toml` pertenezcan a la misma compilación.
3. Si desarrollas el mod, comprueba que cada clase `@Mod` y cada ID declarado coincidan.

No combines archivos de compilaciones diferentes ni renombres clases dentro del JAR.