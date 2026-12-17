# TCM definitions readback

```json
{
  "endpoint": "http://tcm.local",
  "feature": {
    "id": 228,
    "featureId": "REQ-REL-DOCS",
    "title": "Документи отримання — до 5 файлів",
    "description": "Контракт користувача 2026-12-15: 5 документів / 50 МБ, форма, журнал, редагування, міграція.",
    "documentation": "# REQ-REL-DOCS — документи отримання\n\nКонтракт користувача від 2026-12-15. ERP: dev. Макет: https://claude.ai/artifact/9ogLnMfn7qVtjtrn4zUAut#page-dcb81aee8d83 (вебінструмент не отримав вміст).\n\n- **AC-01.** У формі «Отримано» поле «Фото накладної» замінено на «Документи». Додавання кнопкою «+ Додати файли», кількох одразу, послідовними виборами та перетягуванням. Формати PDF, JPG, PNG, XLSX.\n- **AC-02.** Не більше п’яти файлів. На п’яти кнопка неактивна, drop не додає. При виборі понад вільні місця додаються перші допустимі файли та показується «Можна додати не більше 5 файлів».\n- **AC-03.** Будь-який файл прибирається ×. Бейдж має назву, довга назва обрізається та повністю доступна в підказці. «Оплата готівкою» у рядку заголовка «Документи»; решта форми збережена.\n- **AC-04.** Сума розмірів до 50 МБ, окремого ліміту немає. Лічильник «Разом: X МБ з 50 МБ» завжди видимий. Цей текст явно прийнято користувачем 2026-12-15 замість початкового «Разом: X з 50 МБ». Понад ліміт лічильник і бейджі файлів, що перетнули межу в порядку додавання, червоні, помилка «Перевищено загальний розмір на N МБ.», «Підтвердити» неактивна до усунення перевищення.\n- **AC-05.** Недозволений формат не додається: «Формат не підтримується: <назва файлу>».\n- **AC-06.** Backend перевіряє 5 файлів і 50 МБ під час створення й редагування, враховуючи збережені файли після запитаних видалень. Відхилена операція атомарна. Паралельні зміни не обходять інваріант.\n- **AC-07.** У списку біля оплати скрепка; один файл одразу завантажується, tooltip містить назву. Кілька: badge кількості, попап «Документи · N», підзаголовок «№ накладної · постачальник». Сині назви PDF, JPG і PNG відкривають файл у новій вкладці; клік назви XLSX завантажує файл без нової вкладки — явно прийнято користувачем 2026-12-15. Для кожного файла є окремий download і «Завантажити всі (.zip)». Без файлів — сіре «без документів». Вміст download/zip точний; спільний компонент зі списанням витрат.\n- **AC-08.** Справжні старі отримання з «Фото накладної» після міграції показують старий файл у списку. Створення через legacy multipart `file` перевіряє сумісність API, але не доводить міграцію історичних даних.\n- **AC-09.** UI/API редагування дозволяють додати й видалити документи з повторним читанням. Файли сусіднього отримання, контрольна локація та кількість ресурсу незмінні. Чужий file ID/scope не розкриває документ.\n\nДля числових граничних перевірок використовується 1 МБ = 1 048 576 байтів — поточна одиниця обох реалізацій. Текст лічильника перевіряється за останньою явною домовленістю вище. Попередній FAIL через додаткове «МБ» збережено в історії; після прийняття користувачем це погоджена поведінка, а не чинний дефект.\n\nРизик перегонів: два append до одного отримання можуть обійти 5/50 або втратити документ. Перевіряються barrier, прогріті клієнти, часовий overlap, GET результату; клієнтський overlap не доводить одночасність транзакцій БД.\n\n## Обмеження dev-середовища\n\n2026-12-16 користувач підтвердив: під час оновлення dev переноситься база даних,\nале файли не переносяться. Тому старі записи вкладень у БД можуть повертати 404\nпри завантаженні. Це відома особливість підготовки dev, а не дефект продукту.\n\nAC-08 залишається чинним. Передумова `TC-REL-DOCS-UI-010` — наявність історичного\nотримання та відповідного фізичного файла, завантаженого до V251. Якщо на dev\nтакого файла немає через оновлення бази без файлового сховища, кейс класифікується\nяк **BLOCKED середовищем**, без PASS або продуктового дефекту. Для завершення\nперевірки потрібне середовище чи фікстура з узгодженими базою та файлами.\n",
    "module": "REL",
    "priority": "HIGH",
    "status": "ACTIVE",
    "treeDepth": 0,
    "parentFeatureId": null,
    "acceptanceCriteria": [
      {
        "id": 1228,
        "acId": "AC-01",
        "text": "У формі «Отримано» поле «Фото накладної» замінено на «Документи». Додавання кнопкою «+ Додати файли», кількох одразу, послідовними виборами та перетягуванням. Формати PDF, JPG, PNG, XLSX.",
        "featureDbId": 228,
        "featureId": "REQ-REL-DOCS",
        "featureTitle": "Документи отримання — до 5 файлів",
        "testIds": [
          "TC-REL-DOCS-API-001",
          "TC-REL-DOCS-UI-006"
        ]
      },
      {
        "id": 1229,
        "acId": "AC-02",
        "text": "Не більше п’яти файлів. На п’яти кнопка неактивна, drop не додає. При виборі понад вільні місця додаються перші допустимі файли та показується «Можна додати не більше 5 файлів».",
        "featureDbId": 228,
        "featureId": "REQ-REL-DOCS",
        "featureTitle": "Документи отримання — до 5 файлів",
        "testIds": [
          "TC-REL-DOCS-UI-002",
          "TC-REL-DOCS-UI-003"
        ]
      },
      {
        "id": 1230,
        "acId": "AC-03",
        "text": "Будь-який файл прибирається ×. Бейдж має назву, довга назва обрізається та повністю доступна в підказці. «Оплата готівкою» у рядку заголовка «Документи»; решта форми збережена.",
        "featureDbId": 228,
        "featureId": "REQ-REL-DOCS",
        "featureTitle": "Документи отримання — до 5 файлів",
        "testIds": [
          "TC-REL-DOCS-UI-001"
        ]
      },
      {
        "id": 1231,
        "acId": "AC-04",
        "text": "Сума розмірів до 50 МБ, окремого ліміту немає. Лічильник «Разом: X МБ з 50 МБ» завжди видимий. Цей текст явно прийнято користувачем 2026-12-15 замість початкового «Разом: X з 50 МБ». Понад ліміт лічильник і бейджі файлів, що перетнули межу в порядку додавання, червоні, помилка «Перевищено загальний розмір на N МБ.», «Підтвердити» неактивна до усунення перевищення.",
        "featureDbId": 228,
        "featureId": "REQ-REL-DOCS",
        "featureTitle": "Документи отримання — до 5 файлів",
        "testIds": [
          "TC-REL-DOCS-UI-005"
        ]
      },
      {
        "id": 1232,
        "acId": "AC-05",
        "text": "Недозволений формат не додається: «Формат не підтримується: <назва файлу>».",
        "featureDbId": 228,
        "featureId": "REQ-REL-DOCS",
        "featureTitle": "Документи отримання — до 5 файлів",
        "testIds": [
          "TC-REL-DOCS-UI-004"
        ]
      },
      {
        "id": 1233,
        "acId": "AC-06",
        "text": "Backend перевіряє 5 файлів і 50 МБ під час створення й редагування, враховуючи збережені файли після запитаних видалень. Відхилена операція атомарна. Паралельні зміни не обходять інваріант.",
        "featureDbId": 228,
        "featureId": "REQ-REL-DOCS",
        "featureTitle": "Документи отримання — до 5 файлів",
        "testIds": [
          "TC-REL-DOCS-API-002",
          "TC-REL-DOCS-API-003",
          "TC-REL-DOCS-API-005",
          "TC-REL-DOCS-API-007",
          "TC-REL-DOCS-API-009"
        ]
      },
      {
        "id": 1234,
        "acId": "AC-07",
        "text": "У списку біля оплати скрепка; один файл одразу завантажується, tooltip містить назву. Кілька: badge кількості, попап «Документи · N», підзаголовок «№ накладної · постачальник». Сині назви PDF, JPG і PNG відкривають файл у новій вкладці; клік назви XLSX завантажує файл без нової вкладки — явно прийнято користувачем 2026-12-15. Для кожного файла є окремий download і «Завантажити всі (.zip)». Без файлів — сіре «без документів». Вміст download/zip точний; спільний компонент зі списанням витрат.",
        "featureDbId": 228,
        "featureId": "REQ-REL-DOCS",
        "featureTitle": "Документи отримання — до 5 файлів",
        "testIds": [
          "TC-REL-DOCS-UI-007",
          "TC-REL-DOCS-UI-008"
        ]
      },
      {
        "id": 1235,
        "acId": "AC-08",
        "text": "Справжні старі отримання з «Фото накладної» після міграції показують старий файл у списку. Створення через legacy multipart `file` перевіряє сумісність API, але не доводить міграцію історичних даних.",
        "featureDbId": 228,
        "featureId": "REQ-REL-DOCS",
        "featureTitle": "Документи отримання — до 5 файлів",
        "testIds": [
          "TC-REL-DOCS-API-008",
          "TC-REL-DOCS-UI-010"
        ]
      },
      {
        "id": 1236,
        "acId": "AC-09",
        "text": "UI/API редагування дозволяють додати й видалити документи з повторним читанням. Файли сусіднього отримання, контрольна локація та кількість ресурсу незмінні. Чужий file ID/scope не розкриває документ.",
        "featureDbId": 228,
        "featureId": "REQ-REL-DOCS",
        "featureTitle": "Документи отримання — до 5 файлів",
        "testIds": [
          "TC-REL-DOCS-API-004",
          "TC-REL-DOCS-API-006",
          "TC-REL-DOCS-UI-009"
        ]
      }
    ]
  },
  "cases": [
    {
      "id": 2857,
      "testId": "TC-REL-DOCS-API-001",
      "title": "П’ять файлів зберігаються з точним вмістом",
      "description": "src/test/java/com/erp/tests/functional/relocation/ReceiptDocumentsApiTest.java#fiveFilesRoundTrip",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN; власні динамічні parent/recipient/control/supplier і ресурс; cleanup з повторним GET.",
      "testData": null,
      "expectedResult": "П’ять оригінальних назв і точні байти; ZIP має лише ці файли; stock +1, контроль 0.",
      "tags": null,
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-REL-DOCS-API-001"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-15T17:36:01",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1228,
      "acId": "AC-01",
      "featureDbId": 228,
      "featureId": "REQ-REL-DOCS",
      "featureTitle": "Документи отримання — до 5 файлів",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Multipart request + files: PDF, PNG, JPG, XLSX і PDF; GET; download кожного та ZIP.",
          "expectedText": "П’ять оригінальних назв і точні байти; ZIP має лише ці файли; stock +1, контроль 0."
        }
      ],
      "createdAt": "2026-12-15T15:19:24.650989",
      "updatedAt": "2026-12-16T07:48:34.324066"
    },
    {
      "id": 2858,
      "testId": "TC-REL-DOCS-API-002",
      "title": "Шість файлів відхиляються атомарно",
      "description": "src/test/java/com/erp/tests/functional/relocation/ReceiptDocumentsApiTest.java#sixFilesRejectedAtomically",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN; власні динамічні parent/recipient/control/supplier і ресурс; cleanup з повторним GET.",
      "testData": null,
      "expectedResult": "400; список і залишок не змінилися.",
      "tags": null,
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-REL-DOCS-API-002"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-15T17:31:19",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1233,
      "acId": "AC-06",
      "featureDbId": 228,
      "featureId": "REQ-REL-DOCS",
      "featureTitle": "Документи отримання — до 5 файлів",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "POST з шістьма PDF; повторний GET scoped journal і stock.",
          "expectedText": "400; список і залишок не змінилися."
        }
      ],
      "createdAt": "2026-12-15T15:19:52.416858",
      "updatedAt": "2026-12-16T07:48:34.533828"
    },
    {
      "id": 2859,
      "testId": "TC-REL-DOCS-API-003",
      "title": "Межа 50 МБ та відсутність окремого ліміту",
      "description": "src/test/java/com/erp/tests/functional/relocation/ReceiptDocumentsApiTest.java#sizeBoundaryAndNoPerFileLimit",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN; власні динамічні parent/recipient/control/supplier і ресурс; cleanup з повторним GET.",
      "testData": null,
      "expectedResult": "Рівно 50 дозволено; більше відхилено без часткового receipt/stock.",
      "tags": null,
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-REL-DOCS-API-003"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-15T17:31:22",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1233,
      "acId": "AC-06",
      "featureDbId": 228,
      "featureId": "REQ-REL-DOCS",
      "featureTitle": "Документи отримання — до 5 файлів",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Один PDF рівно 50 МіБ, GET/download; окремий POST 50 МіБ +1 байт.",
          "expectedText": "Рівно 50 дозволено; більше відхилено без часткового receipt/stock."
        }
      ],
      "createdAt": "2026-12-15T15:20:20.166201",
      "updatedAt": "2026-12-16T07:48:34.767954"
    },
    {
      "id": 2860,
      "testId": "TC-REL-DOCS-API-004",
      "title": "Редагування враховує збережені й видалені файли",
      "description": "src/test/java/com/erp/tests/functional/relocation/ReceiptDocumentsApiTest.java#editRespectsCountAndRemovals",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN; власні динамічні parent/recipient/control/supplier і ресурс; cleanup з повторним GET.",
      "testData": null,
      "expectedResult": "Шостий відхилено; заміна дозволена; старий file ID недоступний; sibling і stock незмінні.",
      "tags": null,
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-REL-DOCS-API-004"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-15T17:35:49",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1236,
      "acId": "AC-09",
      "featureDbId": 228,
      "featureId": "REQ-REL-DOCS",
      "featureTitle": "Документи отримання — до 5 файлів",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "П’ять файлів; додати шостий; видалити один + додати новий; GET обох отримань.",
          "expectedText": "Шостий відхилено; заміна дозволена; старий file ID недоступний; sibling і stock незмінні."
        }
      ],
      "createdAt": "2026-12-15T15:20:47.893447",
      "updatedAt": "2026-12-16T07:48:35.017054"
    },
    {
      "id": 2861,
      "testId": "TC-REL-DOCS-API-005",
      "title": "Сума розмірів враховує вже збережені файли",
      "description": "src/test/java/com/erp/tests/functional/relocation/ReceiptDocumentsApiTest.java#editRespectsStoredBytes",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN; власні динамічні parent/recipient/control/supplier і ресурс; cleanup з повторним GET.",
      "testData": null,
      "expectedResult": "51 МБ відхилено атомарно; після видалення заміна дозволена, точні байти.",
      "tags": null,
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-REL-DOCS-API-005"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-15T17:29:05",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1233,
      "acId": "AC-06",
      "featureDbId": 228,
      "featureId": "REQ-REL-DOCS",
      "featureTitle": "Документи отримання — до 5 файлів",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Збережені 30 МБ; додати 21 МБ; потім видалити 30 МБ і додати 21 МБ.",
          "expectedText": "51 МБ відхилено атомарно; після видалення заміна дозволена, точні байти."
        }
      ],
      "createdAt": "2026-12-15T15:21:15.656288",
      "updatedAt": "2026-12-16T07:48:35.215125"
    },
    {
      "id": 2862,
      "testId": "TC-REL-DOCS-API-006",
      "title": "Ізоляція завантаження й видалення файлів",
      "description": "src/test/java/com/erp/tests/functional/relocation/ReceiptDocumentsApiTest.java#fileIdsAndScopeAreIsolated",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN; власні динамічні parent/recipient/control/supplier і ресурс; cleanup з повторним GET.",
      "testData": null,
      "expectedResult": "403/404/400; жодних байтів чи змін збережених файлів.",
      "tags": null,
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-REL-DOCS-API-006"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-15T17:31:04",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1236,
      "acId": "AC-09",
      "featureDbId": 228,
      "featureId": "REQ-REL-DOCS",
      "featureTitle": "Документи отримання — до 5 файлів",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Підмінити file ID сусіднім отриманням, storageId контрольною локацією; removedFileIds чужого файлу.",
          "expectedText": "403/404/400; жодних байтів чи змін збережених файлів."
        }
      ],
      "createdAt": "2026-12-15T15:21:43.377373",
      "updatedAt": "2026-12-16T07:48:35.464525"
    },
    {
      "id": 2863,
      "testId": "TC-REL-DOCS-API-007",
      "title": "Конкурентне додавання не обходить п’ять файлів",
      "description": "src/test/java/com/erp/tests/functional/relocation/ReceiptDocumentsApiTest.java#concurrentEditsPreserveLimit",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN; власні динамічні parent/recipient/control/supplier і ресурс; cleanup з повторним GET.",
      "testData": null,
      "expectedResult": "Клієнтський overlap>0; рівно один конфліктний успіх, інший 400/409; фінальні п’ять, точний переможець; сумісні обидва успішні.",
      "tags": null,
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-REL-DOCS-API-007"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-15T17:35:37",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1233,
      "acId": "AC-06",
      "featureDbId": 228,
      "featureId": "REQ-REL-DOCS",
      "featureTitle": "Документи отримання — до 5 файлів",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Два прогріті клієнти: barrier append до receipt із чотирма файлами; потім append до різних receipt.",
          "expectedText": "Клієнтський overlap>0; рівно один конфліктний успіх, інший 400/409; фінальні п’ять, точний переможець; сумісні обидва успішні."
        }
      ],
      "createdAt": "2026-12-15T15:22:11.190857",
      "updatedAt": "2026-12-16T07:48:35.714857"
    },
    {
      "id": 2864,
      "testId": "TC-REL-DOCS-API-008",
      "title": "Сумісність старого multipart file",
      "description": "src/test/java/com/erp/tests/functional/relocation/ReceiptDocumentsApiTest.java#legacyMultipartStillDownloads",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN; власні динамічні parent/recipient/control/supplier і ресурс; cleanup з повторним GET.",
      "testData": null,
      "expectedResult": "Файл у масиві files, точні назва/байти. Це не доказ історичної міграції.",
      "tags": null,
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-REL-DOCS-API-008"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-15T17:31:18",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1235,
      "acId": "AC-08",
      "featureDbId": 228,
      "featureId": "REQ-REL-DOCS",
      "featureTitle": "Документи отримання — до 5 файлів",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "POST з одним файлом у part file; GET/download.",
          "expectedText": "Файл у масиві files, точні назва/байти. Це не доказ історичної міграції."
        }
      ],
      "createdAt": "2026-12-15T15:22:32.976232",
      "updatedAt": "2026-12-16T07:48:35.989712"
    },
    {
      "id": 2865,
      "testId": "TC-REL-DOCS-UI-001",
      "title": "Заголовок, лічильник, tooltip та checkbox",
      "description": "src/test/java/com/erp/tests/ui/ReceiptDocumentsUiTest.java#formLayoutAndLongName",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN; власні динамічні parent/recipient/control/supplier і ресурс; cleanup з повторним GET.",
      "testData": null,
      "expectedResult": "Документи; початковий лічильник «Разом: 0 МБ з 50 МБ» (явно прийнято користувачем 2026-12-15); checkbox в одному рядку; tooltip повний, назва обрізається.",
      "tags": null,
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-REL-DOCS-UI-001"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-15T17:58:32",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1230,
      "acId": "AC-03",
      "featureDbId": 228,
      "featureId": "REQ-REL-DOCS",
      "featureTitle": "Документи отримання — до 5 файлів",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Відкрити реальну форму; довга назва через chooser.",
          "expectedText": "Документи; початковий лічильник «Разом: 0 МБ з 50 МБ» (явно прийнято користувачем 2026-12-15); checkbox в одному рядку; tooltip повний, назва обрізається."
        }
      ],
      "createdAt": "2026-12-15T15:22:33.166183",
      "updatedAt": "2026-12-16T07:48:36.229219"
    },
    {
      "id": 2866,
      "testId": "TC-REL-DOCS-UI-002",
      "title": "Кілька виборів і видалення на межі п’яти",
      "description": "src/test/java/com/erp/tests/ui/ReceiptDocumentsUiTest.java#sequentialSelectionsAndRemoval",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN; власні динамічні parent/recipient/control/supplier і ресурс; cleanup з повторним GET.",
      "testData": null,
      "expectedResult": "Зайвий файл не додано, повідомлення; усі файли видаляються, кнопка знов активна.",
      "tags": null,
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-REL-DOCS-UI-002"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-15T17:37:05",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1229,
      "acId": "AC-02",
      "featureDbId": 228,
      "featureId": "REQ-REL-DOCS",
      "featureTitle": "Документи отримання — до 5 файлів",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Chooser 2, потім ще 4; перевірити перші 5, disabled та помилку; прибрати кожен.",
          "expectedText": "Зайвий файл не додано, повідомлення; усі файли видаляються, кнопка знов активна."
        }
      ],
      "createdAt": "2026-12-15T15:22:33.33395",
      "updatedAt": "2026-12-16T07:48:36.476216"
    },
    {
      "id": 2867,
      "testId": "TC-REL-DOCS-UI-003",
      "title": "Drag/drop не перевищує п’ять файлів",
      "description": "src/test/java/com/erp/tests/ui/ReceiptDocumentsUiTest.java#dropStopsAtFive",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN; власні динамічні parent/recipient/control/supplier і ресурс; cleanup з повторним GET.",
      "testData": null,
      "expectedResult": "П’ять бейджів, disabled add, повідомлення; зайвий файл відсутній.",
      "tags": null,
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-REL-DOCS-UI-003"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-15T17:36:42",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1229,
      "acId": "AC-02",
      "featureDbId": 228,
      "featureId": "REQ-REL-DOCS",
      "featureTitle": "Документи отримання — до 5 файлів",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Drop п’яти, потім шостого.",
          "expectedText": "П’ять бейджів, disabled add, повідомлення; зайвий файл відсутній."
        }
      ],
      "createdAt": "2026-12-15T15:22:33.541648",
      "updatedAt": "2026-12-16T07:48:36.714636"
    },
    {
      "id": 2868,
      "testId": "TC-REL-DOCS-UI-004",
      "title": "Недозволений формат не додається",
      "description": "src/test/java/com/erp/tests/ui/ReceiptDocumentsUiTest.java#unsupportedFormatIsRejected",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN; власні динамічні parent/recipient/control/supplier і ресурс; cleanup з повторним GET.",
      "testData": null,
      "expectedResult": "Лише PDF, точний текст помилки з назвою TXT.",
      "tags": null,
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-REL-DOCS-UI-004"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-15T17:38:00",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1232,
      "acId": "AC-05",
      "featureDbId": 228,
      "featureId": "REQ-REL-DOCS",
      "featureTitle": "Документи отримання — до 5 файлів",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Chooser TXT разом із PDF.",
          "expectedText": "Лише PDF, точний текст помилки з назвою TXT."
        }
      ],
      "createdAt": "2026-12-15T15:22:33.759423",
      "updatedAt": "2026-12-16T07:48:36.937064"
    },
    {
      "id": 2869,
      "testId": "TC-REL-DOCS-UI-005",
      "title": "Червоні бейджі й блокування збереження понад 50",
      "description": "src/test/java/com/erp/tests/ui/ReceiptDocumentsUiTest.java#overflowBlocksUntilRemoved",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN; власні динамічні parent/recipient/control/supplier і ресурс; cleanup з повторним GET.",
      "testData": null,
      "expectedResult": "Червоний лише overflow файл, червоний counter 51, disabled submit; після remove enabled.",
      "tags": null,
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-REL-DOCS-UI-005"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-15T17:46:30",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1231,
      "acId": "AC-04",
      "featureDbId": 228,
      "featureId": "REQ-REL-DOCS",
      "featureTitle": "Документи отримання — до 5 файлів",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Відкрити редагування валідного receipt; chooser 30+21 МБ; перевірити помилку й кольори; прибрати 21.",
          "expectedText": "Червоний лише overflow файл, червоний counter 51, disabled submit; після remove enabled."
        }
      ],
      "createdAt": "2026-12-15T15:22:34.033267",
      "updatedAt": "2026-12-16T07:48:37.176597"
    },
    {
      "id": 2870,
      "testId": "TC-REL-DOCS-UI-006",
      "title": "Реальне UI створення всіх форматів",
      "description": "src/test/java/com/erp/tests/ui/ReceiptDocumentsUiTest.java#uiCreatePersistsSupportedFormats",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN; власні динамічні parent/recipient/control/supplier і ресурс; cleanup з повторним GET.",
      "testData": null,
      "expectedResult": "Усі чотири файли з точними байтами збережено; stock +1, контроль 0.",
      "tags": null,
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-REL-DOCS-UI-006"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-15T17:37:17",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1228,
      "acId": "AC-01",
      "featureDbId": 228,
      "featureId": "REQ-REL-DOCS",
      "featureTitle": "Документи отримання — до 5 файлів",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Заповнити форму і chooser PDF/PNG/JPG/XLSX; submit; GET/download.",
          "expectedText": "Усі чотири файли з точними байтами збережено; stock +1, контроль 0."
        }
      ],
      "createdAt": "2026-12-15T15:22:34.279498",
      "updatedAt": "2026-12-16T07:48:37.39741"
    },
    {
      "id": 2871,
      "testId": "TC-REL-DOCS-UI-007",
      "title": "Один файл, порожній стан і завантаження",
      "description": "src/test/java/com/erp/tests/ui/ReceiptDocumentsUiTest.java#singleDownloadAndEmptyState",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN; власні динамічні parent/recipient/control/supplier і ресурс; cleanup з повторним GET.",
      "testData": null,
      "expectedResult": "Сіре без документів; tooltip назви; одразу download точних байтів, без попапу.",
      "tags": null,
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-REL-DOCS-UI-007"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-15T17:37:08",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1234,
      "acId": "AC-07",
      "featureDbId": 228,
      "featureId": "REQ-REL-DOCS",
      "featureTitle": "Документи отримання — до 5 файлів",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Журнал власного receipt без файлів та з одним; клік скрепки.",
          "expectedText": "Сіре без документів; tooltip назви; одразу download точних байтів, без попапу."
        }
      ],
      "createdAt": "2026-12-15T15:22:34.489242",
      "updatedAt": "2026-12-16T07:48:37.633992"
    },
    {
      "id": 2872,
      "testId": "TC-REL-DOCS-UI-008",
      "title": "Попап, нова вкладка та окремі/ZIP download",
      "description": "src/test/java/com/erp/tests/ui/ReceiptDocumentsUiTest.java#popupOpensAndDownloadsAll",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN; власні динамічні parent/recipient/control/supplier і ресурс; cleanup з повторним GET.",
      "testData": null,
      "expectedResult": "Кількість, заголовок/підзаголовок, PDF у новій вкладці; XLSX завантажується без нової вкладки (явно прийнято користувачем 2026-12-15); точні назви, окремі файли й ZIP.",
      "tags": null,
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-REL-DOCS-UI-008"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-15T18:03:35",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1234,
      "acId": "AC-07",
      "featureDbId": 228,
      "featureId": "REQ-REL-DOCS",
      "featureTitle": "Документи отримання — до 5 файлів",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "PDF і XLSX; журнал → скрепка → синя назва PDF, download кожного, ZIP; клік назви XLSX.",
          "expectedText": "Кількість, заголовок/підзаголовок, PDF у новій вкладці; XLSX завантажується без нової вкладки (явно прийнято користувачем 2026-12-15); точні назви, окремі файли й ZIP."
        }
      ],
      "createdAt": "2026-12-15T15:22:34.664346",
      "updatedAt": "2026-12-16T07:48:37.856867"
    },
    {
      "id": 2873,
      "testId": "TC-REL-DOCS-UI-009",
      "title": "UI видаляє й додає збережені документи",
      "description": "src/test/java/com/erp/tests/ui/ReceiptDocumentsUiTest.java#uiEditAddsAndRemoves",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN; власні динамічні parent/recipient/control/supplier і ресурс; cleanup з повторним GET.",
      "testData": null,
      "expectedResult": "Старий файл видалений, новий і решта збережені; sibling і stock незмінні.",
      "tags": null,
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-REL-DOCS-UI-009"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-15T17:46:47",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1236,
      "acId": "AC-09",
      "featureDbId": 228,
      "featureId": "REQ-REL-DOCS",
      "featureTitle": "Документи отримання — до 5 файлів",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "API два файли й sibling; UI edit → remove → chooser нового → submit → reload/GET.",
          "expectedText": "Старий файл видалений, новий і решта збережені; sibling і stock незмінні."
        }
      ],
      "createdAt": "2026-12-15T15:22:34.851311",
      "updatedAt": "2026-12-16T07:48:38.083371"
    },
    {
      "id": 2874,
      "testId": "TC-REL-DOCS-API-009",
      "title": "Конкурентне додавання не обходить 50 МБ",
      "description": "src/test/java/com/erp/tests/functional/relocation/ReceiptDocumentsApiTest.java#concurrentEditsPreserveTotalBytes",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN; власні динамічні parent/recipient/control/supplier і ресурс; cleanup з повторним GET.",
      "testData": null,
      "expectedResult": "HTTP overlap>0; рівно один успіх, збережено 41 МБ та два файли; stock незмінний.",
      "tags": null,
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-REL-DOCS-API-009"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-15T17:44:43",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1233,
      "acId": "AC-06",
      "featureDbId": 228,
      "featureId": "REQ-REL-DOCS",
      "featureTitle": "Документи отримання — до 5 файлів",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Збережені 30 МБ; два прогріті barrier append по 11 МБ; повторний GET.",
          "expectedText": "HTTP overlap>0; рівно один успіх, збережено 41 МБ та два файли; stock незмінний."
        }
      ],
      "createdAt": "2026-12-15T15:26:53.816534",
      "updatedAt": "2026-12-16T07:48:38.303545"
    },
    {
      "id": 2875,
      "testId": "TC-REL-DOCS-UI-010",
      "title": "Справжній історичний файл після міграції",
      "description": "src/test/java/com/erp/tests/ui/ReceiptDocumentsUiTest.java#actualPreMigrationReceiptDownloads",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN; власні динамічні parent/recipient/control/supplier і ресурс; cleanup з повторним GET. Потрібен доступний фізичний файл історичного отримання до V251. Користувач підтвердив 2026-12-16: dev оновлюється копією бази без перенесення файлів. Історичний запис без фізичного файла — відсутня передумова, BLOCKED середовищем, не дефект продукту. AC-08 перевіряється лише на узгоджених базі та файловому сховищі.",
      "testData": null,
      "expectedResult": "Назва мігрованого файлу видима у tooltip; UI download дорівнює API байтам, файл непорожній; жодних змін історичних даних.",
      "tags": null,
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-REL-DOCS-UI-010"
      ],
      "parameterized": false,
      "executionStatus": "FAIL",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-15T17:46:18",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1235,
      "acId": "AC-08",
      "featureDbId": 228,
      "featureId": "REQ-REL-DOCS",
      "featureTitle": "Документи отримання — до 5 файлів",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Read-only DB: receipt created/updated до V251, file size NULL; журнал історичної локації; скрепка download.",
          "expectedText": "Назва мігрованого файлу видима у tooltip; UI download дорівнює API байтам, файл непорожній; жодних змін історичних даних."
        }
      ],
      "createdAt": "2026-12-15T15:26:53.971144",
      "updatedAt": "2026-12-16T07:48:38.513333"
    }
  ],
  "report": {
    "baseUrl": "http://tcm.local",
    "feature": {
      "created": false,
      "updated": true
    },
    "acceptanceCriteria": {
      "created": [],
      "updated": [
        "AC-01",
        "AC-02",
        "AC-03",
        "AC-04",
        "AC-05",
        "AC-06",
        "AC-07",
        "AC-08",
        "AC-09"
      ]
    },
    "testCases": {
      "created": [],
      "updated": [
        "TC-REL-DOCS-API-001",
        "TC-REL-DOCS-API-002",
        "TC-REL-DOCS-API-003",
        "TC-REL-DOCS-API-004",
        "TC-REL-DOCS-API-005",
        "TC-REL-DOCS-API-006",
        "TC-REL-DOCS-API-007",
        "TC-REL-DOCS-API-008",
        "TC-REL-DOCS-UI-001",
        "TC-REL-DOCS-UI-002",
        "TC-REL-DOCS-UI-003",
        "TC-REL-DOCS-UI-004",
        "TC-REL-DOCS-UI-005",
        "TC-REL-DOCS-UI-006",
        "TC-REL-DOCS-UI-007",
        "TC-REL-DOCS-UI-008",
        "TC-REL-DOCS-UI-009",
        "TC-REL-DOCS-API-009",
        "TC-REL-DOCS-UI-010"
      ]
    },
    "verification": {
      "featureId": "REQ-REL-DOCS",
      "parentFeatureId": null,
      "status": "ACTIVE",
      "documentationLength": 3585,
      "documentationSha256": "c2902d5cf9861c1cbebc0f6215b0217588c2ce0072681f74fc6354c22a659440",
      "sourceDocumentationSha256": "c2902d5cf9861c1cbebc0f6215b0217588c2ce0072681f74fc6354c22a659440",
      "requiredAcPresent": true,
      "managedAcCount": 9,
      "managedCaseCount": 19,
      "automatedCaseCount": 19,
      "manualCaseCount": 0,
      "allCasesPresent": true,
      "documentationMatchesSource": true,
      "testCases": {
        "TC-REL-DOCS-API-001": {
          "featureId": "REQ-REL-DOCS",
          "acId": "AC-01",
          "status": "ACTIVE",
          "apiAutomationIds": [
            "TC-REL-DOCS-API-001"
          ],
          "uiAutomationIds": [],
          "stepCount": 1
        },
        "TC-REL-DOCS-API-002": {
          "featureId": "REQ-REL-DOCS",
          "acId": "AC-06",
          "status": "ACTIVE",
          "apiAutomationIds": [
            "TC-REL-DOCS-API-002"
          ],
          "uiAutomationIds": [],
          "stepCount": 1
        },
        "TC-REL-DOCS-API-003": {
          "featureId": "REQ-REL-DOCS",
          "acId": "AC-06",
          "status": "ACTIVE",
          "apiAutomationIds": [
            "TC-REL-DOCS-API-003"
          ],
          "uiAutomationIds": [],
          "stepCount": 1
        },
        "TC-REL-DOCS-API-004": {
          "featureId": "REQ-REL-DOCS",
          "acId": "AC-09",
          "status": "ACTIVE",
          "apiAutomationIds": [
            "TC-REL-DOCS-API-004"
          ],
          "uiAutomationIds": [],
          "stepCount": 1
        },
        "TC-REL-DOCS-API-005": {
          "featureId": "REQ-REL-DOCS",
          "acId": "AC-06",
          "status": "ACTIVE",
          "apiAutomationIds": [
            "TC-REL-DOCS-API-005"
          ],
          "uiAutomationIds": [],
          "stepCount": 1
        },
        "TC-REL-DOCS-API-006": {
          "featureId": "REQ-REL-DOCS",
          "acId": "AC-09",
          "status": "ACTIVE",
          "apiAutomationIds": [
            "TC-REL-DOCS-API-006"
          ],
          "uiAutomationIds": [],
          "stepCount": 1
        },
        "TC-REL-DOCS-API-007": {
          "featureId": "REQ-REL-DOCS",
          "acId": "AC-06",
          "status": "ACTIVE",
          "apiAutomationIds": [
            "TC-REL-DOCS-API-007"
          ],
          "uiAutomationIds": [],
          "stepCount": 1
        },
        "TC-REL-DOCS-API-008": {
          "featureId": "REQ-REL-DOCS",
          "acId": "AC-08",
          "status": "ACTIVE",
          "apiAutomationIds": [
            "TC-REL-DOCS-API-008"
          ],
          "uiAutomationIds": [],
          "stepCount": 1
        },
        "TC-REL-DOCS-UI-001": {
          "featureId": "REQ-REL-DOCS",
          "acId": "AC-03",
          "status": "ACTIVE",
          "apiAutomationIds": [],
          "uiAutomationIds": [
            "TC-REL-DOCS-UI-001"
          ],
          "stepCount": 1
        },
        "TC-REL-DOCS-UI-002": {
          "featureId": "REQ-REL-DOCS",
          "acId": "AC-02",
          "status": "ACTIVE",
          "apiAutomationIds": [],
          "uiAutomationIds": [
            "TC-REL-DOCS-UI-002"
          ],
          "stepCount": 1
        },
        "TC-REL-DOCS-UI-003": {
          "featureId": "REQ-REL-DOCS",
          "acId": "AC-02",
          "status": "ACTIVE",
          "apiAutomationIds": [],
          "uiAutomationIds": [
            "TC-REL-DOCS-UI-003"
          ],
          "stepCount": 1
        },
        "TC-REL-DOCS-UI-004": {
          "featureId": "REQ-REL-DOCS",
          "acId": "AC-05",
          "status": "ACTIVE",
          "apiAutomationIds": [],
          "uiAutomationIds": [
            "TC-REL-DOCS-UI-004"
          ],
          "stepCount": 1
        },
        "TC-REL-DOCS-UI-005": {
          "featureId": "REQ-REL-DOCS",
          "acId": "AC-04",
          "status": "ACTIVE",
          "apiAutomationIds": [],
          "uiAutomationIds": [
            "TC-REL-DOCS-UI-005"
          ],
          "stepCount": 1
        },
        "TC-REL-DOCS-UI-006": {
          "featureId": "REQ-REL-DOCS",
          "acId": "AC-01",
          "status": "ACTIVE",
          "apiAutomationIds": [],
          "uiAutomationIds": [
            "TC-REL-DOCS-UI-006"
          ],
          "stepCount": 1
        },
        "TC-REL-DOCS-UI-007": {
          "featureId": "REQ-REL-DOCS",
          "acId": "AC-07",
          "status": "ACTIVE",
          "apiAutomationIds": [],
          "uiAutomationIds": [
            "TC-REL-DOCS-UI-007"
          ],
          "stepCount": 1
        },
        "TC-REL-DOCS-UI-008": {
          "featureId": "REQ-REL-DOCS",
          "acId": "AC-07",
          "status": "ACTIVE",
          "apiAutomationIds": [],
          "uiAutomationIds": [
            "TC-REL-DOCS-UI-008"
          ],
          "stepCount": 1
        },
        "TC-REL-DOCS-UI-009": {
          "featureId": "REQ-REL-DOCS",
          "acId": "AC-09",
          "status": "ACTIVE",
          "apiAutomationIds": [],
          "uiAutomationIds": [
            "TC-REL-DOCS-UI-009"
          ],
          "stepCount": 1
        },
        "TC-REL-DOCS-API-009": {
          "featureId": "REQ-REL-DOCS",
          "acId": "AC-06",
          "status": "ACTIVE",
          "apiAutomationIds": [
            "TC-REL-DOCS-API-009"
          ],
          "uiAutomationIds": [],
          "stepCount": 1
        },
        "TC-REL-DOCS-UI-010": {
          "featureId": "REQ-REL-DOCS",
          "acId": "AC-08",
          "status": "ACTIVE",
          "apiAutomationIds": [],
          "uiAutomationIds": [
            "TC-REL-DOCS-UI-010"
          ],
          "stepCount": 1
        }
      }
    }
  },
  "verified": true
}
```
