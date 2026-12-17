# Verified TCM definitions

```json
{
  "endpoint": "http://localhost:18100",
  "feature": {
    "id": 151,
    "featureId": "REQ-CPMA-1272",
    "title": "CPMA-1272 — прибрати дубль номера та опційний бейдж у Отримано",
    "description": "Контракт користувача 11.12.2026: не відображати № від комірника та бейдж Опційно у журналі Отримано.",
    "documentation": "# CPMA-1272 — журнал «Отримано»\n\nДжерело контракту: запит користувача 11.12.2026: не відображати «№ від комірника» (номер уже відображається) та бейдж «Опційно».\n\n## Вимоги та покриття\n\n- **AC-01.** У журналі «Отримано» немає дубльованого підпису/блоку «№ від комірника». Основний номер накладної залишається видимим. Перевірити рядки з документом і без нього, ширини 1920, 1280, 768 та 375 px і повторне завантаження.\n- **AC-02.** У журналі «Отримано» відсутній бейдж опційних документів («Опційно», а також реалізований варіант «Опційна»). Перевірити OPTIONAL без зв’язків і з частковим зв’язком; доступ до документів та посилання на накладну зберігаються. Інші статуси документів не приховуються.\n\nОчікування стосуються журналу, включно з розгорнутими подробицями рядка. Статуси API, фільтр «Документи» та діалог документів не змінюються цією вимогою. ADMIN працює лише з динамічно створеними локаціями. Матриця ролей не розширюється: зміна не зачіпає права.\n\n## Автотести\n\n- AC-01 → TC-CPMA-1272-UI-001 → `ReceivedJournalAppearanceUiTest.keeperNumberIsNotRepeated` — заплановано.\n- AC-02 → TC-CPMA-1272-UI-002 → `ReceivedJournalAppearanceUiTest.optionalBadgeIsHiddenAndDocumentsRemainAccessible` — заплановано.\n- AC-02, суміжна регресія → TC-CPMA-1272-UI-003 → `ReceivedJournalAppearanceUiTest.coveredBadgeAndInvoiceLinkRemainVisible` — заплановано.\n\nФікстура створює власні parent/recipient/supplier/service, два ресурси, три надходження: OPTIONAL без документів, OPTIONAL із частковим покриттям і COVERED. API підтверджує передумови та незмінність накладних, надходжень і залишків після UI-дій. Cleanup скасовує власні накладні, видаляє надходження, архівує ресурси й локації та перевіряє результат повторним GET.\n\nRace condition не є ризиком зміни відображення: UI-перевірки не зберігають і не змінюють бізнес-дані. Підготовка stock через API — лише arrange.\n\nПідтримувані suites: `relocations`, `ui`, `regression`. Вузький запуск: група `cpma-1272` у suite `relocations`. Результати й докази зберігаються окремо від цього контракту в `docs/audits/2026-12-11/cpma-1272-r1/`.\n",
    "module": "CPMA",
    "priority": "MEDIUM",
    "status": "ACTIVE",
    "treeDepth": 0,
    "parentFeatureId": null,
    "acceptanceCriteria": [
      {
        "id": 722,
        "acId": "AC-01",
        "text": "У журналі «Отримано» немає дубльованого підпису/блоку «№ від комірника». Основний номер накладної залишається видимим. Перевірити рядки з документом і без нього, ширини 1920, 1280, 768 та 375 px і повторне завантаження.",
        "featureDbId": 151,
        "featureId": "REQ-CPMA-1272",
        "featureTitle": "CPMA-1272 — прибрати дубль номера та опційний бейдж у Отримано",
        "testIds": [
          "TC-CPMA-1272-UI-001"
        ]
      },
      {
        "id": 723,
        "acId": "AC-02",
        "text": "У журналі «Отримано» відсутній бейдж опційних документів («Опційно», а також реалізований варіант «Опційна»). Перевірити OPTIONAL без зв’язків і з частковим зв’язком; доступ до документів та посилання на накладну зберігаються. Інші статуси документів не приховуються.",
        "featureDbId": 151,
        "featureId": "REQ-CPMA-1272",
        "featureTitle": "CPMA-1272 — прибрати дубль номера та опційний бейдж у Отримано",
        "testIds": [
          "TC-CPMA-1272-UI-002",
          "TC-CPMA-1272-UI-003"
        ]
      }
    ]
  },
  "cases": [
    {
      "id": 1681,
      "testId": "TC-CPMA-1272-UI-001",
      "title": "Основний номер без дубльованого № від комірника",
      "description": "src/test/java/com/erp/tests/ui/ReceivedJournalAppearanceUiTest.java#keeperNumberIsNotRepeated",
      "priority": "MEDIUM",
      "severity": "MINOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ADMIN; власні динамічні parent/recipient/supplier/service, два ресурси; OPTIONAL без зв’язків, OPTIONAL із частковим покриттям, COVERED.",
      "testData": null,
      "expectedResult": "Основний номер видимий; дубльований підпис № від комірника відсутній; API snapshot і залишки незмінні.",
      "tags": "cpma-1272,received-journal,dev",
      "author": "ai-mcp",
      "jiraIssueKey": "CPMA-1272",
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-CPMA-1272-UI-001"
      ],
      "parameterized": false,
      "executionStatus": "NOT_RUN",
      "executionStatusSource": "AUTO",
      "executionStatusAt": null,
      "executionStatusComment": null,
      "acceptanceCriterionId": 722,
      "acId": "AC-01",
      "featureDbId": 151,
      "featureId": "REQ-CPMA-1272",
      "featureTitle": "CPMA-1272 — прибрати дубль номера та опційний бейдж у Отримано",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Відкрити Отримано на 1920/1280/768/375 px; перевірити три власні рядки та подробиці, повторити після reload.",
          "expectedText": "Основний номер видимий; дубльований підпис № від комірника відсутній; API snapshot і залишки незмінні."
        }
      ],
      "createdAt": "2026-12-11T10:53:18.382237",
      "updatedAt": "2026-12-11T10:55:49.305761"
    },
    {
      "id": 1682,
      "testId": "TC-CPMA-1272-UI-002",
      "title": "OPTIONAL без бейджа зі збереженням доступу до документів",
      "description": "src/test/java/com/erp/tests/ui/ReceivedJournalAppearanceUiTest.java#optionalBadgeIsHiddenAndDocumentsRemainAccessible",
      "priority": "MEDIUM",
      "severity": "MINOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ADMIN; власні динамічні parent/recipient/supplier/service, два ресурси; OPTIONAL без зв’язків, OPTIONAL із частковим покриттям, COVERED.",
      "testData": null,
      "expectedResult": "Бейдж Опційно/Опційна відсутній у журналі; меню Деталі доступне; посилання частково зіставленої накладної збережене.",
      "tags": "cpma-1272,received-journal,dev",
      "author": "ai-mcp",
      "jiraIssueKey": "CPMA-1272",
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-CPMA-1272-UI-002"
      ],
      "parameterized": false,
      "executionStatus": "NOT_RUN",
      "executionStatusSource": "AUTO",
      "executionStatusAt": null,
      "executionStatusComment": null,
      "acceptanceCriterionId": 723,
      "acId": "AC-02",
      "featureDbId": 151,
      "featureId": "REQ-CPMA-1272",
      "featureTitle": "CPMA-1272 — прибрати дубль номера та опційний бейдж у Отримано",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "OPTIONAL без зв’язків і з частковим покриттям: відкрити Отримано, подробиці та меню документів на чотирьох ширинах.",
          "expectedText": "Бейдж Опційно/Опційна відсутній у журналі; меню Деталі доступне; посилання частково зіставленої накладної збережене."
        }
      ],
      "createdAt": "2026-12-11T10:53:22.627805",
      "updatedAt": "2026-12-11T10:55:53.550985"
    },
    {
      "id": 1683,
      "testId": "TC-CPMA-1272-UI-003",
      "title": "COVERED зберігає статус і посилання накладної",
      "description": "src/test/java/com/erp/tests/ui/ReceivedJournalAppearanceUiTest.java#coveredBadgeAndInvoiceLinkRemainVisible",
      "priority": "MEDIUM",
      "severity": "MINOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ADMIN; власні динамічні parent/recipient/supplier/service, два ресурси; OPTIONAL без зв’язків, OPTIONAL із частковим покриттям, COVERED.",
      "testData": null,
      "expectedResult": "Статус Закрито за документами та правильне посилання видимі; відкривається та сама накладна; API і stock незмінні.",
      "tags": "cpma-1272,received-journal,dev",
      "author": "ai-mcp",
      "jiraIssueKey": "CPMA-1272",
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-CPMA-1272-UI-003"
      ],
      "parameterized": false,
      "executionStatus": "NOT_RUN",
      "executionStatusSource": "AUTO",
      "executionStatusAt": null,
      "executionStatusComment": null,
      "acceptanceCriterionId": 723,
      "acId": "AC-02",
      "featureDbId": 151,
      "featureId": "REQ-CPMA-1272",
      "featureTitle": "CPMA-1272 — прибрати дубль номера та опційний бейдж у Отримано",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Відкрити власний COVERED рядок на 1920/1280/768/375 px та його подробиці; перейти за посиланням накладної.",
          "expectedText": "Статус Закрито за документами та правильне посилання видимі; відкривається та сама накладна; API і stock незмінні."
        }
      ],
      "createdAt": "2026-12-11T10:53:26.82228",
      "updatedAt": "2026-12-11T10:55:57.931892"
    }
  ],
  "result": {
    "baseUrl": "http://localhost:18100",
    "feature": {
      "created": false,
      "updated": true
    },
    "acceptanceCriteria": {
      "created": [],
      "updated": [
        "AC-01",
        "AC-02"
      ]
    },
    "testCases": {
      "created": [],
      "updated": [
        "TC-CPMA-1272-UI-001",
        "TC-CPMA-1272-UI-002",
        "TC-CPMA-1272-UI-003"
      ]
    },
    "verification": {
      "featureId": "REQ-CPMA-1272",
      "parentFeatureId": null,
      "status": "ACTIVE",
      "documentationLength": 2082,
      "documentationSha256": "f284009611a250eecba12d8e5472d25728af953c43c41a419bfb85cbb89f78e9",
      "sourceDocumentationSha256": "f284009611a250eecba12d8e5472d25728af953c43c41a419bfb85cbb89f78e9",
      "requiredAcPresent": true,
      "managedAcCount": 2,
      "managedCaseCount": 3,
      "automatedCaseCount": 3,
      "manualCaseCount": 0,
      "allCasesPresent": true,
      "documentationMatchesSource": true,
      "testCases": {
        "TC-CPMA-1272-UI-001": {
          "featureId": "REQ-CPMA-1272",
          "acId": "AC-01",
          "status": "ACTIVE",
          "apiAutomationIds": [],
          "uiAutomationIds": [
            "TC-CPMA-1272-UI-001"
          ],
          "stepCount": 1
        },
        "TC-CPMA-1272-UI-002": {
          "featureId": "REQ-CPMA-1272",
          "acId": "AC-02",
          "status": "ACTIVE",
          "apiAutomationIds": [],
          "uiAutomationIds": [
            "TC-CPMA-1272-UI-002"
          ],
          "stepCount": 1
        },
        "TC-CPMA-1272-UI-003": {
          "featureId": "REQ-CPMA-1272",
          "acId": "AC-02",
          "status": "ACTIVE",
          "apiAutomationIds": [],
          "uiAutomationIds": [
            "TC-CPMA-1272-UI-003"
          ],
          "stepCount": 1
        }
      }
    }
  },
  "verified": true
}
```
