# Verified isolated evidence documentation

```json
{
  "endpoint": "http://tcm.local",
  "feature": {
    "id": 187,
    "featureId": "REQ-RES-EXPORT-ID",
    "title": "Експорт даних — Ресурси: ідентифікатор першою колонкою Excel",
    "description": "У Excel експорту довідника ресурсів перша колонка має заголовок «Ідентифікатор». Значення відповідає ідентифікатору ресурсу рядка. Назву явно прийнято користувачем 2026-10-28.",
    "documentation": "# Експорт даних → Ресурси: перша колонка «Ідентифікатор»\n\nREQ-RES-EXPORT-ID. Джерело вимоги: запит користувача від 2026-10-28 «Додати першу колонку ID». Наступною явною домовленістю користувач прийняв точний заголовок «Ідентифікатор» як вимогу. Стабільні REQ/AC/TC ID збережено.\n\n- **AC-01:** У Excel «Ресурси (Довідник)» перша колонка має точний заголовок `Ідентифікатор`; значення відповідає ідентифікатору ресурсу відповідного рядка.\n- **AC-02 (CPMA-6646):** Повний набір ID Excel відповідає контрольній вибірці БД: кожен ресурс рівно один раз, без повторів, пропусків або зайвих ID. Самої кількості рядків недостатньо.\n- **AC-03 (CPMA-6646):** На одному незмінному snapshot перехід custom → generic plan не порушує повноту та унікальність експорту. Стабільна пагінація використовує унікальний ID.\n- **AC-04 (CPMA-6646):** Активні й архівовані ресурси зберігають правильні ID, статуси та решту метаданих.\n- **AC-05 (CPMA-6646):** Підтримуваний API/UI suite `resource-excel-export` проходить; перевірки унікальності не послаблюються.\n\n## Ретест CPMA-6646 від 2026-12-15\n\nДжерело AC-02–05 — поточний запит користувача. Старі вимоги й історичні FAIL збережені. Backend Forgejo develop `c81ebdd93f574d3ef46a4e7b40e164648de0fa8d` містить `PageRequest.of(pageNumber, PAGE_SIZE, Sort.by(\"id\"))` та `ExportResourceDictionaryIT` на 1100 ресурсах. Це доказ коду, а не розгортання dev чи виконання цього backend IT.\n\nAPI-002 і UI-001 додатково звіряють повний набір експортованих ID з контрольним каталогом API без `isActive` (включає архівовані) до/після download. Контроль читається з `sort=name,asc`, дозволеним контрактом ResourceSort; перевіряються відсутність дублів у самому контролі, його totalElements та незмінність набору ID до/після. Це незалежний API-контроль, а не спільна транзакція з експортом. SQL-діагностика окремо звіряє збережений UI XLSX із повним `SELECT id FROM resource WHERE id>0 ORDER BY id`; точна рівність перевіряється, спільний HTTP/SQL snapshot не заявляється.\n\nНа dev можливі сторонні зміни каталогу. Нестабільність count, дублі в самому контрольному API читанні або недоступність reference не вважаються дефектом Excel. Тест спершу виконує жорсткі assert download/унікальності/метаданих; лише після їх успіху недостовірний reference дає явний SKIP повноти з причиною. Дефект у самому файлі завжди дає FAIL. Контрольні сторінки до 2000 зменшують вікно інтерференції, але не створюють snapshot.\n\nAC-03: `scripts/ResourceExportPaginationProbe.java --plan-transition` читає baseline й обидва варіанти (без ORDER BY / ORDER BY id) на одному read-only REPEATABLE READ snapshot. Перші дев'ять порцій — force_custom_plan, подальші — force_generic_plan. Лічильники обох типів та EXPLAIN збережені. Упорядкований варіант зобов'язаний містити всі ID рівно один раз. Це контроль SQL-стратегії виправлення, а не виклик HTTP експорту в тій самій DB-транзакції. Обмеження наскрізного підтвердження зазначається у звіті.\n\nДодаткових конкурентних мутацій не потрібно: дефект відтворюється на незмінних даних; сценарії паралельного редагування каталогу поза поточним AC. Жодних нових локацій чи залишків не потрібно. Framework `XlsxColumnContractTest#resourceExportRejectsDuplicateAcrossPageBoundaryEvenWhenCountIsCorrect` перевіряє, що 501 рядок з повтором/пропуском на межі 500 відхиляється, так само як унікальний, але неправильний набір.\n\nПоточний звіт та AC → TC → результат: [resource-pagination-20261215-r1/report.md](audits/2026-12-15/resource-pagination-20261215-r1/report.md).\n\n## Покриття\n\n- TC-RES-XLS-ID-API-001 → ResourceExcelExportApiTest#idIsFirstColumnAndLegacyHeadersArePreserved: A1=Ідентифікатор, точний порядок старих колонок після додавання ідентифікатора, валідна книга/аркуш/назва файлу.\n- TC-RES-XLS-ID-API-002 → ResourceExcelExportApiTest#idsMatchResourcesAndDoNotShiftMetadata: реальні ID двох власних активного/архівованого ресурсів; непорожні позитивні унікальні ID всіх рядків; точні назви, одиниця, категорія, п'ять властивостей/порожні клітинки, статус. Повторні GET обох ресурсів доводять відсутність мутацій.\n- TC-RES-XLS-ID-API-003 → ResourceExcelExportApiTest#anonymousCannotDownloadResourceIds: неавторизований запит не завантажує каталог; 401/403, без Content-Disposition. Регресія автентифікації.\n- TC-RES-XLS-ID-UI-001 → ResourceExcelExportUiTest#resourcesDownloadHasIdAsFirstColumn: ADMIN, реальні дії на /export-analytics → Ресурси (Довідник) → Експорт в Excel; перевірка GET без query/body і фактично завантаженого файлу за тими ж правилами.\n\n## Контракт і межі\n\nUI: tk-ui/src/pages/export/ExportAnalyticsPage.tsx і src/api/exportAnalytics.ts. GET /api/v1/export-analytics/export-resource, без payload/query. Backend: ExportDbController#exportResources, ExportDbFacade#createSheetResources. Право export-analytics::read. Глобальний довідник; для цієї фічі дані не прив'язані до локацій. Нових локацій не потрібно.\n\nПорядок колонок: Ідентифікатор, Назва, Одиниця виміру, Категорія, Тип дії, Тип носія, Завод, Вага, гр, Постачальник, Статус, Відповідальна служба. Останню колонку додано CPMA-1298 (2026-12-14); попередні десять позицій збережено. Для NONE служба порожня, для SZU — СЗУ. Старі колонки, архівовані записи та права — суміжна регресія реалізованого експорту.\n\nПідготовка через ADMIN: два ізольовані ресурси з маркером RES-XLS; без залишків, переміщень чи зміни спільних довідників. Shared unit/category читаються. Після класу/методу архівуються лише створені ID; cleanup підтверджується повторним GET active=false, навіть після FAIL.\n\nРизик перегонів для додавання колонки відсутній: експорт лише читає дані, не генерує номери та не змінює спільний стан. Конкурентні мутації каталогу поза scope. Не перевіряються порожній глобальний каталог, повна рольова матриця, експорт «Усе» й інші типи експорту: запит звужений до ресурсів; очищати глобальний каталог або масово створювати 500+ ресурсів недоцільно.\n\n## Діагностика дефекту 2026-12-14\n\nОчікування унікальних ID залишається чинним. [Ізольована read-only діагностика dev](audits/2026-12-14/resource-excel-duplicates-root-cause-r1/report.md) встановила: OFFSET-пагінація по 500 без ORDER BY змінює порядок при переході custom Seq Scan → generic Index Scan. На одному snapshot зі службою та без неї отримано ідентичні 471 повтор і 471 пропуск; ORDER BY id повертає всі 17 402 ID рівно один раз. Усі 34 повні порції збіглися зі збереженим проблемним Excel. Дефект існує в механізмі експорту до CPMA-1298; продуктовий fix не застосовано, попередній FAIL збережено. Повторний TestNG-прогін у межах діагностики не запускався.\n\n## Звірка нових файлів 2026-12-15\n\n[Поглиблений аналіз](audits/2026-12-15/resource-excel-duplicates-followup-r1/report.md) підтвердив той самий механізм у двох нових XLSX: ті самі 471 повторений ID, всі позиції повторів і той самий набір 471 пропущеного ID, що в контрольованому SQL-досліді 14.12. Повторені рядки повністю однакові за метаданими. Із 34 повних порцій 33 збігаються побітово за послідовністю ID; порція 6 відрізняється, тому повний збіг усіх порцій не заявляється. Перші дев'ять порцій невпорядковані, решта — за ID; чистий контрольний XLSX впорядкований за ID від початку. У свіжому Forgejo develop `874ef25b1c9163257a930993ecf9f32ff581ad02` цикл без Sort зберігся. Новий ERP/SQL/TestNG-прогін не виконувався: аналізуємо збережені докази, історичні результати не переписуємо.\n\n## Прогони\n\n### Ізольоване завершення CPMA-6646 — 16.12.2026\n\n[Повний звіт і матриця AC](audits/2026-12-16/resource-pagination-isolated-r1/report.md), runner `d4a5334b-0314-4be1-9c2f-7181da06cc20`, середовище `local-isolated-dev-copy`, ADMIN. Застосовано ту саму зафіксовану пару Forgejo backend `c81ebdd93f574d3ef46a4e7b40e164648de0fa8d` / frontend `edca5f01d3c5f39cca6722cb7b4ddf1ddb938681`; свіжість backend develop на 16.12 не підтверджена через відхилений fetch, перевірено саме цю ревізію виправлення.\n\nШтатний `resource-excel-export`: **4 PASS / 0 FAIL / 0 SKIP**, configuration failures=0. API XLSX — 17677 ID, UI — 17679 ID після власної UI-підготовки; кожен набір точно відповідає стабільним контролям, UI також повному SELECT id власної БД. Повторів, пропусків або зайвих ID немає. В усіх трьох файлах усі 11 колонок для 17675 скопійованих ресурсів (7113 активних / 10562 архівованих) збігаються з DB oracle; нові власні ресурси додатково перевірені fixture assertions. Cleanup чотирьох власних ресурсів підтверджений GET active=false, одноразові контейнери/томи/мережа видалені.\n\nУ справжньому HTTP export PostgreSQL auto_explain зафіксував 36 порцій на **одній virtual transaction `353:10/123`: 5 custom → 31 generic**, 17677 рядків. Backend і DB працювали в Repeatable Read; холодний файл повністю збігається за ID та метаданими зі строго перевіреним API-файлом. Окремий JDBC probe на одному read-only snapshot: unordered — 471 повтор/471 пропуск; ORDER BY id — **0/0**, усі 17679 ID. Framework — **193 PASS**, включно з RegressionSuiteCompletenessTest і контрприкладом дубля на межі 500. AC-01–05 підтверджені для цієї ізольованої зафіксованої збірки; початкові live-dev SKIP/FAIL залишені в історії.\n\nОбласть DB-контролю — реальні записи довідника `resource.id>0`, як у публічному API і початкових strict ID assertions. У таблиці також є службовий селектор ID=0 «Всі ресурси», created_by=system, із migration V71__technical_resource_with_region; це не позиція довідника для експорту. Він не входить до 17679 ресурсів; загальний фізичний count таблиці після fixtures — 17680. Це явне пояснення існуючої області, а не послаблення унікальності.\n\nПідтримуваний suite `resource-excel-export`; master `regression`; framework `framework` включає RegressionSuiteCompletenessTest. Початковий прогін за старою вимогою збережено в docs/audits/2026-10-28/resource-id-20261028-report.md. Новий прогін за прийнятим заголовком — docs/audits/2026-10-28/resource-id-accepted-20261028-report.md; історичні результати не переписуються.\n",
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
      },
      {
        "id": 1237,
        "acId": "AC-02",
        "text": "CPMA-6646: Повний набір експортованих ID відповідає контрольній вибірці БД. Кожен ресурс експортується рівно один раз, без повторів, пропусків і зайвих ID; однаковий count не є достатньою перевіркою.",
        "featureDbId": 187,
        "featureId": "REQ-RES-EXPORT-ID",
        "featureTitle": "Експорт даних — Ресурси: ідентифікатор першою колонкою Excel",
        "testIds": []
      },
      {
        "id": 1238,
        "acId": "AC-03",
        "text": "CPMA-6646: На одному незмінному snapshot результат залишається повним і унікальним при переході custom → generic plan. Пагінація має стабільний порядок за унікальним ID.",
        "featureDbId": 187,
        "featureId": "REQ-RES-EXPORT-ID",
        "featureTitle": "Експорт даних — Ресурси: ідентифікатор першою колонкою Excel",
        "testIds": []
      },
      {
        "id": 1239,
        "acId": "AC-04",
        "text": "CPMA-6646: Активні й архівовані ресурси зберігають правильні ID, статуси та решту метаданих.",
        "featureDbId": 187,
        "featureId": "REQ-RES-EXPORT-ID",
        "featureTitle": "Експорт даних — Ресурси: ідентифікатор першою колонкою Excel",
        "testIds": []
      },
      {
        "id": 1240,
        "acId": "AC-05",
        "text": "CPMA-6646: API/UI suite resource-excel-export проходить; перевірки унікальності не послаблені.",
        "featureDbId": 187,
        "featureId": "REQ-RES-EXPORT-ID",
        "featureTitle": "Експорт даних — Ресурси: ідентифікатор першою колонкою Excel",
        "testIds": []
      }
    ]
  },
  "cases": {
    "TC-RES-XLS-ID-API-001": {
      "id": 2250,
      "testId": "TC-RES-XLS-ID-API-001",
      "title": "Ідентифікатор — перша колонка, старі заголовки збережено",
      "description": "ResourceExcelExportApiTest#idIsFirstColumnAndLegacyHeadersArePreserved\nВикликати GET /api/v1/export-analytics/export-resource без query/body як ADMIN.\n\n### Ретест CPMA-6646 — 15.12.2026\n\nAC-02/04/05: API-002 та UI-001 перевіряють повний набір ID проти незмінних контрольних API-вибірок до/після download; старі перевірки метаданих та унікальності збережені. API-001 — заголовки, API-003 — anonymous 401/403. AC-03: додатковий виконуваний Java SQL probe scripts/ResourceExportPaginationProbe.java --plan-transition на одному read-only REPEATABLE READ snapshot; перевірка обох типів плану, EXPLAIN, точний набір ID та негативний unordered контроль. SQL-контроль стратегії не підмінює HTTP-виклик у тій самій транзакції. Збережений UI XLSX окремо порівнюється з повним DB baseline; різночасовість прямо позначена.\nКод: ResourceExcelExportApiTest#idsMatchResourcesAndDoNotShiftMetadata; ResourceExcelExportUiTest#resourcesDownloadHasIdAsFirstColumn; ResourceExportAssertions#assertCompleteIds. Suite resource-excel-export, regression; framework XlsxColumnContractTest перевіряє виявлення дубля/пропуску на межі 500 при правильному count.\nНестабільний контроль (зміна totalElements/ID, дублі в контрольному API читанні або недоступність) блокує доказ повноти: SKIP дозволений лише після успіху оригінальних жорстких assert download, унікальності та метаданих. Повтори в самому XLSX залишають FAIL. API-контроль читається до 2000 рядків/сторінку; snapshot не імітується.\nЗвіт: docs/audits/2026-12-15/resource-pagination-20261215-r1/report.md. Фактичні результати публікуються окремим новим прогоном після виконання; історичні результати не переписуються.\n\n### Ізольований ретест CPMA-6646 — 16.12.2026\n\nІзольована копія dev, середовище local-isolated-dev-copy, runner d4a5334b-0314-4be1-9c2f-7181da06cc20. Штатний resource-excel-export: 4 PASS / 0 FAIL / 0 SKIP, configuration failures=0. UI XLSX: 17679 рядків / унікальних ID, точна рівність повному SELECT id локальної БД; повторів, пропусків та зайвих ID немає. ID й метадані активного та архівованого ресурсів збережені. Справжній HTTP export перейшов custom → generic в одній Repeatable Read virtual transaction: ['353:10/123']. Докази PostgreSQL auto_explain з PID/virtual transaction ID та SQL snapshot збережено; твердження підтверджене на SUT без зміни продуктового коду. Роль ADMIN, окремі PostgreSQL/Keycloak/backend/frontend, Hikari pool=2, prepareThreshold=1; чужі процеси не змінюють каталог. Початковий dev SKIP збережений в історії; новий прогін закриває блокування. Звіт: docs/audits/2026-12-16/resource-pagination-isolated-r1/report.md.",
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
      "executionStatusAt": "2026-12-16T09:32:07",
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
      "updatedAt": "2026-12-16T07:40:01.405793"
    },
    "TC-RES-XLS-ID-API-002": {
      "id": 2251,
      "testId": "TC-RES-XLS-ID-API-002",
      "title": "ID відповідають ресурсам без зміщення метаданих",
      "description": "ResourceExcelExportApiTest#idsMatchResourcesAndDoNotShiftMetadata\nСтворити активний ресурс з п’ятьма властивостями й архівований без властивостей; експортувати як ADMIN; повторити GET обох.\n\nДіагностика дублювання Excel 2026-12-14: На read-only REPEATABLE READ snapshot dev (17402 унікальні ресурси) параметризована OFFSET-пагінація по 500 без ORDER BY переходить на порції 9 з custom Seq Scan на generic Index Scan. Поточна проєкція та стара без responsible_unit: однакові 471 повтор і 471 пропущений ID; ORDER BY id: 0/0. Усі 34 повні порції та позиції повторів збіглися із проблемним XLSX. ID 6346: рядки 3822/5760. Цикл без Sort існує від commit d3f98297 (2026-04-15); CPMA-1298 тільки додає колонку. Рекомендація: PageRequest.of(pageNumber, PAGE_SIZE, Sort.by(ASC, \"id\")). Продуктовий код не змінено. Це діагностика, не новий TestNG-прогін; початковий FAIL і історичні runs збережено. Доказ: docs/audits/2026-12-14/resource-excel-duplicates-root-cause-r1/report.md.\n\n### Діагностика дублювання 15.12.2026\n\nУ двох збережених XLSX dev-прогону 15.12.2026 звірено 471 повторений ID і 471 пропущений ID проти чистого контрольного XLSX; повторені рядки ідентичні. Усі ID та позиції повторів і набір пропущених ID збігаються з контрольованим read-only REPEATABLE READ SQL-дослідом 14.12.2026. Із 34 повних порцій по 500 збігаються 33; порція 6 відрізняється. Порції 0–8 невпорядковані, з 9 — за ID. Причина: OFFSET без ORDER BY і перехід custom Seq Scan → generic Index Scan; ORDER BY id усуває повтори й пропуски в контрольованому досліді. У свіжому Forgejo develop 874ef25b1c9163257a930993ecf9f32ff581ad02 цикл без Sort досі присутній.\nДоказ: docs/audits/2026-12-15/resource-excel-duplicates-followup-r1/report.md; машинна звірка workbook-comparison.md; початковий SQL-дослід docs/audits/2026-12-14/resource-excel-duplicates-root-cause-r1/.\nЦе діагностична примітка, не нове виконання: попередні прогони та executionStatus не переписуються. Останній API-002 PASS отриманий на іншому чистому файлі, UI-001 FAIL — на проблемному; нестабільність пояснює обидва результати.\n\n### Ретест CPMA-6646 — 15.12.2026\n\nAC-02/04/05: API-002 та UI-001 перевіряють повний набір ID проти незмінних контрольних API-вибірок до/після download; старі перевірки метаданих та унікальності збережені. API-001 — заголовки, API-003 — anonymous 401/403. AC-03: додатковий виконуваний Java SQL probe scripts/ResourceExportPaginationProbe.java --plan-transition на одному read-only REPEATABLE READ snapshot; перевірка обох типів плану, EXPLAIN, точний набір ID та негативний unordered контроль. SQL-контроль стратегії не підмінює HTTP-виклик у тій самій транзакції. Збережений UI XLSX окремо порівнюється з повним DB baseline; різночасовість прямо позначена.\nКод: ResourceExcelExportApiTest#idsMatchResourcesAndDoNotShiftMetadata; ResourceExcelExportUiTest#resourcesDownloadHasIdAsFirstColumn; ResourceExportAssertions#assertCompleteIds. Suite resource-excel-export, regression; framework XlsxColumnContractTest перевіряє виявлення дубля/пропуску на межі 500 при правильному count.\nНестабільний контроль (зміна totalElements/ID, дублі в контрольному API читанні або недоступність) блокує доказ повноти: SKIP дозволений лише після успіху оригінальних жорстких assert download, унікальності та метаданих. Повтори в самому XLSX залишають FAIL. API-контроль читається до 2000 рядків/сторінку; snapshot не імітується.\nЗвіт: docs/audits/2026-12-15/resource-pagination-20261215-r1/report.md. Фактичні результати публікуються окремим новим прогоном після виконання; історичні результати не переписуються.\n\n### Ізольований ретест CPMA-6646 — 16.12.2026\n\nІзольована копія dev, середовище local-isolated-dev-copy, runner d4a5334b-0314-4be1-9c2f-7181da06cc20. Штатний resource-excel-export: 4 PASS / 0 FAIL / 0 SKIP, configuration failures=0. UI XLSX: 17679 рядків / унікальних ID, точна рівність повному SELECT id локальної БД; повторів, пропусків та зайвих ID немає. ID й метадані активного та архівованого ресурсів збережені. Справжній HTTP export перейшов custom → generic в одній Repeatable Read virtual transaction: ['353:10/123']. Докази PostgreSQL auto_explain з PID/virtual transaction ID та SQL snapshot збережено; твердження підтверджене на SUT без зміни продуктового коду. Роль ADMIN, окремі PostgreSQL/Keycloak/backend/frontend, Hikari pool=2, prepareThreshold=1; чужі процеси не змінюють каталог. Початковий dev SKIP збережений в історії; новий прогін закриває блокування. Звіт: docs/audits/2026-12-16/resource-pagination-isolated-r1/report.md.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN; існуючі unit/category читаються. ResourceExportFixture створює лише два власні ресурси; локації/залишки не потрібні.",
      "testData": "Унікальні RES-XLS-ACT/ARCH; cleanup завжди архівує лише власні ID та перевіряє GET active=false.",
      "expectedResult": "Усі ID позитивні, непорожні та унікальні; два власні рядки точно відповідають реальним ID, назвам, одиницям, категоріям, властивостям/порожнім клітинкам і статусам. Обидва ресурси незмінні.\nCPMA-6646: Повний набір ID збігається з контрольним каталогом до/після завантаження; жодних повторів, пропусків або зайвих ID. Точні метадані активного та архівованого ресурсів збережені.",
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
      "executionStatusAt": "2026-12-16T09:32:22",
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
      "updatedAt": "2026-12-16T07:40:15.431033"
    },
    "TC-RES-XLS-ID-API-003": {
      "id": 2252,
      "testId": "TC-RES-XLS-ID-API-003",
      "title": "Неавторизований користувач не завантажує ID",
      "description": "ResourceExcelExportApiTest#anonymousCannotDownloadResourceIds\nGET /api/v1/export-analytics/export-resource без автентифікації; повторний GET власних ресурсів як ADMIN.\n\n### Ретест CPMA-6646 — 15.12.2026\n\nAC-02/04/05: API-002 та UI-001 перевіряють повний набір ID проти незмінних контрольних API-вибірок до/після download; старі перевірки метаданих та унікальності збережені. API-001 — заголовки, API-003 — anonymous 401/403. AC-03: додатковий виконуваний Java SQL probe scripts/ResourceExportPaginationProbe.java --plan-transition на одному read-only REPEATABLE READ snapshot; перевірка обох типів плану, EXPLAIN, точний набір ID та негативний unordered контроль. SQL-контроль стратегії не підмінює HTTP-виклик у тій самій транзакції. Збережений UI XLSX окремо порівнюється з повним DB baseline; різночасовість прямо позначена.\nКод: ResourceExcelExportApiTest#idsMatchResourcesAndDoNotShiftMetadata; ResourceExcelExportUiTest#resourcesDownloadHasIdAsFirstColumn; ResourceExportAssertions#assertCompleteIds. Suite resource-excel-export, regression; framework XlsxColumnContractTest перевіряє виявлення дубля/пропуску на межі 500 при правильному count.\nНестабільний контроль (зміна totalElements/ID, дублі в контрольному API читанні або недоступність) блокує доказ повноти: SKIP дозволений лише після успіху оригінальних жорстких assert download, унікальності та метаданих. Повтори в самому XLSX залишають FAIL. API-контроль читається до 2000 рядків/сторінку; snapshot не імітується.\nЗвіт: docs/audits/2026-12-15/resource-pagination-20261215-r1/report.md. Фактичні результати публікуються окремим новим прогоном після виконання; історичні результати не переписуються.\n\n### Ізольований ретест CPMA-6646 — 16.12.2026\n\nІзольована копія dev, середовище local-isolated-dev-copy, runner d4a5334b-0314-4be1-9c2f-7181da06cc20. Штатний resource-excel-export: 4 PASS / 0 FAIL / 0 SKIP, configuration failures=0. UI XLSX: 17679 рядків / унікальних ID, точна рівність повному SELECT id локальної БД; повторів, пропусків та зайвих ID немає. ID й метадані активного та архівованого ресурсів збережені. Справжній HTTP export перейшов custom → generic в одній Repeatable Read virtual transaction: ['353:10/123']. Докази PostgreSQL auto_explain з PID/virtual transaction ID та SQL snapshot збережено; твердження підтверджене на SUT без зміни продуктового коду. Роль ADMIN, окремі PostgreSQL/Keycloak/backend/frontend, Hikari pool=2, prepareThreshold=1; чужі процеси не змінюють каталог. Початковий dev SKIP збережений в історії; новий прогін закриває блокування. Звіт: docs/audits/2026-12-16/resource-pagination-isolated-r1/report.md.",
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
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-16T09:32:07",
      "executionStatusComment": null,
      "acceptanceCriterionId": 928,
      "acId": "AC-01",
      "featureDbId": 187,
      "featureId": "REQ-RES-EXPORT-ID",
      "featureTitle": "Експорт даних — Ресурси: ідентифікатор першою колонкою Excel",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "GET /api/v1/export-analytics/export-resource без автентифікації; повторний GET власних ресурсів як ADMIN.",
          "expectedText": "HTTP 401/403, без Content-Disposition; контрольні ресурси незмінні."
        }
      ],
      "createdAt": "2026-10-28T09:39:33.945725",
      "updatedAt": "2026-12-16T07:40:29.436982"
    },
    "TC-RES-XLS-ID-UI-001": {
      "id": 2253,
      "testId": "TC-RES-XLS-ID-UI-001",
      "title": "Реальний Excel ресурсів з UI містить Ідентифікатор першою колонкою",
      "description": "ResourceExcelExportUiTest#resourcesDownloadHasIdAsFirstColumn\nADMIN: Експорт даних → Ресурси (Довідник) → Експорт в Excel; дочекатися download, прочитати XLSX; повторний GET власних ресурсів.\n\n### Діагностика дублювання 15.12.2026\n\nУ двох збережених XLSX dev-прогону 15.12.2026 звірено 471 повторений ID і 471 пропущений ID проти чистого контрольного XLSX; повторені рядки ідентичні. Усі ID та позиції повторів і набір пропущених ID збігаються з контрольованим read-only REPEATABLE READ SQL-дослідом 14.12.2026. Із 34 повних порцій по 500 збігаються 33; порція 6 відрізняється. Порції 0–8 невпорядковані, з 9 — за ID. Причина: OFFSET без ORDER BY і перехід custom Seq Scan → generic Index Scan; ORDER BY id усуває повтори й пропуски в контрольованому досліді. У свіжому Forgejo develop 874ef25b1c9163257a930993ecf9f32ff581ad02 цикл без Sort досі присутній.\nДоказ: docs/audits/2026-12-15/resource-excel-duplicates-followup-r1/report.md; машинна звірка workbook-comparison.md; початковий SQL-дослід docs/audits/2026-12-14/resource-excel-duplicates-root-cause-r1/.\nЦе діагностична примітка, не нове виконання: попередні прогони та executionStatus не переписуються. Останній API-002 PASS отриманий на іншому чистому файлі, UI-001 FAIL — на проблемному; нестабільність пояснює обидва результати.\n\n### Ретест CPMA-6646 — 15.12.2026\n\nAC-02/04/05: API-002 та UI-001 перевіряють повний набір ID проти незмінних контрольних API-вибірок до/після download; старі перевірки метаданих та унікальності збережені. API-001 — заголовки, API-003 — anonymous 401/403. AC-03: додатковий виконуваний Java SQL probe scripts/ResourceExportPaginationProbe.java --plan-transition на одному read-only REPEATABLE READ snapshot; перевірка обох типів плану, EXPLAIN, точний набір ID та негативний unordered контроль. SQL-контроль стратегії не підмінює HTTP-виклик у тій самій транзакції. Збережений UI XLSX окремо порівнюється з повним DB baseline; різночасовість прямо позначена.\nКод: ResourceExcelExportApiTest#idsMatchResourcesAndDoNotShiftMetadata; ResourceExcelExportUiTest#resourcesDownloadHasIdAsFirstColumn; ResourceExportAssertions#assertCompleteIds. Suite resource-excel-export, regression; framework XlsxColumnContractTest перевіряє виявлення дубля/пропуску на межі 500 при правильному count.\nНестабільний контроль (зміна totalElements/ID, дублі в контрольному API читанні або недоступність) блокує доказ повноти: SKIP дозволений лише після успіху оригінальних жорстких assert download, унікальності та метаданих. Повтори в самому XLSX залишають FAIL. API-контроль читається до 2000 рядків/сторінку; snapshot не імітується.\nЗвіт: docs/audits/2026-12-15/resource-pagination-20261215-r1/report.md. Фактичні результати публікуються окремим новим прогоном після виконання; історичні результати не переписуються.\n\n### Ізольований ретест CPMA-6646 — 16.12.2026\n\nІзольована копія dev, середовище local-isolated-dev-copy, runner d4a5334b-0314-4be1-9c2f-7181da06cc20. Штатний resource-excel-export: 4 PASS / 0 FAIL / 0 SKIP, configuration failures=0. UI XLSX: 17679 рядків / унікальних ID, точна рівність повному SELECT id локальної БД; повторів, пропусків та зайвих ID немає. ID й метадані активного та архівованого ресурсів збережені. Справжній HTTP export перейшов custom → generic в одній Repeatable Read virtual transaction: ['353:10/123']. Докази PostgreSQL auto_explain з PID/virtual transaction ID та SQL snapshot збережено; твердження підтверджене на SUT без зміни продуктового коду. Роль ADMIN, окремі PostgreSQL/Keycloak/backend/frontend, Hikari pool=2, prepareThreshold=1; чужі процеси не змінюють каталог. Початковий dev SKIP збережений в історії; новий прогін закриває блокування. Звіт: docs/audits/2026-12-16/resource-pagination-isolated-r1/report.md.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN; існуючі unit/category читаються. ResourceExportFixture створює лише два власні ресурси; локації/залишки не потрібні.",
      "testData": "Унікальні RES-XLS-ACT/ARCH; cleanup завжди архівує лише власні ID та перевіряє GET active=false.",
      "expectedResult": "GET без query/body, HTTP 200, XLSX; A1=Ідентифікатор, старі колонки зсунуті вправо без втрат; точні ID/метадані активного й архівованого ресурсів, унікальні непорожні ID; ресурси незмінні.\nCPMA-6646: Повний набір ID збігається з контрольним каталогом до/після завантаження; жодних повторів, пропусків або зайвих ID. Точні метадані активного та архівованого ресурсів збережені.",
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
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-16T09:33:15",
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
      "updatedAt": "2026-12-16T07:40:43.456881"
    }
  },
  "readbackVerified": true
}
```
