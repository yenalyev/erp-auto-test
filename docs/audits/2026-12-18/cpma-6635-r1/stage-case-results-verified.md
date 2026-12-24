# CPMA-6635 evidence

```json
{
  "endpoint": "http://localhost:18100",
  "cases": [
    {
      "id": 1863,
      "testId": "TC-EQU-SREQ-API-016",
      "title": "Рішення прийняття й відмови сповіщають керівника локації",
      "description": "src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java#acceptAndRejectNotifyLocationAndPreserveSiblingRequests\n\n[IMPROVEMENT ASSOCIATION]\nІмпрув: IMP-EQU-SREQ-LIFECYCLE — Імпрув: Контроль списання та прозорий життєвий цикл запитів на майно; основна перевірка імпруву.\nЗапис: http://localhost:18100/features/164\nПервинний зв’язок REQ-EQU-SREQ → AC-12 → TC-EQU-SREQ-API-016 та автоматизація збережені. Класифікація не змінює очікувань, фактичного статусу чи історії виконань.\n\n## CPMA-6635 — перевірка 18.12.2026\nВиконуваний тест: src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java#acceptAndRejectNotifyLocationAndPreserveSiblingRequests. Тест уже включений до equipment-service-requests і regression. Стан поточного виконання та докази публікуються окремим прогоном; історичний PASS не доводить виконання 18.12.2026.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; власні динамічні target/control та A/B. Адресат локації має чинну бізнес-роль Керівник локації (location-head), один LOCATION grant на target. Scoped користувачі служб мають decide/read на своїх службах. Сесії прогріті. Destructive browser pulls накопичуються; assert доставки за request_id відокремлений від перевірки погодженого тексту. Cleanup лише власних даних із GET.",
      "testData": null,
      "expectedResult": "Після кожного рішення creator має відповідне сповіщення з номером запиту; ініціатор A та B не отримують. ACCEPTED/REJECTED/reason збережені; сусідній NEW і майно незмінні.",
      "tags": "equipment,service-request,automated,improvement,imp-equ-sreq-lifecycle",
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
      "executionStatusAt": "2026-12-18T11:11:42",
      "executionStatusComment": null,
      "acceptanceCriterionId": 801,
      "acId": "AC-12",
      "featureDbId": 160,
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
      "createdAt": "2026-12-16T13:50:54.153527",
      "updatedAt": "2026-12-18T09:26:52.471974"
    },
    {
      "id": 1866,
      "testId": "TC-EQU-SREQ-API-020",
      "title": "Адміністратор і відповідна служба списують дозволене майно",
      "description": "src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java#administratorAndMarkingServiceCanWriteOffTheirAllowedEquipment\n\n[IMPROVEMENT ASSOCIATION]\nІмпрув: IMP-EQU-SREQ-LIFECYCLE — Імпрув: Контроль списання та прозорий життєвий цикл запитів на майно; суміжна позитивна регресія.\nЗапис: http://localhost:18100/features/164\nПервинний зв’язок REQ-EQU-SREQ → AC-11 → TC-EQU-SREQ-API-020 та автоматизація збережені. Класифікація не змінює очікувань, фактичного статусу чи історії виконань.\n\n## CPMA-6635 — перевірка 18.12.2026\nВиконуваний тест: src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java#administratorAndMarkingServiceCanWriteOffTheirAllowedEquipment. Тест уже включений до equipment-service-requests і regression. Стан поточного виконання та докази публікуються окремим прогоном; історичний PASS не доводить виконання 18.12.2026.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN готує власні parent/target/control, службу A, free та marked A майно. Scoped A має equipment.service.write-off на A (повторний GET effective=true), equipment.update/read на target, але не equipment.write-off на target. Окреме право списання не замінюється decide/update. Cleanup власних одиниць із GET.",
      "testData": null,
      "expectedResult": "ADMIN free і авторизована A marked повертають 200; GET=RETIRED, позначка A й фізичні поля збережені, контроль незмінний. Перед cleanup власні одиниці AVAILABLE. Негативний обхід списання локаційним редактором окремо API-010.",
      "tags": "equipment,service-request,automated,improvement,imp-equ-sreq-lifecycle",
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
      "executionStatusAt": "2026-12-18T11:02:45",
      "executionStatusComment": null,
      "acceptanceCriterionId": 800,
      "acId": "AC-11",
      "featureDbId": 160,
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
      "createdAt": "2026-12-16T13:51:12.875342",
      "updatedAt": "2026-12-18T09:26:45.975083"
    },
    {
      "id": 1837,
      "testId": "TC-EQU-SREQ-API-003",
      "title": "Скасування, відмова з причиною та повторне надсилання",
      "description": "src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java#cancelRejectResendAndAcceptPersist\n\n## CPMA-6635 — перевірка 18.12.2026\nВиконуваний тест: src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java#cancelRejectResendAndAcceptPersist. Тест уже включений до equipment-service-requests і regression. Стан поточного виконання та докази публікуються окремим прогоном; історичний PASS не доводить виконання 18.12.2026.",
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
      "executionStatusAt": "2026-12-18T10:53:55",
      "executionStatusComment": null,
      "acceptanceCriterionId": 795,
      "acId": "AC-06",
      "featureDbId": 160,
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
      "createdAt": "2026-12-16T13:08:38.551809",
      "updatedAt": "2026-12-18T09:26:31.860934"
    },
    {
      "id": 1862,
      "testId": "TC-EQU-SREQ-API-015",
      "title": "Створення й скасування сповіщають усіх користувачів адресованої служби",
      "description": "src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java#cancellationNotifiesAllServiceUsersAndExcludesInitiatorAndOtherService\n\n[IMPROVEMENT ASSOCIATION]\nІмпрув: IMP-EQU-SREQ-LIFECYCLE — Імпрув: Контроль списання та прозорий життєвий цикл запитів на майно; основна перевірка імпруву.\nЗапис: http://localhost:18100/features/164\nПервинний зв’язок REQ-EQU-SREQ → AC-12 → TC-EQU-SREQ-API-015 та автоматизація збережені. Класифікація не змінює очікувань, фактичного статусу чи історії виконань.\n\n## CPMA-6635 — перевірка 18.12.2026\nВиконуваний тест: src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java#cancellationNotifiesAllServiceUsersAndExcludesInitiatorAndOtherService. Тест уже включений до equipment-service-requests і regression. Стан поточного виконання та докази публікуються окремим прогоном; історичний PASS не доводить виконання 18.12.2026.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; власні динамічні target/control та A/B. Адресат локації має чинну бізнес-роль Керівник локації (location-head), один LOCATION grant на target. Scoped користувачі служб мають decide/read на своїх службах. Сесії прогріті. Destructive browser pulls накопичуються; assert доставки за request_id відокремлений від перевірки погодженого тексту. Cleanup лише власних даних із GET.",
      "testData": null,
      "expectedResult": "New і cancelled доставляються обом користувачам A; creator та ізольований B не отримують. Request=CANCELLED, майно без позначки й без зміни бізнес-полів.",
      "tags": "equipment,service-request,automated,improvement,imp-equ-sreq-lifecycle",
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
      "executionStatusAt": "2026-12-18T11:13:55",
      "executionStatusComment": null,
      "acceptanceCriterionId": 801,
      "acId": "AC-12",
      "featureDbId": 160,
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
      "createdAt": "2026-12-16T13:50:47.88784",
      "updatedAt": "2026-12-18T09:26:52.445319"
    },
    {
      "id": 1842,
      "testId": "TC-EQU-SREQ-API-008",
      "title": "«Моє» приймає власний запит, «Не моє» не обходить причину",
      "description": "src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java#claimAcceptsRequestAndHideCannotBypassRejectionReason\n\n## CPMA-6635 — перевірка 18.12.2026\nВиконуваний тест: src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java#claimAcceptsRequestAndHideCannotBypassRejectionReason. Тест уже включений до equipment-service-requests і regression. Стан поточного виконання та докази публікуються окремим прогоном; історичний PASS не доводить виконання 18.12.2026.",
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
      "executionStatusAt": "2026-12-18T10:55:49",
      "executionStatusComment": null,
      "acceptanceCriterionId": 796,
      "acId": "AC-07",
      "featureDbId": 160,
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
      "createdAt": "2026-12-16T13:09:09.941171",
      "updatedAt": "2026-12-18T09:26:32.039021"
    },
    {
      "id": 1865,
      "testId": "TC-EQU-SREQ-API-018",
      "title": "Моє з активного запиту окремо сповіщає керівника локації",
      "description": "src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java#claimFromRequestNotifiesLocationWithoutAffectingSibling\n\n[IMPROVEMENT ASSOCIATION]\nІмпрув: IMP-EQU-SREQ-LIFECYCLE — Імпрув: Контроль списання та прозорий життєвий цикл запитів на майно; основна перевірка імпруву.\nЗапис: http://localhost:18100/features/164\nПервинний зв’язок REQ-EQU-SREQ → AC-12 → TC-EQU-SREQ-API-018 та автоматизація збережені. Класифікація не змінює очікувань, фактичного статусу чи історії виконань.\n\n## CPMA-6635 — перевірка 18.12.2026\nВиконуваний тест: src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java#claimFromRequestNotifiesLocationWithoutAffectingSibling. Тест уже включений до equipment-service-requests і regression. Стан поточного виконання та докази публікуються окремим прогоном; історичний PASS не доводить виконання 18.12.2026.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; власні динамічні target/control та A/B. Адресат локації має чинну бізнес-роль Керівник локації (location-head), один LOCATION grant на target. Scoped користувачі служб мають decide/read на своїх службах. Сесії прогріті. Destructive browser pulls накопичуються; assert доставки за request_id відокремлений від перевірки погодженого тексту. Cleanup лише власних даних із GET.",
      "testData": null,
      "expectedResult": "Claim приймає лише свій request, creator отримує подію прийняття конкретного майна із запиту; A та B не отримують. Сусідній NEW і майно незмінні.",
      "tags": "equipment,service-request,automated,improvement,imp-equ-sreq-lifecycle",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-EQU-SREQ-API-018"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-18T11:15:23",
      "executionStatusComment": null,
      "acceptanceCriterionId": 801,
      "acId": "AC-12",
      "featureDbId": 160,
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
      "createdAt": "2026-12-16T13:51:06.624852",
      "updatedAt": "2026-12-18T09:26:52.526928"
    },
    {
      "id": 1859,
      "testId": "TC-EQU-SREQ-API-013",
      "title": "Сумісні конкурентні запити мають різні номери й свої одиниці",
      "description": "src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java#concurrentCompatibleRequestsKeepUniqueNumbersAndOwnEquipment\n\n## CPMA-6635 — перевірка 18.12.2026\nВиконуваний тест: src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java#concurrentCompatibleRequestsKeepUniqueNumbersAndOwnEquipment. Тест уже включений до equipment-service-requests і regression. Стан поточного виконання та докази публікуються окремим прогоном; історичний PASS не доводить виконання 18.12.2026.",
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
      "executionStatusAt": "2026-12-18T10:57:20",
      "executionStatusComment": null,
      "acceptanceCriterionId": 803,
      "acId": "AC-14",
      "featureDbId": 160,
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
      "createdAt": "2026-12-16T13:26:39.427802",
      "updatedAt": "2026-12-18T09:26:32.223931"
    },
    {
      "id": 1841,
      "testId": "TC-EQU-SREQ-API-007",
      "title": "Конкурентні запити й позначки мають одного переможця",
      "description": "src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java#concurrentRequestsAndClaimsHaveOneWinner\n\n## CPMA-6635 — перевірка 18.12.2026\nВиконуваний тест: src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java#concurrentRequestsAndClaimsHaveOneWinner. Тест уже включений до equipment-service-requests і regression. Стан поточного виконання та докази публікуються окремим прогоном; історичний PASS не доводить виконання 18.12.2026.",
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
      "executionStatusAt": "2026-12-18T10:57:41",
      "executionStatusComment": null,
      "acceptanceCriterionId": 803,
      "acId": "AC-14",
      "featureDbId": 160,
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
      "createdAt": "2026-12-16T13:09:03.608647",
      "updatedAt": "2026-12-18T09:26:32.003392"
    },
    {
      "id": 1864,
      "testId": "TC-EQU-SREQ-API-017",
      "title": "Дії без запиту й зняття позначки не створюють сповіщень",
      "description": "src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java#directHideRestoreClaimAndUnmarkCreateNoNotifications\n\n[IMPROVEMENT ASSOCIATION]\nІмпрув: IMP-EQU-SREQ-LIFECYCLE — Імпрув: Контроль списання та прозорий життєвий цикл запитів на майно; суміжна позитивна регресія.\nЗапис: http://localhost:18100/features/164\nПервинний зв’язок REQ-EQU-SREQ → AC-12 → TC-EQU-SREQ-API-017 та автоматизація збережені. Класифікація не змінює очікувань, фактичного статусу чи історії виконань.\n\n## CPMA-6635 — перевірка 18.12.2026\nВиконуваний тест: src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java#directHideRestoreClaimAndUnmarkCreateNoNotifications. Тест уже включений до equipment-service-requests і regression. Стан поточного виконання та докази публікуються окремим прогоном; історичний PASS не доводить виконання 18.12.2026.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; власні динамічні target/control та A/B. Адресат локації має чинну бізнес-роль Керівник локації (location-head), один LOCATION grant на target. Scoped користувачі служб мають decide/read на своїх службах. Сесії прогріті. Destructive browser pulls накопичуються; assert доставки за request_id відокремлений від перевірки погодженого тексту. Cleanup лише власних даних із GET.",
      "testData": null,
      "expectedResult": "Не моє, повернення, Моє без запиту й дозволене зняття A не надсилають нічого creator/A/B; GET показує лише очікувану позначку та її зняття, контроль незмінний.",
      "tags": "equipment,service-request,automated,improvement,imp-equ-sreq-lifecycle",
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
      "executionStatusAt": "2026-12-18T11:17:00",
      "executionStatusComment": null,
      "acceptanceCriterionId": 801,
      "acId": "AC-12",
      "featureDbId": 160,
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
      "createdAt": "2026-12-16T13:51:00.382274",
      "updatedAt": "2026-12-18T09:26:52.497633"
    },
    {
      "id": 1847,
      "testId": "TC-EQU-SREQ-API-010",
      "title": "Локаційний редактор та інша служба не списують вільне або позначене майно",
      "description": "src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java#locationEditorCannotWriteOffFreeOrMarkedEquipment\n\n[IMPROVEMENT ASSOCIATION]\nІмпрув: IMP-EQU-SREQ-LIFECYCLE — Імпрув: Контроль списання та прозорий життєвий цикл запитів на майно; основна перевірка імпруву.\nЗапис: http://localhost:18100/features/164\nПервинний зв’язок REQ-EQU-SREQ → AC-11 → TC-EQU-SREQ-API-010 та автоматизація збережені. Класифікація не змінює очікувань, фактичного статусу чи історії виконань.\n\n## CPMA-6635 — перевірка 18.12.2026\nВиконуваний тест: src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java#locationEditorCannotWriteOffFreeOrMarkedEquipment. Тест уже включений до equipment-service-requests і regression. Стан поточного виконання та докази публікуються окремим прогоном; історичний PASS не доводить виконання 18.12.2026.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN створює власні target/control, служби A/B та майно. Керівник локації (чинна бізнес-роль) і служба B мають equipment.update/read на target. B має equipment.service.write-off лише на B; обидва не мають decide A та service.manage target. B не має equipment.write-off на target. Effective права перевірені GET.",
      "testData": null,
      "expectedResult": "Усі чотири PUT RETIRED (editor/B × free/marked A) повертають контрольовану відмову 400/403. Повторні GET майна і контролю не змінюються. Cleanup власних даних підтверджено GET.",
      "tags": "equipment,service-request,automated,improvement,imp-equ-sreq-lifecycle",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-EQU-SREQ-API-010"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-18T11:05:30",
      "executionStatusComment": null,
      "acceptanceCriterionId": 800,
      "acId": "AC-11",
      "featureDbId": 160,
      "featureId": "REQ-EQU-SREQ",
      "featureTitle": "Запит до служби на закріплення майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Перевірити effective права обох акторів. Кожним виконати PUT /status {status:RETIRED,comment} для власних free та marked A одиниць.",
          "expectedText": "Усі чотири запити відхилено; однаковий payload для обох ролей."
        },
        {
          "stepOrder": 2,
          "actionText": "Повторити GET кожної одиниці й контрольного майна. При неочікуваному RETIRED відновити ADMIN перед tracked cleanup.",
          "expectedText": "Відмови зберігають бізнес-дані; контроль незмінний; cleanup підтверджений."
        }
      ],
      "createdAt": "2026-12-16T13:14:21.818506",
      "updatedAt": "2026-12-18T09:12:07.198226"
    },
    {
      "id": 1858,
      "testId": "TC-EQU-SREQ-API-012",
      "title": "Позначене майно входить у лічильники й фільтри служби",
      "description": "src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java#markedEquipmentCountsInServiceDashboardAndLocationFilters\n\n## CPMA-6635 — перевірка 18.12.2026\nВиконуваний тест: src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java#markedEquipmentCountsInServiceDashboardAndLocationFilters. Тест уже включений до equipment-service-requests і regression. Стан поточного виконання та докази публікуються окремим прогоном; історичний PASS не доводить виконання 18.12.2026.",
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
      "executionStatusAt": "2026-12-18T11:07:57",
      "executionStatusComment": null,
      "acceptanceCriterionId": 799,
      "acId": "AC-10",
      "featureDbId": 160,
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
      "createdAt": "2026-12-16T13:26:33.059193",
      "updatedAt": "2026-12-18T09:12:07.599109"
    },
    {
      "id": 1867,
      "testId": "TC-EQU-SREQ-API-021",
      "title": "Конфліктні масові позначки атомарно відхиляються",
      "description": "src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java#mixedBulkClaimAndHideRejectAtomicallyWithoutSideEffects\n\n## CPMA-6635 — перевірка 18.12.2026\nВиконуваний тест: src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java#mixedBulkClaimAndHideRejectAtomicallyWithoutSideEffects. Тест уже включений до equipment-service-requests і regression. Стан поточного виконання та докази публікуються окремим прогоном; історичний PASS не доводить виконання 18.12.2026.",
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
      "executionStatusAt": "2026-12-18T11:00:43",
      "executionStatusComment": null,
      "acceptanceCriterionId": 803,
      "acId": "AC-14",
      "featureDbId": 160,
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
      "createdAt": "2026-12-16T13:51:19.07839",
      "updatedAt": "2026-12-18T09:26:32.49066"
    },
    {
      "id": 1846,
      "testId": "TC-EQU-SREQ-API-009",
      "title": "Новий запит сповіщає всіх користувачів простору служби",
      "description": "src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java#newRequestNotifiesEveryServiceWorkspaceUser\n\n[IMPROVEMENT ASSOCIATION]\nІмпрув: IMP-EQU-SREQ-LIFECYCLE — Імпрув: Контроль списання та прозорий життєвий цикл запитів на майно; основна перевірка імпруву.\nЗапис: http://localhost:18100/features/164\nПервинний зв’язок REQ-EQU-SREQ → AC-12 → TC-EQU-SREQ-API-009 та автоматизація збережені. Класифікація не змінює очікувань, фактичного статусу чи історії виконань.\n\n## CPMA-6635 — перевірка 18.12.2026\nВиконуваний тест: src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java#newRequestNotifiesEveryServiceWorkspaceUser. Тест уже включений до equipment-service-requests і regression. Стан поточного виконання та докази публікуються окремим прогоном; історичний PASS не доводить виконання 18.12.2026.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN створює власні parent/target/control, дві служби та майно; scoped актори на власних локаціях. Cleanup з повторними GET.",
      "testData": null,
      "expectedResult": "Обидва користувачі служби отримують по одному сповіщенню про створений запит з request_id і переходом до розгляду. Перевіряється лише подія new-request.",
      "tags": "equipment,service-request,automated,improvement,imp-equ-sreq-lifecycle",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-EQU-SREQ-API-009"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-18T11:01:24",
      "executionStatusComment": null,
      "acceptanceCriterionId": 801,
      "acId": "AC-12",
      "featureDbId": 160,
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
      "createdAt": "2026-12-16T13:14:15.45816",
      "updatedAt": "2026-12-18T09:26:32.077048"
    },
    {
      "id": 1838,
      "testId": "TC-EQU-SREQ-API-004",
      "title": "Особисте «Не моє», повернення та позначка без зміни майна",
      "description": "src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java#notMineIsPrivateAndClaimChangesOnlyService\n\n## CPMA-6635 — перевірка 18.12.2026\nВиконуваний тест: src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java#notMineIsPrivateAndClaimChangesOnlyService. Тест уже включений до equipment-service-requests і regression. Стан поточного виконання та докази публікуються окремим прогоном; історичний PASS не доводить виконання 18.12.2026.",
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
      "executionStatusAt": "2026-12-18T11:01:51",
      "executionStatusComment": null,
      "acceptanceCriterionId": 798,
      "acId": "AC-09",
      "featureDbId": 160,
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
      "createdAt": "2026-12-16T13:08:44.809717",
      "updatedAt": "2026-12-18T09:26:31.901596"
    },
    {
      "id": 1848,
      "testId": "TC-EQU-SREQ-API-011",
      "title": "Авторизована служба знімає свою позначку; B без manage отримує відмову",
      "description": "src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java#onlyMarkingServiceCanRemoveItsMark\n\n## CPMA-6635 — перевірка 18.12.2026\nВиконуваний тест: src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java#onlyMarkingServiceCanRemoveItsMark. Тест уже включений до equipment-service-requests і regression. Стан поточного виконання та докази публікуються окремим прогоном; історичний PASS не доводить виконання 18.12.2026.",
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
      "executionStatusAt": "2026-12-18T11:08:22",
      "executionStatusComment": null,
      "acceptanceCriterionId": 799,
      "acId": "AC-10",
      "featureDbId": 160,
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
      "createdAt": "2026-12-16T13:14:28.300268",
      "updatedAt": "2026-12-18T09:12:07.367253"
    },
    {
      "id": 1840,
      "testId": "TC-EQU-SREQ-API-006",
      "title": "Ізоляція прав локації, служби та неавторизованого читання",
      "description": "src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java#scopedRolesCannotCrossLocationOrService\n\n## CPMA-6635 — перевірка 18.12.2026\nВиконуваний тест: src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java#scopedRolesCannotCrossLocationOrService. Тест уже включений до equipment-service-requests і regression. Стан поточного виконання та докази публікуються окремим прогоном; історичний PASS не доводить виконання 18.12.2026.",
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
      "executionStatusAt": "2026-12-18T11:14:31",
      "executionStatusComment": null,
      "acceptanceCriterionId": 802,
      "acId": "AC-13",
      "featureDbId": 160,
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
      "createdAt": "2026-12-16T13:08:57.380551",
      "updatedAt": "2026-12-18T09:26:58.964697"
    },
    {
      "id": 1839,
      "testId": "TC-EQU-SREQ-API-005",
      "title": "Застарілі preview і рішення не дають часткового запису",
      "description": "src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java#stalePreviewAndDecisionCannotPartiallyPersist\n\n## CPMA-6635 — перевірка 18.12.2026\nВиконуваний тест: src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java#stalePreviewAndDecisionCannotPartiallyPersist. Тест уже включений до equipment-service-requests і regression. Стан поточного виконання та докази публікуються окремим прогоном; історичний PASS не доводить виконання 18.12.2026.",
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
      "executionStatusAt": "2026-12-18T11:04:06",
      "executionStatusComment": null,
      "acceptanceCriterionId": 803,
      "acId": "AC-14",
      "featureDbId": 160,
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
      "createdAt": "2026-12-16T13:08:51.101057",
      "updatedAt": "2026-12-18T09:26:31.936585"
    },
    {
      "id": 1875,
      "testId": "TC-EQU-SREQ-API-019",
      "title": "Зміна відповідальної служби A → B без переміщення та після переміщення",
      "description": "src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java#transferAndExplicitOwnerChangeToBRemoveEffectiveOwnershipOfA\n\n## CPMA-6635 — перевірка 18.12.2026\nВиконуваний тест: src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java#transferAndExplicitOwnerChangeToBRemoveEffectiveOwnershipOfA. Тест уже включений до equipment-service-requests і regression. Стан поточного виконання та докази публікуються окремим прогоном; історичний PASS не доводить виконання 18.12.2026.",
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
      "executionStatusAt": "2026-12-18T11:04:55",
      "executionStatusComment": null,
      "acceptanceCriterionId": 800,
      "acId": "AC-11",
      "featureDbId": 160,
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
      "createdAt": "2026-12-16T14:02:41.82862",
      "updatedAt": "2026-12-18T09:26:32.426109"
    },
    {
      "id": 1869,
      "testId": "TC-EQU-SREQ-UI-009",
      "title": "Масові Не моє, повернення та Моє ізольовані між службами",
      "description": "src/test/java/com/erp/tests/ui/EquipmentServiceRequestUiTest.java#bulkHideRestoreClaimPreservesUnselectedItemsAndOtherService\n\n## CPMA-6635 — перевірка 18.12.2026\nВиконуваний тест: src/test/java/com/erp/tests/ui/EquipmentServiceRequestUiTest.java#bulkHideRestoreClaimPreservesUnselectedItemsAndOtherService. Тест уже включений до equipment-service-requests і regression. Стан поточного виконання та докази публікуються окремим прогоном; історичний PASS не доводить виконання 18.12.2026.",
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
      "executionStatusAt": "2026-12-18T11:05:44",
      "executionStatusComment": null,
      "acceptanceCriterionId": 798,
      "acId": "AC-09",
      "featureDbId": 160,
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
      "createdAt": "2026-12-16T13:51:31.708554",
      "updatedAt": "2026-12-18T09:26:32.586671"
    },
    {
      "id": 1845,
      "testId": "TC-EQU-SREQ-UI-003",
      "title": "UI пошуку, «Не моє», повернення й «Моє»",
      "description": "src/test/java/com/erp/tests/ui/EquipmentServiceRequestUiTest.java#freeEquipmentHideRestoreAndClaimThroughUi\n\n## CPMA-6635 — перевірка 18.12.2026\nВиконуваний тест: src/test/java/com/erp/tests/ui/EquipmentServiceRequestUiTest.java#freeEquipmentHideRestoreAndClaimThroughUi. Тест уже включений до equipment-service-requests і regression. Стан поточного виконання та докази публікуються окремим прогоном; історичний PASS не доводить виконання 18.12.2026.",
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
      "executionStatusAt": "2026-12-18T11:06:34",
      "executionStatusComment": null,
      "acceptanceCriterionId": 797,
      "acId": "AC-08",
      "featureDbId": 160,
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
      "createdAt": "2026-12-16T13:09:28.918474",
      "updatedAt": "2026-12-18T09:26:32.523027"
    },
    {
      "id": 1868,
      "testId": "TC-EQU-SREQ-UI-008",
      "title": "Фільтри вільного майна комбінуються й скидаються",
      "description": "src/test/java/com/erp/tests/ui/EquipmentServiceRequestUiTest.java#freeFiltersSearchLocationCategoryAndResetShowExactIds\n\n## CPMA-6635 — перевірка 18.12.2026\nВиконуваний тест: src/test/java/com/erp/tests/ui/EquipmentServiceRequestUiTest.java#freeFiltersSearchLocationCategoryAndResetShowExactIds. Тест уже включений до equipment-service-requests і regression. Стан поточного виконання та докази публікуються окремим прогоном; історичний PASS не доводить виконання 18.12.2026.",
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
      "executionStatusAt": "2026-12-18T11:07:14",
      "executionStatusComment": null,
      "acceptanceCriterionId": 797,
      "acId": "AC-08",
      "featureDbId": 160,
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
      "createdAt": "2026-12-16T13:51:25.403308",
      "updatedAt": "2026-12-18T09:26:32.555739"
    },
    {
      "id": 1874,
      "testId": "TC-EQU-SREQ-UI-014",
      "title": "Дзвіночок забезпечує перехід, прочитання й неактуальність у колеги",
      "description": "src/test/java/com/erp/tests/ui/EquipmentServiceRequestUiTest.java#realBellNavigationAndColleagueInvalidationRequireActualDeliveries\n\n[IMPROVEMENT ASSOCIATION]\nІмпрув: IMP-EQU-SREQ-LIFECYCLE — Імпрув: Контроль списання та прозорий життєвий цикл запитів на майно; основна перевірка імпруву.\nЗапис: http://localhost:18100/features/164\nПервинний зв’язок REQ-EQU-SREQ → AC-12 → TC-EQU-SREQ-UI-014 та автоматизація збережені. Класифікація не змінює очікувань, фактичного статусу чи історії виконань.\n\n## CPMA-6635 — перевірка 18.12.2026\nВиконуваний тест: src/test/java/com/erp/tests/ui/EquipmentServiceRequestUiTest.java#realBellNavigationAndColleagueInvalidationRequireActualDeliveries. Тест уже включений до equipment-service-requests і regression. Стан поточного виконання та докази публікуються окремим прогоном; історичний PASS не доводить виконання 18.12.2026.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN створює власні parent/target/control, дві служби та майно; scoped актори на власних локаціях. Cleanup з повторними GET.",
      "testData": null,
      "expectedResult": "Реальні new-request доставлені A2; Перейти відкриває свій request і позначає прочитаним. Після рішення A1 інший запит стає неактуальним у A2. Без реальної доставки залежні перевірки заблоковані й тест FAIL.",
      "tags": "equipment,service-request,automated,improvement,imp-equ-sreq-lifecycle",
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
      "executionStatusAt": "2026-12-18T11:21:34",
      "executionStatusComment": null,
      "acceptanceCriterionId": 801,
      "acId": "AC-12",
      "featureDbId": 160,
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
      "createdAt": "2026-12-16T13:52:02.935508",
      "updatedAt": "2026-12-18T09:27:05.479819"
    },
    {
      "id": 1871,
      "testId": "TC-EQU-SREQ-UI-011",
      "title": "Відхилити в запиті відкриває правильну картку",
      "description": "src/test/java/com/erp/tests/ui/EquipmentServiceRequestUiTest.java#rejectInRequestOpensCorrectRequestAndPersistsReason\n\n## CPMA-6635 — перевірка 18.12.2026\nВиконуваний тест: src/test/java/com/erp/tests/ui/EquipmentServiceRequestUiTest.java#rejectInRequestOpensCorrectRequestAndPersistsReason. Тест уже включений до equipment-service-requests і regression. Стан поточного виконання та докази публікуються окремим прогоном; історичний PASS не доводить виконання 18.12.2026.",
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
      "executionStatusAt": "2026-12-18T11:09:14",
      "executionStatusComment": null,
      "acceptanceCriterionId": 797,
      "acId": "AC-08",
      "featureDbId": 160,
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
      "createdAt": "2026-12-16T13:51:44.165825",
      "updatedAt": "2026-12-18T09:26:32.615765"
    },
    {
      "id": 1872,
      "testId": "TC-EQU-SREQ-UI-012",
      "title": "Власне й позначене майно входять у всі основні фільтри служби",
      "description": "src/test/java/com/erp/tests/ui/EquipmentServiceRequestUiTest.java#serviceAssetsFiltersCombineOwnAndMarkedAcrossLocations\n\n## CPMA-6635 — перевірка 18.12.2026\nВиконуваний тест: src/test/java/com/erp/tests/ui/EquipmentServiceRequestUiTest.java#serviceAssetsFiltersCombineOwnAndMarkedAcrossLocations. Тест уже включений до equipment-service-requests і regression. Стан поточного виконання та докази публікуються окремим прогоном; історичний PASS не доводить виконання 18.12.2026.",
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
      "executionStatusAt": "2026-12-18T11:10:00",
      "executionStatusComment": null,
      "acceptanceCriterionId": 799,
      "acId": "AC-10",
      "featureDbId": 160,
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
      "createdAt": "2026-12-16T13:51:50.440376",
      "updatedAt": "2026-12-18T09:26:32.647392"
    },
    {
      "id": 1860,
      "testId": "TC-EQU-SREQ-API-014",
      "title": "Інша служба закриває запит як SUPERSEDED з назвою служби у причині",
      "description": "src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java#otherServiceClaimSupersedesRequestWithTakingServiceReason\n\n[IMPROVEMENT ASSOCIATION]\nІмпрув: IMP-EQU-SREQ-LIFECYCLE — Імпрув: Контроль списання та прозорий життєвий цикл запитів на майно; основна перевірка імпруву.\nЗапис: http://localhost:18100/features/164\nПервинний зв’язок REQ-EQU-SREQ → AC-14 → TC-EQU-SREQ-API-014 та автоматизація збережені. Класифікація не змінює очікувань, фактичного статусу чи історії виконань.\n\n## CPMA-6635 — перевірка 18.12.2026\nВиконуваний тест: src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java#otherServiceClaimSupersedesRequestWithTakingServiceReason. Тест уже включений до equipment-service-requests і regression. Стан поточного виконання та докази публікуються окремим прогоном; історичний PASS не доводить виконання 18.12.2026.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN створює власні parent/target/control, дві служби та майно; scoped актори на власних локаціях. Cleanup з повторними GET.",
      "testData": null,
      "expectedResult": "Статус SUPERSEDED прийнятний; reason точно Прийнято службою <динамічна назва B>. Replay не змінює closure/reason, B та контроль. Старі REJECTED/null більше не є очікуванням.",
      "tags": "equipment,service-request,automated,improvement,imp-equ-sreq-lifecycle",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-EQU-SREQ-API-014"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-18T10:57:00",
      "executionStatusComment": null,
      "acceptanceCriterionId": 803,
      "acId": "AC-14",
      "featureDbId": 160,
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
      "createdAt": "2026-12-16T13:26:45.728982",
      "updatedAt": "2026-12-18T09:26:39.19685"
    },
    {
      "id": 1835,
      "testId": "TC-EQU-SREQ-API-001",
      "title": "Окремий запит для кожної одиниці масового вибору",
      "description": "src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java#threeUnitsCreateThreeIndependentRequests\n\n## CPMA-6635 — перевірка 18.12.2026\nВиконуваний тест: src/test/java/com/erp/tests/functional/equipment/EquipmentServiceRequestApiTest.java#threeUnitsCreateThreeIndependentRequests. Тест уже включений до equipment-service-requests і regression. Стан поточного виконання та докази публікуються окремим прогоном; історичний PASS не доводить виконання 18.12.2026.",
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
      "executionStatusAt": "2026-12-18T10:57:21",
      "executionStatusComment": null,
      "acceptanceCriterionId": 790,
      "acId": "AC-01",
      "featureDbId": 160,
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
      "createdAt": "2026-12-16T13:08:25.658953",
      "updatedAt": "2026-12-18T09:26:39.1455"
    },
    {
      "id": 1893,
      "testId": "TC-EQU-SREQ-UI-015",
      "title": "Закріплення і власна категорія служби не блокуються загальною категорією майна",
      "description": "src/test/java/com/erp/tests/ui/EquipmentServiceRequestUiTest.java#acceptClaimAndOwnServiceCategoryHaveNoCategoryProfileBlocker\n\n[IMPROVEMENT ASSOCIATION]\nІмпрув: IMP-EQU-SREQ-REMOTE-CATEGORY — Імпрув: UI-категоризація майна служби незалежно від фізичної локації; суміжна позитивна регресія.\nЗапис: http://localhost:18100/features/165\nПервинний зв’язок REQ-EQU-SREQ → AC-10 → TC-EQU-SREQ-UI-015 та автоматизація збережені. Класифікація не змінює очікувань, фактичного статусу чи історії виконань.\n\n## CPMA-6635 — перевірка 18.12.2026\nВиконуваний тест: src/test/java/com/erp/tests/ui/EquipmentServiceRequestUiTest.java#acceptClaimAndOwnServiceCategoryHaveNoCategoryProfileBlocker. Тест уже включений до equipment-service-requests і regression. Стан поточного виконання та докази публікуються окремим прогоном; історичний PASS не доводить виконання 18.12.2026.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN створює власні parent/target/control, дві служби та майно; scoped актори на власних локаціях. Cleanup з повторними GET.",
      "testData": null,
      "expectedResult": "Усі дії успішні без профільного порівняння: request ACCEPTED, прямий claim має A, UI створює/ставить категорію на власне майно A, endpoint дозволяє A класифікувати позначене віддалене майно. Загальні категорії, фізичні поля, контроль і сусідня B незмінні; categories equipmentCount=3. Cleanup видаляє лише own categories і owned data.",
      "tags": "equipment,service-request,automated,improvement,imp-equ-sreq-remote-category",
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
      "executionStatusAt": "2026-12-18T10:58:22",
      "executionStatusComment": null,
      "acceptanceCriterionId": 799,
      "acId": "AC-10",
      "featureDbId": 160,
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
      "createdAt": "2026-12-17T09:56:44.373363",
      "updatedAt": "2026-12-18T09:26:39.470682"
    },
    {
      "id": 1843,
      "testId": "TC-EQU-SREQ-UI-001",
      "title": "UI масового вибору створює незалежні запити без переходу",
      "description": "src/test/java/com/erp/tests/ui/EquipmentServiceRequestUiTest.java#bulkEditCreatesIndependentRequestsWithoutNavigation\n\n## CPMA-6635 — перевірка 18.12.2026\nВиконуваний тест: src/test/java/com/erp/tests/ui/EquipmentServiceRequestUiTest.java#bulkEditCreatesIndependentRequestsWithoutNavigation. Тест уже включений до equipment-service-requests і regression. Стан поточного виконання та докази публікуються окремим прогоном; історичний PASS не доводить виконання 18.12.2026.",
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
      "executionStatusAt": "2026-12-18T10:59:05",
      "executionStatusComment": null,
      "acceptanceCriterionId": 790,
      "acId": "AC-01",
      "featureDbId": 160,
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
      "createdAt": "2026-12-16T13:09:16.187028",
      "updatedAt": "2026-12-18T09:26:39.223311"
    },
    {
      "id": 1850,
      "testId": "TC-EQU-SREQ-UI-005",
      "title": "Скасований запит показує Скасовано без доступних рішень",
      "description": "src/test/java/com/erp/tests/ui/EquipmentServiceRequestUiTest.java#cancelledRequestShowsCancelledStatusAndNoDecisions\n\n## CPMA-6635 — перевірка 18.12.2026\nВиконуваний тест: src/test/java/com/erp/tests/ui/EquipmentServiceRequestUiTest.java#cancelledRequestShowsCancelledStatusAndNoDecisions. Тест уже включений до equipment-service-requests і regression. Стан поточного виконання та докази публікуються окремим прогоном; історичний PASS не доводить виконання 18.12.2026.",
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
      "executionStatusAt": "2026-12-18T10:59:37",
      "executionStatusComment": null,
      "acceptanceCriterionId": 794,
      "acId": "AC-05",
      "featureDbId": 160,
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
      "createdAt": "2026-12-16T13:15:00.683726",
      "updatedAt": "2026-12-18T09:26:39.305183"
    },
    {
      "id": 1873,
      "testId": "TC-EQU-SREQ-UI-013",
      "title": "Агрегований блок нових запитів відкриває список служби",
      "description": "src/test/java/com/erp/tests/ui/EquipmentServiceRequestUiTest.java#dashboardAggregateNewRequestBlockOpensExactRequestList\n\n## CPMA-6635 — перевірка 18.12.2026\nВиконуваний тест: src/test/java/com/erp/tests/ui/EquipmentServiceRequestUiTest.java#dashboardAggregateNewRequestBlockOpensExactRequestList. Тест уже включений до equipment-service-requests і regression. Стан поточного виконання та докази публікуються окремим прогоном; історичний PASS не доводить виконання 18.12.2026.",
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
      "executionStatusAt": "2026-12-18T11:00:10",
      "executionStatusComment": null,
      "acceptanceCriterionId": 801,
      "acId": "AC-12",
      "featureDbId": 160,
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
      "createdAt": "2026-12-16T13:51:56.714038",
      "updatedAt": "2026-12-18T09:26:39.442658"
    },
    {
      "id": 1844,
      "testId": "TC-EQU-SREQ-UI-002",
      "title": "UI виключає непридатне майно та зберігає інші зміни",
      "description": "src/test/java/com/erp/tests/ui/EquipmentServiceRequestUiTest.java#eligibilityAndNoChangePreserveExistingRequests\n\n## CPMA-6635 — перевірка 18.12.2026\nВиконуваний тест: src/test/java/com/erp/tests/ui/EquipmentServiceRequestUiTest.java#eligibilityAndNoChangePreserveExistingRequests. Тест уже включений до equipment-service-requests і regression. Стан поточного виконання та докази публікуються окремим прогоном; історичний PASS не доводить виконання 18.12.2026.",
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
      "executionStatusAt": "2026-12-18T11:15:21",
      "executionStatusComment": null,
      "acceptanceCriterionId": 791,
      "acId": "AC-02",
      "featureDbId": 160,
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
      "createdAt": "2026-12-16T13:09:22.442853",
      "updatedAt": "2026-12-18T09:26:58.995349"
    },
    {
      "id": 1861,
      "testId": "TC-EQU-SREQ-UI-007",
      "title": "Позначене майно з ISSUED показує Видано без зміни фізичних даних",
      "description": "src/test/java/com/erp/tests/ui/EquipmentServiceRequestUiTest.java#markedEquipmentKeepsPhysicalFieldsAndShowsIssuedLabel\n\n## CPMA-6635 — перевірка 18.12.2026\nВиконуваний тест: src/test/java/com/erp/tests/ui/EquipmentServiceRequestUiTest.java#markedEquipmentKeepsPhysicalFieldsAndShowsIssuedLabel. Тест уже включений до equipment-service-requests і regression. Стан поточного виконання та докази публікуються окремим прогоном; історичний PASS не доводить виконання 18.12.2026.",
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
      "executionStatusAt": "2026-12-18T11:01:15",
      "executionStatusComment": null,
      "acceptanceCriterionId": 799,
      "acId": "AC-10",
      "featureDbId": 160,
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
      "createdAt": "2026-12-16T13:34:07.827736",
      "updatedAt": "2026-12-18T09:26:39.362324"
    },
    {
      "id": 1849,
      "testId": "TC-EQU-SREQ-UI-004",
      "title": "Попередня відмова попереджає, але не блокує повторне надсилання",
      "description": "src/test/java/com/erp/tests/ui/EquipmentServiceRequestUiTest.java#previousRejectionWarningDoesNotBlockResend\n\n## CPMA-6635 — перевірка 18.12.2026\nВиконуваний тест: src/test/java/com/erp/tests/ui/EquipmentServiceRequestUiTest.java#previousRejectionWarningDoesNotBlockResend. Тест уже включений до equipment-service-requests і regression. Стан поточного виконання та докази публікуються окремим прогоном; історичний PASS не доводить виконання 18.12.2026.",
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
      "executionStatusAt": "2026-12-18T11:01:39",
      "executionStatusComment": null,
      "acceptanceCriterionId": 792,
      "acId": "AC-03",
      "featureDbId": 160,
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
      "createdAt": "2026-12-16T13:14:54.272809",
      "updatedAt": "2026-12-18T09:26:39.277541"
    },
    {
      "id": 1851,
      "testId": "TC-EQU-SREQ-UI-006",
      "title": "Порожня причина блокує відхилення; заповнена зберігається і видима локації",
      "description": "src/test/java/com/erp/tests/ui/EquipmentServiceRequestUiTest.java#rejectionRequiresReasonAndLocationShowsIt\n\n## CPMA-6635 — перевірка 18.12.2026\nВиконуваний тест: src/test/java/com/erp/tests/ui/EquipmentServiceRequestUiTest.java#rejectionRequiresReasonAndLocationShowsIt. Тест уже включений до equipment-service-requests і regression. Стан поточного виконання та докази публікуються окремим прогоном; історичний PASS не доводить виконання 18.12.2026.",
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
      "executionStatusAt": "2026-12-18T11:02:07",
      "executionStatusComment": null,
      "acceptanceCriterionId": 795,
      "acId": "AC-06",
      "featureDbId": 160,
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
      "createdAt": "2026-12-16T13:15:07.300422",
      "updatedAt": "2026-12-18T09:26:39.33299"
    },
    {
      "id": 1895,
      "testId": "TC-EQU-SREQ-UI-016",
      "title": "UI-призначення категорії служби віддаленому майну без прав редагування фізичної локації",
      "description": "src/test/java/com/erp/tests/ui/EquipmentServiceRequestUiTest.java#remoteServiceCategoryCanBeAssignedThroughUiWithoutPhysicalUpdate\n\n[IMPROVEMENT ASSOCIATION]\nІмпрув: IMP-EQU-SREQ-REMOTE-CATEGORY — Імпрув: UI-категоризація майна служби незалежно від фізичної локації; основна перевірка імпруву.\nЗапис: http://localhost:18100/features/165\nПервинний зв’язок REQ-EQU-SREQ → AC-10 → TC-EQU-SREQ-UI-016 та автоматизація збережені. Класифікація не змінює очікувань, фактичного статусу чи історії виконань.\n\n## CPMA-6635 — перевірка 18.12.2026\nВиконуваний тест: src/test/java/com/erp/tests/ui/EquipmentServiceRequestUiTest.java#remoteServiceCategoryCanBeAssignedThroughUiWithoutPhysicalUpdate. Тест уже включений до equipment-service-requests і regression. Стан поточного виконання та докази публікуються окремим прогоном; історичний PASS не доводить виконання 18.12.2026.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN готує власні target/control і службу A, marked remote та own майно. Scoped A має equipment.update/read та окреме equipment.service.update на A (effective=true), лише read/location.read на target і явно не equipment.update на target/control. UI bulk призначає власну категорію без API assign.",
      "testData": null,
      "expectedResult": "Remote доступне для UI-категоризації службою A без права редагувати фізичну локацію; після UI save serviceCategory дорівнює категорії A, service=A, усі фізичні й загальні поля незмінні; own/control та B незмінні. Відсутній UI-шлях є FAIL із доказами, не підмінюється API-обходом.",
      "tags": "equipment,service-request,automated,improvement,imp-equ-sreq-remote-category",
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
      "executionStatusAt": "2026-12-18T11:05:53",
      "executionStatusComment": null,
      "acceptanceCriterionId": 799,
      "acId": "AC-10",
      "featureDbId": 160,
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
      "createdAt": "2026-12-17T10:14:47.875816",
      "updatedAt": "2026-12-18T09:26:46.006985"
    },
    {
      "id": 1870,
      "testId": "TC-EQU-SREQ-UI-010",
      "title": "Вкладки запитів і масові рішення зберігають незалежні статуси",
      "description": "src/test/java/com/erp/tests/ui/EquipmentServiceRequestUiTest.java#requestTabsAndBulkDecisionsPreserveIndependentStatuses\n\n## CPMA-6635 — перевірка 18.12.2026\nВиконуваний тест: src/test/java/com/erp/tests/ui/EquipmentServiceRequestUiTest.java#requestTabsAndBulkDecisionsPreserveIndependentStatuses. Тест уже включений до equipment-service-requests і regression. Стан поточного виконання та докази публікуються окремим прогоном; історичний PASS не доводить виконання 18.12.2026.",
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
      "executionStatusAt": "2026-12-18T11:03:58",
      "executionStatusComment": null,
      "acceptanceCriterionId": 796,
      "acId": "AC-07",
      "featureDbId": 160,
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
      "createdAt": "2026-12-16T13:51:37.928711",
      "updatedAt": "2026-12-18T09:26:39.39011"
    },
    {
      "id": 1706,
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
      "executionStatusAt": "2026-12-18T11:12:51",
      "executionStatusComment": null,
      "acceptanceCriterionId": 734,
      "acId": "AC-04",
      "featureDbId": 153,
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
      "createdAt": "2026-12-11T15:20:22.510201",
      "updatedAt": "2026-12-18T09:27:11.850106"
    },
    {
      "id": 1709,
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
      "executionStatusAt": "2026-12-18T11:13:24",
      "executionStatusComment": null,
      "acceptanceCriterionId": 736,
      "acId": "AC-06",
      "featureDbId": 153,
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
      "createdAt": "2026-12-11T15:20:35.121133",
      "updatedAt": "2026-12-18T09:27:11.931518"
    },
    {
      "id": 1707,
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
      "executionStatusAt": "2026-12-18T11:13:52",
      "executionStatusComment": null,
      "acceptanceCriterionId": 735,
      "acId": "AC-05",
      "featureDbId": 153,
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
      "createdAt": "2026-12-11T15:20:26.70744",
      "updatedAt": "2026-12-18T09:27:11.875061"
    },
    {
      "id": 1708,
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
      "executionStatusAt": "2026-12-18T11:14:50",
      "executionStatusComment": null,
      "acceptanceCriterionId": 735,
      "acId": "AC-05",
      "featureDbId": 153,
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
      "createdAt": "2026-12-11T15:20:30.953885",
      "updatedAt": "2026-12-18T09:27:11.90295"
    },
    {
      "id": 1711,
      "testId": "TC-EQU-BULK-UI-002",
      "title": "Спільне джерело й стан Зберегти",
      "description": "EquipmentBulkEditUiTest#commonProviderPrefillAndDirtyState; docs/REQ-EQU-BULK-EDIT.md. AC links: AC-03\n\n## CPMA-6635 — перевірка 18.12.2026\nСуміжна регресія CPMA-6635. Погоджена REQ-EQU-PERSONAL додала шосте джерело Особисте. EquipmentBulkEditUiTest#commonProviderPrefillAndDirtyState перевіряє всі 6 опцій; один вибір, dirty state, cancel та GET незмінності збережені.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN готує динамічні власні локації й марковані дані; окремий scoped актор для RBAC.",
      "testData": "Унікальний eqqty-uuid marker; GOVERNMENT / VOLUNTEER; групи ×2 та контрольні одиниці.",
      "expectedResult": "Усі 6 бейджів видимі; лічильник 2 од. лише в поточного МОУ. Один темний radio з ✓; Зараз у всіх: МОУ. Кожне альтернативне джерело обирається одноосібно з ✓ та enabled Save; повернення МОУ вимикає Save. Дані незмінні; до 3 позицій toggle відсутній.",
      "tags": "equipment,bulk-edit,CPMA-5854,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-EQU-BULK-UI-002"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-18T11:23:56",
      "executionStatusComment": null,
      "acceptanceCriterionId": 733,
      "acId": "AC-03",
      "featureDbId": 153,
      "featureId": "REQ-EQU-BULK-EDIT",
      "featureTitle": "CPMA-5854: Масове редагування майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Вибрати групу ×2 з МОУ. Перевірити 6 бейджів довідника (МОУ, МАРІКЕЙТ, БГВ, АРСЕНАЛ, Інше, Особисте), послідовно вибрати кожне альтернативне джерело й повернути МОУ; скасувати.",
          "expectedText": "Усі 6 бейджів видимі; лічильник 2 од. лише в поточного МОУ. Один темний radio з ✓; Зараз у всіх: МОУ. Кожне альтернативне джерело обирається одноосібно з ✓ та enabled Save; повернення МОУ вимикає Save. Дані незмінні; до 3 позицій toggle відсутній."
        }
      ],
      "createdAt": "2026-12-11T15:20:43.523379",
      "updatedAt": "2026-12-18T09:27:18.392283"
    },
    {
      "id": 1710,
      "testId": "TC-EQU-BULK-UI-001",
      "title": "Довга назва: межі модалки, ellipsis і розгортання списку",
      "description": "EquipmentBulkEditUiTest#groupedCountCollapsedListScrollAndReopen; docs/REQ-EQU-BULK-EDIT.md. AC links: AC-01,AC-02",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN готує динамічні власні локації й марковані дані; окремий scoped актор для RBAC.",
      "testData": "Унікальний eqqty-uuid marker; GOVERNMENT / VOLUNTEER; групи ×2 та контрольні одиниці.",
      "expectedResult": "Кнопка з олівцем праворуч, N=11. 3 рядки, Ще 7 позицій…, розгорнуті 10 і висота ≤197 px, прокрутка; повторно 3. Повна назва збережена в title, видима назва обрізається ellipsis/hidden/nowrap. У всіх чотирьох станах рядки, кількості, блок джерел, бейджі й кнопки всередині горизонтальних меж модалки; scrollWidth≤clientWidth. Повні GET snapshots незмінні. Докази: скріншоти й числові межі кожного стану.",
      "tags": "equipment,bulk-edit,CPMA-5854,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-EQU-BULK-UI-001"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-18T11:16:28",
      "executionStatusComment": null,
      "acceptanceCriterionId": 732,
      "acId": "AC-02",
      "featureDbId": 153,
      "featureId": "REQ-EQU-BULK-EDIT",
      "featureTitle": "CPMA-5854: Масове редагування майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Chromium 1280×720. Реально вибрати 10 позицій/11 одиниць із повною назвою 126 символів; відкрити, натиснути Ще 7 позицій…, прокрутити, скасувати й відкрити повторно.",
          "expectedText": "Кнопка з олівцем праворуч, N=11. 3 рядки, Ще 7 позицій…, розгорнуті 10 і висота ≤197 px, прокрутка; повторно 3. Повна назва збережена в title, видима назва обрізається ellipsis/hidden/nowrap. У всіх чотирьох станах рядки, кількості, блок джерел, бейджі й кнопки всередині горизонтальних меж модалки; scrollWidth≤clientWidth. Повні GET snapshots незмінні. Докази: скріншоти й числові межі кожного стану."
        },
        {
          "stepOrder": 2,
          "actionText": "Повторне читання всіх власних одиниць і контролю; cleanup власних акторів, отримань, моделей та локацій.",
          "expectedText": "Ізоляція збережена; cleanup підтверджено GET."
        }
      ],
      "createdAt": "2026-12-11T15:20:39.349125",
      "updatedAt": "2026-12-18T09:27:11.957927"
    },
    {
      "id": 1712,
      "testId": "TC-EQU-BULK-UI-003",
      "title": "Різні джерела: збереження фільтрів і Назва DESC після масового редагування",
      "description": "EquipmentBulkEditUiTest#mixedProvidersSaveAndPreserveFiltersAndSort; docs/REQ-EQU-BULK-EDIT.md. AC links: AC-03,AC-04",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN готує динамічні власні локації й марковані дані; окремий scoped актор для RBAC.",
      "testData": "Унікальний eqqty-uuid marker; GOVERNMENT / VOLUNTEER; групи ×2 та контрольні одиниці.",
      "expectedResult": "Спочатку немає вибору джерела, підказка про різні джерела, правильні лічильники. PUT 200 updated=3, toast, вибір очищено. Кожен reload зберігає sort=name,DESC,ignorecase і весь query, пошук та область локації; видимий порядок mixed-b → mixed-a. GET: тільки provider; контроль незмінний. Докази: payload, відповіді, query до/після, рядки й скріншоти.",
      "tags": "equipment,bulk-edit,CPMA-5854,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-EQU-BULK-UI-003"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-18T11:17:07",
      "executionStatusComment": null,
      "acceptanceCriterionId": 734,
      "acId": "AC-04",
      "featureDbId": 153,
      "featureId": "REQ-EQU-BULK-EDIT",
      "featureTitle": "CPMA-5854: Масове редагування майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Вибрати дві позиції з різними джерелами (2+1 одиниці). Задати пошук та реальним кліком Назва DESC; перевірити порядок mixed-b → mixed-a. Відкрити Редагувати вибране (3), вибрати VOLUNTEER, зберегти й дочекатися reload.",
          "expectedText": "Спочатку немає вибору джерела, підказка про різні джерела, правильні лічильники. PUT 200 updated=3, toast, вибір очищено. Кожен reload зберігає sort=name,DESC,ignorecase і весь query, пошук та область локації; видимий порядок mixed-b → mixed-a. GET: тільки provider; контроль незмінний. Докази: payload, відповіді, query до/після, рядки й скріншоти."
        },
        {
          "stepOrder": 2,
          "actionText": "Повторне читання всіх власних одиниць і контролю; cleanup власних акторів, отримань, моделей та локацій.",
          "expectedText": "Ізоляція збережена; cleanup підтверджено GET."
        }
      ],
      "createdAt": "2026-12-11T15:20:47.755389",
      "updatedAt": "2026-12-18T09:27:12.009956"
    },
    {
      "id": 1714,
      "testId": "TC-EQU-BULK-UI-005",
      "title": "Читач не бачить масове редагування",
      "description": "EquipmentBulkEditUiTest#readerCannotSeeBulkEditAction; docs/REQ-EQU-BULK-EDIT.md. AC links: AC-01",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN готує динамічні власні локації й марковані дані; окремий scoped актор для RBAC.",
      "testData": "Унікальний eqqty-uuid marker; GOVERNMENT / VOLUNTEER; групи ×2 та контрольні одиниці.",
      "expectedResult": "Майно видно, кнопки немає, бізнес-дані незмінні.",
      "tags": "equipment,bulk-edit,CPMA-5854,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-EQU-BULK-UI-005"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-18T11:17:46",
      "executionStatusComment": null,
      "acceptanceCriterionId": 731,
      "acId": "AC-01",
      "featureDbId": 153,
      "featureId": "REQ-EQU-BULK-EDIT",
      "featureTitle": "CPMA-5854: Масове редагування майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Створити scoped читача без update; увійти в його workspace власної локації й відкрити майно.",
          "expectedText": "Майно видно, кнопки немає, бізнес-дані незмінні."
        },
        {
          "stepOrder": 2,
          "actionText": "Повторне читання всіх власних одиниць і контролю; cleanup власних акторів, отримань, моделей та локацій.",
          "expectedText": "Ізоляція збережена; cleanup підтверджено GET."
        }
      ],
      "createdAt": "2026-12-11T15:20:56.260668",
      "updatedAt": "2026-12-18T09:27:12.058756"
    },
    {
      "id": 1713,
      "testId": "TC-EQU-BULK-UI-004",
      "title": "Помилка у модалці та успішний повтор",
      "description": "EquipmentBulkEditUiTest#rejectedSaveKeepsDialogSelectionAndSupportsRetry; docs/REQ-EQU-BULK-EDIT.md. AC links: AC-05",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN готує динамічні власні локації й марковані дані; окремий scoped актор для RBAC.",
      "testData": "Унікальний eqqty-uuid marker; GOVERNMENT / VOLUNTEER; групи ×2 та контрольні одиниці.",
      "expectedResult": "Модалка відкрита, помилка видима, radio збережений, до повтору snapshots незмінні. Повтор закриває модалку й зберігає provider. Fault не доводить rollback сервера.",
      "tags": "equipment,bulk-edit,CPMA-5854,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-EQU-BULK-UI-004"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-18T11:18:10",
      "executionStatusComment": null,
      "acceptanceCriterionId": 735,
      "acId": "AC-05",
      "featureDbId": 153,
      "featureId": "REQ-EQU-BULK-EDIT",
      "featureTitle": "CPMA-5854: Масове редагування майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Перехопити тільки PUT provider з HTTP 500; зберегти, перевірити UI та GET; зняти fault і повторити реально.",
          "expectedText": "Модалка відкрита, помилка видима, radio збережений, до повтору snapshots незмінні. Повтор закриває модалку й зберігає provider. Fault не доводить rollback сервера."
        },
        {
          "stepOrder": 2,
          "actionText": "Повторне читання всіх власних одиниць і контролю; cleanup власних акторів, отримань, моделей та локацій.",
          "expectedText": "Ізоляція збережена; cleanup підтверджено GET."
        }
      ],
      "createdAt": "2026-12-11T15:20:52.014985",
      "updatedAt": "2026-12-18T09:27:12.033803"
    }
  ],
  "latest": {
    "TC-EQU-SREQ-API-016": {
      "testCaseId": "TC-EQU-SREQ-API-016",
      "status": "FAIL",
      "durationMs": 136757,
      "executedAt": "2026-12-18T11:11:42",
      "errorMessage": "\r\nMultiple Failures (2 failures)\r\n-- failure 1 --\r\n[Текст доставленого сповіщення request=123, role=DYNAMIC_LOCATION_OWNER, очікує=розглянула запит] \r\nExpected size: 1 but was: 0 in:\r\n[]\r\nat EquipmentServiceNotificationProbe.delivery(EquipmentServiceNotificationProbe.java:51)\r\n-- failure 2 --\r\n[Текст доставленого сповіщення request=124, role=DYNAMIC_LOCATION_OWNER, очікує=розглянула запит] \r\nExpected size: 1 but was: 0 in:\r\n[]\r\nat EquipmentServiceNotificationProbe.delivery(EquipmentServiceNotificationProbe.java:51)"
    },
    "TC-EQU-SREQ-API-020": {
      "testCaseId": "TC-EQU-SREQ-API-020",
      "status": "PASS",
      "durationMs": 41232,
      "executedAt": "2026-12-18T11:02:45",
      "errorMessage": null
    },
    "TC-EQU-SREQ-API-003": {
      "testCaseId": "TC-EQU-SREQ-API-003",
      "status": "PASS",
      "durationMs": 10770,
      "executedAt": "2026-12-18T10:53:55",
      "errorMessage": null
    },
    "TC-EQU-SREQ-API-015": {
      "testCaseId": "TC-EQU-SREQ-API-015",
      "status": "FAIL",
      "durationMs": 101180,
      "executedAt": "2026-12-18T11:13:55",
      "errorMessage": "\r\nMultiple Failures (2 failures)\r\n-- failure 1 --\r\n[Текст доставленого сповіщення request=126, role=DYNAMIC_GLOBAL_ACTOR, очікує=просить позначити] \r\nExpected size: 1 but was: 0 in:\r\n[]\r\nat EquipmentServiceNotificationProbe.delivery(EquipmentServiceNotificationProbe.java:51)\r\n-- failure 2 --\r\n[Текст доставленого сповіщення request=126, role=ORDER_SOURCE_KEEPER, очікує=просить позначити] \r\nExpected size: 1 but was: 0 in:\r\n[]\r\nat EquipmentServiceNotificationProbe.delivery(EquipmentServiceNotificationProbe.java:51)"
    },
    "TC-EQU-SREQ-API-008": {
      "testCaseId": "TC-EQU-SREQ-API-008",
      "status": "PASS",
      "durationMs": 6473,
      "executedAt": "2026-12-18T10:55:49",
      "errorMessage": null
    },
    "TC-EQU-SREQ-API-018": {
      "testCaseId": "TC-EQU-SREQ-API-018",
      "status": "PASS",
      "durationMs": 62866,
      "executedAt": "2026-12-18T11:15:23",
      "errorMessage": null
    },
    "TC-EQU-SREQ-API-013": {
      "testCaseId": "TC-EQU-SREQ-API-013",
      "status": "PASS",
      "durationMs": 5754,
      "executedAt": "2026-12-18T10:57:20",
      "errorMessage": null
    },
    "TC-EQU-SREQ-API-007": {
      "testCaseId": "TC-EQU-SREQ-API-007",
      "status": "PASS",
      "durationMs": 6763,
      "executedAt": "2026-12-18T10:57:41",
      "errorMessage": null
    },
    "TC-EQU-SREQ-API-017": {
      "testCaseId": "TC-EQU-SREQ-API-017",
      "status": "PASS",
      "durationMs": 76097,
      "executedAt": "2026-12-18T11:17:00",
      "errorMessage": null
    },
    "TC-EQU-SREQ-API-010": {
      "testCaseId": "TC-EQU-SREQ-API-010",
      "status": "PASS",
      "durationMs": 79764,
      "executedAt": "2026-12-18T11:04:25",
      "errorMessage": null
    },
    "TC-EQU-SREQ-API-012": {
      "testCaseId": "TC-EQU-SREQ-API-012",
      "status": "PASS",
      "durationMs": 6689,
      "executedAt": "2026-12-18T11:00:20",
      "errorMessage": null
    },
    "TC-EQU-SREQ-API-021": {
      "testCaseId": "TC-EQU-SREQ-API-021",
      "status": "PASS",
      "durationMs": 6634,
      "executedAt": "2026-12-18T11:00:43",
      "errorMessage": null
    },
    "TC-EQU-SREQ-API-009": {
      "testCaseId": "TC-EQU-SREQ-API-009",
      "status": "PASS",
      "durationMs": 26954,
      "executedAt": "2026-12-18T11:01:24",
      "errorMessage": null
    },
    "TC-EQU-SREQ-API-004": {
      "testCaseId": "TC-EQU-SREQ-API-004",
      "status": "PASS",
      "durationMs": 8297,
      "executedAt": "2026-12-18T11:01:51",
      "errorMessage": null
    },
    "TC-EQU-SREQ-API-011": {
      "testCaseId": "TC-EQU-SREQ-API-011",
      "status": "PASS",
      "durationMs": 39206,
      "executedAt": "2026-12-18T11:02:44",
      "errorMessage": null
    },
    "TC-EQU-SREQ-API-006": {
      "testCaseId": "TC-EQU-SREQ-API-006",
      "status": "PASS",
      "durationMs": 47583,
      "executedAt": "2026-12-18T11:14:31",
      "errorMessage": null
    },
    "TC-EQU-SREQ-API-005": {
      "testCaseId": "TC-EQU-SREQ-API-005",
      "status": "PASS",
      "durationMs": 7231,
      "executedAt": "2026-12-18T11:04:06",
      "errorMessage": null
    },
    "TC-EQU-SREQ-API-019": {
      "testCaseId": "TC-EQU-SREQ-API-019",
      "status": "PASS",
      "durationMs": 34831,
      "executedAt": "2026-12-18T11:04:55",
      "errorMessage": null
    },
    "TC-EQU-SREQ-UI-009": {
      "testCaseId": "TC-EQU-SREQ-UI-009",
      "status": "PASS",
      "durationMs": 24633,
      "executedAt": "2026-12-18T11:05:44",
      "errorMessage": null
    },
    "TC-EQU-SREQ-UI-003": {
      "testCaseId": "TC-EQU-SREQ-UI-003",
      "status": "PASS",
      "durationMs": 30424,
      "executedAt": "2026-12-18T11:06:34",
      "errorMessage": null
    },
    "TC-EQU-SREQ-UI-008": {
      "testCaseId": "TC-EQU-SREQ-UI-008",
      "status": "PASS",
      "durationMs": 21087,
      "executedAt": "2026-12-18T11:07:14",
      "errorMessage": null
    },
    "TC-EQU-SREQ-UI-014": {
      "testCaseId": "TC-EQU-SREQ-UI-014",
      "status": "FAIL",
      "durationMs": 90095,
      "executedAt": "2026-12-18T11:21:34",
      "errorMessage": "\r\nMultiple Failures (2 failures)\r\n-- failure 1 --\r\n[Реальна доставка потрібна для перевірки переходу] \r\nExpecting value to be true but was false\r\nat EquipmentServiceRequestUiTest.realBellNavigationAndColleagueInvalidationRequireActualDeliveries(EquipmentServiceRequestUiTest.java:427)\r\n-- failure 2 --\r\n[Колега має початкове сповіщення для інвалідації] \r\nExpecting value to be true but was false\r\nat EquipmentServiceRequestUiTest.realBellNavigationAndColleagueInvalidationRequireActualDeliveries(EquipmentServiceRequestUiTest.java:428)"
    },
    "TC-EQU-SREQ-UI-011": {
      "testCaseId": "TC-EQU-SREQ-UI-011",
      "status": "PASS",
      "durationMs": 15754,
      "executedAt": "2026-12-18T11:09:14",
      "errorMessage": null
    },
    "TC-EQU-SREQ-UI-012": {
      "testCaseId": "TC-EQU-SREQ-UI-012",
      "status": "PASS",
      "durationMs": 30926,
      "executedAt": "2026-12-18T11:10:00",
      "errorMessage": null
    },
    "TC-EQU-SREQ-API-014": {
      "testCaseId": "TC-EQU-SREQ-API-014",
      "status": "PASS",
      "durationMs": 6253,
      "executedAt": "2026-12-18T10:57:00",
      "errorMessage": null
    },
    "TC-EQU-SREQ-API-001": {
      "testCaseId": "TC-EQU-SREQ-API-001",
      "status": "PASS",
      "durationMs": 7255,
      "executedAt": "2026-12-18T10:57:21",
      "errorMessage": null
    },
    "TC-EQU-SREQ-UI-015": {
      "testCaseId": "TC-EQU-SREQ-UI-015",
      "status": "PASS",
      "durationMs": 42463,
      "executedAt": "2026-12-18T10:58:22",
      "errorMessage": null
    },
    "TC-EQU-SREQ-UI-001": {
      "testCaseId": "TC-EQU-SREQ-UI-001",
      "status": "PASS",
      "durationMs": 13621,
      "executedAt": "2026-12-18T10:59:05",
      "errorMessage": null
    },
    "TC-EQU-SREQ-UI-005": {
      "testCaseId": "TC-EQU-SREQ-UI-005",
      "status": "PASS",
      "durationMs": 14235,
      "executedAt": "2026-12-18T10:59:37",
      "errorMessage": null
    },
    "TC-EQU-SREQ-UI-013": {
      "testCaseId": "TC-EQU-SREQ-UI-013",
      "status": "PASS",
      "durationMs": 17271,
      "executedAt": "2026-12-18T11:00:10",
      "errorMessage": null
    },
    "TC-EQU-SREQ-UI-002": {
      "testCaseId": "TC-EQU-SREQ-UI-002",
      "status": "PASS",
      "durationMs": 25579,
      "executedAt": "2026-12-18T11:15:21",
      "errorMessage": null
    },
    "TC-EQU-SREQ-UI-007": {
      "testCaseId": "TC-EQU-SREQ-UI-007",
      "status": "PASS",
      "durationMs": 8963,
      "executedAt": "2026-12-18T11:01:15",
      "errorMessage": null
    },
    "TC-EQU-SREQ-UI-004": {
      "testCaseId": "TC-EQU-SREQ-UI-004",
      "status": "PASS",
      "durationMs": 10252,
      "executedAt": "2026-12-18T11:01:39",
      "errorMessage": null
    },
    "TC-EQU-SREQ-UI-006": {
      "testCaseId": "TC-EQU-SREQ-UI-006",
      "status": "PASS",
      "durationMs": 13100,
      "executedAt": "2026-12-18T11:02:07",
      "errorMessage": null
    },
    "TC-EQU-SREQ-UI-016": {
      "testCaseId": "TC-EQU-SREQ-UI-016",
      "status": "FAIL",
      "durationMs": 56603,
      "executedAt": "2026-12-18T11:05:53",
      "errorMessage": "[Посилання на 2 одиниці без категорії має давати службi A віддалене майно для UI-категоризації без equipment.update фізичної локації] \r\nExpecting value to be true but was false"
    },
    "TC-EQU-SREQ-UI-010": {
      "testCaseId": "TC-EQU-SREQ-UI-010",
      "status": "PASS",
      "durationMs": 27449,
      "executedAt": "2026-12-18T11:03:58",
      "errorMessage": null
    },
    "TC-EQU-BULK-API-001": {
      "testCaseId": "TC-EQU-BULK-API-001",
      "status": "PASS",
      "durationMs": 27805,
      "executedAt": "2026-12-18T11:12:51",
      "errorMessage": null
    },
    "TC-EQU-BULK-API-004": {
      "testCaseId": "TC-EQU-BULK-API-004",
      "status": "PASS",
      "durationMs": 12037,
      "executedAt": "2026-12-18T11:13:24",
      "errorMessage": null
    },
    "TC-EQU-BULK-API-002": {
      "testCaseId": "TC-EQU-BULK-API-002",
      "status": "PASS",
      "durationMs": 10394,
      "executedAt": "2026-12-18T11:13:52",
      "errorMessage": null
    },
    "TC-EQU-BULK-API-003": {
      "testCaseId": "TC-EQU-BULK-API-003",
      "status": "PASS",
      "durationMs": 45316,
      "executedAt": "2026-12-18T11:14:50",
      "errorMessage": null
    },
    "TC-EQU-BULK-UI-002": {
      "testCaseId": "TC-EQU-BULK-UI-002",
      "status": "PASS",
      "durationMs": 20226,
      "executedAt": "2026-12-18T11:23:56",
      "errorMessage": null
    },
    "TC-EQU-BULK-UI-001": {
      "testCaseId": "TC-EQU-BULK-UI-001",
      "status": "PASS",
      "durationMs": 53793,
      "executedAt": "2026-12-18T11:16:28",
      "errorMessage": null
    },
    "TC-EQU-BULK-UI-003": {
      "testCaseId": "TC-EQU-BULK-UI-003",
      "status": "PASS",
      "durationMs": 18612,
      "executedAt": "2026-12-18T11:17:07",
      "errorMessage": null
    },
    "TC-EQU-BULK-UI-005": {
      "testCaseId": "TC-EQU-BULK-UI-005",
      "status": "PASS",
      "durationMs": 22455,
      "executedAt": "2026-12-18T11:17:46",
      "errorMessage": null
    },
    "TC-EQU-BULK-UI-004": {
      "testCaseId": "TC-EQU-BULK-UI-004",
      "status": "PASS",
      "durationMs": 10499,
      "executedAt": "2026-12-18T11:18:10",
      "errorMessage": null
    }
  },
  "readbackVerified": true
}
```
