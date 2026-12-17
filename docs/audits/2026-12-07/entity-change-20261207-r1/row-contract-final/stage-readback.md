# stage-readback

```json
{
  "endpoint": "http://localhost:18100",
  "featureId": 140,
  "criterion": "AC-11",
  "cases": [
    {
      "id": 1553,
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
      "executionStatus": "NOT_RUN",
      "executionStatusSource": "AUTO",
      "executionStatusAt": null,
      "executionStatusComment": null,
      "acceptanceCriterionId": 654,
      "acId": "AC-11",
      "featureDbId": 140,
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
      "createdAt": "2026-12-07T09:22:29.664339",
      "updatedAt": "2026-12-07T09:22:29.683286"
    },
    {
      "id": 1554,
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
      "executionStatus": "NOT_RUN",
      "executionStatusSource": "AUTO",
      "executionStatusAt": null,
      "executionStatusComment": null,
      "acceptanceCriterionId": 654,
      "acId": "AC-11",
      "featureDbId": 140,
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
      "createdAt": "2026-12-07T09:22:35.88187",
      "updatedAt": "2026-12-07T09:22:35.899319"
    },
    {
      "id": 1555,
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
      "executionStatus": "NOT_RUN",
      "executionStatusSource": "AUTO",
      "executionStatusAt": null,
      "executionStatusComment": null,
      "acceptanceCriterionId": 654,
      "acId": "AC-11",
      "featureDbId": 140,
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
      "createdAt": "2026-12-07T09:22:42.082034",
      "updatedAt": "2026-12-07T09:22:42.103129"
    }
  ],
  "verified": true
}
```
