# Documentation before update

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
    }
  ]
}
```
