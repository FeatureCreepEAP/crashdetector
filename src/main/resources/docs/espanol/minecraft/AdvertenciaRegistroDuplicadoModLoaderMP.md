# Registro duplicado en ModLoaderMP

## Qué indica

Dos registros de GUI o entidad usan el mismo identificador, o un identificador de entidad supera el rango admitido. ModLoaderMP puede continuar, pero el registro duplicado o inválido no funcionará.

## Cómo investigarlo

1. Revisa el contexto del aviso para determinar si corresponde a una GUI o entidad y qué mods la registran.
2. Actualiza los mods implicados a versiones compatibles; si el aviso aparece con ambos, informa a sus autores del conflicto de identificadores.
3. Trata esto como una advertencia localizada, salvo que el registro muestre además un fallo fatal.