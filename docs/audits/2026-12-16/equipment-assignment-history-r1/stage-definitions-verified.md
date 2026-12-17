# TCM evidence

```json
{
  "endpoint": "http://localhost:18100",
  "feature": {
    "id": 106,
    "featureId": "REQ-EQU-004",
    "title": "Історія одиниці обладнання",
    "description": "Діалог одиниці на /equipment: секції «Історія» та «Історія закріплень».",
    "documentation": "# Історія одиниці обладнання (REQ-EQU-004)\n\n## Суть\nУ діалозі одиниці на журналі `/equipment` відображаються хронологія операцій та закріплень.\n\nСкасування переміщення (RETURNED) на /history прибирає рядок SENT (регулює REQ-OPER-HIST AC-11); у діалозі одиниці маркер «Повернено» для скасованого переміщення не вимагається.\n\nВидалення відправлення (не постачальник): `/history` прибирає SENT (REQ-OPER-HIST AC-14). У діалозі одиниці «Відправлено» теж має зникнути; edit send не має дублювати рядок (AC-04). Зараз продукт лишає SENT у `GET /equipment/{id}/history` і при edit пише другий SENT.\n\nВидалення отримання від стороннього постачальника видаляє одиницю (CASCADE історії) — REQ-OPER-HIST AC-13.\n\n## UI\n- Журнал: `/equipment` → клік по одиниці → діалог\n- Секція **«Історія»**: дата/час, тип операції (badge), склад, повідомлення\n- Секція **«Історія закріплень»**: хронологія assign/return — колонки Користувач / Видано / Повернено / Примітка / Видав, активне закріплення позначене бейджем «Поточний»\n\n## API\n- `GET /api/v1/equipment/{id}/history`\n- `POST /api/v1/equipment/{id}/assignments`, `PUT /api/v1/equipment/{id}/assignments/return`\n\n## Типи операцій\nДодано, Закріплено, Повернено (з закріплення), Пошкоджено, Відремонтовано, Списано, Відправлено, Отримано.\n\n## Acceptance criteria\n- **AC-01** секція «Історія» з типом, датою, складом → TC-UI-EQ-HIST-001, TC-UI-EQ-HIST-002\n- **AC-02** після закріплення рядок у «Історія закріплень» → TC-UI-EQ-HIST-003\n- **AC-03** edit send → оновлений опис в «Історія» → TC-UI-EQ-HIST-005\n- **AC-04** delete send → немає «Відправлено»; без дублікатів → TC-UI-EQ-HIST-006, TC-UI-EQ-HIST-007\n- **AC-05** повернення із закріплення → «Повернено» у «Історія», закрите закріплення → TC-UI-EQ-HIST-004\n\n## Об’єднання історії закріплень, CPMA-1235\n\n- AC-02. Після закріплення в таблиці «Історія» картки одиниці є рядок «Закріплено» з відповідальним співробітником поруч з іншими операціями обладнання. Окремої секції «Історія закріплень» немає.\n- AC-05. Після повернення в цій таблиці з’являється «Повернено», попередній запис «Закріплено» зберігається, поточне закріплення закривається.\n- AC-06. Закріплення й повернення є операціями єдиної історії обладнання. Кожен успішний перехід має один запис. Повторне читання картки та історії операцій повертає той самий запис у відповідній локації.\n- AC-07. Міграція переносить попередні закріплення та повернення до єдиної історії зі збереженням відповідної одиниці, співробітника, часу події та наявної примітки. Для події, яка вже має запис в історії, міграція не створює дубль. Інші операції зберігаються.\n\n## CPMA-1235 — перевірка контракту 2026-12-16\n# REQ-EQU-004 — Історія одиниці обладнання\n\n## Об’єднання історії закріплень, CPMA-1235\n\n- **AC-02.** Після закріплення в таблиці «Історія» картки одиниці є рядок «Закріплено» з відповідальним співробітником поруч з іншими операціями обладнання. Окремої секції «Історія закріплень» немає.\n- **AC-05.** Після повернення в цій таблиці з’являється «Повернено», попередній запис «Закріплено» зберігається, поточне закріплення закривається.\n- **AC-06.** Закріплення й повернення є операціями єдиної історії обладнання. Кожен успішний перехід має один запис. Повторне читання картки та історії операцій повертає той самий запис у відповідній локації.\n- **AC-07.** Міграція переносить попередні закріплення та повернення до єдиної історії зі збереженням відповідної одиниці, співробітника, часу події та наявної примітки. Для події, яка вже має запис в історії, міграція не створює дубль. Інші операції зберігаються.\n- **AC-08.** Після виходу основної задачі в production застарілу таблицю `equipment_assignment` видалено. Видалення не змінює єдину історію операцій, обладнання та співробітників; повторне застосування видалення безпечне. Перед видаленням має бути підтверджено перенесення існуючих закріплень. Сам успіх DROP не доводить повноту перенесення або виконання умови production rollout.\n- **REQ-OPER-HIST / AC-21.** На вкладці «Обладнання» сторінки «Історія операцій» видно «Закріплено» та «Повернено» разом з іншими операціями в межах доступних локацій та періоду.\n\n## Автоматизоване покриття\n\n- `TC-UI-EQ-HIST-003` і `TC-UI-EQ-HIST-004` перевіряють закріплення і повернення з картки відповідно.\n- `TC-EQ-AH-API-001` звіряє нові операції, примітки, збереження попередніх рядків і незмінність сусідньої одиниці та локації.\n- `TC-EQ-AH-API-002` перевіряє перекриті запити повернення однієї одиниці. Вимірюється перекриття HTTP-запитів на клієнті.\n- `TC-EQ-AH-API-003` (REQ-OPER-HIST / AC-21) перевіряє scoped reader лише на створеній source, відсутність подій незалежної локації у глобальній історії, заборону assignment writes reader і anonymous reads та незмінність обох одиниць/історій.\n- `TC-EQ-AH-UI-001` перевіряє одну таблицю в картці після закріплення, повернення та перезавантаження.\n- `TC-EQ-AH-UI-002` знаходить записи по інвентарному номеру на вкладці «Обладнання».\n- `TC-EQ-AH-MIG-001` запускає оригінальну V228 у тимчасовому PostgreSQL на синтетичних записах, звіряє кожну очікувану подію та повторно запускає міграцію для контролю дублів. Запуск `scripts/test-equipment-assignment-backfill.ps1 -Revision <backend-revision>`.\n- `TC-EQ-AH-MIG-002` застосовує V228, зберігає snapshot фактичної історії, обладнання й співробітників та двічі застосовує V249 у тимчасовому PostgreSQL без мережі. Перевіряє відсутність старої таблиці й точну незмінність snapshot. Запуск `scripts/test-equipment-assignment-drop.ps1 -Revision <backend-revision>`. Тест не підміняє `TC-EQ-AH-MIG-001` і не перевіряє production rollout.\n\nМіграційні кейси також мають `@TestCaseId` у `EquipmentAssignmentMigrationTest`, зареєстрованому в `regression.xml` та підтримуваному `equipment-assignment-migrations.xml`. Запуск: `mvn test -Denv=dev -Dsuite=equipment-assignment-migrations -Dequipment.migration.revision=<backend-SHA>`. Потрібні Docker Desktop і локальний образ `postgres:17.0`; ERP login/БД не використовуються.\n",
    "module": "EQU",
    "priority": "HIGH",
    "status": "ACTIVE",
    "treeDepth": 1,
    "parentFeatureId": "REQ-EQU",
    "acceptanceCriteria": [
      {
        "id": 419,
        "acId": "AC-01",
        "text": "Діалог одиниці обладнання на /equipment показує секцію «Історія» з типом операції, датою та складом",
        "featureDbId": 106,
        "featureId": "REQ-EQU-004",
        "featureTitle": "Історія одиниці обладнання",
        "testIds": [
          "TC-UI-EQ-HIST-001",
          "TC-UI-EQ-HIST-002"
        ]
      },
      {
        "id": 420,
        "acId": "AC-02",
        "text": "Після закріплення в таблиці «Історія» картки одиниці є рядок «Закріплено» з відповідальним співробітником поруч з іншими операціями обладнання. Окремої секції «Історія закріплень» немає.",
        "featureDbId": 106,
        "featureId": "REQ-EQU-004",
        "featureTitle": "Історія одиниці обладнання",
        "testIds": [
          "TC-EQ-AH-UI-001",
          "TC-UI-EQ-HIST-003"
        ]
      },
      {
        "id": 423,
        "acId": "AC-03",
        "text": "Після редагування переміщення обладнання (edit send) у діалозі одиниці в «Історія» видимий оновлений опис",
        "featureDbId": 106,
        "featureId": "REQ-EQU-004",
        "featureTitle": "Історія одиниці обладнання",
        "testIds": [
          "TC-UI-EQ-HIST-005"
        ]
      },
      {
        "id": 425,
        "acId": "AC-04",
        "text": "Після скасування або прибирання відправлення обладнання (RETURNED / видалення з журналу) у діалозі одиниці в «Історія» немає «Відправлено»; edit send не дублює рядок. Запис «Додано» лишається.",
        "featureDbId": 106,
        "featureId": "REQ-EQU-004",
        "featureTitle": "Історія одиниці обладнання",
        "testIds": [
          "TC-UI-EQ-HIST-006",
          "TC-UI-EQ-HIST-007"
        ]
      },
      {
        "id": 427,
        "acId": "AC-05",
        "text": "Після повернення в цій таблиці з’являється «Повернено», попередній запис «Закріплено» зберігається, поточне закріплення закривається.",
        "featureDbId": 106,
        "featureId": "REQ-EQU-004",
        "featureTitle": "Історія одиниці обладнання",
        "testIds": [
          "TC-UI-EQ-HIST-004"
        ]
      },
      {
        "id": 532,
        "acId": "AC-06",
        "text": "Закріплення й повернення є операціями єдиної історії обладнання. Кожен успішний перехід має один запис. Повторне читання картки та історії операцій повертає той самий запис у відповідній локації.",
        "featureDbId": 106,
        "featureId": "REQ-EQU-004",
        "featureTitle": "Історія одиниці обладнання",
        "testIds": [
          "TC-EQ-AH-API-001",
          "TC-EQ-AH-API-002"
        ]
      },
      {
        "id": 533,
        "acId": "AC-07",
        "text": "Міграція переносить попередні закріплення та повернення до єдиної історії зі збереженням відповідної одиниці, співробітника, часу події та наявної примітки. Для події, яка вже має запис в історії, міграція не створює дубль. Інші операції зберігаються.",
        "featureDbId": 106,
        "featureId": "REQ-EQU-004",
        "featureTitle": "Історія одиниці обладнання",
        "testIds": [
          "TC-EQ-AH-MIG-001"
        ]
      },
      {
        "id": 787,
        "acId": "AC-08",
        "text": "Після виходу основної задачі в production застарілу таблицю `equipment_assignment` видалено. Видалення не змінює єдину історію операцій, обладнання та співробітників; повторне застосування видалення безпечне. Перед видаленням має бути підтверджено перенесення існуючих закріплень. Сам успіх DROP не доводить повноту перенесення або виконання умови production rollout.",
        "featureDbId": 106,
        "featureId": "REQ-EQU-004",
        "featureTitle": "Історія одиниці обладнання",
        "testIds": [
          "TC-EQ-AH-MIG-002"
        ]
      }
    ]
  },
  "cases": [
    {
      "id": 1322,
      "testId": "TC-EQ-AH-API-001",
      "title": "Закріплення і повернення утворюють спільну історію обладнання",
      "description": "CPMA-1235. EquipmentAssignmentHistoryApiTest#assignmentAndReturnShareOneHistory\n\nAutomation source: src/test/java/com/erp/tests/functional/equipment/EquipmentAssignmentHistoryApiTest.java#assignmentAndReturnShareOneHistory",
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
      "acceptanceCriterionId": 532,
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
      "createdAt": "2026-11-30T15:42:15.238548",
      "updatedAt": "2026-12-16T09:02:25.895207"
    },
    {
      "id": 1323,
      "testId": "TC-EQ-AH-API-002",
      "title": "Два перекриті повернення створюють одну подію повернення",
      "description": "CPMA-1235. EquipmentAssignmentHistoryApiTest#concurrentReturnCreatesOneHistoryEvent\n\nAutomation source: src/test/java/com/erp/tests/functional/equipment/EquipmentAssignmentHistoryApiTest.java#concurrentReturnCreatesOneHistoryEvent",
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
      "acceptanceCriterionId": 532,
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
      "createdAt": "2026-11-30T15:42:21.53016",
      "updatedAt": "2026-12-16T09:02:32.172168"
    },
    {
      "id": 1324,
      "testId": "TC-EQ-AH-UI-001",
      "title": "Картка показує додавання, закріплення і повернення в одній таблиці",
      "description": "CPMA-1235. EquipmentAssignmentHistoryUiTest#unitDialogShowsOneHistoryTable\n\nAutomation source: src/test/java/com/erp/tests/ui/EquipmentAssignmentHistoryUiTest.java#unitDialogShowsOneHistoryTable",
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
      "createdAt": "2026-11-30T15:42:27.781114",
      "updatedAt": "2026-12-16T09:02:38.483544"
    },
    {
      "id": 1325,
      "testId": "TC-EQ-AH-UI-002",
      "title": "Вкладка «Обладнання» показує закріплення та повернення",
      "description": "CPMA-1235. EquipmentAssignmentHistoryUiTest#operationsEquipmentTabShowsAssignmentAndReturn\n\nAutomation source: src/test/java/com/erp/tests/ui/EquipmentAssignmentHistoryUiTest.java#operationsEquipmentTabShowsAssignmentAndReturn",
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
      "acceptanceCriterionId": 534,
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
      "createdAt": "2026-11-30T15:42:34.048605",
      "updatedAt": "2026-12-16T09:02:44.721509"
    },
    {
      "id": 1326,
      "testId": "TC-EQ-AH-MIG-001",
      "title": "V228 переносить кожне старе закріплення та повернення без дублів",
      "description": "CPMA-1235. scripts/test-equipment-assignment-backfill.ps1\n\nAutomation source: src/test/java/com/erp/tests/functional/equipment/EquipmentAssignmentMigrationTest.java#backfillPreservesEveryAssignmentExactlyOnce; scripts/test-equipment-assignment-backfill.ps1 -Revision <backend-SHA>",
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
      "executionStatusAt": "2026-11-30T15:42:44.598525",
      "executionStatusComment": null,
      "acceptanceCriterionId": 533,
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
      "createdAt": "2026-11-30T15:42:40.265275",
      "updatedAt": "2026-12-16T09:02:50.952303"
    },
    {
      "id": 1820,
      "testId": "TC-EQ-AH-MIG-002",
      "title": "V249 видаляє legacy таблицю без зміни єдиної історії",
      "description": "src/test/java/com/erp/tests/functional/equipment/EquipmentAssignmentMigrationTest.java#dropPreservesUnifiedHistoryAndSiblings; scripts/test-equipment-assignment-drop.ps1 -Revision <backend-SHA>. Перевіряє DROP окремо від повноти V228; production rollout не відтворюється.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "REGRESSION",
      "preconditions": "Тимчасовий PostgreSQL 17.0, без мережі й volumes; синтетичний fixture; оригінальні V228 та V249 із явно вказаної ревізії. Контейнер --rm. Production prerequisite перевіряється окремо.",
      "testData": null,
      "expectedResult": "Після V249 таблиця equipment_assignment відсутня; усі рядки єдиної історії, обладнання та співробітників точно дорівнюють snapshot перед DROP. Повтор V249 безпечний.",
      "tags": "equipment,assignment-history,migration,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-EQ-AH-MIG-002"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "NOT_RUN",
      "executionStatusSource": "AUTO",
      "executionStatusAt": null,
      "executionStatusComment": null,
      "acceptanceCriterionId": 787,
      "acId": "AC-08",
      "featureDbId": 106,
      "featureId": "REQ-EQU-004",
      "featureTitle": "Історія одиниці обладнання",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Створити синтетичну legacy БД, застосувати V228, зберегти фактичну історію та сусідні дані.",
          "expectedText": "Snapshot відображає фактичні дані; повноту backfill оцінює окремий TC-EQ-AH-MIG-001."
        },
        {
          "stepOrder": 2,
          "actionText": "Застосувати V249 двічі й після кожного запуску порівняти повні набори рядків.",
          "expectedText": "Старої таблиці немає, snapshot не змінено, обидва виклики успішні."
        }
      ],
      "createdAt": "2026-12-16T08:55:47.314218",
      "updatedAt": "2026-12-16T09:02:57.223773"
    },
    {
      "id": 1821,
      "testId": "TC-EQ-AH-API-003",
      "title": "Історія закріплень доступна лише в межах прав на локацію",
      "description": "src/test/java/com/erp/tests/functional/equipment/EquipmentAssignmentHistoryApiTest.java#assignmentHistoryRespectsLocationAccess. Власний reader, дві незалежні fixture локації; прямі запити через ApiExecutor.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "SECURITY",
      "preconditions": "ERP dev; ADMIN створює дві незалежні fixture і reader з equipment.read/location.read тільки на source. Cleanup: actor disabled, усі власні локації archived з повторними GET.",
      "testData": null,
      "expectedResult": "Reader з equipment.read тільки на source бачить її ADDED/ASSIGNED/RETURNED без подій ізольованої локації; прямі assignment writes повертають 403. Anonymous reads повертають 401/403. Стан та обидві історії незмінні.",
      "tags": "equipment,assignment-history,access,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-EQ-AH-API-003"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "NOT_RUN",
      "executionStatusSource": "AUTO",
      "executionStatusAt": null,
      "executionStatusComment": null,
      "acceptanceCriterionId": 534,
      "acId": "AC-21",
      "featureDbId": 37,
      "featureId": "REQ-OPER-HIST",
      "featureTitle": "Історія операцій",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Створити закріплення/повернення в доступній та ізольованій локаціях; надати reader read тільки на першу.",
          "expectedText": "Ефективні права підтверджені."
        },
        {
          "stepOrder": 2,
          "actionText": "Reader GET історії без parentStorageId та GET власної одиниці; спроби POST assignment і PUT return; anonymous GET обох endpoint.",
          "expectedText": "Тільки доступна історія; writes 403; anonymous 401/403."
        },
        {
          "stepOrder": 3,
          "actionText": "ADMIN повторно читає обидві одиниці й історії після відмов.",
          "expectedText": "Точна незмінність snapshot обох локацій."
        }
      ],
      "createdAt": "2026-12-16T08:57:53.71956",
      "updatedAt": "2026-12-16T09:03:05.620405"
    }
  ]
}
```
