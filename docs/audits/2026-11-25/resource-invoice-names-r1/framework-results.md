# Framework suite

```json
{
  "counts": {
    "ignored": "0",
    "total": "159",
    "passed": "159",
    "failed": "0",
    "skipped": "0"
  },
  "regressionCompleteness": [
    {
      "name": "allRunnableErpTestsAreRegisteredInRegressionSuite",
      "status": "PASS"
    }
  ],
  "failedConfigurations": []
}
```

Спочатку запуск мав 0 виконаних тестів: після стороннього compile failure бракувало двох .class. Докомпільовано DotEnvLoaderTest та InventorySnapshotContractTest; новий запуск у framework-r2-reports завершився успішно.
