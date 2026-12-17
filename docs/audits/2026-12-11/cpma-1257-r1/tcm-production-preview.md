# TCM update preview

```json
{
  "endpoint": "http://tcm.local",
  "currentFeature": {
    "id": 211,
    "featureId": "REQ-MFG-XLSX-TECH-MAPS",
    "title": "Техкарти — експорт в Excel",
    "description": "CPMA-1257. Експорт техкарт за фільтрами списку або з розділу «Експорт даних» зі спільною структурою XLSX.",
    "documentation": "# CPMA-1257 — Excel-експорт техкарт\n\nВимога `REQ-MFG-XLSX-TECH-MAPS` належить до `REQ-MFG-001` («Техкарти»).\n\n## Критерії приймання\n\n- **AC-01.** На сторінці «Техкарти» кнопка «Експорт в Excel» завантажує XLSX.\n- **AC-02.** Експорт зі сторінки «Техкарти» містить карти, які відповідають активним фільтрам списку. Вибір батьківської локації має ту саму область, що й список. За відсутності збігів файл містить заголовки. Доступ до локацій перевіряється за правами користувача.\n- **AC-03.** «Експорт даних → Технологічні карти» і «Техкарти → Експорт в Excel» використовують спільний функціонал генерації. Для однієї техкарти обидва файли містять однакові рядки.\n- **AC-04.** Аркуш `Тех_карти` містить колонки в порядку `ID`, `Назва`, `Тип`, `Статус`, `Ресурс`, `Од. виміру`, `Кількість`, `Вхід/Вихід`, `Група альтернатив`. ID і назва належать карті. Тип відображається як `Виготовлення`, `Розбір` або `Розкрій`, статус — як `Активна` або `Архівна`. Кожна складова має власний рядок із назвою ресурсу, одиницею виміру та кількістю. Напрямок — `Вхід` або `Вихід`. Назву групи заповнюють для її альтернативних ресурсів, решта клітинок цієї колонки порожні.\n\n## Автоматизовані сценарії\n\n- `TC-TM-XLSX-UI-001` (`AC-01`, `AC-02`, `AC-04`). У виробничій локації застосувати фільтри назви, продукту, сировини, категорії та хештегу. Натиснути кнопку на сторінці списку та звірити завантажені рядки.\n- `TC-TM-XLSX-API-001` (`AC-02`, `AC-04`). Звірити точні рядки для активного виготовлення з альтернативами, пошуку за сировиною, категорією та хештегом, архівного розбору, активного розкрою та фільтрів без збігів.\n- `TC-TM-XLSX-API-002` і `TC-TM-XLSX-UI-002` (`AC-02`). Порівняти список і XLSX при фільтрі батьківської локації з відомою картою в дочірній локації та контрольною картою поза ієрархією.\n- `TC-TM-XLSX-API-003` (`AC-02`). Читач із доступом до створеної виробничої локації може завантажити її карти. Запит до сторонньої локації та до глобального експорту без відповідного права повертає 403 без вкладення.\n- `TC-TM-XLSX-API-004` (`AC-02`). Змінити кількість виходу, щоб отримати нову версію. Якщо список з фільтром архіву показує попередню версію, звірити її ID та складові в XLSX.\n- `TC-TM-XLSX-UI-003` (`AC-03`, `AC-04`). Завантажити файл з кожної сторінки. Звірити техкарту, спільну для двох експортів, і перевірити контрольні карти всіх типів та обох статусів у глобальному файлі.\n\nЕкспорт читає рецепти та формує файл. Сценарії не змінюють спільних залишків або лічильників, тому окремий конкурентний тест для цих вимог не потрібен. Усі тестові локації, ресурси й техкарти створюються з унікальною міткою та архівуються після прогону.\n",
    "module": "MFG",
    "priority": "HIGH",
    "status": "ACTIVE",
    "treeDepth": 2,
    "parentFeatureId": "REQ-MFG-001",
    "acceptanceCriteria": [
      {
        "id": 1121,
        "acId": "AC-01",
        "text": "На сторінці «Техкарти» кнопка «Експорт в Excel» завантажує XLSX.",
        "featureDbId": 211,
        "featureId": "REQ-MFG-XLSX-TECH-MAPS",
        "featureTitle": "Техкарти — експорт в Excel",
        "testIds": [
          "TC-TM-XLSX-UI-001"
        ]
      },
      {
        "id": 1122,
        "acId": "AC-02",
        "text": "Експорт зі сторінки «Техкарти» містить карти, які відповідають активним фільтрам списку. Вибір батьківської локації має ту саму область, що й список. За відсутності збігів файл містить заголовки. Доступ до локацій перевіряється за правами користувача.",
        "featureDbId": 211,
        "featureId": "REQ-MFG-XLSX-TECH-MAPS",
        "featureTitle": "Техкарти — експорт в Excel",
        "testIds": [
          "TC-TM-XLSX-API-002",
          "TC-TM-XLSX-API-003",
          "TC-TM-XLSX-API-004",
          "TC-TM-XLSX-UI-002"
        ]
      },
      {
        "id": 1123,
        "acId": "AC-03",
        "text": "«Експорт даних → Технологічні карти» і «Техкарти → Експорт в Excel» використовують спільний функціонал генерації. Для однієї техкарти обидва файли містять однакові рядки.",
        "featureDbId": 211,
        "featureId": "REQ-MFG-XLSX-TECH-MAPS",
        "featureTitle": "Техкарти — експорт в Excel",
        "testIds": [
          "TC-TM-XLSX-UI-003"
        ]
      },
      {
        "id": 1124,
        "acId": "AC-04",
        "text": "Аркуш `Тех_карти` містить колонки в порядку `ID`, `Назва`, `Тип`, `Статус`, `Ресурс`, `Од. виміру`, `Кількість`, `Вхід/Вихід`, `Група альтернатив`. ID і назва належать карті. Тип відображається як `Виготовлення`, `Розбір` або `Розкрій`, статус — як `Активна` або `Архівна`. Кожна складова має власний рядок із назвою ресурсу, одиницею виміру та кількістю. Напрямок — `Вхід` або `Вихід`. Назву групи заповнюють для її альтернативних ресурсів, решта клітинок цієї колонки порожні.",
        "featureDbId": 211,
        "featureId": "REQ-MFG-XLSX-TECH-MAPS",
        "featureTitle": "Техкарти — експорт в Excel",
        "testIds": [
          "TC-TM-XLSX-API-001"
        ]
      }
    ]
  },
  "currentCases": [
    {
      "id": 2643,
      "testId": "TC-TM-XLSX-API-001",
      "title": "Дев’ять колонок, точні рядки складових та порожній результат",
      "description": "src/test/java/com/erp/tests/functional/tech_map/TechMapExcelExportApiTest.java#exportsExactRowsForFiltersAndEmptyResult",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev. Створені тестом батьківські та виробничі локації, ресурси й техкарти.",
      "testData": "Ізольовані об’єкти з міткою tm-xlsx. Cleanup архівує лише створені ID та перевіряє GET.",
      "expectedResult": "Аркуш Тех_карти з дев’ятьма заголовками. Точні ID, назви, українські типи, статуси, складові, одиниці, кількості й напрямки. Ім’я групи є лише в рядках альтернатив. Без збігів — самі заголовки.",
      "tags": "tech-maps,excel,CPMA-1257",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-TM-XLSX-API-001"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-04T14:30:53",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1124,
      "acId": "AC-04",
      "featureDbId": 211,
      "featureId": "REQ-MFG-XLSX-TECH-MAPS",
      "featureTitle": "Техкарти — експорт в Excel",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Виконати фільтрований GET для активного виготовлення, пошуку за сировиною, категорією та хештегом, архівного розбору, активного розкрою та пошуку без збігів.",
          "expectedText": "Аркуш Тех_карти з дев’ятьма заголовками. Точні ID, назви, українські типи, статуси, складові, одиниці, кількості й напрямки. Ім’я групи є лише в рядках альтернатив. Без збігів — самі заголовки."
        }
      ],
      "createdAt": "2026-12-04T12:15:55.871633",
      "updatedAt": "2026-12-04T12:33:52.482182"
    },
    {
      "id": 2644,
      "testId": "TC-TM-XLSX-API-002",
      "title": "API: карти дочірньої локації у списку та експорті",
      "description": "src/test/java/com/erp/tests/functional/tech_map/TechMapExcelExportApiTest.java#parentLocationExportsSameMatchesAsList",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev. Створені тестом батьківські та виробничі локації, ресурси й техкарти.",
      "testData": "Ізольовані об’єкти з міткою tm-xlsx. Cleanup архівує лише створені ID та перевіряє GET.",
      "expectedResult": "Список і XLSX містять карту дочірньої локації з однаковим ID. Карта сторонньої локації відсутня.",
      "tags": "tech-maps,excel,CPMA-1257",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-TM-XLSX-API-002"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "FAIL",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-04T14:31:00",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1122,
      "acId": "AC-02",
      "featureDbId": 211,
      "featureId": "REQ-MFG-XLSX-TECH-MAPS",
      "featureTitle": "Техкарти — експорт в Excel",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Порівняти GET списку і GET XLSX за ID батьківської локації та однаковими фільтрами.",
          "expectedText": "Список і XLSX містять карту дочірньої локації з однаковим ID. Карта сторонньої локації відсутня."
        }
      ],
      "createdAt": "2026-12-04T12:15:56.106708",
      "updatedAt": "2026-12-04T12:33:52.525746"
    },
    {
      "id": 2645,
      "testId": "TC-TM-XLSX-API-003",
      "title": "Доступ читача до експорту в межах наданої локації",
      "description": "src/test/java/com/erp/tests/functional/tech_map/TechMapExcelExportApiTest.java#scopedReaderCanExportOwnLocationOnly",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev. Створені тестом батьківські та виробничі локації, ресурси й техкарти.",
      "testData": "Ізольовані об’єкти з міткою tm-xlsx. Cleanup архівує лише створені ID та перевіряє GET.",
      "expectedResult": "Власна локація повертає 200 і точні XLSX-рядки, стороння та глобальний експорт повертають 403 без вкладення.",
      "tags": "tech-maps,excel,CPMA-1257",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-TM-XLSX-API-003"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-04T14:31:01",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1122,
      "acId": "AC-02",
      "featureDbId": 211,
      "featureId": "REQ-MFG-XLSX-TECH-MAPS",
      "featureTitle": "Техкарти — експорт в Excel",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Створити читача з доступом до виробничої локації. Завантажити власні карти, потім перевірити сторонню локацію та глобальний експорт.",
          "expectedText": "Власна локація повертає 200 і точні XLSX-рядки, стороння та глобальний експорт повертають 403 без вкладення."
        }
      ],
      "createdAt": "2026-12-04T12:15:56.322316",
      "updatedAt": "2026-12-04T12:33:52.565924"
    },
    {
      "id": 2649,
      "testId": "TC-TM-XLSX-API-004",
      "title": "Експорт попередньої версії, яку показує архівний фільтр",
      "description": "src/test/java/com/erp/tests/functional/tech_map/TechMapExcelExportApiTest.java#exportsArchivedVersionShownByList",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev. Створені тестом батьківські та виробничі локації, ресурси й техкарти.",
      "testData": "Ізольовані об’єкти з міткою tm-xlsx. Cleanup архівує лише створені ID та перевіряє GET.",
      "expectedResult": "XLSX містить попередню версію, показану в списку, з її ID, статусом Архівна й попередніми кількостями.",
      "tags": "tech-maps,excel,CPMA-1257",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-TM-XLSX-API-004"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "FAIL",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-04T14:31:14",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1122,
      "acId": "AC-02",
      "featureDbId": 211,
      "featureId": "REQ-MFG-XLSX-TECH-MAPS",
      "featureTitle": "Техкарти — експорт в Excel",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Змінити кількість виходу й отримати новий ID версії. Викликати список і XLSX для архівних карт із тією самою назвою й локацією.",
          "expectedText": "XLSX містить попередню версію, показану в списку, з її ID, статусом Архівна й попередніми кількостями."
        }
      ],
      "createdAt": "2026-12-04T12:30:45.615933",
      "updatedAt": "2026-12-04T12:33:52.609669"
    },
    {
      "id": 2646,
      "testId": "TC-TM-XLSX-UI-001",
      "title": "Кнопка Excel завантажує відфільтровані карти",
      "description": "src/test/java/com/erp/tests/ui/TechMapExcelExportUiTest.java#techMapsButtonDownloadsFilteredWorkbook",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev. Створені тестом батьківські та виробничі локації, ресурси й техкарти.",
      "testData": "Ізольовані об’єкти з міткою tm-xlsx. Cleanup архівує лише створені ID та перевіряє GET.",
      "expectedResult": "Кнопка доступна, завантажується читабельний XLSX. Він містить усі чотири рядки єдиної карти, що відповідає фільтрам.",
      "tags": "tech-maps,excel,CPMA-1257",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-TM-XLSX-UI-001"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-04T14:32:04",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1121,
      "acId": "AC-01",
      "featureDbId": 211,
      "featureId": "REQ-MFG-XLSX-TECH-MAPS",
      "featureTitle": "Техкарти — експорт в Excel",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "На сторінці Техкарти відкрити виробничу локацію, застосувати фільтри назви, продукту, сировини, категорії та хештегу. Натиснути Експорт в Excel.",
          "expectedText": "Кнопка доступна, завантажується читабельний XLSX. Він містить усі чотири рядки єдиної карти, що відповідає фільтрам."
        }
      ],
      "createdAt": "2026-12-04T12:15:56.51473",
      "updatedAt": "2026-12-04T12:33:52.655355"
    },
    {
      "id": 2647,
      "testId": "TC-TM-XLSX-UI-002",
      "title": "UI: експорт при виборі батьківської локації",
      "description": "src/test/java/com/erp/tests/ui/TechMapExcelExportUiTest.java#parentLocationDownloadsVisibleChildTechMap",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev. Створені тестом батьківські та виробничі локації, ресурси й техкарти.",
      "testData": "Ізольовані об’єкти з міткою tm-xlsx. Cleanup архівує лише створені ID та перевіряє GET.",
      "expectedResult": "У XLSX є ID і всі складові карти, яку видно у списку. Сторонні карти відсутні.",
      "tags": "tech-maps,excel,CPMA-1257",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-TM-XLSX-UI-002"
      ],
      "parameterized": false,
      "executionStatus": "FAIL",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-04T14:31:55",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1122,
      "acId": "AC-02",
      "featureDbId": 211,
      "featureId": "REQ-MFG-XLSX-TECH-MAPS",
      "featureTitle": "Техкарти — експорт в Excel",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Вибрати батьківську локацію, застосувати фільтри та побачити карту дитини у списку. Завантажити Excel.",
          "expectedText": "У XLSX є ID і всі складові карти, яку видно у списку. Сторонні карти відсутні."
        }
      ],
      "createdAt": "2026-12-04T12:15:56.71212",
      "updatedAt": "2026-12-04T12:33:52.695319"
    },
    {
      "id": 2648,
      "testId": "TC-TM-XLSX-UI-003",
      "title": "Однакова структура й рядки в обох експортованих файлах",
      "description": "src/test/java/com/erp/tests/ui/TechMapExcelExportUiTest.java#dataExportUsesSameWorkbookContract",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev. Створені тестом батьківські та виробничі локації, ресурси й техкарти.",
      "testData": "Ізольовані об’єкти з міткою tm-xlsx. Cleanup архівує лише створені ID та перевіряє GET.",
      "expectedResult": "Обидва файли мають аркуш Тех_карти з однаковими заголовками та точними спільними рядками. У глобальному файлі є власні карти трьох типів та обох статусів.",
      "tags": "tech-maps,excel,CPMA-1257",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-TM-XLSX-UI-003"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-04T14:31:40",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1123,
      "acId": "AC-03",
      "featureDbId": 211,
      "featureId": "REQ-MFG-XLSX-TECH-MAPS",
      "featureTitle": "Техкарти — експорт в Excel",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Завантажити відфільтрований файл з Техкарт. На Експорті даних вибрати Технологічні карти та завантажити другий файл.",
          "expectedText": "Обидва файли мають аркуш Тех_карти з однаковими заголовками та точними спільними рядками. У глобальному файлі є власні карти трьох типів та обох статусів."
        }
      ],
      "createdAt": "2026-12-04T12:15:56.887666",
      "updatedAt": "2026-12-04T12:33:52.739676"
    }
  ],
  "proposedDocumentation": "# CPMA-1257 — Excel-експорт техкарт\n\nВимога `REQ-MFG-XLSX-TECH-MAPS` належить до `REQ-MFG-001` («Техкарти»).\n\n## Критерії приймання\n\n- **AC-01.** На сторінці «Техкарти» кнопка «Експорт в Excel» завантажує XLSX.\n- **AC-02.** Експорт зі сторінки «Техкарти» містить карти, які відповідають активним фільтрам списку. Вибір батьківської локації має ту саму область, що й список. За відсутності збігів файл містить заголовки. Доступ до локацій перевіряється за правами користувача.\n- **AC-03.** «Експорт даних → Технологічні карти» і «Техкарти → Експорт в Excel» використовують спільний функціонал генерації. Для однієї техкарти обидва файли містять однакові рядки.\n- **AC-04.** Аркуш `Тех_карти` містить колонки в порядку `ID`, `Назва`, `Тип`, `Статус`, `Ресурс`, `Од. виміру`, `Кількість`, `Вхід/Вихід`, `Група альтернатив`. ID і назва належать карті. Тип відображається як `Виготовлення`, `Розбір` або `Розкрій`, статус — як `Активна` або `Архівна`. Кожна складова має власний рядок із назвою ресурсу, одиницею виміру та кількістю. Напрямок — `Вхід` або `Вихід`. Назву групи заповнюють для її альтернативних ресурсів, решта клітинок цієї колонки порожні.\n\n## Автоматизовані сценарії\n\n- `TC-TM-XLSX-UI-001` (`AC-01`, `AC-02`, `AC-04`). У виробничій локації застосувати фільтри назви, продукту, сировини, категорії та хештегу. Натиснути кнопку на сторінці списку та звірити завантажені рядки.\n- `TC-TM-XLSX-API-001` (`AC-02`, `AC-04`). Звірити точні рядки для активного виготовлення з альтернативами, пошуку за сировиною, категорією та хештегом, архівного розбору, активного розкрою та фільтрів без збігів.\n- `TC-TM-XLSX-API-002` і `TC-TM-XLSX-UI-002` (`AC-02`). Порівняти список і XLSX при фільтрі батьківської локації з відомою картою в дочірній локації та контрольною картою поза ієрархією.\n- `TC-TM-XLSX-API-003` (`AC-02`). Читач із доступом до створеної виробничої локації може завантажити її карти. Запит до сторонньої локації та до глобального експорту без відповідного права повертає 403 без вкладення.\n- `TC-TM-XLSX-API-004` (`AC-02`). Змінити кількість виходу, щоб отримати нову версію. Якщо список з фільтром архіву показує попередню версію, звірити її ID та складові в XLSX.\n- `TC-TM-XLSX-UI-003` (`AC-03`, `AC-04`). Завантажити файл з кожної сторінки. Звірити техкарту, спільну для двох експортів, і перевірити контрольні карти всіх типів та обох статусів у глобальному файлі.\n\nЕкспорт читає рецепти та формує файл. Сценарії не змінюють спільних залишків або лічильників, тому окремий конкурентний тест для цих вимог не потрібен. Усі тестові локації, ресурси й техкарти створюються з унікальною міткою та архівуються після прогону.\n",
  "proposedCriteria": [
    [
      "AC-01",
      "На сторінці «Техкарти» кнопка «Експорт в Excel» завантажує XLSX."
    ],
    [
      "AC-02",
      "Експорт зі сторінки «Техкарти» містить карти, які відповідають активним фільтрам списку. Вибір батьківської локації має ту саму область, що й список. За відсутності збігів файл містить заголовки. Доступ до локацій перевіряється за правами користувача."
    ],
    [
      "AC-03",
      "«Експорт даних → Технологічні карти» і «Техкарти → Експорт в Excel» використовують спільний функціонал генерації. Для однієї техкарти обидва файли містять однакові рядки."
    ],
    [
      "AC-04",
      "Аркуш `Тех_карти` містить колонки в порядку `ID`, `Назва`, `Тип`, `Статус`, `Ресурс`, `Од. виміру`, `Кількість`, `Вхід/Вихід`, `Група альтернатив`. ID і назва належать карті. Тип відображається як `Виготовлення`, `Розбір` або `Розкрій`, статус — як `Активна` або `Архівна`. Кожна складова має власний рядок із назвою ресурсу, одиницею виміру та кількістю. Напрямок — `Вхід` або `Вихід`. Назву групи заповнюють для її альтернативних ресурсів, решта клітинок цієї колонки порожні."
    ]
  ],
  "proposedCases": [
    {
      "testId": "TC-TM-XLSX-API-001",
      "featureId": "REQ-MFG-XLSX-TECH-MAPS",
      "acKey": "AC-02",
      "title": "Точні рядки експорту за фільтрами та порожній результат",
      "description": "src/test/java/com/erp/tests/functional/tech_map/TechMapExcelExportApiTest.java#exportsExactRowsForFiltersAndEmptyResult\nЕкспортувати власні карти за назвою, продуктом, сировиною, категорією, хештегом, типом і статусом; повторити без збігів.",
      "expectedResult": "Точні рядки трьох типів і обох статусів; альтернативи й дробові кількості; без збігів тільки заголовки; карти незмінні.",
      "jiraIssueKey": "CPMA-1257",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "tags": "tech-map,excel,cpma-1257,automated",
      "preconditions": "ERP dev; ADMIN. TechMapExcelFixture створює динамічні parent/work/outside-parent/outside, власні ресурси, категорію і карти з унікальним marker.",
      "testData": "input=1.5, output=2; альтернативи 0.25/0.75; cutting outputs=2/3. Cleanup архівує лише власні ID і перевіряє GET; видаляє власну категорію, деактивує читача.",
      "apiAutomationIds": [
        "TC-TM-XLSX-API-001"
      ],
      "uiAutomationIds": [],
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Експортувати власні карти за назвою, продуктом, сировиною, категорією, хештегом, типом і статусом; повторити без збігів.",
          "expectedText": "Точні рядки трьох типів і обох статусів; альтернативи й дробові кількості; без збігів тільки заголовки; карти незмінні."
        },
        {
          "stepOrder": 2,
          "actionText": "Виконати tracked cleanup та перевірити повторним GET.",
          "expectedText": "Власні карти/ресурси/локації архівні, категорія видалена; cleanup без помилок."
        }
      ]
    },
    {
      "testId": "TC-TM-XLSX-API-002",
      "featureId": "REQ-MFG-XLSX-TECH-MAPS",
      "acKey": "AC-02",
      "title": "Батьківська локація експортує карти нащадка зі списку",
      "description": "src/test/java/com/erp/tests/functional/tech_map/TechMapExcelExportApiTest.java#parentLocationExportsSameMatchesAsList\nПорівняти GET списку та XLSX із тим самим фільтром батьківської локації; контрольна карта поза ієрархією.",
      "expectedResult": "У списку та XLSX є та сама дочірня карта; сторонньої карти немає.",
      "jiraIssueKey": "CPMA-1257",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "tags": "tech-map,excel,cpma-1257,automated",
      "preconditions": "ERP dev; ADMIN. TechMapExcelFixture створює динамічні parent/work/outside-parent/outside, власні ресурси, категорію і карти з унікальним marker.",
      "testData": "input=1.5, output=2; альтернативи 0.25/0.75; cutting outputs=2/3. Cleanup архівує лише власні ID і перевіряє GET; видаляє власну категорію, деактивує читача.",
      "apiAutomationIds": [
        "TC-TM-XLSX-API-002"
      ],
      "uiAutomationIds": [],
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Порівняти GET списку та XLSX із тим самим фільтром батьківської локації; контрольна карта поза ієрархією.",
          "expectedText": "У списку та XLSX є та сама дочірня карта; сторонньої карти немає."
        },
        {
          "stepOrder": 2,
          "actionText": "Виконати tracked cleanup та перевірити повторним GET.",
          "expectedText": "Власні карти/ресурси/локації архівні, категорія видалена; cleanup без помилок."
        }
      ]
    },
    {
      "testId": "TC-TM-XLSX-API-003",
      "featureId": "REQ-MFG-XLSX-TECH-MAPS",
      "acKey": "AC-02",
      "title": "Читач експортує лише доступну йому локацію",
      "description": "src/test/java/com/erp/tests/functional/tech_map/TechMapExcelExportApiTest.java#scopedReaderCanExportOwnLocationOnly\nСтворити читача з tech-map-list.read лише на власну локацію; запитати її експорт, сторонню локацію і глобальний експорт.",
      "expectedResult": "Свій XLSX містить точні рядки; стороння локація та глобальний експорт без права повертають 403 без attachment.",
      "jiraIssueKey": "CPMA-1257",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "tags": "tech-map,excel,cpma-1257,automated",
      "preconditions": "ERP dev; ADMIN. TechMapExcelFixture створює динамічні parent/work/outside-parent/outside, власні ресурси, категорію і карти з унікальним marker.",
      "testData": "input=1.5, output=2; альтернативи 0.25/0.75; cutting outputs=2/3. Cleanup архівує лише власні ID і перевіряє GET; видаляє власну категорію, деактивує читача.",
      "apiAutomationIds": [
        "TC-TM-XLSX-API-003"
      ],
      "uiAutomationIds": [],
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Створити читача з tech-map-list.read лише на власну локацію; запитати її експорт, сторонню локацію і глобальний експорт.",
          "expectedText": "Свій XLSX містить точні рядки; стороння локація та глобальний експорт без права повертають 403 без attachment."
        },
        {
          "stepOrder": 2,
          "actionText": "Виконати tracked cleanup та перевірити повторним GET.",
          "expectedText": "Власні карти/ресурси/локації архівні, категорія видалена; cleanup без помилок."
        }
      ]
    },
    {
      "testId": "TC-TM-XLSX-API-004",
      "featureId": "REQ-MFG-XLSX-TECH-MAPS",
      "acKey": "AC-02",
      "title": "Архівна попередня версія зі списку присутня в Excel",
      "description": "src/test/java/com/erp/tests/functional/tech_map/TechMapExcelExportApiTest.java#exportsArchivedVersionShownByList\nСтворити карту, змінити output amount з 2 на 4, зберегти нову версію; отримати архівний список та XLSX з однаковими фільтрами.",
      "expectedResult": "Список та XLSX містять попередню версію з початковим ID і output amount=2, статус Архівна.",
      "jiraIssueKey": "CPMA-1257",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "tags": "tech-map,excel,cpma-1257,automated",
      "preconditions": "ERP dev; ADMIN. TechMapExcelFixture створює динамічні parent/work/outside-parent/outside, власні ресурси, категорію і карти з унікальним marker.",
      "testData": "input=1.5, output=2; альтернативи 0.25/0.75; cutting outputs=2/3. Cleanup архівує лише власні ID і перевіряє GET; видаляє власну категорію, деактивує читача.",
      "apiAutomationIds": [
        "TC-TM-XLSX-API-004"
      ],
      "uiAutomationIds": [],
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Створити карту, змінити output amount з 2 на 4, зберегти нову версію; отримати архівний список та XLSX з однаковими фільтрами.",
          "expectedText": "Список та XLSX містять попередню версію з початковим ID і output amount=2, статус Архівна."
        },
        {
          "stepOrder": 2,
          "actionText": "Виконати tracked cleanup та перевірити повторним GET.",
          "expectedText": "Власні карти/ресурси/локації архівні, категорія видалена; cleanup без помилок."
        }
      ]
    },
    {
      "testId": "TC-TM-XLSX-UI-001",
      "featureId": "REQ-MFG-XLSX-TECH-MAPS",
      "acKey": "AC-01",
      "title": "Кнопка Техкарт завантажує Excel з активними UI-фільтрами",
      "description": "src/test/java/com/erp/tests/ui/TechMapExcelExportUiTest.java#techMapsButtonDownloadsFilteredWorkbook\nУ реальному UI вибрати власну локацію, назву, продукт, сировину, категорію та хештег; натиснути Експорт в Excel.",
      "expectedResult": "Кнопка доступна; справжнє завантаження XLSX; дев’ять заголовків, точні рядки видимої карти, незмінність GET.",
      "jiraIssueKey": "CPMA-1257",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "tags": "tech-map,excel,cpma-1257,automated",
      "preconditions": "ERP dev; ADMIN. TechMapExcelFixture створює динамічні parent/work/outside-parent/outside, власні ресурси, категорію і карти з унікальним marker.",
      "testData": "input=1.5, output=2; альтернативи 0.25/0.75; cutting outputs=2/3. Cleanup архівує лише власні ID і перевіряє GET; видаляє власну категорію, деактивує читача.",
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-TM-XLSX-UI-001"
      ],
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "У реальному UI вибрати власну локацію, назву, продукт, сировину, категорію та хештег; натиснути Експорт в Excel.",
          "expectedText": "Кнопка доступна; справжнє завантаження XLSX; дев’ять заголовків, точні рядки видимої карти, незмінність GET."
        },
        {
          "stepOrder": 2,
          "actionText": "Виконати tracked cleanup та перевірити повторним GET.",
          "expectedText": "Власні карти/ресурси/локації архівні, категорія видалена; cleanup без помилок."
        }
      ]
    },
    {
      "testId": "TC-TM-XLSX-UI-002",
      "featureId": "REQ-MFG-XLSX-TECH-MAPS",
      "acKey": "AC-02",
      "title": "Експорт у батьківському workspace містить видиму дочірню карту",
      "description": "src/test/java/com/erp/tests/ui/TechMapExcelExportUiTest.java#parentLocationDownloadsVisibleChildTechMap\nУ UI вибрати батьківський workspace, застосувати назву й продукт; перевірити видиму дочірню карту та завантажити Excel.",
      "expectedResult": "XLSX містить точні рядки видимої карти нащадка; контрольна гілка не експортується.",
      "jiraIssueKey": "CPMA-1257",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "tags": "tech-map,excel,cpma-1257,automated",
      "preconditions": "ERP dev; ADMIN. TechMapExcelFixture створює динамічні parent/work/outside-parent/outside, власні ресурси, категорію і карти з унікальним marker.",
      "testData": "input=1.5, output=2; альтернативи 0.25/0.75; cutting outputs=2/3. Cleanup архівує лише власні ID і перевіряє GET; видаляє власну категорію, деактивує читача.",
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-TM-XLSX-UI-002"
      ],
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "У UI вибрати батьківський workspace, застосувати назву й продукт; перевірити видиму дочірню карту та завантажити Excel.",
          "expectedText": "XLSX містить точні рядки видимої карти нащадка; контрольна гілка не експортується."
        },
        {
          "stepOrder": 2,
          "actionText": "Виконати tracked cleanup та перевірити повторним GET.",
          "expectedText": "Власні карти/ресурси/локації архівні, категорія видалена; cleanup без помилок."
        }
      ]
    },
    {
      "testId": "TC-TM-XLSX-UI-003",
      "featureId": "REQ-MFG-XLSX-TECH-MAPS",
      "acKey": "AC-03",
      "title": "Техкарти й Експорт даних використовують однаковий формат і рядки",
      "description": "src/test/java/com/erp/tests/ui/TechMapExcelExportUiTest.java#dataExportUsesSameWorkbookContract\nЗавантажити XLSX зі списку, перейти у Експорт даних → Технологічні карти, завантажити глобальний файл.",
      "expectedResult": "Рядки спільної карти однакові; глобальний файл містить усі власні карти трьох типів і обох статусів, альтернативи та дев’ять колонок; GET незмінний.",
      "jiraIssueKey": "CPMA-1257",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "tags": "tech-map,excel,cpma-1257,automated",
      "preconditions": "ERP dev; ADMIN. TechMapExcelFixture створює динамічні parent/work/outside-parent/outside, власні ресурси, категорію і карти з унікальним marker.",
      "testData": "input=1.5, output=2; альтернативи 0.25/0.75; cutting outputs=2/3. Cleanup архівує лише власні ID і перевіряє GET; видаляє власну категорію, деактивує читача.",
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-TM-XLSX-UI-003"
      ],
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Завантажити XLSX зі списку, перейти у Експорт даних → Технологічні карти, завантажити глобальний файл.",
          "expectedText": "Рядки спільної карти однакові; глобальний файл містить усі власні карти трьох типів і обох статусів, альтернативи та дев’ять колонок; GET незмінний."
        },
        {
          "stepOrder": 2,
          "actionText": "Виконати tracked cleanup та перевірити повторним GET.",
          "expectedText": "Власні карти/ресурси/локації архівні, категорія видалена; cleanup без помилок."
        }
      ]
    }
  ]
}
```
