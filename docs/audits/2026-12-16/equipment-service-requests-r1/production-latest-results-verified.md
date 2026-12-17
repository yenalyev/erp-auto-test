# TCM evidence

```json
{
  "endpoint": "http://tcm.local",
  "cases": [
    {
      "id": 2903,
      "testId": "TC-EQU-SREQ-API-003",
      "title": "Скасування, відмова з причиною та повторне надсилання",
      "description": "src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java#cancelRejectResendAndAcceptPersist",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN створює власні parent/target/control, дві служби та майно; scoped актори на власних локаціях. Cleanup з повторними GET.",
      "testData": null,
      "expectedResult": "CANCELLED не приймається; blank reason відхиляється без змін; REJECTED зберігає причину й особисте Не моє; повторний запит дозволений; ACCEPTED ставить лише позначку й більше не скасовується.",
      "tags": "equipment,service-request,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-EQU-SREQ-API-003"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-16T15:08:49",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1260,
      "acId": "AC-06",
      "featureDbId": 230,
      "featureId": "REQ-EQU-SREQ",
      "featureTitle": "Запит до служби на закріплення майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Arrange→cancel→replay→reject(reason)→preview→resend→accept; payload decisions {items:[{id,version,decision,reason}]} із GET snapshot. Повторні GET статусів, незмінність контролю, бізнес-полів та особистий Не моє.",
          "expectedText": "CANCELLED не приймається; blank reason відхиляється без змін; REJECTED зберігає причину й особисте Не моє; повторний запит дозволений; ACCEPTED ставить лише позначку й більше не скасовується."
        },
        {
          "stepOrder": 2,
          "actionText": "Повторно прочитати змінені й контрольні сутності; перевірити cleanup.",
          "expectedText": "Лише очікувані зміни; власні артефакти прибрано; чужі дані незмінні."
        }
      ],
      "createdAt": "2026-12-16T13:06:36.15749",
      "updatedAt": "2026-12-16T13:27:42.125689"
    },
    {
      "id": 2908,
      "testId": "TC-EQU-SREQ-API-008",
      "title": "«Моє» приймає власний запит, «Не моє» не обходить причину",
      "description": "src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java#claimAcceptsRequestAndHideCannotBypassRejectionReason",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN створює власні parent/target/control, дві служби та майно; scoped актори на власних локаціях. Cleanup з повторними GET.",
      "testData": null,
      "expectedResult": "Не моє без причини не закриває активний запит. Моє приймає тільки відповідний запит; canCancel=false; сусідній запит й одиниця незмінні.",
      "tags": "equipment,service-request,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-EQU-SREQ-API-008"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-16T15:09:12",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1261,
      "acId": "AC-07",
      "featureDbId": 230,
      "featureId": "REQ-EQU-SREQ",
      "featureTitle": "Запит до служби на закріплення майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Моє на одиниці активного запиту приймає саме цей запит. Не моє на одиниці запиту відхиляється без причини; інша одиниця/запит незмінні; прийнятий request не скасовується.",
          "expectedText": "Не моє без причини не закриває активний запит. Моє приймає тільки відповідний запит; canCancel=false; сусідній запит й одиниця незмінні."
        },
        {
          "stepOrder": 2,
          "actionText": "Повторно прочитати змінені й контрольні сутності; перевірити cleanup.",
          "expectedText": "Лише очікувані зміни; власні артефакти прибрано; чужі дані незмінні."
        }
      ],
      "createdAt": "2026-12-16T13:06:37.560108",
      "updatedAt": "2026-12-16T13:27:42.346339"
    },
    {
      "id": 2907,
      "testId": "TC-EQU-SREQ-API-007",
      "title": "Конкурентні запити й позначки мають одного переможця",
      "description": "src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java#concurrentRequestsAndClaimsHaveOneWinner",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN створює власні parent/target/control, дві служби та майно; scoped актори на власних локаціях. Cleanup з повторними GET.",
      "testData": null,
      "expectedResult": "У кожній парі конфліктних HTTP є перекриття, один успіх і контрольована відмова другого. Зберігається один активний запит або одна позначка; контроль незмінний.",
      "tags": "equipment,service-request,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-EQU-SREQ-API-007"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-16T15:09:33",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1268,
      "acId": "AC-14",
      "featureDbId": 230,
      "featureId": "REQ-EQU-SREQ",
      "featureTitle": "Запит до служби на закріплення майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Реальні конкурентні HTTP через barrier з прогрітою сесією: create проти create і claim A проти B на один snapshot. Рівно один успіх; controlled loser; повторні GET одного активного запиту/служби і контролю. HTTP overlap не доводить overlap транзакцій БД.",
          "expectedText": "У кожній парі конфліктних HTTP є перекриття, один успіх і контрольована відмова другого. Зберігається один активний запит або одна позначка; контроль незмінний."
        },
        {
          "stepOrder": 2,
          "actionText": "Повторно прочитати змінені й контрольні сутності; перевірити cleanup.",
          "expectedText": "Лише очікувані зміни; власні артефакти прибрано; чужі дані незмінні."
        }
      ],
      "createdAt": "2026-12-16T13:06:37.28118",
      "updatedAt": "2026-12-16T13:27:42.296613"
    },
    {
      "id": 2904,
      "testId": "TC-EQU-SREQ-API-004",
      "title": "Особисте «Не моє», повернення та позначка без зміни майна",
      "description": "src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java#notMineIsPrivateAndClaimChangesOnlyService",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN створює власні parent/target/control, дві служби та майно; scoped актори на власних локаціях. Cleanup з повторними GET.",
      "testData": null,
      "expectedResult": "Не моє приховує лише для A; B бачить вільну одиницю; повернення відновлює A. Позначка A змінює лише службу, B не може її перехопити; контроль незмінний.",
      "tags": "equipment,service-request,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-EQU-SREQ-API-004"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-16T15:09:58",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1263,
      "acId": "AC-09",
      "featureDbId": 230,
      "featureId": "REQ-EQU-SREQ",
      "featureTitle": "Запит до служби на закріплення майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Не моє і повернення ізольовані між A/B. Моє без запиту прибирає майно зі вільного списку обох служб, змінює лише службу. Повтор claim іншою службою контрольовано відхиляється. Контроль двох локацій незмінний.",
          "expectedText": "Не моє приховує лише для A; B бачить вільну одиницю; повернення відновлює A. Позначка A змінює лише службу, B не може її перехопити; контроль незмінний."
        },
        {
          "stepOrder": 2,
          "actionText": "Повторно прочитати змінені й контрольні сутності; перевірити cleanup.",
          "expectedText": "Лише очікувані зміни; власні артефакти прибрано; чужі дані незмінні."
        }
      ],
      "createdAt": "2026-12-16T13:06:36.451353",
      "updatedAt": "2026-12-16T13:27:42.166482"
    },
    {
      "id": 2906,
      "testId": "TC-EQU-SREQ-API-006",
      "title": "Ізоляція прав локації, служби та неавторизованого читання",
      "description": "src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java#scopedRolesCannotCrossLocationOrService",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN створює власні parent/target/control, дві служби та майно; scoped актори на власних локаціях. Cleanup з повторними GET.",
      "testData": null,
      "expectedResult": "Creator створює лише для власної локації та не приймає; змішаний вибір відхиляється атомарно. Decider A приймає A, не змінює B; anonymous не читає. GET підтверджує ізоляцію.",
      "tags": "equipment,service-request,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-EQU-SREQ-API-006"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-16T15:17:22",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1267,
      "acId": "AC-13",
      "featureDbId": 230,
      "featureId": "REQ-EQU-SREQ",
      "featureTitle": "Запит до служби на закріплення майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Два власні актори: creator тільки на target і decider тільки на A. Creator не створює запит із control та не приймає його; decider приймає A, не B. Anonymous не читає деталі. GET усіх сусідів та request після відмов.",
          "expectedText": "Creator створює лише для власної локації та не приймає; змішаний вибір відхиляється атомарно. Decider A приймає A, не змінює B; anonymous не читає. GET підтверджує ізоляцію."
        },
        {
          "stepOrder": 2,
          "actionText": "Повторно прочитати змінені й контрольні сутності; перевірити cleanup.",
          "expectedText": "Лише очікувані зміни; власні артефакти прибрано; чужі дані незмінні."
        }
      ],
      "createdAt": "2026-12-16T13:06:36.968265",
      "updatedAt": "2026-12-16T13:27:43.910779"
    },
    {
      "id": 2905,
      "testId": "TC-EQU-SREQ-API-005",
      "title": "Застарілі preview і рішення не дають часткового запису",
      "description": "src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java#stalePreviewAndDecisionCannotPartiallyPersist",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN створює власні parent/target/control, дві служби та майно; scoped актори на власних локаціях. Cleanup з повторними GET.",
      "testData": null,
      "expectedResult": "Конфліктний POST не створює жодного запиту; після прийняття stale рішення відхиляється. GET усіх записів і контролю підтверджує атомарність.",
      "tags": "equipment,service-request,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-EQU-SREQ-API-005"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-16T15:10:52",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1268,
      "acId": "AC-14",
      "featureDbId": 230,
      "featureId": "REQ-EQU-SREQ",
      "featureTitle": "Запит до служби на закріплення майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Збережений preview→інша служба позначила одну одиницю→replay POST на дві одиниці. Жодного нового запиту/часткового запису. Застаріле рішення не переписує прийнятий стан; GET request/equipment/control.",
          "expectedText": "Конфліктний POST не створює жодного запиту; після прийняття stale рішення відхиляється. GET усіх записів і контролю підтверджує атомарність."
        },
        {
          "stepOrder": 2,
          "actionText": "Повторно прочитати змінені й контрольні сутності; перевірити cleanup.",
          "expectedText": "Лише очікувані зміни; власні артефакти прибрано; чужі дані незмінні."
        }
      ],
      "createdAt": "2026-12-16T13:06:36.689957",
      "updatedAt": "2026-12-16T13:27:42.204681"
    },
    {
      "id": 2901,
      "testId": "TC-EQU-SREQ-API-001",
      "title": "Окремий запит для кожної одиниці масового вибору",
      "description": "src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java#threeUnitsCreateThreeIndependentRequests",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN створює власні parent/target/control, дві служби та майно; scoped актори на власних локаціях. Cleanup з повторними GET.",
      "testData": null,
      "expectedResult": "Три одиниці дають три унікальні NEW, кожен має свій equipmentId, обрану службу й коментар. GET списку/кожного запиту узгоджені. Бізнес-поля майна й контроль незмінні.",
      "tags": "equipment,service-request,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-EQU-SREQ-API-001"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-16T15:22:48",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1255,
      "acId": "AC-01",
      "featureDbId": 230,
      "featureId": "REQ-EQU-SREQ",
      "featureTitle": "Запит до служби на закріплення майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Актуальна вимога, підтверджена користувачем 16.12.2026: окремий запит на кожну одиницю. Реальний POST {serviceId,comment,equipmentIds:[a,b,c]} створює три незалежні NEW з унікальними ID, власним equipmentId, спільною адресованою службою та коментарем. GET кожного request і незмінність майна/контролю.",
          "expectedText": "Три одиниці дають три унікальні NEW, кожен має свій equipmentId, обрану службу й коментар. GET списку/кожного запиту узгоджені. Бізнес-поля майна й контроль незмінні."
        },
        {
          "stepOrder": 2,
          "actionText": "Повторно прочитати змінені й контрольні сутності; перевірити cleanup.",
          "expectedText": "Лише очікувані зміни; власні артефакти прибрано; чужі дані незмінні."
        }
      ],
      "createdAt": "2026-12-16T13:06:35.559404",
      "updatedAt": "2026-12-16T13:27:46.156806"
    },
    {
      "id": 2902,
      "testId": "TC-EQU-SREQ-API-002",
      "title": "Надсилання запиту всім службам без вибору конкретної",
      "description": "src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java#unknownServiceBroadcastsToAllServices",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN створює власні parent/target/control, дві служби та майно; scoped актори на власних локаціях. Cleanup з повторними GET.",
      "testData": null,
      "expectedResult": "Без конкретної служби запит успішно адресується всім службам; обидві fixture-служби бачать його; позначка майна ще відсутня.",
      "tags": "equipment,service-request,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-EQU-SREQ-API-002"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "FAIL",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-16T15:11:39",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1258,
      "acId": "AC-04",
      "featureDbId": 230,
      "featureId": "REQ-EQU-SREQ",
      "featureTitle": "Запит до служби на закріплення майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Той самий клієнтський POST з serviceId=null для Не знаю яка служба. Очікується успіх і видимість запиту в обох власних служб. Код develop вимагає serviceId; null перевіряє відсутній варіант, не вигаданий endpoint.",
          "expectedText": "Без конкретної служби запит успішно адресується всім службам; обидві fixture-служби бачать його; позначка майна ще відсутня."
        },
        {
          "stepOrder": 2,
          "actionText": "Повторно прочитати змінені й контрольні сутності; перевірити cleanup.",
          "expectedText": "Лише очікувані зміни; власні артефакти прибрано; чужі дані незмінні."
        }
      ],
      "createdAt": "2026-12-16T13:06:35.87096",
      "updatedAt": "2026-12-16T13:27:42.092207"
    },
    {
      "id": 2909,
      "testId": "TC-EQU-SREQ-UI-001",
      "title": "UI масового вибору створює незалежні запити без переходу",
      "description": "src/test/java/com/erp/tests/ui/EquipmentServiceRequestUiTest.java#bulkEditCreatesIndependentRequestsWithoutNavigation",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN створює власні parent/target/control, дві служби та майно; scoped актори на власних локаціях. Cleanup з повторними GET.",
      "testData": null,
      "expectedResult": "Реальне UI надсилання 3 одиниць створює 3 незалежні NEW із коментарем і власним badge; URL не змінюється; бізнес-поля й контроль незмінні.",
      "tags": "equipment,service-request,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-EQU-SREQ-UI-001"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-16T15:23:29",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1255,
      "acId": "AC-01",
      "featureDbId": 230,
      "featureId": "REQ-EQU-SREQ",
      "featureTitle": "Запит до служби на закріплення майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Оновлена користувачем вимога: реальні UI вибір 3 одиниць→Редагувати вибране→служба+коментар→Зберегти без переходу. Очікуються 3 незалежні запити, кожна одиниця має власний badge з номером та службою. GET усіх request, незмінність бізнес-полів і контролю.",
          "expectedText": "Реальне UI надсилання 3 одиниць створює 3 незалежні NEW із коментарем і власним badge; URL не змінюється; бізнес-поля й контроль незмінні."
        },
        {
          "stepOrder": 2,
          "actionText": "Повторно прочитати змінені й контрольні сутності; перевірити cleanup.",
          "expectedText": "Лише очікувані зміни; власні артефакти прибрано; чужі дані незмінні."
        }
      ],
      "createdAt": "2026-12-16T13:06:38.008247",
      "updatedAt": "2026-12-16T13:27:46.207365"
    },
    {
      "id": 2910,
      "testId": "TC-EQU-SREQ-UI-002",
      "title": "UI виключає непридатне майно та зберігає інші зміни",
      "description": "src/test/java/com/erp/tests/ui/EquipmentServiceRequestUiTest.java#eligibilityAndNoChangePreserveExistingRequests",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN створює власні parent/target/control, дві служби та майно; scoped актори на власних локаціях. Cleanup з повторними GET.",
      "testData": null,
      "expectedResult": "У запит входить лише free; marked/pending виключені з підписами. При всіх непридатних служба disabled з поясненням; provider зберігається без нових запитів.",
      "tags": "equipment,service-request,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-EQU-SREQ-UI-002"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-16T15:12:45",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1256,
      "acId": "AC-02",
      "featureDbId": 230,
      "featureId": "REQ-EQU-SREQ",
      "featureTitle": "Запит до служби на закріплення майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Змішаний UI вибір: free + already marked + active request. Preview виключає зайві; після відправлення новий запит лише на free. Усі неeligible: служба disabled. Default Не змінювати зберігає provider без створення запитів.",
          "expectedText": "У запит входить лише free; marked/pending виключені з підписами. При всіх непридатних служба disabled з поясненням; provider зберігається без нових запитів."
        },
        {
          "stepOrder": 2,
          "actionText": "Повторно прочитати змінені й контрольні сутності; перевірити cleanup.",
          "expectedText": "Лише очікувані зміни; власні артефакти прибрано; чужі дані незмінні."
        }
      ],
      "createdAt": "2026-12-16T13:06:38.516386",
      "updatedAt": "2026-12-16T13:27:42.435866"
    },
    {
      "id": 2911,
      "testId": "TC-EQU-SREQ-UI-003",
      "title": "UI пошуку, «Не моє», повернення й «Моє»",
      "description": "src/test/java/com/erp/tests/ui/EquipmentServiceRequestUiTest.java#freeEquipmentHideRestoreAndClaimThroughUi",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN створює власні parent/target/control, дві служби та майно; scoped актори на власних локаціях. Cleanup з повторними GET.",
      "testData": null,
      "expectedResult": "Реальні UI дії приховують, відновлюють і позначають одиницю A; B до позначки бачить її вільною. GET підтверджує незмінність бізнес-полів і контролю.",
      "tags": "equipment,service-request,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-EQU-SREQ-UI-003"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-16T15:18:53",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1262,
      "acId": "AC-08",
      "featureDbId": 230,
      "featureId": "REQ-EQU-SREQ",
      "featureTitle": "Запит до служби на закріплення майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Служба A: UI пошук→Не моє→приховані→Повернути в список→Моє+підтвердження. GET підтверджує особисту ізоляцію A/B і незмінність локації/відповідального/стану/контролю. API лише arrange та readback.",
          "expectedText": "Реальні UI дії приховують, відновлюють і позначають одиницю A; B до позначки бачить її вільною. GET підтверджує незмінність бізнес-полів і контролю."
        },
        {
          "stepOrder": 2,
          "actionText": "Повторно прочитати змінені й контрольні сутності; перевірити cleanup.",
          "expectedText": "Лише очікувані зміни; власні артефакти прибрано; чужі дані незмінні."
        }
      ],
      "createdAt": "2026-12-16T13:06:39.028937",
      "updatedAt": "2026-12-16T13:27:44.099136"
    },
    {
      "id": 2913,
      "testId": "TC-EQU-SREQ-API-010",
      "title": "Локаційний редактор не списує вільне та позначене майно",
      "description": "src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java#locationEditorCannotWriteOffFreeOrMarkedEquipment",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN створює власні parent/target/control, дві служби та майно; scoped актори на власних локаціях. Cleanup з повторними GET.",
      "testData": null,
      "expectedResult": "Локаційний редактор, який не є службою-власником позначки, отримує контрольовану відмову на RETIRED як для free, так і для marked. Дані не змінюються. Лише власні несподівано списані одиниці відновлюються ADMIN перед cleanup.",
      "tags": "equipment,service-request,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-EQU-SREQ-API-010"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "FAIL",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-16T15:14:46",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1265,
      "acId": "AC-11",
      "featureDbId": 230,
      "featureId": "REQ-EQU-SREQ",
      "featureTitle": "Запит до служби на закріплення майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Локаційний editor з equipment.update на власній target не є службою. Не може списати вільне та позначене службою A майно. Реальний PUT /status {status:RETIRED,comment}. Soft asserts з GET: очікувані відмови не змінюють майно. Якщо продукт прийняв, ADMIN відновлює тільки власну одиницю перед receipt cleanup.",
          "expectedText": "Локаційний редактор, який не є службою-власником позначки, отримує контрольовану відмову на RETIRED як для free, так і для marked. Дані не змінюються. Лише власні несподівано списані одиниці відновлюються ADMIN перед cleanup."
        },
        {
          "stepOrder": 2,
          "actionText": "Повторно прочитати змінені й контрольні сутності; перевірити cleanup.",
          "expectedText": "Лише очікувані зміни; власні артефакти прибрано; чужі дані незмінні."
        }
      ],
      "createdAt": "2026-12-16T13:12:33.475209",
      "updatedAt": "2026-12-16T13:27:44.002481"
    },
    {
      "id": 2912,
      "testId": "TC-EQU-SREQ-API-009",
      "title": "Новий запит сповіщає всіх користувачів простору служби",
      "description": "src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java#newRequestNotifiesEveryServiceWorkspaceUser",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN створює власні parent/target/control, дві служби та майно; scoped актори на власних локаціях. Cleanup з повторними GET.",
      "testData": null,
      "expectedResult": "Обидва користувачі служби отримують по одному сповіщенню про створений запит з request_id і переходом до розгляду. Перевіряється лише подія new-request.",
      "tags": "equipment,service-request,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-EQU-SREQ-API-009"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "FAIL",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-16T15:15:42",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1266,
      "acId": "AC-12",
      "featureDbId": 230,
      "featureId": "REQ-EQU-SREQ",
      "featureTitle": "Запит до служби на закріплення майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Два власні користувачі служби A мають decide/read у workspace. ADMIN надсилає новий запит. Обидва повинні отримати browser notification з request_id; підписка не вимагається контрактом. Readback після 15 с, незмінність майна. Перевіряє лише new-request частину сповіщень; подальші події окремо.",
          "expectedText": "Обидва користувачі служби отримують по одному сповіщенню про створений запит з request_id і переходом до розгляду. Перевіряється лише подія new-request."
        },
        {
          "stepOrder": 2,
          "actionText": "Повторно прочитати змінені й контрольні сутності; перевірити cleanup.",
          "expectedText": "Лише очікувані зміни; власні артефакти прибрано; чужі дані незмінні."
        }
      ],
      "createdAt": "2026-12-16T13:12:33.197109",
      "updatedAt": "2026-12-16T13:27:43.956791"
    },
    {
      "id": 2914,
      "testId": "TC-EQU-SREQ-API-011",
      "title": "Позначку знімає лише служба, яка її поставила",
      "description": "src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java#onlyMarkingServiceCanRemoveItsMark",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN створює власні parent/target/control, дві служби та майно; scoped актори на власних локаціях. Cleanup з повторними GET.",
      "testData": null,
      "expectedResult": "B не знімає позначку A; A успішно знімає власну позначку. Бізнес-поля одиниці й контроль незмінні, майно знову вільне.",
      "tags": "equipment,service-request,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-EQU-SREQ-API-011"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "FAIL",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-16T15:16:33",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1264,
      "acId": "AC-10",
      "featureDbId": 230,
      "featureId": "REQ-EQU-SREQ",
      "featureTitle": "Запит до служби на закріплення майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Прямий реальний multipart edit зі збереженого snapshot, serviceId=null. Служба B не може зняти позначку A; сама A може. Обом акторам надано однакове equipment.update на створеній локації; відрізняється лише право роботи служби A/B. Повторний GET усіх бізнес-полів і контролю.",
          "expectedText": "B не знімає позначку A; A успішно знімає власну позначку. Бізнес-поля одиниці й контроль незмінні, майно знову вільне."
        },
        {
          "stepOrder": 2,
          "actionText": "Повторно прочитати змінені й контрольні сутності; перевірити cleanup.",
          "expectedText": "Лише очікувані зміни; власні артефакти прибрано; чужі дані незмінні."
        }
      ],
      "createdAt": "2026-12-16T13:12:33.772915",
      "updatedAt": "2026-12-16T13:27:44.048808"
    },
    {
      "id": 2916,
      "testId": "TC-EQU-SREQ-UI-005",
      "title": "UI скасованого запиту пояснює причину й дозволяє лише читання",
      "description": "src/test/java/com/erp/tests/ui/EquipmentServiceRequestUiTest.java#cancelledRequestIsReadOnlyWithExplanation",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN створює власні parent/target/control, дві служби та майно; scoped актори на власних локаціях. Cleanup з повторними GET.",
      "testData": null,
      "expectedResult": "UI скасовує NEW; GET=CANCELLED і майно без служби. Картка служби без кнопок рішень і містить «Локація скасувала цей запит.».",
      "tags": "equipment,service-request,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-EQU-SREQ-UI-005"
      ],
      "parameterized": false,
      "executionStatus": "FAIL",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-16T15:26:01",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1259,
      "acId": "AC-05",
      "featureDbId": 230,
      "featureId": "REQ-EQU-SREQ",
      "featureTitle": "Запит до служби на закріплення майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Локація скасовує Новий через badge і confirmation; GET CANCELLED, майно без служби. Служба відкриває той самий request: readonly без рішень із точним текстом про скасування. API використано лише для arrange і readback.",
          "expectedText": "UI скасовує NEW; GET=CANCELLED і майно без служби. Картка служби без кнопок рішень і містить «Локація скасувала цей запит.»."
        },
        {
          "stepOrder": 2,
          "actionText": "Повторно прочитати змінені й контрольні сутності; перевірити cleanup.",
          "expectedText": "Лише очікувані зміни; власні артефакти прибрано; чужі дані незмінні."
        }
      ],
      "createdAt": "2026-12-16T13:12:35.357369",
      "updatedAt": "2026-12-16T13:27:46.982028"
    },
    {
      "id": 2915,
      "testId": "TC-EQU-SREQ-UI-004",
      "title": "UI попереджає про відмову й категорію без блокування",
      "description": "src/test/java/com/erp/tests/ui/EquipmentServiceRequestUiTest.java#previousRejectionAndCategoryWarningsDoNotBlockResend",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN створює власні parent/target/control, дві служби та майно; scoped актори на власних локаціях. Cleanup з повторними GET.",
      "testData": null,
      "expectedResult": "Показано попередження попередньої відмови та категорії поза профілем; Save enabled; повторне надсилання створює новий NEW.",
      "tags": "equipment,service-request,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-EQU-SREQ-UI-004"
      ],
      "parameterized": false,
      "executionStatus": "FAIL",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-16T15:19:19",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1257,
      "acId": "AC-03",
      "featureDbId": 230,
      "featureId": "REQ-EQU-SREQ",
      "featureTitle": "Запит до служби на закріплення майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Служба раніше відхилила власну одиницю. UI повторний вибір має показати попередження відмови та категорії не з профілю нової служби, без блокування. Реальне надсилання й GET нового запиту. Категорія fixture не належить жодному профілю новоствореної служби.",
          "expectedText": "Показано попередження попередньої відмови та категорії поза профілем; Save enabled; повторне надсилання створює новий NEW."
        },
        {
          "stepOrder": 2,
          "actionText": "Повторно прочитати змінені й контрольні сутності; перевірити cleanup.",
          "expectedText": "Лише очікувані зміни; власні артефакти прибрано; чужі дані незмінні."
        }
      ],
      "createdAt": "2026-12-16T13:12:35.047661",
      "updatedAt": "2026-12-16T13:27:44.154854"
    },
    {
      "id": 2917,
      "testId": "TC-EQU-SREQ-UI-006",
      "title": "UI вимагає причину відхилення й показує її локації",
      "description": "src/test/java/com/erp/tests/ui/EquipmentServiceRequestUiTest.java#rejectionRequiresReasonAndLocationShowsIt",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN створює власні parent/target/control, дві служби та майно; scoped актори на власних локаціях. Cleanup з повторними GET.",
      "testData": null,
      "expectedResult": "Порожня причина вимикає збереження й показує «Вкажіть причину відхилення». Введена причина зберігається; GET=REJECTED, особисте Не моє та точна причина у таблиці локації.",
      "tags": "equipment,service-request,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-EQU-SREQ-UI-006"
      ],
      "parameterized": false,
      "executionStatus": "FAIL",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-16T15:19:43",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1260,
      "acId": "AC-06",
      "featureDbId": 230,
      "featureId": "REQ-EQU-SREQ",
      "featureTitle": "Запит до служби на закріплення майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "UI незалежного рішення однієї одиниці: Відхилити→порожня причина disabled та помилка→заповнити→зберегти; повторний GET REJECTED/reason/особистий Не моє, UI таблиця локації містить причину. Спільне збереження рішень не вимагається згідно з уточненням користувача.",
          "expectedText": "Порожня причина вимикає збереження й показує «Вкажіть причину відхилення». Введена причина зберігається; GET=REJECTED, особисте Не моє та точна причина у таблиці локації."
        },
        {
          "stepOrder": 2,
          "actionText": "Повторно прочитати змінені й контрольні сутності; перевірити cleanup.",
          "expectedText": "Лише очікувані зміни; власні артефакти прибрано; чужі дані незмінні."
        }
      ],
      "createdAt": "2026-12-16T13:12:35.656242",
      "updatedAt": "2026-12-16T13:27:44.277638"
    },
    {
      "id": 2925,
      "testId": "TC-EQU-SREQ-API-013",
      "title": "Сумісні конкурентні запити мають різні номери й свої одиниці",
      "description": "src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java#concurrentCompatibleRequestsKeepUniqueNumbersAndOwnEquipment",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN створює власні parent/target/control, дві служби та майно; scoped актори на власних локаціях. Cleanup з повторними GET.",
      "testData": null,
      "expectedResult": "Обидва сумісні перекриті HTTP успішні; request ID унікальні; GET кожного містить лише відповідну одиницю; майно й контроль незмінні.",
      "tags": "equipment,service-request,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-EQU-SREQ-API-013"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-16T15:19:53",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1268,
      "acId": "AC-14",
      "featureDbId": 230,
      "featureId": "REQ-EQU-SREQ",
      "featureTitle": "Запит до служби на закріплення майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Сумісні конкурентні create зі спільною службою та різними одиницями. Прогріта сесія, barrier і HTTP overlap; обидва успішні, номери унікальні, GET кожного містить лише свій equipmentId, майно/контроль незмінні. Перевіряє shared numbering без змішування payload; overlap транзакцій БД не доводиться.",
          "expectedText": "Обидва сумісні перекриті HTTP успішні; request ID унікальні; GET кожного містить лише відповідну одиницю; майно й контроль незмінні."
        },
        {
          "stepOrder": 2,
          "actionText": "Повторно прочитати змінені й контрольні сутності; перевірити cleanup.",
          "expectedText": "Лише очікувані зміни; власні артефакти прибрано; чужі дані незмінні."
        }
      ],
      "createdAt": "2026-12-16T13:24:34.231345",
      "updatedAt": "2026-12-16T13:27:45.45524"
    },
    {
      "id": 2924,
      "testId": "TC-EQU-SREQ-API-012",
      "title": "Позначене майно входить у лічильники й фільтри служби",
      "description": "src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java#markedEquipmentCountsInServiceDashboardAndLocationFilters",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN створює власні parent/target/control, дві служби та майно; scoped актори на власних локаціях. Cleanup з повторними GET.",
      "testData": null,
      "expectedResult": "Дві позначені одиниці на різних локаціях дають total.assets=2, по 1 у кожній локації та точні ID у storage filter. B має 0; непозначений контроль незмінний.",
      "tags": "equipment,service-request,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-EQU-SREQ-API-012"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-16T15:25:11",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1264,
      "acId": "AC-10",
      "featureDbId": 230,
      "featureId": "REQ-EQU-SREQ",
      "featureTitle": "Запит до служби на закріплення майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Позначити майно двох власних локацій службою A. GET service dashboard overview: total=2, кожна локація count=1; assets і storage filter повертають тільки відповідні ID. Служба B має 0; непозначений контроль незмінний. Перевіряє включення позначеного майна в counters/де майно/фільтри; власне майно на службі окремо не створюється.",
          "expectedText": "Дві позначені одиниці на різних локаціях дають total.assets=2, по 1 у кожній локації та точні ID у storage filter. B має 0; непозначений контроль незмінний."
        },
        {
          "stepOrder": 2,
          "actionText": "Повторно прочитати змінені й контрольні сутності; перевірити cleanup.",
          "expectedText": "Лише очікувані зміни; власні артефакти прибрано; чужі дані незмінні."
        }
      ],
      "createdAt": "2026-12-16T13:24:33.930612",
      "updatedAt": "2026-12-16T13:27:46.884002"
    },
    {
      "id": 2926,
      "testId": "TC-EQU-SREQ-API-014",
      "title": "Позначка іншої служби закриває запит як відхилений",
      "description": "src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java#otherServiceClaimRejectsPendingRequestWithoutServiceReason",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN створює власні parent/target/control, дві служби та майно; scoped актори на власних локаціях. Cleanup з повторними GET.",
      "testData": null,
      "expectedResult": "Після Моє від B запит A має REJECTED без причини від служби; stale accept A відхиляється, позначка B зберігається, сусідні запит і майно незмінні.",
      "tags": "equipment,service-request,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-EQU-SREQ-API-014"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "FAIL",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-16T15:25:33",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1268,
      "acId": "AC-14",
      "featureDbId": 230,
      "featureId": "REQ-EQU-SREQ",
      "featureTitle": "Запит до служби на закріплення майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Локація надіслала запит A, збережено snapshot. B позначає одиницю як Моє. За чинним описом запит A закривається як Відхилено без причини від A. Replay рішення A не переписує B. Сусідній NEW та майно незмінні. Код develop має окремий SUPERSEDED — очікування не змінюється під нього.",
          "expectedText": "Після Моє від B запит A має REJECTED без причини від служби; stale accept A відхиляється, позначка B зберігається, сусідні запит і майно незмінні."
        },
        {
          "stepOrder": 2,
          "actionText": "Повторно прочитати змінені й контрольні сутності; перевірити cleanup.",
          "expectedText": "Лише очікувані зміни; власні артефакти прибрано; чужі дані незмінні."
        }
      ],
      "createdAt": "2026-12-16T13:24:34.493746",
      "updatedAt": "2026-12-16T13:27:46.931154"
    },
    {
      "id": 2927,
      "testId": "TC-EQU-SREQ-UI-007",
      "title": "Позначене майно зберігає напис статусу «На локації»",
      "description": "src/test/java/com/erp/tests/ui/EquipmentServiceRequestUiTest.java#markedEquipmentKeepsOnLocationStatusLabel",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN створює власні parent/target/control, дві служби та майно; scoped актори на власних локаціях. Cleanup з повторними GET.",
      "testData": null,
      "expectedResult": "Після прийняття запиту рядок майна показує службу A і статус «На локації»; локація, відповідальний, стан і статус API незмінні.",
      "tags": "equipment,service-request,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-EQU-SREQ-UI-007"
      ],
      "parameterized": false,
      "executionStatus": "FAIL",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-16T15:31:29",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1264,
      "acId": "AC-10",
      "featureDbId": 230,
      "featureId": "REQ-EQU-SREQ",
      "featureTitle": "Запит до служби на закріплення майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Позначена одиниця лишається на власній локації. UI колонка Статус повинна показувати На локації, а Служба — A. Arrange request/accept через API; реальні навігація й пошук у таблиці. GET: локація, відповідальний, стан і статус не змінені. Чинне очікування точного напису з початкового опису користувач не скасовував.",
          "expectedText": "Після прийняття запиту рядок майна показує службу A і статус «На локації»; локація, відповідальний, стан і статус API незмінні."
        },
        {
          "stepOrder": 2,
          "actionText": "Повторно прочитати змінені й контрольні сутності; перевірити cleanup.",
          "expectedText": "Лише очікувані зміни; власні артефакти прибрано; чужі дані незмінні."
        }
      ],
      "createdAt": "2026-12-16T13:33:03.147724",
      "updatedAt": "2026-12-16T13:33:06.495456"
    },
    {
      "id": 2755,
      "testId": "TC-EQU-BULK-API-001",
      "title": "Змінюється лише джерело всіх вибраних одиниць",
      "description": "EquipmentBulkEditApiTest#changesOnlyProviderForEverySelectedUnit; docs/REQ-EQU-BULK-EDIT.md. AC links: AC-04",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN готує динамічні власні локації й марковані дані; окремий scoped актор для RBAC.",
      "testData": "Унікальний eqqty-uuid marker; GOVERNMENT / VOLUNTEER; групи ×2 та контрольні одиниці.",
      "expectedResult": "updated=3; GET усіх вибраних має нове джерело і решту бізнес-полів без змін для кожного джерела довідника. Повтор без змін; одиничний вибір не зачіпає інших.",
      "tags": "equipment,bulk-edit,CPMA-5854,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-EQU-BULK-API-001"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-16T15:15:48",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1184,
      "acId": "AC-04",
      "featureDbId": 221,
      "featureId": "REQ-EQU-BULK-EDIT",
      "featureTitle": "CPMA-5854: Масове редагування майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Змішані джерела, група ×2 і контроль на двох локаціях. PUT ids+provider, повторний PUT та один ID. Перевірити збереження всіх джерел актуального довідника: GOVERNMENT, VOLUNTEER, MARIKEIT, BGV, ARSENAL.",
          "expectedText": "updated=3; GET усіх вибраних має нове джерело і решту бізнес-полів без змін для кожного джерела довідника. Повтор без змін; одиничний вибір не зачіпає інших."
        },
        {
          "stepOrder": 2,
          "actionText": "Повторне читання всіх власних одиниць і контролю; cleanup власних акторів, отримань, моделей та локацій.",
          "expectedText": "Ізоляція збережена; cleanup підтверджено GET."
        }
      ],
      "createdAt": "2026-12-11T15:16:56.429507",
      "updatedAt": "2026-12-16T13:27:47.625251"
    },
    {
      "id": 2758,
      "testId": "TC-EQU-BULK-API-004",
      "title": "Конкурентне збереження не залишає змішаної партії",
      "description": "EquipmentBulkEditApiTest#concurrentBatchesPreserveAtomicProvider; docs/REQ-EQU-BULK-EDIT.md. AC links: AC-06",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN готує динамічні власні локації й марковані дані; окремий scoped актор для RBAC.",
      "testData": "Унікальний eqqty-uuid marker; GOVERNMENT / VOLUNTEER; групи ×2 та контрольні одиниці.",
      "expectedResult": "HTTP-перекриття; успіх або контрольований 409, є успішний запит; єдине фінальне джерело успішного запиту; решта бізнес-полів і контроль незмінні.",
      "tags": "equipment,bulk-edit,CPMA-5854,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-EQU-BULK-API-004"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-16T15:16:12",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1186,
      "acId": "AC-06",
      "featureDbId": 221,
      "featureId": "REQ-EQU-BULK-EDIT",
      "featureTitle": "CPMA-5854: Масове редагування майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Прогріти сесію; barrier для двох PUT одного набору з однаковими, потім різними джерелами.",
          "expectedText": "HTTP-перекриття; успіх або контрольований 409, є успішний запит; єдине фінальне джерело успішного запиту; решта бізнес-полів і контроль незмінні."
        },
        {
          "stepOrder": 2,
          "actionText": "Повторне читання всіх власних одиниць і контролю; cleanup власних акторів, отримань, моделей та локацій.",
          "expectedText": "Ізоляція збережена; cleanup підтверджено GET."
        }
      ],
      "createdAt": "2026-12-11T15:18:19.639246",
      "updatedAt": "2026-12-16T13:27:47.777313"
    },
    {
      "id": 2756,
      "testId": "TC-EQU-BULK-API-002",
      "title": "Помилка payload не змінює жодної одиниці",
      "description": "EquipmentBulkEditApiTest#invalidRequestChangesNoUnits; docs/REQ-EQU-BULK-EDIT.md. AC links: AC-05",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN готує динамічні власні локації й марковані дані; окремий scoped актор для RBAC.",
      "testData": "Унікальний eqqty-uuid marker; GOVERNMENT / VOLUNTEER; групи ×2 та контрольні одиниці.",
      "expectedResult": "Контрольовані 400/404; повні snapshots усіх створених одиниць незмінні.",
      "tags": "equipment,bulk-edit,CPMA-5854,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-EQU-BULK-API-002"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-16T15:16:32",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1185,
      "acId": "AC-05",
      "featureDbId": 221,
      "featureId": "REQ-EQU-BULK-EDIT",
      "featureTitle": "CPMA-5854: Масове редагування майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Валідні ID плюс невідомий ID, невалідне/відсутнє джерело, порожній вибір.",
          "expectedText": "Контрольовані 400/404; повні snapshots усіх створених одиниць незмінні."
        },
        {
          "stepOrder": 2,
          "actionText": "Повторне читання всіх власних одиниць і контролю; cleanup власних акторів, отримань, моделей та локацій.",
          "expectedText": "Ізоляція збережена; cleanup підтверджено GET."
        }
      ],
      "createdAt": "2026-12-11T15:17:24.165676",
      "updatedAt": "2026-12-16T13:27:47.688208"
    },
    {
      "id": 2757,
      "testId": "TC-EQU-BULK-API-003",
      "title": "Scoped права й атомарна відмова змішаного вибору",
      "description": "EquipmentBulkEditApiTest#scopedPermissionsRejectEntireMixedSelection; docs/REQ-EQU-BULK-EDIT.md. AC links: AC-01,AC-05",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN готує динамічні власні локації й марковані дані; окремий scoped актор для RBAC.",
      "testData": "Унікальний eqqty-uuid marker; GOVERNMENT / VOLUNTEER; групи ×2 та контрольні одиниці.",
      "expectedResult": "Власний PUT: 200 updated=1; GET підтверджує зміну лише provider, контроль незмінний. Змішаний PUT: 400 з інвентарним номером забороненої одиниці; читач: 403. Повні snapshots після обох відмов незмінні.",
      "tags": "equipment,bulk-edit,CPMA-5854,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-EQU-BULK-API-003"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-16T15:17:23",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1185,
      "acId": "AC-05",
      "featureDbId": 221,
      "featureId": "REQ-EQU-BULK-EDIT",
      "featureTitle": "CPMA-5854: Масове редагування майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Актор має update лише власної LOCATION. Змінити джерело власної одиниці на VOLUNTEER; потім надіслати власну і контрольну одиницю з GOVERNMENT; повторити читачем без update.",
          "expectedText": "Власний PUT: 200 updated=1; GET підтверджує зміну лише provider, контроль незмінний. Змішаний PUT: 400 з інвентарним номером забороненої одиниці; читач: 403. Повні snapshots після обох відмов незмінні."
        },
        {
          "stepOrder": 2,
          "actionText": "Повторне читання всіх власних одиниць і контролю; cleanup власних акторів, отримань, моделей та локацій.",
          "expectedText": "Ізоляція збережена; cleanup підтверджено GET."
        }
      ],
      "createdAt": "2026-12-11T15:17:51.912571",
      "updatedAt": "2026-12-16T13:27:47.730235"
    }
  ],
  "readbackVerified": true
}
```
