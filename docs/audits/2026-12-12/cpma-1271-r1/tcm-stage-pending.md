# Stage TCM — синхронізацію заблоковано

Stage localhost:18100 відхиляє з’єднання (WinError 10061); записи не змінені. Це блокування TCM, не FAIL продукту. Після відновлення endpoint синхронізувати REQ/AC/кейси та імпортувати збережені фактичні результати; використовувати початкові remoteRunId, щоб не створювати дубль.

```powershell
python scripts/sync_tcm_invoice_name_export.py --environment stage --audit-dir docs/audits/2026-12-12/cpma-1271-r1
python scripts/sync_tcm_invoice_name_export.py --environment stage --audit-dir docs/audits/2026-12-12/cpma-1271-r1 --import-results docs/audits/2026-12-12/cpma-1271-r1/cpma-1271-dev-20261212-r1-tcm-payload.json
python scripts/sync_tcm_invoice_name_export.py --environment stage --audit-dir docs/audits/2026-12-12/cpma-1271-r1 --verify-results docs/audits/2026-12-12/cpma-1271-r1/cpma-1271-dev-20261212-r1-tcm-payload.json
```

Суміжний payload імпортувати у наявний REQ-REL-COL через transport.import_results із тим самим audit-dir; до імпорту перечитати відповідні 4 кейси.

## Збережений контракт для синхронізації

```json
{
  "endpoint": "http://localhost:18100",
  "projectId": 1,
  "status": "BLOCKED",
  "reason": "TCP connection refused / WinError 10061 on initial GET feature; no stage mutation performed",
  "featureId": "REQ-INVNAME-EXPORT",
  "description": "CPMA-1271, контракт повторно наданий 2026-12-12: назва у переміщеннях з обох сторінок, новий підпис поля отримання майна та назва в експорті майна.",
  "documentation": "# REQ-INVNAME-EXPORT — Експорт назв з накладних в Excel\n\nКонтракт CPMA-1271, повторно наданий користувачем 2026-12-12 (початкове покриття від 2026-12-07). ERP-середовище перевірки: dev.\n\n- AC-01: XLSX переміщень зі сторінок «Видати/Отримати» та «Експорт даних» містить колонку «Назва в накладній» та назву, внесену при отриманні ресурсу. За відсутності назви клітинка порожня. Значення відповідає конкретному отриманню/партії, а не довільному alias ресурсу. Перевіряються звичайний і попартійний режими без зміни кількостей.\n- AC-02: У формі отримання обладнання (поточна назва розділу «Майно») поле «Бухгалтерська назва» перейменовано на «Назва в накладній». Введене значення зберігається та потрапляє в експорт після повторного читання/reload.\n- AC-03: XLSX експорту обладнання містить колонку «Назва в накладній». Значення, внесене при отриманні, відповідає конкретному інвентарному номеру; без назви клітинка порожня.\n- AC-04: Суміжна регресія: фільтр локації не включає контрольну локацію; anonymous не отримує файл; читання/експорт не змінюють отримання, назви або кількості.\n\nПовторний повний прогін 2026-12-12 включає всі три export endpoints для anonymous та повторний GET після UI-експорту майна. План і результати: `audits/2026-12-12/cpma-1271-r1/report.md`.\n\nДані ізольовані: динамічні батьківська, робоча, контрольна локації та постачальник; ADMIN; той самий ресурс у трьох отриманнях із різними ACCOUNTING назвами та без назви; три одиниці майна з різними/порожньою назвою. Unicode та спецсимволи звіряються точно.\n\nРизик конкурентності: зміна додає читання/серіалізацію та підпис поля, не змінює алгоритм залишків, резервування чи нумерації. Окремий race-сценарій для цієї зміни не потрібний; підготовка отримань послідовна.\n\nПопереднє обмеження REQ-EDIT_REL-008/AC-05 «поки не відображаються … в експорті» замінене цією явною вимогою для назви в XLSX переміщень; інші частини AC не змінюються.\n\n## Покриття\n\n- AC-01 → TC-INVNAME-EXP-API-001 → InvoiceNameExportApiTest#resourceExportsKeepReceiptNamesAndBlankValues; TC-INVNAME-EXP-UI-001 → InvoiceNameExportUiTest#receivedJournalDownloadsInvoiceNames; TC-INVNAME-EXP-UI-002 → InvoiceNameExportUiTest#globalExportDownloadsInvoiceNames.\n- AC-02 → TC-INVNAME-EXP-UI-004 → InvoiceNameExportUiTest#renamedReceiptFieldSavesEnteredInvoiceName.\n- AC-03 → TC-INVNAME-EXP-API-002 → InvoiceNameExportApiTest#equipmentExportKeepsNamesPerInventoryNumber; TC-INVNAME-EXP-UI-003 → InvoiceNameExportUiTest#equipmentListDownloadsInvoiceNames.\n- AC-04 → TC-INVNAME-EXP-API-003 → InvoiceNameExportApiTest#scopedAndAnonymousExportsDoNotLeakInvoiceNames; повторні GET у fixture.\n\nДо запуску всі результати заплановані. Фактичний статус і докази — у звіті конкретного прогону.\n\n## Регресія порожньої назви від 2026-12-08\n\nAC-01 явно включає отримання, у якого і назва рядка, і назва партії відсутні.\nОбидва export endpoints з `include_batches=true` мають повернути HTTP 200\nта XLSX з порожньою клітинкою «Назва в накладній». Вибір «По партійно»\nна вкладці «Отримано» входить до TC-INVNAME-EXP-UI-001 разом зі звичайним\nекспортом. Альтернативний UI flow із прапорцем перевіряє UI-002; обидва\nendpoint та обидва режими — API-001. Незмінність отримань, назв та кількостей\nі контрольна локація перевіряються повторним GET після експорту, включно\nз невдалим попартійним запитом. API-003 покриває суміжну ізоляцію й anonymous.\nAC-02/AC-03 про майно не входять до цього ретесту дефекту переміщень.\nПлан і фактичні результати нового виконання: `audits/2026-12-08/invoice-export-null-name/report.md`.\n",
  "acceptanceCriteria": [
    [
      "AC-01",
      "XLSX переміщень з Видати/Отримати і Експорт даних містить Назва в накладній: значення, внесене при отриманні ресурсу; без назви клітинка порожня. Назви відповідають отриманню/партії у звичайному й попартійному режимах; кількості збережені."
    ],
    [
      "AC-02",
      "У формі отримання обладнання/майна Бухгалтерська назва перейменовано на Назва в накладній. Введене значення зберігається після submit та повторного читання/reload."
    ],
    [
      "AC-03",
      "XLSX експорту обладнання/майна містить Назва в накладній: значення з отримання саме цієї одиниці; без назви порожньо; інвентарні номери не змішуються."
    ],
    [
      "AC-04",
      "Експорт зберігає фільтр локації і заборону anonymous; читання не змінює дані отримань, назви і кількості."
    ]
  ],
  "cases": [
    {
      "testId": "TC-INVNAME-EXP-API-001",
      "featureId": "REQ-INVNAME-EXPORT",
      "acKey": "AC-01",
      "title": "Обидва API експорту переміщень зберігають назви отримань та порожні значення",
      "description": "src/test/java/com/erp/tests/functional/relocation/InvoiceNameExportApiTest.java#resourceExportsKeepReceiptNamesAndBlankValues",
      "expectedResult": "Рівно одна колонка Назва в накладній; точні А/Б/порожньо за ID; кількості 1/2/3.",
      "preconditions": "ERP dev; ADMIN; власні динамічні root/source/control/supplier; три ресурсні отримання та три одиниці майна.",
      "testData": "Маркер iex-*; різні Unicode назви та відсутня назва. Cleanup лише власних записів, повторний GET архівації.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "tags": "export,invoice-name,xlsx,automated,dev",
      "apiAutomationIds": [
        "TC-INVNAME-EXP-API-001"
      ],
      "uiAutomationIds": [],
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Створити три отримання одного ресурсу з назвами А, Б і без назви. GET партій; GET обох XLSX endpoints з include_batches=false і true.",
          "expectedText": "Рівно одна колонка Назва в накладній; точні А/Б/порожньо за ID; кількості 1/2/3."
        }
      ]
    },
    {
      "testId": "TC-INVNAME-EXP-API-002",
      "featureId": "REQ-INVNAME-EXPORT",
      "acKey": "AC-03",
      "title": "Експорт майна зберігає назву за інвентарним номером",
      "description": "src/test/java/com/erp/tests/functional/relocation/InvoiceNameExportApiTest.java#equipmentExportKeepsNamesPerInventoryNumber",
      "expectedResult": "Колонка Назва в накладній; кожен інвентарний номер має свою назву або порожню клітинку.",
      "preconditions": "ERP dev; ADMIN; власні динамічні root/source/control/supplier; три ресурсні отримання та три одиниці майна.",
      "testData": "Маркер iex-*; різні Unicode назви та відсутня назва. Cleanup лише власних записів, повторний GET архівації.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "tags": "export,invoice-name,xlsx,automated,dev",
      "apiAutomationIds": [
        "TC-INVNAME-EXP-API-002"
      ],
      "uiAutomationIds": [],
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Отримати три одиниці з різними/порожньою accResourceId; GET equipment XLSX власної локації.",
          "expectedText": "Колонка Назва в накладній; кожен інвентарний номер має свою назву або порожню клітинку."
        }
      ]
    },
    {
      "testId": "TC-INVNAME-EXP-API-003",
      "featureId": "REQ-INVNAME-EXPORT",
      "acKey": "AC-04",
      "title": "Фільтр локації та anonymous не розкривають назви накладних",
      "description": "src/test/java/com/erp/tests/functional/relocation/InvoiceNameExportApiTest.java#scopedAndAnonymousExportsDoNotLeakInvoiceNames",
      "expectedResult": "Файл контрольної локації без записів; anonymous 401/403; вихідні назви й дані незмінні.",
      "preconditions": "ERP dev; ADMIN; власні динамічні root/source/control/supplier; три ресурсні отримання та три одиниці майна.",
      "testData": "Маркер iex-*; різні Unicode назви та відсутня назва. Cleanup лише власних записів, повторний GET архівації.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "tags": "export,invoice-name,xlsx,automated,dev",
      "apiAutomationIds": [
        "TC-INVNAME-EXP-API-003"
      ],
      "uiAutomationIds": [],
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Експортувати переміщення й майно контрольної локації; anonymous перевірити для журналу, глобального експорту переміщень і майна; GET вихідних даних.",
          "expectedText": "Файл контрольної локації без записів; anonymous 401/403; вихідні назви й дані незмінні."
        }
      ]
    },
    {
      "testId": "TC-INVNAME-EXP-UI-001",
      "featureId": "REQ-INVNAME-EXPORT",
      "acKey": "AC-01",
      "title": "Видати/Отримати завантажує назви отримань у XLSX",
      "description": "src/test/java/com/erp/tests/ui/InvoiceNameExportUiTest.java#receivedJournalDownloadsInvoiceNames",
      "expectedResult": "Обидва завантажені XLSX мають правильні назви А/Б/порожньо за ID та кількості; повторний GET без змін.",
      "preconditions": "ERP dev; ADMIN; власні динамічні root/source/control/supplier; три ресурсні отримання та три одиниці майна.",
      "testData": "Маркер iex-*; різні Unicode назви та відсутня назва. Cleanup лише власних записів, повторний GET архівації.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "tags": "export,invoice-name,xlsx,automated,dev",
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-INVNAME-EXP-UI-001"
      ],
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Власна локація; Видати/Отримати → Отримано → сьогодні → Експорт в Excel; повторити через меню По партійно.",
          "expectedText": "Обидва завантажені XLSX мають правильні назви А/Б/порожньо за ID та кількості; повторний GET без змін."
        }
      ]
    },
    {
      "testId": "TC-INVNAME-EXP-UI-002",
      "featureId": "REQ-INVNAME-EXPORT",
      "acKey": "AC-01",
      "title": "Експорт даних завантажує назви у звичайному і попартійному XLSX",
      "description": "src/test/java/com/erp/tests/ui/InvoiceNameExportUiTest.java#globalExportDownloadsInvoiceNames",
      "expectedResult": "У кожному файлі назва відповідає своєму отриманню/партії; відсутня назва порожня.",
      "preconditions": "ERP dev; ADMIN; власні динамічні root/source/control/supplier; три ресурсні отримання та три одиниці майна.",
      "testData": "Маркер iex-*; різні Unicode назви та відсутня назва. Cleanup лише власних записів, повторний GET архівації.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "tags": "export,invoice-name,xlsx,automated,dev",
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-INVNAME-EXP-UI-002"
      ],
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Експорт даних → Переміщення → сьогодні → завантажити; увімкнути партії і повторити.",
          "expectedText": "У кожному файлі назва відповідає своєму отриманню/партії; відсутня назва порожня."
        }
      ]
    },
    {
      "testId": "TC-INVNAME-EXP-UI-003",
      "featureId": "REQ-INVNAME-EXPORT",
      "acKey": "AC-03",
      "title": "Експорт списку майна включає назву в накладній",
      "description": "src/test/java/com/erp/tests/ui/InvoiceNameExportUiTest.java#equipmentListDownloadsInvoiceNames",
      "expectedResult": "Завантажений XLSX має рівно одну колонку Назва в накладній і точні значення за інвентарним номером.",
      "preconditions": "ERP dev; ADMIN; власні динамічні root/source/control/supplier; три ресурсні отримання та три одиниці майна.",
      "testData": "Маркер iex-*; різні Unicode назви та відсутня назва. Cleanup лише власних записів, повторний GET архівації.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "tags": "export,invoice-name,xlsx,automated,dev",
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-INVNAME-EXP-UI-003"
      ],
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Відкрити список майна власної локації та натиснути Експорт в Excel.",
          "expectedText": "Завантажений XLSX має рівно одну колонку Назва в накладній і точні значення за інвентарним номером."
        }
      ]
    },
    {
      "testId": "TC-INVNAME-EXP-UI-004",
      "featureId": "REQ-INVNAME-EXPORT",
      "acKey": "AC-02",
      "title": "Перейменоване поле отримання зберігає введену назву",
      "description": "src/test/java/com/erp/tests/ui/InvoiceNameExportUiTest.java#renamedReceiptFieldSavesEnteredInvoiceName",
      "expectedResult": "Підпис Назва в накладній; старого підпису немає; збережена назва точно збігається в XLSX, контрольні одиниці незмінні.",
      "preconditions": "ERP dev; ADMIN; власні динамічні root/source/control/supplier; три ресурсні отримання та три одиниці майна.",
      "testData": "Маркер iex-*; різні Unicode назви та відсутня назва. Cleanup лише власних записів, повторний GET архівації.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "tags": "export,invoice-name,xlsx,automated,dev",
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-INVNAME-EXP-UI-004"
      ],
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Відкрити Нове майно; перевірити підпис; ввести Unicode назву, зберегти через UI; GET отримання, reload, експорт.",
          "expectedText": "Підпис Назва в накладній; старого підпису немає; збережена назва точно збігається в XLSX, контрольні одиниці незмінні."
        }
      ]
    }
  ],
  "payloads": [
    "cpma-1271-dev-20261212-r1-tcm-payload.json",
    "cpma-1271-adjacent-dev-20261212-r1-tcm-payload.json"
  ]
}
```
