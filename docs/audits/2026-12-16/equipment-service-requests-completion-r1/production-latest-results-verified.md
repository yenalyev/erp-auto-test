# TCM evidence

```json
{
  "endpoint": "http://tcm.local",
  "cases": [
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
      "expectedResult": "ADMIN списує free, A з правом equipment.update на A списує позначене A майно. GET=RETIRED, контроль незмінний; перед cleanup власні одиниці відновлені ADMIN.",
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
      "executionStatus": "FAIL",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-16T15:54:27",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1265,
      "acId": "AC-11",
      "featureDbId": 230,
      "featureId": "REQ-EQU-SREQ",
      "featureTitle": "Запит до служби на закріплення майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Позитив ADMIN списує вільне майно, а користувач служби A з equipment.update на A — позначене A майно на target. Реальний PUT RETIRED/comment; GET і незмінність контролю. Перед cleanup ADMIN відновлює тільки власні одиниці. Відмова відповідній службі дає FAIL.",
          "expectedText": "ADMIN списує free, A з правом equipment.update на A списує позначене A майно. GET=RETIRED, контроль незмінний; перед cleanup власні одиниці відновлені ADMIN."
        },
        {
          "stepOrder": 2,
          "actionText": "Повторно прочитати змінені й контрольні сутності; перевірити cleanup.",
          "expectedText": "Лише очікувані зміни; власні артефакти прибрано; чужі дані незмінні."
        }
      ],
      "createdAt": "2026-12-16T13:50:08.763639",
      "updatedAt": "2026-12-16T14:19:16.97247"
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
      "id": 2939,
      "testId": "TC-EQU-SREQ-UI-013",
      "title": "Нові запити є в лічильнику та Потребує уваги",
      "description": "src/test/java/com/erp/tests/ui/EquipmentServiceRequestUiTest.java#dashboardNewRequestCounterNavigationAndAttentionCards",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN створює власні parent/target/control, дві служби та майно; scoped актори на власних локаціях. Cleanup з повторними GET.",
      "testData": null,
      "expectedResult": "Лічильник=2, кнопка Запити відкриває обидва; dashboard має картку нового запиту з Розглянути, яка відкриває його картку.",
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
      "executionStatus": "FAIL",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-16T15:59:59",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1266,
      "acId": "AC-12",
      "featureDbId": 230,
      "featureId": "REQ-EQU-SREQ",
      "featureTitle": "Запит до служби на закріплення майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Dashboard служби: два NEW мають лічильник Запити=2, навігація відкриває обидва. Потребує уваги має картку нового запиту та Розглянути; реальні кліки й API snapshot. За відсутньої картки зберігається FAIL, навігація кнопкою все одно перевірена.",
          "expectedText": "Лічильник=2, кнопка Запити відкриває обидва; dashboard має картку нового запиту з Розглянути, яка відкриває його картку."
        },
        {
          "stepOrder": 2,
          "actionText": "Повторно прочитати змінені й контрольні сутності; перевірити cleanup.",
          "expectedText": "Лише очікувані зміни; власні артефакти прибрано; чужі дані незмінні."
        }
      ],
      "createdAt": "2026-12-16T13:50:10.657703",
      "updatedAt": "2026-12-16T14:19:17.324546"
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
      "executionStatusAt": "2026-12-16T15:53:58",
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
      "updatedAt": "2026-12-16T14:19:20.311222"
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
      "executionStatusAt": "2026-12-16T15:54:21",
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
      "updatedAt": "2026-12-16T14:19:20.44652"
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
      "executionStatusAt": "2026-12-16T15:54:45",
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
      "updatedAt": "2026-12-16T14:19:20.356123"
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
      "executionStatusAt": "2026-12-16T15:55:29",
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
      "updatedAt": "2026-12-16T14:19:20.399566"
    }
  ],
  "readbackVerified": true
}
```
