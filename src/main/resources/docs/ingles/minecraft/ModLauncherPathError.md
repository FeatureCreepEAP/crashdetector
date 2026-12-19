# ModLauncher invalid path

## What it indicates

ModLauncher encountered an invalid URI escape while processing a path; the detected stack points to Unix file-URI handling. Paths with special characters or unexpected encoding may prevent startup.

## How to investigate

1. Check the game, launcher, and mod paths shown around the error.
2. As a reversible test, move the instance to a simple path without special characters and try again.
3. If the new path resolves the issue, update the launcher or report it to the relevant project with the stack trace; do not rename system files.