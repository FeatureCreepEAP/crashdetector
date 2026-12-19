# Fatal JVM error

## What it indicates

The header `A fatal error has been detected by the Java Runtime Environment` indicates that the Java virtual machine terminated fatally and may have produced a native report. This diagnosis is generic and does not attribute the cause to a mod.

The header alone does not identify whether the source was the JVM, a native library, a driver, or an interaction with the game. The report's `Problematic frame` section and stack trace are needed to investigate the cause.

## How to investigate

1. Preserve the `hs_err_pid*.log` report and review `Problematic frame`, the current thread, and JVM arguments.
2. Check the Java, Minecraft, loader, and implicated native-library versions.
3. In a copy of the instance, retry startup without changing several components at once and keep the full report.
4. Do not attribute the failure to a specific mod based only on this header.