# Звірка production TCM

```json
{
  "endpoint": "http://tcm.local",
  "feature": {
    "id": 210,
    "featureId": "REQ-MFG-RESP",
    "title": "Виробництво без горизонтальної прокрутки",
    "description": "CPMA-1263. Адаптивний інтерфейс серійного й несерійного виробництва та розбору.",
    "documentation": "# REQ-MFG-RESP — Виробництво без горизонтальної прокрутки\n\nCPMA-1263 охоплює серійне виробництво й розбір у журналі «Виробництво» та список «Несерійне виробництво». Джерела вимоги — запит від 4 грудня 2026 року та продуктова довідка «Виробництво» для CPMA-1263.\n\n## Критерії приймання\n\n- **AC-01.** У серійному виробництві широкий екран показує окремі колонки. У компактній таблиці номер партії доступний під продуктом, зміна — під локацією. На малому екрані дані запису та дозволені дії доступні в картці. Документ, журнал і запис не потребують горизонтальної прокрутки.\n- **AC-02.** У режимі «Розбір» широкий екран показує окремі колонки. У компактній таблиці номер партії доступний під ресурсом для розбору, зміна — під локацією. На малому екрані дані запису та дозволені дії доступні в картці. Документ, журнал і запис не потребують горизонтальної прокрутки.\n- **AC-03.** У несерійному виробництві широкий екран показує окремі колонки. У компактній таблиці кількість людей доступна під локацією, опис — під продуктом. На малому екрані дані запису та дозволені дії доступні в картці. Довга назва виробу не спричиняє горизонтальної прокрутки чи обрізання інших полів і дій.\n\n## Автоматизоване покриття\n\n- AC-01 → `TC-MFG-RESP-UI-001` → `ProductionResponsiveUiTest#productionAdaptsWithoutHorizontalScroll`.\n- AC-02 → `TC-MFG-RESP-UI-002` → `ProductionResponsiveUiTest#disassembleAdaptsWithoutHorizontalScroll`.\n- AC-03 → `TC-MFG-RESP-UI-003` → `ProductionResponsiveUiTest#nonSeriesAdaptsWithoutHorizontalScroll`.\n\nPlaywright змінює ширину в обох напрямках, зокрема на 2048, 1920, 1919, 1440, 1024, 1023, 769, 768, 767 і 375 CSS px. Числа задають точки тестування. Для 1920, 1919 і 1024 px макет залежить від фактичної доступної ширини контейнера. Автотести вимірюють переповнення документа та контейнерів запису, перевіряють видимість даних і дій, відкривають редагування власного запису без збереження й звіряють дані повторним API GET. Внутрішню прокрутку спільної смуги навігаційних вкладок фіксують як окреме вимірювання.\n\nФікстура використовує адміністратора, власні динамічні локації, ресурси, техкарти й записи. Перевірка верстки не змінює бізнес-стан. Створення фікстур виконується послідовно, сценарій перегонів для цього контракту не потрібний.\n",
    "module": "MFG",
    "priority": "HIGH",
    "status": "ACTIVE",
    "treeDepth": 1,
    "parentFeatureId": "REQ-MFG",
    "acceptanceCriteria": [
      {
        "id": 1118,
        "acId": "AC-01",
        "text": "У серійному виробництві широкий екран показує окремі колонки. У компактній таблиці номер партії доступний під продуктом, зміна — під локацією. На малому екрані дані запису та дозволені дії доступні в картці. Документ, журнал і запис не потребують горизонтальної прокрутки.",
        "featureDbId": 210,
        "featureId": "REQ-MFG-RESP",
        "featureTitle": "Виробництво без горизонтальної прокрутки",
        "testIds": [
          "TC-MFG-RESP-UI-001"
        ]
      },
      {
        "id": 1119,
        "acId": "AC-02",
        "text": "У режимі «Розбір» широкий екран показує окремі колонки. У компактній таблиці номер партії доступний під ресурсом для розбору, зміна — під локацією. На малому екрані дані запису та дозволені дії доступні в картці. Документ, журнал і запис не потребують горизонтальної прокрутки.",
        "featureDbId": 210,
        "featureId": "REQ-MFG-RESP",
        "featureTitle": "Виробництво без горизонтальної прокрутки",
        "testIds": [
          "TC-MFG-RESP-UI-002"
        ]
      },
      {
        "id": 1120,
        "acId": "AC-03",
        "text": "У несерійному виробництві широкий екран показує окремі колонки. У компактній таблиці кількість людей доступна під локацією, опис — під продуктом. На малому екрані дані запису та дозволені дії доступні в картці. Довга назва виробу не спричиняє горизонтальної прокрутки чи обрізання інших полів і дій.",
        "featureDbId": 210,
        "featureId": "REQ-MFG-RESP",
        "featureTitle": "Виробництво без горизонтальної прокрутки",
        "testIds": [
          "TC-MFG-RESP-UI-003"
        ]
      }
    ]
  },
  "cases": [
    {
      "id": 2640,
      "testId": "TC-MFG-RESP-UI-001",
      "title": "Серійне виробництво без горизонтальної прокрутки",
      "description": "CPMA-1263, ProductionResponsiveUiTest#productionAdaptsWithoutHorizontalScroll, docs/REQ-MFG-RESP.md.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ADMIN у dev ERP. Власна локація та власний запис, створені фікстурою.",
      "testData": "Серійний запис із техкартою та відомою партією",
      "expectedResult": "У серійному виробництві широкий екран показує окремі колонки. У компактній таблиці номер партії доступний під продуктом, зміна — під локацією. На малому екрані дані запису та дозволені дії доступні в картці. Документ, журнал і запис не потребують горизонтальної прокрутки.",
      "tags": "production,responsive,regression,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-MFG-RESP-UI-001"
      ],
      "parameterized": false,
      "executionStatus": "NOT_RUN",
      "executionStatusSource": "AUTO",
      "executionStatusAt": null,
      "executionStatusComment": null,
      "acceptanceCriterionId": 1118,
      "acId": "AC-01",
      "featureDbId": 210,
      "featureId": "REQ-MFG-RESP",
      "featureTitle": "Виробництво без горизонтальної прокрутки",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Відкрити потрібний журнал у власній локації.",
          "expectedText": "Видимий запис із контрольними даними."
        },
        {
          "stepOrder": 2,
          "actionText": "Змінити ширину від 2048 до 375 CSS px і назад, включно з компактним режимом і сусідніми точками переходів.",
          "expectedText": "У серійному виробництві широкий екран показує окремі колонки. У компактній таблиці номер партії доступний під продуктом, зміна — під локацією. На малому екрані дані запису та дозволені дії доступні в картці. Документ, журнал і запис не потребують горизонтальної прокрутки."
        },
        {
          "stepOrder": 3,
          "actionText": "На 375 CSS px відкрити редагування власного запису, звірити URL і дані повторним API GET.",
          "expectedText": "Відкрито відповідний запис. Збережені дані залишилися без змін."
        }
      ],
      "createdAt": "2026-12-04T10:34:03.794475",
      "updatedAt": "2026-12-04T10:44:07.563686"
    },
    {
      "id": 2641,
      "testId": "TC-MFG-RESP-UI-002",
      "title": "Журнал розбору без горизонтальної прокрутки",
      "description": "CPMA-1263, ProductionResponsiveUiTest#disassembleAdaptsWithoutHorizontalScroll, docs/REQ-MFG-RESP.md.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ADMIN у dev ERP. Власна локація та власний запис, створені фікстурою.",
      "testData": "Запис розбору з відомою партією",
      "expectedResult": "У режимі «Розбір» широкий екран показує окремі колонки. У компактній таблиці номер партії доступний під ресурсом для розбору, зміна — під локацією. На малому екрані дані запису та дозволені дії доступні в картці. Документ, журнал і запис не потребують горизонтальної прокрутки.",
      "tags": "production,responsive,regression,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-MFG-RESP-UI-002"
      ],
      "parameterized": false,
      "executionStatus": "NOT_RUN",
      "executionStatusSource": "AUTO",
      "executionStatusAt": null,
      "executionStatusComment": null,
      "acceptanceCriterionId": 1119,
      "acId": "AC-02",
      "featureDbId": 210,
      "featureId": "REQ-MFG-RESP",
      "featureTitle": "Виробництво без горизонтальної прокрутки",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Відкрити потрібний журнал у власній локації.",
          "expectedText": "Видимий запис із контрольними даними."
        },
        {
          "stepOrder": 2,
          "actionText": "Змінити ширину від 2048 до 375 CSS px і назад, включно з компактним режимом і сусідніми точками переходів.",
          "expectedText": "У режимі «Розбір» широкий екран показує окремі колонки. У компактній таблиці номер партії доступний під ресурсом для розбору, зміна — під локацією. На малому екрані дані запису та дозволені дії доступні в картці. Документ, журнал і запис не потребують горизонтальної прокрутки."
        },
        {
          "stepOrder": 3,
          "actionText": "На 375 CSS px відкрити редагування власного запису, звірити URL і дані повторним API GET.",
          "expectedText": "Відкрито відповідний запис. Збережені дані залишилися без змін."
        }
      ],
      "createdAt": "2026-12-04T10:34:04.212104",
      "updatedAt": "2026-12-04T10:44:08.044589"
    },
    {
      "id": 2642,
      "testId": "TC-MFG-RESP-UI-003",
      "title": "Несерійне виробництво без горизонтальної прокрутки",
      "description": "CPMA-1263, ProductionResponsiveUiTest#nonSeriesAdaptsWithoutHorizontalScroll, docs/REQ-MFG-RESP.md.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ADMIN у dev ERP. Власна локація та власний запис, створені фікстурою.",
      "testData": "Несерійний запис із довгою назвою, описом, людьми й сировиною",
      "expectedResult": "У несерійному виробництві широкий екран показує окремі колонки. У компактній таблиці кількість людей доступна під локацією, опис — під продуктом. На малому екрані дані запису та дозволені дії доступні в картці. Довга назва виробу не спричиняє горизонтальної прокрутки чи обрізання інших полів і дій.",
      "tags": "production,responsive,regression,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-MFG-RESP-UI-003"
      ],
      "parameterized": false,
      "executionStatus": "NOT_RUN",
      "executionStatusSource": "AUTO",
      "executionStatusAt": null,
      "executionStatusComment": null,
      "acceptanceCriterionId": 1120,
      "acId": "AC-03",
      "featureDbId": 210,
      "featureId": "REQ-MFG-RESP",
      "featureTitle": "Виробництво без горизонтальної прокрутки",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Відкрити потрібний журнал у власній локації.",
          "expectedText": "Видимий запис із контрольними даними."
        },
        {
          "stepOrder": 2,
          "actionText": "Змінити ширину від 2048 до 375 CSS px і назад, включно з компактним режимом і сусідніми точками переходів.",
          "expectedText": "У несерійному виробництві широкий екран показує окремі колонки. У компактній таблиці кількість людей доступна під локацією, опис — під продуктом. На малому екрані дані запису та дозволені дії доступні в картці. Довга назва виробу не спричиняє горизонтальної прокрутки чи обрізання інших полів і дій."
        },
        {
          "stepOrder": 3,
          "actionText": "На 375 CSS px відкрити редагування власного запису, звірити URL і дані повторним API GET.",
          "expectedText": "Відкрито відповідний запис. Збережені дані залишилися без змін."
        }
      ],
      "createdAt": "2026-12-04T10:34:04.649024",
      "updatedAt": "2026-12-04T10:44:08.605105"
    }
  ],
  "run": {
    "id": 470,
    "name": "AUTO AUTO CPMA-1263 — Виробництво без горизонтальної прокрутки — cpma-1263-dev-20261204-r3",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 104,
    "testPlanName": "AUTO TP REQ-MFG-RESP",
    "startedAt": "2026-12-04T10:44:08.853561",
    "completedAt": "2026-12-04T10:44:09.011195",
    "createdAt": "2026-12-04T10:44:08.853656",
    "items": [
      {
        "id": 20953,
        "testId": "TC-MFG-RESP-UI-001",
        "title": "Серійне виробництво без горизонтальної прокрутки",
        "status": "FAIL",
        "actualResult": "Multiple Failures (2 failures)\n-- failure 1 --\n[Горизонтальне переповнення на 769 px] \nExpecting empty but was: [\"DIV: scrollWidth=568, clientWidth=497\",\n    \"DIV: scrollWidth=580, clientWidth=521\",\n    \"DIV: scrollWidth=580, clientWidth=521\",\n    \"DIV: scrollWidth=580, clientWidth=521\",\n    \"sidebar-inset: scrollWidth=580, clientWidth=521\",\n    \"sidebar-wrapper: scrollWidth=828, clientWidth=769\",\n    \"DIV: scrollWidth=828, clientWidth=769\",\n    \"BODY: scrollWidth=828, clientWidth=769\",\n    \"HTML: scrollWidth=828, clientWidth=769\",\n    \"BUTTON Експорт в Excel: right=828, limit=769, left=669, limit=0\"]\nat ProductionResponsiveUiTest.lambda$verifyJournal$3(ProductionResponsiveUiTest.java:132)\n-- failure 2 --\n[Горизонтальне переповнення на 768 px] \nExpecting empty but was: [\"DIV: scrollWidth=568, clientWidth=496\",\n    \"DIV: scrollWidth=580, clientWidth=520\",\n    \"DIV: scrollWidth=580, clientWidth=520\",\n    \"DIV: scrollWidth=580, clientWidth=520\",\n    \"sidebar-inset: scrollWidth=580, clientWidth=520\",\n    \"sidebar-wrapper: scrollWidth=828, clientWidth=768\",\n    \"DIV: scrollWidth=828, clientWidth=768\",\n    \"BODY: scrollWidth=828, clientWidth=768\",\n    \"HTML: scrollWidth=828, clientWidth=768\",\n    \"BUTTON Експорт в Excel: right=828, limit=768, left=669, limit=0\"]\nat ProductionResponsiveUiTest.lambda$verifyJournal$3(ProductionResponsiveUiTest.java:132)",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-MFG-RESP-UI-001",
        "executedAt": "2026-12-04T12:43:14"
      },
      {
        "id": 20954,
        "testId": "TC-MFG-RESP-UI-002",
        "title": "Журнал розбору без горизонтальної прокрутки",
        "status": "FAIL",
        "actualResult": "Multiple Failures (2 failures)\n-- failure 1 --\n[Горизонтальне переповнення на 769 px] \nExpecting empty but was: [\"DIV: scrollWidth=568, clientWidth=497\",\n    \"DIV: scrollWidth=580, clientWidth=521\",\n    \"DIV: scrollWidth=580, clientWidth=521\",\n    \"DIV: scrollWidth=580, clientWidth=521\",\n    \"sidebar-inset: scrollWidth=580, clientWidth=521\",\n    \"sidebar-wrapper: scrollWidth=828, clientWidth=769\",\n    \"DIV: scrollWidth=828, clientWidth=769\",\n    \"BODY: scrollWidth=828, clientWidth=769\",\n    \"HTML: scrollWidth=828, clientWidth=769\",\n    \"BUTTON Експорт в Excel: right=828, limit=769, left=669, limit=0\"]\nat ProductionResponsiveUiTest.lambda$verifyJournal$3(ProductionResponsiveUiTest.java:132)\n-- failure 2 --\n[Горизонтальне переповнення на 768 px] \nExpecting empty but was: [\"DIV: scrollWidth=568, clientWidth=496\",\n    \"DIV: scrollWidth=580, clientWidth=520\",\n    \"DIV: scrollWidth=580, clientWidth=520\",\n    \"DIV: scrollWidth=580, clientWidth=520\",\n    \"sidebar-inset: scrollWidth=580, clientWidth=520\",\n    \"sidebar-wrapper: scrollWidth=828, clientWidth=768\",\n    \"DIV: scrollWidth=828, clientWidth=768\",\n    \"BODY: scrollWidth=828, clientWidth=768\",\n    \"HTML: scrollWidth=828, clientWidth=768\",\n    \"BUTTON Експорт в Excel: right=828, limit=768, left=669, limit=0\"]\nat ProductionResponsiveUiTest.lambda$verifyJournal$3(ProductionResponsiveUiTest.java:132)",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-MFG-RESP-UI-002",
        "executedAt": "2026-12-04T12:42:51"
      },
      {
        "id": 20955,
        "testId": "TC-MFG-RESP-UI-003",
        "title": "Несерійне виробництво без горизонтальної прокрутки",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-MFG-RESP-UI-003",
        "executedAt": "2026-12-04T12:43:05"
      }
    ]
  },
  "importResponse": {
    "runId": 470,
    "matched": 3,
    "created": 3,
    "updated": 0,
    "skippedManual": 0,
    "skippedOutOfScope": 0,
    "unmatched": [],
    "outOfScope": []
  }
}
```
