# M3L does not recognize the operating system

## What it indicates

The installer log identifies a platform that M3L does not recognize. This is a warning: the installer may continue, but choosing incorrect paths or native files can cause problems on that system.

## How to investigate

1. Check the operating-system value shown in the log and confirm that it matches your platform.
2. Look for an M3L release or guide that explicitly supports that system; report it to the project if it is not recognized.
3. Do not force `os.name` as a general workaround: Java may then select incompatible native libraries.