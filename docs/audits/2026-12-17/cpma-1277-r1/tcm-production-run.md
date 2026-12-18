# TCM run readback — http://tcm.local

```json
{
  "endpoint": "http://tcm.local",
  "verified": true,
  "run": {
    "id": 762,
    "name": "AUTO CPMA-1277 — component batches — dev r1",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 23,
    "testPlanName": "AUTO TP REQ-MFG-DIS",
    "startedAt": "2026-12-17T15:53:24.931473",
    "completedAt": "2026-12-17T15:53:25.243212",
    "createdAt": "2026-12-17T15:53:24.931668",
    "items": [
      {
        "id": 22680,
        "testId": "TC-DIS-COMP-001",
        "title": "Окремі партії двох складових розбору",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-DIS-COMP-001",
        "executedAt": "2026-12-17T17:49:07"
      },
      {
        "id": 22681,
        "testId": "TC-DIS-COMP-002",
        "title": "Редагування і видалення зберігають ізоляцію партій складових",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-DIS-COMP-002",
        "executedAt": "2026-12-17T17:49:39"
      },
      {
        "id": 22682,
        "testId": "TC-DIS-COMP-003",
        "title": "Невалідні номери партій складових відхиляються атомарно",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-DIS-COMP-003",
        "executedAt": "2026-12-17T17:49:11"
      },
      {
        "id": 22683,
        "testId": "TC-DIS-COMP-004",
        "title": "Читач розбору не створює партій складових",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-DIS-COMP-004",
        "executedAt": "2026-12-17T17:49:19"
      },
      {
        "id": 22684,
        "testId": "TC-DIS-COMP-005",
        "title": "Сумісні конкурентні розбори не дублюють партій складових",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-DIS-COMP-005",
        "executedAt": "2026-12-17T17:48:58"
      },
      {
        "id": 22685,
        "testId": "TC-DIS-COMP-006",
        "title": "Конкурентні різні техкарти не змішують походження партії",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-DIS-COMP-006",
        "executedAt": "2026-12-17T17:49:04"
      }
    ]
  },
  "cases": [
    {
      "id": 3066,
      "testId": "TC-DIS-COMP-001",
      "title": "Окремі партії двох складових розбору",
      "description": "CPMA-1277; src/test/java/com/erp/tests/functional/disassemble/DisassembleComponentBatchApiTest.java#eachComponentHasSeparatePersistedBatchAndExactStock",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev. ADMIN arrange; усі parent/source/main/control створені динамічно. Cleanup навіть при FAIL.",
      "testData": null,
      "expectedResult": "GET запису і партій: дві номенклатури, різні UUID, кількості 1.25/3.75; input -2.5; сторонній ресурс і контрольна локація незмінні.",
      "tags": "disassemble,component-batches,automated",
      "author": "ai-mcp",
      "jiraIssueKey": "CPMA-1277",
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-DIS-COMP-001"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T17:49:07",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1352,
      "acId": "AC-04",
      "featureDbId": 99,
      "featureId": "REQ-MFG-DIS",
      "featureTitle": "Розбір",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Створити розбір 2.5 одиниць із двома outputs: коефіцієнти 0.5/1.5, різні batchNumber на рядках.",
          "expectedText": "GET запису і партій: дві номенклатури, різні UUID, кількості 1.25/3.75; input -2.5; сторонній ресурс і контрольна локація незмінні."
        },
        {
          "stepOrder": 2,
          "actionText": "Повторно прочитати журнал, партії й залишки. Виконати cleanup та GET архівації власних локацій.",
          "expectedText": "Точні кількості та ізоляція підтверджені. Власні локації й ресурси неактивні."
        }
      ],
      "createdAt": "2026-12-17T15:47:05.06672",
      "updatedAt": "2026-12-17T15:53:25.018348"
    },
    {
      "id": 3067,
      "testId": "TC-DIS-COMP-002",
      "title": "Редагування і видалення зберігають ізоляцію партій складових",
      "description": "CPMA-1277; src/test/java/com/erp/tests/functional/disassemble/DisassembleComponentBatchApiTest.java#updateAndDeleteKeepComponentBatchIdentityAndReverseStock",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev. ADMIN arrange; усі parent/source/main/control створені динамічно. Cleanup навіть при FAIL.",
      "testData": null,
      "expectedResult": "UUID стабільні, партії 1.5/4.5; після DELETE точний відкат усіх залишків і нульова кількість у партіях; контроль незмінний.",
      "tags": "disassemble,component-batches,automated",
      "author": "ai-mcp",
      "jiraIssueKey": "CPMA-1277",
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-DIS-COMP-002"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T17:49:39",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1352,
      "acId": "AC-04",
      "featureDbId": 99,
      "featureId": "REQ-MFG-DIS",
      "featureTitle": "Розбір",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Створити розбір 2, змінити на 3 зі збереженими номерами outputs, повторити GET, видалити.",
          "expectedText": "UUID стабільні, партії 1.5/4.5; після DELETE точний відкат усіх залишків і нульова кількість у партіях; контроль незмінний."
        },
        {
          "stepOrder": 2,
          "actionText": "Повторно прочитати журнал, партії й залишки. Виконати cleanup та GET архівації власних локацій.",
          "expectedText": "Точні кількості та ізоляція підтверджені. Власні локації й ресурси неактивні."
        }
      ],
      "createdAt": "2026-12-17T15:47:32.808013",
      "updatedAt": "2026-12-17T15:53:25.069664"
    },
    {
      "id": 3068,
      "testId": "TC-DIS-COMP-003",
      "title": "Невалідні номери партій складових відхиляються атомарно",
      "description": "CPMA-1277; src/test/java/com/erp/tests/functional/disassemble/DisassembleComponentBatchApiTest.java#missingAndCrossResourceBatchNamesAreRejectedAtomically",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev. ADMIN arrange; усі parent/source/main/control створені динамічно. Cleanup навіть при FAIL.",
      "testData": null,
      "expectedResult": "HTTP 400; для відсутнього номера поле outputs[1].batchNumber; журнал, партії, залишки обох локацій незмінні.",
      "tags": "disassemble,component-batches,automated",
      "author": "ai-mcp",
      "jiraIssueKey": "CPMA-1277",
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-DIS-COMP-003"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T17:49:11",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1352,
      "acId": "AC-04",
      "featureDbId": 99,
      "featureId": "REQ-MFG-DIS",
      "featureTitle": "Розбір",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Надіслати реальні payload із null, пробільним номером другого outputs; потім одна назва для двох різних номенклатур.",
          "expectedText": "HTTP 400; для відсутнього номера поле outputs[1].batchNumber; журнал, партії, залишки обох локацій незмінні."
        },
        {
          "stepOrder": 2,
          "actionText": "Повторно прочитати журнал, партії й залишки. Виконати cleanup та GET архівації власних локацій.",
          "expectedText": "Точні кількості та ізоляція підтверджені. Власні локації й ресурси неактивні."
        }
      ],
      "createdAt": "2026-12-17T15:48:00.558867",
      "updatedAt": "2026-12-17T15:53:25.120078"
    },
    {
      "id": 3069,
      "testId": "TC-DIS-COMP-004",
      "title": "Читач розбору не створює партій складових",
      "description": "CPMA-1277; src/test/java/com/erp/tests/functional/disassemble/DisassembleComponentBatchApiTest.java#readerCannotCreateComponentBatches",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev. ADMIN arrange; усі parent/source/main/control створені динамічно. Cleanup навіть при FAIL.",
      "testData": null,
      "expectedResult": "HTTP 403, журнал, партії та всі контрольовані залишки незмінні.",
      "tags": "disassemble,component-batches,automated",
      "author": "ai-mcp",
      "jiraIssueKey": "CPMA-1277",
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-DIS-COMP-004"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T17:49:19",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1352,
      "acId": "AC-04",
      "featureDbId": 99,
      "featureId": "REQ-MFG-DIS",
      "featureTitle": "Розбір",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Створити scoped читача disassembly.read на власній локації, підтвердити відсутність create; POST валідного розбору.",
          "expectedText": "HTTP 403, журнал, партії та всі контрольовані залишки незмінні."
        },
        {
          "stepOrder": 2,
          "actionText": "Повторно прочитати журнал, партії й залишки. Виконати cleanup та GET архівації власних локацій.",
          "expectedText": "Точні кількості та ізоляція підтверджені. Власні локації й ресурси неактивні."
        }
      ],
      "createdAt": "2026-12-17T15:48:28.30781",
      "updatedAt": "2026-12-17T15:53:25.166896"
    },
    {
      "id": 3070,
      "testId": "TC-DIS-COMP-005",
      "title": "Сумісні конкурентні розбори не дублюють партій складових",
      "description": "CPMA-1277; src/test/java/com/erp/tests/functional/disassemble/DisassembleComponentBatchApiTest.java#concurrentCompatibleRecordsShareOnlyTheirOwnComponentBatches",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev. ADMIN arrange; усі parent/source/main/control створені динамічно. Cleanup навіть при FAIL.",
      "testData": null,
      "expectedResult": "Клієнтські інтервали перекриваються; обидва HTTP 200; по одній партії на компонент, різні UUID, 2.5/7.5; input -5, контроль незмінний.",
      "tags": "disassemble,component-batches,automated",
      "author": "ai-mcp",
      "jiraIssueKey": "CPMA-1277",
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-DIS-COMP-005"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T17:48:58",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1352,
      "acId": "AC-04",
      "featureDbId": 99,
      "featureId": "REQ-MFG-DIS",
      "featureTitle": "Розбір",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Прогріти auth, підготувати зі спільного snapshot payload 2 і 3 од. однієї техкарти з тими ж номерами outputs; старт через barrier.",
          "expectedText": "Клієнтські інтервали перекриваються; обидва HTTP 200; по одній партії на компонент, різні UUID, 2.5/7.5; input -5, контроль незмінний."
        },
        {
          "stepOrder": 2,
          "actionText": "Повторно прочитати журнал, партії й залишки. Виконати cleanup та GET архівації власних локацій.",
          "expectedText": "Точні кількості та ізоляція підтверджені. Власні локації й ресурси неактивні."
        }
      ],
      "createdAt": "2026-12-17T15:48:56.104702",
      "updatedAt": "2026-12-17T15:53:25.207588"
    },
    {
      "id": 3071,
      "testId": "TC-DIS-COMP-006",
      "title": "Конкурентні різні техкарти не змішують походження партії",
      "description": "CPMA-1277; src/test/java/com/erp/tests/functional/disassemble/DisassembleComponentBatchApiTest.java#concurrentDifferentMapsCannotMixRecipesInComponentBatch",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev. ADMIN arrange; усі parent/source/main/control створені динамічно. Cleanup навіть при FAIL.",
      "testData": null,
      "expectedResult": "Клієнтське перекриття; один 200, інший 400; повторний GET збереженого запису і партій: 1/3, input -2; без часткового запису й зміни контролю.",
      "tags": "disassemble,component-batches,automated",
      "author": "ai-mcp",
      "jiraIssueKey": "CPMA-1277",
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-DIS-COMP-006"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T17:49:04",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1352,
      "acId": "AC-04",
      "featureDbId": 99,
      "featureId": "REQ-MFG-DIS",
      "featureTitle": "Розбір",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "З одного snapshot через barrier POST двох різних техкарт (2 од.) з тими ж номерами outputs; прогрітий auth.",
          "expectedText": "Клієнтське перекриття; один 200, інший 400; повторний GET збереженого запису і партій: 1/3, input -2; без часткового запису й зміни контролю."
        },
        {
          "stepOrder": 2,
          "actionText": "Повторно прочитати журнал, партії й залишки. Виконати cleanup та GET архівації власних локацій.",
          "expectedText": "Точні кількості та ізоляція підтверджені. Власні локації й ресурси неактивні."
        }
      ],
      "createdAt": "2026-12-17T15:49:23.860967",
      "updatedAt": "2026-12-17T15:53:25.249855"
    }
  ]
}
```
