# Stage resource export definitions

```json
{
  "endpoint": "http://localhost:18100",
  "previousFeature": null,
  "previousCases": [
    null,
    null,
    null,
    null
  ],
  "report": {
    "baseUrl": "http://localhost:18100",
    "feature": {
      "created": true,
      "updated": false
    },
    "acceptanceCriteria": {
      "created": [
        "AC-01"
      ],
      "updated": []
    },
    "testCases": {
      "created": [
        "TC-RES-XLS-ID-API-001",
        "TC-RES-XLS-ID-API-002",
        "TC-RES-XLS-ID-API-003",
        "TC-RES-XLS-ID-UI-001"
      ],
      "updated": []
    },
    "verification": {
      "featureId": "REQ-RES-EXPORT-ID",
      "parentFeatureId": null,
      "status": "ACTIVE",
      "documentationLength": 3075,
      "documentationSha256": "2e91bd049c552563d1e0dcdc2b4d27ed9843003624c7b56a6208b98ebc1f8b55",
      "sourceDocumentationSha256": "2e91bd049c552563d1e0dcdc2b4d27ed9843003624c7b56a6208b98ebc1f8b55",
      "requiredAcPresent": true,
      "managedAcCount": 1,
      "managedCaseCount": 4,
      "automatedCaseCount": 4,
      "manualCaseCount": 0,
      "allCasesPresent": true,
      "documentationMatchesSource": true,
      "testCases": {
        "TC-RES-XLS-ID-API-001": {
          "featureId": "REQ-RES-EXPORT-ID",
          "acId": "AC-01",
          "status": "ACTIVE",
          "apiAutomationIds": [
            "TC-RES-XLS-ID-API-001"
          ],
          "uiAutomationIds": [],
          "stepCount": 1
        },
        "TC-RES-XLS-ID-API-002": {
          "featureId": "REQ-RES-EXPORT-ID",
          "acId": "AC-01",
          "status": "ACTIVE",
          "apiAutomationIds": [
            "TC-RES-XLS-ID-API-002"
          ],
          "uiAutomationIds": [],
          "stepCount": 1
        },
        "TC-RES-XLS-ID-API-003": {
          "featureId": "REQ-RES-EXPORT-ID",
          "acId": "AC-01",
          "status": "ACTIVE",
          "apiAutomationIds": [
            "TC-RES-XLS-ID-API-003"
          ],
          "uiAutomationIds": [],
          "stepCount": 1
        },
        "TC-RES-XLS-ID-UI-001": {
          "featureId": "REQ-RES-EXPORT-ID",
          "acId": "AC-01",
          "status": "ACTIVE",
          "apiAutomationIds": [],
          "uiAutomationIds": [
            "TC-RES-XLS-ID-UI-001"
          ],
          "stepCount": 1
        }
      }
    }
  },
  "feature": {
    "id": 152,
    "featureId": "REQ-RES-EXPORT-ID",
    "title": "Експорт даних — Ресурси: ідентифікатор першою колонкою Excel",
    "description": "У Excel експорту довідника ресурсів перша колонка має заголовок «Ідентифікатор». Значення відповідає ідентифікатору ресурсу рядка. Назву явно прийнято користувачем 2026-10-28.",
    "documentation": "# Експорт даних → Ресурси: перша колонка «Ідентифікатор»\n\nREQ-RES-EXPORT-ID. Джерело вимоги: запит користувача від 2026-10-28 «Додати першу колонку ID». Наступною явною домовленістю користувач прийняв точний заголовок «Ідентифікатор» як вимогу. Стабільні REQ/AC/TC ID збережено.\n\n- **AC-01:** У Excel «Ресурси (Довідник)» перша колонка має точний заголовок `Ідентифікатор`; значення відповідає ідентифікатору ресурсу відповідного рядка.\n\n## Покриття\n\n- TC-RES-XLS-ID-API-001 → ResourceExcelExportApiTest#idIsFirstColumnAndLegacyHeadersArePreserved: A1=Ідентифікатор, точний порядок старих колонок після додавання ідентифікатора, валідна книга/аркуш/назва файлу.\n- TC-RES-XLS-ID-API-002 → ResourceExcelExportApiTest#idsMatchResourcesAndDoNotShiftMetadata: реальні ID двох власних активного/архівованого ресурсів; непорожні позитивні унікальні ID всіх рядків; точні назви, одиниця, категорія, п'ять властивостей/порожні клітинки, статус. Повторні GET обох ресурсів доводять відсутність мутацій.\n- TC-RES-XLS-ID-API-003 → ResourceExcelExportApiTest#anonymousCannotDownloadResourceIds: неавторизований запит не завантажує каталог; 401/403, без Content-Disposition. Регресія автентифікації.\n- TC-RES-XLS-ID-UI-001 → ResourceExcelExportUiTest#resourcesDownloadHasIdAsFirstColumn: ADMIN, реальні дії на /export-analytics → Ресурси (Довідник) → Експорт в Excel; перевірка GET без query/body і фактично завантаженого файлу за тими ж правилами.\n\n## Контракт і межі\n\nUI: tk-ui/src/pages/export/ExportAnalyticsPage.tsx і src/api/exportAnalytics.ts. GET /api/v1/export-analytics/export-resource, без payload/query. Backend: ExportDbController#exportResources, ExportDbFacade#createSheetResources. Право export-analytics::read. Глобальний довідник; для цієї фічі дані не прив'язані до локацій. Нових локацій не потрібно.\n\nПорядок колонок: Ідентифікатор, Назва, Одиниця виміру, Категорія, Тип дії, Тип носія, Завод, Вага, гр, Постачальник, Статус. Старі колонки, архівовані записи та права — суміжна регресія реалізованого експорту, а не нові бізнес-вимоги.\n\nПідготовка через ADMIN: два ізольовані ресурси з маркером RES-XLS; без залишків, переміщень чи зміни спільних довідників. Shared unit/category читаються. Після класу/методу архівуються лише створені ID; cleanup підтверджується повторним GET active=false, навіть після FAIL.\n\nРизик перегонів для додавання колонки відсутній: експорт лише читає дані, не генерує номери та не змінює спільний стан. Конкурентні мутації каталогу поза scope. Не перевіряються порожній глобальний каталог, повна рольова матриця, експорт «Усе» й інші типи експорту: запит звужений до ресурсів; очищати глобальний каталог або масово створювати 500+ ресурсів недоцільно.\n\n## Прогони\n\nПідтримуваний suite `resource-excel-export`; master `regression`; framework `framework` включає RegressionSuiteCompletenessTest. Початковий прогін за старою вимогою збережено в docs/audits/2026-10-28/resource-id-20261028-report.md. Новий прогін за прийнятим заголовком — docs/audits/2026-10-28/resource-id-accepted-20261028-report.md; історичні результати не переписуються.\n",
    "module": "RES",
    "priority": "HIGH",
    "status": "ACTIVE",
    "treeDepth": 0,
    "parentFeatureId": null,
    "acceptanceCriteria": [
      {
        "id": 724,
        "acId": "AC-01",
        "text": "У Excel «Ресурси (Довідник)» перша колонка має точний заголовок «Ідентифікатор»; значення відповідає ідентифікатору ресурсу відповідного рядка.",
        "featureDbId": 152,
        "featureId": "REQ-RES-EXPORT-ID",
        "featureTitle": "Експорт даних — Ресурси: ідентифікатор першою колонкою Excel",
        "testIds": [
          "TC-RES-XLS-ID-API-001",
          "TC-RES-XLS-ID-API-002",
          "TC-RES-XLS-ID-API-003",
          "TC-RES-XLS-ID-UI-001"
        ]
      }
    ]
  },
  "cases": [
    {
      "id": 1684,
      "testId": "TC-RES-XLS-ID-API-001",
      "title": "Ідентифікатор — перша колонка, старі заголовки збережено",
      "description": "ResourceExcelExportApiTest#idIsFirstColumnAndLegacyHeadersArePreserved\nВикликати GET /api/v1/export-analytics/export-resource без query/body як ADMIN.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN; існуючі unit/category читаються. ResourceExportFixture створює лише два власні ресурси; локації/залишки не потрібні.",
      "testData": "Унікальні RES-XLS-ACT/ARCH; cleanup завжди архівує лише власні ID та перевіряє GET active=false.",
      "expectedResult": "HTTP 200, XLSX, аркуш Словник ресурсів; заголовки Ідентифікатор, Назва, Одиниця виміру, Категорія, Тип дії, Тип носія, Завод, Вага, гр, Постачальник, Статус.",
      "tags": "resources,excel,id,automated,dev",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-RES-XLS-ID-API-001"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "NOT_RUN",
      "executionStatusSource": "AUTO",
      "executionStatusAt": null,
      "executionStatusComment": null,
      "acceptanceCriterionId": 724,
      "acId": "AC-01",
      "featureDbId": 152,
      "featureId": "REQ-RES-EXPORT-ID",
      "featureTitle": "Експорт даних — Ресурси: ідентифікатор першою колонкою Excel",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Викликати GET /api/v1/export-analytics/export-resource без query/body як ADMIN.",
          "expectedText": "HTTP 200, XLSX, аркуш Словник ресурсів; заголовки Ідентифікатор, Назва, Одиниця виміру, Категорія, Тип дії, Тип носія, Завод, Вага, гр, Постачальник, Статус."
        }
      ],
      "createdAt": "2026-12-11T13:07:28.134677",
      "updatedAt": "2026-12-11T13:07:28.17142"
    },
    {
      "id": 1685,
      "testId": "TC-RES-XLS-ID-API-002",
      "title": "ID відповідають ресурсам без зміщення метаданих",
      "description": "ResourceExcelExportApiTest#idsMatchResourcesAndDoNotShiftMetadata\nСтворити активний ресурс з п’ятьма властивостями й архівований без властивостей; експортувати як ADMIN; повторити GET обох.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN; існуючі unit/category читаються. ResourceExportFixture створює лише два власні ресурси; локації/залишки не потрібні.",
      "testData": "Унікальні RES-XLS-ACT/ARCH; cleanup завжди архівує лише власні ID та перевіряє GET active=false.",
      "expectedResult": "Усі ID позитивні, непорожні та унікальні; два власні рядки точно відповідають реальним ID, назвам, одиницям, категоріям, властивостям/порожнім клітинкам і статусам. Обидва ресурси незмінні.",
      "tags": "resources,excel,id,automated,dev",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-RES-XLS-ID-API-002"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "NOT_RUN",
      "executionStatusSource": "AUTO",
      "executionStatusAt": null,
      "executionStatusComment": null,
      "acceptanceCriterionId": 724,
      "acId": "AC-01",
      "featureDbId": 152,
      "featureId": "REQ-RES-EXPORT-ID",
      "featureTitle": "Експорт даних — Ресурси: ідентифікатор першою колонкою Excel",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Створити активний ресурс з п’ятьма властивостями й архівований без властивостей; експортувати як ADMIN; повторити GET обох.",
          "expectedText": "Усі ID позитивні, непорожні та унікальні; два власні рядки точно відповідають реальним ID, назвам, одиницям, категоріям, властивостям/порожнім клітинкам і статусам. Обидва ресурси незмінні."
        }
      ],
      "createdAt": "2026-12-11T13:07:32.343785",
      "updatedAt": "2026-12-11T13:07:32.364626"
    },
    {
      "id": 1686,
      "testId": "TC-RES-XLS-ID-API-003",
      "title": "Неавторизований користувач не завантажує ID",
      "description": "ResourceExcelExportApiTest#anonymousCannotDownloadResourceIds\nGET /api/v1/export-analytics/export-resource без автентифікації; повторний GET власних ресурсів як ADMIN.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN; існуючі unit/category читаються. ResourceExportFixture створює лише два власні ресурси; локації/залишки не потрібні.",
      "testData": "Унікальні RES-XLS-ACT/ARCH; cleanup завжди архівує лише власні ID та перевіряє GET active=false.",
      "expectedResult": "HTTP 401/403, без Content-Disposition; контрольні ресурси незмінні.",
      "tags": "resources,excel,id,automated,dev",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-RES-XLS-ID-API-003"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "NOT_RUN",
      "executionStatusSource": "AUTO",
      "executionStatusAt": null,
      "executionStatusComment": null,
      "acceptanceCriterionId": 724,
      "acId": "AC-01",
      "featureDbId": 152,
      "featureId": "REQ-RES-EXPORT-ID",
      "featureTitle": "Експорт даних — Ресурси: ідентифікатор першою колонкою Excel",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "GET /api/v1/export-analytics/export-resource без автентифікації; повторний GET власних ресурсів як ADMIN.",
          "expectedText": "HTTP 401/403, без Content-Disposition; контрольні ресурси незмінні."
        }
      ],
      "createdAt": "2026-12-11T13:07:36.517969",
      "updatedAt": "2026-12-11T13:07:36.548005"
    },
    {
      "id": 1687,
      "testId": "TC-RES-XLS-ID-UI-001",
      "title": "Реальний Excel ресурсів з UI містить Ідентифікатор першою колонкою",
      "description": "ResourceExcelExportUiTest#resourcesDownloadHasIdAsFirstColumn\nADMIN: Експорт даних → Ресурси (Довідник) → Експорт в Excel; дочекатися download, прочитати XLSX; повторний GET власних ресурсів.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN; існуючі unit/category читаються. ResourceExportFixture створює лише два власні ресурси; локації/залишки не потрібні.",
      "testData": "Унікальні RES-XLS-ACT/ARCH; cleanup завжди архівує лише власні ID та перевіряє GET active=false.",
      "expectedResult": "GET без query/body, HTTP 200, XLSX; A1=Ідентифікатор, старі колонки зсунуті вправо без втрат; точні ID/метадані активного й архівованого ресурсів, унікальні непорожні ID; ресурси незмінні.",
      "tags": "resources,excel,id,automated,dev",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-RES-XLS-ID-UI-001"
      ],
      "parameterized": false,
      "executionStatus": "NOT_RUN",
      "executionStatusSource": "AUTO",
      "executionStatusAt": null,
      "executionStatusComment": null,
      "acceptanceCriterionId": 724,
      "acId": "AC-01",
      "featureDbId": 152,
      "featureId": "REQ-RES-EXPORT-ID",
      "featureTitle": "Експорт даних — Ресурси: ідентифікатор першою колонкою Excel",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "ADMIN: Експорт даних → Ресурси (Довідник) → Експорт в Excel; дочекатися download, прочитати XLSX; повторний GET власних ресурсів.",
          "expectedText": "GET без query/body, HTTP 200, XLSX; A1=Ідентифікатор, старі колонки зсунуті вправо без втрат; точні ID/метадані активного й архівованого ресурсів, унікальні непорожні ID; ресурси незмінні."
        }
      ],
      "createdAt": "2026-12-11T13:07:40.743525",
      "updatedAt": "2026-12-11T13:07:40.766743"
    }
  ],
  "readbackVerified": true
}
```
