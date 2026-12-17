# TCM evidence

```json
{
  "endpoint": "http://tcm.local",
  "imported": {
    "runId": 600,
    "matched": 8,
    "created": 8,
    "updated": 0,
    "skippedManual": 0,
    "skippedOutOfScope": 0,
    "unmatched": [],
    "outOfScope": []
  },
  "run": {
    "id": 600,
    "name": "AUTO Location provider — dev location-provider-dev-20261215-r3",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 120,
    "testPlanName": "AUTO TP REQ-LOC-PROVIDER",
    "startedAt": "2026-12-15T09:56:47.081202",
    "completedAt": "2026-12-15T09:56:47.433624",
    "createdAt": "2026-12-15T09:56:47.081349",
    "items": [
      {
        "id": 21822,
        "testId": "TC-LOC-PROVIDER-API-001",
        "title": "Опційне джерело при створенні та повторне читання",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-LOC-PROVIDER-API-001",
        "executedAt": "2026-12-15T11:54:16"
      },
      {
        "id": 21823,
        "testId": "TC-LOC-PROVIDER-API-002",
        "title": "Зміна, очищення й звичайне редагування зберігають метадані",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-LOC-PROVIDER-API-002",
        "executedAt": "2026-12-15T11:55:03"
      },
      {
        "id": 21824,
        "testId": "TC-LOC-PROVIDER-API-003",
        "title": "Невідомий provider відхилено без зміни даних",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-LOC-PROVIDER-API-003",
        "executedAt": "2026-12-15T11:54:53"
      },
      {
        "id": 21825,
        "testId": "TC-LOC-PROVIDER-API-004",
        "title": "Reader і anonymous не змінюють джерело",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-LOC-PROVIDER-API-004",
        "executedAt": "2026-12-15T11:54:31"
      },
      {
        "id": 21826,
        "testId": "TC-LOC-PROVIDER-API-005",
        "title": "Архівація та розархівація зберігають джерело",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-LOC-PROVIDER-API-005",
        "executedAt": "2026-12-15T11:54:00"
      },
      {
        "id": 21827,
        "testId": "TC-LOC-PROVIDER-API-006",
        "title": "Конкурентні PUT зберігають цілий snapshot",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-LOC-PROVIDER-API-006",
        "executedAt": "2026-12-15T11:54:10"
      },
      {
        "id": 21828,
        "testId": "TC-LOC-PROVIDER-UI-001",
        "title": "ADMIN обирає, змінює та очищає джерело після reload",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-LOC-PROVIDER-UI-001",
        "executedAt": "2026-12-15T11:55:15"
      },
      {
        "id": 21829,
        "testId": "TC-LOC-PROVIDER-UI-002",
        "title": "Скасування зміни джерела не зберігає форму",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-LOC-PROVIDER-UI-002",
        "executedAt": "2026-12-15T11:55:48"
      }
    ]
  },
  "cases": [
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
      "executionStatusAt": "2026-12-15T11:55:15",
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
      "updatedAt": "2026-12-15T09:56:47.398032"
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
      "executionStatusAt": "2026-12-15T11:54:53",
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
      "updatedAt": "2026-12-15T09:56:47.228036"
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
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-15T11:54:31",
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
      "updatedAt": "2026-12-15T09:56:47.267189"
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
      "executionStatusAt": "2026-12-15T11:55:03",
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
      "updatedAt": "2026-12-15T09:56:47.185381"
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
      "executionStatusAt": "2026-12-15T11:54:00",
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
      "updatedAt": "2026-12-15T09:56:47.312651"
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
      "executionStatusAt": "2026-12-15T11:55:48",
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
      "updatedAt": "2026-12-15T09:56:47.442601"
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
      "executionStatusAt": "2026-12-15T11:54:10",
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
      "updatedAt": "2026-12-15T09:56:47.361038"
    },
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
      "executionStatusAt": "2026-12-15T11:54:16",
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
      "updatedAt": "2026-12-15T09:56:47.150031"
    }
  ],
  "readbackVerified": true
}
```
