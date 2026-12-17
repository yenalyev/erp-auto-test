# Звірка stage TCM

```json
{
  "endpoint": "http://localhost:18100",
  "feature": {
    "id": 132,
    "featureId": "REQ-MFG-LOCATION",
    "title": "Виробництво — завжди показувати колонку «Локація»",
    "description": "Перейменувати «Локація/Організм» на «Локація», показувати колонку незалежно від вибору sidebar; дозволити явне приховування користувачем.",
    "documentation": "# REQ-MFG-LOCATION — Виробництво: колонка «Локація»\n\nДжерело контракту: запит користувача від 2026-10-28. ERP для перевірки — dev.\n\n- AC-01: заголовок «Локація/Організм» перейменований на точний «Локація». Клітинка містить локацію відповідного запису.\n- AC-02: за відсутності явного приховування колонка «Локація» видима незалежно від вибору в сайдбарі: всі локації, батьківська локація, конкретна дочірня локація. Зміна sidebar не прибирає колонку і не змінює належність записів.\n- AC-03: у меню «Колонки» користувач може приховати й повторно показати «Локація»; це змінює лише відображення колонки.\n\n## Автоматизоване покриття\n\nКлас `ProductionLocationColumnUiTest`, suites `production`, `ui`, `regression` та підтримуваний feature suite `production-location-columns`.\n\n- AC-01 → TC-PROD-LOC-UI-001 → `locationHeaderAndCellsUseAgreedName`: точний заголовок, відсутня стара назва, дві правильні клітинки.\n- AC-02 → TC-PROD-LOC-UI-002 → `locationRemainsVisibleAcrossSidebarScopes`: справжні UI-переходи all → parent → A → B → all; точні набори власних рядків, правильні локації, ізоляція A/B.\n- AC-03 → TC-PROD-LOC-UI-003 → `userCanHideAndRestoreLocation`: all/parent/child; приховування, повернення, незмінні інші колонки й рядки. Суміжна регресія чинного механізму налаштувань: reload і зміна sidebar зберігають явний вибір.\n- AC-03, суміжна регресія → TC-PROD-LOC-UI-004 → `otherColumnTogglePreservesRowsAndLocation`: перемикання «Примітки» не впливає на локацію, інші колонки або записи.\n\n## Дані, ролі та межі\n\nADMIN створює власні parent/A/B з можливістю PRODUCE через StorageFixture, три ресурси, спільну техкарту й два записи. Постачальника для seed читає чинний RelocationStockSeeder; фіксованих ID робочих/контрольних локацій і OWNER_1 немає. UI фільтрується за унікальним маркером продукту; сторонні записи не змінюються. Після UI-дій — повторний GET обох записів.\n\nПрава доступу не змінюються цією фічею; повна рольова/API RBAC-регресія поза scope. Перегони не потрібні: перевірювана дія змінює локальне відображення, не залишки чи спільний бізнес-стан. Seed виконується послідовно на ізольованих локаціях.\n\nПорожній журнал за чинним дизайном показує empty state замість таблиці; вимога стосується колонки таблиці з записами. Це не додає вимогу нового заголовка в empty state. Експорт, мобільний redesign, журнал розбору й інші сторінки не зазначені в запиті.\n\nCleanup виконується при падінні: видаляє лише власні production ID, архівує техкарту, прибирає власні складські рядки, включно з нульовими, через чинний removeOwnedStockRows; archiveStorage перевіряє належність, архівує A/B/parent і ресурси. Повторний GET кожної локації та ресурсу підтверджує active=false. Завершені seed-передачі залишаються історією на архівованих локаціях.\n\nФактичні результати й докази зберігаються окремо в `docs/audits/2026-10-28/production-location-column-*`.\n\nПродуктовий фільтр після reload/навігації встановлюється повторно для ізоляції власних рядків; його збереження не входить у контракт колонки.\n",
    "module": "MFG",
    "priority": "HIGH",
    "status": "ACTIVE",
    "treeDepth": 2,
    "parentFeatureId": "REQ-MFG-002",
    "acceptanceCriteria": [
      {
        "id": 612,
        "acId": "AC-01",
        "text": "Заголовок «Локація/Організм» перейменований на точний «Локація». Клітинка містить локацію відповідного запису.",
        "featureDbId": 132,
        "featureId": "REQ-MFG-LOCATION",
        "featureTitle": "Виробництво — завжди показувати колонку «Локація»",
        "testIds": [
          "TC-PROD-LOC-UI-001"
        ]
      },
      {
        "id": 613,
        "acId": "AC-02",
        "text": "За відсутності явного приховування колонка «Локація» видима незалежно від вибору sidebar: всі локації, батьківська або конкретна дочірня. Зміна sidebar не прибирає колонку й не змінює належність записів.",
        "featureDbId": 132,
        "featureId": "REQ-MFG-LOCATION",
        "featureTitle": "Виробництво — завжди показувати колонку «Локація»",
        "testIds": [
          "TC-PROD-LOC-UI-002"
        ]
      },
      {
        "id": 614,
        "acId": "AC-03",
        "text": "У меню «Колонки» користувач може приховати й повторно показати «Локація»; це змінює лише відображення колонки.",
        "featureDbId": 132,
        "featureId": "REQ-MFG-LOCATION",
        "featureTitle": "Виробництво — завжди показувати колонку «Локація»",
        "testIds": [
          "TC-PROD-LOC-UI-003",
          "TC-PROD-LOC-UI-004"
        ]
      }
    ]
  },
  "cases": [
    {
      "id": 1482,
      "testId": "TC-PROD-LOC-UI-001",
      "title": "Точна назва Локація та правильні клітинки",
      "description": "src/test/java/com/erp/tests/ui/ProductionLocationColumnUiTest.java#locationHeaderAndCellsUseAgreedName",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN. Fixture створює власні parent/A/B, ресурси, техкарту й два записи. Фіксованих ID локацій та OWNER_1 немає.",
      "testData": "Маркер prod-loc-UUID; cleanup видаляє власні записи, архівує техкарту, ресурси та A/B/parent; GET active=false.",
      "expectedResult": "Один заголовок Локація, старого Локація/Організм немає; кожна клітинка дорівнює storage.name відповідного запису. Повторний GET записів незмінний.",
      "tags": "production,location,column,automated,dev",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-PROD-LOC-UI-001"
      ],
      "parameterized": false,
      "executionStatus": "NOT_RUN",
      "executionStatusSource": "AUTO",
      "executionStatusAt": null,
      "executionStatusComment": null,
      "acceptanceCriterionId": 612,
      "acId": "AC-01",
      "featureDbId": 132,
      "featureId": "REQ-MFG-LOCATION",
      "featureTitle": "Виробництво — завжди показувати колонку «Локація»",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Відкрити Виробництво як ADMIN з усіма локаціями, відфільтрувати власний продукт; перевірити заголовки та два рядки.",
          "expectedText": "Один заголовок Локація, старого Локація/Організм немає; кожна клітинка дорівнює storage.name відповідного запису. Повторний GET записів незмінний."
        }
      ],
      "createdAt": "2026-12-04T10:41:34.535935",
      "updatedAt": "2026-12-04T10:41:34.56334"
    },
    {
      "id": 1483,
      "testId": "TC-PROD-LOC-UI-002",
      "title": "Колонка видима при all → parent → A → B → all",
      "description": "src/test/java/com/erp/tests/ui/ProductionLocationColumnUiTest.java#locationRemainsVisibleAcrossSidebarScopes",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN. Fixture створює власні parent/A/B, ресурси, техкарту й два записи. Фіксованих ID локацій та OWNER_1 немає.",
      "testData": "Маркер prod-loc-UUID; cleanup видаляє власні записи, архівує техкарту, ресурси та A/B/parent; GET active=false.",
      "expectedResult": "Локація видима скрізь. Parent/all містять два власні записи; A/B — тільки свій. Локації клітинок відповідають записам; повторний GET незмінний.",
      "tags": "production,location,column,automated,dev",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-PROD-LOC-UI-002"
      ],
      "parameterized": false,
      "executionStatus": "NOT_RUN",
      "executionStatusSource": "AUTO",
      "executionStatusAt": null,
      "executionStatusComment": null,
      "acceptanceCriterionId": 613,
      "acId": "AC-02",
      "featureDbId": 132,
      "featureId": "REQ-MFG-LOCATION",
      "featureTitle": "Виробництво — завжди показувати колонку «Локація»",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Реальними діями sidebar пройти all→parent→A→B→all; у кожному контексті перевірити точний набір власних рядків та колонку.",
          "expectedText": "Локація видима скрізь. Parent/all містять два власні записи; A/B — тільки свій. Локації клітинок відповідають записам; повторний GET незмінний."
        }
      ],
      "createdAt": "2026-12-04T10:41:56.68832",
      "updatedAt": "2026-12-04T10:41:56.731516"
    },
    {
      "id": 1484,
      "testId": "TC-PROD-LOC-UI-003",
      "title": "Приховування та повернення Локації у трьох контекстах",
      "description": "src/test/java/com/erp/tests/ui/ProductionLocationColumnUiTest.java#userCanHideAndRestoreLocation",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN. Fixture створює власні parent/A/B, ресурси, техкарту й два записи. Фіксованих ID локацій та OWNER_1 немає.",
      "testData": "Маркер prod-loc-UUID; cleanup видаляє власні записи, архівує техкарту, ресурси та A/B/parent; GET active=false.",
      "expectedResult": "Меню містить Локація; колонка ховається й повертається. Інші заголовки й точні власні рядки зберігаються; reload/sidebar зберігають явний вибір (суміжна регресія налаштувань). Повторний GET незмінний.",
      "tags": "production,location,column,automated,dev",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-PROD-LOC-UI-003"
      ],
      "parameterized": false,
      "executionStatus": "NOT_RUN",
      "executionStatusSource": "AUTO",
      "executionStatusAt": null,
      "executionStatusComment": null,
      "acceptanceCriterionId": 614,
      "acId": "AC-03",
      "featureDbId": 132,
      "featureId": "REQ-MFG-LOCATION",
      "featureTitle": "Виробництво — завжди показувати колонку «Локація»",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "DataProvider all/parent/child: Колонки→Локація вимкнути; reload, змінити sidebar, увімкнути та reload. Після навігації/reload повторно встановити Продукт за маркером.",
          "expectedText": "Меню містить Локація; колонка ховається й повертається. Інші заголовки й точні власні рядки зберігаються; reload/sidebar зберігають явний вибір (суміжна регресія налаштувань). Повторний GET незмінний."
        }
      ],
      "createdAt": "2026-12-04T10:42:18.785598",
      "updatedAt": "2026-12-04T10:42:18.803472"
    },
    {
      "id": 1485,
      "testId": "TC-PROD-LOC-UI-004",
      "title": "Регресія: Примітки не змінюють локацію та записи",
      "description": "src/test/java/com/erp/tests/ui/ProductionLocationColumnUiTest.java#otherColumnTogglePreservesRowsAndLocation",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN. Fixture створює власні parent/A/B, ресурси, техкарту й два записи. Фіксованих ID локацій та OWNER_1 немає.",
      "testData": "Маркер prod-loc-UUID; cleanup видаляє власні записи, архівує техкарту, ресурси та A/B/parent; GET active=false.",
      "expectedResult": "Змінюється лише Примітки; інші колонки, зокрема локація, збережені. Точний набір рядків і повторний GET обох записів незмінні.",
      "tags": "production,location,column,automated,dev",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-PROD-LOC-UI-004"
      ],
      "parameterized": false,
      "executionStatus": "NOT_RUN",
      "executionStatusSource": "AUTO",
      "executionStatusAt": null,
      "executionStatusComment": null,
      "acceptanceCriterionId": 614,
      "acId": "AC-03",
      "featureDbId": 132,
      "featureId": "REQ-MFG-LOCATION",
      "featureTitle": "Виробництво — завжди показувати колонку «Локація»",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Всі локації, власний продукт: вимкнути й увімкнути Примітки через меню Колонки.",
          "expectedText": "Змінюється лише Примітки; інші колонки, зокрема локація, збережені. Точний набір рядків і повторний GET обох записів незмінні."
        }
      ],
      "createdAt": "2026-12-04T10:42:29.88863",
      "updatedAt": "2026-12-04T10:42:29.91427"
    }
  ],
  "run": {
    "id": 167,
    "name": "AUTO AUTO CPMA-1263 — Виробництво — завжди показувати колонку «Локація» — cpma-1263-dev-20261204-location",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 36,
    "testPlanName": "AUTO TP REQ-MFG-LOCATION",
    "startedAt": "2026-12-04T10:42:36.180666",
    "completedAt": "2026-12-04T10:42:36.323183",
    "createdAt": "2026-12-04T10:42:36.18091",
    "items": [
      {
        "id": 17045,
        "testId": "TC-PROD-LOC-UI-001",
        "title": "Точна назва Локація та правильні клітинки",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-PROD-LOC-UI-001",
        "executedAt": "2026-12-04T12:38:36"
      },
      {
        "id": 17046,
        "testId": "TC-PROD-LOC-UI-002",
        "title": "Колонка видима при all → parent → A → B → all",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-PROD-LOC-UI-002",
        "executedAt": "2026-12-04T12:38:44"
      },
      {
        "id": 17047,
        "testId": "TC-PROD-LOC-UI-003",
        "title": "Приховування та повернення Локації у трьох контекстах",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-PROD-LOC-UI-003",
        "executedAt": "2026-12-04T12:39:15"
      },
      {
        "id": 17048,
        "testId": "TC-PROD-LOC-UI-004",
        "title": "Регресія: Примітки не змінюють локацію та записи",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-PROD-LOC-UI-004",
        "executedAt": "2026-12-04T12:39:08"
      }
    ]
  },
  "importResponse": {
    "runId": 167,
    "matched": 4,
    "created": 4,
    "updated": 0,
    "skippedManual": 0,
    "skippedOutOfScope": 0,
    "unmatched": [],
    "outOfScope": []
  }
}
```
