# Verified production TCM run 577

```json
{
  "endpoint": "http://tcm.local",
  "imported": {
    "runId": 577,
    "matched": 8,
    "created": 8,
    "updated": 0,
    "skippedManual": 0,
    "skippedOutOfScope": 0,
    "unmatched": [],
    "outOfScope": []
  },
  "run": {
    "id": 577,
    "name": "AUTO tech-map-archive-dev-01; cleanup configuration failures=2; recovery verified; see audit",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 105,
    "testPlanName": "AUTO TP REQ-MFG-XLSX-TECH-MAPS",
    "startedAt": "2026-12-12T15:08:21.082062",
    "completedAt": "2026-12-12T15:08:21.471003",
    "createdAt": "2026-12-12T15:08:21.082208",
    "items": [
      {
        "id": 21647,
        "testId": "TC-TM-XLSX-API-001",
        "title": "Точні рядки експорту за фільтрами та порожній результат",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-TM-XLSX-API-001",
        "executedAt": "2026-12-12T16:53:23"
      },
      {
        "id": 21648,
        "testId": "TC-TM-XLSX-API-002",
        "title": "Батьківська локація експортує карти нащадка зі списку",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-TM-XLSX-API-002",
        "executedAt": "2026-12-12T16:53:32"
      },
      {
        "id": 21649,
        "testId": "TC-TM-XLSX-API-003",
        "title": "Читач експортує лише доступну йому локацію",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-TM-XLSX-API-003",
        "executedAt": "2026-12-12T16:53:32"
      },
      {
        "id": 21650,
        "testId": "TC-TM-XLSX-API-004",
        "title": "Архівна попередня версія зі списку присутня в Excel",
        "status": "FAIL",
        "actualResult": "Expecting actual:\n  []\nto contain exactly (and in same order):\n  [6084L]\nbut could not find the following elements:\n  [6084L]\nInitial cleanup configuration FAIL: historical ID was incorrectly asserted visible in archived list. Other cleanup actions finished; explicit recovery verified. Evidence: docs/audits/2026-12-12/tech-map-archive-xlsx-dev-01/initial-cleanup-recheck.md",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-TM-XLSX-API-004",
        "executedAt": "2026-12-12T16:53:43"
      },
      {
        "id": 21651,
        "testId": "TC-TM-XLSX-UI-001",
        "title": "Кнопка Техкарт завантажує Excel з активними UI-фільтрами",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-TM-XLSX-UI-001",
        "executedAt": "2026-12-12T16:54:34"
      },
      {
        "id": 21652,
        "testId": "TC-TM-XLSX-UI-002",
        "title": "Експорт у батьківському workspace містить видиму дочірню карту",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-TM-XLSX-UI-002",
        "executedAt": "2026-12-12T16:54:27"
      },
      {
        "id": 21653,
        "testId": "TC-TM-XLSX-UI-003",
        "title": "Техкарти й Експорт даних використовують однаковий формат і рядки",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-TM-XLSX-UI-003",
        "executedAt": "2026-12-12T16:54:12"
      },
      {
        "id": 21654,
        "testId": "TC-TM-XLSX-UI-004",
        "title": "Попередня архівна версія експортується після редагування через UI",
        "status": "FAIL",
        "actualResult": "Locator expected to be visible\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for locator(\"internal:attr=[data-testid=\\\"technological-map-row-6091\\\"]\")\nInitial cleanup configuration FAIL: historical ID was incorrectly asserted visible in archived list. Other cleanup actions finished; explicit recovery verified. Evidence: docs/audits/2026-12-12/tech-map-archive-xlsx-dev-01/initial-cleanup-recheck.md",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-TM-XLSX-UI-004",
        "executedAt": "2026-12-12T16:54:44"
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
      "executionStatusAt": "2026-12-12T16:53:23",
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
      "updatedAt": "2026-12-12T15:08:21.169629"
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
      "executionStatusAt": "2026-12-12T16:53:32",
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
      "updatedAt": "2026-12-12T15:08:21.212052"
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
      "executionStatusAt": "2026-12-12T16:53:32",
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
      "updatedAt": "2026-12-12T15:08:21.257309"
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
      "executionStatusAt": "2026-12-12T16:53:43",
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
      "updatedAt": "2026-12-12T15:08:21.30521"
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
      "executionStatusAt": "2026-12-12T16:54:12",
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
      "updatedAt": "2026-12-12T15:08:21.431855"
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
      "executionStatusAt": "2026-12-12T16:54:27",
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
      "updatedAt": "2026-12-12T15:08:21.392145"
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
      "executionStatusAt": "2026-12-12T16:54:34",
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
      "updatedAt": "2026-12-12T15:08:21.354031"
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
      "executionStatusAt": "2026-12-12T16:54:44",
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
      "updatedAt": "2026-12-12T15:08:21.477881"
    }
  ],
  "readbackVerified": true
}
```
