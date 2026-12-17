# Verified production TCM run

```json
{
  "endpoint": "http://tcm.local",
  "imported": {
    "runId": 579,
    "matched": 8,
    "created": 8,
    "updated": 0,
    "skippedManual": 0,
    "skippedOutOfScope": 0,
    "unmatched": [],
    "outOfScope": []
  },
  "run": {
    "id": 579,
    "name": "AUTO tech-map-grouped-archive-dev-20261214-01",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 105,
    "testPlanName": "AUTO TP REQ-MFG-XLSX-TECH-MAPS",
    "startedAt": "2026-12-14T08:56:52.404505",
    "completedAt": "2026-12-14T08:56:52.768894",
    "createdAt": "2026-12-14T08:56:52.404666",
    "items": [
      {
        "id": 21663,
        "testId": "TC-TM-XLSX-API-001",
        "title": "Точні рядки експорту за фільтрами та порожній результат",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-TM-XLSX-API-001",
        "executedAt": "2026-12-14T10:54:15"
      },
      {
        "id": 21664,
        "testId": "TC-TM-XLSX-API-002",
        "title": "Батьківська локація експортує карти нащадка зі списку",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-TM-XLSX-API-002",
        "executedAt": "2026-12-14T10:54:22"
      },
      {
        "id": 21665,
        "testId": "TC-TM-XLSX-API-003",
        "title": "Читач експортує лише доступну йому локацію",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-TM-XLSX-API-003",
        "executedAt": "2026-12-14T10:54:23"
      },
      {
        "id": 21666,
        "testId": "TC-TM-XLSX-API-004",
        "title": "Архівна група експортує лише актуальну версію без історичних дублів",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-TM-XLSX-API-004",
        "executedAt": "2026-12-14T10:54:34"
      },
      {
        "id": 21667,
        "testId": "TC-TM-XLSX-UI-001",
        "title": "Кнопка Техкарт завантажує Excel з активними UI-фільтрами",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-TM-XLSX-UI-001",
        "executedAt": "2026-12-14T10:55:33"
      },
      {
        "id": 21668,
        "testId": "TC-TM-XLSX-UI-002",
        "title": "Експорт у батьківському workspace містить видиму дочірню карту",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-TM-XLSX-UI-002",
        "executedAt": "2026-12-14T10:55:26"
      },
      {
        "id": 21669,
        "testId": "TC-TM-XLSX-UI-003",
        "title": "Техкарти й Експорт даних використовують однаковий формат і рядки",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-TM-XLSX-UI-003",
        "executedAt": "2026-12-14T10:55:11"
      },
      {
        "id": 21670,
        "testId": "TC-TM-XLSX-UI-004",
        "title": "UI та Excel показують одну архівну групу з актуальною версією",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-TM-XLSX-UI-004",
        "executedAt": "2026-12-14T10:55:42"
      }
    ]
  },
  "cases": [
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
      "executionStatusAt": "2026-12-14T10:54:15",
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
      "updatedAt": "2026-12-14T08:56:52.483045"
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
      "executionStatusAt": "2026-12-14T10:54:22",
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
      "updatedAt": "2026-12-14T08:56:52.525617"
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
      "executionStatusAt": "2026-12-14T10:54:23",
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
      "updatedAt": "2026-12-14T08:56:52.569432"
    },
    {
      "id": 2649,
      "testId": "TC-TM-XLSX-API-004",
      "title": "Архівна група експортує лише актуальну версію без історичних дублів",
      "description": "src/test/java/com/erp/tests/functional/tech_map/TechMapExcelExportApiTest.java#exportsOnlyLatestVersionOfArchivedGroup\nСтворити карту input=1.5/output=2, змінити вихід на 4. Звірити активний список/Excel та порожній архів; архівувати актуальну версію й повторити відбір та експорт обох статусів.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN. TechMapExcelFixture створює динамічні parent/work/outside-parent/outside, власні ресурси, категорію і карти з унікальним marker.",
      "testData": "input=1.5, output=2; альтернативи 0.25/0.75; cutting outputs=2/3. Cleanup архівує лише власні ID і перевіряє GET; видаляє власну категорію, деактивує читача.",
      "expectedResult": "До архівації групи немає в архіві. Після архівації там рівно один рядок актуального ID, Excel містить його статус Архівна, вхід 1.5 і вихід 4; активний відбір порожній. Історія містить обидві версії з рецептами 2 і 4; контрольні карти незмінні.",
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
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-14T10:54:34",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1122,
      "acId": "AC-02",
      "featureDbId": 211,
      "featureId": "REQ-MFG-XLSX-TECH-MAPS",
      "featureTitle": "CPMA-1257 — Техкарти: експорт в Excel",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Створити карту input=1.5/output=2, змінити вихід на 4. Звірити активний список/Excel та порожній архів; архівувати актуальну версію й повторити відбір та експорт обох статусів.",
          "expectedText": "До архівації групи немає в архіві. Після архівації там рівно один рядок актуального ID, Excel містить його статус Архівна, вхід 1.5 і вихід 4; активний відбір порожній. Історія містить обидві версії з рецептами 2 і 4; контрольні карти незмінні."
        },
        {
          "stepOrder": 2,
          "actionText": "Виконати tracked cleanup та перевірити повторним GET.",
          "expectedText": "Власні карти/ресурси/локації архівні, категорія видалена; cleanup без помилок."
        }
      ],
      "createdAt": "2026-12-04T12:30:45.615933",
      "updatedAt": "2026-12-14T08:56:52.610512"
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
      "executionStatusAt": "2026-12-14T10:55:11",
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
      "updatedAt": "2026-12-14T08:56:52.732928"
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
      "executionStatusAt": "2026-12-14T10:55:26",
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
      "updatedAt": "2026-12-14T08:56:52.693385"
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
      "executionStatusAt": "2026-12-14T10:55:33",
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
      "updatedAt": "2026-12-14T08:56:52.654225"
    },
    {
      "id": 2764,
      "testId": "TC-TM-XLSX-UI-004",
      "title": "UI та Excel показують одну архівну групу з актуальною версією",
      "description": "src/test/java/com/erp/tests/ui/TechMapExcelExportUiTest.java#archivedGroupDownloadsOnlyLatestVersionAfterUiEdit\nУ рядку власної карти відкрити Редагувати, змінити вихід з 2 на 4, зберегти; звірити активний список/Excel та порожній архів. Через меню рядка архівувати актуальну версію, вибрати архівний статус і завантажити Excel без зміни фільтрів.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN. TechMapExcelFixture створює динамічні parent/work/outside-parent/outside, власні ресурси, категорію і карти з унікальним marker.",
      "testData": "input=1.5, output=2; альтернативи 0.25/0.75; cutting outputs=2/3. Cleanup архівує лише власні ID і перевіряє GET; видаляє власну категорію, деактивує читача.",
      "expectedResult": "Поки актуальна версія активна, групи немає в архівному списку/Excel. Після архівації один рядок актуального ID, аркуш Тех_карти містить його назву, Архівна, вхід 1.5 і вихід 4 без історичного ID. Рецепти збережені, контрольні карти незмінні.",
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
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-14T10:55:42",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1122,
      "acId": "AC-02",
      "featureDbId": 211,
      "featureId": "REQ-MFG-XLSX-TECH-MAPS",
      "featureTitle": "CPMA-1257 — Техкарти: експорт в Excel",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "У рядку власної карти відкрити Редагувати, змінити вихід з 2 на 4, зберегти; звірити активний список/Excel та порожній архів. Через меню рядка архівувати актуальну версію, вибрати архівний статус і завантажити Excel без зміни фільтрів.",
          "expectedText": "Поки актуальна версія активна, групи немає в архівному списку/Excel. Після архівації один рядок актуального ID, аркуш Тех_карти містить його назву, Архівна, вхід 1.5 і вихід 4 без історичного ID. Рецепти збережені, контрольні карти незмінні."
        },
        {
          "stepOrder": 2,
          "actionText": "Виконати tracked cleanup та перевірити повторним GET.",
          "expectedText": "Власні карти/ресурси/локації архівні, категорія видалена; cleanup без помилок."
        }
      ],
      "createdAt": "2026-12-12T15:04:12.105924",
      "updatedAt": "2026-12-14T08:56:52.776101"
    }
  ],
  "readbackVerified": true
}
```
