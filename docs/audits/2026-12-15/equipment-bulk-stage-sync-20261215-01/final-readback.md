# Остаточна звірка stage TCM

```json
{
  "endpoint": "http://localhost:18100",
  "projectId": 1,
  "featureDbId": 153,
  "documentationMatches": true,
  "verifiedACs": [
    "AC-01",
    "AC-02",
    "AC-03",
    "AC-04",
    "AC-05",
    "AC-06"
  ],
  "documentationSha256": "3f34b9330b8cb4f4e0d8b6c11feb085db5b0ddddd34550cf0dbcfa41b2fa83b9",
  "testCase": {
    "id": 1710,
    "testId": "TC-EQU-BULK-UI-001",
    "title": "Довга назва: межі модалки, ellipsis і розгортання списку",
    "description": "EquipmentBulkEditUiTest#groupedCountCollapsedListScrollAndReopen; docs/REQ-EQU-BULK-EDIT.md. AC links: AC-01,AC-02",
    "priority": "HIGH",
    "severity": "MAJOR",
    "status": "ACTIVE",
    "testType": "UI",
    "preconditions": "ERP dev; ADMIN готує динамічні власні локації й марковані дані; окремий scoped актор для RBAC.",
    "testData": "Унікальний eqqty-uuid marker; GOVERNMENT / VOLUNTEER; групи ×2 та контрольні одиниці.",
    "expectedResult": "Кнопка з олівцем праворуч, N=11. 3 рядки, Ще 7 позицій…, розгорнуті 10 і висота ≤197 px, прокрутка; повторно 3. Повна назва збережена в title, видима назва обрізається ellipsis/hidden/nowrap. У всіх чотирьох станах рядки, кількості, блок джерел, бейджі й кнопки всередині горизонтальних меж модалки; scrollWidth≤clientWidth. Повні GET snapshots незмінні. Докази: скріншоти й числові межі кожного стану.",
    "tags": "equipment,bulk-edit,CPMA-5854,automated",
    "author": "ai-mcp",
    "jiraIssueKey": null,
    "dependencies": null,
    "automation": true,
    "apiAutomationIds": [],
    "uiAutomationIds": [
      "TC-EQU-BULK-UI-001"
    ],
    "parameterized": false,
    "executionStatus": "PASS",
    "executionStatusSource": "AUTO",
    "executionStatusAt": "2026-12-14T18:17:30",
    "executionStatusComment": null,
    "acceptanceCriterionId": 732,
    "acId": "AC-02",
    "featureDbId": 153,
    "featureId": "REQ-EQU-BULK-EDIT",
    "featureTitle": "CPMA-5854: Масове редагування майна",
    "steps": [
      {
        "stepOrder": 1,
        "actionText": "Chromium 1280×720. Реально вибрати 10 позицій/11 одиниць із повною назвою 126 символів; відкрити, натиснути Ще 7 позицій…, прокрутити, скасувати й відкрити повторно.",
        "expectedText": "Кнопка з олівцем праворуч, N=11. 3 рядки, Ще 7 позицій…, розгорнуті 10 і висота ≤197 px, прокрутка; повторно 3. Повна назва збережена в title, видима назва обрізається ellipsis/hidden/nowrap. У всіх чотирьох станах рядки, кількості, блок джерел, бейджі й кнопки всередині горизонтальних меж модалки; scrollWidth≤clientWidth. Повні GET snapshots незмінні. Докази: скріншоти й числові межі кожного стану."
      },
      {
        "stepOrder": 2,
        "actionText": "Повторне читання всіх власних одиниць і контролю; cleanup власних акторів, отримань, моделей та локацій.",
        "expectedText": "Ізоляція збережена; cleanup підтверджено GET."
      }
    ],
    "createdAt": "2026-12-11T15:20:39.349125",
    "updatedAt": "2026-12-15T07:36:33.334951"
  },
  "runs": [
    {
      "runId": 268,
      "remoteRunId": "equipment-bulk-overflow-20261214-01",
      "environment": "dev",
      "counts": {
        "PASS": 8,
        "FAIL": 1
      },
      "payloadSha256": "97aa4efc67eca4e57abea67f0f2211a048ae4142f90f23d31d43a60ff40f7192",
      "readback": {
        "id": 268,
        "name": "AUTO Ретест: довга назва в модалці масового редагування майна",
        "status": "COMPLETED",
        "environment": "dev",
        "version": null,
        "assignee": "autotest",
        "testPlanId": 59,
        "testPlanName": "AUTO TP REQ-EQU-BULK-EDIT",
        "startedAt": "2026-12-15T07:36:13.835539",
        "completedAt": "2026-12-15T07:36:14.478297",
        "createdAt": "2026-12-15T07:36:13.837307",
        "items": [
          {
            "id": 17752,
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
            "id": 17753,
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
            "id": 17754,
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
            "id": 17755,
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
            "id": 17756,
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
            "id": 17757,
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
            "id": 17758,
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
            "id": 17759,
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
            "id": 17760,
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
    },
    {
      "runId": 269,
      "remoteRunId": "equipment-bulk-overflow-20261214-01-retest",
      "environment": "dev",
      "counts": {
        "PASS": 1
      },
      "payloadSha256": "13353a8108beab814ff1db9a32aed43f5a312766328293333750a5f898f2ad8b",
      "readback": {
        "id": 269,
        "name": "AUTO Ретест: довга назва в модалці масового редагування майна",
        "status": "COMPLETED",
        "environment": "dev",
        "version": null,
        "assignee": "autotest",
        "testPlanId": 59,
        "testPlanName": "AUTO TP REQ-EQU-BULK-EDIT",
        "startedAt": "2026-12-15T07:36:33.284556",
        "completedAt": "2026-12-15T07:36:33.330046",
        "createdAt": "2026-12-15T07:36:33.284896",
        "items": [
          {
            "id": 17761,
            "testId": "TC-EQU-BULK-UI-001",
            "title": "Довга назва: межі модалки, ellipsis і розгортання списку",
            "status": "PASS",
            "actualResult": null,
            "comment": null,
            "defectId": null,
            "automationTestId": "TC-EQU-BULK-UI-001",
            "executedAt": "2026-12-14T18:17:30"
          }
        ]
      }
    }
  ],
  "erpTestsRerun": false
}
```
