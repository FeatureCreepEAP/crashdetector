# HMod MySQL connection error

## What it indicates

HMod could not obtain a connection to its configured MySQL database. Features that depend on the database, such as groups and player data, may fail even if the server keeps running.

## How to investigate

1. Confirm that MySQL is available and that HMod points to the correct host, port, and database.
2. Check the credentials and configured JDBC driver; do not share passwords in logs or public reports.
3. Review the `SQLException` details in the log; restore the database from a safe backup if there are also signs of corruption.