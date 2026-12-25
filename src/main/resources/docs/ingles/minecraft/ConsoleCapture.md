# Console capture recovery

Crash Detector installs capture for `System.out` and `System.err` at startup. If another mod replaces those streams later, Crash Detector does not wrap the replacements or require the mod to register. If the mod forwards to Crash Detector's previous stream, the forwarded output still reaches live capture. If it does not forward, its direct writes are not captured through that route.

Every five seconds, a background watcher checks the root Log4j2 appender. If capture is disconnected because the appender was removed or stopped, or because Log4j2 was reconfigured, the watcher tries to reconnect it within the same context. It does not follow a different context or replace another active appender with the same name. Messages that never reached capture cannot be recovered retroactively.
