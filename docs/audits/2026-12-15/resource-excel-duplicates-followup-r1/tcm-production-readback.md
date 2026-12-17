# Verified diagnosis update

```json
{
  "endpoint": "http://tcm.local",
  "feature": {
    "id": 187,
    "featureId": "REQ-RES-EXPORT-ID",
    "title": "Експорт даних — Ресурси: ідентифікатор першою колонкою Excel",
    "description": "У Excel експорту довідника ресурсів перша колонка має заголовок «Ідентифікатор». Значення відповідає ідентифікатору ресурсу рядка. Назву явно прийнято користувачем 2026-10-28.",
    "documentation": "# Експорт даних → Ресурси: перша колонка «Ідентифікатор»\n\nREQ-RES-EXPORT-ID. Джерело вимоги: запит користувача від 2026-10-28 «Додати першу колонку ID». Наступною явною домовленістю користувач прийняв точний заголовок «Ідентифікатор» як вимогу. Стабільні REQ/AC/TC ID збережено.\n\n- **AC-01:** У Excel «Ресурси (Довідник)» перша колонка має точний заголовок `Ідентифікатор`; значення відповідає ідентифікатору ресурсу відповідного рядка.\n\n## Покриття\n\n- TC-RES-XLS-ID-API-001 → ResourceExcelExportApiTest#idIsFirstColumnAndLegacyHeadersArePreserved: A1=Ідентифікатор, точний порядок старих колонок після додавання ідентифікатора, валідна книга/аркуш/назва файлу.\n- TC-RES-XLS-ID-API-002 → ResourceExcelExportApiTest#idsMatchResourcesAndDoNotShiftMetadata: реальні ID двох власних активного/архівованого ресурсів; непорожні позитивні унікальні ID всіх рядків; точні назви, одиниця, категорія, п'ять властивостей/порожні клітинки, статус. Повторні GET обох ресурсів доводять відсутність мутацій.\n- TC-RES-XLS-ID-API-003 → ResourceExcelExportApiTest#anonymousCannotDownloadResourceIds: неавторизований запит не завантажує каталог; 401/403, без Content-Disposition. Регресія автентифікації.\n- TC-RES-XLS-ID-UI-001 → ResourceExcelExportUiTest#resourcesDownloadHasIdAsFirstColumn: ADMIN, реальні дії на /export-analytics → Ресурси (Довідник) → Експорт в Excel; перевірка GET без query/body і фактично завантаженого файлу за тими ж правилами.\n\n## Контракт і межі\n\nUI: tk-ui/src/pages/export/ExportAnalyticsPage.tsx і src/api/exportAnalytics.ts. GET /api/v1/export-analytics/export-resource, без payload/query. Backend: ExportDbController#exportResources, ExportDbFacade#createSheetResources. Право export-analytics::read. Глобальний довідник; для цієї фічі дані не прив'язані до локацій. Нових локацій не потрібно.\n\nПорядок колонок: Ідентифікатор, Назва, Одиниця виміру, Категорія, Тип дії, Тип носія, Завод, Вага, гр, Постачальник, Статус, Відповідальна служба. Останню колонку додано CPMA-1298 (2026-12-14); попередні десять позицій збережено. Для NONE служба порожня, для SZU — СЗУ. Старі колонки, архівовані записи та права — суміжна регресія реалізованого експорту.\n\nПідготовка через ADMIN: два ізольовані ресурси з маркером RES-XLS; без залишків, переміщень чи зміни спільних довідників. Shared unit/category читаються. Після класу/методу архівуються лише створені ID; cleanup підтверджується повторним GET active=false, навіть після FAIL.\n\nРизик перегонів для додавання колонки відсутній: експорт лише читає дані, не генерує номери та не змінює спільний стан. Конкурентні мутації каталогу поза scope. Не перевіряються порожній глобальний каталог, повна рольова матриця, експорт «Усе» й інші типи експорту: запит звужений до ресурсів; очищати глобальний каталог або масово створювати 500+ ресурсів недоцільно.\n\n## Діагностика дефекту 2026-12-14\n\nОчікування унікальних ID залишається чинним. [Ізольована read-only діагностика dev](audits/2026-12-14/resource-excel-duplicates-root-cause-r1/report.md) встановила: OFFSET-пагінація по 500 без ORDER BY змінює порядок при переході custom Seq Scan → generic Index Scan. На одному snapshot зі службою та без неї отримано ідентичні 471 повтор і 471 пропуск; ORDER BY id повертає всі 17 402 ID рівно один раз. Усі 34 повні порції збіглися зі збереженим проблемним Excel. Дефект існує в механізмі експорту до CPMA-1298; продуктовий fix не застосовано, попередній FAIL збережено. Повторний TestNG-прогін у межах діагностики не запускався.\n\n## Звірка нових файлів 2026-12-15\n\n[Поглиблений аналіз](audits/2026-12-15/resource-excel-duplicates-followup-r1/report.md) підтвердив той самий механізм у двох нових XLSX: ті самі 471 повторений ID, всі позиції повторів і той самий набір 471 пропущеного ID, що в контрольованому SQL-досліді 14.12. Повторені рядки повністю однакові за метаданими. Із 34 повних порцій 33 збігаються побітово за послідовністю ID; порція 6 відрізняється, тому повний збіг усіх порцій не заявляється. Перші дев'ять порцій невпорядковані, решта — за ID; чистий контрольний XLSX впорядкований за ID від початку. У свіжому Forgejo develop `874ef25b1c9163257a930993ecf9f32ff581ad02` цикл без Sort зберігся. Новий ERP/SQL/TestNG-прогін не виконувався: аналізуємо збережені докази, історичні результати не переписуємо.\n\n## Прогони\n\nПідтримуваний suite `resource-excel-export`; master `regression`; framework `framework` включає RegressionSuiteCompletenessTest. Початковий прогін за старою вимогою збережено в docs/audits/2026-10-28/resource-id-20261028-report.md. Новий прогін за прийнятим заголовком — docs/audits/2026-10-28/resource-id-accepted-20261028-report.md; історичні результати не переписуються.\n",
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
  "cases": {
    "TC-RES-XLS-ID-API-002": {
      "id": 2251,
      "testId": "TC-RES-XLS-ID-API-002",
      "title": "ID відповідають ресурсам без зміщення метаданих",
      "description": "ResourceExcelExportApiTest#idsMatchResourcesAndDoNotShiftMetadata\nСтворити активний ресурс з п’ятьма властивостями й архівований без властивостей; експортувати як ADMIN; повторити GET обох.\n\nДіагностика дублювання Excel 2026-12-14: На read-only REPEATABLE READ snapshot dev (17402 унікальні ресурси) параметризована OFFSET-пагінація по 500 без ORDER BY переходить на порції 9 з custom Seq Scan на generic Index Scan. Поточна проєкція та стара без responsible_unit: однакові 471 повтор і 471 пропущений ID; ORDER BY id: 0/0. Усі 34 повні порції та позиції повторів збіглися із проблемним XLSX. ID 6346: рядки 3822/5760. Цикл без Sort існує від commit d3f98297 (2026-04-15); CPMA-1298 тільки додає колонку. Рекомендація: PageRequest.of(pageNumber, PAGE_SIZE, Sort.by(ASC, \"id\")). Продуктовий код не змінено. Це діагностика, не новий TestNG-прогін; початковий FAIL і історичні runs збережено. Доказ: docs/audits/2026-12-14/resource-excel-duplicates-root-cause-r1/report.md.\n\n### Діагностика дублювання 15.12.2026\n\nУ двох збережених XLSX dev-прогону 15.12.2026 звірено 471 повторений ID і 471 пропущений ID проти чистого контрольного XLSX; повторені рядки ідентичні. Усі ID та позиції повторів і набір пропущених ID збігаються з контрольованим read-only REPEATABLE READ SQL-дослідом 14.12.2026. Із 34 повних порцій по 500 збігаються 33; порція 6 відрізняється. Порції 0–8 невпорядковані, з 9 — за ID. Причина: OFFSET без ORDER BY і перехід custom Seq Scan → generic Index Scan; ORDER BY id усуває повтори й пропуски в контрольованому досліді. У свіжому Forgejo develop 874ef25b1c9163257a930993ecf9f32ff581ad02 цикл без Sort досі присутній.\nДоказ: docs/audits/2026-12-15/resource-excel-duplicates-followup-r1/report.md; машинна звірка workbook-comparison.md; початковий SQL-дослід docs/audits/2026-12-14/resource-excel-duplicates-root-cause-r1/.\nЦе діагностична примітка, не нове виконання: попередні прогони та executionStatus не переписуються. Останній API-002 PASS отриманий на іншому чистому файлі, UI-001 FAIL — на проблемному; нестабільність пояснює обидва результати.",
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
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-15T13:13:53",
      "executionStatusComment": null,
      "acceptanceCriterionId": 928,
      "acId": "AC-01",
      "featureDbId": 187,
      "featureId": "REQ-RES-EXPORT-ID",
      "featureTitle": "Експорт даних — Ресурси: ідентифікатор першою колонкою Excel",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Створити активний ресурс з п’ятьма властивостями й архівований без властивостей; експортувати як ADMIN; повторити GET обох.",
          "expectedText": "Усі ID позитивні, непорожні та унікальні; два власні рядки точно відповідають реальним ID, назвам, одиницям, категоріям, властивостям/порожнім клітинкам і статусам. Обидва ресурси незмінні."
        }
      ],
      "createdAt": "2026-10-28T09:39:31.498153",
      "updatedAt": "2026-12-15T11:54:08.111674"
    },
    "TC-RES-XLS-ID-UI-001": {
      "id": 2253,
      "testId": "TC-RES-XLS-ID-UI-001",
      "title": "Реальний Excel ресурсів з UI містить Ідентифікатор першою колонкою",
      "description": "ResourceExcelExportUiTest#resourcesDownloadHasIdAsFirstColumn\nADMIN: Експорт даних → Ресурси (Довідник) → Експорт в Excel; дочекатися download, прочитати XLSX; повторний GET власних ресурсів.\n\n### Діагностика дублювання 15.12.2026\n\nУ двох збережених XLSX dev-прогону 15.12.2026 звірено 471 повторений ID і 471 пропущений ID проти чистого контрольного XLSX; повторені рядки ідентичні. Усі ID та позиції повторів і набір пропущених ID збігаються з контрольованим read-only REPEATABLE READ SQL-дослідом 14.12.2026. Із 34 повних порцій по 500 збігаються 33; порція 6 відрізняється. Порції 0–8 невпорядковані, з 9 — за ID. Причина: OFFSET без ORDER BY і перехід custom Seq Scan → generic Index Scan; ORDER BY id усуває повтори й пропуски в контрольованому досліді. У свіжому Forgejo develop 874ef25b1c9163257a930993ecf9f32ff581ad02 цикл без Sort досі присутній.\nДоказ: docs/audits/2026-12-15/resource-excel-duplicates-followup-r1/report.md; машинна звірка workbook-comparison.md; початковий SQL-дослід docs/audits/2026-12-14/resource-excel-duplicates-root-cause-r1/.\nЦе діагностична примітка, не нове виконання: попередні прогони та executionStatus не переписуються. Останній API-002 PASS отриманий на іншому чистому файлі, UI-001 FAIL — на проблемному; нестабільність пояснює обидва результати.",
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
      "executionStatus": "FAIL",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-15T13:14:10",
      "executionStatusComment": null,
      "acceptanceCriterionId": 928,
      "acId": "AC-01",
      "featureDbId": 187,
      "featureId": "REQ-RES-EXPORT-ID",
      "featureTitle": "Експорт даних — Ресурси: ідентифікатор першою колонкою Excel",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "ADMIN: Експорт даних → Ресурси (Довідник) → Експорт в Excel; дочекатися download, прочитати XLSX; повторний GET власних ресурсів.",
          "expectedText": "GET без query/body, HTTP 200, XLSX; A1=Ідентифікатор, старі колонки зсунуті вправо без втрат; точні ID/метадані активного й архівованого ресурсів, унікальні непорожні ID; ресурси незмінні."
        }
      ],
      "createdAt": "2026-10-28T09:39:35.939005",
      "updatedAt": "2026-12-15T11:54:08.309971"
    }
  },
  "readbackVerified": true,
  "newRunCreated": false
}
```
