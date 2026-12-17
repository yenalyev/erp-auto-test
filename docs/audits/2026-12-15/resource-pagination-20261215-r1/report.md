# CPMA-6646: ретест пагінації ресурсного Excel

15.12.2026, Europe/Kyiv. ERP dev, ADMIN. Фактичні frontend/backend: `https://dev.cukerochka.sbs`, `https://dev.cukerochka.sbs/server`. DB-контроль: `candyshop-db.dev.cukerochka.sbs:5432/cukerochka`. Production ERP не використовувався. Продуктовий код не редагувався.

## Контракт і реалізація

Кожен ресурс, включно з архівованими, експортується рівно один раз із правильними ID та метаданими. Сам count недостатній. Погоджені AC збережені в [тест-плані](../../../RESOURCE_EXCEL_ID_TEST_PLAN.md), стабільний REQ-RES-EXPORT-ID та наявні TC не замінювалися.

Forgejo backend develop `c81ebdd93f574d3ef46a4e7b40e164648de0fa8d`, commit CPMA-6646, уже містить `Sort.by("id")` у createSheetResources та решті відповідних пагінованих експортів. Додано backend ExportResourceDictionaryIT на 1100 ресурсах, включно з архівованими. Цей IT прочитано, але тут не запускався; його наявність не вважається PASS. Код не доводить SHA розгорнутого dev.

UI контракт: Експорт даних → Ресурси (Довідник) → Експорт в Excel; GET `/api/v1/export-analytics/export-resource` без query/body, XLSX. Глобальний довідник, локації не потрібні. Read-only експорт не змінює запаси чи каталог. Конкурентні мутації не є передумовою дефекту; AC переходу плану перевіряється на незмінному SQL snapshot.

## Тести й докази

- API-001: заголовки та валідність книги; API-002: точні ID/метадані активного й архівованого ресурсів, унікальність усіх рядків і повний набір ID проти контрольного каталогу.
- API-003: anonymous 401/403 без Content-Disposition, власні ресурси незмінні.
- UI-001: реальна навігація, вибір типу експорту й download, скріншоти, той самий аналіз файлу.
- Повна контрольна API-вибірка не фільтрує isActive. Сам контроль перевіряється на унікальність, totalElements та незмінність до/після download. ResourceSort дозволяє name, але не id. Через відсутність унікального API sort і спільного snapshot нестабільний контроль блокує лише доказ повноти; оригінальні assert файлу, ID та метаданих виконуються й залишаються жорсткими. Якщо ці assert виявлять дефект, тест дає FAIL до будь-якого SKIP.
- `XlsxColumnContractTest#resourceExportRejectsDuplicateAcrossPageBoundaryEvenWhenCountIsCorrect`: 501 рядок, дубль замість ID на межі 500, а також унікальний, але неправильний ID; обидва варіанти мають бути відхилені. Framework-only, у master ERP regression не додається; існуючі API/UI класи вже зареєстровані в regression, functional/ui та resource-excel-export.

## Перший прогін

`resource-pagination-dev-20261215-r1`: **2 PASS / 2 FAIL / 0 SKIP**, configuration failures — 0. [TestNG](surefire-reports/testng-results.xml), [Allure-звірка, файли та cleanup](results.md).

API-001 та API-003 PASS. API-002 зупинився до download через зміну контрольного count `17659 → 17660`; UI-001 — `17662 → 17664`. Це нестабільність зовнішніх даних контрольного читання, а не доказ повторів у XLSX. Жоден із цих FAIL не переписується на PASS. API-001 XLSX: 17659 рядків, 17659 унікальних ID, порядок за ID, повторів немає; перевірка лише цього файлу не доводить всі AC.

Cleanup обох класів PASS: власні ID `18257, 18258, 18260, 18261` архівовані, повторний GET підтвердив active=false. Інші ID не змінювалися. Suite sweep вимкнено, щоб не зачіпати артефакти інших прогонів.

Після виявлення інтерференції незалежні перевірки файлу перенесено перед можливим SKIP повноти, контроль читається порціями до 2000 для коротшого вікна. Це зміна обробки недостовірного reference; продуктова перевірка унікальності не послаблена. Нове виконання записується окремо.

## Framework

Початковий framework suite: **193 PASS / 0 FAIL / 0 SKIP**, включно з RegressionSuiteCompletenessTest і новим workbook-контрприкладом. [TestNG](framework/surefire-reports/testng-results.xml). Після останньої зміни обробки нестабільного контролю: знову **193 PASS / 0 FAIL / 0 SKIP**, [фінальний TestNG](framework-r2/surefire-reports/testng-results.xml). Це локальні тести framework; їхні штучні помилки cleanup/HTTP у mock-сценаріях не є ERP-помилками чи справжніми неприбраними локаціями.

## Повторний dev-прогін та SQL-контроль

`resource-pagination-dev-20261215-r2`: **3 PASS / 0 FAIL / 1 SKIP**, configuration failures — **0**. [TestNG](attempt2/surefire-reports/testng-results.xml), [підсумок Allure, точні звірки наборів і cleanup](attempt2/results.md).

| Кейс | Фактичний результат | Доказ |
| --- | --- | --- |
| TC-RES-XLS-ID-API-001 | PASS | 17666 рядків, 17666 унікальних ID, правильні заголовки |
| TC-RES-XLS-ID-API-002 | PASS | 17666 ID точно збігаються з обома контрольними API-вибірками; немає повторів, пропусків або зайвих ID; точні ID/метадані активного й архівованого ресурсів |
| TC-RES-XLS-ID-API-003 | PASS | anonymous 401/403, без завантаження; власні ресурси незмінні |
| TC-RES-XLS-ID-UI-001 | SKIP повноти через зміну контрольного набору | Реальний UI download, заголовки, унікальність усіх 17668 ID, точні метадані й незмінність власних ресурсів успішно перевірені до SKIP. Файл точно відповідає першій контрольній API-вибірці. Друга містить 17671 ID, додаткові 18268–18270; відсутність snapshot не дозволяє оголосити весь кейс PASS |

Усі три XLSX упорядковані за ID. ID `6346` трапляється лише в рядку **5760**, повтору в рядку 3822 немає. Файли та скріншоти збережено в [evidence](attempt2/evidence/); усі точні набори API-контролю — окремі Markdown-артефакти в цій папці. Дедуплікація чи інша зміна збережених XLSX не виконувалася.

Cleanup повторного прогону PASS: `18264, 18265, 18266, 18267`, повторний GET active=false. Загалом у двох прогонах створено й архівовано **8 власних ресурсів**. Чужі ID 18259, 18262–18263, 18268–18272 не змінювалися. Локації, запаси, накладні не створювалися.

### Незмінний SQL snapshot

[Повний SQL-доказ з baseline ID, EXPLAIN кожної порції та plan counters](database-plan-transition.md). Виконано власну read-only REPEATABLE READ транзакцію на dev; baseline `SELECT id FROM resource WHERE id>0 ORDER BY id`: **17673 рядки / 17673 унікальні ID**. Перші дев'ять порцій по 500 примусово custom, наступні generic. Зміни лише `SET LOCAL`, підготовлені statement deallocate, транзакція rollback; таблиці та глобальні налаштування не змінювалися.

| Варіант одного snapshot | Рядків | Унікальних ID | Зайвих повторних рядків | Пропущених ID | custom / generic counters |
| --- | ---: | ---: | ---: | ---: | --- |
| Без ORDER BY, custom Seq Scan → generic Index Scan | 17673 | 17202 | 471 | 471 | 18 / 54 |
| ORDER BY id, custom → generic, Index Scan в обох | 17673 | 17673 | **0** | **0** | 18 / 54 |

Лічильники враховують і EXPLAIN, і виконання. Перевірка completeUniqueIds та обох типів планів упорядкованого варіанта успішна. Негативний контроль повторно відтворив вихідний механізм на незмінних даних. Це доказ SQL-стратегії fix; наскрізний HTTP-export не приєднаний до тієї самої JDBC-транзакції, тому цей рівень гарантії не заявляється.

Строга додаткова звірка UI XLSX із пізнішим DB snapshot дала process exit **1**: у файлі 17668 ID, у пізнішій БД 17673. Різниця — лише `18268, 18269, 18270, 18271, 18272`, зайвих ID у файлі немає; усі ID першого UI API-контролю присутні точно. Це різночасові набори на мінливому dev; не новий доведений дефект експорту. SQL-перевірка впорядкованої пагінації при цьому PASS; невідповідність XLSX/пізнішого baseline не прихована. Повторювати той самий дослід до зеленого результату не потрібно.

Перша спроба запуску standalone probe не мала test resources у classpath; guard відхилив не-dev DB endpoint **до відкриття БД**. Classpath виправлено додаванням target/test-classes, після чого отримано наведений dev-доказ. Java probe скомпільований; обидва Python-скрипти пройшли py_compile. `git diff --check` для змінених тестових файлів успішний.

## Матриця AC → TC → виконання

| AC | TC / метод або контроль | Фактичне покриття та межа |
| --- | --- | --- |
| AC-01, заголовок та правильні ID | API-001, API-002; ResourceExcelExportApiTest; UI-001 / resourcesDownloadHasIdAsFirstColumn | PASS API; UI перевірки заголовків/ID виконані до загального SKIP |
| AC-02, повний набір ID як у БД | API-002 / idsMatchResourcesAndDoNotShiftMetadata; UI-001; ResourceExportAssertions#assertCompleteIds; JDBC workbook comparator | API PASS проти стабільного повного API-контролю; UI точно збігається з попереднім контролем, але пізніші API/DB набори вже зросли. **Частково: пряма повна звірка UI із незмінною контрольною БД заблокована конкурентними створеннями** |
| AC-03, custom → generic на одному snapshot | API-002 як пов'язана регресія; додатковий ResourceExportPaginationProbe --plan-transition | **PASS SQL-стратегії:** 0/0 для ORDER BY id, 471/471 для негативного контролю; обидва типи планів підтверджені. **Наскрізний SUT HTTP на тому самому snapshot не виконаний**, потрібен ізольований стенд або механізм спільного snapshot |
| AC-04, активні/архівовані та метадані | API-002; UI-001; assertResourceRows / fixture assertUnchanged | PASS API; ті самі жорсткі перевірки UI успішні до SKIP повноти; точні властивості/порожні клітинки, статус і службова колонка збережені |
| AC-05, API/UI suite проходить без послаблення унікальності | resource-excel-export; XlsxColumnContractTest; RegressionSuiteCompletenessTest | **Не повністю:** 3 PASS / 0 FAIL / 1 SKIP; обидва framework-прогони 193 PASS. Початкова унікальність збережена; SKIP можливий лише після її успіху через непридатний контроль |

Зачеплена регресія: legacy-заголовки/метадані, anonymous-доступ, відсутність мутацій експорту, реальний UI download, framework та повнота master suite. Інші види експорту й повна ERP-регресія поза запитом і не запускалися. Окремий backend IT та SHA розгорнутого dev не підтверджені виконанням.

Тести: [API](../../../../src/test/java/com/erp/tests/functional/resource/ResourceExcelExportApiTest.java), [UI](../../../../src/test/java/com/erp/tests/ui/ResourceExcelExportUiTest.java), [assertions](../../../../src/main/java/com/erp/utils/assertions/ResourceExportAssertions.java), [fixture](../../../../src/main/java/com/erp/fixtures/ResourceExportFixture.java), [framework-контрприклад](../../../../src/test/java/com/erp/tests/framework/XlsxColumnContractTest.java), [SQL probe](../../../../scripts/ResourceExportPaginationProbe.java).

## Актуальність SUT

Fetch виконано з точних Forgejo remotes, успішно для обох. Першу sandbox-спробу заблокував запис FETCH_HEAD; повтор із дозволеним розширеним доступом успішний. Обидва checkout dirty; жодного checkout/merge/stash/reset не виконувалося. Читання — через git show forgejo/develop.

| Репозиторій / Forgejo URL | Гілка та HEAD робочого дерева | Отримано / прочитано | Локальна develop відносно ref |
| --- | --- | --- | --- |
| Backend https://forgejo.faita.army/CandyShop/candyshop-backend.git | codex/planerka; 6a68b563ff5365ac38b79e34ad2c56f1e898ae7b; 102 dirty/untracked шляхи | c81ebdd93f574d3ef46a4e7b40e164648de0fa8d | eee9e8ca9b1d5ddb8ca1730bfe1d551e9bf1c22a; 0 власних / 464 відсутні коміти |
| Frontend https://forgejo.faita.army/CandyShop/candyshop-frontend.git | codex/planerka; 06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9; 78 dirty/untracked шляхів | edca5f01d3c5f39cca6722cb7b4ddf1ddb938681 | 3d7bbc089eb320b8918e7a43f79492023f13a836; 0 власних / 571 відсутній коміт |

Backend прочитано: ExportDbFacade, ResourceController, ResourceSort/SafeSort, ResourceQueryParams, ResourceSpecifications, ExportResourceDictionaryIT. Frontend: exportAnalytics.ts, ExportAnalyticsPage.tsx. Локальні зміни інших задач збережені.

## TCM та завершення

Production: [REQ 187](http://tcm.local/features/187), [API-002 2251](http://tcm.local/test-cases/2251), [UI-001 2253](http://tcm.local/test-cases/2253); [read-back](tcm-production-readback.md).
Stage: [REQ 152](http://localhost:18100/features/152), [API-002 1685](http://localhost:18100/test-cases/1685), [UI-001 1687](http://localhost:18100/test-cases/1687); [read-back](tcm-stage-readback.md).

Вимоги, AC-02–05 та всі чотири наявні кейси оновлені зі збереженням стабільних ID, AC-01, automation IDs та історії. Підключені MCP мають застарілі endpoint (stage 8100, production tcm.lab), тому використано AI API на фактичних http://localhost:18100 і http://tcm.local. Після остаточної корекції опису контролю повторне читання документації, AC, описів кейсів та незмінності automation IDs успішне в обох TCM.

Перший прогін: [production 629](http://tcm.local/test-runs/629), [stage 307](http://localhost:18100/test-runs/307), 2 PASS / 2 FAIL; read-back у відповідних `resource-pagination-dev-20261215-r1-tcm-*-run.md`. Повторний: [production 632](http://tcm.local/test-runs/632), [stage 310](http://localhost:18100/test-runs/310), **3 PASS / 1 SKIP**. В обох TCM matched=4, unmatched=0; результати, dev environment і поточні статуси всіх кейсів підтверджено повторним читанням: [production read-back](attempt2/resource-pagination-dev-20261215-r2-tcm-production-run.md), [stage read-back](attempt2/resource-pagination-dev-20261215-r2-tcm-stage-run.md). Прогони мають різні remoteRunId; історію не переписано. **Синхронізація TCM завершена**, середовище кожного прогону — dev, незалежно від середовища TCM.

**Статус роботи агента: частково виконано.** Доступні перевірки й діагностику виконано, тести та докази збережено, cleanup підтверджено. Для завершення всіх AC потрібен стабільний набір ресурсів або ізольована копія dev БД і наскрізний контроль snapshot. Повторні незмінні прогони на мінливому довіднику не виконуються.

**Стан продукту:** у свіжому Forgejo є fix; у поточних трьох XLSX вихідний дефект не відтворився, усі ID унікальні й відсортовані. SQL-контроль підтверджує усунення механізму через ORDER BY id. Повну приймальну перевірку не оголошено через межі AC-02/03/05 та UI SKIP. Нових доведених продуктових дефектів цей ретест не встановив.

## Подальше закриття блокувань

За наступним запитом користувача виконано [ізольований приймальний ретест 16.12.2026](../../2026-12-16/resource-pagination-isolated-r1/report.md): **4 PASS / 0 FAIL / 0 SKIP**, усі AC підтверджені для зафіксованої збірки. UI файл точно збігається з БД, перехід custom → generic доведений у справжній HTTP-транзакції, cleanup та обидва TCM перевірені. Наведені вище історичні live-dev результати не змінювалися.
