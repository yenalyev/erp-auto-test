# results-payload

```json
{
  "projectId": 1,
  "remoteRunId": "equipment-bulk-overflow-20261214-01",
  "environment": "dev",
  "suite": "equipment-bulk-edit",
  "runName": "Ретест: довга назва в модалці масового редагування майна",
  "results": [
    {
      "testCaseId": "TC-EQU-BULK-API-001",
      "status": "PASS",
      "durationMs": 12818,
      "executedAt": "2026-12-14T18:10:09",
      "errorMessage": null
    },
    {
      "testCaseId": "TC-EQU-BULK-API-004",
      "status": "PASS",
      "durationMs": 7870,
      "executedAt": "2026-12-14T18:10:35",
      "errorMessage": null
    },
    {
      "testCaseId": "TC-EQU-BULK-API-002",
      "status": "PASS",
      "durationMs": 7297,
      "executedAt": "2026-12-14T18:10:55",
      "errorMessage": null
    },
    {
      "testCaseId": "TC-EQU-BULK-API-003",
      "status": "PASS",
      "durationMs": 24988,
      "executedAt": "2026-12-14T18:11:14",
      "errorMessage": null
    },
    {
      "testCaseId": "TC-EQU-BULK-UI-002",
      "status": "PASS",
      "durationMs": 15468,
      "executedAt": "2026-12-14T18:11:55",
      "errorMessage": null
    },
    {
      "testCaseId": "TC-EQU-BULK-UI-001",
      "status": "FAIL",
      "durationMs": 29285,
      "executedAt": "2026-12-14T18:12:23",
      "errorMessage": "Помилка тесту: координати після повторного відкриття читались у різних кадрах CSS-анімації. Продуктовий дефект не підтверджено. Вимірювання виправлене; окремий retest перевіряє очікувані межі.\n\nMultiple Failures (16 failures)\n-- failure 1 --\n[reopened / UL:eqqty-ba21ab7c-А-Довга назва майна Довга: права межа] \nExpecting actual:\n  688.0930786132812\nto be less than or equal to:\n  680.7908325195312 \nat EquipmentBulkEditDialog.assertHorizontalBounds(EquipmentBulkEditDialog.java:34)\n-- failure 2 --\n[reopened / LI:eqqty-ba21ab7c-А-Довга назва майна Довга: права межа] \nExpecting actual:\n  727.1221313476562\nto be less than or equal to:\n  680.7908325195312 \nat EquipmentBulkEditDialog.assertHorizontalBounds(EquipmentBulkEditDialog.java:34)\n-- failure 3 --\n[reopened / SPAN:eqqty-ba21ab7c-А-Довга назва майна Довга: права межа] \nExpecting actual:\n  734.8892822265625\nto be less than or equal to:\n  680.7908325195312 \nat EquipmentBulkEditDialog.assertHorizontalBounds(EquipmentBulkEditDialog.java:34)\n-- failure 4 --\n[reopened / SPAN:2 од.: права межа] \nExpecting actual:\n  796.5248413085938\nto be less than or equal to:\n  680.7908325195312 \nat EquipmentBulkEditDialog.assertHorizontalBounds(EquipmentBulkEditDialog.java:34)\n-- failure 5 --\n[reopened / LI:eqqty-ba21ab7c-Позиція-11 од.: права межа] \nExpecting actual:\n  816.7880249023438\nto be less than or equal to:\n  680.7908325195312 \nat EquipmentBulkEditDialog.assertHorizontalBounds(EquipmentBulkEditDialog.java:34)\n-- failure 6 --\n[reopened / SPAN:1 од.: права межа] \nExpecting actual:\n  825.0927124023438\nto be less than or equal to:\n  680.7908325195312 \nat EquipmentBulkEditDialog.assertHorizontalBounds(EquipmentBulkEditDialog.java:34)\n-- failure 7 --\n[reopened / LI:eqqty-ba21ab7c-Позиція-21 од.: права межа] \nExpecting actual:\n  826.0\nto be less than or equal to:\n  680.7908325195312 \nat EquipmentBulkEditDialog.assertHorizontalBounds(EquipmentBulkEditDialog.java:34)\n-- failure 8 --\n[reopened / SPAN:1 од.: права межа] \nExpecting actual:\n  826.0\nto be less than or equal to:\n  680.7908325195312 \nat EquipmentBulkEditDialog.assertHorizontalBounds(EquipmentBulkEditDialog.java:34)\n-- failure 9 --\n[reopened / DIV:radiogroup: права межа] \nExpecting actual:\n  839.0\nto be less than or equal to:\n  680.7908325195312 \nat EquipmentBulkEditDialog.assertHorizontalBounds(EquipmentBulkEditDialog.java:34)\n-- failure 10 --\n[reopened / BUTTON:equipment-bulk-provider-marikeit: права межа] \nExpecting actual:\n  687.578125\nto be less than or equal to:\n  680.7908325195312 \nat EquipmentBulkEditDialog.assertHorizontalBounds(EquipmentBulkEditDialog.java:34)\n-- failure 11 --\n[reopened / BUTTON:equipment-bulk-provider-bgv: права межа] \nExpecting actual:\n  751.953125\nto be less than or equal to:\n  680.7908325195312 \nat EquipmentBulkEditDialog.assertHorizontalBounds(EquipmentBulkEditDialog.java:34)\n-- failure 12 --\n[reopened / BUTTON:equipment-bulk-provider-volunteer: права межа] \nExpecting actual:\n  739.765625\nto be less than or equal to:\n  680.7908325195312 \nat EquipmentBulkEditDialog.assertHorizontalBounds(EquipmentBulkEditDialog.java:34)\n-- failure 13 --\n[reopened / BUTTON:equipment-bulk-service: права межа] \nExpecting actual:\n  839.0\nto be less than or equal to:\n  680.7908325195312 \nat EquipmentBulkEditDialog.assertHorizontalBounds(EquipmentBulkEditDialog.java:34)\n-- failure 14 --\n[reopened / BUTTON:equipment-bulk-provider-cancel: права межа] \nExpecting actual:\n  744.984375\nto be less than or equal to:\n  680.7908325195312 \nat EquipmentBulkEditDialog.assertHorizontalBounds(EquipmentBulkEditDialog.java:34)\n-- failure 15 --\n[reopened / BUTTON:equipment-bulk-provider-submit: права межа] \nExpecting actual:\n  839.0\nto be less than or equal to:\n  680.7908325195312 \nat EquipmentBulkEditDialog.assertHorizontalBounds(EquipmentBulkEditDialog.java:34)\n-- failure 16 --\n[reopened / BUTTON:Close: права межа] \nExpecting actual:\n  847.0\nto be less than or equal to:\n  680.7908325195312 \nat EquipmentBulkEditDialog.assertHorizontalBounds(EquipmentBulkEditDialog.java:34)",
      "actualResult": "Помилка тесту: координати після повторного відкриття читались у різних кадрах CSS-анімації. Продуктовий дефект не підтверджено. Вимірювання виправлене; окремий retest перевіряє очікувані межі."
    },
    {
      "testCaseId": "TC-EQU-BULK-UI-003",
      "status": "PASS",
      "durationMs": 11102,
      "executedAt": "2026-12-14T18:13:12",
      "errorMessage": null
    },
    {
      "testCaseId": "TC-EQU-BULK-UI-005",
      "status": "PASS",
      "durationMs": 12551,
      "executedAt": "2026-12-14T18:13:35",
      "errorMessage": null
    },
    {
      "testCaseId": "TC-EQU-BULK-UI-004",
      "status": "PASS",
      "durationMs": 6059,
      "executedAt": "2026-12-14T18:13:59",
      "errorMessage": null
    }
  ]
}
```
