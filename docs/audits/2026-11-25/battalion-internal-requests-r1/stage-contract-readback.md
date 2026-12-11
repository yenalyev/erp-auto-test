# stage-contract-readback

```json
{
  "endpoint": "http://localhost:18100",
  "feature": {
    "id": 199,
    "featureId": "REQ-BAT-INTERNAL-REQUESTS",
    "title": "Запити на внутрішнє переміщення батальйонів",
    "description": "Scoped права, межі батальйону, ресурси й залишки, кількість, коментарі та відповідь на запит.",
    "documentation": "# REQ-BAT-INTERNAL-REQUESTS — Внутрішні запити батальйонів\n\nДжерело: опис користувача від 2026-11-24. Середовище ERP: dev.\nПродуктовий код не змінюємо. Технічна передумова поточного UI: capability\n`LOCATION_REQUESTS` на корені групи; це не замінює перевірку меж батальйону.\n\n## Критерії приймання\n\n- **AC-01:** Користувач із наданим правом створює запити свого складу батальйону. Дозволене окреме право або спільне з цукрарнею. Без права створення API відмовляє; право на іншу локацію не дає доступу до запиту.\n- **AC-02:** Для вибраного запитувача постачальники й джерела залишків належать тому самому батальйону. Зміна запитувача оновлює вибір. Прямий payload між батальйонами відхиляється атомарно.\n- **AC-03:** Відбір ресурсів за категорією працює в реальній формі; ресурс іншої категорії не потрапляє у відфільтровані результати.\n- **AC-04:** Форма показує власний залишок, вільний залишок постачальника та кількість замовлення. Значення відповідають API і не включають інший батальйон.\n- **AC-05:** Не можна створити запит із кількістю понад доступний залишок постачальника, з нулем або від'ємною кількістю. Повторне надсилання старого payload після зменшення залишку теж відхиляється без часткового збереження.\n- **AC-06:** Початковий коментар і подальші коментарі зберігаються та повторно читаються сторонами запиту.\n- **AC-07:** Користувач із правом бачить створені вхідні/вихідні запити та може відправити переміщення за запитом або відхилити його з непорожньою причиною. Стани й причина зберігаються; прийняте отримання змінює лише залишки сторін на точну кількість.\n- **AC-08:** Одночасні сумісні запити мають різні ID і не змінюють фізичний залишок. Конкурентні відправлення зі спільного залишку не спричиняють подвійного списання, від'ємного залишку чи часткового збереження. Контрольні ресурси й інший батальйон не змінюються.\n\n## Заплановане покриття\n\n- **TC-BIR-API-001 [AC-01]:** `BattalionInternalRequestApiTest#creationPermissionIsScoped` — scoped create/read, відмова без create та на чужому складі.\n- **TC-BIR-API-002 [AC-02]:** `BattalionInternalRequestApiTest#suppliersAndSourcesStayInBattalion` — список, джерела, зворотний вибір батальйону, заборона міжбатальйонного batch.\n- **TC-BIR-API-003 [AC-04]:** `BattalionInternalRequestApiTest#stockIsVisibleWithoutSupplierInventoryGrant` — власні 3, постачальник 10, сторонні 99; прямий inventory постачальника заборонений.\n- **TC-BIR-API-004 [AC-06, AC-07]:** `BattalionInternalRequestApiTest#commentsAndListsPersist` — реальний batch, note як коментар, наступний коментар, обидва списки й ізоляція стороннього користувача.\n- **TC-BIR-API-005 [AC-05]:** `BattalionInternalRequestApiTest#invalidAndStaleAmountsAreAtomic` — -1/0/11 та snapshot 7 після зменшення 10→2; жодного нового запиту.\n- **TC-BIR-API-006 [AC-07]:** `BattalionInternalRequestApiTest#declineNeedsReasonAndResponderPermission` — порожня причина, чужий/неповноважний actor, валідне відхилення і GET.\n- **TC-BIR-API-007 [AC-07]:** `BattalionInternalRequestApiTest#shipAndReceiveChangeOnlyParticipantStock` — відправлення з locationRequestId, підтвердження отримання, точні дельти та контроль.\n- **TC-BIR-API-008 [AC-08]:** `BattalionInternalRequestApiTest#concurrentCompatibleRequestsKeepDistinctIds` — barrier, перекриття, GET обох запитів, Δstock=0.\n- **TC-BIR-API-009 [AC-08]:** `BattalionInternalRequestApiTest#concurrentShipmentsCannotOverspendStock` — два запити по 7 зі спільних 10, barrier, рівно одне успішне відправлення і залишок 3.\n- **TC-BIR-UI-001 [AC-03, AC-01, AC-02, AC-04, AC-06]:** `BattalionInternalRequestUiTest#createFiltersStockAndComment` — реальна форма, категорія, вибір ресурсу, залишки, постачальник, коментар, submit і повторний GET.\n- **TC-BIR-UI-002 [AC-05]:** `BattalionInternalRequestUiTest#formRejectsAmountAboveSupplierStock` — UI submit 11 із 10 не створює запиту.\n- **TC-BIR-UI-003 [AC-07]:** `BattalionInternalRequestUiTest#incomingRequestCanBeDeclinedWithReason` — список, деталі, порожня причина блокує submit, відхилення з причиною й GET.\n- **TC-BIR-UI-004 [AC-07]:** `BattalionInternalRequestUiTest#incomingRequestOpensShipmentWithSavedLines` — реальний перехід «Відправити», прив'язка ID та збережені рядки у формі переміщення.\n- **TC-BIR-UI-005 [AC-01, AC-07]:** `BattalionInternalRequestUiTest#requestOnlyPermissionsOpenRequestsTab` — право location-request.read/create на власний склад без relocation.read повинно дозволяти побачити свої запити; окрема перевірка доступу до об'єднаного маршруту.\n\nДо виконання всі сценарії позначені запланованими. Наявність коду не є PASS.\nРегресія: framework suite, повнота regression.xml, існуючий battalion-relocation-access.\nСумісність цукрарні потребує окремої динамічної групи; сценарії двох груп перевіряють\nтой самий механізм, але не доводять повний legacy-flow цукрарні.\n\n## Ризик перегонів\n\nСтворення запиту не має змінювати фізичні залишки. Відправлення змінює\nспільний складський стан, тому два конкурентні сценарії обов'язкові.\nПідтверджується перекриття клієнтських викликів; перекриття транзакцій БД\nне можна довести лише клієнтськими часовими мітками.\n\n## Звіти виконання\n\n- [Фінальне зведення 25 листопада](audits/2026-11-25/battalion-internal-requests-r1/report.md).\n- [Попередні спроби 24 листопада](audits/2026-11-24/battalion-internal-requests-r1/report.md).\n",
    "module": "BAT",
    "priority": "HIGH",
    "status": "ACTIVE",
    "treeDepth": 0,
    "parentFeatureId": null,
    "acceptanceCriteria": [
      {
        "id": 1012,
        "acId": "AC-01",
        "text": "Користувач із наданим правом створює запити свого складу батальйону. Дозволене окреме право або спільне з цукрарнею. Без права створення API відмовляє; право на іншу локацію не дає доступу до запиту.",
        "featureDbId": 199,
        "featureId": "REQ-BAT-INTERNAL-REQUESTS",
        "featureTitle": "Запити на внутрішнє переміщення батальйонів",
        "testIds": [
          "TC-BIR-API-001",
          "TC-BIR-UI-005"
        ]
      },
      {
        "id": 1013,
        "acId": "AC-02",
        "text": "Для вибраного запитувача постачальники й джерела залишків належать тому самому батальйону. Зміна запитувача оновлює вибір. Прямий payload між батальйонами відхиляється атомарно.",
        "featureDbId": 199,
        "featureId": "REQ-BAT-INTERNAL-REQUESTS",
        "featureTitle": "Запити на внутрішнє переміщення батальйонів",
        "testIds": [
          "TC-BIR-API-002"
        ]
      },
      {
        "id": 1014,
        "acId": "AC-03",
        "text": "Відбір ресурсів за категорією працює в реальній формі; ресурс іншої категорії не потрапляє у відфільтровані результати.",
        "featureDbId": 199,
        "featureId": "REQ-BAT-INTERNAL-REQUESTS",
        "featureTitle": "Запити на внутрішнє переміщення батальйонів",
        "testIds": [
          "TC-BIR-UI-001"
        ]
      },
      {
        "id": 1015,
        "acId": "AC-04",
        "text": "Форма показує власний залишок, вільний залишок постачальника та кількість замовлення. Значення відповідають API і не включають інший батальйон.",
        "featureDbId": 199,
        "featureId": "REQ-BAT-INTERNAL-REQUESTS",
        "featureTitle": "Запити на внутрішнє переміщення батальйонів",
        "testIds": [
          "TC-BIR-API-003"
        ]
      },
      {
        "id": 1016,
        "acId": "AC-05",
        "text": "Не можна створити запит із кількістю понад доступний залишок постачальника, з нулем або від'ємною кількістю. Повторне надсилання старого payload після зменшення залишку теж відхиляється без часткового збереження.",
        "featureDbId": 199,
        "featureId": "REQ-BAT-INTERNAL-REQUESTS",
        "featureTitle": "Запити на внутрішнє переміщення батальйонів",
        "testIds": [
          "TC-BIR-API-005",
          "TC-BIR-UI-002"
        ]
      },
      {
        "id": 1017,
        "acId": "AC-06",
        "text": "Початковий коментар і подальші коментарі зберігаються та повторно читаються сторонами запиту.",
        "featureDbId": 199,
        "featureId": "REQ-BAT-INTERNAL-REQUESTS",
        "featureTitle": "Запити на внутрішнє переміщення батальйонів",
        "testIds": [
          "TC-BIR-API-004"
        ]
      },
      {
        "id": 1018,
        "acId": "AC-07",
        "text": "Користувач із правом бачить створені вхідні/вихідні запити та може відправити переміщення за запитом або відхилити його з непорожньою причиною. Стани й причина зберігаються; прийняте отримання змінює лише залишки сторін на точну кількість.",
        "featureDbId": 199,
        "featureId": "REQ-BAT-INTERNAL-REQUESTS",
        "featureTitle": "Запити на внутрішнє переміщення батальйонів",
        "testIds": [
          "TC-BIR-API-006",
          "TC-BIR-API-007",
          "TC-BIR-UI-003",
          "TC-BIR-UI-004"
        ]
      },
      {
        "id": 1019,
        "acId": "AC-08",
        "text": "Одночасні сумісні запити мають різні ID і не змінюють фізичний залишок. Конкурентні відправлення зі спільного залишку не спричиняють подвійного списання, від'ємного залишку чи часткового збереження. Контрольні ресурси й інший батальйон не змінюються.",
        "featureDbId": 199,
        "featureId": "REQ-BAT-INTERNAL-REQUESTS",
        "featureTitle": "Запити на внутрішнє переміщення батальйонів",
        "testIds": [
          "TC-BIR-API-008",
          "TC-BIR-API-009"
        ]
      }
    ]
  },
  "cases": [
    {
      "id": 2421,
      "testId": "TC-BIR-API-001",
      "title": "scoped create/read, відмова без create та на чужому складі.",
      "description": "BattalionInternalRequestApiTest#creationPermissionIsScoped; Покриття: AC-01. Контракт користувача; фактичні результати публікуються окремим прогоном.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "Ізольовані батьківські локації, два батальйони, динамічні склади, scoped користувачі та ресурси; ERP dev.",
      "testData": null,
      "expectedResult": "scoped create/read, відмова без create та на чужому складі.",
      "tags": "battalion,location-requests,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-BIR-API-001"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-11-25T09:36:21",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1012,
      "acId": "AC-01",
      "featureDbId": 199,
      "featureId": "REQ-BAT-INTERNAL-REQUESTS",
      "featureTitle": "Запити на внутрішнє переміщення батальйонів",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "scoped create/read, відмова без create та на чужому складі.",
          "expectedText": "Погоджені AC виконано; перевірити повторні GET, ізоляцію та cleanup."
        }
      ],
      "createdAt": "2026-11-24T15:36:30.092515",
      "updatedAt": "2026-11-25T07:55:31.718314"
    },
    {
      "id": 2422,
      "testId": "TC-BIR-API-002",
      "title": "список, джерела, зворотний вибір батальйону, заборона міжбатальйонного batch.",
      "description": "BattalionInternalRequestApiTest#suppliersAndSourcesStayInBattalion; Покриття: AC-02. Контракт користувача; фактичні результати публікуються окремим прогоном.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "Ізольовані батьківські локації, два батальйони, динамічні склади, scoped користувачі та ресурси; ERP dev.",
      "testData": null,
      "expectedResult": "список, джерела, зворотний вибір батальйону, заборона міжбатальйонного batch.",
      "tags": "battalion,location-requests,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-BIR-API-002"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-11-25T09:38:19",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1013,
      "acId": "AC-02",
      "featureDbId": 199,
      "featureId": "REQ-BAT-INTERNAL-REQUESTS",
      "featureTitle": "Запити на внутрішнє переміщення батальйонів",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "список, джерела, зворотний вибір батальйону, заборона міжбатальйонного batch.",
          "expectedText": "Погоджені AC виконано; перевірити повторні GET, ізоляцію та cleanup."
        }
      ],
      "createdAt": "2026-11-24T15:36:36.429099",
      "updatedAt": "2026-11-25T07:55:38.523529"
    },
    {
      "id": 2423,
      "testId": "TC-BIR-API-003",
      "title": "власні 3, постачальник 10, сторонні 99; прямий inventory постачальника заборонений.",
      "description": "BattalionInternalRequestApiTest#stockIsVisibleWithoutSupplierInventoryGrant; Покриття: AC-04. Контракт користувача; фактичні результати публікуються окремим прогоном.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "Ізольовані батьківські локації, два батальйони, динамічні склади, scoped користувачі та ресурси; ERP dev.",
      "testData": null,
      "expectedResult": "власні 3, постачальник 10, сторонні 99; прямий inventory постачальника заборонений.",
      "tags": "battalion,location-requests,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-BIR-API-003"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-11-25T09:38:02",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1015,
      "acId": "AC-04",
      "featureDbId": 199,
      "featureId": "REQ-BAT-INTERNAL-REQUESTS",
      "featureTitle": "Запити на внутрішнє переміщення батальйонів",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "власні 3, постачальник 10, сторонні 99; прямий inventory постачальника заборонений.",
          "expectedText": "Погоджені AC виконано; перевірити повторні GET, ізоляцію та cleanup."
        }
      ],
      "createdAt": "2026-11-24T15:36:42.820268",
      "updatedAt": "2026-11-25T07:55:45.273339"
    },
    {
      "id": 2424,
      "testId": "TC-BIR-API-004",
      "title": "реальний batch, note як коментар, наступний коментар, обидва списки й ізоляція стороннього користувача.",
      "description": "BattalionInternalRequestApiTest#commentsAndListsPersist; Покриття: AC-06, AC-07. Контракт користувача; фактичні результати публікуються окремим прогоном.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "Ізольовані батьківські локації, два батальйони, динамічні склади, scoped користувачі та ресурси; ERP dev.",
      "testData": null,
      "expectedResult": "реальний batch, note як коментар, наступний коментар, обидва списки й ізоляція стороннього користувача.",
      "tags": "battalion,location-requests,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-BIR-API-004"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-11-25T09:35:24",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1017,
      "acId": "AC-06",
      "featureDbId": 199,
      "featureId": "REQ-BAT-INTERNAL-REQUESTS",
      "featureTitle": "Запити на внутрішнє переміщення батальйонів",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "реальний batch, note як коментар, наступний коментар, обидва списки й ізоляція стороннього користувача.",
          "expectedText": "Погоджені AC виконано; перевірити повторні GET, ізоляцію та cleanup."
        }
      ],
      "createdAt": "2026-11-24T15:36:49.104974",
      "updatedAt": "2026-11-25T07:55:51.94901"
    },
    {
      "id": 2425,
      "testId": "TC-BIR-API-005",
      "title": "-1/0/11 та snapshot 7 після зменшення 10→2; жодного нового запиту.",
      "description": "BattalionInternalRequestApiTest#invalidAndStaleAmountsAreAtomic; Покриття: AC-05. Контракт користувача; фактичні результати публікуються окремим прогоном.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "Ізольовані батьківські локації, два батальйони, динамічні склади, scoped користувачі та ресурси; ERP dev.",
      "testData": null,
      "expectedResult": "-1/0/11 та snapshot 7 після зменшення 10→2; жодного нового запиту.",
      "tags": "battalion,location-requests,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-BIR-API-005"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "FAIL",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-11-25T09:37:07",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1016,
      "acId": "AC-05",
      "featureDbId": 199,
      "featureId": "REQ-BAT-INTERNAL-REQUESTS",
      "featureTitle": "Запити на внутрішнє переміщення батальйонів",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "-1/0/11 та snapshot 7 після зменшення 10→2; жодного нового запиту.",
          "expectedText": "Погоджені AC виконано; перевірити повторні GET, ізоляцію та cleanup."
        }
      ],
      "createdAt": "2026-11-24T15:36:55.394515",
      "updatedAt": "2026-11-25T07:55:58.698461"
    },
    {
      "id": 2426,
      "testId": "TC-BIR-API-006",
      "title": "порожня причина, чужий/неповноважний actor, валідне відхилення і GET.",
      "description": "BattalionInternalRequestApiTest#declineNeedsReasonAndResponderPermission; Покриття: AC-07. Контракт користувача; фактичні результати публікуються окремим прогоном.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "Ізольовані батьківські локації, два батальйони, динамічні склади, scoped користувачі та ресурси; ERP dev.",
      "testData": null,
      "expectedResult": "порожня причина, чужий/неповноважний actor, валідне відхилення і GET.",
      "tags": "battalion,location-requests,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-BIR-API-006"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-11-25T09:36:42",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1018,
      "acId": "AC-07",
      "featureDbId": 199,
      "featureId": "REQ-BAT-INTERNAL-REQUESTS",
      "featureTitle": "Запити на внутрішнє переміщення батальйонів",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "порожня причина, чужий/неповноважний actor, валідне відхилення і GET.",
          "expectedText": "Погоджені AC виконано; перевірити повторні GET, ізоляцію та cleanup."
        }
      ],
      "createdAt": "2026-11-24T15:37:01.748711",
      "updatedAt": "2026-11-25T07:56:05.322801"
    },
    {
      "id": 2427,
      "testId": "TC-BIR-API-007",
      "title": "відправлення з locationRequestId, підтвердження отримання, точні дельти та контроль.",
      "description": "BattalionInternalRequestApiTest#shipAndReceiveChangeOnlyParticipantStock; Покриття: AC-07. Контракт користувача; фактичні результати публікуються окремим прогоном.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "Ізольовані батьківські локації, два батальйони, динамічні склади, scoped користувачі та ресурси; ERP dev.",
      "testData": null,
      "expectedResult": "відправлення з locationRequestId, підтвердження отримання, точні дельти та контроль.",
      "tags": "battalion,location-requests,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-BIR-API-007"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-11-25T09:37:42",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1018,
      "acId": "AC-07",
      "featureDbId": 199,
      "featureId": "REQ-BAT-INTERNAL-REQUESTS",
      "featureTitle": "Запити на внутрішнє переміщення батальйонів",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "відправлення з locationRequestId, підтвердження отримання, точні дельти та контроль.",
          "expectedText": "Погоджені AC виконано; перевірити повторні GET, ізоляцію та cleanup."
        }
      ],
      "createdAt": "2026-11-24T15:37:08.170949",
      "updatedAt": "2026-11-25T07:56:11.928125"
    },
    {
      "id": 2428,
      "testId": "TC-BIR-API-008",
      "title": "barrier, перекриття, GET обох запитів, Δstock=0.",
      "description": "BattalionInternalRequestApiTest#concurrentCompatibleRequestsKeepDistinctIds; Покриття: AC-08. Контракт користувача; фактичні результати публікуються окремим прогоном.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "Ізольовані батьківські локації, два батальйони, динамічні склади, scoped користувачі та ресурси; ERP dev.",
      "testData": null,
      "expectedResult": "barrier, перекриття, GET обох запитів, Δstock=0.",
      "tags": "battalion,location-requests,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-BIR-API-008"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-11-25T09:35:35",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1019,
      "acId": "AC-08",
      "featureDbId": 199,
      "featureId": "REQ-BAT-INTERNAL-REQUESTS",
      "featureTitle": "Запити на внутрішнє переміщення батальйонів",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "barrier, перекриття, GET обох запитів, Δstock=0.",
          "expectedText": "Погоджені AC виконано; перевірити повторні GET, ізоляцію та cleanup."
        }
      ],
      "createdAt": "2026-11-24T15:37:14.56602",
      "updatedAt": "2026-11-25T07:56:18.718027"
    },
    {
      "id": 2429,
      "testId": "TC-BIR-API-009",
      "title": "два запити по 7 зі спільних 10, barrier, рівно одне успішне відправлення і залишок 3.",
      "description": "BattalionInternalRequestApiTest#concurrentShipmentsCannotOverspendStock; Покриття: AC-08. Контракт користувача; фактичні результати публікуються окремим прогоном.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "Ізольовані батьківські локації, два батальйони, динамічні склади, scoped користувачі та ресурси; ERP dev.",
      "testData": null,
      "expectedResult": "два запити по 7 зі спільних 10, barrier, рівно одне успішне відправлення і залишок 3.",
      "tags": "battalion,location-requests,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-BIR-API-009"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-11-25T09:35:57",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1019,
      "acId": "AC-08",
      "featureDbId": 199,
      "featureId": "REQ-BAT-INTERNAL-REQUESTS",
      "featureTitle": "Запити на внутрішнє переміщення батальйонів",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "два запити по 7 зі спільних 10, barrier, рівно одне успішне відправлення і залишок 3.",
          "expectedText": "Погоджені AC виконано; перевірити повторні GET, ізоляцію та cleanup."
        }
      ],
      "createdAt": "2026-11-24T15:37:20.932007",
      "updatedAt": "2026-11-25T07:56:25.438791"
    },
    {
      "id": 2430,
      "testId": "TC-BIR-UI-001",
      "title": "реальна форма, категорія, вибір ресурсу, залишки, постачальник, коментар, submit і повторний GET.",
      "description": "BattalionInternalRequestUiTest#createFiltersStockAndComment; Покриття: AC-03, AC-01, AC-02, AC-04, AC-06. Контракт користувача; фактичні результати публікуються окремим прогоном.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "Ізольовані батьківські локації, два батальйони, динамічні склади, scoped користувачі та ресурси; ERP dev.",
      "testData": null,
      "expectedResult": "реальна форма, категорія, вибір ресурсу, залишки, постачальник, коментар, submit і повторний GET.",
      "tags": "battalion,location-requests,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-BIR-UI-001"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-11-25T09:51:36",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1014,
      "acId": "AC-03",
      "featureDbId": 199,
      "featureId": "REQ-BAT-INTERNAL-REQUESTS",
      "featureTitle": "Запити на внутрішнє переміщення батальйонів",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "реальна форма, категорія, вибір ресурсу, залишки, постачальник, коментар, submit і повторний GET.",
          "expectedText": "Погоджені AC виконано; перевірити повторні GET, ізоляцію та cleanup."
        }
      ],
      "createdAt": "2026-11-24T15:37:27.343721",
      "updatedAt": "2026-11-25T07:56:32.06538"
    },
    {
      "id": 2431,
      "testId": "TC-BIR-UI-002",
      "title": "UI submit 11 із 10 не створює запиту.",
      "description": "BattalionInternalRequestUiTest#formRejectsAmountAboveSupplierStock; Покриття: AC-05. Контракт користувача; фактичні результати публікуються окремим прогоном.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "Ізольовані батьківські локації, два батальйони, динамічні склади, scoped користувачі та ресурси; ERP dev.",
      "testData": null,
      "expectedResult": "UI submit 11 із 10 не створює запиту.",
      "tags": "battalion,location-requests,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-BIR-UI-002"
      ],
      "parameterized": false,
      "executionStatus": "FAIL",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-11-25T09:39:57",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1016,
      "acId": "AC-05",
      "featureDbId": 199,
      "featureId": "REQ-BAT-INTERNAL-REQUESTS",
      "featureTitle": "Запити на внутрішнє переміщення батальйонів",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "UI submit 11 із 10 не створює запиту.",
          "expectedText": "Погоджені AC виконано; перевірити повторні GET, ізоляцію та cleanup."
        }
      ],
      "createdAt": "2026-11-24T15:37:33.721727",
      "updatedAt": "2026-11-25T07:56:38.804343"
    },
    {
      "id": 2432,
      "testId": "TC-BIR-UI-003",
      "title": "список, деталі, порожня причина блокує submit, відхилення з причиною й GET.",
      "description": "BattalionInternalRequestUiTest#incomingRequestCanBeDeclinedWithReason; Покриття: AC-07. Контракт користувача; фактичні результати публікуються окремим прогоном.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "Ізольовані батьківські локації, два батальйони, динамічні склади, scoped користувачі та ресурси; ERP dev.",
      "testData": null,
      "expectedResult": "список, деталі, порожня причина блокує submit, відхилення з причиною й GET.",
      "tags": "battalion,location-requests,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-BIR-UI-003"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-11-25T09:40:19",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1018,
      "acId": "AC-07",
      "featureDbId": 199,
      "featureId": "REQ-BAT-INTERNAL-REQUESTS",
      "featureTitle": "Запити на внутрішнє переміщення батальйонів",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "список, деталі, порожня причина блокує submit, відхилення з причиною й GET.",
          "expectedText": "Погоджені AC виконано; перевірити повторні GET, ізоляцію та cleanup."
        }
      ],
      "createdAt": "2026-11-24T15:37:40.112975",
      "updatedAt": "2026-11-25T07:56:45.574403"
    },
    {
      "id": 2433,
      "testId": "TC-BIR-UI-004",
      "title": "реальний перехід «Відправити», прив'язка ID та збережені рядки у формі переміщення.",
      "description": "BattalionInternalRequestUiTest#incomingRequestOpensShipmentWithSavedLines; Покриття: AC-07. Контракт користувача; фактичні результати публікуються окремим прогоном.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "Ізольовані батьківські локації, два батальйони, динамічні склади, scoped користувачі та ресурси; ERP dev.",
      "testData": null,
      "expectedResult": "реальний перехід «Відправити», прив'язка ID та збережені рядки у формі переміщення.",
      "tags": "battalion,location-requests,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-BIR-UI-004"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-11-25T09:46:51",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1018,
      "acId": "AC-07",
      "featureDbId": 199,
      "featureId": "REQ-BAT-INTERNAL-REQUESTS",
      "featureTitle": "Запити на внутрішнє переміщення батальйонів",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "реальний перехід «Відправити», прив'язка ID та збережені рядки у формі переміщення.",
          "expectedText": "Погоджені AC виконано; перевірити повторні GET, ізоляцію та cleanup."
        }
      ],
      "createdAt": "2026-11-24T15:37:46.422685",
      "updatedAt": "2026-11-25T07:56:52.299939"
    },
    {
      "id": 2434,
      "testId": "TC-BIR-UI-005",
      "title": "право location-request.read/create на власний склад без relocation.read повинно дозволяти побачити свої запити; окрема перевірка доступу до об'єднаного маршруту.",
      "description": "BattalionInternalRequestUiTest#requestOnlyPermissionsOpenRequestsTab; Покриття: AC-01, AC-07. Контракт користувача; фактичні результати публікуються окремим прогоном.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "Ізольовані батьківські локації, два батальйони, динамічні склади, scoped користувачі та ресурси; ERP dev.",
      "testData": null,
      "expectedResult": "право location-request.read/create на власний склад без relocation.read повинно дозволяти побачити свої запити; окрема перевірка доступу до об'єднаного маршруту.",
      "tags": "battalion,location-requests,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-BIR-UI-005"
      ],
      "parameterized": false,
      "executionStatus": "FAIL",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-11-25T09:41:07",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1012,
      "acId": "AC-01",
      "featureDbId": 199,
      "featureId": "REQ-BAT-INTERNAL-REQUESTS",
      "featureTitle": "Запити на внутрішнє переміщення батальйонів",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "право location-request.read/create на власний склад без relocation.read повинно дозволяти побачити свої запити; окрема перевірка доступу до об'єднаного маршруту.",
          "expectedText": "Погоджені AC виконано; перевірити повторні GET, ізоляцію та cleanup."
        }
      ],
      "createdAt": "2026-11-24T19:03:42.439651",
      "updatedAt": "2026-11-25T07:56:58.996483"
    }
  ],
  "verified": true
}
```
