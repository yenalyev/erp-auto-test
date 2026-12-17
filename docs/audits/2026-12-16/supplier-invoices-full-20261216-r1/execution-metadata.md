# Full suite execution metadata

```json
{
  "erpEnvironment": "dev",
  "backend": "https://dev.cukerochka.sbs/server",
  "ui": "https://dev.cukerochka.sbs",
  "suite": "supplier-invoices",
  "groupsFilter": null,
  "methodFilter": null,
  "tcmScopeFilter": null,
  "totalMavenTime": "22:04 min",
  "finishedAt": "2026-12-16T12:49:18+02:00",
  "mavenExitCode": 1,
  "compilation": [
    "Compiling 701 source files with javac [debug parameters target 21] to target\\supplier-invoices-full-build-20261216-r1\\classes",
    "Compiling 520 source files with javac [debug parameters target 21] to target\\supplier-invoices-full-build-20261216-r1\\test-classes"
  ],
  "freshUiEditorCheckInBytecode": true
}
```

```powershell
mvn test -Denv=dev -Dsuite=supplier-invoices -Dtcm.enabled=false -Dsuite.artifact.sweep=false -Dtest.output.directory=target/supplier-invoices-full-build-20261216-r1 -Dsurefire.reportsDirectory=target/supplier-invoices-full-20261216-r1-surefire -Dallure.results.directory=target/supplier-invoices-full-20261216-r1-allure
```
