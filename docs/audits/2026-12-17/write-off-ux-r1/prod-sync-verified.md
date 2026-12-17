```json
{
  "endpoint": "http://tcm.local",
  "feature": {
    "id": 238,
    "featureId": "REQ-WRITEOFF-UX",
    "title": "Уніфікувати UI/UX вкладок «Списання витрат» і «Списання МШП»",
    "description": "Погоджений контракт користувача 17.12.2026; базовий UI — Списання витрат.",
    "documentation": "# REQ-WRITEOFF-UX — Уніфікація вкладок списань\n\nКонтракт користувача від 17.12.2026. Основа — вкладка «Списання витрат».\nERP dev: https://dev.cukerochka.sbs; API https://dev.cukerochka.sbs/server.\nОстання вимога уточнює попередній «пошук за описом МШП»: це пошук\nза текстом **причини списання**, поле «Пошук за причиною».\n\n- AC-01: Спільні елементи вкладок мають однакові оформлення та поведінку:\n  панель, відступи, розміри полів, плейсхолдери, скидання з tooltip\n  «Скинути фільтри», кнопка «Нове списання». Порядок: опис/причина →\n  назва ресурсу → категорії → період. Окремого заголовка «Фільтри» немає.\n  Створення відкриває форму активного типу. Таблиці зберігають специфічні\n  колонки: причина й примітки МШП, людино-години витрат.\n- AC-02: Пошук опису/причини працює разом із ресурсом, категоріями й\n  періодом. Скидання очищає текст і категорії та повертає початковий період,\n  зберігаючи робочий простір. Перевіряються збіг і відсутність збігів.\n- AC-03: Таблиця, підсумки та вміст Excel відповідають спільному перетину\n  фільтрів і області локацій. МШП показує кількість списань і позицій\n  ресурсів (рядків ресурсів, а не суму фізичних кількостей); витрати також\n  показують людино-години. Контрольна локація виключена з вибраної;\n  «всі локації» включають власні контрольні записи після пошуку маркера.\n- AC-04: Реальне наведення на скорочені опис витрат, причину та примітку\n  МШП показує повний точний текст, включно з переносами й символами.\n- AC-05: На вузьких екранах поля й кнопки переносяться без перекриття;\n  кожен фільтр доступний. Перевірки на 390 і 768 CSS px.\n\n## Автоматизація\n\nПідтримуваний suite `write-off-ux`; `WriteOffUxUiTest`.\nAC-01 → TC-WOUX-UI-001; AC-02/03 → TC-WOUX-UI-002/003;\nAC-04 → TC-WOUX-UI-004; AC-05 → TC-WOUX-UI-005.\nНаявна регресія: `expense-write-off`, `low-value-write-off-export`.\nКонкурентні мутації не входять до зміни: фільтри й експорт лише читають.\nFixtures використовують ADMIN, власні динамічні локації та ресурси;\ncleanup видаляє операції/надходження й повторно читає архівовані сутності.\n",
    "module": "WRITEOFF",
    "priority": "HIGH",
    "status": "ACTIVE",
    "treeDepth": 1,
    "parentFeatureId": "REQ-WMS-EXPENSE",
    "acceptanceCriteria": [
      {
        "id": 1323,
        "acId": "AC-01",
        "text": "Спільні елементи вкладок мають однакові оформлення та поведінку: панель, відступи, розміри полів, плейсхолдери, скидання з tooltip «Скинути фільтри», кнопка «Нове списання». Порядок: опис/причина → назва ресурсу → категорії → період. Окремого заголовка «Фільтри» немає. Створення відкриває форму активного типу. Таблиці зберігають специфічні колонки: причина й примітки МШП, людино-години витрат.",
        "featureDbId": 238,
        "featureId": "REQ-WRITEOFF-UX",
        "featureTitle": "Уніфікувати UI/UX вкладок «Списання витрат» і «Списання МШП»",
        "testIds": [
          "TC-WOUX-UI-001"
        ]
      },
      {
        "id": 1324,
        "acId": "AC-02",
        "text": "Пошук опису/причини працює разом із ресурсом, категоріями й періодом. Скидання очищає текст і категорії та повертає початковий період, зберігаючи робочий простір. Перевіряються збіг і відсутність збігів.",
        "featureDbId": 238,
        "featureId": "REQ-WRITEOFF-UX",
        "featureTitle": "Уніфікувати UI/UX вкладок «Списання витрат» і «Списання МШП»",
        "testIds": [
          "TC-WOUX-UI-002"
        ]
      },
      {
        "id": 1325,
        "acId": "AC-03",
        "text": "Таблиця, підсумки та вміст Excel відповідають спільному перетину фільтрів і області локацій. МШП показує кількість списань і позицій ресурсів (рядків ресурсів, а не суму фізичних кількостей); витрати також показують людино-години. Контрольна локація виключена з вибраної; «всі локації» включають власні контрольні записи після пошуку маркера.",
        "featureDbId": 238,
        "featureId": "REQ-WRITEOFF-UX",
        "featureTitle": "Уніфікувати UI/UX вкладок «Списання витрат» і «Списання МШП»",
        "testIds": [
          "TC-WOUX-UI-003"
        ]
      },
      {
        "id": 1326,
        "acId": "AC-04",
        "text": "Реальне наведення на скорочені опис витрат, причину та примітку МШП показує повний точний текст, включно з переносами й символами.",
        "featureDbId": 238,
        "featureId": "REQ-WRITEOFF-UX",
        "featureTitle": "Уніфікувати UI/UX вкладок «Списання витрат» і «Списання МШП»",
        "testIds": [
          "TC-WOUX-UI-004"
        ]
      },
      {
        "id": 1327,
        "acId": "AC-05",
        "text": "На вузьких екранах поля й кнопки переносяться без перекриття; кожен фільтр доступний. Перевірки на 390 і 768 CSS px.",
        "featureDbId": 238,
        "featureId": "REQ-WRITEOFF-UX",
        "featureTitle": "Уніфікувати UI/UX вкладок «Списання витрат» і «Списання МШП»",
        "testIds": [
          "TC-WOUX-UI-005"
        ]
      }
    ]
  },
  "cases": [
    {
      "id": 3026,
      "testId": "TC-WOUX-UI-001",
      "title": "Спільні фільтри, кнопки та форми активної вкладки",
      "description": "WriteOffUxUiTest#sharedControlsAndCreation; suite write-off-ux; src/test/java/com/erp/tests/ui/WriteOffUxUiTest.java; AC-01",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN; власні динамічні локації, ресурси й операції з маркером; cleanup та повторні GET.",
      "testData": null,
      "expectedResult": "Спільні елементи вкладок мають однакові оформлення та поведінку: панель, відступи, розміри полів, плейсхолдери, скидання з tooltip «Скинути фільтри», кнопка «Нове списання». Порядок: опис/причина → назва ресурсу → категорії → період. Окремого заголовка «Фільтри» немає. Створення відкриває форму активного типу. Таблиці зберігають специфічні колонки: причина й примітки МШП, людино-години витрат.",
      "tags": "write-off-ux,expense,mshp,dev",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-WOUX-UI-001"
      ],
      "parameterized": false,
      "executionStatus": "NOT_RUN",
      "executionStatusSource": "AUTO",
      "executionStatusAt": null,
      "executionStatusComment": null,
      "acceptanceCriterionId": 1323,
      "acId": "AC-01",
      "featureDbId": 238,
      "featureId": "REQ-WRITEOFF-UX",
      "featureTitle": "Уніфікувати UI/UX вкладок «Списання витрат» і «Списання МШП»",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Підготувати ізольовані дані в A та контрольній B; відкрити журнал через реальний workspace.",
          "expectedText": "Видно лише записи поточної області."
        },
        {
          "stepOrder": 2,
          "actionText": "Спільні фільтри, кнопки та форми активної вкладки; виконати sharedControlsAndCreation реальними UI діями; зберегти скріншоти, для експорту прочитати XLSX.",
          "expectedText": "Спільні елементи вкладок мають однакові оформлення та поведінку: панель, відступи, розміри полів, плейсхолдери, скидання з tooltip «Скинути фільтри», кнопка «Нове списання». Порядок: опис/причина → назва ресурсу → категорії → період. Окремого заголовка «Фільтри» немає. Створення відкриває форму активного типу. Таблиці зберігають специфічні колонки: причина й примітки МШП, людино-години витрат."
        },
        {
          "stepOrder": 3,
          "actionText": "Перевірити незмінність контрольних даних; виконати cleanup власних ID із повторним GET.",
          "expectedText": "Дані ізольовані; створені операції видалено, локації й ресурси архівовано."
        }
      ],
      "createdAt": "2026-12-17T14:08:23.370709",
      "updatedAt": "2026-12-17T14:08:23.416068"
    },
    {
      "id": 3027,
      "testId": "TC-WOUX-UI-002",
      "title": "Витрати: перетин фільтрів, скидання, підсумки та Excel",
      "description": "WriteOffUxUiTest#expenseFiltersSummaryAndExcel; suite write-off-ux; src/test/java/com/erp/tests/ui/WriteOffUxUiTest.java; AC-02 та AC-03.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN; власні динамічні локації, ресурси й операції з маркером; cleanup та повторні GET.",
      "testData": null,
      "expectedResult": "Пошук опису/причини працює разом із ресурсом, категоріями й періодом. Скидання очищає текст і категорії та повертає початковий період, зберігаючи робочий простір. Перевіряються збіг і відсутність збігів. Таблиця, підсумки та вміст Excel відповідають спільному перетину фільтрів і області локацій. МШП показує кількість списань і позицій ресурсів (рядків ресурсів, а не суму фізичних кількостей); витрати також показують людино-години. Контрольна локація виключена з вибраної; «всі локації» включають власні контрольні записи після пошуку маркера.",
      "tags": "write-off-ux,expense,mshp,dev",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-WOUX-UI-002"
      ],
      "parameterized": false,
      "executionStatus": "NOT_RUN",
      "executionStatusSource": "AUTO",
      "executionStatusAt": null,
      "executionStatusComment": null,
      "acceptanceCriterionId": 1324,
      "acId": "AC-02",
      "featureDbId": 238,
      "featureId": "REQ-WRITEOFF-UX",
      "featureTitle": "Уніфікувати UI/UX вкладок «Списання витрат» і «Списання МШП»",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Підготувати ізольовані дані в A та контрольній B; відкрити журнал через реальний workspace.",
          "expectedText": "Видно лише записи поточної області."
        },
        {
          "stepOrder": 2,
          "actionText": "Витрати: перетин фільтрів, скидання, підсумки та Excel; виконати expenseFiltersSummaryAndExcel реальними UI діями; зберегти скріншоти, для експорту прочитати XLSX.",
          "expectedText": "Пошук опису/причини працює разом із ресурсом, категоріями й періодом. Скидання очищає текст і категорії та повертає початковий період, зберігаючи робочий простір. Перевіряються збіг і відсутність збігів. Таблиця, підсумки та вміст Excel відповідають спільному перетину фільтрів і області локацій. МШП показує кількість списань і позицій ресурсів (рядків ресурсів, а не суму фізичних кількостей); витрати також показують людино-години. Контрольна локація виключена з вибраної; «всі локації» включають власні контрольні записи після пошуку маркера."
        },
        {
          "stepOrder": 3,
          "actionText": "Перевірити незмінність контрольних даних; виконати cleanup власних ID із повторним GET.",
          "expectedText": "Дані ізольовані; створені операції видалено, локації й ресурси архівовано."
        }
      ],
      "createdAt": "2026-12-17T14:09:05.043484",
      "updatedAt": "2026-12-17T14:09:05.078131"
    },
    {
      "id": 3028,
      "testId": "TC-WOUX-UI-003",
      "title": "МШП: пошук причини, підсумки, Excel та область локацій",
      "description": "WriteOffUxUiTest#reasonFiltersSummaryAndExcel; suite write-off-ux; src/test/java/com/erp/tests/ui/WriteOffUxUiTest.java; AC-02 та AC-03.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN; власні динамічні локації, ресурси й операції з маркером; cleanup та повторні GET.",
      "testData": null,
      "expectedResult": "Пошук опису/причини працює разом із ресурсом, категоріями й періодом. Скидання очищає текст і категорії та повертає початковий період, зберігаючи робочий простір. Перевіряються збіг і відсутність збігів. Таблиця, підсумки та вміст Excel відповідають спільному перетину фільтрів і області локацій. МШП показує кількість списань і позицій ресурсів (рядків ресурсів, а не суму фізичних кількостей); витрати також показують людино-години. Контрольна локація виключена з вибраної; «всі локації» включають власні контрольні записи після пошуку маркера.",
      "tags": "write-off-ux,expense,mshp,dev",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-WOUX-UI-003"
      ],
      "parameterized": false,
      "executionStatus": "NOT_RUN",
      "executionStatusSource": "AUTO",
      "executionStatusAt": null,
      "executionStatusComment": null,
      "acceptanceCriterionId": 1325,
      "acId": "AC-03",
      "featureDbId": 238,
      "featureId": "REQ-WRITEOFF-UX",
      "featureTitle": "Уніфікувати UI/UX вкладок «Списання витрат» і «Списання МШП»",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Підготувати ізольовані дані в A та контрольній B; відкрити журнал через реальний workspace.",
          "expectedText": "Видно лише записи поточної області."
        },
        {
          "stepOrder": 2,
          "actionText": "МШП: пошук причини, підсумки, Excel та область локацій; виконати reasonFiltersSummaryAndExcel реальними UI діями; зберегти скріншоти, для експорту прочитати XLSX.",
          "expectedText": "Пошук опису/причини працює разом із ресурсом, категоріями й періодом. Скидання очищає текст і категорії та повертає початковий період, зберігаючи робочий простір. Перевіряються збіг і відсутність збігів. Таблиця, підсумки та вміст Excel відповідають спільному перетину фільтрів і області локацій. МШП показує кількість списань і позицій ресурсів (рядків ресурсів, а не суму фізичних кількостей); витрати також показують людино-години. Контрольна локація виключена з вибраної; «всі локації» включають власні контрольні записи після пошуку маркера."
        },
        {
          "stepOrder": 3,
          "actionText": "Перевірити незмінність контрольних даних; виконати cleanup власних ID із повторним GET.",
          "expectedText": "Дані ізольовані; створені операції видалено, локації й ресурси архівовано."
        }
      ],
      "createdAt": "2026-12-17T14:09:46.675055",
      "updatedAt": "2026-12-17T14:09:46.710711"
    },
    {
      "id": 3029,
      "testId": "TC-WOUX-UI-004",
      "title": "Повний текст опису, причини та приміток при наведенні",
      "description": "WriteOffUxUiTest#fullTextTooltips; suite write-off-ux; src/test/java/com/erp/tests/ui/WriteOffUxUiTest.java; AC-04",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN; власні динамічні локації, ресурси й операції з маркером; cleanup та повторні GET.",
      "testData": null,
      "expectedResult": "Реальне наведення на скорочені опис витрат, причину та примітку МШП показує повний точний текст, включно з переносами й символами.",
      "tags": "write-off-ux,expense,mshp,dev",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-WOUX-UI-004"
      ],
      "parameterized": false,
      "executionStatus": "NOT_RUN",
      "executionStatusSource": "AUTO",
      "executionStatusAt": null,
      "executionStatusComment": null,
      "acceptanceCriterionId": 1326,
      "acId": "AC-04",
      "featureDbId": 238,
      "featureId": "REQ-WRITEOFF-UX",
      "featureTitle": "Уніфікувати UI/UX вкладок «Списання витрат» і «Списання МШП»",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Підготувати ізольовані дані в A та контрольній B; відкрити журнал через реальний workspace.",
          "expectedText": "Видно лише записи поточної області."
        },
        {
          "stepOrder": 2,
          "actionText": "Повний текст опису, причини та приміток при наведенні; виконати fullTextTooltips реальними UI діями; зберегти скріншоти, для експорту прочитати XLSX.",
          "expectedText": "Реальне наведення на скорочені опис витрат, причину та примітку МШП показує повний точний текст, включно з переносами й символами."
        },
        {
          "stepOrder": 3,
          "actionText": "Перевірити незмінність контрольних даних; виконати cleanup власних ID із повторним GET.",
          "expectedText": "Дані ізольовані; створені операції видалено, локації й ресурси архівовано."
        }
      ],
      "createdAt": "2026-12-17T14:10:28.314833",
      "updatedAt": "2026-12-17T14:10:28.358267"
    },
    {
      "id": 3030,
      "testId": "TC-WOUX-UI-005",
      "title": "Фільтри без перекриття на екранах 390/768 px",
      "description": "WriteOffUxUiTest#narrowFilterLayout; suite write-off-ux; src/test/java/com/erp/tests/ui/WriteOffUxUiTest.java; AC-05",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN; власні динамічні локації, ресурси й операції з маркером; cleanup та повторні GET.",
      "testData": null,
      "expectedResult": "На вузьких екранах поля й кнопки переносяться без перекриття; кожен фільтр доступний. Перевірки на 390 і 768 CSS px.",
      "tags": "write-off-ux,expense,mshp,dev",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-WOUX-UI-005"
      ],
      "parameterized": false,
      "executionStatus": "NOT_RUN",
      "executionStatusSource": "AUTO",
      "executionStatusAt": null,
      "executionStatusComment": null,
      "acceptanceCriterionId": 1327,
      "acId": "AC-05",
      "featureDbId": 238,
      "featureId": "REQ-WRITEOFF-UX",
      "featureTitle": "Уніфікувати UI/UX вкладок «Списання витрат» і «Списання МШП»",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Підготувати ізольовані дані в A та контрольній B; відкрити журнал через реальний workspace.",
          "expectedText": "Видно лише записи поточної області."
        },
        {
          "stepOrder": 2,
          "actionText": "Фільтри без перекриття на екранах 390/768 px; виконати narrowFilterLayout реальними UI діями; зберегти скріншоти, для експорту прочитати XLSX.",
          "expectedText": "На вузьких екранах поля й кнопки переносяться без перекриття; кожен фільтр доступний. Перевірки на 390 і 768 CSS px."
        },
        {
          "stepOrder": 3,
          "actionText": "Перевірити незмінність контрольних даних; виконати cleanup власних ID із повторним GET.",
          "expectedText": "Дані ізольовані; створені операції видалено, локації й ресурси архівовано."
        }
      ],
      "createdAt": "2026-12-17T14:11:09.900848",
      "updatedAt": "2026-12-17T14:11:09.936769"
    }
  ]
}
```
