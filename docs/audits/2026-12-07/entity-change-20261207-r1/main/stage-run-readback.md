# TCM execution readback

```json
{
  "endpoint": "http://localhost:18100",
  "run": {
    "id": 186,
    "name": "AUTO Запити на створення/редагування — dev — entity-change-dev-20261207-r2",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 45,
    "testPlanName": "AUTO TP REQ-ENTITY-CHANGE",
    "startedAt": "2026-12-07T09:25:46.952857",
    "completedAt": "2026-12-07T09:25:47.558762",
    "createdAt": "2026-12-07T09:25:46.952983",
    "items": [
      {
        "id": 17158,
        "testId": "TC-ECR-RES-001",
        "title": "Ресурс: Новий об’єкт існує до рішення і недоступний для операцій",
        "status": "FAIL",
        "actualResult": "[AC-01: новий об’єкт знайдено повторним GET каталогу, а не лише у proposal] \nExpected size: 1 but was: 0 in:\n[]",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-ECR-RES-001",
        "executedAt": "2026-12-07T11:14:11"
      },
      {
        "id": 17159,
        "testId": "TC-ECR-RES-002",
        "title": "Ресурс: Відмова видаляє новий об’єкт",
        "status": "FAIL",
        "actualResult": "[AC-01: перед відмовою був саме новий об’єкт у каталозі] \nExpected size: 1 but was: 0 in:\n[]",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-ECR-RES-002",
        "executedAt": "2026-12-07T11:14:29"
      },
      {
        "id": 17160,
        "testId": "TC-ECR-RES-003",
        "title": "Ресурс: Погодження створення з повторним читанням та ізоляцією",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-ECR-RES-003",
        "executedAt": "2026-12-07T11:13:42"
      },
      {
        "id": 17161,
        "testId": "TC-ECR-RES-004",
        "title": "Ресурс: Чинні дані збережено, об’єкт недоступний до рішення",
        "status": "FAIL",
        "actualResult": "[AC-02: чинна версія також недоступна до рішення] \nExpecting\n  [17346L, 17347L]\nnot to contain\n  [17346L]\nbut found\n  [17346L]",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-ECR-RES-004",
        "executedAt": "2026-12-07T11:14:20"
      },
      {
        "id": 17162,
        "testId": "TC-ECR-RES-005",
        "title": "Ресурс: Відмова з причиною відновлює попередній стан",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-ECR-RES-005",
        "executedAt": "2026-12-07T11:14:37"
      },
      {
        "id": 17163,
        "testId": "TC-ECR-RES-006",
        "title": "Ресурс: Погодження застосовує точну пропозицію і не змінює сусіда",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-ECR-RES-006",
        "executedAt": "2026-12-07T11:13:53"
      },
      {
        "id": 17164,
        "testId": "TC-ECR-RES-007",
        "title": "Ресурс: Порожні причини редагування та відмови не приймаються",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-ECR-RES-007",
        "executedAt": "2026-12-07T11:14:46"
      },
      {
        "id": 17165,
        "testId": "TC-ECR-RES-008",
        "title": "Ресурс: Одночасні погодження і відмова: один фінальний результат",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-ECR-RES-008",
        "executedAt": "2026-12-07T11:14:02"
      },
      {
        "id": 17166,
        "testId": "TC-ECR-RES-009",
        "title": "Ресурс: Анонімний користувач не читає й не погоджує запит",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-ECR-RES-009",
        "executedAt": "2026-12-07T11:13:29"
      },
      {
        "id": 17167,
        "testId": "TC-ECR-RES-010",
        "title": "Ресурс: Читач LOCATION/SUBTREE: власні запити доступні, чужі та рішення заборонені",
        "status": "FAIL",
        "actualResult": "Unknown canonical permission keys: [resource-change-request.read]",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-ECR-RES-010",
        "executedAt": "2026-12-07T11:15:00"
      },
      {
        "id": 17168,
        "testId": "TC-ECR-RES-UI-001",
        "title": "Ресурс: порівняння, причина та відмова реальними UI-діями",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-ECR-RES-UI-001",
        "executedAt": "2026-12-07T11:19:15"
      },
      {
        "id": 17169,
        "testId": "TC-ECR-RES-UI-002",
        "title": "Відкриті запити: кожна комірка та вільне місце рядка",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-ECR-RES-UI-002",
        "executedAt": "2026-12-07T11:22:25"
      },
      {
        "id": 17170,
        "testId": "TC-ECR-RES-UI-003",
        "title": "Закриті запити: кожна комірка та вільне місце рядка",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-ECR-RES-UI-003",
        "executedAt": "2026-12-07T11:20:17"
      },
      {
        "id": 17171,
        "testId": "TC-ECR-RES-UI-004",
        "title": "Два сусідні запити: правильний запис та посилання ресурсу",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-ECR-RES-UI-004",
        "executedAt": "2026-12-07T11:23:41"
      },
      {
        "id": 17172,
        "testId": "TC-ECR-TM-001",
        "title": "Техкарта: Новий об’єкт існує до рішення і недоступний для операцій",
        "status": "FAIL",
        "actualResult": "[AC-01: новий об’єкт знайдено повторним GET каталогу, а не лише у proposal] \nExpected size: 1 but was: 0 in:\n[]",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-ECR-TM-001",
        "executedAt": "2026-12-07T11:16:44"
      },
      {
        "id": 17173,
        "testId": "TC-ECR-TM-002",
        "title": "Техкарта: Відмова видаляє новий об’єкт",
        "status": "FAIL",
        "actualResult": "[AC-01: перед відмовою був саме новий об’єкт у каталозі] \nExpected size: 1 but was: 0 in:\n[]",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-ECR-TM-002",
        "executedAt": "2026-12-07T11:17:12"
      },
      {
        "id": 17174,
        "testId": "TC-ECR-TM-003",
        "title": "Техкарта: Погодження створення з повторним читанням та ізоляцією",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-ECR-TM-003",
        "executedAt": "2026-12-07T11:16:00"
      },
      {
        "id": 17175,
        "testId": "TC-ECR-TM-004",
        "title": "Техкарта: Чинні дані збережено, об’єкт недоступний до рішення",
        "status": "FAIL",
        "actualResult": "[AC-02: чинна версія також недоступна до рішення] \nExpecting\n  [6002L, 6001L]\nnot to contain\n  [6001L]\nbut found\n  [6001L]",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-ECR-TM-004",
        "executedAt": "2026-12-07T11:16:58"
      },
      {
        "id": 17176,
        "testId": "TC-ECR-TM-005",
        "title": "Техкарта: Відмова з причиною відновлює попередній стан",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-ECR-TM-005",
        "executedAt": "2026-12-07T11:17:26"
      },
      {
        "id": 17177,
        "testId": "TC-ECR-TM-006",
        "title": "Техкарта: Погодження застосовує точну пропозицію і не змінює сусіда",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-ECR-TM-006",
        "executedAt": "2026-12-07T11:16:16"
      },
      {
        "id": 17178,
        "testId": "TC-ECR-TM-007",
        "title": "Техкарта: Порожні причини редагування та відмови не приймаються",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-ECR-TM-007",
        "executedAt": "2026-12-07T11:17:42"
      },
      {
        "id": 17179,
        "testId": "TC-ECR-TM-008",
        "title": "Техкарта: Одночасні погодження і відмова: один фінальний результат",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-ECR-TM-008",
        "executedAt": "2026-12-07T11:16:30"
      },
      {
        "id": 17180,
        "testId": "TC-ECR-TM-009",
        "title": "Техкарта: Анонімний користувач не читає й не погоджує запит",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-ECR-TM-009",
        "executedAt": "2026-12-07T11:15:44"
      },
      {
        "id": 17181,
        "testId": "TC-ECR-TM-010",
        "title": "Техкарта: Читач LOCATION/SUBTREE: власні запити доступні, чужі та рішення заборонені",
        "status": "FAIL",
        "actualResult": "Unknown canonical permission keys: [tech-map-change-request.read]",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-ECR-TM-010",
        "executedAt": "2026-12-07T11:18:09"
      },
      {
        "id": 17182,
        "testId": "TC-ECR-TM-UI-001",
        "title": "Техкарта: порівняння, причина та відмова реальними UI-діями",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-ECR-TM-UI-001",
        "executedAt": "2026-12-07T11:19:40"
      }
    ]
  },
  "importResponse": {
    "runId": 186,
    "matched": 25,
    "created": 25,
    "updated": 0,
    "skippedManual": 0,
    "skippedOutOfScope": 0,
    "unmatched": [],
    "outOfScope": []
  },
  "caseStatuses": [
    {
      "testId": "TC-ECR-RES-009",
      "executionStatus": "PASS"
    },
    {
      "testId": "TC-ECR-RES-003",
      "executionStatus": "PASS"
    },
    {
      "testId": "TC-ECR-RES-006",
      "executionStatus": "PASS"
    },
    {
      "testId": "TC-ECR-RES-008",
      "executionStatus": "PASS"
    },
    {
      "testId": "TC-ECR-RES-001",
      "executionStatus": "FAIL"
    },
    {
      "testId": "TC-ECR-RES-004",
      "executionStatus": "FAIL"
    },
    {
      "testId": "TC-ECR-RES-002",
      "executionStatus": "FAIL"
    },
    {
      "testId": "TC-ECR-RES-005",
      "executionStatus": "PASS"
    },
    {
      "testId": "TC-ECR-RES-007",
      "executionStatus": "PASS"
    },
    {
      "testId": "TC-ECR-RES-010",
      "executionStatus": "FAIL"
    },
    {
      "testId": "TC-ECR-TM-009",
      "executionStatus": "PASS"
    },
    {
      "testId": "TC-ECR-TM-003",
      "executionStatus": "PASS"
    },
    {
      "testId": "TC-ECR-TM-006",
      "executionStatus": "PASS"
    },
    {
      "testId": "TC-ECR-TM-008",
      "executionStatus": "PASS"
    },
    {
      "testId": "TC-ECR-TM-001",
      "executionStatus": "FAIL"
    },
    {
      "testId": "TC-ECR-TM-004",
      "executionStatus": "FAIL"
    },
    {
      "testId": "TC-ECR-TM-002",
      "executionStatus": "FAIL"
    },
    {
      "testId": "TC-ECR-TM-005",
      "executionStatus": "PASS"
    },
    {
      "testId": "TC-ECR-TM-007",
      "executionStatus": "PASS"
    },
    {
      "testId": "TC-ECR-TM-010",
      "executionStatus": "FAIL"
    },
    {
      "testId": "TC-ECR-RES-UI-003",
      "executionStatus": "PASS"
    },
    {
      "testId": "TC-ECR-RES-UI-002",
      "executionStatus": "PASS"
    },
    {
      "testId": "TC-ECR-RES-UI-004",
      "executionStatus": "PASS"
    },
    {
      "testId": "TC-ECR-RES-UI-001",
      "executionStatus": "PASS"
    },
    {
      "testId": "TC-ECR-TM-UI-001",
      "executionStatus": "PASS"
    }
  ]
}
```
