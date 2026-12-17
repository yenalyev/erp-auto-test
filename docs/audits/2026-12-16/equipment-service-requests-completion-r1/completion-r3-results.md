# Execution evidence

```json
{
  "label": "completion-r3",
  "source": "target\\equipment-service-requests-completion-r3",
  "totals": {
    "ignored": "0",
    "total": "1",
    "passed": "0",
    "failed": "1",
    "skipped": "0"
  },
  "configurationFailures": [],
  "cleanup": [
    {
      "name": "cleanup",
      "status": "PASS",
      "message": ""
    },
    {
      "name": "globalTeardown",
      "status": "PASS",
      "message": ""
    }
  ],
  "tests": [
    {
      "testCaseId": "TC-EQU-SREQ-API-019",
      "status": "FAIL",
      "durationMs": 14,
      "executedAt": "2026-12-16T16:05:04",
      "errorMessage": "Помилка парсера Markdown recovery manifest у тестовій фікстурі до виконання transfer. Виправлено; повтор completion-r4. Cleanup цього виконання перевіряється окремо.\nIndex 1 out of bounds for length 1",
      "name": "[TC-EQU-SREQ-API-019] transferAndExplicitOwnerChangeToBRemoveEffectiveOwnershipOfA",
      "allureStatus": "broken",
      "screenshots": [],
      "attachments": []
    }
  ],
  "cleanupAttachments": [
    {
      "name": "Service request cleanup",
      "content": "requests=[], services=[17900, 17901], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-e5367e4d, locations=[17896, 17897, 17898, 17899], deleted equipment=[], retained retired history=[], errors=0"
    }
  ]
}
```
