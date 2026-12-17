# Фактичні результати та докази

```json
{
  "run": "equipment-responsibility-ui-r6",
  "environment": "ERP dev",
  "summary": {
    "ignored": "0",
    "total": "2",
    "passed": "0",
    "failed": "2",
    "skipped": "0"
  },
  "results": [
    {
      "name": "serviceBulkHasResponsibleAndMixedWarning",
      "status": "FAIL",
      "duration-ms": "26709",
      "started-at": "2026-12-17T13:36:18 EET",
      "finished-at": "2026-12-17T13:36:45 EET",
      "message": "Locator expected to be visible\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName(\"Редагувати вибране\").setExact(true))"
    },
    {
      "name": "serviceCanOpenNewPersonRequestForm",
      "status": "FAIL",
      "duration-ms": "20533",
      "started-at": "2026-12-17T13:37:08 EET",
      "finished-at": "2026-12-17T13:37:28 EET",
      "message": "Locator expected to be visible\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for getByText(Pattern.compile(\"Запит на нову особу\"))"
    }
  ],
  "configurationFailures": [],
  "cleanup": [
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
    },
    {
      "name": "Cleanup test data",
      "status": "passed"
    },
    {
      "name": "API: cleanup tracked test users",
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
      "name": "Cleanup test data",
      "status": "passed"
    }
  ],
  "evidence": [
    {
      "name": "Service request cleanup",
      "content": "requests=[], services=[18567, 18568], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-859afafd, locations=[18563, 18564, 18565, 18566], deleted equipment=[4261], retained retired history=[], errors=0"
    },
    {
      "name": "TC-EQU-RESP-UI-005 — new person request entry",
      "file": "artifacts/3872541e-b1d8-49a1-813c-fb3fb33022d3-attachment.png"
    },
    {
      "name": "TC-EQU-RESP-UI-005 - failure",
      "file": "artifacts/788647f2-c33e-4f72-b12f-08a22114c77b-attachment.png"
    },
    {
      "name": "Service assets — before selected bulk edit",
      "file": "artifacts/9d67e057-de0b-4eb2-874d-ad07a1bfdea1-attachment.png"
    },
    {
      "name": "TC-EQU-RESP-UI-001 - failure",
      "file": "artifacts/f8810874-5612-4edc-9686-6a6f78ffa56d-attachment.png"
    },
    {
      "name": "Service request cleanup",
      "content": "requests=[], services=[18561, 18562], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-da358f10, locations=[18557, 18558, 18559, 18560], deleted equipment=[4260, 4259], retained retired history=[], errors=0"
    }
  ]
}
```
