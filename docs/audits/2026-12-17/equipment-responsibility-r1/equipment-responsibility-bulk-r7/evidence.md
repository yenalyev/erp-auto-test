# Фактичні результати та докази

```json
{
  "run": "equipment-responsibility-bulk-r7",
  "environment": "ERP dev",
  "summary": {
    "ignored": "0",
    "total": "1",
    "passed": "0",
    "failed": "1",
    "skipped": "0"
  },
  "results": [
    {
      "name": "serviceBulkHasResponsibleAndMixedWarning",
      "status": "FAIL",
      "duration-ms": "30751",
      "started-at": "2026-12-17T13:38:16 EET",
      "finished-at": "2026-12-17T13:38:47 EET",
      "message": "Locator expected to be visible\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName(\"Редагувати вибране\").setExact(true))"
    }
  ],
  "configurationFailures": [],
  "cleanup": [
    {
      "name": "API: cleanup tracked test users",
      "status": "passed"
    },
    {
      "name": "Cleanup test data",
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
    }
  ],
  "evidence": [
    {
      "name": "Service assets — before selected bulk edit",
      "file": "artifacts/62effa0f-1f10-41de-8a95-c7f3960c910f-attachment.png"
    },
    {
      "name": "Service assets — selected unit before bulk edit",
      "file": "artifacts/184b9506-1c5a-4090-897b-966cf8dfd370-attachment.png"
    },
    {
      "name": "TC-EQU-RESP-UI-001 - failure",
      "file": "artifacts/a58ff132-9434-4b00-a054-4f0134cc1af0-attachment.png"
    },
    {
      "name": "Service request cleanup",
      "content": "requests=[], services=[18573, 18574], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-b5ff7429, locations=[18569, 18570, 18571, 18572], deleted equipment=[4263, 4262], retained retired history=[], errors=0"
    }
  ]
}
```
