### Incompatibilidad de versiones entre BigWater y Sodium

La verificación `conflicto_incompatibilidad_bigwater_sodium` detecta el fallo concreto en el que el renderizador de fluidos de Sodium intenta llamar un método que no existe en la versión cargada de su API:

```text
java.lang.NoSuchMethodError: 'float net.caffeinemc.mods.sodium.client.model.quad.ModelQuadView.getTexU(int)'
```

El trazo también muestra un redirect Mixin de BigWater dentro de `DefaultFluidRenderer` de Sodium. Esto indica que las versiones instaladas no concuerdan en la API de renderizado de cuadriláteros; el juego termina fallando al construir la geometría de fluidos o chunks. El mensaje no demuestra por sí solo cuál de los dos mods está desactualizado ni cuál versión es la responsable.

### Qué hacer

1. Comprueba las notas de versión y las versiones de Minecraft compatibles de **BigWater** y **Sodium**.
2. Instala una combinación de versiones que declare compatibilidad mutua y que corresponda a tu versión de Minecraft. No basta con que cada mod funcione por separado.
3. Si no encuentras una combinación compatible, prueba temporalmente sin BigWater para confirmar el conflicto; después informa a sus autores las versiones exactas de ambos mods y el error `getTexU(int)`.
4. No descargues versiones para otra versión de Minecraft ni reemplaces bibliotecas de Sodium manualmente.