# Adjacent export contract readback

```json
{
  "feature": {
    "id": 187,
    "featureId": "REQ-RES-EXPORT-ID",
    "title": "Експорт даних — Ресурси: ідентифікатор першою колонкою Excel",
    "description": "У Excel експорту довідника ресурсів перша колонка має заголовок «Ідентифікатор». Значення відповідає ідентифікатору ресурсу рядка. Назву явно прийнято користувачем 2026-10-28.",
    "documentation": "# Експорт даних → Ресурси: перша колонка «Ідентифікатор»\n\nREQ-RES-EXPORT-ID. Джерело вимоги: запит користувача від 2026-10-28 «Додати першу колонку ID». Наступною явною домовленістю користувач прийняв точний заголовок «Ідентифікатор» як вимогу. Стабільні REQ/AC/TC ID збережено.\n\n- **AC-01:** У Excel «Ресурси (Довідник)» перша колонка має точний заголовок `Ідентифікатор`; значення відповідає ідентифікатору ресурсу відповідного рядка.\n\n## Покриття\n\n- TC-RES-XLS-ID-API-001 → ResourceExcelExportApiTest#idIsFirstColumnAndLegacyHeadersArePreserved: A1=Ідентифікатор, точний порядок старих колонок після додавання ідентифікатора, валідна книга/аркуш/назва файлу.\n- TC-RES-XLS-ID-API-002 → ResourceExcelExportApiTest#idsMatchResourcesAndDoNotShiftMetadata: реальні ID двох власних активного/архівованого ресурсів; непорожні позитивні унікальні ID всіх рядків; точні назви, одиниця, категорія, п'ять властивостей/порожні клітинки, статус. Повторні GET обох ресурсів доводять відсутність мутацій.\n- TC-RES-XLS-ID-API-003 → ResourceExcelExportApiTest#anonymousCannotDownloadResourceIds: неавторизований запит не завантажує каталог; 401/403, без Content-Disposition. Регресія автентифікації.\n- TC-RES-XLS-ID-UI-001 → ResourceExcelExportUiTest#resourcesDownloadHasIdAsFirstColumn: ADMIN, реальні дії на /export-analytics → Ресурси (Довідник) → Експорт в Excel; перевірка GET без query/body і фактично завантаженого файлу за тими ж правилами.\n\n## Контракт і межі\n\nUI: tk-ui/src/pages/export/ExportAnalyticsPage.tsx і src/api/exportAnalytics.ts. GET /api/v1/export-analytics/export-resource, без payload/query. Backend: ExportDbController#exportResources, ExportDbFacade#createSheetResources. Право export-analytics::read. Глобальний довідник; для цієї фічі дані не прив'язані до локацій. Нових локацій не потрібно.\n\nПорядок колонок: Ідентифікатор, Назва, Одиниця виміру, Категорія, Тип дії, Тип носія, Завод, Вага, гр, Постачальник, Статус, Відповідальна служба. Останню колонку додано CPMA-1298 (2026-12-14); попередні десять позицій збережено. Для NONE служба порожня, для SZU — СЗУ. Старі колонки, архівовані записи та права — суміжна регресія реалізованого експорту.\n\nПідготовка через ADMIN: два ізольовані ресурси з маркером RES-XLS; без залишків, переміщень чи зміни спільних довідників. Shared unit/category читаються. Після класу/методу архівуються лише створені ID; cleanup підтверджується повторним GET active=false, навіть після FAIL.\n\nРизик перегонів для додавання колонки відсутній: експорт лише читає дані, не генерує номери та не змінює спільний стан. Конкурентні мутації каталогу поза scope. Не перевіряються порожній глобальний каталог, повна рольова матриця, експорт «Усе» й інші типи експорту: запит звужений до ресурсів; очищати глобальний каталог або масово створювати 500+ ресурсів недоцільно.\n\n## Прогони\n\nПідтримуваний suite `resource-excel-export`; master `regression`; framework `framework` включає RegressionSuiteCompletenessTest. Початковий прогін за старою вимогою збережено в docs/audits/2026-10-28/resource-id-20261028-report.md. Новий прогін за прийнятим заголовком — docs/audits/2026-10-28/resource-id-accepted-20261028-report.md; історичні результати не переписуються.\n",
    "module": "RES",
    "priority": "HIGH",
    "status": "ACTIVE",
    "treeDepth": 0,
    "parentFeatureId": null,
    "acceptanceCriteria": [
      {
        "id": 928,
        "acId": "AC-01",
        "text": "У Excel «Ресурси (Довідник)» перша колонка має точний заголовок «Ідентифікатор»; значення відповідає ідентифікатору ресурсу відповідного рядка.",
        "featureDbId": 187,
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
  "case": {
    "id": 2250,
    "testId": "TC-RES-XLS-ID-API-001",
    "title": "Ідентифікатор — перша колонка, старі заголовки збережено",
    "description": "ResourceExcelExportApiTest#idIsFirstColumnAndLegacyHeadersArePreserved\nВикликати GET /api/v1/export-analytics/export-resource без query/body як ADMIN.",
    "priority": "HIGH",
    "severity": "MAJOR",
    "status": "ACTIVE",
    "testType": "FUNCTIONAL",
    "preconditions": "ERP dev; ADMIN; існуючі unit/category читаються. ResourceExportFixture створює лише два власні ресурси; локації/залишки не потрібні.",
    "testData": "Унікальні RES-XLS-ACT/ARCH; cleanup завжди архівує лише власні ID та перевіряє GET active=false.",
    "expectedResult": "HTTP 200, XLSX, аркуш Словник ресурсів; десять старих колонок збережено: Ідентифікатор, Назва, Одиниця виміру, Категорія, Тип дії, Тип носія, Завод, Вага, гр, Постачальник, Статус. CPMA-1298 додає одинадцяту Відповідальна служба без зміщення попередніх.",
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
    "executionStatus": "PASS",
    "executionStatusSource": "AUTO",
    "executionStatusAt": "2026-12-14T13:28:02",
    "executionStatusComment": null,
    "acceptanceCriterionId": 928,
    "acId": "AC-01",
    "featureDbId": 187,
    "featureId": "REQ-RES-EXPORT-ID",
    "featureTitle": "Експорт даних — Ресурси: ідентифікатор першою колонкою Excel",
    "steps": [
      {
        "stepOrder": 1,
        "actionText": "Викликати GET /api/v1/export-analytics/export-resource без query/body як ADMIN.",
        "expectedText": "HTTP 200, XLSX, аркуш Словник ресурсів; десять старих колонок збережено: Ідентифікатор, Назва, Одиниця виміру, Категорія, Тип дії, Тип носія, Завод, Вага, гр, Постачальник, Статус. CPMA-1298 додає одинадцяту Відповідальна служба без зміщення попередніх."
      }
    ],
    "createdAt": "2026-10-28T09:39:29.420356",
    "updatedAt": "2026-12-14T11:31:59.891132"
  },
  "readbackVerified": true
}
```
