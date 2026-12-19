# Fabric dependency-override parsing error

`Error parsing dependency overrides!` means Fabric could not parse dependency overrides and aborted mod loading. The configuration is stored in `config/fabric_loader_dependencies.json` inside the game instance folder; this does not necessarily mean a mod itself failed.

## What to do

- Open `config/fabric_loader_dependencies.json` and validate its JSON syntax, mod IDs, and dependency rules.
- If you did not configure overrides, move the file out of `config` as a test; back it up first if the modpack depends on it.
- If the file is valid, review nearby `latest.log` lines to identify the rule Fabric could not apply.
- Share the file (with private data removed) and complete log if the error continues.