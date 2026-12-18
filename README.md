# QA76m First Selenide Project

Cucumber + Selenide login scenario for [sconto.de](https://www.sconto.de/).

Account data is not stored in the repository. The login step reads it at runtime from environment variables, or from system properties with the same names when the environment variable is unset. Blank values are rejected. There is no default account.

## Required variables

| Name | Purpose |
| --- | --- |
| `SCONTO_EMAIL` | Login email |
| `SCONTO_PASSWORD` | Login password |
| `SCONTO_DISPLAY_NAME` | Name shown in the header after a successful login |

Use your own test account. Do not commit the values.

```bash
export SCONTO_EMAIL=user@example.com
export SCONTO_PASSWORD='your-password'
export SCONTO_DISPLAY_NAME='Your Name'
./gradlew test
```

The same names work as JVM system properties. Gradle forwards them into the test JVM:

```bash
./gradlew test \
  -DSCONTO_EMAIL=user@example.com \
  -DSCONTO_PASSWORD='your-password' \
  -DSCONTO_DISPLAY_NAME='Your Name'
```

In IntelliJ, set the variables in the run configuration environment, or add `-DSCONTO_EMAIL=...` (and the other two keys) to VM options.

If a variable is missing, the login step fails with `IllegalStateException` and names the missing key. The value itself is not written to the error.
