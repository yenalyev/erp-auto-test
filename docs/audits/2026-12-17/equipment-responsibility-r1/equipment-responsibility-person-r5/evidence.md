# Фактичні результати та докази

```json
{
  "run": "equipment-responsibility-person-r5",
  "environment": "ERP dev",
  "summary": {
    "ignored": "0",
    "total": "2",
    "passed": "2",
    "failed": "0",
    "skipped": "0"
  },
  "results": [
    {
      "name": "onlyOwnerAndAdminCreatePeople",
      "status": "PASS",
      "duration-ms": "28579",
      "started-at": "2026-12-17T13:30:56 EET",
      "finished-at": "2026-12-17T13:31:25 EET"
    },
    {
      "name": "serviceCannotSetResponsibleOnUnmarkedAsset",
      "status": "PASS",
      "duration-ms": "15707",
      "started-at": "2026-12-17T13:31:47 EET",
      "finished-at": "2026-12-17T13:32:02 EET"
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
      "name": "API: cleanup tracked test users",
      "status": "passed"
    }
  ],
  "evidence": [
    {
      "name": "Service request cleanup",
      "content": "requests=[], services=[18535, 18536], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-fed06550, locations=[18531, 18532, 18533, 18534], deleted equipment=[], retained retired history=[], errors=0"
    },
    {
      "name": "Responsible HTTP",
      "content": "{\"field\":null,\"messages\":[\"Майно не належить службі\"]}"
    },
    {
      "name": "Person creation HTTP",
      "content": "Access Denied"
    },
    {
      "name": "Person creation HTTP",
      "content": "{\"id\":530,\"callSign\":\"eqqty-fed06550-owner-created\",\"storages\":[{\"id\":18532,\"name\":\"eqqty-fed06550-target-loc_1797507053082_T1\"}],\"active\":true,\"heldEquipmentCount\":null}"
    },
    {
      "name": "Person creation HTTP",
      "content": "Access Denied"
    },
    {
      "name": "Service request cleanup",
      "content": "requests=[], services=[18541, 18542], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-8708e045, locations=[18537, 18538, 18539, 18540], deleted equipment=[4257, 4256], retained retired history=[], errors=0"
    }
  ]
}
```
