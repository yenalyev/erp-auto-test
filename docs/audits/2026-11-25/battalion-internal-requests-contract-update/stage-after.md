# Documentation update verified

```json
{
  "endpoint": "http://localhost:18100",
  "feature": {
    "id": 199,
    "featureId": "REQ-BAT-INTERNAL-REQUESTS",
    "title": "Запити на внутрішнє переміщення батальйонів",
    "description": "Scoped права, межі батальйону, ресурси й залишки, кількість, коментарі та відповідь на запит.",
    "documentation": "# REQ-BAT-INTERNAL-REQUESTS — Внутрішні запити батальйонів\n\nДжерело: опис користувача від 2026-11-24 та явне уточнення від 2026-11-25.\nСередовище ERP: dev. Для кількості запиту діє уточнення від 2026-11-25.\nПродуктовий код не змінюємо. Технічна передумова поточного UI: capability\n`LOCATION_REQUESTS` на корені групи; це не замінює перевірку меж батальйону.\n\n## Критерії приймання\n\n- **AC-01:** Користувач із наданим правом створює запити свого складу батальйону. Дозволене окреме право або спільне з цукрарнею. Без права створення API відмовляє; право на іншу локацію не дає доступу до запиту.\n- **AC-02:** Для вибраного запитувача постачальники й джерела залишків належать тому самому батальйону. Зміна запитувача оновлює вибір. Прямий payload між батальйонами відхиляється атомарно.\n- **AC-03:** Відбір ресурсів за категорією працює в реальній формі; ресурс іншої категорії не потрапляє у відфільтровані результати.\n- **AC-04:** Форма показує власний залишок, вільний залишок постачальника та кількість замовлення. Значення відповідають API і не включають інший батальйон.\n- **AC-05:** Запит можна створити з додатною кількістю, більшою за поточний залишок постачальника. Попередження про перевищення залишку є інформаційним і не блокує збереження. Зменшення залишку після підготовки payload саме по собі не блокує створення запиту. Нуль і від'ємна кількість відхиляються без часткового збереження. Створення запиту не змінює фізичні залишки.\n- **AC-06:** Початковий коментар і подальші коментарі зберігаються та повторно читаються сторонами запиту.\n- **AC-07:** Користувач із правом бачить створені вхідні/вихідні запити та може відправити переміщення за запитом або відхилити його з непорожньою причиною. Стани й причина зберігаються; прийняте отримання змінює лише залишки сторін на точну кількість.\n- **AC-08:** Одночасні сумісні запити мають різні ID і не змінюють фізичний залишок. Конкурентні відправлення зі спільного залишку не спричиняють подвійного списання, від'ємного залишку чи часткового збереження. Контрольні ресурси й інший батальйон не змінюються.\n\n## Заплановане покриття\n\n- **TC-BIR-API-001 [AC-01]:** `BattalionInternalRequestApiTest#creationPermissionIsScoped` — scoped create/read, відмова без create та на чужому складі.\n- **TC-BIR-API-002 [AC-02]:** `BattalionInternalRequestApiTest#suppliersAndSourcesStayInBattalion` — список, джерела, зворотний вибір батальйону, заборона міжбатальйонного batch.\n- **TC-BIR-API-003 [AC-04]:** `BattalionInternalRequestApiTest#stockIsVisibleWithoutSupplierInventoryGrant` — власні 3, постачальник 10, сторонні 99; прямий inventory постачальника заборонений.\n- **TC-BIR-API-004 [AC-06, AC-07]:** `BattalionInternalRequestApiTest#commentsAndListsPersist` — реальний batch, note як коментар, наступний коментар, обидва списки й ізоляція стороннього користувача.\n- **TC-BIR-API-005 [AC-05]:** `BattalionInternalRequestApiTest#invalidAndStaleAmountsAreAtomic` — -1/0 відхиляються без нового запису; 11 при залишку 10 та підготовлений payload на 7 після зменшення 10→2 зберігаються з повторним GET; фізичні залишки незмінні. Поточні assertions методу потребують адаптації до уточнення від 2026-11-25.\n- **TC-BIR-API-006 [AC-07]:** `BattalionInternalRequestApiTest#declineNeedsReasonAndResponderPermission` — порожня причина, чужий/неповноважний actor, валідне відхилення і GET.\n- **TC-BIR-API-007 [AC-07]:** `BattalionInternalRequestApiTest#shipAndReceiveChangeOnlyParticipantStock` — відправлення з locationRequestId, підтвердження отримання, точні дельти та контроль.\n- **TC-BIR-API-008 [AC-08]:** `BattalionInternalRequestApiTest#concurrentCompatibleRequestsKeepDistinctIds` — barrier, перекриття, GET обох запитів, Δstock=0.\n- **TC-BIR-API-009 [AC-08]:** `BattalionInternalRequestApiTest#concurrentShipmentsCannotOverspendStock` — два запити по 7 зі спільних 10, barrier, рівно одне успішне відправлення і залишок 3.\n- **TC-BIR-UI-001 [AC-03, AC-01, AC-02, AC-04, AC-06]:** `BattalionInternalRequestUiTest#createFiltersStockAndComment` — реальна форма, категорія, вибір ресурсу, залишки, постачальник, коментар, submit і повторний GET.\n- **TC-BIR-UI-002 [AC-05]:** `BattalionInternalRequestUiTest#formRejectsAmountAboveSupplierStock` — UI показує неблокуюче попередження при 11 із 10, дозволяє створити запит і зберігає кількість 11; результат перевіряється повторним GET, фізичні залишки незмінні. Назва й assertions методу потребують адаптації до уточнення від 2026-11-25.\n- **TC-BIR-UI-003 [AC-07]:** `BattalionInternalRequestUiTest#incomingRequestCanBeDeclinedWithReason` — список, деталі, порожня причина блокує submit, відхилення з причиною й GET.\n- **TC-BIR-UI-004 [AC-07]:** `BattalionInternalRequestUiTest#incomingRequestOpensShipmentWithSavedLines` — реальний перехід «Відправити», прив'язка ID та збережені рядки у формі переміщення.\n- **TC-BIR-UI-005 [AC-01, AC-07]:** `BattalionInternalRequestUiTest#requestOnlyPermissionsOpenRequestsTab` — право location-request.read/create на власний склад без relocation.read повинно дозволяти побачити свої запити; окрема перевірка доступу до об'єднаного маршруту.\n\nДо виконання всі сценарії позначені запланованими. Наявність коду не є PASS.\nДля TC-BIR-API-005 та TC-BIR-UI-002 документацію оновлено за новим контрактом;\nісторичні FAIL відображають попередні очікування. Нового прогону за уточненим\nконтрактом немає; PASS не присвоюється на підставі самого уточнення.\nРегресія: framework suite, повнота regression.xml, існуючий battalion-relocation-access.\nСумісність цукрарні потребує окремої динамічної групи; сценарії двох груп перевіряють\nтой самий механізм, але не доводять повний legacy-flow цукрарні.\n\n## Ризик перегонів\n\nСтворення запиту не має змінювати фізичні залишки. Відправлення змінює\nспільний складський стан, тому два конкурентні сценарії обов'язкові.\nПідтверджується перекриття клієнтських викликів; перекриття транзакцій БД\nне можна довести лише клієнтськими часовими мітками.\n\n## Звіти виконання\n\n- [Фінальне зведення 25 листопада](audits/2026-11-25/battalion-internal-requests-r1/report.md).\n- [Попередні спроби 24 листопада](audits/2026-11-24/battalion-internal-requests-r1/report.md).\n\n## Уточнення контракту від 2026-11-25\n\nКористувач погодив поведінку «Запит на переміщення можна створити з кількістю,\nбільшою за залишок постачальника» як очікувану. Це уточнення має пріоритет\nнад початковою вимогою блокувати перевищення. Спостереження 11 при залишку\n10 та payload на 7 після зменшення залишку до 2 не є дефектами кількості.\nПравила фактичного відправлення й захист від подвійного списання залишаються\nвизначеними AC-07/AC-08.\n\n[Фіксація рішення та синхронізації TCM](audits/2026-11-25/battalion-internal-requests-contract-update/report.md).\n",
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
        "text": "Запит можна створити з додатною кількістю, більшою за поточний залишок постачальника. Попередження про перевищення залишку є інформаційним і не блокує збереження. Зменшення залишку після підготовки payload саме по собі не блокує створення запиту. Нуль і від'ємна кількість відхиляються без часткового збереження. Створення запиту не змінює фізичні залишки.",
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
      "title": "Додатний запит понад залишок і підготовлений payload дозволені; нуль та від’ємна кількість відхиляються",
      "description": "BattalionInternalRequestApiTest#invalidAndStaleAmountsAreAtomic; Покриття: AC-05. Уточнення користувача від 2026-11-25: перевищення залишку постачальника дозволене. Історичний FAIL отримано за попереднім контрактом і не є чинним дефектом кількості. Наявний runnable автотест пов’язаний зі стабільним automation ID, але його assertions ще потребують адаптації; нового прогону за уточненим контрактом немає.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "Ізольовані батьківські локації, два батальйони, динамічні склади, scoped користувачі та ресурси; ERP dev.",
      "testData": null,
      "expectedResult": "Кількості -1 і 0 відхиляються без нового запису. Кількість 11 при залишку 10 та payload на 7 після зменшення залишку 10→2 зберігаються; повторний GET підтверджує точну кількість. Створення запиту не змінює фізичні залишки.",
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
          "actionText": "За залишку постачальника 10 надіслати окремі batch-запити з кількістю -1 та 0.",
          "expectedText": "Відмова валідації; нові запити не створені, залишки незмінні."
        },
        {
          "stepOrder": 2,
          "actionText": "Створити запит із кількістю 11 при залишку постачальника 10; повторно прочитати створений запис.",
          "expectedText": "Запит збережено з кількістю 11; фізичні залишки незмінні."
        },
        {
          "stepOrder": 3,
          "actionText": "Підготувати payload на 7 при залишку 10, зменшити залишок до 2 та надіслати підготовлений payload. Повторити GET.",
          "expectedText": "Запит збережено з кількістю 7; нестача залишку сама по собі не блокує створення, залишок залишається 2."
        }
      ],
      "createdAt": "2026-11-24T15:36:55.394515",
      "updatedAt": "2026-11-25T08:23:26.571868"
    },
    {
      "id": 2431,
      "testId": "TC-BIR-UI-002",
      "title": "UI дозволяє створити запит понад залишок із неблокуючим попередженням",
      "description": "BattalionInternalRequestUiTest#formRejectsAmountAboveSupplierStock; Покриття: AC-05. Уточнення користувача від 2026-11-25: перевищення залишку постачальника дозволене. Історичний FAIL отримано за попереднім контрактом і не є чинним дефектом кількості. Наявний runnable автотест пов’язаний зі стабільним automation ID, але його assertions ще потребують адаптації; нового прогону за уточненим контрактом немає. Назва методу також відображає попередні очікування.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "Ізольовані батьківські локації, два батальйони, динамічні склади, scoped користувачі та ресурси; ERP dev.",
      "testData": null,
      "expectedResult": "При кількості 11 і залишку постачальника 10 видно інформаційне попередження; створення доступне. Після submit запит з кількістю 11 збережено й підтверджено повторним GET; фізичні залишки незмінні.",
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
          "actionText": "Відкрити створення запиту для свого складу, обрати ресурс і потребу 11 при залишку постачальника 10.",
          "expectedText": "Форма показує актуальні залишки."
        },
        {
          "stepOrder": 2,
          "actionText": "Перейти до вибору джерела й вказати 11 у полі «Запитати» постачальника із залишком 10.",
          "expectedText": "Попередження «більше, ніж вільно» є інформаційним; створення запиту доступне."
        },
        {
          "stepOrder": 3,
          "actionText": "Натиснути «Створити запит» та повторно прочитати створений запис.",
          "expectedText": "Запит збережено з кількістю 11, фізичні залишки сторін незмінні."
        }
      ],
      "createdAt": "2026-11-24T15:37:33.721727",
      "updatedAt": "2026-11-25T08:23:28.778161"
    }
  ],
  "verified": true,
  "executionStatusesUnchanged": true,
  "automationLinksUnchanged": true,
  "historicalExecutionUnchanged": [
    {
      "id": 460,
      "executionUnchanged": true,
      "execution": {
        "metadata": {
          "id": 460,
          "status": "COMPLETED",
          "environment": "dev",
          "startedAt": "2026-11-25T07:40:04.004557",
          "completedAt": "2026-11-25T07:40:04.734143",
          "createdAt": "2026-11-25T07:40:04.004942"
        },
        "items": [
          {
            "id": 22454,
            "testId": "TC-BIR-API-001",
            "status": "PASS",
            "executedAt": "2026-11-25T09:36:21"
          },
          {
            "id": 22455,
            "testId": "TC-BIR-API-002",
            "status": "PASS",
            "executedAt": "2026-11-25T09:38:19"
          },
          {
            "id": 22456,
            "testId": "TC-BIR-API-003",
            "status": "PASS",
            "executedAt": "2026-11-25T09:38:02"
          },
          {
            "id": 22457,
            "testId": "TC-BIR-API-004",
            "status": "PASS",
            "executedAt": "2026-11-25T09:35:24"
          },
          {
            "id": 22458,
            "testId": "TC-BIR-API-005",
            "status": "FAIL",
            "executedAt": "2026-11-25T09:37:07"
          },
          {
            "id": 22459,
            "testId": "TC-BIR-API-006",
            "status": "PASS",
            "executedAt": "2026-11-25T09:36:42"
          },
          {
            "id": 22460,
            "testId": "TC-BIR-API-007",
            "status": "PASS",
            "executedAt": "2026-11-25T09:37:42"
          },
          {
            "id": 22461,
            "testId": "TC-BIR-API-008",
            "status": "PASS",
            "executedAt": "2026-11-25T09:35:35"
          },
          {
            "id": 22462,
            "testId": "TC-BIR-API-009",
            "status": "PASS",
            "executedAt": "2026-11-25T09:35:57"
          }
        ]
      }
    },
    {
      "id": 462,
      "executionUnchanged": true,
      "execution": {
        "metadata": {
          "id": 462,
          "status": "COMPLETED",
          "environment": "dev",
          "startedAt": "2026-11-25T07:43:24.778417",
          "completedAt": "2026-11-25T07:43:25.232603",
          "createdAt": "2026-11-25T07:43:24.77876"
        },
        "items": [
          {
            "id": 22477,
            "testId": "TC-BIR-UI-001",
            "status": "FAIL",
            "executedAt": "2026-11-25T09:39:27"
          },
          {
            "id": 22478,
            "testId": "TC-BIR-UI-002",
            "status": "FAIL",
            "executedAt": "2026-11-25T09:39:57"
          },
          {
            "id": 22479,
            "testId": "TC-BIR-UI-003",
            "status": "PASS",
            "executedAt": "2026-11-25T09:40:19"
          },
          {
            "id": 22480,
            "testId": "TC-BIR-UI-004",
            "status": "FAIL",
            "executedAt": "2026-11-25T09:40:40"
          },
          {
            "id": 22481,
            "testId": "TC-BIR-UI-005",
            "status": "FAIL",
            "executedAt": "2026-11-25T09:41:07"
          }
        ]
      }
    }
  ],
  "newRunCreated": false,
  "testsExecuted": false,
  "note": "Run items display the current test-case title after documentation changes. Compare execution fields to the original saved run, excluding the updated definition/title."
}
```
