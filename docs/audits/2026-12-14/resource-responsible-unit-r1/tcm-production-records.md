# TCM readback

```json
{
  "endpoint": "http://tcm.local",
  "sync": {
    "baseUrl": "http://tcm.local",
    "feature": {
      "created": false,
      "updated": true
    },
    "acceptanceCriteria": {
      "created": [],
      "updated": [
        "AC-01",
        "AC-02",
        "AC-03",
        "AC-04",
        "AC-05",
        "AC-06",
        "AC-07",
        "AC-08"
      ]
    },
    "testCases": {
      "created": [
        "TC-RES-SERVICE-API-009"
      ],
      "updated": [
        "TC-RES-SERVICE-API-001",
        "TC-RES-SERVICE-API-002",
        "TC-RES-SERVICE-API-003",
        "TC-RES-SERVICE-API-004",
        "TC-RES-SERVICE-API-005",
        "TC-RES-SERVICE-API-006",
        "TC-RES-SERVICE-API-007",
        "TC-RES-SERVICE-API-008",
        "TC-RES-SERVICE-UI-001",
        "TC-RES-SERVICE-UI-002"
      ]
    },
    "verification": {
      "featureId": "REQ-RES-SERVICE",
      "parentFeatureId": null,
      "status": "ACTIVE",
      "documentationLength": 2734,
      "documentationSha256": "b8d620779aa02024a1c2e460d4f7c74579473266c8add78438ae9f57657e5e1a",
      "sourceDocumentationSha256": "b8d620779aa02024a1c2e460d4f7c74579473266c8add78438ae9f57657e5e1a",
      "requiredAcPresent": true,
      "managedAcCount": 8,
      "managedCaseCount": 11,
      "automatedCaseCount": 11,
      "manualCaseCount": 0,
      "allCasesPresent": true,
      "documentationMatchesSource": true,
      "testCases": {
        "TC-RES-SERVICE-API-001": {
          "featureId": "REQ-RES-SERVICE",
          "acId": "AC-01",
          "status": "ACTIVE",
          "apiAutomationIds": [
            "TC-RES-SERVICE-API-001"
          ],
          "uiAutomationIds": [],
          "stepCount": 1
        },
        "TC-RES-SERVICE-API-002": {
          "featureId": "REQ-RES-SERVICE",
          "acId": "AC-05",
          "status": "ACTIVE",
          "apiAutomationIds": [
            "TC-RES-SERVICE-API-002"
          ],
          "uiAutomationIds": [],
          "stepCount": 1
        },
        "TC-RES-SERVICE-API-003": {
          "featureId": "REQ-RES-SERVICE",
          "acId": "AC-03",
          "status": "ACTIVE",
          "apiAutomationIds": [
            "TC-RES-SERVICE-API-003"
          ],
          "uiAutomationIds": [],
          "stepCount": 1
        },
        "TC-RES-SERVICE-API-004": {
          "featureId": "REQ-RES-SERVICE",
          "acId": "AC-03",
          "status": "ACTIVE",
          "apiAutomationIds": [
            "TC-RES-SERVICE-API-004"
          ],
          "uiAutomationIds": [],
          "stepCount": 1
        },
        "TC-RES-SERVICE-API-005": {
          "featureId": "REQ-RES-SERVICE",
          "acId": "AC-04",
          "status": "ACTIVE",
          "apiAutomationIds": [
            "TC-RES-SERVICE-API-005"
          ],
          "uiAutomationIds": [],
          "stepCount": 1
        },
        "TC-RES-SERVICE-API-006": {
          "featureId": "REQ-RES-SERVICE",
          "acId": "AC-05",
          "status": "ACTIVE",
          "apiAutomationIds": [
            "TC-RES-SERVICE-API-006"
          ],
          "uiAutomationIds": [],
          "stepCount": 1
        },
        "TC-RES-SERVICE-API-007": {
          "featureId": "REQ-RES-SERVICE",
          "acId": "AC-06",
          "status": "ACTIVE",
          "apiAutomationIds": [
            "TC-RES-SERVICE-API-007"
          ],
          "uiAutomationIds": [],
          "stepCount": 1
        },
        "TC-RES-SERVICE-API-008": {
          "featureId": "REQ-RES-SERVICE",
          "acId": "AC-07",
          "status": "ACTIVE",
          "apiAutomationIds": [
            "TC-RES-SERVICE-API-008"
          ],
          "uiAutomationIds": [],
          "stepCount": 1
        },
        "TC-RES-SERVICE-API-009": {
          "featureId": "REQ-RES-SERVICE",
          "acId": "AC-08",
          "status": "ACTIVE",
          "apiAutomationIds": [
            "TC-RES-SERVICE-API-009"
          ],
          "uiAutomationIds": [],
          "stepCount": 1
        },
        "TC-RES-SERVICE-UI-001": {
          "featureId": "REQ-RES-SERVICE",
          "acId": "AC-02",
          "status": "ACTIVE",
          "apiAutomationIds": [],
          "uiAutomationIds": [
            "TC-RES-SERVICE-UI-001"
          ],
          "stepCount": 1
        },
        "TC-RES-SERVICE-UI-002": {
          "featureId": "REQ-RES-SERVICE",
          "acId": "AC-04",
          "status": "ACTIVE",
          "apiAutomationIds": [],
          "uiAutomationIds": [
            "TC-RES-SERVICE-UI-002"
          ],
          "stepCount": 1
        }
      }
    }
  },
  "feature": {
    "id": 222,
    "featureId": "REQ-RES-SERVICE",
    "title": "Ресурси — відповідальна служба (CPMA-1298)",
    "description": "Поле ресурсу, редагування ADMIN; суміжні каталог, видимість, Excel та заявки на зміну. Перелік NONE/SZU — припущення за реалізацією, бізнес-підтвердження не отримано.",
    "documentation": "# REQ-RES-SERVICE — Відповідальна служба ресурсу\n\nДжерело: запит користувача 2026-12-14, CPMA-1298. Середовище ERP: dev.\nПоле додається до ресурсів і редагується через адміністративну форму.\nКористувач додатково просить перевірити зміни й коректність суміжних функцій із ресурсами.\n\nПерелік `NONE` / `SZU` та відображення «Без служби» / «СЗУ» — припущення на основі актуального develop, окремого бізнес-підтвердження немає.\nДля API `NONE` означає відсутність служби; у списку — тире, у Excel — порожня клітинка.\n\n| AC | Очікування | Автотести |\n|---|---|---|\n| AC-01 | Створення та читання ресурсу підтримують службу; legacy створення не потребує нового поля. | TC-RES-SERVICE-API-001 |\n| AC-02 | ADMIN змінює й очищає службу через справжню форму; значення зберігається після GET, reopen і reload. | TC-RES-SERVICE-API-002, TC-RES-SERVICE-UI-001 |\n| AC-03 | Невалідні значення та користувач без права редагування не змінюють ресурс чи сусіда. | TC-RES-SERVICE-API-003, TC-RES-SERVICE-API-004 |\n| AC-04 | Фільтр служб працює разом із пошуком, пагінацією та видимістю локації, зберігається після reload. | TC-RES-SERVICE-API-005, TC-RES-SERVICE-UI-002 |\n| AC-05 | Звичайне редагування, PATCH notes, autocomplete, архівація/відновлення не втрачають службу; конкурентне збереження атомарне. | TC-RES-SERVICE-API-001, TC-RES-SERVICE-API-002, TC-RES-SERVICE-API-006 |\n| AC-06 | Excel ресурсів містить службу після старих колонок без зміщення ID, метаданих чи статусу. | TC-RES-SERVICE-API-007, TC-RES-XLS-ID-API-001/002/003 |\n| AC-07 | Запити на зміну ресурсу включають службу у snapshot/diff; погодження застосовує її, відмова залишає поточне значення. | TC-RES-SERVICE-API-008 |\n| AC-08 | Перевірена суміжна регресія ресурсів: залишки, переміщення, техкарти, виробництво, плани, ціни й пошук назв накладних. | TC-RES-SERVICE-API-009 та обрані наявні domain suites; фактичний перелік та прогалини — у звіті |\n\nОчікування AC-03/05–08 — регресійні інваріанти: зміна довідникового атрибута не повинна пошкоджувати права, інші поля, зв'язки чи кількості.\nРозширення UI/Excel відтворює реалізований scope CPMA-1298; не вимагається додавати службу на кожний екран, де згадується ресурс.\n\n## Ізоляція та перегони\n\nВласні root/restricted/control локації, три ресурси, region і reader; наявні довідники лише читаються.\nCleanup відстежує власні ID, деактивує ресурси/користувачів, видаляє region і архівує локації; повторні GET є доказом.\nДва PUT зі спільного snapshot запускаються через barrier. Перевіряється перекриття клієнтських інтервалів і атомарність service/notes.\nБізнес-правила вибору переможця й optimistic locking не погоджені; тест не встановлює пріоритет останнього запиту.\nПерекриття клієнтів не доводить одночасності транзакцій БД.\n",
    "module": "RES",
    "priority": "HIGH",
    "status": "ACTIVE",
    "treeDepth": 0,
    "parentFeatureId": null,
    "acceptanceCriteria": [
      {
        "id": 1187,
        "acId": "AC-01",
        "text": "Ресурс підтримує відповідальну службу при створенні й читанні; legacy POST сумісний.",
        "featureDbId": 222,
        "featureId": "REQ-RES-SERVICE",
        "featureTitle": "Ресурси — відповідальна служба (CPMA-1298)",
        "testIds": [
          "TC-RES-SERVICE-API-001"
        ]
      },
      {
        "id": 1188,
        "acId": "AC-02",
        "text": "ADMIN редагує й очищає службу у формі; GET, повторне відкриття та reload підтверджують збереження.",
        "featureDbId": 222,
        "featureId": "REQ-RES-SERVICE",
        "featureTitle": "Ресурси — відповідальна служба (CPMA-1298)",
        "testIds": [
          "TC-RES-SERVICE-UI-001"
        ]
      },
      {
        "id": 1189,
        "acId": "AC-03",
        "text": "Невалідні значення й користувачі без права редагування не змінюють ресурс чи сусідів.",
        "featureDbId": 222,
        "featureId": "REQ-RES-SERVICE",
        "featureTitle": "Ресурси — відповідальна служба (CPMA-1298)",
        "testIds": [
          "TC-RES-SERVICE-API-003",
          "TC-RES-SERVICE-API-004"
        ]
      },
      {
        "id": 1190,
        "acId": "AC-04",
        "text": "Фільтр служби узгоджений із пошуком, pagination та видимістю локації, зберігається після reload.",
        "featureDbId": 222,
        "featureId": "REQ-RES-SERVICE",
        "featureTitle": "Ресурси — відповідальна служба (CPMA-1298)",
        "testIds": [
          "TC-RES-SERVICE-API-005",
          "TC-RES-SERVICE-UI-002"
        ]
      },
      {
        "id": 1191,
        "acId": "AC-05",
        "text": "Звичайне редагування, PATCH notes, autocomplete, archive/unarchive не втрачають службу; concurrent PUT атомарний.",
        "featureDbId": 222,
        "featureId": "REQ-RES-SERVICE",
        "featureTitle": "Ресурси — відповідальна служба (CPMA-1298)",
        "testIds": [
          "TC-RES-SERVICE-API-002",
          "TC-RES-SERVICE-API-006"
        ]
      },
      {
        "id": 1192,
        "acId": "AC-06",
        "text": "Excel ресурсів містить службу після старих колонок без зміщення ID, метаданих або статусу.",
        "featureDbId": 222,
        "featureId": "REQ-RES-SERVICE",
        "featureTitle": "Ресурси — відповідальна служба (CPMA-1298)",
        "testIds": [
          "TC-RES-SERVICE-API-007"
        ]
      },
      {
        "id": 1193,
        "acId": "AC-07",
        "text": "Заявка на зміну включає службу у snapshot/diff; apply зберігає її, reject не змінює поточне значення.",
        "featureDbId": 222,
        "featureId": "REQ-RES-SERVICE",
        "featureTitle": "Ресурси — відповідальна служба (CPMA-1298)",
        "testIds": [
          "TC-RES-SERVICE-API-008"
        ]
      },
      {
        "id": 1194,
        "acId": "AC-08",
        "text": "Суміжні залишки, переміщення, техкарти, виробництво, плани, ціни та пошук назв накладних працюють після розширення ресурсу; фактичні прогалини явно вказано у звіті.",
        "featureDbId": 222,
        "featureId": "REQ-RES-SERVICE",
        "featureTitle": "Ресурси — відповідальна служба (CPMA-1298)",
        "testIds": [
          "TC-RES-SERVICE-API-009"
        ]
      }
    ]
  },
  "cases": [
    {
      "id": 2765,
      "testId": "TC-RES-SERVICE-API-001",
      "title": "Створення, default та autocomplete служби",
      "description": "src/test/java/com/erp/tests/functional/resource/ResourceResponsibleUnitApiTest.java#createDefaultAndExplicitService",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev, ADMIN; власні parent/scope/control локації та res-service-* ресурси. NONE/SZU — припущення поточного develop.",
      "testData": "Cleanup лише власних ID, архівація і повторний GET.",
      "expectedResult": "NONE без служби; SZU збережено; сусід незмінний.",
      "tags": "resources,responsible-unit,automated,CPMA-1298",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-RES-SERVICE-API-001"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "NOT_RUN",
      "executionStatusSource": "AUTO",
      "executionStatusAt": null,
      "executionStatusComment": null,
      "acceptanceCriterionId": 1187,
      "acId": "AC-01",
      "featureDbId": 222,
      "featureId": "REQ-RES-SERVICE",
      "featureTitle": "Ресурси — відповідальна служба (CPMA-1298)",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Legacy POST і POST із SZU; повторний GET та autocomplete.",
          "expectedText": "NONE без служби; SZU збережено; сусід незмінний."
        }
      ],
      "createdAt": "2026-12-14T11:22:25.935739",
      "updatedAt": "2026-12-14T11:28:09.409654"
    },
    {
      "id": 2766,
      "testId": "TC-RES-SERVICE-API-002",
      "title": "Оновлення та сумісність legacy потоків",
      "description": "src/test/java/com/erp/tests/functional/resource/ResourceResponsibleUnitApiTest.java#updatePreservesMetadataAndLegacyFlows",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev, ADMIN; власні parent/scope/control локації та res-service-* ресурси. NONE/SZU — припущення поточного develop.",
      "testData": "Cleanup лише власних ID, архівація і повторний GET.",
      "expectedResult": "Служба збережена до явного NONE, метадані й сусід незмінні.",
      "tags": "resources,responsible-unit,automated,CPMA-1298",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-RES-SERVICE-API-002"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "NOT_RUN",
      "executionStatusSource": "AUTO",
      "executionStatusAt": null,
      "executionStatusComment": null,
      "acceptanceCriterionId": 1191,
      "acId": "AC-05",
      "featureDbId": 222,
      "featureId": "REQ-RES-SERVICE",
      "featureTitle": "Ресурси — відповідальна служба (CPMA-1298)",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "SZU, PUT без поля/null, PATCH notes, archive/unarchive, NONE.",
          "expectedText": "Служба збережена до явного NONE, метадані й сусід незмінні."
        }
      ],
      "createdAt": "2026-12-14T11:22:53.670668",
      "updatedAt": "2026-12-14T11:28:09.650829"
    },
    {
      "id": 2767,
      "testId": "TC-RES-SERVICE-API-003",
      "title": "Невалідна служба не змінює ресурс",
      "description": "src/test/java/com/erp/tests/functional/resource/ResourceResponsibleUnitApiTest.java#invalidServiceCannotMutateResource",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev, ADMIN; власні parent/scope/control локації та res-service-* ресурси. NONE/SZU — припущення поточного develop.",
      "testData": "Cleanup лише власних ID, архівація і повторний GET.",
      "expectedResult": "400; повторний GET ресурсу та сусіда незмінний.",
      "tags": "resources,responsible-unit,automated,CPMA-1298",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-RES-SERVICE-API-003"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "NOT_RUN",
      "executionStatusSource": "AUTO",
      "executionStatusAt": null,
      "executionStatusComment": null,
      "acceptanceCriterionId": 1189,
      "acId": "AC-03",
      "featureDbId": 222,
      "featureId": "REQ-RES-SERVICE",
      "featureTitle": "Ресурси — відповідальна служба (CPMA-1298)",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "PUT unknown, szu та порожній рядок.",
          "expectedText": "400; повторний GET ресурсу та сусіда незмінний."
        }
      ],
      "createdAt": "2026-12-14T11:23:21.466285",
      "updatedAt": "2026-12-14T11:28:09.882532"
    },
    {
      "id": 2768,
      "testId": "TC-RES-SERVICE-API-004",
      "title": "Reader і anonymous не редагують службу",
      "description": "src/test/java/com/erp/tests/functional/resource/ResourceResponsibleUnitApiTest.java#readerAndAnonymousCannotEditService",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev, ADMIN; власні parent/scope/control локації та res-service-* ресурси. NONE/SZU — припущення поточного develop.",
      "testData": "Cleanup лише власних ID, архівація і повторний GET.",
      "expectedResult": "401/403; ресурс і сусід незмінні.",
      "tags": "resources,responsible-unit,automated,CPMA-1298",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-RES-SERVICE-API-004"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "NOT_RUN",
      "executionStatusSource": "AUTO",
      "executionStatusAt": null,
      "executionStatusComment": null,
      "acceptanceCriterionId": 1189,
      "acId": "AC-03",
      "featureDbId": 222,
      "featureId": "REQ-RES-SERVICE",
      "featureTitle": "Ресурси — відповідальна служба (CPMA-1298)",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Власний scoped reader без resource.manage та anonymous надсилають PUT SZU.",
          "expectedText": "401/403; ресурс і сусід незмінні."
        }
      ],
      "createdAt": "2026-12-14T11:23:49.278472",
      "updatedAt": "2026-12-14T11:28:10.093917"
    },
    {
      "id": 2769,
      "testId": "TC-RES-SERVICE-API-005",
      "title": "Фільтр служби, видимість та пагінація",
      "description": "src/test/java/com/erp/tests/functional/resource/ResourceResponsibleUnitApiTest.java#serviceFilterPreservesVisibilityAndPagination",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev, ADMIN; власні parent/scope/control локації та res-service-* ресурси. NONE/SZU — припущення поточного develop.",
      "testData": "Cleanup лише власних ID, архівація і повторний GET.",
      "expectedResult": "Точні ID і count; жодного витоку hidden; сусід незмінний.",
      "tags": "resources,responsible-unit,automated,CPMA-1298",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-RES-SERVICE-API-005"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "NOT_RUN",
      "executionStatusSource": "AUTO",
      "executionStatusAt": null,
      "executionStatusComment": null,
      "acceptanceCriterionId": 1190,
      "acId": "AC-04",
      "featureDbId": 222,
      "featureId": "REQ-RES-SERVICE",
      "featureTitle": "Ресурси — відповідальна служба (CPMA-1298)",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "SZU/NONE, name/isActive, global/restricted/control, size=1 page=0/1.",
          "expectedText": "Точні ID і count; жодного витоку hidden; сусід незмінний."
        }
      ],
      "createdAt": "2026-12-14T11:24:17.063201",
      "updatedAt": "2026-12-14T11:28:10.286793"
    },
    {
      "id": 2770,
      "testId": "TC-RES-SERVICE-API-006",
      "title": "Конкурентні PUT зберігають атомарний snapshot",
      "description": "src/test/java/com/erp/tests/functional/resource/ResourceResponsibleUnitApiTest.java#concurrentEditsPersistWholePayload",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev, ADMIN; власні parent/scope/control локації та res-service-* ресурси. NONE/SZU — припущення поточного develop.",
      "testData": "Cleanup лише власних ID, архівація і повторний GET.",
      "expectedResult": "Клієнтські інтервали перекриваються; GET має цілий payload одного переможця, без змішування; сусід незмінний.",
      "tags": "resources,responsible-unit,automated,CPMA-1298",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-RES-SERVICE-API-006"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "NOT_RUN",
      "executionStatusSource": "AUTO",
      "executionStatusAt": null,
      "executionStatusComment": null,
      "acceptanceCriterionId": 1191,
      "acId": "AC-05",
      "featureDbId": 222,
      "featureId": "REQ-RES-SERVICE",
      "featureTitle": "Ресурси — відповідальна служба (CPMA-1298)",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Два прогріті PUT через barrier зі спільного snapshot, різні service/notes.",
          "expectedText": "Клієнтські інтервали перекриваються; GET має цілий payload одного переможця, без змішування; сусід незмінний."
        }
      ],
      "createdAt": "2026-12-14T11:24:44.83435",
      "updatedAt": "2026-12-14T11:28:10.473597"
    },
    {
      "id": 2771,
      "testId": "TC-RES-SERVICE-API-007",
      "title": "Служба в Excel без зміщення старих колонок",
      "description": "src/test/java/com/erp/tests/functional/resource/ResourceResponsibleUnitApiTest.java#excelContainsServiceWithoutShiftingLegacyColumns",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev, ADMIN; власні parent/scope/control локації та res-service-* ресурси. NONE/SZU — припущення поточного develop.",
      "testData": "Cleanup лише власних ID, архівація і повторний GET.",
      "expectedResult": "11 колонок; СЗУ для SZU, порожньо для NONE; GET незмінний.",
      "tags": "resources,responsible-unit,automated,CPMA-1298",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-RES-SERVICE-API-007"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "NOT_RUN",
      "executionStatusSource": "AUTO",
      "executionStatusAt": null,
      "executionStatusComment": null,
      "acceptanceCriterionId": 1192,
      "acId": "AC-06",
      "featureDbId": 222,
      "featureId": "REQ-RES-SERVICE",
      "featureTitle": "Ресурси — відповідальна служба (CPMA-1298)",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Завантажити Excel; прочитати POI headers, ID, name/status/service власного та контрольного ресурсів.",
          "expectedText": "11 колонок; СЗУ для SZU, порожньо для NONE; GET незмінний."
        }
      ],
      "createdAt": "2026-12-14T11:25:12.62549",
      "updatedAt": "2026-12-14T11:28:10.668428"
    },
    {
      "id": 2772,
      "testId": "TC-RES-SERVICE-API-008",
      "title": "Snapshot, diff, apply та reject заявки",
      "description": "src/test/java/com/erp/tests/functional/resource/ResourceResponsibleUnitApiTest.java#changeRequestSnapshotsApplyAndRejectService",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev, ADMIN; власні parent/scope/control локації та res-service-* ресурси. NONE/SZU — припущення поточного develop.",
      "testData": "Cleanup лише власних ID, архівація і повторний GET.",
      "expectedResult": "base NONE, proposed SZU, diff responsibleUnit, applied SZU, replay 409, reject зберігає SZU; сусід незмінний.",
      "tags": "resources,responsible-unit,automated,CPMA-1298",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-RES-SERVICE-API-008"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "NOT_RUN",
      "executionStatusSource": "AUTO",
      "executionStatusAt": null,
      "executionStatusComment": null,
      "acceptanceCriterionId": 1193,
      "acId": "AC-07",
      "featureDbId": 222,
      "featureId": "REQ-RES-SERVICE",
      "featureTitle": "Ресурси — відповідальна служба (CPMA-1298)",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "UPDATE proposal SZU: pending/apply/replay; потім NONE reject.",
          "expectedText": "base NONE, proposed SZU, diff responsibleUnit, applied SZU, replay 409, reject зберігає SZU; сусід незмінний."
        }
      ],
      "createdAt": "2026-12-14T11:25:40.386427",
      "updatedAt": "2026-12-14T11:28:10.865743"
    },
    {
      "id": 2775,
      "testId": "TC-RES-SERVICE-API-009",
      "title": "Зміна служби не ламає stock, recipe, plan і production",
      "description": "src/test/java/com/erp/tests/functional/resource/ResourceResponsibleUnitApiTest.java#serviceChangePreservesStockRecipePlanAndProduction",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev, ADMIN; власні parent/scope/control локації та res-service-* ресурси. NONE/SZU — припущення поточного develop.",
      "testData": "Cleanup лише власних ID, архівація і повторний GET.",
      "expectedResult": "Stock до зміни незмінний; після виготовлення 27/6/9; після rollback як до; рецепт, ціни та control незмінні; SZU збережено.",
      "tags": "resources,responsible-unit,automated,CPMA-1298",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-RES-SERVICE-API-009"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "NOT_RUN",
      "executionStatusSource": "AUTO",
      "executionStatusAt": null,
      "executionStatusComment": null,
      "acceptanceCriterionId": 1194,
      "acId": "AC-08",
      "featureDbId": 222,
      "featureId": "REQ-RES-SERVICE",
      "featureTitle": "Ресурси — відповідальна служба (CPMA-1298)",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Отримати 30 сировини; змінити службу; створити план 6/6 і 3 виготовлення; rollback.",
          "expectedText": "Stock до зміни незмінний; після виготовлення 27/6/9; після rollback як до; рецепт, ціни та control незмінні; SZU збережено."
        }
      ],
      "createdAt": "2026-12-14T11:28:11.001003",
      "updatedAt": "2026-12-14T11:28:11.028716"
    },
    {
      "id": 2773,
      "testId": "TC-RES-SERVICE-UI-001",
      "title": "ADMIN редагує й очищає службу після reload",
      "description": "src/test/java/com/erp/tests/ui/ResourceResponsibleUnitUiTest.java#adminEditsAndClearsServiceWithReload",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev, ADMIN; власні parent/scope/control локації та res-service-* ресурси. NONE/SZU — припущення поточного develop.",
      "testData": "Cleanup лише власних ID, архівація і повторний GET.",
      "expectedResult": "Значення збережено та відновлено; ключові PNG; сусід незмінний.",
      "tags": "resources,responsible-unit,automated,CPMA-1298",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-RES-SERVICE-UI-001"
      ],
      "parameterized": false,
      "executionStatus": "NOT_RUN",
      "executionStatusSource": "AUTO",
      "executionStatusAt": null,
      "executionStatusComment": null,
      "acceptanceCriterionId": 1188,
      "acId": "AC-02",
      "featureDbId": 222,
      "featureId": "REQ-RES-SERVICE",
      "featureTitle": "Ресурси — відповідальна служба (CPMA-1298)",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Справжня форма: NONE→SZU, Зберегти, GET, reopen/reload; SZU→NONE.",
          "expectedText": "Значення збережено та відновлено; ключові PNG; сусід незмінний."
        }
      ],
      "createdAt": "2026-12-14T11:26:08.134542",
      "updatedAt": "2026-12-14T11:28:11.239728"
    },
    {
      "id": 2774,
      "testId": "TC-RES-SERVICE-UI-002",
      "title": "UI фільтр, reload і видимість служби",
      "description": "src/test/java/com/erp/tests/ui/ResourceResponsibleUnitUiTest.java#dictionaryFilterAndReloadPreserveServiceAndVisibility",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev, ADMIN; власні parent/scope/control локації та res-service-* ресурси. NONE/SZU — припущення поточного develop.",
      "testData": "Cleanup лише власних ID, архівація і повторний GET.",
      "expectedResult": "Точні видимі рядки, колонка СЗУ; hidden не з’являється; PNG та незмінний сусід.",
      "tags": "resources,responsible-unit,automated,CPMA-1298",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-RES-SERVICE-UI-002"
      ],
      "parameterized": false,
      "executionStatus": "NOT_RUN",
      "executionStatusSource": "AUTO",
      "executionStatusAt": null,
      "executionStatusComment": null,
      "acceptanceCriterionId": 1190,
      "acId": "AC-04",
      "featureDbId": 222,
      "featureId": "REQ-RES-SERVICE",
      "featureTitle": "Ресурси — відповідальна служба (CPMA-1298)",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Фільтр SZU→reload→NONE→усі, пошук у власній restricted локації.",
          "expectedText": "Точні видимі рядки, колонка СЗУ; hidden не з’являється; PNG та незмінний сусід."
        }
      ],
      "createdAt": "2026-12-14T11:26:35.890277",
      "updatedAt": "2026-12-14T11:28:11.44044"
    }
  ],
  "readbackVerified": true
}
```
