# production-equipment-bulk-overflow-20261214-01-results

```json
{
  "importResult": {
    "runId": 589,
    "matched": 9,
    "created": 9,
    "updated": 0,
    "skippedManual": 0,
    "skippedOutOfScope": 0,
    "unmatched": [],
    "outOfScope": []
  },
  "readback": {
    "id": 589,
    "name": "AUTO Ретест: довга назва в модалці масового редагування майна",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 118,
    "testPlanName": "AUTO TP REQ-EQU-BULK-EDIT",
    "startedAt": "2026-12-14T16:22:08.843585",
    "completedAt": "2026-12-14T16:22:09.26356",
    "createdAt": "2026-12-14T16:22:08.843683",
    "items": [
      {
        "id": 21739,
        "testId": "TC-EQU-BULK-API-001",
        "title": "Змінюється лише джерело всіх вибраних одиниць",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-BULK-API-001",
        "executedAt": "2026-12-14T18:10:09"
      },
      {
        "id": 21740,
        "testId": "TC-EQU-BULK-API-002",
        "title": "Помилка payload не змінює жодної одиниці",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-BULK-API-002",
        "executedAt": "2026-12-14T18:10:55"
      },
      {
        "id": 21741,
        "testId": "TC-EQU-BULK-API-003",
        "title": "Scoped права й атомарна відмова змішаного вибору",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-BULK-API-003",
        "executedAt": "2026-12-14T18:11:14"
      },
      {
        "id": 21742,
        "testId": "TC-EQU-BULK-API-004",
        "title": "Конкурентне збереження не залишає змішаної партії",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-BULK-API-004",
        "executedAt": "2026-12-14T18:10:35"
      },
      {
        "id": 21743,
        "testId": "TC-EQU-BULK-UI-001",
        "title": "Довга назва: межі модалки, ellipsis і розгортання списку",
        "status": "FAIL",
        "actualResult": "Помилка тесту: координати після повторного відкриття читались у різних кадрах CSS-анімації. Продуктовий дефект не підтверджено. Вимірювання виправлене; окремий retest перевіряє очікувані межі.\n\nMultiple Failures (16 failures)\n-- failure 1 --\n[reopened / UL:eqqty-ba21ab7c-А-Довга назва майна Довга: права межа] \nExpecting actual:\n  688.0930786132812\nto be less than or equal to:\n  680.7908325195312 \nat EquipmentBulkEditDialog.assertHorizontalBounds(EquipmentBulkEditDialog.java:34)\n-- failure 2 --\n[reopened / LI:eqqty-ba21ab7c-А-Довга назва майна Довга: права межа] \nExpecting actual:\n  727.1221313476562\nto be less than or equal to:\n  680.7908325195312 \nat EquipmentBulkEditDialog.assertHorizontalBounds(EquipmentBulkEditDialog.java:34)\n-- failure 3 --\n[reopened / SPAN:eqqty-ba21ab7c-А-Довга назва майна Довга: права межа] \nExpecting actual:\n  734.8892822265625\nto be less than or equal to:\n  680.7908325195312 \nat EquipmentBulkEditDialog.assertHorizontalBounds(EquipmentBulkEditDialog.java:34)\n-- failure 4 --\n[reopened / SPAN:2 од.: права межа] \nExpecting actual:\n  796.5248413085938\nto be less than or equal to:\n  680.7908325195312 \nat EquipmentBulkEditDialog.assertHorizontalBounds(EquipmentBulkEditDialog.java:34)\n-- failure 5 --\n[reopened / LI:eqqty-ba21ab7c-Позиція-11 од.: права межа] \nExpecting actual:\n  816.7880249023438\nto be less than or equal to:\n  680.7908325195312 \nat EquipmentBulkEditDialog.assertHorizontalBounds(EquipmentBulkEditDialog.java:34)\n-- failure 6 --\n[reopened / SPAN:1 од.: права межа] \nExpecting actual:\n  825.0927124023438\nto be less than or equal to:\n  680.7908325195312 \nat EquipmentBulkEditDialog.assertHorizontalBounds(EquipmentBulkEditDialog.java:34)\n-- failure 7 --\n[reopened / LI:eqqty-ba21ab7c-Позиція-21 од.: права межа] \nExpecting actual:\n  826.0\nto be less than or equal to:\n  680.7908325195312 \nat EquipmentBulkEditDialog.assertHorizontalBounds(EquipmentBulkEditDialog.java:34)\n-- failure 8 --\n[reopened / SPAN:1 од.: права межа] \nExpecting actual:\n  826.0\nto be less than or equal to:\n  680.7908325195312 \nat EquipmentBulkEditDialog.assertHorizontalBounds(EquipmentBulkEditDialog.java:34)\n-- failure 9 --\n[reopened / DIV:radiogroup: права межа] \nExpecting actual:\n  839.0\nto be less than or equal to:\n  680.7908325195312 \nat EquipmentBulkEditDialog.assertHorizontalBounds(EquipmentBulkEditDialog.java:34)\n-- failure 10 --\n[reopened / BUTTON:equipment-bulk-provider-marikeit: права межа] \nExpecting actual:\n  687.578125\nto be less than or equal to:\n  680.7908325195312 \nat EquipmentBulkEditDialog.assertHorizontalBounds(EquipmentBulkEditDialog.java:34)\n-- failure 11 --\n[reopened / BUTTON:equipment-bulk-provider-bgv: права межа] \nExpecting actual:\n  751.953125\nto be less than or equal to:\n  680.7908325195312 \nat EquipmentBulkEditDialog.assertHorizontalBounds(EquipmentBulkEditDialog.java:34)\n-- failure 12 --\n[reopened / BUTTON:equipment-bulk-provider-volunteer: права межа] \nExpecting actual:\n  739.765625\nto be less than or equal to:\n  680.7908325195312 \nat EquipmentBulkEditDialog.assertHorizontalBounds(EquipmentBulkEditDialog.java:34)\n-- failure 13 --\n[reopened / BUTTON:equipment-bulk-service: права межа] \nExpecting actual:\n  839.0\nto be less than or equal to:\n  680.7908325195312 \nat EquipmentBulkEditDialog.assertHorizontalBounds(EquipmentBulkEditDialog.java:34)\n-- failure 14 --\n[reopened / BUTTON:equipment-bulk-provider-cancel: права межа] \nExpecting actual:\n  744.984375\nto be less than or equal to:\n  680.7908325195312 \nat EquipmentBulkEditDialog.assertHorizontalBounds(EquipmentBulkEditDialog.java:34)\n-- failure 15 --\n[reopened / BUTTON:equipment-bulk-provider-submit: права межа] \nExpecting actual:\n  839.0\nto be less than or equal to:\n  680.7908325195312 \nat EquipmentBulkEditDialog.assertHorizontalBounds(EquipmentBulkEditDialog.java:34)\n-- failure 16 --\n[reopened / BUTTON:Close: права межа] \nExpecting actual:\n  847.0\nto be less than or equal to:\n  680.7908325195312 \nat EquipmentBulkEditDialog.assertHorizontalBounds(EquipmentBulkEditDialog.java:34)",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-BULK-UI-001",
        "executedAt": "2026-12-14T18:12:23"
      },
      {
        "id": 21744,
        "testId": "TC-EQU-BULK-UI-002",
        "title": "Спільне джерело й стан Зберегти",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-BULK-UI-002",
        "executedAt": "2026-12-14T18:11:55"
      },
      {
        "id": 21745,
        "testId": "TC-EQU-BULK-UI-003",
        "title": "Різні джерела: збереження фільтрів і Назва DESC після масового редагування",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-BULK-UI-003",
        "executedAt": "2026-12-14T18:13:12"
      },
      {
        "id": 21746,
        "testId": "TC-EQU-BULK-UI-004",
        "title": "Помилка у модалці та успішний повтор",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-BULK-UI-004",
        "executedAt": "2026-12-14T18:13:59"
      },
      {
        "id": 21747,
        "testId": "TC-EQU-BULK-UI-005",
        "title": "Читач не бачить масове редагування",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-BULK-UI-005",
        "executedAt": "2026-12-14T18:13:35"
      }
    ]
  }
}
```
