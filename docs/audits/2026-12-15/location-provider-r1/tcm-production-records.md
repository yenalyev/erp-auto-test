# TCM evidence

```json
{
  "endpoint": "http://tcm.local",
  "report": {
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
        "AC-06"
      ]
    },
    "testCases": {
      "created": [],
      "updated": [
        "TC-LOC-PROVIDER-API-001",
        "TC-LOC-PROVIDER-API-002",
        "TC-LOC-PROVIDER-API-003",
        "TC-LOC-PROVIDER-API-004",
        "TC-LOC-PROVIDER-API-005",
        "TC-LOC-PROVIDER-API-006",
        "TC-LOC-PROVIDER-UI-001",
        "TC-LOC-PROVIDER-UI-002"
      ]
    },
    "verification": {
      "featureId": "REQ-LOC-PROVIDER",
      "parentFeatureId": null,
      "status": "ACTIVE",
      "documentationLength": 2350,
      "documentationSha256": "0f5e8edde6b6b3003a3f1d5a21781f9e2787ca38220d8d850091c8457358b045",
      "sourceDocumentationSha256": "0f5e8edde6b6b3003a3f1d5a21781f9e2787ca38220d8d850091c8457358b045",
      "requiredAcPresent": true,
      "managedAcCount": 6,
      "managedCaseCount": 8,
      "automatedCaseCount": 8,
      "manualCaseCount": 0,
      "allCasesPresent": true,
      "documentationMatchesSource": true,
      "testCases": {
        "TC-LOC-PROVIDER-API-001": {
          "featureId": "REQ-LOC-PROVIDER",
          "acId": "AC-01",
          "status": "ACTIVE",
          "apiAutomationIds": [
            "TC-LOC-PROVIDER-API-001"
          ],
          "uiAutomationIds": [],
          "stepCount": 1
        },
        "TC-LOC-PROVIDER-API-002": {
          "featureId": "REQ-LOC-PROVIDER",
          "acId": "AC-03",
          "status": "ACTIVE",
          "apiAutomationIds": [
            "TC-LOC-PROVIDER-API-002"
          ],
          "uiAutomationIds": [],
          "stepCount": 1
        },
        "TC-LOC-PROVIDER-API-003": {
          "featureId": "REQ-LOC-PROVIDER",
          "acId": "AC-05",
          "status": "ACTIVE",
          "apiAutomationIds": [
            "TC-LOC-PROVIDER-API-003"
          ],
          "uiAutomationIds": [],
          "stepCount": 1
        },
        "TC-LOC-PROVIDER-API-004": {
          "featureId": "REQ-LOC-PROVIDER",
          "acId": "AC-04",
          "status": "ACTIVE",
          "apiAutomationIds": [
            "TC-LOC-PROVIDER-API-004"
          ],
          "uiAutomationIds": [],
          "stepCount": 1
        },
        "TC-LOC-PROVIDER-API-005": {
          "featureId": "REQ-LOC-PROVIDER",
          "acId": "AC-03",
          "status": "ACTIVE",
          "apiAutomationIds": [
            "TC-LOC-PROVIDER-API-005"
          ],
          "uiAutomationIds": [],
          "stepCount": 1
        },
        "TC-LOC-PROVIDER-API-006": {
          "featureId": "REQ-LOC-PROVIDER",
          "acId": "AC-06",
          "status": "ACTIVE",
          "apiAutomationIds": [
            "TC-LOC-PROVIDER-API-006"
          ],
          "uiAutomationIds": [],
          "stepCount": 1
        },
        "TC-LOC-PROVIDER-UI-001": {
          "featureId": "REQ-LOC-PROVIDER",
          "acId": "AC-02",
          "status": "ACTIVE",
          "apiAutomationIds": [],
          "uiAutomationIds": [
            "TC-LOC-PROVIDER-UI-001"
          ],
          "stepCount": 1
        },
        "TC-LOC-PROVIDER-UI-002": {
          "featureId": "REQ-LOC-PROVIDER",
          "acId": "AC-03",
          "status": "ACTIVE",
          "apiAutomationIds": [],
          "uiAutomationIds": [
            "TC-LOC-PROVIDER-UI-002"
          ],
          "stepCount": 1
        }
      }
    }
  },
  "feature": {
    "id": 223,
    "featureId": "REQ-LOC-PROVIDER",
    "title": "Локації — опційне джерело постачання (приналежність)",
    "description": "Погоджено 2026-12-15: наявне Джерело постачання/provider відповідає запитаній Приналежності; редагування через адмінку.",
    "documentation": "# REQ-LOC-PROVIDER — Джерело постачання локації\n\nДжерело: запит користувача 2026-12-15: опційна «Приналежність» (МОУ,\nАрсенал, Фонд тощо), редагування через адмінку. Уточнення того самого дня:\nнаявне «Джерело постачання» (`provider`) — це потрібне поле.\nПоле `relation` («Внутрішній/Зовнішній») має незалежне призначення.\n\n## Критерії приймання\n\n- **AC-01:** Локація може бути створена без джерела постачання або з ним;\n  повторний GET зберігає обране значення. МОУ та Арсенал — приклади із запиту.\n- **AC-02:** ADMIN обирає, змінює та очищає джерело у формі адмінки.\n  Збереження, повторне відкриття та reload відображають актуальне значення.\n- **AC-03:** Зміна джерела не змінює relation, parent, kind, features,\n  інші метадані чи сусідню локацію. Звичайне редагування та архівація /\n  розархівація зберігають джерело. Скасування форми не зберігає зміни.\n- **AC-04:** Користувач лише з правом читання локації та анонімний клієнт\n  не можуть змінити джерело; відхилений запит не змінює даних.\n- **AC-05:** Невідоме значення enum відхиляється без зміни локації та сусідів.\n- **AC-06:** Конкурентні повні збереження не утворюють змішаний snapshot\n  джерела та інших полів; остаточний стан відповідає цілому успішному payload.\n  Порядок переможця не визначений; контрольований конфлікт допустимий.\n\n## Межі контракту та автоматизації\n\nAPI payload відповідає StorageUpdatePage → StorageForm → toStorageRequest:\nповний PUT зі збереженого snapshot, `parentId` із `parent.id`, `provider`\nабо явний `null` для очищення. Старий POST без поля має залишатися сумісним.\nЗначення GOVERNMENT=МОУ, ARSENAL=АРСЕНАЛ використані як приклади.\nУ свіжому Forgejo enum також має MARIKEIT, BGV, VOLUNTEER; вимога не\nвизначає закритого повного списку чи окремого літерала FUND. Перевірка\nнаявності конкретного пункту «Фонд» потребує уточнення його назви.\n\nПокриття: TC-LOC-PROVIDER-API-001…006 і TC-LOC-PROVIDER-UI-001…002.\nВласні parent/target/control локації створюються ADMIN; reader отримує\n`location.read` лише на target. Cleanup архівує тільки власні ID й перевіряє\n`active=false` через GET. Конкурентний сценарій обов'язковий через редагування\nодного запису; перекриття клієнтських інтервалів не доводить перекриття БД.\nЗлиття незалежних змін зі старих повних PUT не є погодженою вимогою.\n\nЗвіт: [dev, 2026-12-15](audits/2026-12-15/location-provider-r1/report.md).\n",
    "module": "LOC",
    "priority": "HIGH",
    "status": "ACTIVE",
    "treeDepth": 0,
    "parentFeatureId": null,
    "acceptanceCriteria": [
      {
        "id": 1196,
        "acId": "AC-01",
        "text": "Локація створюється без джерела або з ним; повторний GET зберігає значення.",
        "featureDbId": 223,
        "featureId": "REQ-LOC-PROVIDER",
        "featureTitle": "Локації — опційне джерело постачання (приналежність)",
        "testIds": [
          "TC-LOC-PROVIDER-API-001"
        ]
      },
      {
        "id": 1197,
        "acId": "AC-02",
        "text": "ADMIN обирає, змінює та очищає джерело в адмінці; збереження, reopen і reload підтверджують актуальний стан.",
        "featureDbId": 223,
        "featureId": "REQ-LOC-PROVIDER",
        "featureTitle": "Локації — опційне джерело постачання (приналежність)",
        "testIds": [
          "TC-LOC-PROVIDER-UI-001"
        ]
      },
      {
        "id": 1198,
        "acId": "AC-03",
        "text": "Джерело незалежне від relation/parent/kind/features та сусідів; rename, archive/unarchive його зберігають, Cancel не зберігає зміни.",
        "featureDbId": 223,
        "featureId": "REQ-LOC-PROVIDER",
        "featureTitle": "Локації — опційне джерело постачання (приналежність)",
        "testIds": [
          "TC-LOC-PROVIDER-API-002",
          "TC-LOC-PROVIDER-API-005",
          "TC-LOC-PROVIDER-UI-002"
        ]
      },
      {
        "id": 1199,
        "acId": "AC-04",
        "text": "Reader лише на власній локації та anonymous не можуть змінити джерело; відмова не змінює дані.",
        "featureDbId": 223,
        "featureId": "REQ-LOC-PROVIDER",
        "featureTitle": "Локації — опційне джерело постачання (приналежність)",
        "testIds": [
          "TC-LOC-PROVIDER-API-004"
        ]
      },
      {
        "id": 1200,
        "acId": "AC-05",
        "text": "Невідоме значення enum відхиляється без зміни локації та сусідів.",
        "featureDbId": 223,
        "featureId": "REQ-LOC-PROVIDER",
        "featureTitle": "Локації — опційне джерело постачання (приналежність)",
        "testIds": [
          "TC-LOC-PROVIDER-API-003"
        ]
      },
      {
        "id": 1201,
        "acId": "AC-06",
        "text": "Конкурентні збереження не утворюють змішаний snapshot; кінцевий стан відповідає цілому успішному payload.",
        "featureDbId": 223,
        "featureId": "REQ-LOC-PROVIDER",
        "featureTitle": "Локації — опційне джерело постачання (приналежність)",
        "testIds": [
          "TC-LOC-PROVIDER-API-006"
        ]
      }
    ]
  },
  "cases": [
    {
      "id": 2784,
      "testId": "TC-LOC-PROVIDER-API-001",
      "title": "Опційне джерело при створенні та повторне читання",
      "description": "src/test/java/com/erp/tests/functional/storage/StorageProviderApiTest.java#optionalCreateAndRead\nPOST без provider, з null, GOVERNMENT та ARSENAL; GET і filtered list.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN; власні parent/target/control створені fixtures, cleanup лише власних ID із GET active=false.",
      "testData": null,
      "expectedResult": "Без значення null; обране збережено; parent/control незмінні.",
      "tags": "locations,provider,automated,dev",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-LOC-PROVIDER-API-001"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-15T11:48:33",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1196,
      "acId": "AC-01",
      "featureDbId": 223,
      "featureId": "REQ-LOC-PROVIDER",
      "featureTitle": "Локації — опційне джерело постачання (приналежність)",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "POST без provider, з null, GOVERNMENT та ARSENAL; GET і filtered list.",
          "expectedText": "Без значення null; обране збережено; parent/control незмінні."
        }
      ],
      "createdAt": "2026-12-15T09:38:23.083585",
      "updatedAt": "2026-12-15T09:53:47.142925"
    },
    {
      "id": 2785,
      "testId": "TC-LOC-PROVIDER-API-002",
      "title": "Зміна, очищення й звичайне редагування зберігають метадані",
      "description": "src/test/java/com/erp/tests/functional/storage/StorageProviderApiTest.java#updateClearAndPreserveMetadata\nПовний PUT зі snapshot: GOVERNMENT → ARSENAL → null; звичайна зміна alias через StorageDataFactory.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN; власні parent/target/control створені fixtures, cleanup лише власних ID із GET active=false.",
      "testData": null,
      "expectedResult": "provider та alias правильні; усі інші поля й сусіди незмінні.",
      "tags": "locations,provider,automated,dev",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-LOC-PROVIDER-API-002"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-15T11:49:14",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1198,
      "acId": "AC-03",
      "featureDbId": 223,
      "featureId": "REQ-LOC-PROVIDER",
      "featureTitle": "Локації — опційне джерело постачання (приналежність)",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Повний PUT зі snapshot: GOVERNMENT → ARSENAL → null; звичайна зміна alias через StorageDataFactory.",
          "expectedText": "provider та alias правильні; усі інші поля й сусіди незмінні."
        }
      ],
      "createdAt": "2026-12-15T09:38:23.239887",
      "updatedAt": "2026-12-15T09:53:47.417653"
    },
    {
      "id": 2786,
      "testId": "TC-LOC-PROVIDER-API-003",
      "title": "Невідомий provider відхилено без зміни даних",
      "description": "src/test/java/com/erp/tests/functional/storage/StorageProviderApiTest.java#unknownProviderCannotMutate\nPUT UNKNOWN_PROVIDER та government.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN; власні parent/target/control створені fixtures, cleanup лише власних ID із GET active=false.",
      "testData": null,
      "expectedResult": "400; повний persisted snapshot target/parent/control незмінний.",
      "tags": "locations,provider,automated,dev",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-LOC-PROVIDER-API-003"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-15T11:49:05",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1200,
      "acId": "AC-05",
      "featureDbId": 223,
      "featureId": "REQ-LOC-PROVIDER",
      "featureTitle": "Локації — опційне джерело постачання (приналежність)",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "PUT UNKNOWN_PROVIDER та government.",
          "expectedText": "400; повний persisted snapshot target/parent/control незмінний."
        }
      ],
      "createdAt": "2026-12-15T09:38:23.404183",
      "updatedAt": "2026-12-15T09:53:47.647851"
    },
    {
      "id": 2787,
      "testId": "TC-LOC-PROVIDER-API-004",
      "title": "Reader і anonymous не змінюють джерело",
      "description": "src/test/java/com/erp/tests/functional/storage/StorageProviderApiTest.java#readerAndAnonymousCannotEdit\nВласний reader з location.read лише на target та anonymous надсилають PUT ARSENAL.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN; власні parent/target/control створені fixtures, cleanup лише власних ID із GET active=false.",
      "testData": null,
      "expectedResult": "Reader GET 200, PUT 403; anonymous 401/403; дані незмінні.",
      "tags": "locations,provider,automated,dev",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-LOC-PROVIDER-API-004"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "FAIL",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-15T11:48:45",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1199,
      "acId": "AC-04",
      "featureDbId": 223,
      "featureId": "REQ-LOC-PROVIDER",
      "featureTitle": "Локації — опційне джерело постачання (приналежність)",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Власний reader з location.read лише на target та anonymous надсилають PUT ARSENAL.",
          "expectedText": "Reader GET 200, PUT 403; anonymous 401/403; дані незмінні."
        }
      ],
      "createdAt": "2026-12-15T09:38:23.557572",
      "updatedAt": "2026-12-15T09:53:47.859099"
    },
    {
      "id": 2788,
      "testId": "TC-LOC-PROVIDER-API-005",
      "title": "Архівація та розархівація зберігають джерело",
      "description": "src/test/java/com/erp/tests/functional/storage/StorageProviderApiTest.java#archiveAndUnarchivePreserveProvider\nGOVERNMENT, archive, GET, unarchive, GET.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN; власні parent/target/control створені fixtures, cleanup лише власних ID із GET active=false.",
      "testData": null,
      "expectedResult": "active false/true; provider і решта метаданих збережені; сусіди незмінні.",
      "tags": "locations,provider,automated,dev",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-LOC-PROVIDER-API-005"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-15T11:48:18",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1198,
      "acId": "AC-03",
      "featureDbId": 223,
      "featureId": "REQ-LOC-PROVIDER",
      "featureTitle": "Локації — опційне джерело постачання (приналежність)",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "GOVERNMENT, archive, GET, unarchive, GET.",
          "expectedText": "active false/true; provider і решта метаданих збережені; сусіди незмінні."
        }
      ],
      "createdAt": "2026-12-15T09:38:23.719043",
      "updatedAt": "2026-12-15T09:53:48.059356"
    },
    {
      "id": 2789,
      "testId": "TC-LOC-PROVIDER-API-006",
      "title": "Конкурентні PUT зберігають цілий snapshot",
      "description": "src/test/java/com/erp/tests/functional/storage/StorageProviderApiTest.java#concurrentSavesPersistWholePayload\nДва прогріті PUT через barrier зі спільного snapshot: GOVERNMENT/alias A та ARSENAL/alias B.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN; власні parent/target/control створені fixtures, cleanup лише власних ID із GET active=false.",
      "testData": null,
      "expectedResult": "Інтервали перекриваються; 200 або 409, хоча б один 200; фінальна пара відповідає успішному payload; сусіди незмінні.",
      "tags": "locations,provider,automated,dev",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-LOC-PROVIDER-API-006"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-15T11:48:27",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1201,
      "acId": "AC-06",
      "featureDbId": 223,
      "featureId": "REQ-LOC-PROVIDER",
      "featureTitle": "Локації — опційне джерело постачання (приналежність)",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Два прогріті PUT через barrier зі спільного snapshot: GOVERNMENT/alias A та ARSENAL/alias B.",
          "expectedText": "Інтервали перекриваються; 200 або 409, хоча б один 200; фінальна пара відповідає успішному payload; сусіди незмінні."
        }
      ],
      "createdAt": "2026-12-15T09:38:23.884579",
      "updatedAt": "2026-12-15T09:53:48.285079"
    },
    {
      "id": 2790,
      "testId": "TC-LOC-PROVIDER-UI-001",
      "title": "ADMIN обирає, змінює та очищає джерело після reload",
      "description": "src/test/java/com/erp/tests/ui/StorageProviderUiTest.java#adminEditsAndClearsWithReload\nСправжня форма: МОУ → АРСЕНАЛ → Clear; кожен раз Зберегти, GET, повторне відкриття та reload.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN; власні parent/target/control створені fixtures, cleanup лише власних ID із GET active=false.",
      "testData": null,
      "expectedResult": "Значення або Не обрано відновлене; інші поля й сусіди незмінні; PNG ключових кроків.",
      "tags": "locations,provider,automated,dev",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-LOC-PROVIDER-UI-001"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-15T11:49:26",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1197,
      "acId": "AC-02",
      "featureDbId": 223,
      "featureId": "REQ-LOC-PROVIDER",
      "featureTitle": "Локації — опційне джерело постачання (приналежність)",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Справжня форма: МОУ → АРСЕНАЛ → Clear; кожен раз Зберегти, GET, повторне відкриття та reload.",
          "expectedText": "Значення або Не обрано відновлене; інші поля й сусіди незмінні; PNG ключових кроків."
        }
      ],
      "createdAt": "2026-12-15T09:38:24.040636",
      "updatedAt": "2026-12-15T09:53:48.495307"
    },
    {
      "id": 2791,
      "testId": "TC-LOC-PROVIDER-UI-002",
      "title": "Скасування зміни джерела не зберігає форму",
      "description": "src/test/java/com/erp/tests/ui/StorageProviderUiTest.java#cancelDoesNotPersistProvider\nПочаткове GOVERNMENT; у формі обрати ARSENAL, Скасувати, відкрити знову.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN; власні parent/target/control створені fixtures, cleanup лише власних ID із GET active=false.",
      "testData": null,
      "expectedResult": "МОУ відновлене, persisted snapshot target/parent/control незмінний; PNG.",
      "tags": "locations,provider,automated,dev",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-LOC-PROVIDER-UI-002"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-15T11:49:55",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1198,
      "acId": "AC-03",
      "featureDbId": 223,
      "featureId": "REQ-LOC-PROVIDER",
      "featureTitle": "Локації — опційне джерело постачання (приналежність)",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Початкове GOVERNMENT; у формі обрати ARSENAL, Скасувати, відкрити знову.",
          "expectedText": "МОУ відновлене, persisted snapshot target/parent/control незмінний; PNG."
        }
      ],
      "createdAt": "2026-12-15T09:38:24.199496",
      "updatedAt": "2026-12-15T09:53:48.689574"
    }
  ],
  "readbackVerified": true
}
```
