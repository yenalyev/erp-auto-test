# TCM evidence

```json
{
  "endpoint": "http://localhost:18100",
  "imported": {
    "runId": 276,
    "matched": 8,
    "created": 8,
    "updated": 0,
    "skippedManual": 0,
    "skippedOutOfScope": 0,
    "unmatched": [],
    "outOfScope": []
  },
  "run": {
    "id": 276,
    "name": "AUTO Location provider — dev location-provider-dev-20261215-r1",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 61,
    "testPlanName": "AUTO TP REQ-LOC-PROVIDER",
    "startedAt": "2026-12-15T09:47:30.846437",
    "completedAt": "2026-12-15T09:47:31.170018",
    "createdAt": "2026-12-15T09:47:30.846741",
    "items": [
      {
        "id": 17819,
        "testId": "TC-LOC-PROVIDER-API-001",
        "title": "Опційне джерело при створенні та повторне читання",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-LOC-PROVIDER-API-001",
        "executedAt": "2026-12-15T11:44:11"
      },
      {
        "id": 17820,
        "testId": "TC-LOC-PROVIDER-API-002",
        "title": "Зміна, очищення й звичайне редагування зберігають метадані",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-LOC-PROVIDER-API-002",
        "executedAt": "2026-12-15T11:45:06"
      },
      {
        "id": 17821,
        "testId": "TC-LOC-PROVIDER-API-003",
        "title": "Невідомий provider відхилено без зміни даних",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-LOC-PROVIDER-API-003",
        "executedAt": "2026-12-15T11:44:57"
      },
      {
        "id": 17822,
        "testId": "TC-LOC-PROVIDER-API-004",
        "title": "Reader і anonymous не змінюють джерело",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-LOC-PROVIDER-API-004",
        "executedAt": "2026-12-15T11:44:30"
      },
      {
        "id": 17823,
        "testId": "TC-LOC-PROVIDER-API-005",
        "title": "Архівація та розархівація зберігають джерело",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-LOC-PROVIDER-API-005",
        "executedAt": "2026-12-15T11:43:50"
      },
      {
        "id": 17824,
        "testId": "TC-LOC-PROVIDER-API-006",
        "title": "Конкурентні PUT зберігають цілий snapshot",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-LOC-PROVIDER-API-006",
        "executedAt": "2026-12-15T11:44:02"
      },
      {
        "id": 17825,
        "testId": "TC-LOC-PROVIDER-UI-001",
        "title": "ADMIN обирає, змінює та очищає джерело після reload",
        "status": "FAIL",
        "actualResult": "Test automation error: the visually present Clear icon is inside Radix aria-hidden subtree; getByRole missed it. Fixed in r2 using explicit aria-label CSS locator with ordinary actionable click. Original: Error {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceeded.\n    at ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-10171709662041917637\\package\\lib\\server\\progress.js:75:26)\n    at Frame.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-10171709662041917637\\package\\lib\\server\\frames.js:1021:23)\n    at FrameDispatcher.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-10171709662041917637\\package\\lib\\server\\dispatchers\\frameDispatcher.js:159:30)\n    at FrameDispatcher._handleCommand (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-10171709662041917637\\package\\lib\\server\\dispatchers\\dispatcher.js:94:40)\n    at DispatcherConnection.dispatch (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-10171709662041917637\\package\\lib\\server\\dispatchers\\dispatcher.js:361:39)\n}\nCall log:\n-   - waiting for locator(\"internal:attr=[data-testid=\\\"storage-provider\\\"]\").getByRole(AriaRole.BUTTON, new Locator.GetByRoleOptions().setName(\"Clear\").setExact(true))\n",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-LOC-PROVIDER-UI-001",
        "executedAt": "2026-12-15T11:45:18"
      },
      {
        "id": 17826,
        "testId": "TC-LOC-PROVIDER-UI-002",
        "title": "Скасування зміни джерела не зберігає форму",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-LOC-PROVIDER-UI-002",
        "executedAt": "2026-12-15T11:46:11"
      }
    ]
  },
  "cases": [
    {
      "id": 1725,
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
      "executionStatusAt": "2026-12-15T11:44:11",
      "executionStatusComment": null,
      "acceptanceCriterionId": 741,
      "acId": "AC-01",
      "featureDbId": 154,
      "featureId": "REQ-LOC-PROVIDER",
      "featureTitle": "Локації — опційне джерело постачання (приналежність)",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "POST без provider, з null, GOVERNMENT та ARSENAL; GET і filtered list.",
          "expectedText": "Без значення null; обране збережено; parent/control незмінні."
        }
      ],
      "createdAt": "2026-12-15T09:40:23.284515",
      "updatedAt": "2026-12-15T09:47:30.909609"
    },
    {
      "id": 1729,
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
      "executionStatusAt": "2026-12-15T11:43:50",
      "executionStatusComment": null,
      "acceptanceCriterionId": 743,
      "acId": "AC-03",
      "featureDbId": 154,
      "featureId": "REQ-LOC-PROVIDER",
      "featureTitle": "Локації — опційне джерело постачання (приналежність)",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "GOVERNMENT, archive, GET, unarchive, GET.",
          "expectedText": "active false/true; provider і решта метаданих збережені; сусіди незмінні."
        }
      ],
      "createdAt": "2026-12-15T09:40:31.801823",
      "updatedAt": "2026-12-15T09:47:31.067889"
    },
    {
      "id": 1727,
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
      "executionStatusAt": "2026-12-15T11:44:57",
      "executionStatusComment": null,
      "acceptanceCriterionId": 745,
      "acId": "AC-05",
      "featureDbId": 154,
      "featureId": "REQ-LOC-PROVIDER",
      "featureTitle": "Локації — опційне джерело постачання (приналежність)",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "PUT UNKNOWN_PROVIDER та government.",
          "expectedText": "400; повний persisted snapshot target/parent/control незмінний."
        }
      ],
      "createdAt": "2026-12-15T09:40:27.537765",
      "updatedAt": "2026-12-15T09:47:30.976601"
    },
    {
      "id": 1726,
      "testId": "TC-LOC-PROVIDER-API-002",
      "title": "Зміна, очищення й звичайне редагування зберігають метадані",
      "description": "src/test/java/com/erp/tests/functional/storage/StorageProviderApiTest.java#updateClearAndPreserveMetadata\nПовний PUT зі snapshot: GOVERNMENT → ARSENAL → null; звичайний rename через StorageDataFactory.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN; власні parent/target/control створені fixtures, cleanup лише власних ID із GET active=false.",
      "testData": null,
      "expectedResult": "provider та name правильні; усі інші поля й сусіди незмінні.",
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
      "executionStatusAt": "2026-12-15T11:45:06",
      "executionStatusComment": null,
      "acceptanceCriterionId": 743,
      "acId": "AC-03",
      "featureDbId": 154,
      "featureId": "REQ-LOC-PROVIDER",
      "featureTitle": "Локації — опційне джерело постачання (приналежність)",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Повний PUT зі snapshot: GOVERNMENT → ARSENAL → null; звичайний rename через StorageDataFactory.",
          "expectedText": "provider та name правильні; усі інші поля й сусіди незмінні."
        }
      ],
      "createdAt": "2026-12-15T09:40:25.416186",
      "updatedAt": "2026-12-15T09:47:30.943302"
    },
    {
      "id": 1732,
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
      "executionStatusAt": "2026-12-15T11:46:11",
      "executionStatusComment": null,
      "acceptanceCriterionId": 743,
      "acId": "AC-03",
      "featureDbId": 154,
      "featureId": "REQ-LOC-PROVIDER",
      "featureTitle": "Локації — опційне джерело постачання (приналежність)",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Початкове GOVERNMENT; у формі обрати ARSENAL, Скасувати, відкрити знову.",
          "expectedText": "МОУ відновлене, persisted snapshot target/parent/control незмінний; PNG."
        }
      ],
      "createdAt": "2026-12-15T09:40:38.18871",
      "updatedAt": "2026-12-15T09:47:31.175804"
    },
    {
      "id": 1730,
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
      "executionStatusAt": "2026-12-15T11:44:02",
      "executionStatusComment": null,
      "acceptanceCriterionId": 746,
      "acId": "AC-06",
      "featureDbId": 154,
      "featureId": "REQ-LOC-PROVIDER",
      "featureTitle": "Локації — опційне джерело постачання (приналежність)",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Два прогріті PUT через barrier зі спільного snapshot: GOVERNMENT/alias A та ARSENAL/alias B.",
          "expectedText": "Інтервали перекриваються; 200 або 409, хоча б один 200; фінальна пара відповідає успішному payload; сусіди незмінні."
        }
      ],
      "createdAt": "2026-12-15T09:40:33.934337",
      "updatedAt": "2026-12-15T09:47:31.101468"
    },
    {
      "id": 1728,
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
      "executionStatusAt": "2026-12-15T11:44:30",
      "executionStatusComment": null,
      "acceptanceCriterionId": 744,
      "acId": "AC-04",
      "featureDbId": 154,
      "featureId": "REQ-LOC-PROVIDER",
      "featureTitle": "Локації — опційне джерело постачання (приналежність)",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Власний reader з location.read лише на target та anonymous надсилають PUT ARSENAL.",
          "expectedText": "Reader GET 200, PUT 403; anonymous 401/403; дані незмінні."
        }
      ],
      "createdAt": "2026-12-15T09:40:29.640952",
      "updatedAt": "2026-12-15T09:47:31.030818"
    },
    {
      "id": 1731,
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
      "executionStatus": "FAIL",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-15T11:45:18",
      "executionStatusComment": null,
      "acceptanceCriterionId": 742,
      "acId": "AC-02",
      "featureDbId": 154,
      "featureId": "REQ-LOC-PROVIDER",
      "featureTitle": "Локації — опційне джерело постачання (приналежність)",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Справжня форма: МОУ → АРСЕНАЛ → Clear; кожен раз Зберегти, GET, повторне відкриття та reload.",
          "expectedText": "Значення або Не обрано відновлене; інші поля й сусіди незмінні; PNG ключових кроків."
        }
      ],
      "createdAt": "2026-12-15T09:40:36.062921",
      "updatedAt": "2026-12-15T09:47:31.138453"
    }
  ],
  "readbackVerified": true
}
```
