# TCM run readback — http://localhost:18100

```json
{
  "endpoint": "http://localhost:18100",
  "verified": true,
  "run": {
    "id": 435,
    "name": "AUTO CPMA-1277 — component batches — dev r1",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 29,
    "testPlanName": "AUTO TP REQ-MFG-DIS",
    "startedAt": "2026-12-17T15:55:07.725411",
    "completedAt": "2026-12-17T15:55:08.488119",
    "createdAt": "2026-12-17T15:55:07.725625",
    "items": [
      {
        "id": 18695,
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
        "id": 18696,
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
        "id": 18697,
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
        "id": 18698,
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
        "id": 18699,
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
        "id": 18700,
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
      "id": 2002,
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
      "acceptanceCriterionId": 890,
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
      "createdAt": "2026-12-17T15:51:24.407578",
      "updatedAt": "2026-12-17T15:55:07.875231"
    },
    {
      "id": 2003,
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
      "acceptanceCriterionId": 890,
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
      "createdAt": "2026-12-17T15:51:28.679265",
      "updatedAt": "2026-12-17T15:55:08.008604"
    },
    {
      "id": 2004,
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
      "acceptanceCriterionId": 890,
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
      "createdAt": "2026-12-17T15:51:32.961689",
      "updatedAt": "2026-12-17T15:55:08.125903"
    },
    {
      "id": 2005,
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
      "acceptanceCriterionId": 890,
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
      "createdAt": "2026-12-17T15:51:37.25357",
      "updatedAt": "2026-12-17T15:55:08.259552"
    },
    {
      "id": 2006,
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
      "acceptanceCriterionId": 890,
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
      "createdAt": "2026-12-17T15:51:41.577362",
      "updatedAt": "2026-12-17T15:55:08.395461"
    },
    {
      "id": 2007,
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
      "acceptanceCriterionId": 890,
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
      "createdAt": "2026-12-17T15:51:45.928187",
      "updatedAt": "2026-12-17T15:55:08.507079"
    }
  ]
}
```
