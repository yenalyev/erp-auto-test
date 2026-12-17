# TCM update preview

```json
{
  "endpoint": "http://tcm.local",
  "currentFeature": {
    "id": 211,
    "featureId": "REQ-MFG-XLSX-TECH-MAPS",
    "title": "CPMA-1257 — Техкарти: експорт в Excel",
    "description": "Експорт за активними фільтрами Техкарт; спільна генерація з Експортом даних; аркуш Тех_карти із дев’ятьма колонками.",
    "documentation": "# CPMA-1257 — Excel-експорт техкарт\n\nВимога `REQ-MFG-XLSX-TECH-MAPS` належить до `REQ-MFG-001` («Техкарти»).\n\n## Критерії приймання\n\n- **AC-01.** На сторінці «Техкарти» кнопка «Експорт в Excel» завантажує XLSX.\n- **AC-02.** Експорт зі сторінки «Техкарти» містить карти, які відповідають активним фільтрам списку. Після зміни кількості виходу з 2 на 4 зі створенням нової версії попередня версія доступна у списку з фільтром архіву та в Excel без зміни фільтрів: початкові ID, назва, статус «Архівна», вхідні складові та кількість виходу 2. Нова активна версія з виходом 4 до архівного експорту не потрапляє. Вибір батьківської локації має ту саму область, що й список. За відсутності збігів файл містить заголовки. Доступ до локацій перевіряється за правами користувача.\n- **AC-03.** «Експорт даних → Технологічні карти» і «Техкарти → Експорт в Excel» використовують спільний функціонал генерації. Для однієї техкарти обидва файли містять однакові рядки.\n- **AC-04.** Аркуш `Тех_карти` містить колонки в порядку `ID`, `Назва`, `Тип`, `Статус`, `Ресурс`, `Од. виміру`, `Кількість`, `Вхід/Вихід`, `Група альтернатив`. ID і назва належать карті. Тип відображається як `Виготовлення`, `Розбір` або `Розкрій`, статус — як `Активна` або `Архівна`. Кожна складова має власний рядок із назвою ресурсу, одиницею виміру та кількістю. Напрямок — `Вхід` або `Вихід`. Назву групи заповнюють для її альтернативних ресурсів, решта клітинок цієї колонки порожні.\n\n## Автоматизовані сценарії\n\n- `TC-TM-XLSX-UI-001` (`AC-01`, `AC-02`, `AC-04`). У виробничій локації застосувати фільтри назви, продукту, сировини, категорії та хештегу. Натиснути кнопку на сторінці списку та звірити завантажені рядки.\n- `TC-TM-XLSX-API-001` (`AC-02`, `AC-04`). Звірити точні рядки для активного виготовлення з альтернативами, пошуку за сировиною, категорією та хештегом, архівного розбору, активного розкрою та фільтрів без збігів.\n- `TC-TM-XLSX-API-002` і `TC-TM-XLSX-UI-002` (`AC-02`). Порівняти список і XLSX при фільтрі батьківської локації з відомою картою в дочірній локації та контрольною картою поза ієрархією.\n- `TC-TM-XLSX-API-003` (`AC-02`). Читач із доступом до створеної виробничої локації може завантажити її карти. Запит до сторонньої локації та до глобального експорту без відповідного права повертає 403 без вкладення.\n- `TC-TM-XLSX-API-004` (`AC-02`, `AC-04`). Змінити кількість виходу з 2 на 4, повторно прочитати обидва рецепти й контрольні карти. Список з фільтром архіву та XLSX мають містити попередню версію з початковим ID та виходом 2.\n- `TC-TM-XLSX-UI-004` (`AC-01`, `AC-02`, `AC-04`). Відкрити редагування через рядок списку, змінити вихід з 2 на 4 і зберегти. Вибрати архівний статус реальними UI-діями та завантажити XLSX без зміни фільтрів. Звірити початковий ID, назву, статус і всі складові; активна версія й контрольні карти відсутні у файлі.\n- `TC-TM-XLSX-UI-003` (`AC-03`, `AC-04`). Завантажити файл з кожної сторінки. Звірити техкарту, спільну для двох експортів, і перевірити контрольні карти всіх типів та обох статусів у глобальному файлі.\n\nЕкспорт читає рецепти та формує файл. Сценарії не змінюють спільних залишків або лічильників, тому окремий конкурентний тест для цих вимог не потрібен. Усі тестові локації, ресурси й техкарти створюються з унікальною міткою та архівуються після прогону.\n",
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
        "featureTitle": "CPMA-1257 — Техкарти: експорт в Excel",
        "testIds": [
          "TC-TM-XLSX-UI-001"
        ]
      },
      {
        "id": 1122,
        "acId": "AC-02",
        "text": "Експорт зі сторінки «Техкарти» містить карти, які відповідають активним фільтрам списку. Після зміни кількості виходу з 2 на 4 зі створенням нової версії попередня версія доступна у списку з фільтром архіву та в Excel без зміни фільтрів: початкові ID, назва, статус «Архівна», вхідні складові та кількість виходу 2. Нова активна версія з виходом 4 до архівного експорту не потрапляє. Вибір батьківської локації має ту саму область, що й список. За відсутності збігів файл містить заголовки. Доступ до локацій перевіряється за правами користувача.",
        "featureDbId": 211,
        "featureId": "REQ-MFG-XLSX-TECH-MAPS",
        "featureTitle": "CPMA-1257 — Техкарти: експорт в Excel",
        "testIds": [
          "TC-TM-XLSX-API-001",
          "TC-TM-XLSX-API-002",
          "TC-TM-XLSX-API-003",
          "TC-TM-XLSX-API-004",
          "TC-TM-XLSX-UI-002",
          "TC-TM-XLSX-UI-004"
        ]
      },
      {
        "id": 1123,
        "acId": "AC-03",
        "text": "«Експорт даних → Технологічні карти» і «Техкарти → Експорт в Excel» використовують спільний функціонал генерації. Для однієї техкарти обидва файли містять однакові рядки.",
        "featureDbId": 211,
        "featureId": "REQ-MFG-XLSX-TECH-MAPS",
        "featureTitle": "CPMA-1257 — Техкарти: експорт в Excel",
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
        "featureTitle": "CPMA-1257 — Техкарти: експорт в Excel",
        "testIds": []
      }
    ]
  },
  "currentCases": [
    {
      "id": 2643,
      "testId": "TC-TM-XLSX-API-001",
      "title": "Точні рядки експорту за фільтрами та порожній результат",
      "description": "src/test/java/com/erp/tests/functional/tech_map/TechMapExcelExportApiTest.java#exportsExactRowsForFiltersAndEmptyResult\nЕкспортувати власні карти за назвою, продуктом, сировиною, категорією, хештегом, типом і статусом; повторити без збігів.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN. TechMapExcelFixture створює динамічні parent/work/outside-parent/outside, власні ресурси, категорію і карти з унікальним marker.",
      "testData": "input=1.5, output=2; альтернативи 0.25/0.75; cutting outputs=2/3. Cleanup архівує лише власні ID і перевіряє GET; видаляє власну категорію, деактивує читача.",
      "expectedResult": "Точні рядки трьох типів і обох статусів; альтернативи й дробові кількості; без збігів тільки заголовки; карти незмінні.",
      "tags": "tech-map,excel,cpma-1257,automated",
      "author": "ai-mcp",
      "jiraIssueKey": "CPMA-1257",
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-TM-XLSX-API-001"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-12T16:58:08",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1122,
      "acId": "AC-02",
      "featureDbId": 211,
      "featureId": "REQ-MFG-XLSX-TECH-MAPS",
      "featureTitle": "CPMA-1257 — Техкарти: експорт в Excel",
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
      ],
      "createdAt": "2026-12-04T12:15:55.871633",
      "updatedAt": "2026-12-12T15:11:42.416293"
    },
    {
      "id": 2644,
      "testId": "TC-TM-XLSX-API-002",
      "title": "Батьківська локація експортує карти нащадка зі списку",
      "description": "src/test/java/com/erp/tests/functional/tech_map/TechMapExcelExportApiTest.java#parentLocationExportsSameMatchesAsList\nПорівняти GET списку та XLSX із тим самим фільтром батьківської локації; контрольна карта поза ієрархією.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN. TechMapExcelFixture створює динамічні parent/work/outside-parent/outside, власні ресурси, категорію і карти з унікальним marker.",
      "testData": "input=1.5, output=2; альтернативи 0.25/0.75; cutting outputs=2/3. Cleanup архівує лише власні ID і перевіряє GET; видаляє власну категорію, деактивує читача.",
      "expectedResult": "У списку та XLSX є та сама дочірня карта; сторонньої карти немає.",
      "tags": "tech-map,excel,cpma-1257,automated",
      "author": "ai-mcp",
      "jiraIssueKey": "CPMA-1257",
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-TM-XLSX-API-002"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-12T16:58:22",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1122,
      "acId": "AC-02",
      "featureDbId": 211,
      "featureId": "REQ-MFG-XLSX-TECH-MAPS",
      "featureTitle": "CPMA-1257 — Техкарти: експорт в Excel",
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
      ],
      "createdAt": "2026-12-04T12:15:56.106708",
      "updatedAt": "2026-12-12T15:11:42.451596"
    },
    {
      "id": 2645,
      "testId": "TC-TM-XLSX-API-003",
      "title": "Читач експортує лише доступну йому локацію",
      "description": "src/test/java/com/erp/tests/functional/tech_map/TechMapExcelExportApiTest.java#scopedReaderCanExportOwnLocationOnly\nСтворити читача з tech-map-list.read лише на власну локацію; запитати її експорт, сторонню локацію і глобальний експорт.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN. TechMapExcelFixture створює динамічні parent/work/outside-parent/outside, власні ресурси, категорію і карти з унікальним marker.",
      "testData": "input=1.5, output=2; альтернативи 0.25/0.75; cutting outputs=2/3. Cleanup архівує лише власні ID і перевіряє GET; видаляє власну категорію, деактивує читача.",
      "expectedResult": "Свій XLSX містить точні рядки; стороння локація та глобальний експорт без права повертають 403 без attachment.",
      "tags": "tech-map,excel,cpma-1257,automated",
      "author": "ai-mcp",
      "jiraIssueKey": "CPMA-1257",
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-TM-XLSX-API-003"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-12T16:58:23",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1122,
      "acId": "AC-02",
      "featureDbId": 211,
      "featureId": "REQ-MFG-XLSX-TECH-MAPS",
      "featureTitle": "CPMA-1257 — Техкарти: експорт в Excel",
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
      ],
      "createdAt": "2026-12-04T12:15:56.322316",
      "updatedAt": "2026-12-12T15:11:42.500111"
    },
    {
      "id": 2649,
      "testId": "TC-TM-XLSX-API-004",
      "title": "Архівна попередня версія зі списку присутня в Excel",
      "description": "src/test/java/com/erp/tests/functional/tech_map/TechMapExcelExportApiTest.java#exportsArchivedVersionShownByList\nСтворити карту, змінити output amount з 2 на 4, зберегти нову версію; отримати архівний список та XLSX з однаковими фільтрами.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN. TechMapExcelFixture створює динамічні parent/work/outside-parent/outside, власні ресурси, категорію і карти з унікальним marker.",
      "testData": "input=1.5, output=2; альтернативи 0.25/0.75; cutting outputs=2/3. Cleanup архівує лише власні ID і перевіряє GET; видаляє власну категорію, деактивує читача.",
      "expectedResult": "Список та XLSX містять попередню версію з початковим ID і output amount=2, статус Архівна.",
      "tags": "tech-map,excel,cpma-1257,automated",
      "author": "ai-mcp",
      "jiraIssueKey": "CPMA-1257",
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-TM-XLSX-API-004"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "FAIL",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-12T16:58:46",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1122,
      "acId": "AC-02",
      "featureDbId": 211,
      "featureId": "REQ-MFG-XLSX-TECH-MAPS",
      "featureTitle": "CPMA-1257 — Техкарти: експорт в Excel",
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
      ],
      "createdAt": "2026-12-04T12:30:45.615933",
      "updatedAt": "2026-12-12T15:11:42.536676"
    },
    {
      "id": 2646,
      "testId": "TC-TM-XLSX-UI-001",
      "title": "Кнопка Техкарт завантажує Excel з активними UI-фільтрами",
      "description": "src/test/java/com/erp/tests/ui/TechMapExcelExportUiTest.java#techMapsButtonDownloadsFilteredWorkbook\nУ реальному UI вибрати власну локацію, назву, продукт, сировину, категорію та хештег; натиснути Експорт в Excel.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN. TechMapExcelFixture створює динамічні parent/work/outside-parent/outside, власні ресурси, категорію і карти з унікальним marker.",
      "testData": "input=1.5, output=2; альтернативи 0.25/0.75; cutting outputs=2/3. Cleanup архівує лише власні ID і перевіряє GET; видаляє власну категорію, деактивує читача.",
      "expectedResult": "Кнопка доступна; справжнє завантаження XLSX; дев’ять заголовків, точні рядки видимої карти, незмінність GET.",
      "tags": "tech-map,excel,cpma-1257,automated",
      "author": "ai-mcp",
      "jiraIssueKey": "CPMA-1257",
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-TM-XLSX-UI-001"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-12T17:01:19",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1121,
      "acId": "AC-01",
      "featureDbId": 211,
      "featureId": "REQ-MFG-XLSX-TECH-MAPS",
      "featureTitle": "CPMA-1257 — Техкарти: експорт в Excel",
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
      ],
      "createdAt": "2026-12-04T12:15:56.51473",
      "updatedAt": "2026-12-12T15:11:42.591078"
    },
    {
      "id": 2647,
      "testId": "TC-TM-XLSX-UI-002",
      "title": "Експорт у батьківському workspace містить видиму дочірню карту",
      "description": "src/test/java/com/erp/tests/ui/TechMapExcelExportUiTest.java#parentLocationDownloadsVisibleChildTechMap\nУ UI вибрати батьківський workspace, застосувати назву й продукт; перевірити видиму дочірню карту та завантажити Excel.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN. TechMapExcelFixture створює динамічні parent/work/outside-parent/outside, власні ресурси, категорію і карти з унікальним marker.",
      "testData": "input=1.5, output=2; альтернативи 0.25/0.75; cutting outputs=2/3. Cleanup архівує лише власні ID і перевіряє GET; видаляє власну категорію, деактивує читача.",
      "expectedResult": "XLSX містить точні рядки видимої карти нащадка; контрольна гілка не експортується.",
      "tags": "tech-map,excel,cpma-1257,automated",
      "author": "ai-mcp",
      "jiraIssueKey": "CPMA-1257",
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-TM-XLSX-UI-002"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-12T17:01:10",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1122,
      "acId": "AC-02",
      "featureDbId": 211,
      "featureId": "REQ-MFG-XLSX-TECH-MAPS",
      "featureTitle": "CPMA-1257 — Техкарти: експорт в Excel",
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
      ],
      "createdAt": "2026-12-04T12:15:56.71212",
      "updatedAt": "2026-12-12T15:11:42.630745"
    },
    {
      "id": 2648,
      "testId": "TC-TM-XLSX-UI-003",
      "title": "Техкарти й Експорт даних використовують однаковий формат і рядки",
      "description": "src/test/java/com/erp/tests/ui/TechMapExcelExportUiTest.java#dataExportUsesSameWorkbookContract\nЗавантажити XLSX зі списку, перейти у Експорт даних → Технологічні карти, завантажити глобальний файл.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN. TechMapExcelFixture створює динамічні parent/work/outside-parent/outside, власні ресурси, категорію і карти з унікальним marker.",
      "testData": "input=1.5, output=2; альтернативи 0.25/0.75; cutting outputs=2/3. Cleanup архівує лише власні ID і перевіряє GET; видаляє власну категорію, деактивує читача.",
      "expectedResult": "Рядки спільної карти однакові; глобальний файл містить усі власні карти трьох типів і обох статусів, альтернативи та дев’ять колонок; GET незмінний.",
      "tags": "tech-map,excel,cpma-1257,automated",
      "author": "ai-mcp",
      "jiraIssueKey": "CPMA-1257",
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-TM-XLSX-UI-003"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-12T17:00:35",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1123,
      "acId": "AC-03",
      "featureDbId": 211,
      "featureId": "REQ-MFG-XLSX-TECH-MAPS",
      "featureTitle": "CPMA-1257 — Техкарти: експорт в Excel",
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
      ],
      "createdAt": "2026-12-04T12:15:56.887666",
      "updatedAt": "2026-12-12T15:11:42.664468"
    },
    {
      "id": 2764,
      "testId": "TC-TM-XLSX-UI-004",
      "title": "Попередня архівна версія експортується після редагування через UI",
      "description": "src/test/java/com/erp/tests/ui/TechMapExcelExportUiTest.java#archivedPreviousVersionDownloadsAfterUiEdit\nУ рядку власної карти відкрити Редагувати, змінити вихід з 2 на 4, зберегти; вибрати архівний статус, перевірити початковий ID у списку та натиснути Експорт в Excel без зміни фільтрів.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN. TechMapExcelFixture створює динамічні parent/work/outside-parent/outside, власні ресурси, категорію і карти з унікальним marker.",
      "testData": "input=1.5, output=2; альтернативи 0.25/0.75; cutting outputs=2/3. Cleanup архівує лише власні ID і перевіряє GET; видаляє власну категорію, деактивує читача.",
      "expectedResult": "Повторний GET підтверджує виходи 2 і 4, контрольні карти незмінні. Аркуш Тех_карти містить тільки початковий ID, назву, Архівна, вхід 1.5 і вихід 2; нова версія відсутня.",
      "tags": "tech-map,excel,cpma-1257,automated",
      "author": "ai-mcp",
      "jiraIssueKey": "CPMA-1257",
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-TM-XLSX-UI-004"
      ],
      "parameterized": false,
      "executionStatus": "FAIL",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-12T17:01:29",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1122,
      "acId": "AC-02",
      "featureDbId": 211,
      "featureId": "REQ-MFG-XLSX-TECH-MAPS",
      "featureTitle": "CPMA-1257 — Техкарти: експорт в Excel",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "У рядку власної карти відкрити Редагувати, змінити вихід з 2 на 4, зберегти; вибрати архівний статус, перевірити початковий ID у списку та натиснути Експорт в Excel без зміни фільтрів.",
          "expectedText": "Повторний GET підтверджує виходи 2 і 4, контрольні карти незмінні. Аркуш Тех_карти містить тільки початковий ID, назву, Архівна, вхід 1.5 і вихід 2; нова версія відсутня."
        },
        {
          "stepOrder": 2,
          "actionText": "Виконати tracked cleanup та перевірити повторним GET.",
          "expectedText": "Власні карти/ресурси/локації архівні, категорія видалена; cleanup без помилок."
        }
      ],
      "createdAt": "2026-12-12T15:04:12.105924",
      "updatedAt": "2026-12-12T15:11:42.701454"
    }
  ],
  "proposedDocumentation": "# CPMA-1257 — Excel-експорт техкарт\n\nВимога `REQ-MFG-XLSX-TECH-MAPS` належить до `REQ-MFG-001` («Техкарти»).\n\n## Критерії приймання\n\n- **AC-01.** На сторінці «Техкарти» кнопка «Експорт в Excel» завантажує XLSX.\n- **AC-02.** Експорт зі сторінки «Техкарти» містить карти, які відповідають активним фільтрам списку. Після зміни кількості виходу з 2 на 4 зі створенням нової версії попередня версія доступна у списку з фільтром архіву та в Excel без зміни фільтрів: початкові ID, назва, статус «Архівна», вхідні складові та кількість виходу 2. Нова активна версія з виходом 4 до архівного експорту не потрапляє. Вибір батьківської локації має ту саму область, що й список. За відсутності збігів файл містить заголовки. Доступ до локацій перевіряється за правами користувача.\n- **AC-03.** «Експорт даних → Технологічні карти» і «Техкарти → Експорт в Excel» використовують спільний функціонал генерації. Для однієї техкарти обидва файли містять однакові рядки.\n- **AC-04.** Аркуш `Тех_карти` містить колонки в порядку `ID`, `Назва`, `Тип`, `Статус`, `Ресурс`, `Од. виміру`, `Кількість`, `Вхід/Вихід`, `Група альтернатив`. ID і назва належать карті. Тип відображається як `Виготовлення`, `Розбір` або `Розкрій`, статус — як `Активна` або `Архівна`. Кожна складова має власний рядок із назвою ресурсу, одиницею виміру та кількістю. Напрямок — `Вхід` або `Вихід`. Назву групи заповнюють для її альтернативних ресурсів, решта клітинок цієї колонки порожні.\n\n## Автоматизовані сценарії\n\n- `TC-TM-XLSX-UI-001` (`AC-01`, `AC-02`, `AC-04`). У виробничій локації застосувати фільтри назви, продукту, сировини, категорії та хештегу. Натиснути кнопку на сторінці списку та звірити завантажені рядки.\n- `TC-TM-XLSX-API-001` (`AC-02`, `AC-04`). Звірити точні рядки для активного виготовлення з альтернативами, пошуку за сировиною, категорією та хештегом, архівного розбору, активного розкрою та фільтрів без збігів.\n- `TC-TM-XLSX-API-002` і `TC-TM-XLSX-UI-002` (`AC-02`). Порівняти список і XLSX при фільтрі батьківської локації з відомою картою в дочірній локації та контрольною картою поза ієрархією.\n- `TC-TM-XLSX-API-003` (`AC-02`). Читач із доступом до створеної виробничої локації може завантажити її карти. Запит до сторонньої локації та до глобального експорту без відповідного права повертає 403 без вкладення.\n- `TC-TM-XLSX-API-004` (`AC-02`, `AC-04`). Змінити кількість виходу з 2 на 4, повторно прочитати обидва рецепти й контрольні карти. Список з фільтром архіву та XLSX мають містити попередню версію з початковим ID та виходом 2.\n- `TC-TM-XLSX-UI-004` (`AC-01`, `AC-02`, `AC-04`). Відкрити редагування через рядок списку, змінити вихід з 2 на 4 і зберегти. Вибрати архівний статус реальними UI-діями та завантажити XLSX без зміни фільтрів. Звірити початковий ID, назву, статус і всі складові; активна версія й контрольні карти відсутні у файлі.\n- `TC-TM-XLSX-UI-003` (`AC-03`, `AC-04`). Завантажити файл з кожної сторінки. Звірити техкарту, спільну для двох експортів, і перевірити контрольні карти всіх типів та обох статусів у глобальному файлі.\n\nЕкспорт читає рецепти та формує файл. Сценарії не змінюють спільних залишків або лічильників, тому окремий конкурентний тест для цих вимог не потрібен. Усі тестові локації, ресурси й техкарти створюються з унікальною міткою та архівуються після прогону.\n",
  "proposedCriteria": [
    [
      "AC-01",
      "На сторінці «Техкарти» кнопка «Експорт в Excel» завантажує XLSX."
    ],
    [
      "AC-02",
      "Експорт зі сторінки «Техкарти» містить карти, які відповідають активним фільтрам списку. Після зміни кількості виходу з 2 на 4 зі створенням нової версії попередня версія доступна у списку з фільтром архіву та в Excel без зміни фільтрів: початкові ID, назва, статус «Архівна», вхідні складові та кількість виходу 2. Нова активна версія з виходом 4 до архівного експорту не потрапляє. Вибір батьківської локації має ту саму область, що й список. За відсутності збігів файл містить заголовки. Доступ до локацій перевіряється за правами користувача."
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
    },
    {
      "testId": "TC-TM-XLSX-UI-004",
      "featureId": "REQ-MFG-XLSX-TECH-MAPS",
      "acKey": "AC-02",
      "title": "Попередня архівна версія експортується після редагування через UI",
      "description": "src/test/java/com/erp/tests/ui/TechMapExcelExportUiTest.java#archivedPreviousVersionDownloadsAfterUiEdit\nУ рядку власної карти відкрити Редагувати, змінити вихід з 2 на 4, зберегти; вибрати архівний статус, перевірити початковий ID у списку та натиснути Експорт в Excel без зміни фільтрів.",
      "expectedResult": "Повторний GET підтверджує виходи 2 і 4, контрольні карти незмінні. Аркуш Тех_карти містить тільки початковий ID, назву, Архівна, вхід 1.5 і вихід 2; нова версія відсутня.",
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
        "TC-TM-XLSX-UI-004"
      ],
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "У рядку власної карти відкрити Редагувати, змінити вихід з 2 на 4, зберегти; вибрати архівний статус, перевірити початковий ID у списку та натиснути Експорт в Excel без зміни фільтрів.",
          "expectedText": "Повторний GET підтверджує виходи 2 і 4, контрольні карти незмінні. Аркуш Тех_карти містить тільки початковий ID, назву, Архівна, вхід 1.5 і вихід 2; нова версія відсутня."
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
