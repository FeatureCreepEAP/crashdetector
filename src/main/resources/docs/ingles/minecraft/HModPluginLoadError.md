# HMod plugin load error

## What it indicates

HMod could not find a plugin JAR or an exception occurred while loading it. The diagnostic may name the plugin or file; that plugin may remain disabled even if the server continues.

## How to investigate

1. Check that the named JAR exists in `plugins/`, is readable, and came from a trusted source.
2. Review the related exception for a missing class or dependency and confirm compatibility with the HMod and server versions.
3. Update or remove only the affected plugin, then restart to test.