# Excepción de un plugin durante un hook de HMod

## Qué indica

Un plugin lanzó una excepción mientras procesaba un hook o evento. HMod captura el fallo y el servidor puede continuar, pero la función del plugin afectada podría no ejecutarse correctamente.

## Cómo investigarlo

1. Usa el nombre del hook y la excepción del registro para localizar el método y el plugin responsable.
2. Actualiza el plugin a una versión compatible con HMod y el servidor; informa al autor con el stacktrace si el error se repite.
3. Considera desactivar temporalmente solo ese plugin si el fallo afecta la estabilidad o la función del servidor.