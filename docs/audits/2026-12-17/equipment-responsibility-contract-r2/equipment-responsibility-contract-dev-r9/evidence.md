# Фактичні результати та докази

```json
{
  "run": "equipment-responsibility-contract-dev-r9",
  "environment": "ERP dev",
  "summary": {
    "ignored": "0",
    "total": "3",
    "passed": "2",
    "failed": "1",
    "skipped": "0"
  },
  "results": [
    {
      "name": "ownerBulkAssignsAndClearsTemporaryUse",
      "status": "FAIL",
      "duration-ms": "23127",
      "started-at": "2026-12-17T14:37:42 EET",
      "finished-at": "2026-12-17T14:38:06 EET",
      "message": "Locator expected to be visible\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for locator(\"internal:attr=[data-testid=\\\"equipment-bulk-provider-dialog\\\"]\").getByText(\"У тимчасовому використанні\", new Locator.GetByTextOptions().setExact(true))"
    },
    {
      "name": "ownerBulkOmitsResponsibleAndPreservesIt",
      "status": "PASS",
      "duration-ms": "27753",
      "started-at": "2026-12-17T14:38:36 EET",
      "finished-at": "2026-12-17T14:39:04 EET"
    },
    {
      "name": "removingServicePreservesBothPeople",
      "status": "PASS",
      "duration-ms": "7019",
      "started-at": "2026-12-17T14:37:17 EET",
      "finished-at": "2026-12-17T14:37:24 EET"
    }
  ],
  "configurationFailures": [],
  "cleanup": [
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
      "name": "Cleanup test data",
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
      "name": "API: cleanup tracked test users",
      "status": "passed"
    }
  ],
  "evidence": [
    {
      "name": "Service request cleanup",
      "content": "requests=[], services=[18618, 18619], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-f573c023, locations=[18614, 18615, 18616, 18617], deleted equipment=[4270, 4269], retained retired history=[], errors=0"
    },
    {
      "name": "Service request cleanup",
      "content": "requests=[], services=[18624, 18625], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-39974d55, locations=[18620, 18621, 18622, 18623], deleted equipment=[4272, 4271], retained retired history=[], errors=0"
    },
    {
      "name": "TC-EQU-RESP-UI-009 — temporary use bulk field",
      "file": "artifacts/35f5d9b0-7a74-49de-a313-6c7839dcd07a-attachment.png"
    },
    {
      "name": "TC-EQU-RESP-UI-009 - failure",
      "file": "artifacts/013bfcb7-7fbe-4730-9fab-ef34d0523657-attachment.png"
    },
    {
      "name": "Return HTTP",
      "content": "{\"id\":4267,\"name\":\"eqqty-07dc459d-unmark\",\"modelId\":2388,\"modelName\":\"eqqty-07dc459d-unmark\",\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2565\",\"serialNumber\":null,\"imagePath\":null,\"category\":{\"id\":746,\"name\":\"eqqty-07dc459d\"},\"status\":\"AVAILABLE\",\"state\":\"ISSUED\",\"provider\":\"GOVERNMENT\",\"storage\":{\"id\":18609,\"name\":\"eqqty-07dc459d-target-loc_1797511033995_T1\"},\"route\":null,\"service\":null,\"serviceCategory\":null,\"currentAssignee\":null,\"responsiblePerson\":{\"id\":544,\"name\":\"eqqty-07dc459d-remote-person\"},\"nonSeries\":false,\"kitId\":null,\"kit\":null,\"hasKitDebt\":false,\"kitDebtId\":null,\"parameters\":{},\"description\":\"eqqty-07dc459d description\",\"assignments\":[{\"id\":8263,\"assignee\":{\"id\":543,\"name\":\"eqqty-07dc459d-local-person\"},\"assignedAt\":\"2026-12-17T12:37:21.475Z\",\"returnedAt\":\"2026-12-17T12:37:25.105Z\",\"assignedBy\":{\"username\":\"vector\"},\"note\":\"eqqty-07dc459d\"}]}"
    },
    {
      "name": "Service request cleanup",
      "content": "requests=[], services=[18612, 18613], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-07dc459d, locations=[18608, 18609, 18610, 18611], deleted equipment=[4268, 4267], retained retired history=[], errors=0"
    },
    {
      "name": "TC-EQU-RESP-UI-002 — owner bulk fields",
      "file": "artifacts/f3f44780-025a-4c20-a1fa-5b36d6fc41b5-attachment.png"
    },
    {
      "name": "TC-EQU-RESP-UI-002 - final state",
      "file": "artifacts/68f34624-55c9-4fde-8c4c-868e92ca01c9-attachment.png"
    },
    {
      "name": "Responsible HTTP",
      "content": "{\"changed\":1}"
    },
    {
      "name": "Temporary use HTTP",
      "content": "{\"id\":4267,\"name\":\"eqqty-07dc459d-unmark\",\"modelId\":2388,\"modelName\":\"eqqty-07dc459d-unmark\",\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2565\",\"serialNumber\":null,\"imagePath\":null,\"category\":{\"id\":746,\"name\":\"eqqty-07dc459d\"},\"status\":\"ASSIGNED\",\"state\":\"ASSIGNED\",\"provider\":\"GOVERNMENT\",\"storage\":{\"id\":18609,\"name\":\"eqqty-07dc459d-target-loc_1797511033995_T1\"},\"route\":null,\"service\":{\"id\":18612,\"name\":\"eqqty-07dc459d-service-A-loc_1797511035717_T1\"},\"serviceCategory\":null,\"currentAssignee\":{\"id\":543,\"name\":\"eqqty-07dc459d-local-person\"},\"responsiblePerson\":{\"id\":544,\"name\":\"eqqty-07dc459d-remote-person\"},\"nonSeries\":false,\"kitId\":null,\"kit\":null,\"hasKitDebt\":false,\"kitDebtId\":null,\"parameters\":{},\"description\":\"eqqty-07dc459d description\",\"assignments\":[{\"id\":8263,\"assignee\":{\"id\":543,\"name\":\"eqqty-07dc459d-local-person\"},\"assignedAt\":\"2026-12-17T12:37:21.475Z\",\"returnedAt\":null,\"assignedBy\":{\"username\":\"vector\"},\"note\":\"eqqty-07dc459d\"}]}"
    },
    {
      "name": "Responsible HTTP",
      "content": "{\"changed\":1}"
    }
  ]
}
```
