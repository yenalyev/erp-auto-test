# Framework та suite completeness

```json
{
  "run": "personal-provider-20261217-framework-r2",
  "testng": {
    "ignored": "0",
    "total": "193",
    "passed": "193",
    "failed": "0",
    "skipped": "0"
  },
  "configurationFailuresOrSkips": [],
  "completeness": [
    {
      "name": "com.erp.tests.framework.RegressionSuiteCompletenessTest",
      "methods": [
        {
          "name": "allRunnableErpTestsAreRegisteredInRegressionSuite",
          "status": "PASS"
        }
      ]
    }
  ],
  "mavenExitCode": 0,
  "command": "powershell -NoProfile -ExecutionPolicy Bypass -File scripts/run_equipment_provider_dev.ps1 -RunId personal-provider-20261217-framework-r2 -Suite framework"
}
```
