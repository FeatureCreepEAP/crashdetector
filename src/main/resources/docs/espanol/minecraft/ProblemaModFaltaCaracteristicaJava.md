# Mod con requisito de Java no cumplido

## Qué indica

El cargador de mods detiene el arranque cuando una característica de la máquina virtual
(habitualmente `javaVersion`) no está dentro del rango que el mod exige. El registro
muestra dos líneas parecidas a estas:

```
Cobblemon (cobblemon) is missing a feature it requires to run
It requires javaVersion 21 or above, and below 21.999999 but 25.0.5 is available
```

La comprobación lee el nombre del mod, su identificador, la característica, la versión
mínima, la versión máxima y la versión disponible **directamente de la consola**: no hay
números escritos de antemano, por lo que también funciona con requisitos distintos
(por ejemplo `javaVersion 17` o un Java más antiguo que el pedido).

## Cómo investigarlo

1. Compara la versión de Java disponible con el rango que exige el mod.
2. Instala una versión de Java dentro del rango (normalmente la indicada como mínima) o
   selecciona ese Java en el lanzador de la instancia.
3. Si el mod no tiene una versión compatible con tu Java, actualízalo o retíralo de la
   carpeta `mods` y vuelve a iniciar.
4. Conserva los mods obligatorios y repite el arranque para confirmar que el aviso ya no
   aparece.
