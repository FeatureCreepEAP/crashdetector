# Canary/Neptune command error

## What it indicates

Canary/Neptune could not register or set up a command. A parent command may be missing, a command may be duplicated, or system command registration may have failed.

## How to investigate

1. Look for the command name and registering plugins in the surrounding log lines.
2. Check command-name conflicts and command dependencies; update plugins that use the command API.
3. If a system command is involved, check server plugins and configuration before manually changing registrations.