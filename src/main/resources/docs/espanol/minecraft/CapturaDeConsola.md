# Recuperación de la captura de consola

Crash Detector instala la captura de `System.out` y `System.err` al inicializarse. Si otro mod sustituye esos flujos más tarde, Crash Detector no los vuelve a envolver ni exige que el mod se registre. Si el mod reenvía al flujo anterior de Crash Detector, la salida reenviada sigue llegando a la captura en vivo. Si no reenvía, sus escrituras directas no se capturan por esa vía.

Cada cinco segundos, un vigilante en segundo plano comprueba el appender raíz de Log4j2. Si la captura se desconecta después de que se quite o detenga el appender o se reconfigure Log4j2, intenta reconectarla dentro del mismo contexto. No sigue a otro contexto ni sustituye un appender ajeno activo con el mismo nombre. Los mensajes que no llegaron a la captura no se recuperan retroactivamente.
