# production-readback

```json
{
  "endpoint": "http://tcm.local",
  "featureId": 196,
  "criterion": "AC-11",
  "cases": [
    {
      "id": 2550,
      "testId": "TC-ECR-RES-UI-002",
      "title": "Відкриті запити: кожна комірка та вільне місце рядка",
      "description": "ResourceRequestRowUiTest#resourceOpenRequestWholeRowOpensDetails; AC-11. docs/REQ-RESOURCE-REQUEST-ROW.md",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN; власні динамічні батьківська і дочірня локації, ресурс та запити з маркером ecr-.",
      "testData": null,
      "expectedResult": "Запити на ресурси: клік у будь-якій комірці або вільній області рядка відкриває перегляд саме цього запиту. Поведінка однакова у відкритих і закритих запитах; посилання назви ресурсу продовжує працювати. Перегляд не змінює запит або каталог.",
      "tags": "resource-requests,row-click,ui,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-ECR-RES-UI-002"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-11-25T17:47:35",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1066,
      "acId": "AC-11",
      "featureDbId": 196,
      "featureId": "REQ-ENTITY-CHANGE",
      "featureTitle": "Запити на створення та редагування ресурсів і техкарт",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Відкриті запити: кожна комірка та вільне місце рядка: справжній клік Playwright, без прямого відкриття detail URL.",
          "expectedText": "URL містить ID вибраного запиту; завантажені причина та дані саме цього запису."
        },
        {
          "stepOrder": 2,
          "actionText": "Повернутися до списку; повторити для кожної комірки/вільного місця; перечитати запити і каталог API.",
          "expectedText": "Навігація стабільна, стан і дані незмінні; cleanup власних даних підтверджений GET."
        }
      ],
      "createdAt": "2026-11-25T15:31:35.42712",
      "updatedAt": "2026-12-07T09:22:15.720254"
    },
    {
      "id": 2551,
      "testId": "TC-ECR-RES-UI-003",
      "title": "Закриті запити: кожна комірка та вільне місце рядка",
      "description": "ResourceRequestRowUiTest#resourceClosedRequestWholeRowOpensDetails; AC-11. docs/REQ-RESOURCE-REQUEST-ROW.md",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN; власні динамічні батьківська і дочірня локації, ресурс та запити з маркером ecr-.",
      "testData": null,
      "expectedResult": "Запити на ресурси: клік у будь-якій комірці або вільній області рядка відкриває перегляд саме цього запиту. Поведінка однакова у відкритих і закритих запитах; посилання назви ресурсу продовжує працювати. Перегляд не змінює запит або каталог.",
      "tags": "resource-requests,row-click,ui,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-ECR-RES-UI-003"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-11-25T17:44:45",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1066,
      "acId": "AC-11",
      "featureDbId": 196,
      "featureId": "REQ-ENTITY-CHANGE",
      "featureTitle": "Запити на створення та редагування ресурсів і техкарт",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Закриті запити: кожна комірка та вільне місце рядка: справжній клік Playwright, без прямого відкриття detail URL.",
          "expectedText": "URL містить ID вибраного запиту; завантажені причина та дані саме цього запису."
        },
        {
          "stepOrder": 2,
          "actionText": "Повернутися до списку; повторити для кожної комірки/вільного місця; перечитати запити і каталог API.",
          "expectedText": "Навігація стабільна, стан і дані незмінні; cleanup власних даних підтверджений GET."
        }
      ],
      "createdAt": "2026-11-25T15:31:35.788614",
      "updatedAt": "2026-12-07T09:22:16.049437"
    },
    {
      "id": 2552,
      "testId": "TC-ECR-RES-UI-004",
      "title": "Два сусідні запити: правильний запис та посилання ресурсу",
      "description": "ResourceRequestRowUiTest#resourceRowSelectsCorrectRequestAndLinkStillWorks; AC-11. docs/REQ-RESOURCE-REQUEST-ROW.md",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN; власні динамічні батьківська і дочірня локації, ресурс та запити з маркером ecr-.",
      "testData": null,
      "expectedResult": "Запити на ресурси: клік у будь-якій комірці або вільній області рядка відкриває перегляд саме цього запиту. Поведінка однакова у відкритих і закритих запитах; посилання назви ресурсу продовжує працювати. Перегляд не змінює запит або каталог.",
      "tags": "resource-requests,row-click,ui,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-ECR-RES-UI-004"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-11-25T17:49:17",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1066,
      "acId": "AC-11",
      "featureDbId": 196,
      "featureId": "REQ-ENTITY-CHANGE",
      "featureTitle": "Запити на створення та редагування ресурсів і техкарт",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Два сусідні запити: правильний запис та посилання ресурсу: справжній клік Playwright, без прямого відкриття detail URL.",
          "expectedText": "URL містить ID вибраного запиту; завантажені причина та дані саме цього запису."
        },
        {
          "stepOrder": 2,
          "actionText": "Повернутися до списку; повторити для кожної комірки/вільного місця; перечитати запити і каталог API.",
          "expectedText": "Навігація стабільна, стан і дані незмінні; cleanup власних даних підтверджений GET."
        }
      ],
      "createdAt": "2026-11-25T15:31:36.004394",
      "updatedAt": "2026-12-07T09:22:16.329769"
    }
  ],
  "verified": true
}
```
