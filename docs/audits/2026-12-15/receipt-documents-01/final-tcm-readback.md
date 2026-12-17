# Final TCM readback

Уточнення 2026-12-16 для `TC-REL-DOCS-UI-010`: користувач підтвердив копіювання dev-бази без файлів. Поточна класифікація — **BLOCKED середовищем**, не дефект продукту. Сирі результати нижче збережені без змін. [Перевірена корекція TCM](../../2026-12-16/receipt-documents-environment-classification-01/report.md).

Last explicit agreements for counter and XLSX, automation links, all latest actual statuses, adjacent contract and PASS verified. ERP environment: dev.

```json
[
  {
    "environment": "production",
    "endpoint": "http://tcm.local",
    "feature": {
      "id": 228,
      "featureId": "REQ-REL-DOCS",
      "title": "Документи отримання — до 5 файлів",
      "description": "Контракт користувача 2026-12-15: 5 документів / 50 МБ, форма, журнал, редагування, міграція.",
      "documentation": "# REQ-REL-DOCS — документи отримання\n\nКонтракт користувача від 2026-12-15. ERP: dev. Макет: https://claude.ai/artifact/9ogLnMfn7qVtjtrn4zUAut#page-dcb81aee8d83 (вебінструмент не отримав вміст).\n\n- **AC-01.** У формі «Отримано» поле «Фото накладної» замінено на «Документи». Додавання кнопкою «+ Додати файли», кількох одразу, послідовними виборами та перетягуванням. Формати PDF, JPG, PNG, XLSX.\n- **AC-02.** Не більше п’яти файлів. На п’яти кнопка неактивна, drop не додає. При виборі понад вільні місця додаються перші допустимі файли та показується «Можна додати не більше 5 файлів».\n- **AC-03.** Будь-який файл прибирається ×. Бейдж має назву, довга назва обрізається та повністю доступна в підказці. «Оплата готівкою» у рядку заголовка «Документи»; решта форми збережена.\n- **AC-04.** Сума розмірів до 50 МБ, окремого ліміту немає. Лічильник «Разом: X МБ з 50 МБ» завжди видимий. Цей текст явно прийнято користувачем 2026-12-15 замість початкового «Разом: X з 50 МБ». Понад ліміт лічильник і бейджі файлів, що перетнули межу в порядку додавання, червоні, помилка «Перевищено загальний розмір на N МБ.», «Підтвердити» неактивна до усунення перевищення.\n- **AC-05.** Недозволений формат не додається: «Формат не підтримується: <назва файлу>».\n- **AC-06.** Backend перевіряє 5 файлів і 50 МБ під час створення й редагування, враховуючи збережені файли після запитаних видалень. Відхилена операція атомарна. Паралельні зміни не обходять інваріант.\n- **AC-07.** У списку біля оплати скрепка; один файл одразу завантажується, tooltip містить назву. Кілька: badge кількості, попап «Документи · N», підзаголовок «№ накладної · постачальник». Сині назви PDF, JPG і PNG відкривають файл у новій вкладці; клік назви XLSX завантажує файл без нової вкладки — явно прийнято користувачем 2026-12-15. Для кожного файла є окремий download і «Завантажити всі (.zip)». Без файлів — сіре «без документів». Вміст download/zip точний; спільний компонент зі списанням витрат.\n- **AC-08.** Справжні старі отримання з «Фото накладної» після міграції показують старий файл у списку. Створення через legacy multipart `file` перевіряє сумісність API, але не доводить міграцію історичних даних.\n- **AC-09.** UI/API редагування дозволяють додати й видалити документи з повторним читанням. Файли сусіднього отримання, контрольна локація та кількість ресурсу незмінні. Чужий file ID/scope не розкриває документ.\n\nДля числових граничних перевірок використовується 1 МБ = 1 048 576 байтів — поточна одиниця обох реалізацій. Текст лічильника перевіряється за останньою явною домовленістю вище. Попередній FAIL через додаткове «МБ» збережено в історії; після прийняття користувачем це погоджена поведінка, а не чинний дефект.\n\nРизик перегонів: два append до одного отримання можуть обійти 5/50 або втратити документ. Перевіряються barrier, прогріті клієнти, часовий overlap, GET результату; клієнтський overlap не доводить одночасність транзакцій БД.\n",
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
        "updatedAt": "2026-12-15T16:01:24.168947"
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
        "updatedAt": "2026-12-15T16:01:24.372166"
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
        "updatedAt": "2026-12-15T16:01:24.549859"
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
        "updatedAt": "2026-12-15T16:01:24.75817"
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
        "updatedAt": "2026-12-15T16:01:24.96663"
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
        "updatedAt": "2026-12-15T16:01:25.163308"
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
        "updatedAt": "2026-12-15T16:01:25.38347"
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
        "updatedAt": "2026-12-15T16:01:25.608747"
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
        "updatedAt": "2026-12-15T16:01:25.813581"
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
        "updatedAt": "2026-12-15T16:01:26.018898"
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
        "updatedAt": "2026-12-15T16:01:26.226409"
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
        "updatedAt": "2026-12-15T16:01:26.433038"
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
        "updatedAt": "2026-12-15T16:01:26.622909"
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
        "updatedAt": "2026-12-15T16:01:26.823494"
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
        "updatedAt": "2026-12-15T16:01:27.03662"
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
        "updatedAt": "2026-12-15T16:05:05.123044"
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
        "updatedAt": "2026-12-15T16:01:27.422305"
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
        "updatedAt": "2026-12-15T16:01:27.627252"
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
        "preconditions": "ERP dev; ADMIN; власні динамічні parent/recipient/control/supplier і ресурс; cleanup з повторним GET.",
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
        "updatedAt": "2026-12-15T16:01:27.822585"
      }
    ],
    "latestResults": {
      "TC-REL-DOCS-UI-002": {
        "testCaseId": "TC-REL-DOCS-UI-002",
        "status": "PASS",
        "durationMs": 2739,
        "executedAt": "2026-12-15T17:37:05",
        "errorMessage": null,
        "sourceRun": "receipt-documents-dev-01"
      },
      "TC-REL-DOCS-UI-007": {
        "testCaseId": "TC-REL-DOCS-UI-007",
        "status": "PASS",
        "durationMs": 8126,
        "executedAt": "2026-12-15T17:37:08",
        "errorMessage": null,
        "sourceRun": "receipt-documents-dev-01"
      },
      "TC-REL-DOCS-UI-004": {
        "testCaseId": "TC-REL-DOCS-UI-004",
        "status": "PASS",
        "durationMs": 4459,
        "executedAt": "2026-12-15T17:38:00",
        "errorMessage": null,
        "sourceRun": "receipt-documents-dev-01"
      },
      "TC-REL-DOCS-UI-006": {
        "testCaseId": "TC-REL-DOCS-UI-006",
        "status": "PASS",
        "durationMs": 8431,
        "executedAt": "2026-12-15T17:36:38",
        "errorMessage": null,
        "sourceRun": "receipt-documents-corrected-02"
      },
      "TC-REL-DOCS-API-004": {
        "testCaseId": "TC-REL-DOCS-API-004",
        "status": "PASS",
        "durationMs": 12018,
        "executedAt": "2026-12-15T17:35:49",
        "errorMessage": null,
        "sourceRun": "receipt-documents-corrected-02"
      },
      "TC-REL-DOCS-API-003": {
        "testCaseId": "TC-REL-DOCS-API-003",
        "status": "PASS",
        "durationMs": 281684,
        "executedAt": "2026-12-15T17:31:22",
        "errorMessage": null,
        "sourceRun": "receipt-documents-dev-01"
      },
      "TC-REL-DOCS-UI-008": {
        "testCaseId": "TC-REL-DOCS-UI-008",
        "status": "PASS",
        "durationMs": 13385,
        "executedAt": "2026-12-15T18:03:35",
        "errorMessage": null,
        "sourceRun": "receipt-documents-xlsx-06"
      },
      "TC-REL-DOCS-API-006": {
        "testCaseId": "TC-REL-DOCS-API-006",
        "status": "PASS",
        "durationMs": 5449,
        "executedAt": "2026-12-15T17:31:04",
        "errorMessage": null,
        "sourceRun": "receipt-documents-dev-01"
      },
      "TC-REL-DOCS-UI-010": {
        "testCaseId": "TC-REL-DOCS-UI-010",
        "status": "FAIL",
        "durationMs": 11860,
        "executedAt": "2026-12-15T17:46:18",
        "errorMessage": "DATA AVAILABILITY / BLOCKED: усі 20 відібраних незмінених історичних файлів (created/updated до V251, size NULL) повернули 404; доступність фізичних об’єктів до міграції невідома. Причина не встановлена; це не доказ регресії саме V251. Фактичний TestNG статус FAIL збережений.\n[An actual pre-V251 file must be available for the UI migration check] \r\nExpecting actual not to be null",
        "sourceRun": "receipt-documents-final-03"
      },
      "TC-REL-DOCS-API-008": {
        "testCaseId": "TC-REL-DOCS-API-008",
        "status": "PASS",
        "durationMs": 1799,
        "executedAt": "2026-12-15T17:31:18",
        "errorMessage": null,
        "sourceRun": "receipt-documents-dev-01"
      },
      "TC-REL-DOCS-UI-005": {
        "testCaseId": "TC-REL-DOCS-UI-005",
        "status": "PASS",
        "durationMs": 6340,
        "executedAt": "2026-12-15T17:46:30",
        "errorMessage": null,
        "sourceRun": "receipt-documents-final-03"
      },
      "TC-REL-DOCS-API-009": {
        "testCaseId": "TC-REL-DOCS-API-009",
        "status": "PASS",
        "durationMs": 80637,
        "executedAt": "2026-12-15T17:44:43",
        "errorMessage": null,
        "sourceRun": "receipt-documents-final-03"
      },
      "TC-REL-DOCS-API-001": {
        "testCaseId": "TC-REL-DOCS-API-001",
        "status": "PASS",
        "durationMs": 7836,
        "executedAt": "2026-12-15T17:36:01",
        "errorMessage": null,
        "sourceRun": "receipt-documents-corrected-02"
      },
      "TC-REL-DOCS-UI-009": {
        "testCaseId": "TC-REL-DOCS-UI-009",
        "status": "PASS",
        "durationMs": 14720,
        "executedAt": "2026-12-15T17:46:47",
        "errorMessage": null,
        "sourceRun": "receipt-documents-final-03"
      },
      "TC-REL-DOCS-API-002": {
        "testCaseId": "TC-REL-DOCS-API-002",
        "status": "PASS",
        "durationMs": 2387,
        "executedAt": "2026-12-15T17:31:19",
        "errorMessage": null,
        "sourceRun": "receipt-documents-dev-01"
      },
      "TC-REL-DOCS-UI-003": {
        "testCaseId": "TC-REL-DOCS-UI-003",
        "status": "PASS",
        "durationMs": 3542,
        "executedAt": "2026-12-15T17:36:42",
        "errorMessage": null,
        "sourceRun": "receipt-documents-dev-01"
      },
      "TC-REL-DOCS-API-005": {
        "testCaseId": "TC-REL-DOCS-API-005",
        "status": "PASS",
        "durationMs": 118913,
        "executedAt": "2026-12-15T17:29:05",
        "errorMessage": null,
        "sourceRun": "receipt-documents-dev-01"
      },
      "TC-REL-DOCS-UI-001": {
        "testCaseId": "TC-REL-DOCS-UI-001",
        "status": "PASS",
        "durationMs": 5771,
        "executedAt": "2026-12-15T17:58:32",
        "errorMessage": null,
        "sourceRun": "receipt-documents-counter-05"
      },
      "TC-REL-DOCS-API-007": {
        "testCaseId": "TC-REL-DOCS-API-007",
        "status": "PASS",
        "durationMs": 11424,
        "executedAt": "2026-12-15T17:35:37",
        "errorMessage": null,
        "sourceRun": "receipt-documents-corrected-02"
      }
    },
    "adjacentFeature": {
      "id": 229,
      "featureId": "REQ-WMS-EXPENSE",
      "title": "Списання витрат",
      "description": "Людей × годин; одна дата; FIFO/попартійне списання, вкладення, журнал та Excel.",
      "documentation": "# REQ-WMS-EXPENSE — Списання витрат\n\nПогоджений контракт від 07.12.2026. ERP: dev (`https://dev.cukerochka.sbs`, API `/server`).\n\n## Уточнення користувача\n\nЛише режим «людей × годин» і одна дата. Персональний облік, шаблони змін/команд,\nсектори годин і багатоденний період виключено. Вкладення відкриваються у новій\nвкладці; партія обирається при попартійному обліку, решта списується FIFO.\nZIP не є критерієм приймання поточного обсягу. Собівартість та серійне обладнання\nпоза обсягом. Кількість матеріалу задається загалом на списання.\n\nЗа додатковим запитом користувача перевірено чинну навігацію: `PageTabs`\nприховує смугу, коли доступна лише одна сторінка. Зміна локації переводить\nна першу дозволену сторінку; групу «Списання» після цього відкривають повторно.\nНа локації без EXPENSE_WRITE_OFF перевіряється доступність сторінки МШП\nчерез сайдбар і відсутність вкладки витрат; видима смуга з однією вкладкою\nне використовується як самостійний критерій.\n\n07.12.2026 користувач окремо підтвердив як вимогу: на вкладці\n«Списання МШП» має бути доступний пошук за описом списання.\nВідсутність цього поля в поточній реалізації не скасовує вимогу.\nЗв'язок: AC-07 → TC-EXP-UI-004; поточний результат — FAIL.\n\n## Критерії приймання\n\n- AC-01: Сайдбар «Списання», вкладки «Списання витрат» (лише де доступна фіча)\n  та «Списання МШП». Кнопки «Нове списання» й «Експорт в Excel».\n- AC-02: Опис, додатний відпрацьований час і хоча б одна позиція сировини\n  обов'язкові. Кількість додатна й не перевищує залишок. Відмова атомарна.\n- AC-03: Збереження зменшує залишки вибраної в сайдбарі локації точно на\n  кількості матеріалів. Повторний GET зберігає опис, дату, людей, години,\n  людино-години, автора та матеріали. Контрольна локація не змінюється.\n- AC-04: Редагування замінює рух залишків; враховує власне попереднє списання.\n  Видалення повертає сировину до вихідних партій. Чужа локація не дозволяє\n  читати, редагувати чи видаляти запис.\n- AC-05: FIFO для звичайного обліку, явний вибір партії для попартійного.\n  Не змінюються невибрані партії; видалення відновлює вихідний стан.\n- AC-06: Форма має людей −/+, години з кроком 0,5 та пресети 4/6/8/12.\n  Людино-години = люди × години. Дата за замовчуванням сьогодні (Kyiv).\n  Локація береться із сайдбара, у формі лише для читання. Додавання/видалення\n  матеріалів, доступний залишок та одиниця виміру; перевищення підсвічується\n  й блокує «Списати» до виправлення.\n- AC-07: Фільтри ресурсу, категорії, періоду та опису працюють разом у поточній\n  області локацій. Підсумки: кількість списань, позицій сировини, людино-годин.\n  Excel містить саме відфільтровані дані. На вкладці «Списання МШП»\n  обов'язково доступний пошук за описом списання; користувач окремо\n  підтвердив цю вимогу 07.12.2026.\n- AC-08: Журнал має колонки Дата, Локація, Ресурси, Створив, Опис,\n  Люди · люд-год, Дії. Під описом — спільна скрепка документів: один файл\n  завантажується одразу, кілька відкривають попап «Документи · N». Назви PDF/JPG/PNG\n  відкривають нову вкладку; назва XLSX завантажує файл. Є окреме завантаження і ZIP\n  (REQ-REL-DOCS, явна домовленість 2026-12-15).\n  Перегляд містить номер, дату, локацію, звіт, автора/час, редактора,\n  вкладення та матеріали. Редагування й видалення доступні з журналу.\n- AC-09: Без відповідного права прямий API та UI не обходять доступ.\n  Доступ прив'язаний до динамічно створених локацій тесту.\n- AC-10: Конкурентні списання не створюють від'ємного залишку, подвійного\n  списання, часткового запису або повторного номера. Сумісні запити\n  зберігаються окремо; конфліктні мають контрольовану відмову.\n\n## Автоматизація й виконання\n\nПідтримуваний suite: `expense-write-off`; API — `ExpenseWriteOffApiTest`,\nUI — `ExpenseWriteOffUiTest`. Ізольовані локації, ресурси, отримання та\nактори; підготовка через ADMIN, cleanup за власними ID з повторним GET.\nЗвіт поточного виконання: [expense-write-off-01](audits/2026-12-07/expense-write-off-01/report.md).\n",
      "module": "WMS",
      "priority": "HIGH",
      "status": "ACTIVE",
      "treeDepth": 0,
      "parentFeatureId": null,
      "acceptanceCriteria": [
        {
          "id": 1241,
          "acId": "AC-01",
          "text": "Сайдбар «Списання», вкладки «Списання витрат» (лише де доступна фіча) та «Списання МШП». Кнопки «Нове списання» й «Експорт в Excel».",
          "featureDbId": 229,
          "featureId": "REQ-WMS-EXPENSE",
          "featureTitle": "Списання витрат",
          "testIds": []
        },
        {
          "id": 1242,
          "acId": "AC-02",
          "text": "Опис, додатний відпрацьований час і хоча б одна позиція сировини обов'язкові. Кількість додатна й не перевищує залишок. Відмова атомарна.",
          "featureDbId": 229,
          "featureId": "REQ-WMS-EXPENSE",
          "featureTitle": "Списання витрат",
          "testIds": []
        },
        {
          "id": 1243,
          "acId": "AC-03",
          "text": "Збереження зменшує залишки вибраної в сайдбарі локації точно на кількості матеріалів. Повторний GET зберігає опис, дату, людей, години, людино-години, автора та матеріали. Контрольна локація не змінюється.",
          "featureDbId": 229,
          "featureId": "REQ-WMS-EXPENSE",
          "featureTitle": "Списання витрат",
          "testIds": []
        },
        {
          "id": 1244,
          "acId": "AC-04",
          "text": "Редагування замінює рух залишків; враховує власне попереднє списання. Видалення повертає сировину до вихідних партій. Чужа локація не дозволяє читати, редагувати чи видаляти запис.",
          "featureDbId": 229,
          "featureId": "REQ-WMS-EXPENSE",
          "featureTitle": "Списання витрат",
          "testIds": []
        },
        {
          "id": 1245,
          "acId": "AC-05",
          "text": "FIFO для звичайного обліку, явний вибір партії для попартійного. Не змінюються невибрані партії; видалення відновлює вихідний стан.",
          "featureDbId": 229,
          "featureId": "REQ-WMS-EXPENSE",
          "featureTitle": "Списання витрат",
          "testIds": []
        },
        {
          "id": 1246,
          "acId": "AC-06",
          "text": "Форма має людей −/+, години з кроком 0,5 та пресети 4/6/8/12. Людино-години = люди × години. Дата за замовчуванням сьогодні (Kyiv). Локація береться із сайдбара, у формі лише для читання. Додавання/видалення матеріалів, доступний залишок та одиниця виміру; перевищення підсвічується й блокує «Списати» до виправлення.",
          "featureDbId": 229,
          "featureId": "REQ-WMS-EXPENSE",
          "featureTitle": "Списання витрат",
          "testIds": []
        },
        {
          "id": 1247,
          "acId": "AC-07",
          "text": "Фільтри ресурсу, категорії, періоду та опису працюють разом у поточній області локацій. Підсумки: кількість списань, позицій сировини, людино-годин. Excel містить саме відфільтровані дані. На вкладці «Списання МШП» обов'язково доступний пошук за описом списання; користувач окремо підтвердив цю вимогу 07.12.2026.",
          "featureDbId": 229,
          "featureId": "REQ-WMS-EXPENSE",
          "featureTitle": "Списання витрат",
          "testIds": []
        },
        {
          "id": 1248,
          "acId": "AC-08",
          "text": "Журнал має колонки Дата, Локація, Ресурси, Створив, Опис, Люди · люд-год, Дії. Під описом — спільна скрепка документів: один файл завантажується одразу; кілька відкривають попап Документи · N. Назви PDF/JPG/PNG відкривають нову вкладку, назва XLSX завантажує файл; є окремий download і ZIP. Остання явна домовленість 2026-12-15. Перегляд містить номер, дату, локацію, звіт, автора/час, редактора, вкладення та матеріали. Редагування й видалення доступні з журналу.",
          "featureDbId": 229,
          "featureId": "REQ-WMS-EXPENSE",
          "featureTitle": "Списання витрат",
          "testIds": [
            "TC-EXP-UI-003"
          ]
        },
        {
          "id": 1249,
          "acId": "AC-09",
          "text": "Без відповідного права прямий API та UI не обходять доступ. Доступ прив'язаний до динамічно створених локацій тесту.",
          "featureDbId": 229,
          "featureId": "REQ-WMS-EXPENSE",
          "featureTitle": "Списання витрат",
          "testIds": []
        },
        {
          "id": 1250,
          "acId": "AC-10",
          "text": "Конкурентні списання не створюють від'ємного залишку, подвійного списання, часткового запису або повторного номера. Сумісні запити зберігаються окремо; конфліктні мають контрольовану відмову.",
          "featureDbId": 229,
          "featureId": "REQ-WMS-EXPENSE",
          "featureTitle": "Списання витрат",
          "testIds": []
        }
      ]
    },
    "adjacentCase": {
      "id": 2876,
      "testId": "TC-EXP-UI-003",
      "title": "Створення, перегляд, редагування, видалення й вкладення",
      "description": "ExpenseWriteOffUiTest#createEditDeleteAndAttachment; suite expense-write-off. docs/REQ-WMS-EXPENSE.md.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev. Власні локації A/B, постачальник і ресурси; ADMIN для підготовки. Cleanup лише власних ID.",
      "testData": null,
      "expectedResult": "UI create/edit/delete зберігає дані й точні залишки; одна спільна скрепка одразу завантажує PNG з оригінальною назвою та точними байтами; контрольна локація незмінна, delete відновлює baseline.",
      "tags": "expense-write-off,dev",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-EXP-UI-003"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-15T17:35:42",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1248,
      "acId": "AC-08",
      "featureDbId": 229,
      "featureId": "REQ-WMS-EXPENSE",
      "featureTitle": "Списання витрат",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Через UI створити 2 raw, 2 людей × 0,5 години з PNG-вкладенням.",
          "expectedText": "Крок виконано; власні ID відстежуються для cleanup."
        },
        {
          "stepOrder": 2,
          "actionText": "Переглянути запис і повторно GET дані; звірити склад і байти файла.",
          "expectedText": "Крок виконано; власні ID відстежуються для cleanup."
        },
        {
          "stepOrder": 3,
          "actionText": "З журналу натиснути скрепку одного файла; звірити tooltip, назву й точні завантажені байти; відредагувати кількість до 10 й опис через UI.",
          "expectedText": "Крок виконано; власні ID відстежуються для cleanup."
        },
        {
          "stepOrder": 4,
          "actionText": "Видалити з журналу, підтвердити 404 та відновлення baseline.",
          "expectedText": "UI create/edit/delete зберігає дані й точні залишки; одна спільна скрепка одразу завантажує PNG з оригінальною назвою та точними байтами; контрольна локація незмінна, delete відновлює baseline."
        }
      ],
      "createdAt": "2026-12-15T15:33:49.007553",
      "updatedAt": "2026-12-15T16:02:11.86688"
    },
    "verified": true
  },
  {
    "environment": "stage",
    "endpoint": "http://localhost:18100",
    "feature": {
      "id": 159,
      "featureId": "REQ-REL-DOCS",
      "title": "Документи отримання — до 5 файлів",
      "description": "Контракт користувача 2026-12-15: 5 документів / 50 МБ, форма, журнал, редагування, міграція.",
      "documentation": "# REQ-REL-DOCS — документи отримання\n\nКонтракт користувача від 2026-12-15. ERP: dev. Макет: https://claude.ai/artifact/9ogLnMfn7qVtjtrn4zUAut#page-dcb81aee8d83 (вебінструмент не отримав вміст).\n\n- **AC-01.** У формі «Отримано» поле «Фото накладної» замінено на «Документи». Додавання кнопкою «+ Додати файли», кількох одразу, послідовними виборами та перетягуванням. Формати PDF, JPG, PNG, XLSX.\n- **AC-02.** Не більше п’яти файлів. На п’яти кнопка неактивна, drop не додає. При виборі понад вільні місця додаються перші допустимі файли та показується «Можна додати не більше 5 файлів».\n- **AC-03.** Будь-який файл прибирається ×. Бейдж має назву, довга назва обрізається та повністю доступна в підказці. «Оплата готівкою» у рядку заголовка «Документи»; решта форми збережена.\n- **AC-04.** Сума розмірів до 50 МБ, окремого ліміту немає. Лічильник «Разом: X МБ з 50 МБ» завжди видимий. Цей текст явно прийнято користувачем 2026-12-15 замість початкового «Разом: X з 50 МБ». Понад ліміт лічильник і бейджі файлів, що перетнули межу в порядку додавання, червоні, помилка «Перевищено загальний розмір на N МБ.», «Підтвердити» неактивна до усунення перевищення.\n- **AC-05.** Недозволений формат не додається: «Формат не підтримується: <назва файлу>».\n- **AC-06.** Backend перевіряє 5 файлів і 50 МБ під час створення й редагування, враховуючи збережені файли після запитаних видалень. Відхилена операція атомарна. Паралельні зміни не обходять інваріант.\n- **AC-07.** У списку біля оплати скрепка; один файл одразу завантажується, tooltip містить назву. Кілька: badge кількості, попап «Документи · N», підзаголовок «№ накладної · постачальник». Сині назви PDF, JPG і PNG відкривають файл у новій вкладці; клік назви XLSX завантажує файл без нової вкладки — явно прийнято користувачем 2026-12-15. Для кожного файла є окремий download і «Завантажити всі (.zip)». Без файлів — сіре «без документів». Вміст download/zip точний; спільний компонент зі списанням витрат.\n- **AC-08.** Справжні старі отримання з «Фото накладної» після міграції показують старий файл у списку. Створення через legacy multipart `file` перевіряє сумісність API, але не доводить міграцію історичних даних.\n- **AC-09.** UI/API редагування дозволяють додати й видалити документи з повторним читанням. Файли сусіднього отримання, контрольна локація та кількість ресурсу незмінні. Чужий file ID/scope не розкриває документ.\n\nДля числових граничних перевірок використовується 1 МБ = 1 048 576 байтів — поточна одиниця обох реалізацій. Текст лічильника перевіряється за останньою явною домовленістю вище. Попередній FAIL через додаткове «МБ» збережено в історії; після прийняття користувачем це погоджена поведінка, а не чинний дефект.\n\nРизик перегонів: два append до одного отримання можуть обійти 5/50 або втратити документ. Перевіряються barrier, прогріті клієнти, часовий overlap, GET результату; клієнтський overlap не доводить одночасність транзакцій БД.\n",
      "module": "REL",
      "priority": "HIGH",
      "status": "ACTIVE",
      "treeDepth": 0,
      "parentFeatureId": null,
      "acceptanceCriteria": [
        {
          "id": 773,
          "acId": "AC-01",
          "text": "У формі «Отримано» поле «Фото накладної» замінено на «Документи». Додавання кнопкою «+ Додати файли», кількох одразу, послідовними виборами та перетягуванням. Формати PDF, JPG, PNG, XLSX.",
          "featureDbId": 159,
          "featureId": "REQ-REL-DOCS",
          "featureTitle": "Документи отримання — до 5 файлів",
          "testIds": [
            "TC-REL-DOCS-API-001",
            "TC-REL-DOCS-UI-006"
          ]
        },
        {
          "id": 774,
          "acId": "AC-02",
          "text": "Не більше п’яти файлів. На п’яти кнопка неактивна, drop не додає. При виборі понад вільні місця додаються перші допустимі файли та показується «Можна додати не більше 5 файлів».",
          "featureDbId": 159,
          "featureId": "REQ-REL-DOCS",
          "featureTitle": "Документи отримання — до 5 файлів",
          "testIds": [
            "TC-REL-DOCS-UI-002",
            "TC-REL-DOCS-UI-003"
          ]
        },
        {
          "id": 775,
          "acId": "AC-03",
          "text": "Будь-який файл прибирається ×. Бейдж має назву, довга назва обрізається та повністю доступна в підказці. «Оплата готівкою» у рядку заголовка «Документи»; решта форми збережена.",
          "featureDbId": 159,
          "featureId": "REQ-REL-DOCS",
          "featureTitle": "Документи отримання — до 5 файлів",
          "testIds": [
            "TC-REL-DOCS-UI-001"
          ]
        },
        {
          "id": 776,
          "acId": "AC-04",
          "text": "Сума розмірів до 50 МБ, окремого ліміту немає. Лічильник «Разом: X МБ з 50 МБ» завжди видимий. Цей текст явно прийнято користувачем 2026-12-15 замість початкового «Разом: X з 50 МБ». Понад ліміт лічильник і бейджі файлів, що перетнули межу в порядку додавання, червоні, помилка «Перевищено загальний розмір на N МБ.», «Підтвердити» неактивна до усунення перевищення.",
          "featureDbId": 159,
          "featureId": "REQ-REL-DOCS",
          "featureTitle": "Документи отримання — до 5 файлів",
          "testIds": [
            "TC-REL-DOCS-UI-005"
          ]
        },
        {
          "id": 777,
          "acId": "AC-05",
          "text": "Недозволений формат не додається: «Формат не підтримується: <назва файлу>».",
          "featureDbId": 159,
          "featureId": "REQ-REL-DOCS",
          "featureTitle": "Документи отримання — до 5 файлів",
          "testIds": [
            "TC-REL-DOCS-UI-004"
          ]
        },
        {
          "id": 778,
          "acId": "AC-06",
          "text": "Backend перевіряє 5 файлів і 50 МБ під час створення й редагування, враховуючи збережені файли після запитаних видалень. Відхилена операція атомарна. Паралельні зміни не обходять інваріант.",
          "featureDbId": 159,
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
          "id": 779,
          "acId": "AC-07",
          "text": "У списку біля оплати скрепка; один файл одразу завантажується, tooltip містить назву. Кілька: badge кількості, попап «Документи · N», підзаголовок «№ накладної · постачальник». Сині назви PDF, JPG і PNG відкривають файл у новій вкладці; клік назви XLSX завантажує файл без нової вкладки — явно прийнято користувачем 2026-12-15. Для кожного файла є окремий download і «Завантажити всі (.zip)». Без файлів — сіре «без документів». Вміст download/zip точний; спільний компонент зі списанням витрат.",
          "featureDbId": 159,
          "featureId": "REQ-REL-DOCS",
          "featureTitle": "Документи отримання — до 5 файлів",
          "testIds": [
            "TC-REL-DOCS-UI-007",
            "TC-REL-DOCS-UI-008"
          ]
        },
        {
          "id": 780,
          "acId": "AC-08",
          "text": "Справжні старі отримання з «Фото накладної» після міграції показують старий файл у списку. Створення через legacy multipart `file` перевіряє сумісність API, але не доводить міграцію історичних даних.",
          "featureDbId": 159,
          "featureId": "REQ-REL-DOCS",
          "featureTitle": "Документи отримання — до 5 файлів",
          "testIds": [
            "TC-REL-DOCS-API-008",
            "TC-REL-DOCS-UI-010"
          ]
        },
        {
          "id": 781,
          "acId": "AC-09",
          "text": "UI/API редагування дозволяють додати й видалити документи з повторним читанням. Файли сусіднього отримання, контрольна локація та кількість ресурсу незмінні. Чужий file ID/scope не розкриває документ.",
          "featureDbId": 159,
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
        "id": 1798,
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
        "acceptanceCriterionId": 773,
        "acId": "AC-01",
        "featureDbId": 159,
        "featureId": "REQ-REL-DOCS",
        "featureTitle": "Документи отримання — до 5 файлів",
        "steps": [
          {
            "stepOrder": 1,
            "actionText": "Multipart request + files: PDF, PNG, JPG, XLSX і PDF; GET; download кожного та ZIP.",
            "expectedText": "П’ять оригінальних назв і точні байти; ZIP має лише ці файли; stock +1, контроль 0."
          }
        ],
        "createdAt": "2026-12-15T15:24:31.935327",
        "updatedAt": "2026-12-15T16:01:34.953403"
      },
      {
        "id": 1799,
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
        "acceptanceCriterionId": 778,
        "acId": "AC-06",
        "featureDbId": 159,
        "featureId": "REQ-REL-DOCS",
        "featureTitle": "Документи отримання — до 5 файлів",
        "steps": [
          {
            "stepOrder": 1,
            "actionText": "POST з шістьма PDF; повторний GET scoped journal і stock.",
            "expectedText": "400; список і залишок не змінилися."
          }
        ],
        "createdAt": "2026-12-15T15:24:36.271804",
        "updatedAt": "2026-12-15T16:01:35.156703"
      },
      {
        "id": 1800,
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
        "acceptanceCriterionId": 778,
        "acId": "AC-06",
        "featureDbId": 159,
        "featureId": "REQ-REL-DOCS",
        "featureTitle": "Документи отримання — до 5 файлів",
        "steps": [
          {
            "stepOrder": 1,
            "actionText": "Один PDF рівно 50 МіБ, GET/download; окремий POST 50 МіБ +1 байт.",
            "expectedText": "Рівно 50 дозволено; більше відхилено без часткового receipt/stock."
          }
        ],
        "createdAt": "2026-12-15T15:24:40.548489",
        "updatedAt": "2026-12-15T16:01:35.309211"
      },
      {
        "id": 1801,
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
        "acceptanceCriterionId": 781,
        "acId": "AC-09",
        "featureDbId": 159,
        "featureId": "REQ-REL-DOCS",
        "featureTitle": "Документи отримання — до 5 файлів",
        "steps": [
          {
            "stepOrder": 1,
            "actionText": "П’ять файлів; додати шостий; видалити один + додати новий; GET обох отримань.",
            "expectedText": "Шостий відхилено; заміна дозволена; старий file ID недоступний; sibling і stock незмінні."
          }
        ],
        "createdAt": "2026-12-15T15:24:44.791721",
        "updatedAt": "2026-12-15T16:01:35.458901"
      },
      {
        "id": 1802,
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
        "acceptanceCriterionId": 778,
        "acId": "AC-06",
        "featureDbId": 159,
        "featureId": "REQ-REL-DOCS",
        "featureTitle": "Документи отримання — до 5 файлів",
        "steps": [
          {
            "stepOrder": 1,
            "actionText": "Збережені 30 МБ; додати 21 МБ; потім видалити 30 МБ і додати 21 МБ.",
            "expectedText": "51 МБ відхилено атомарно; після видалення заміна дозволена, точні байти."
          }
        ],
        "createdAt": "2026-12-15T15:24:49.107026",
        "updatedAt": "2026-12-15T16:01:35.620231"
      },
      {
        "id": 1803,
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
        "acceptanceCriterionId": 781,
        "acId": "AC-09",
        "featureDbId": 159,
        "featureId": "REQ-REL-DOCS",
        "featureTitle": "Документи отримання — до 5 файлів",
        "steps": [
          {
            "stepOrder": 1,
            "actionText": "Підмінити file ID сусіднім отриманням, storageId контрольною локацією; removedFileIds чужого файлу.",
            "expectedText": "403/404/400; жодних байтів чи змін збережених файлів."
          }
        ],
        "createdAt": "2026-12-15T15:24:53.32556",
        "updatedAt": "2026-12-15T16:01:35.820454"
      },
      {
        "id": 1804,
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
        "acceptanceCriterionId": 778,
        "acId": "AC-06",
        "featureDbId": 159,
        "featureId": "REQ-REL-DOCS",
        "featureTitle": "Документи отримання — до 5 файлів",
        "steps": [
          {
            "stepOrder": 1,
            "actionText": "Два прогріті клієнти: barrier append до receipt із чотирма файлами; потім append до різних receipt.",
            "expectedText": "Клієнтський overlap>0; рівно один конфліктний успіх, інший 400/409; фінальні п’ять, точний переможець; сумісні обидва успішні."
          }
        ],
        "createdAt": "2026-12-15T15:24:57.566265",
        "updatedAt": "2026-12-15T16:01:35.987695"
      },
      {
        "id": 1805,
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
        "acceptanceCriterionId": 780,
        "acId": "AC-08",
        "featureDbId": 159,
        "featureId": "REQ-REL-DOCS",
        "featureTitle": "Документи отримання — до 5 файлів",
        "steps": [
          {
            "stepOrder": 1,
            "actionText": "POST з одним файлом у part file; GET/download.",
            "expectedText": "Файл у масиві files, точні назва/байти. Це не доказ історичної міграції."
          }
        ],
        "createdAt": "2026-12-15T15:25:01.785795",
        "updatedAt": "2026-12-15T16:01:36.170949"
      },
      {
        "id": 1806,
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
        "acceptanceCriterionId": 775,
        "acId": "AC-03",
        "featureDbId": 159,
        "featureId": "REQ-REL-DOCS",
        "featureTitle": "Документи отримання — до 5 файлів",
        "steps": [
          {
            "stepOrder": 1,
            "actionText": "Відкрити реальну форму; довга назва через chooser.",
            "expectedText": "Документи; початковий лічильник «Разом: 0 МБ з 50 МБ» (явно прийнято користувачем 2026-12-15); checkbox в одному рядку; tooltip повний, назва обрізається."
          }
        ],
        "createdAt": "2026-12-15T15:25:06.012206",
        "updatedAt": "2026-12-15T16:01:36.322761"
      },
      {
        "id": 1807,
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
        "acceptanceCriterionId": 774,
        "acId": "AC-02",
        "featureDbId": 159,
        "featureId": "REQ-REL-DOCS",
        "featureTitle": "Документи отримання — до 5 файлів",
        "steps": [
          {
            "stepOrder": 1,
            "actionText": "Chooser 2, потім ще 4; перевірити перші 5, disabled та помилку; прибрати кожен.",
            "expectedText": "Зайвий файл не додано, повідомлення; усі файли видаляються, кнопка знов активна."
          }
        ],
        "createdAt": "2026-12-15T15:25:10.209708",
        "updatedAt": "2026-12-15T16:01:36.46056"
      },
      {
        "id": 1808,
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
        "acceptanceCriterionId": 774,
        "acId": "AC-02",
        "featureDbId": 159,
        "featureId": "REQ-REL-DOCS",
        "featureTitle": "Документи отримання — до 5 файлів",
        "steps": [
          {
            "stepOrder": 1,
            "actionText": "Drop п’яти, потім шостого.",
            "expectedText": "П’ять бейджів, disabled add, повідомлення; зайвий файл відсутній."
          }
        ],
        "createdAt": "2026-12-15T15:25:14.408484",
        "updatedAt": "2026-12-15T16:01:36.607231"
      },
      {
        "id": 1809,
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
        "acceptanceCriterionId": 777,
        "acId": "AC-05",
        "featureDbId": 159,
        "featureId": "REQ-REL-DOCS",
        "featureTitle": "Документи отримання — до 5 файлів",
        "steps": [
          {
            "stepOrder": 1,
            "actionText": "Chooser TXT разом із PDF.",
            "expectedText": "Лише PDF, точний текст помилки з назвою TXT."
          }
        ],
        "createdAt": "2026-12-15T15:25:18.685115",
        "updatedAt": "2026-12-15T16:01:36.729945"
      },
      {
        "id": 1810,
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
        "acceptanceCriterionId": 776,
        "acId": "AC-04",
        "featureDbId": 159,
        "featureId": "REQ-REL-DOCS",
        "featureTitle": "Документи отримання — до 5 файлів",
        "steps": [
          {
            "stepOrder": 1,
            "actionText": "Відкрити редагування валідного receipt; chooser 30+21 МБ; перевірити помилку й кольори; прибрати 21.",
            "expectedText": "Червоний лише overflow файл, червоний counter 51, disabled submit; після remove enabled."
          }
        ],
        "createdAt": "2026-12-15T15:25:22.88702",
        "updatedAt": "2026-12-15T16:01:36.856831"
      },
      {
        "id": 1811,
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
        "acceptanceCriterionId": 773,
        "acId": "AC-01",
        "featureDbId": 159,
        "featureId": "REQ-REL-DOCS",
        "featureTitle": "Документи отримання — до 5 файлів",
        "steps": [
          {
            "stepOrder": 1,
            "actionText": "Заповнити форму і chooser PDF/PNG/JPG/XLSX; submit; GET/download.",
            "expectedText": "Усі чотири файли з точними байтами збережено; stock +1, контроль 0."
          }
        ],
        "createdAt": "2026-12-15T15:25:27.079238",
        "updatedAt": "2026-12-15T16:01:37.025156"
      },
      {
        "id": 1812,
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
        "acceptanceCriterionId": 779,
        "acId": "AC-07",
        "featureDbId": 159,
        "featureId": "REQ-REL-DOCS",
        "featureTitle": "Документи отримання — до 5 файлів",
        "steps": [
          {
            "stepOrder": 1,
            "actionText": "Журнал власного receipt без файлів та з одним; клік скрепки.",
            "expectedText": "Сіре без документів; tooltip назви; одразу download точних байтів, без попапу."
          }
        ],
        "createdAt": "2026-12-15T15:25:31.289047",
        "updatedAt": "2026-12-15T16:01:37.213154"
      },
      {
        "id": 1813,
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
        "acceptanceCriterionId": 779,
        "acId": "AC-07",
        "featureDbId": 159,
        "featureId": "REQ-REL-DOCS",
        "featureTitle": "Документи отримання — до 5 файлів",
        "steps": [
          {
            "stepOrder": 1,
            "actionText": "PDF і XLSX; журнал → скрепка → синя назва PDF, download кожного, ZIP; клік назви XLSX.",
            "expectedText": "Кількість, заголовок/підзаголовок, PDF у новій вкладці; XLSX завантажується без нової вкладки (явно прийнято користувачем 2026-12-15); точні назви, окремі файли й ZIP."
          }
        ],
        "createdAt": "2026-12-15T15:25:35.501158",
        "updatedAt": "2026-12-15T16:05:08.706474"
      },
      {
        "id": 1814,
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
        "acceptanceCriterionId": 781,
        "acId": "AC-09",
        "featureDbId": 159,
        "featureId": "REQ-REL-DOCS",
        "featureTitle": "Документи отримання — до 5 файлів",
        "steps": [
          {
            "stepOrder": 1,
            "actionText": "API два файли й sibling; UI edit → remove → chooser нового → submit → reload/GET.",
            "expectedText": "Старий файл видалений, новий і решта збережені; sibling і stock незмінні."
          }
        ],
        "createdAt": "2026-12-15T15:25:39.722793",
        "updatedAt": "2026-12-15T16:01:37.499014"
      },
      {
        "id": 1815,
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
        "acceptanceCriterionId": 778,
        "acId": "AC-06",
        "featureDbId": 159,
        "featureId": "REQ-REL-DOCS",
        "featureTitle": "Документи отримання — до 5 файлів",
        "steps": [
          {
            "stepOrder": 1,
            "actionText": "Збережені 30 МБ; два прогріті barrier append по 11 МБ; повторний GET.",
            "expectedText": "HTTP overlap>0; рівно один успіх, збережено 41 МБ та два файли; stock незмінний."
          }
        ],
        "createdAt": "2026-12-15T15:25:43.939497",
        "updatedAt": "2026-12-15T16:01:37.640558"
      },
      {
        "id": 1816,
        "testId": "TC-REL-DOCS-UI-010",
        "title": "Справжній історичний файл після міграції",
        "description": "src/test/java/com/erp/tests/ui/ReceiptDocumentsUiTest.java#actualPreMigrationReceiptDownloads",
        "priority": "HIGH",
        "severity": "MAJOR",
        "status": "ACTIVE",
        "testType": "UI",
        "preconditions": "ERP dev; ADMIN; власні динамічні parent/recipient/control/supplier і ресурс; cleanup з повторним GET.",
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
        "acceptanceCriterionId": 780,
        "acId": "AC-08",
        "featureDbId": 159,
        "featureId": "REQ-REL-DOCS",
        "featureTitle": "Документи отримання — до 5 файлів",
        "steps": [
          {
            "stepOrder": 1,
            "actionText": "Read-only DB: receipt created/updated до V251, file size NULL; журнал історичної локації; скрепка download.",
            "expectedText": "Назва мігрованого файлу видима у tooltip; UI download дорівнює API байтам, файл непорожній; жодних змін історичних даних."
          }
        ],
        "createdAt": "2026-12-15T15:25:48.201195",
        "updatedAt": "2026-12-15T16:01:37.920346"
      }
    ],
    "latestResults": {
      "TC-REL-DOCS-UI-002": {
        "testCaseId": "TC-REL-DOCS-UI-002",
        "status": "PASS",
        "durationMs": 2739,
        "executedAt": "2026-12-15T17:37:05",
        "errorMessage": null,
        "sourceRun": "receipt-documents-dev-01"
      },
      "TC-REL-DOCS-UI-007": {
        "testCaseId": "TC-REL-DOCS-UI-007",
        "status": "PASS",
        "durationMs": 8126,
        "executedAt": "2026-12-15T17:37:08",
        "errorMessage": null,
        "sourceRun": "receipt-documents-dev-01"
      },
      "TC-REL-DOCS-UI-004": {
        "testCaseId": "TC-REL-DOCS-UI-004",
        "status": "PASS",
        "durationMs": 4459,
        "executedAt": "2026-12-15T17:38:00",
        "errorMessage": null,
        "sourceRun": "receipt-documents-dev-01"
      },
      "TC-REL-DOCS-UI-006": {
        "testCaseId": "TC-REL-DOCS-UI-006",
        "status": "PASS",
        "durationMs": 8431,
        "executedAt": "2026-12-15T17:36:38",
        "errorMessage": null,
        "sourceRun": "receipt-documents-corrected-02"
      },
      "TC-REL-DOCS-API-004": {
        "testCaseId": "TC-REL-DOCS-API-004",
        "status": "PASS",
        "durationMs": 12018,
        "executedAt": "2026-12-15T17:35:49",
        "errorMessage": null,
        "sourceRun": "receipt-documents-corrected-02"
      },
      "TC-REL-DOCS-API-003": {
        "testCaseId": "TC-REL-DOCS-API-003",
        "status": "PASS",
        "durationMs": 281684,
        "executedAt": "2026-12-15T17:31:22",
        "errorMessage": null,
        "sourceRun": "receipt-documents-dev-01"
      },
      "TC-REL-DOCS-UI-008": {
        "testCaseId": "TC-REL-DOCS-UI-008",
        "status": "PASS",
        "durationMs": 13385,
        "executedAt": "2026-12-15T18:03:35",
        "errorMessage": null,
        "sourceRun": "receipt-documents-xlsx-06"
      },
      "TC-REL-DOCS-API-006": {
        "testCaseId": "TC-REL-DOCS-API-006",
        "status": "PASS",
        "durationMs": 5449,
        "executedAt": "2026-12-15T17:31:04",
        "errorMessage": null,
        "sourceRun": "receipt-documents-dev-01"
      },
      "TC-REL-DOCS-UI-010": {
        "testCaseId": "TC-REL-DOCS-UI-010",
        "status": "FAIL",
        "durationMs": 11860,
        "executedAt": "2026-12-15T17:46:18",
        "errorMessage": "DATA AVAILABILITY / BLOCKED: усі 20 відібраних незмінених історичних файлів (created/updated до V251, size NULL) повернули 404; доступність фізичних об’єктів до міграції невідома. Причина не встановлена; це не доказ регресії саме V251. Фактичний TestNG статус FAIL збережений.\n[An actual pre-V251 file must be available for the UI migration check] \r\nExpecting actual not to be null",
        "sourceRun": "receipt-documents-final-03"
      },
      "TC-REL-DOCS-API-008": {
        "testCaseId": "TC-REL-DOCS-API-008",
        "status": "PASS",
        "durationMs": 1799,
        "executedAt": "2026-12-15T17:31:18",
        "errorMessage": null,
        "sourceRun": "receipt-documents-dev-01"
      },
      "TC-REL-DOCS-UI-005": {
        "testCaseId": "TC-REL-DOCS-UI-005",
        "status": "PASS",
        "durationMs": 6340,
        "executedAt": "2026-12-15T17:46:30",
        "errorMessage": null,
        "sourceRun": "receipt-documents-final-03"
      },
      "TC-REL-DOCS-API-009": {
        "testCaseId": "TC-REL-DOCS-API-009",
        "status": "PASS",
        "durationMs": 80637,
        "executedAt": "2026-12-15T17:44:43",
        "errorMessage": null,
        "sourceRun": "receipt-documents-final-03"
      },
      "TC-REL-DOCS-API-001": {
        "testCaseId": "TC-REL-DOCS-API-001",
        "status": "PASS",
        "durationMs": 7836,
        "executedAt": "2026-12-15T17:36:01",
        "errorMessage": null,
        "sourceRun": "receipt-documents-corrected-02"
      },
      "TC-REL-DOCS-UI-009": {
        "testCaseId": "TC-REL-DOCS-UI-009",
        "status": "PASS",
        "durationMs": 14720,
        "executedAt": "2026-12-15T17:46:47",
        "errorMessage": null,
        "sourceRun": "receipt-documents-final-03"
      },
      "TC-REL-DOCS-API-002": {
        "testCaseId": "TC-REL-DOCS-API-002",
        "status": "PASS",
        "durationMs": 2387,
        "executedAt": "2026-12-15T17:31:19",
        "errorMessage": null,
        "sourceRun": "receipt-documents-dev-01"
      },
      "TC-REL-DOCS-UI-003": {
        "testCaseId": "TC-REL-DOCS-UI-003",
        "status": "PASS",
        "durationMs": 3542,
        "executedAt": "2026-12-15T17:36:42",
        "errorMessage": null,
        "sourceRun": "receipt-documents-dev-01"
      },
      "TC-REL-DOCS-API-005": {
        "testCaseId": "TC-REL-DOCS-API-005",
        "status": "PASS",
        "durationMs": 118913,
        "executedAt": "2026-12-15T17:29:05",
        "errorMessage": null,
        "sourceRun": "receipt-documents-dev-01"
      },
      "TC-REL-DOCS-UI-001": {
        "testCaseId": "TC-REL-DOCS-UI-001",
        "status": "PASS",
        "durationMs": 5771,
        "executedAt": "2026-12-15T17:58:32",
        "errorMessage": null,
        "sourceRun": "receipt-documents-counter-05"
      },
      "TC-REL-DOCS-API-007": {
        "testCaseId": "TC-REL-DOCS-API-007",
        "status": "PASS",
        "durationMs": 11424,
        "executedAt": "2026-12-15T17:35:37",
        "errorMessage": null,
        "sourceRun": "receipt-documents-corrected-02"
      }
    },
    "adjacentFeature": {
      "id": 141,
      "featureId": "REQ-WMS-EXPENSE",
      "title": "Списання витрат",
      "description": "Людей × годин; одна дата; FIFO/попартійне списання, вкладення, журнал та Excel.",
      "documentation": "# REQ-WMS-EXPENSE — Списання витрат\n\nПогоджений контракт від 07.12.2026. ERP: dev (`https://dev.cukerochka.sbs`, API `/server`).\n\n## Уточнення користувача\n\nЛише режим «людей × годин» і одна дата. Персональний облік, шаблони змін/команд,\nсектори годин і багатоденний період виключено. Вкладення відкриваються у новій\nвкладці; партія обирається при попартійному обліку, решта списується FIFO.\nZIP не є критерієм приймання поточного обсягу. Собівартість та серійне обладнання\nпоза обсягом. Кількість матеріалу задається загалом на списання.\n\nЗа додатковим запитом користувача перевірено чинну навігацію: `PageTabs`\nприховує смугу, коли доступна лише одна сторінка. Зміна локації переводить\nна першу дозволену сторінку; групу «Списання» після цього відкривають повторно.\nНа локації без EXPENSE_WRITE_OFF перевіряється доступність сторінки МШП\nчерез сайдбар і відсутність вкладки витрат; видима смуга з однією вкладкою\nне використовується як самостійний критерій.\n\n07.12.2026 користувач окремо підтвердив як вимогу: на вкладці\n«Списання МШП» має бути доступний пошук за описом списання.\nВідсутність цього поля в поточній реалізації не скасовує вимогу.\nЗв'язок: AC-07 → TC-EXP-UI-004; поточний результат — FAIL.\n\n## Критерії приймання\n\n- AC-01: Сайдбар «Списання», вкладки «Списання витрат» (лише де доступна фіча)\n  та «Списання МШП». Кнопки «Нове списання» й «Експорт в Excel».\n- AC-02: Опис, додатний відпрацьований час і хоча б одна позиція сировини\n  обов'язкові. Кількість додатна й не перевищує залишок. Відмова атомарна.\n- AC-03: Збереження зменшує залишки вибраної в сайдбарі локації точно на\n  кількості матеріалів. Повторний GET зберігає опис, дату, людей, години,\n  людино-години, автора та матеріали. Контрольна локація не змінюється.\n- AC-04: Редагування замінює рух залишків; враховує власне попереднє списання.\n  Видалення повертає сировину до вихідних партій. Чужа локація не дозволяє\n  читати, редагувати чи видаляти запис.\n- AC-05: FIFO для звичайного обліку, явний вибір партії для попартійного.\n  Не змінюються невибрані партії; видалення відновлює вихідний стан.\n- AC-06: Форма має людей −/+, години з кроком 0,5 та пресети 4/6/8/12.\n  Людино-години = люди × години. Дата за замовчуванням сьогодні (Kyiv).\n  Локація береться із сайдбара, у формі лише для читання. Додавання/видалення\n  матеріалів, доступний залишок та одиниця виміру; перевищення підсвічується\n  й блокує «Списати» до виправлення.\n- AC-07: Фільтри ресурсу, категорії, періоду та опису працюють разом у поточній\n  області локацій. Підсумки: кількість списань, позицій сировини, людино-годин.\n  Excel містить саме відфільтровані дані. На вкладці «Списання МШП»\n  обов'язково доступний пошук за описом списання; користувач окремо\n  підтвердив цю вимогу 07.12.2026.\n- AC-08: Журнал має колонки Дата, Локація, Ресурси, Створив, Опис,\n  Люди · люд-год, Дії. Під описом — спільна скрепка документів: один файл\n  завантажується одразу, кілька відкривають попап «Документи · N». Назви PDF/JPG/PNG\n  відкривають нову вкладку; назва XLSX завантажує файл. Є окреме завантаження і ZIP\n  (REQ-REL-DOCS, явна домовленість 2026-12-15).\n  Перегляд містить номер, дату, локацію, звіт, автора/час, редактора,\n  вкладення та матеріали. Редагування й видалення доступні з журналу.\n- AC-09: Без відповідного права прямий API та UI не обходять доступ.\n  Доступ прив'язаний до динамічно створених локацій тесту.\n- AC-10: Конкурентні списання не створюють від'ємного залишку, подвійного\n  списання, часткового запису або повторного номера. Сумісні запити\n  зберігаються окремо; конфліктні мають контрольовану відмову.\n\n## Автоматизація й виконання\n\nПідтримуваний suite: `expense-write-off`; API — `ExpenseWriteOffApiTest`,\nUI — `ExpenseWriteOffUiTest`. Ізольовані локації, ресурси, отримання та\nактори; підготовка через ADMIN, cleanup за власними ID з повторним GET.\nЗвіт поточного виконання: [expense-write-off-01](audits/2026-12-07/expense-write-off-01/report.md).\n",
      "module": "WMS",
      "priority": "HIGH",
      "status": "ACTIVE",
      "treeDepth": 0,
      "parentFeatureId": null,
      "acceptanceCriteria": [
        {
          "id": 655,
          "acId": "AC-01",
          "text": "Сайдбар «Списання», вкладки «Списання витрат» (лише де доступна фіча) та «Списання МШП». Кнопки «Нове списання» й «Експорт в Excel».",
          "featureDbId": 141,
          "featureId": "REQ-WMS-EXPENSE",
          "featureTitle": "Списання витрат",
          "testIds": [
            "TC-EXP-UI-001"
          ]
        },
        {
          "id": 656,
          "acId": "AC-02",
          "text": "Опис, додатний відпрацьований час і хоча б одна позиція сировини обов'язкові. Кількість додатна й не перевищує залишок. Відмова атомарна.",
          "featureDbId": 141,
          "featureId": "REQ-WMS-EXPENSE",
          "featureTitle": "Списання витрат",
          "testIds": [
            "TC-EXP-API-002"
          ]
        },
        {
          "id": 657,
          "acId": "AC-03",
          "text": "Збереження зменшує залишки вибраної в сайдбарі локації точно на кількості матеріалів. Повторний GET зберігає опис, дату, людей, години, людино-години, автора та матеріали. Контрольна локація не змінюється.",
          "featureDbId": 141,
          "featureId": "REQ-WMS-EXPENSE",
          "featureTitle": "Списання витрат",
          "testIds": [
            "TC-EXP-API-001"
          ]
        },
        {
          "id": 658,
          "acId": "AC-04",
          "text": "Редагування замінює рух залишків; враховує власне попереднє списання. Видалення повертає сировину до вихідних партій. Чужа локація не дозволяє читати, редагувати чи видаляти запис.",
          "featureDbId": 141,
          "featureId": "REQ-WMS-EXPENSE",
          "featureTitle": "Списання витрат",
          "testIds": []
        },
        {
          "id": 659,
          "acId": "AC-05",
          "text": "FIFO для звичайного обліку, явний вибір партії для попартійного. Не змінюються невибрані партії; видалення відновлює вихідний стан.",
          "featureDbId": 141,
          "featureId": "REQ-WMS-EXPENSE",
          "featureTitle": "Списання витрат",
          "testIds": [
            "TC-EXP-API-003",
            "TC-EXP-UI-005"
          ]
        },
        {
          "id": 660,
          "acId": "AC-06",
          "text": "Форма має людей −/+, години з кроком 0,5 та пресети 4/6/8/12. Людино-години = люди × години. Дата за замовчуванням сьогодні (Kyiv). Локація береться із сайдбара, у формі лише для читання. Додавання/видалення матеріалів, доступний залишок та одиниця виміру; перевищення підсвічується й блокує «Списати» до виправлення.",
          "featureDbId": 141,
          "featureId": "REQ-WMS-EXPENSE",
          "featureTitle": "Списання витрат",
          "testIds": [
            "TC-EXP-UI-002"
          ]
        },
        {
          "id": 661,
          "acId": "AC-07",
          "text": "Фільтри ресурсу, категорії, періоду та опису працюють разом у поточній області локацій. Підсумки: кількість списань, позицій сировини, людино-годин. Excel містить саме відфільтровані дані. На вкладці «Списання МШП» обов'язково доступний пошук за описом списання; користувач окремо підтвердив цю вимогу 07.12.2026.",
          "featureDbId": 141,
          "featureId": "REQ-WMS-EXPENSE",
          "featureTitle": "Списання витрат",
          "testIds": [
            "TC-EXP-API-004",
            "TC-EXP-UI-004"
          ]
        },
        {
          "id": 662,
          "acId": "AC-08",
          "text": "Журнал має колонки Дата, Локація, Ресурси, Створив, Опис, Люди · люд-год, Дії. Під описом — спільна скрепка документів: один файл завантажується одразу; кілька відкривають попап Документи · N. Назви PDF/JPG/PNG відкривають нову вкладку, назва XLSX завантажує файл; є окремий download і ZIP. Остання явна домовленість 2026-12-15. Перегляд містить номер, дату, локацію, звіт, автора/час, редактора, вкладення та матеріали. Редагування й видалення доступні з журналу.",
          "featureDbId": 141,
          "featureId": "REQ-WMS-EXPENSE",
          "featureTitle": "Списання витрат",
          "testIds": [
            "TC-EXP-UI-003"
          ]
        },
        {
          "id": 663,
          "acId": "AC-09",
          "text": "Без відповідного права прямий API та UI не обходять доступ. Доступ прив'язаний до динамічно створених локацій тесту.",
          "featureDbId": 141,
          "featureId": "REQ-WMS-EXPENSE",
          "featureTitle": "Списання витрат",
          "testIds": [
            "TC-EXP-API-005",
            "TC-EXP-UI-006"
          ]
        },
        {
          "id": 664,
          "acId": "AC-10",
          "text": "Конкурентні списання не створюють від'ємного залишку, подвійного списання, часткового запису або повторного номера. Сумісні запити зберігаються окремо; конфліктні мають контрольовану відмову.",
          "featureDbId": 141,
          "featureId": "REQ-WMS-EXPENSE",
          "featureTitle": "Списання витрат",
          "testIds": [
            "TC-EXP-API-006",
            "TC-EXP-API-007"
          ]
        }
      ]
    },
    "adjacentCase": {
      "id": 1564,
      "testId": "TC-EXP-UI-003",
      "title": "Створення, перегляд, редагування, видалення й вкладення",
      "description": "ExpenseWriteOffUiTest#createEditDeleteAndAttachment; suite expense-write-off. docs/REQ-WMS-EXPENSE.md.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev. Власні локації A/B, постачальник і ресурси; ADMIN для підготовки. Cleanup лише власних ID.",
      "testData": null,
      "expectedResult": "UI create/edit/delete зберігає дані й точні залишки; одна спільна скрепка одразу завантажує PNG з оригінальною назвою та точними байтами; контрольна локація незмінна, delete відновлює baseline.",
      "tags": "expense-write-off,dev",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-EXP-UI-003"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-15T17:35:42",
      "executionStatusComment": null,
      "acceptanceCriterionId": 662,
      "acId": "AC-08",
      "featureDbId": 141,
      "featureId": "REQ-WMS-EXPENSE",
      "featureTitle": "Списання витрат",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Через UI створити 2 raw, 2 людей × 0,5 години з PNG-вкладенням.",
          "expectedText": "Крок виконано; власні ID відстежуються для cleanup."
        },
        {
          "stepOrder": 2,
          "actionText": "Переглянути запис і повторно GET дані; звірити склад і байти файла.",
          "expectedText": "Крок виконано; власні ID відстежуються для cleanup."
        },
        {
          "stepOrder": 3,
          "actionText": "З журналу натиснути скрепку одного файла; звірити tooltip, назву й точні завантажені байти; відредагувати кількість до 10 й опис через UI.",
          "expectedText": "Крок виконано; власні ID відстежуються для cleanup."
        },
        {
          "stepOrder": 4,
          "actionText": "Видалити з журналу, підтвердити 404 та відновлення baseline.",
          "expectedText": "UI create/edit/delete зберігає дані й точні залишки; одна спільна скрепка одразу завантажує PNG з оригінальною назвою та точними байтами; контрольна локація незмінна, delete відновлює baseline."
        }
      ],
      "createdAt": "2026-12-07T10:39:19.443462",
      "updatedAt": "2026-12-15T16:02:17.284115"
    },
    "verified": true
  }
]
```
