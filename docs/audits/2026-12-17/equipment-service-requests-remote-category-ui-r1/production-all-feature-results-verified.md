# TCM evidence

```json
{
  "endpoint": "http://tcm.local",
  "cases": [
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
      "executionStatusAt": "2026-12-17T10:38:54",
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
      "updatedAt": "2026-12-17T08:40:31.519817"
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
      "executionStatusAt": "2026-12-16T16:41:01",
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
      "updatedAt": "2026-12-16T14:43:34.089324"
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
      "executionStatusAt": "2026-12-17T09:50:18",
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
      "updatedAt": "2026-12-17T07:52:01.523335"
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
      "executionStatusAt": "2026-12-16T16:42:27",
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
      "updatedAt": "2026-12-16T14:43:34.138963"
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
      "executionStatusAt": "2026-12-17T09:49:22",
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
      "updatedAt": "2026-12-17T07:52:01.571405"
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
      "executionStatusAt": "2026-12-16T16:40:36",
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
      "updatedAt": "2026-12-16T14:43:34.192982"
    },
    {
      "id": 2914,
      "testId": "TC-EQU-SREQ-API-011",
      "title": "Авторизована служба знімає свою позначку; B без manage отримує відмову",
      "description": "src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java#onlyMarkingServiceCanRemoveItsMark",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN створює власні parent/target/control, дві служби та майно; scoped актори на власних локаціях. Cleanup з повторними GET.",
      "testData": null,
      "expectedResult": "B без manage не знімає A. A з належними правами на фізичну локацію успішно знімає власну позначку; одиниця вільна для A/B, інші бізнес-поля й контроль незмінні. Це сценарій ролей, не повна перевірка заборони делегованому адміністратору B.",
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
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-16T16:41:44",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1264,
      "acId": "AC-10",
      "featureDbId": 230,
      "featureId": "REQ-EQU-SREQ",
      "featureTitle": "Запит до служби на закріплення майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Позначити одиницю A на фізичній target. B має decide B і update/read на target, але effective equipment.service.manage=false: multipart edit serviceId=null відхилено, GET незмінний. A має decide A та update/read/service.manage на target, effective права підтверджені API: той самий multipart edit успішний. GET лише service=null, фізичні поля й контроль незмінні, free A/B містять одиницю. Старий 400 A без manage — помилка передумови. Не перевіряє B з делегованим адміністративним manage.",
          "expectedText": "B без manage не знімає A. A з належними правами на фізичну локацію успішно знімає власну позначку; одиниця вільна для A/B, інші бізнес-поля й контроль незмінні. Це сценарій ролей, не повна перевірка заборони делегованому адміністратору B."
        },
        {
          "stepOrder": 2,
          "actionText": "Повторно прочитати змінені й контрольні сутності; перевірити cleanup.",
          "expectedText": "Лише очікувані зміни; власні артефакти прибрано; чужі дані незмінні."
        }
      ],
      "createdAt": "2026-12-16T13:12:33.772915",
      "updatedAt": "2026-12-16T14:43:34.247091"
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
      "executionStatusAt": "2026-12-16T15:41:08",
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
      "updatedAt": "2026-12-16T13:43:36.997545"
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
      "id": 2926,
      "testId": "TC-EQU-SREQ-API-014",
      "title": "Інша служба закриває запит як SUPERSEDED з назвою служби у причині",
      "description": "src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java#otherServiceClaimSupersedesRequestWithTakingServiceReason",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN створює власні parent/target/control, дві служби та майно; scoped актори на власних локаціях. Cleanup з повторними GET.",
      "testData": null,
      "expectedResult": "Статус SUPERSEDED прийнятний; reason точно Прийнято службою <динамічна назва B>. Replay не змінює closure/reason, B та контроль. Старі REJECTED/null більше не є очікуванням.",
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
      "executionStatusAt": "2026-12-17T09:49:47",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1268,
      "acId": "AC-14",
      "featureDbId": 230,
      "featureId": "REQ-EQU-SREQ",
      "featureTitle": "Запит до служби на закріплення майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Уточнення користувача 17.12.2026: зберегти NEW snapshot A, B виконує Моє. GET A: SUPERSEDED і точна причина Прийнято службою <назва B>. Replay застарілого ACCEPTED відхиляється без переписування B/причини; фізичні поля, сусідній NEW і контроль незмінні.",
          "expectedText": "Статус SUPERSEDED прийнятний; reason точно Прийнято службою <динамічна назва B>. Replay не змінює closure/reason, B та контроль. Старі REJECTED/null більше не є очікуванням."
        },
        {
          "stepOrder": 2,
          "actionText": "Повторно прочитати змінені й контрольні сутності; перевірити cleanup.",
          "expectedText": "Лише очікувані зміни; власні артефакти прибрано; чужі дані незмінні."
        }
      ],
      "createdAt": "2026-12-16T13:24:34.493746",
      "updatedAt": "2026-12-17T07:52:01.611696"
    },
    {
      "id": 2928,
      "testId": "TC-EQU-SREQ-API-015",
      "title": "Створення й скасування сповіщають усіх користувачів адресованої служби",
      "description": "src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java#cancellationNotifiesAllServiceUsersAndExcludesInitiatorAndOtherService",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN створює власні parent/target/control, дві служби та майно; scoped актори на власних локаціях. Cleanup з повторними GET.",
      "testData": null,
      "expectedResult": "New і cancelled доставляються обом користувачам A; creator та ізольований B не отримують. Request=CANCELLED, майно без позначки й без зміни бізнес-полів.",
      "tags": "equipment,service-request,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-EQU-SREQ-API-015"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "FAIL",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-16T15:55:59",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1266,
      "acId": "AC-12",
      "featureDbId": 230,
      "featureId": "REQ-EQU-SREQ",
      "featureTitle": "Запит до служби на закріплення майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Новий запит і скасування: creator target, два користувачі A та ізольований B. Обидві події реально створюються незалежно від наявності попереднього сповіщення. Destructive browser pulls накопичуються 15 с; позитив обом A, відсутність ініціатору/B; GET CANCELLED та незмінність майна.",
          "expectedText": "New і cancelled доставляються обом користувачам A; creator та ізольований B не отримують. Request=CANCELLED, майно без позначки й без зміни бізнес-полів."
        },
        {
          "stepOrder": 2,
          "actionText": "Повторно прочитати змінені й контрольні сутності; перевірити cleanup.",
          "expectedText": "Лише очікувані зміни; власні артефакти прибрано; чужі дані незмінні."
        }
      ],
      "createdAt": "2026-12-16T13:50:07.627452",
      "updatedAt": "2026-12-16T14:19:16.776562"
    },
    {
      "id": 2929,
      "testId": "TC-EQU-SREQ-API-016",
      "title": "Рішення прийняття й відмови сповіщають керівника локації",
      "description": "src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java#acceptAndRejectNotifyLocationAndPreserveSiblingRequests",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN створює власні parent/target/control, дві служби та майно; scoped актори на власних локаціях. Cleanup з повторними GET.",
      "testData": null,
      "expectedResult": "Після кожного рішення creator має відповідне сповіщення з номером запиту; ініціатор A та B не отримують. ACCEPTED/REJECTED/reason збережені; сусідній NEW і майно незмінні.",
      "tags": "equipment,service-request,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-EQU-SREQ-API-016"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "FAIL",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-16T15:53:48",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1266,
      "acId": "AC-12",
      "featureDbId": 230,
      "featureId": "REQ-EQU-SREQ",
      "featureTitle": "Запит до служби на закріплення майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "A окремо приймає один запит і відхиляє інший з причиною; третій NEW незмінний. Події рішення повинні надійти creator локації, не ініціатору A та не B. Кожне вікно destructive pulls зберігається, відсутність new-request не блокує рішення. GET позначки/reason/контролю.",
          "expectedText": "Після кожного рішення creator має відповідне сповіщення з номером запиту; ініціатор A та B не отримують. ACCEPTED/REJECTED/reason збережені; сусідній NEW і майно незмінні."
        },
        {
          "stepOrder": 2,
          "actionText": "Повторно прочитати змінені й контрольні сутності; перевірити cleanup.",
          "expectedText": "Лише очікувані зміни; власні артефакти прибрано; чужі дані незмінні."
        }
      ],
      "createdAt": "2026-12-16T13:50:07.922277",
      "updatedAt": "2026-12-16T14:19:16.826775"
    },
    {
      "id": 2930,
      "testId": "TC-EQU-SREQ-API-017",
      "title": "Дії без запиту й зняття позначки не створюють сповіщень",
      "description": "src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java#directHideRestoreClaimAndUnmarkCreateNoNotifications",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN створює власні parent/target/control, дві служби та майно; scoped актори на власних локаціях. Cleanup з повторними GET.",
      "testData": null,
      "expectedResult": "Не моє, повернення, Моє без запиту й дозволене зняття A не надсилають нічого creator/A/B; GET показує лише очікувану позначку та її зняття, контроль незмінний.",
      "tags": "equipment,service-request,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-EQU-SREQ-API-017"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-16T15:58:26",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1266,
      "acId": "AC-12",
      "featureDbId": 230,
      "featureId": "REQ-EQU-SREQ",
      "featureTitle": "Запит до служби на закріплення майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Дії без запиту: Не моє/повернення/Моє/зняття власною службою не створюють сповіщень для creator/A/B. A має явний equipment.service.manage для реального multipart зняття (окремий відомий дефект без цього grant збережено). GET бізнес-полів і контролю; усі destructive pulls зберігаються.",
          "expectedText": "Не моє, повернення, Моє без запиту й дозволене зняття A не надсилають нічого creator/A/B; GET показує лише очікувану позначку та її зняття, контроль незмінний."
        },
        {
          "stepOrder": 2,
          "actionText": "Повторно прочитати змінені й контрольні сутності; перевірити cleanup.",
          "expectedText": "Лише очікувані зміни; власні артефакти прибрано; чужі дані незмінні."
        }
      ],
      "createdAt": "2026-12-16T13:50:08.202878",
      "updatedAt": "2026-12-16T14:19:16.876304"
    },
    {
      "id": 2931,
      "testId": "TC-EQU-SREQ-API-018",
      "title": "Моє з активного запиту окремо сповіщає керівника локації",
      "description": "src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java#claimFromRequestNotifiesLocationWithoutAffectingSibling",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN створює власні parent/target/control, дві служби та майно; scoped актори на власних локаціях. Cleanup з повторними GET.",
      "testData": null,
      "expectedResult": "Claim приймає лише свій request, creator отримує подію прийняття конкретного майна із запиту; A та B не отримують. Сусідній NEW і майно незмінні.",
      "tags": "equipment,service-request,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-EQU-SREQ-API-018"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "FAIL",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-16T15:57:08",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1266,
      "acId": "AC-12",
      "featureDbId": 230,
      "featureId": "REQ-EQU-SREQ",
      "featureTitle": "Запит до служби на закріплення майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Моє з активного запиту: A claim реального equipmentIds snapshot приймає тільки власний request. Creator отримує спеціальне сповіщення про прийняття назви із запиту; A/B не отримують. Контрольний request NEW і майно незмінні. New-request не є передумовою перевірки цієї події.",
          "expectedText": "Claim приймає лише свій request, creator отримує подію прийняття конкретного майна із запиту; A та B не отримують. Сусідній NEW і майно незмінні."
        },
        {
          "stepOrder": 2,
          "actionText": "Повторно прочитати змінені й контрольні сутності; перевірити cleanup.",
          "expectedText": "Лише очікувані зміни; власні артефакти прибрано; чужі дані незмінні."
        }
      ],
      "createdAt": "2026-12-16T13:50:08.479315",
      "updatedAt": "2026-12-16T14:19:16.924867"
    },
    {
      "id": 2941,
      "testId": "TC-EQU-SREQ-API-019",
      "title": "Зміна відповідальної служби A → B без переміщення та після переміщення",
      "description": "src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java#transferAndExplicitOwnerChangeToBRemoveEffectiveOwnershipOfA",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN створює власні parent/target/control, дві служби та майно; scoped актори на власних локаціях. Cleanup з повторними GET.",
      "testData": null,
      "expectedResult": "На тій самій локації відповідальна служба стає B, A втрачає належність без окремого unmark, фізичні поля та контроль незмінні, старому актору A заборонено повернути позначку. Після реального send/receive одиниця на B. Коли B явно стає власником, A більше не обліковує одиницю, B обліковує; старий актор A не повертає свою позначку. Контроль A та фізичні поля після зміни власника незмінні. Історичні записи retained, одиниця RETIRED, власні моделі й локації archived з GET.",
      "tags": "equipment,service-request,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-EQU-SREQ-API-019"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-16T16:18:04",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1265,
      "acId": "AC-11",
      "featureDbId": 230,
      "featureId": "REQ-EQU-SREQ",
      "featureTitle": "Запит до служби на закріплення майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Спершу реальний multipart edit змінює відповідальну службу A → B на тій самій локації. Повторні GET: локація, відповідальний, стан, статус та інші фізичні поля незмінні; A більше не обліковує одиницю, B обліковує, старий актор A не може повернути свою позначку, контроль A незмінний. Потім ADMIN повертає A для незалежної фази. Контракт умовний: майно переміщено до B І B стала власником. Реальні send→GET version→FINISHED, зберегти стан після отримання; потім реальний multipart edit зі snapshot ставить власника B. A більше не обліковує одиницю, B обліковує; контроль A незмінний; старий актор A не може повернути свою позначку. Не стверджує, що саме отримання автоматично змінює власника. Незворотна історія retained, одиниця RETIRED, моделі/локації archived з GET.",
          "expectedText": "На тій самій локації відповідальна служба стає B, A втрачає належність без окремого unmark, фізичні поля та контроль незмінні, старому актору A заборонено повернути позначку. Після реального send/receive одиниця на B. Коли B явно стає власником, A більше не обліковує одиницю, B обліковує; старий актор A не повертає свою позначку. Контроль A та фізичні поля після зміни власника незмінні. Історичні записи retained, одиниця RETIRED, власні моделі й локації archived з GET."
        },
        {
          "stepOrder": 2,
          "actionText": "Повторно прочитати змінені й контрольні сутності; перевірити cleanup.",
          "expectedText": "Лише очікувані зміни; власні артефакти прибрано; чужі дані незмінні."
        }
      ],
      "createdAt": "2026-12-16T14:00:47.130259",
      "updatedAt": "2026-12-16T14:19:19.91421"
    },
    {
      "id": 2932,
      "testId": "TC-EQU-SREQ-API-020",
      "title": "Адміністратор і відповідна служба списують дозволене майно",
      "description": "src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java#administratorAndMarkingServiceCanWriteOffTheirAllowedEquipment",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN створює власні parent/target/control, дві служби та майно; scoped актори на власних локаціях. Cleanup з повторними GET.",
      "testData": null,
      "expectedResult": "ADMIN free і авторизована A marked повертають 200; GET=RETIRED, позначка A й фізичні поля збережені, контроль незмінний. Перед cleanup власні одиниці AVAILABLE. Негативний обхід списання локаційним редактором окремо API-010.",
      "tags": "equipment,service-request,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-EQU-SREQ-API-020"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-16T16:39:52",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1265,
      "acId": "AC-11",
      "featureDbId": 230,
      "featureId": "REQ-EQU-SREQ",
      "featureTitle": "Запит до служби на закріплення майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Користувач A має decide A та equipment.update/read на фізичній target; effective права прочитані. ADMIN списує free, A списує marked A: PUT RETIRED/comment. GET обох одиниць і контролю: змінюються лише status/похідний state; позначка, локація, відповідальний та інші поля незмінні. ADMIN відновлює лише власні одиниці AVAILABLE перед cleanup з GET. Старий 403 при grant update лише на A — помилка передумови.",
          "expectedText": "ADMIN free і авторизована A marked повертають 200; GET=RETIRED, позначка A й фізичні поля збережені, контроль незмінний. Перед cleanup власні одиниці AVAILABLE. Негативний обхід списання локаційним редактором окремо API-010."
        },
        {
          "stepOrder": 2,
          "actionText": "Повторно прочитати змінені й контрольні сутності; перевірити cleanup.",
          "expectedText": "Лише очікувані зміни; власні артефакти прибрано; чужі дані незмінні."
        }
      ],
      "createdAt": "2026-12-16T13:50:08.763639",
      "updatedAt": "2026-12-16T14:43:34.303909"
    },
    {
      "id": 2933,
      "testId": "TC-EQU-SREQ-API-021",
      "title": "Конфліктні масові позначки атомарно відхиляються",
      "description": "src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java#mixedBulkClaimAndHideRejectAtomicallyWithoutSideEffects",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN створює власні parent/target/control, дві служби та майно; scoped актори на власних локаціях. Cleanup з повторними GET.",
      "testData": null,
      "expectedResult": "Claim/hide зі змішаним free та marked-by-B повертають контрольовану відмову, не змінюють жодної одиниці, списків вільного/прихованого A і позначки B.",
      "tags": "equipment,service-request,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-EQU-SREQ-API-021"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-16T15:58:57",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1268,
      "acId": "AC-14",
      "featureDbId": 230,
      "featureId": "REQ-EQU-SREQ",
      "featureTitle": "Запит до служби на закріплення майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Bulk mark snapshot [free, owned-by-B] від A: claim/hide повинні атомарно відхилятися без часткового запису. Повторні GET обох одиниць, приватні списки A/B і контроль; happy bulk дії окремо покриває реальний UI.",
          "expectedText": "Claim/hide зі змішаним free та marked-by-B повертають контрольовану відмову, не змінюють жодної одиниці, списків вільного/прихованого A і позначки B."
        },
        {
          "stepOrder": 2,
          "actionText": "Повторно прочитати змінені й контрольні сутності; перевірити cleanup.",
          "expectedText": "Лише очікувані зміни; власні артефакти прибрано; чужі дані незмінні."
        }
      ],
      "createdAt": "2026-12-16T13:50:09.023816",
      "updatedAt": "2026-12-16T14:19:17.019854"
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
      "executionStatusAt": "2026-12-17T12:05:13",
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
      "updatedAt": "2026-12-17T10:06:42.096667"
    },
    {
      "id": 2915,
      "testId": "TC-EQU-SREQ-UI-004",
      "title": "Попередня відмова попереджає, але не блокує повторне надсилання",
      "description": "src/test/java/com/erp/tests/ui/EquipmentServiceRequestUiTest.java#previousRejectionWarningDoesNotBlockResend",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN створює власні parent/target/control, дві служби та майно; scoped актори на власних локаціях. Cleanup з повторними GET.",
      "testData": null,
      "expectedResult": "Попередження про відмову й можливість повторного надсилання видимі; створено новий NEW, попередній REJECTED збережений. Відсутність категорійного попередження не є дефектом.",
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
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T12:05:38",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1257,
      "acId": "AC-03",
      "featureDbId": 230,
      "featureId": "REQ-EQU-SREQ",
      "featureTitle": "Запит до служби на закріплення майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Попередній REJECTED із причиною not our responsibility; вибрати цю одиницю й службу у реальному bulk UI. Попередження попередньої відмови показане, submit enabled; після збереження новий незалежний NEW persisted. Категорії не порівнюються, профільна перевірка не вимагається.",
          "expectedText": "Попередження про відмову й можливість повторного надсилання видимі; створено новий NEW, попередній REJECTED збережений. Відсутність категорійного попередження не є дефектом."
        },
        {
          "stepOrder": 2,
          "actionText": "Повторно прочитати змінені й контрольні сутності; перевірити cleanup.",
          "expectedText": "Лише очікувані зміни; власні артефакти прибрано; чужі дані незмінні."
        }
      ],
      "createdAt": "2026-12-16T13:12:35.047661",
      "updatedAt": "2026-12-17T10:06:42.149827"
    },
    {
      "id": 2916,
      "testId": "TC-EQU-SREQ-UI-005",
      "title": "Скасований запит показує Скасовано без доступних рішень",
      "description": "src/test/java/com/erp/tests/ui/EquipmentServiceRequestUiTest.java#cancelledRequestShowsCancelledStatusAndNoDecisions",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN створює власні parent/target/control, дві служби та майно; scoped актори на власних локаціях. Cleanup з повторними GET.",
      "testData": null,
      "expectedResult": "Скасовано/CANCELLED і недоступні рішення достатні; окреме пояснення не обов’язкове. Фізичні поля, майно й контроль незмінні; навігація не змінює скасований запит.",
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
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T10:39:31",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1259,
      "acId": "AC-05",
      "featureDbId": 230,
      "featureId": "REQ-EQU-SREQ",
      "featureTitle": "Запит до служби на закріплення майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Уточнення користувача 17.12.2026: реальні badge cancel і confirmation. GET CANCELLED, canDecide=false/canCancel=false, майно без служби. У просторі служби відкрити той самий request: статус Скасовано видимий, Прийняти/Відхилити приховані або disabled. Пояснювальний текст не перевіряється. Screenshot, повторні GET request/equipment та контроль незмінні.",
          "expectedText": "Скасовано/CANCELLED і недоступні рішення достатні; окреме пояснення не обов’язкове. Фізичні поля, майно й контроль незмінні; навігація не змінює скасований запит."
        },
        {
          "stepOrder": 2,
          "actionText": "Повторно прочитати змінені й контрольні сутності; перевірити cleanup.",
          "expectedText": "Лише очікувані зміни; власні артефакти прибрано; чужі дані незмінні."
        }
      ],
      "createdAt": "2026-12-16T13:12:35.357369",
      "updatedAt": "2026-12-17T08:40:31.577479"
    },
    {
      "id": 2917,
      "testId": "TC-EQU-SREQ-UI-006",
      "title": "Порожня причина блокує відхилення; заповнена зберігається і видима локації",
      "description": "src/test/java/com/erp/tests/ui/EquipmentServiceRequestUiTest.java#rejectionRequiresReasonAndLocationShowsIt",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN створює власні parent/target/control, дві служби та майно; scoped актори на власних локаціях. Cleanup з повторними GET.",
      "testData": null,
      "expectedResult": "Порожня причина блокує збереження disabled кнопкою без обов’язкового пояснювального тексту. Змістовна причина зберігається, статус REJECTED, майно вільне й у особистому Не моє, локація бачить причину; контроль та фізичні поля незмінні.",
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
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T10:22:59",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1260,
      "acId": "AC-06",
      "featureDbId": 230,
      "featureId": "REQ-EQU-SREQ",
      "featureTitle": "Запит до служби на закріплення майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Уточнення користувача 17.12.2026: реальний UI Відхилити. Для empty та whitespace причина не дозволяє submit: кнопка disabled, GET request/equipment і контроль незмінні. Текст помилки не перевіряється, бо не потрібен. Ввести змістовну причину: кнопка enabled, натиснути й перевірити REJECTED/reason/особистий Не моє через API та причину у таблиці локації; screenshot і контроль.",
          "expectedText": "Порожня причина блокує збереження disabled кнопкою без обов’язкового пояснювального тексту. Змістовна причина зберігається, статус REJECTED, майно вільне й у особистому Не моє, локація бачить причину; контроль та фізичні поля незмінні."
        },
        {
          "stepOrder": 2,
          "actionText": "Повторно прочитати змінені й контрольні сутності; перевірити cleanup.",
          "expectedText": "Лише очікувані зміни; власні артефакти прибрано; чужі дані незмінні."
        }
      ],
      "createdAt": "2026-12-16T13:12:35.656242",
      "updatedAt": "2026-12-17T08:23:43.417139"
    },
    {
      "id": 2927,
      "testId": "TC-EQU-SREQ-UI-007",
      "title": "Позначене майно з ISSUED показує Видано без зміни фізичних даних",
      "description": "src/test/java/com/erp/tests/ui/EquipmentServiceRequestUiTest.java#markedEquipmentKeepsPhysicalFieldsAndShowsIssuedLabel",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN створює власні parent/target/control, дві служби та майно; scoped актори на власних локаціях. Cleanup з повторними GET.",
      "testData": null,
      "expectedResult": "У колонці служби A; для state=ISSUED коректний напис Видано. Фізичні поля, AVAILABLE та ISSUED незмінні. Очікування напису На локації скасоване користувачем.",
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
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T09:50:45",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1264,
      "acId": "AC-10",
      "featureDbId": 230,
      "featureId": "REQ-EQU-SREQ",
      "featureTitle": "Запит до служби на закріплення майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Уточнення користувача 17.12.2026: одиниця на L має AVAILABLE/ISSUED. Створити й прийняти запит A; відкрити реальну таблицю локації та знайти одиницю. UI: служба A й точний напис Видано. GET: локація, відповідальний, status, state та інші перевірені поля незмінні; screenshot.",
          "expectedText": "У колонці служби A; для state=ISSUED коректний напис Видано. Фізичні поля, AVAILABLE та ISSUED незмінні. Очікування напису На локації скасоване користувачем."
        },
        {
          "stepOrder": 2,
          "actionText": "Повторно прочитати змінені й контрольні сутності; перевірити cleanup.",
          "expectedText": "Лише очікувані зміни; власні артефакти прибрано; чужі дані незмінні."
        }
      ],
      "createdAt": "2026-12-16T13:33:03.147724",
      "updatedAt": "2026-12-17T07:52:01.668316"
    },
    {
      "id": 2934,
      "testId": "TC-EQU-SREQ-UI-008",
      "title": "Фільтри вільного майна комбінуються й скидаються",
      "description": "src/test/java/com/erp/tests/ui/EquipmentServiceRequestUiTest.java#freeFiltersSearchLocationCategoryAndResetShowExactIds",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN створює власні parent/target/control, дві служби та майно; scoped актори на власних локаціях. Cleanup з повторними GET.",
      "testData": null,
      "expectedResult": "UI пошук за назвою/інвентарним/SN, location/category, порожній перетин і reset показують точні очікувані ID; snapshots усіх одиниць незмінні.",
      "tags": "equipment,service-request,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-EQU-SREQ-UI-008"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-16T16:00:30",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1262,
      "acId": "AC-08",
      "featureDbId": 230,
      "featureId": "REQ-EQU-SREQ",
      "featureTitle": "Запит до служби на закріплення майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Реальні free-equipment фільтри: пошук назви, інвентарного та S/N; власні target/control і дві категорії. Комбінації location+category, порожній перетин, reset. Перевіряються точні DOM ID, а не лише count; жодні дані не мутують.",
          "expectedText": "UI пошук за назвою/інвентарним/SN, location/category, порожній перетин і reset показують точні очікувані ID; snapshots усіх одиниць незмінні."
        },
        {
          "stepOrder": 2,
          "actionText": "Повторно прочитати змінені й контрольні сутності; перевірити cleanup.",
          "expectedText": "Лише очікувані зміни; власні артефакти прибрано; чужі дані незмінні."
        }
      ],
      "createdAt": "2026-12-16T13:50:09.3047",
      "updatedAt": "2026-12-16T14:19:17.08892"
    },
    {
      "id": 2935,
      "testId": "TC-EQU-SREQ-UI-009",
      "title": "Масові Не моє, повернення та Моє ізольовані між службами",
      "description": "src/test/java/com/erp/tests/ui/EquipmentServiceRequestUiTest.java#bulkHideRestoreClaimPreservesUnselectedItemsAndOtherService",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN створює власні parent/target/control, дві служби та майно; scoped актори на власних локаціях. Cleanup з повторними GET.",
      "testData": null,
      "expectedResult": "Дві вибрані одиниці приховані лише A, counter+2, приховані рядки напівпрозорі; bulk restore відновлює; bulk claim позначає лише вибрані, B та невибраний контроль ізольовані.",
      "tags": "equipment,service-request,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-EQU-SREQ-UI-009"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-16T15:59:31",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1263,
      "acId": "AC-09",
      "featureDbId": 230,
      "featureId": "REQ-EQU-SREQ",
      "featureTitle": "Запит до служби на закріплення майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "UI масові Не моє→повернути→Моє на target/control. Збільшення особистого лічильника на 2, напівпрозорість прихованих рядків, незмінність B і невибраного контролю. Вибір через checkbox; реальні POST без підміни, GET точних ID та бізнес-полів.",
          "expectedText": "Дві вибрані одиниці приховані лише A, counter+2, приховані рядки напівпрозорі; bulk restore відновлює; bulk claim позначає лише вибрані, B та невибраний контроль ізольовані."
        },
        {
          "stepOrder": 2,
          "actionText": "Повторно прочитати змінені й контрольні сутності; перевірити cleanup.",
          "expectedText": "Лише очікувані зміни; власні артефакти прибрано; чужі дані незмінні."
        }
      ],
      "createdAt": "2026-12-16T13:50:09.580698",
      "updatedAt": "2026-12-16T14:19:17.14393"
    },
    {
      "id": 2936,
      "testId": "TC-EQU-SREQ-UI-010",
      "title": "Вкладки запитів і масові рішення зберігають незалежні статуси",
      "description": "src/test/java/com/erp/tests/ui/EquipmentServiceRequestUiTest.java#requestTabsAndBulkDecisionsPreserveIndependentStatuses",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN створює власні parent/target/control, дві служби та майно; scoped актори на власних локаціях. Cleanup з повторними GET.",
      "testData": null,
      "expectedResult": "Нові/Розглянуті/Усі показують точні ID; bulk accept/reject змінюють тільки вибрані запити, причина зберігається, контрольні ACCEPTED/REJECTED/CANCELLED незмінні.",
      "tags": "equipment,service-request,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-EQU-SREQ-UI-010"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-16T16:02:34",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1261,
      "acId": "AC-07",
      "featureDbId": 230,
      "featureId": "REQ-EQU-SREQ",
      "featureTitle": "Запит до служби на закріплення майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Запити UI Нові/Розглянуті/Усі: 4 NEW і контрольні ACCEPTED/REJECTED/CANCELLED. Масово прийняти 2, відхилити решту 2 з причиною; точні ID усіх вкладок і GET кожного статусу. Окремі рішення не змінюють сусідні запити; жодних агрегатних статусів не очікується.",
          "expectedText": "Нові/Розглянуті/Усі показують точні ID; bulk accept/reject змінюють тільки вибрані запити, причина зберігається, контрольні ACCEPTED/REJECTED/CANCELLED незмінні."
        },
        {
          "stepOrder": 2,
          "actionText": "Повторно прочитати змінені й контрольні сутності; перевірити cleanup.",
          "expectedText": "Лише очікувані зміни; власні артефакти прибрано; чужі дані незмінні."
        }
      ],
      "createdAt": "2026-12-16T13:50:09.874554",
      "updatedAt": "2026-12-16T14:19:17.186026"
    },
    {
      "id": 2937,
      "testId": "TC-EQU-SREQ-UI-011",
      "title": "Відхилити в запиті відкриває правильну картку",
      "description": "src/test/java/com/erp/tests/ui/EquipmentServiceRequestUiTest.java#rejectInRequestOpensCorrectRequestAndPersistsReason",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN створює власні parent/target/control, дві служби та майно; scoped актори на власних локаціях. Cleanup з повторними GET.",
      "testData": null,
      "expectedResult": "Замість Не моє є Відхилити в запиті; клік відкриває саме цей request. Причина, REJECTED та особисте приховування збережені; сусіднє майно незмінне.",
      "tags": "equipment,service-request,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-EQU-SREQ-UI-011"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-16T16:01:58",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1262,
      "acId": "AC-08",
      "featureDbId": 230,
      "featureId": "REQ-EQU-SREQ",
      "featureTitle": "Запит до служби на закріплення майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "У вільному майні свого запиту немає Не моє, натомість Відхилити в запиті реально відкриває саме його картку. Причина введена й збережена через UI; GET=REJECTED, особисте приховування й сусідня вільна одиниця незмінна.",
          "expectedText": "Замість Не моє є Відхилити в запиті; клік відкриває саме цей request. Причина, REJECTED та особисте приховування збережені; сусіднє майно незмінне."
        },
        {
          "stepOrder": 2,
          "actionText": "Повторно прочитати змінені й контрольні сутності; перевірити cleanup.",
          "expectedText": "Лише очікувані зміни; власні артефакти прибрано; чужі дані незмінні."
        }
      ],
      "createdAt": "2026-12-16T13:50:10.153663",
      "updatedAt": "2026-12-16T14:19:17.231651"
    },
    {
      "id": 2938,
      "testId": "TC-EQU-SREQ-UI-012",
      "title": "Власне й позначене майно входять у всі основні фільтри служби",
      "description": "src/test/java/com/erp/tests/ui/EquipmentServiceRequestUiTest.java#serviceAssetsFiltersCombineOwnAndMarkedAcrossLocations",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN створює власні parent/target/control, дві служби та майно; scoped актори на власних локаціях. Cleanup з повторними GET.",
      "testData": null,
      "expectedResult": "Три одиниці видно разом; stock/issued/repair, location, дві категорії, model, inventory і reset повертають точні ID. Непозначений контроль відсутній, бізнес-поля незмінні.",
      "tags": "equipment,service-request,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-EQU-SREQ-UI-012"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-16T16:03:09",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1264,
      "acId": "AC-10",
      "featureDbId": 230,
      "featureId": "REQ-EQU-SREQ",
      "featureTitle": "Запит до служби на закріплення майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Майно служби: власна одиниця на A разом з двома позначеними на target/control. UI вкладки all/stock/issued/repair, location/category/model/search/reset, точні DOM ID, власне+позначене=3. Непозначений контроль не з'являється, бізнес-поля незмінні.",
          "expectedText": "Три одиниці видно разом; stock/issued/repair, location, дві категорії, model, inventory і reset повертають точні ID. Непозначений контроль відсутній, бізнес-поля незмінні."
        },
        {
          "stepOrder": 2,
          "actionText": "Повторно прочитати змінені й контрольні сутності; перевірити cleanup.",
          "expectedText": "Лише очікувані зміни; власні артефакти прибрано; чужі дані незмінні."
        }
      ],
      "createdAt": "2026-12-16T13:50:10.406263",
      "updatedAt": "2026-12-16T14:19:17.276295"
    },
    {
      "id": 2939,
      "testId": "TC-EQU-SREQ-UI-013",
      "title": "Агрегований блок нових запитів відкриває список служби",
      "description": "src/test/java/com/erp/tests/ui/EquipmentServiceRequestUiTest.java#dashboardAggregateNewRequestBlockOpensExactRequestList",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN створює власні parent/target/control, дві служби та майно; scoped актори на власних локаціях. Cleanup з повторними GET.",
      "testData": null,
      "expectedResult": "Єдиний блок Нові запити на майно: 2 і посилання Розглянути до /equipment/service/requests. Перехід відкриває правильний список служби з обома requests; count і snapshots незмінні. Відсутність індивідуальних карток не є дефектом.",
      "tags": "equipment,service-request,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-EQU-SREQ-UI-013"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T10:12:58",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1266,
      "acId": "AC-12",
      "featureDbId": 230,
      "featureId": "REQ-EQU-SREQ",
      "featureTitle": "Запит до служби на закріплення майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Уточнення користувача 17.12.2026: створити два власні NEW, зберегти GET snapshots. Dashboard: кнопка Запити має count=2 і відкриває точні ID. У Потребує уваги є агрегований блок Нові запити на майно: 2. Реально натиснути посилання Розглянути: відкривається список з обома ID. Screenshot після завантаження блоку та після переходу; повторні GET requests/equipment незмінні. Окремі картки не вимагаються.",
          "expectedText": "Єдиний блок Нові запити на майно: 2 і посилання Розглянути до /equipment/service/requests. Перехід відкриває правильний список служби з обома requests; count і snapshots незмінні. Відсутність індивідуальних карток не є дефектом."
        },
        {
          "stepOrder": 2,
          "actionText": "Повторно прочитати змінені й контрольні сутності; перевірити cleanup.",
          "expectedText": "Лише очікувані зміни; власні артефакти прибрано; чужі дані незмінні."
        }
      ],
      "createdAt": "2026-12-16T13:50:10.657703",
      "updatedAt": "2026-12-17T08:13:49.593124"
    },
    {
      "id": 2940,
      "testId": "TC-EQU-SREQ-UI-014",
      "title": "Дзвіночок забезпечує перехід, прочитання й неактуальність у колеги",
      "description": "src/test/java/com/erp/tests/ui/EquipmentServiceRequestUiTest.java#realBellNavigationAndColleagueInvalidationRequireActualDeliveries",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN створює власні parent/target/control, дві служби та майно; scoped актори на власних локаціях. Cleanup з повторними GET.",
      "testData": null,
      "expectedResult": "Реальні new-request доставлені A2; Перейти відкриває свій request і позначає прочитаним. Після рішення A1 інший запит стає неактуальним у A2. Без реальної доставки залежні перевірки заблоковані й тест FAIL.",
      "tags": "equipment,service-request,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-EQU-SREQ-UI-014"
      ],
      "parameterized": false,
      "executionStatus": "FAIL",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-16T16:01:29",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1266,
      "acId": "AC-12",
      "featureDbId": 230,
      "featureId": "REQ-EQU-SREQ",
      "featureTitle": "Запит до служби на закріплення майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Реальні сповіщення колеги A2 у дзвіночку: new-request має вести до своєї картки й прибиратись після переходу. Друге new-request після рішення A1 повинно стати неактуальним у A2. Жодних mock/ін'єкцій сповіщень; якщо new-request не доставлено, рішення все одно зберігаються, а залежні переходи позначаються недосяжними у доказі й тест FAIL.",
          "expectedText": "Реальні new-request доставлені A2; Перейти відкриває свій request і позначає прочитаним. Після рішення A1 інший запит стає неактуальним у A2. Без реальної доставки залежні перевірки заблоковані й тест FAIL."
        },
        {
          "stepOrder": 2,
          "actionText": "Повторно прочитати змінені й контрольні сутності; перевірити cleanup.",
          "expectedText": "Лише очікувані зміни; власні артефакти прибрано; чужі дані незмінні."
        }
      ],
      "createdAt": "2026-12-16T13:50:10.918857",
      "updatedAt": "2026-12-16T14:19:17.378421"
    },
    {
      "id": 2959,
      "testId": "TC-EQU-SREQ-UI-015",
      "title": "Закріплення і власна категорія служби не блокуються загальною категорією майна",
      "description": "src/test/java/com/erp/tests/ui/EquipmentServiceRequestUiTest.java#acceptClaimAndOwnServiceCategoryHaveNoCategoryProfileBlocker",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN створює власні parent/target/control, дві служби та майно; scoped актори на власних локаціях. Cleanup з повторними GET.",
      "testData": null,
      "expectedResult": "Усі дії успішні без профільного порівняння: request ACCEPTED, прямий claim має A, UI створює/ставить категорію на власне майно A, endpoint дозволяє A класифікувати позначене віддалене майно. Загальні категорії, фізичні поля, контроль і сусідня B незмінні; categories equipmentCount=3. Cleanup видаляє лише own categories і owned data.",
      "tags": "equipment,service-request,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-EQU-SREQ-UI-015"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T12:04:28",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1264,
      "acId": "AC-10",
      "featureDbId": 230,
      "featureId": "REQ-EQU-SREQ",
      "featureTitle": "Запит до служби на закріплення майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Створити дві віддалені одиниці різних загальних категорій, власну одиницю на A й контроль. Scoped A має decide/read/update на A, не має update на фізичних target/control. Через реальний UI прийняти запит і виконати Моє без запиту. У bulk UI на власній одиниці A створити та призначити свою категорію; тим самим actor через PUT categories/equipment призначити її двом віддаленим позначеним одиницям. GET serviceCategory/count=3, загальні категорії/фізичні поля й контроль незмінні; B не бачить категорії A. UI-призначення категорії віддаленим одиницям не покривається.",
          "expectedText": "Усі дії успішні без профільного порівняння: request ACCEPTED, прямий claim має A, UI створює/ставить категорію на власне майно A, endpoint дозволяє A класифікувати позначене віддалене майно. Загальні категорії, фізичні поля, контроль і сусідня B незмінні; categories equipmentCount=3. Cleanup видаляє лише own categories і owned data."
        },
        {
          "stepOrder": 2,
          "actionText": "Повторно прочитати змінені й контрольні сутності; перевірити cleanup.",
          "expectedText": "Лише очікувані зміни; власні артефакти прибрано; чужі дані незмінні."
        }
      ],
      "createdAt": "2026-12-17T09:55:32.349431",
      "updatedAt": "2026-12-17T10:06:42.218629"
    },
    {
      "id": 2961,
      "testId": "TC-EQU-SREQ-UI-016",
      "title": "UI-призначення категорії служби віддаленому майну без прав редагування фізичної локації",
      "description": "src/test/java/com/erp/tests/ui/EquipmentServiceRequestUiTest.java#remoteServiceCategoryCanBeAssignedThroughUiWithoutPhysicalUpdate",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN створює власні parent/target/control, дві служби та майно; scoped актори на власних локаціях. Cleanup з повторними GET.",
      "testData": null,
      "expectedResult": "Remote доступне для UI-категоризації службою A без права редагувати фізичну локацію; після UI save serviceCategory дорівнює категорії A, service=A, усі фізичні й загальні поля незмінні; own/control та B незмінні. Відсутній UI-шлях є FAIL із доказами, не підмінюється API-обходом.",
      "tags": "equipment,service-request,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-EQU-SREQ-UI-016"
      ],
      "parameterized": false,
      "executionStatus": "FAIL",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T12:16:21",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1264,
      "acId": "AC-10",
      "featureDbId": 230,
      "featureId": "REQ-EQU-SREQ",
      "featureTitle": "Запит до служби на закріплення майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "ADMIN створює власні A/B/target/control, marked remote на target, marked own на A та untouched control. Scoped A має read/update на A, read на target, явно не update на target/control. Через UI створити категорію служби, перевірити remote/own у Майно служби, відкрити деталі remote. У довіднику категорій натиснути реальне посилання на 2 одиниці без категорії; обрати remote, Редагувати вибране, категорія служби, Зберегти. Жодного API assign. Повторні GET категорії/майна й control, screenshots, cleanup.",
          "expectedText": "Remote доступне для UI-категоризації службою A без права редагувати фізичну локацію; після UI save serviceCategory дорівнює категорії A, service=A, усі фізичні й загальні поля незмінні; own/control та B незмінні. Відсутній UI-шлях є FAIL із доказами, не підмінюється API-обходом."
        },
        {
          "stepOrder": 2,
          "actionText": "Повторно прочитати змінені й контрольні сутності; перевірити cleanup.",
          "expectedText": "Лише очікувані зміни; власні артефакти прибрано; чужі дані незмінні."
        }
      ],
      "createdAt": "2026-12-17T10:13:34.575282",
      "updatedAt": "2026-12-17T10:17:24.611048"
    }
  ],
  "counts": {
    "PASS": 28,
    "FAIL": 8,
    "SKIPPED": 0
  },
  "readbackVerified": true
}
```
