```json
{
  "operationsCriterion": {
    "id": 1082,
    "acId": "AC-21",
    "text": "На вкладці «Обладнання» сторінки «Історія операцій» видно «Закріплено» та «Повернено» разом з іншими операціями в межах доступних локацій та періоду.",
    "featureDbId": 37,
    "featureId": "REQ-OPER-HIST",
    "featureTitle": "Історія операцій",
    "testIds": [
      "TC-EQ-AH-UI-002"
    ]
  },
  "cases": {
    "TC-EQ-AH-API-001": {
      "id": 2575,
      "testId": "TC-EQ-AH-API-001",
      "title": "Закріплення і повернення утворюють спільну історію обладнання",
      "description": "CPMA-1235. EquipmentAssignmentHistoryApiTest#assignmentAndReturnShareOneHistory",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev. ADMIN. Динамічно створені тестові локації й обладнання.",
      "testData": null,
      "expectedResult": "Кожна дія додає рівно один однаковий запис із відповідним співробітником та приміткою. Попередні записи, сусідня одиниця і сусідня локація збережені.",
      "tags": "equipment,history,assignment,CPMA-1235",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-EQ-AH-API-001"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-04T10:02:48",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1080,
      "acId": "AC-06",
      "featureDbId": 106,
      "featureId": "REQ-EQU-004",
      "featureTitle": "Історія одиниці обладнання",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Створити дві одиниці, локації та співробітника. Зберегти початкову історію.",
          "expectedText": "Є початковий запис «Додано»."
        },
        {
          "stepOrder": 2,
          "actionText": "Закріпити і повернути одиницю з різними примітками. Після кожної дії перечитати обидві історії.",
          "expectedText": "Кожна дія додає рівно один однаковий запис із відповідним співробітником та приміткою. Попередні записи, сусідня одиниця і сусідня локація збережені."
        }
      ],
      "createdAt": "2026-11-30T15:40:10.949757",
      "updatedAt": "2026-12-04T08:08:31.917531"
    },
    "TC-EQ-AH-API-002": {
      "id": 2576,
      "testId": "TC-EQ-AH-API-002",
      "title": "Два перекриті повернення створюють одну подію повернення",
      "description": "CPMA-1235. EquipmentAssignmentHistoryApiTest#concurrentReturnCreatesOneHistoryEvent",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev. ADMIN. Динамічно створені тестові локації й обладнання.",
      "testData": null,
      "expectedResult": "Одиниця доступна. В обох історіях є рівно один новий запис «Повернено» з приміткою успішного запиту. Контрольні дані збережені.",
      "tags": "equipment,history,assignment,CPMA-1235",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-EQ-AH-API-002"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-04T10:03:16",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1080,
      "acId": "AC-06",
      "featureDbId": 106,
      "featureId": "REQ-EQU-004",
      "featureTitle": "Історія одиниці обладнання",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Зберегти стан закріпленої одиниці. Надіслати два перекриті запити повернення з різними примітками.",
          "expectedText": "Щонайменше один запит успішний, інший успішний або отримує контрольовану відмову."
        },
        {
          "stepOrder": 2,
          "actionText": "Перечитати одиницю, обидві історії та контрольну одиницю.",
          "expectedText": "Одиниця доступна. В обох історіях є рівно один новий запис «Повернено» з приміткою успішного запиту. Контрольні дані збережені."
        }
      ],
      "createdAt": "2026-11-30T15:40:11.294693",
      "updatedAt": "2026-12-04T08:08:31.963662"
    },
    "TC-EQ-AH-UI-001": {
      "id": 2577,
      "testId": "TC-EQ-AH-UI-001",
      "title": "Картка показує додавання, закріплення і повернення в одній таблиці",
      "description": "CPMA-1235. EquipmentAssignmentHistoryUiTest#unitDialogShowsOneHistoryTable",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev. ADMIN. Динамічно створені тестові локації й обладнання.",
      "testData": null,
      "expectedResult": "Одна таблиця містить «Додано», «Закріплено» та «Повернено» з відповідальним. Окремої секції закріплень немає.",
      "tags": "equipment,history,assignment,CPMA-1235",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-EQ-AH-UI-001"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-04T10:04:05",
      "executionStatusComment": null,
      "acceptanceCriterionId": 420,
      "acId": "AC-02",
      "featureDbId": 106,
      "featureId": "REQ-EQU-004",
      "featureTitle": "Історія одиниці обладнання",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "У картці одиниці закріпити обладнання за співробітником і повернути його з приміткою.",
          "expectedText": "Дії збережено."
        },
        {
          "stepOrder": 2,
          "actionText": "Перезавантажити картку і звірити таблицю «Історія».",
          "expectedText": "Одна таблиця містить «Додано», «Закріплено» та «Повернено» з відповідальним. Окремої секції закріплень немає."
        }
      ],
      "createdAt": "2026-11-30T15:40:11.655809",
      "updatedAt": "2026-12-04T08:08:32.013737"
    },
    "TC-EQ-AH-UI-002": {
      "id": 2578,
      "testId": "TC-EQ-AH-UI-002",
      "title": "Вкладка «Обладнання» показує закріплення та повернення",
      "description": "CPMA-1235. EquipmentAssignmentHistoryUiTest#operationsEquipmentTabShowsAssignmentAndReturn",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev. ADMIN. Динамічно створені тестові локації й обладнання.",
      "testData": null,
      "expectedResult": "У таблиці є «Додано», по одному «Закріплено» і «Повернено» з інвентарним номером одиниці, співробітником та збереженими примітками.",
      "tags": "equipment,history,assignment,CPMA-1235",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-EQ-AH-UI-002"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-04T10:03:47",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1082,
      "acId": "AC-21",
      "featureDbId": 37,
      "featureId": "REQ-OPER-HIST",
      "featureTitle": "Історія операцій",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Підготувати закріплення й повернення одиниці та відкрити «Історія операцій» → «Обладнання» для тієї ж локації й дати.",
          "expectedText": "У таблиці є «Додано», по одному «Закріплено» і «Повернено» з інвентарним номером одиниці, співробітником та збереженими примітками."
        }
      ],
      "createdAt": "2026-11-30T15:40:11.967924",
      "updatedAt": "2026-12-04T08:08:33.105767"
    },
    "TC-EQ-AH-MIG-001": {
      "id": 2579,
      "testId": "TC-EQ-AH-MIG-001",
      "title": "V228 переносить кожне старе закріплення та повернення без дублів",
      "description": "CPMA-1235. scripts/test-equipment-assignment-backfill.ps1",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "Тимчасовий PostgreSQL 17 із синтетичними даними, доступ до Git-ревізії V228.",
      "testData": null,
      "expectedResult": "Кожна подія присутня рівно один раз із датою, співробітником і приміткою. Контрольне додавання збережено.",
      "tags": "equipment,history,assignment,CPMA-1235",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-EQ-AH-MIG-001"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "FAIL",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-11-30T15:41:08.068827",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1081,
      "acId": "AC-07",
      "featureDbId": 106,
      "featureId": "REQ-EQU-004",
      "featureTitle": "Історія одиниці обладнання",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Створити у тимчасовому PostgreSQL старі закріплення, частково заповнену історію та контрольне додавання.",
          "expectedText": "Є одиниця з двома закріпленнями з інтервалом 6 секунд та одним записом «Закріплено»."
        },
        {
          "stepOrder": 2,
          "actionText": "Виконати оригінальну V228 двічі та порівняти точну множину записів після кожного запуску.",
          "expectedText": "Кожна подія присутня рівно один раз із датою, співробітником і приміткою. Контрольне додавання збережено."
        }
      ],
      "createdAt": "2026-11-30T15:40:12.251825",
      "updatedAt": "2026-11-30T15:41:08.247814"
    }
  }
}
```