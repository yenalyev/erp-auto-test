# Фактичні результати та докази

```json
{
  "run": "equipment-responsibility-filtered-r8",
  "environment": "ERP dev",
  "summary": {
    "ignored": "0",
    "total": "1",
    "passed": "1",
    "failed": "0",
    "skipped": "0"
  },
  "results": [
    {
      "name": "filteredSelectionUpdatesOnlyMarkedAsset",
      "status": "PASS",
      "duration-ms": "26535",
      "started-at": "2026-12-17T13:45:04 EET",
      "finished-at": "2026-12-17T13:45:30 EET"
    }
  ],
  "configurationFailures": [],
  "cleanup": [
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "cleanup",
      "status": "passed"
    },
    {
      "name": "Cleanup: return temporary use, remove own people, then verified fixture cleanup",
      "status": "passed"
    },
    {
      "name": "Cleanup: власні request/equipment/actors/services/locations; повторні GET",
      "status": "passed"
    },
    {
      "name": "API: cleanup tracked test users",
      "status": "passed"
    },
    {
      "name": "Cleanup власних акторів, одиниць, моделей і локацій з GET",
      "status": "passed"
    },
    {
      "name": "API: cleanup tracked test users",
      "status": "passed"
    },
    {
      "name": "API: cleanup tracked test users",
      "status": "passed"
    },
    {
      "name": "Cleanup test data",
      "status": "passed"
    }
  ],
  "evidence": [
    {
      "name": "Service request cleanup",
      "content": "requests=[], services=[18590, 18591], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-29c5d8f5, locations=[18586, 18587, 18588, 18589], deleted equipment=[4266, 4265, 4264], retained retired history=[], errors=0"
    },
    {
      "name": "Responsible HTTP",
      "content": "{\"changed\":1}"
    }
  ]
}
```
