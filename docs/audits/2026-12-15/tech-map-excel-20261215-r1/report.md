# Техкарти — повторна перевірка Excel-експорту

Дата: 15.12.2026, Europe/Kyiv. Ідентифікатор виконання: `tech-map-excel-20261215-r1`.

## Контракт і середовище

Джерело очікувань — вимоги поточного запиту та наявний погоджений контракт [REQ-MFG-XLSX-TECH-MAPS](../../../REQ-MFG-XLSX-TECH-MAPS.md), включно з документованим уточненням 14.12.2026 щодо актуальної версії архівної групи. Очікування не змінюються за фактичною поведінкою ERP.

ERP dev: frontend `https://dev.cukerochka.sbs`, backend `https://dev.cukerochka.sbs/server`; адреси підтверджені конфігурацією і логом фактичного suite. Production ERP не тестується.

Використано наявні API/UI-класи та підтримуваний suite `tech-map-excel-export`; класи зареєстровані в `regression.xml`, `technological-maps.xml`, UI-клас також у `ui.xml`. Дані створює `TechMapExcelFixture`: окремі parent/work/outside-parent/outside, ресурси й карти з унікальним маркером. Тестовий читач отримує право лише на власну локацію. Tracked cleanup увімкнений, сторонні дані не прибираються; suite sweep вимкнений.

Експорт лише читає дані й генерує файл, не змінює залишки, резервування або спільні лічильники. Окремий конкурентний сценарій не потрібен. Межі перевірки: без навантажувального прогону та великих обсягів понад серверну сторінку 500 карт.

## Заплановане покриття AC

| AC | TC → метод | Результат / доказ |
|---|---|---|
| AC-01: кнопка й реальне завантаження | TC-TM-XLSX-UI-001 → `techMapsButtonDownloadsFilteredWorkbook`; UI-004 → `archivedGroupDownloadsOnlyLatestVersionAfterUiEdit` | Заплановано: UI screenshots, оригінальні XLSX, прочитані рядки |
| AC-02: фільтри, порожній результат, ієрархія, права, актуальна версія | TC-TM-XLSX-API-001 → `exportsExactRowsForFiltersAndEmptyResult`; API-002 → `parentLocationExportsSameMatchesAsList`; API-003 → `scopedReaderCanExportOwnLocationOnly`; API-004 → `exportsOnlyLatestVersionOfArchivedGroup`; UI-001/002/004 | Заплановано: точні рядки XLSX, GET списку/версій, 403 без attachment, реальні UI-дії |
| AC-03: спільний експорт двох сторінок | TC-TM-XLSX-UI-003 → `dataExportUsesSameWorkbookContract` | Заплановано: два завантаження, рівність рядків спільної карти; спільний сервіс у прочитаній ревізії коду |
| AC-04: аркуш і дев'ять колонок | TC-TM-XLSX-API-001/004, UI-001/003/004 → `TechMapExcelAssertions.rows/assertRows` | Заплановано: точний порядок заголовків; усі три типи, обидва статуси, ID/назва, ресурси/одиниці, дробові кількості, Вхід/Вихід, назва або порожня група |

## Прочитаний код SUT і свіжість

| Репозиторій Forgejo | Робоча гілка / HEAD | Локальна develop | Наявний ref `forgejo/develop`, фактично прочитана ревізія | Fetch / checkout |
|---|---|---|---|---|
| https://forgejo.faita.army/CandyShop/candyshop-backend.git | `codex/planerka` / `6a68b563ff5365ac38b79e34ad2c56f1e898ae7b` | `eee9e8ca9b1d5ddb8ca1730bfe1d551e9bf1c22a` | `921edc24925b650872b91610d01e6d524d0b0042` | Fetch відхилений: Credentials are incorrect or have expired. Дерево має зміни, checkout не оновлювався. Новий SHA не отримано; свіжість не підтверджена. |
| https://forgejo.faita.army/CandyShop/candyshop-frontend.git | `codex/planerka` / `06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9` | `3d7bbc089eb320b8918e7a43f79492023f13a836` | `a103504ed0ad519709e6a89f930ec3e9a89bf30d` | Fetch відхилений: Credentials are incorrect or have expired. Дерево має зміни, checkout не оновлювався. Новий SHA не отримано; свіжість не підтверджена. |

Порівняння локальної develop з наявним ref: backend `0/458`, frontend `0/569` локальних/віддалених комітів. Це порівняння з кешованими refs, не з щойно отриманим кодом. Читання через `git show`/`git grep`; продуктові файли не редагувалися.

У прочитаному backend обидва endpoints `ExportDbController` викликають `TechnologicalMapExportService.export`; сервіс формує `Тех_карти` й дев'ять погоджених заголовків. Frontend `useTechnologicalMapsList.exportToExcel` передає storageIds/name/productTerm/ingredientTerm/isActive/type/tags/categoryIds, без page/size. Локальний код не доводить ревізію, розгорнуту на dev.

## Виконання

Початкова sandbox-спроба Maven завершилася до тестів через відсутність права запису resolver cache у `.m2`. Це інфраструктурна помилка, не FAIL тесту: [лог](maven-sandbox-attempt.log). Наступна спроба використовує JDK 21, Maven offline і погоджений доступ до локального cache та dev.

Команда: `mvn -o test -Denv=dev -Dsuite=tech-map-excel-export -Duse.database=false -Dtcm.enabled=false -Dtcm.outbox.only=true -Dtcm.remote.run.id=tech-map-excel-20261215-r1 -Dsuite.artifact.sweep=false`, з окремими каталогами TestNG/Allure у цьому audit. Віддалена БД цій фічі не потрібна; авторизація — реальний браузерний OAuth. Автоматичну зовнішню публікацію вимкнено; результати імпортуються явно після звірки.

Фактичний результат r1: **8 PASS / 0 FAIL / 0 SKIP**, configuration failures **0**. Обидва `cleanupExportData` — PASS, errors=[]. [Результати, XLSX і UI screenshots](results.md). Це початкове виконання до розширення негативних перевірок; після зміни тестів виконано окремий r2 — [фінальний звіт](../tech-map-excel-20261215-r2/report.md), також 8 PASS. Заплановані вище AC-01/02/03/04 виконані й підтверджені r1; остаточна деталізація методів і доказів, framework 191 PASS та межі висновку наведені у фінальному звіті.

## TCM

Погоджені endpoints: production `http://tcm.local`, stage `http://localhost:18100`, project 1. У конфігурації MCP фактичні адреси `http://tcm.lab` і `http://localhost:8100`, тому ці конектори не використовуються. Використано AI API правильних середовищ, без виведення токенів.

Початкове читання: production feature DB ID 211, усі 8 кейсів наявні; stage feature DB ID 133, 7 кейсів, UI-004 відсутній. [Production snapshot](tcm-production-preview.md), [stage snapshot](tcm-stage-preview.md). Фінальний контракт, 4 AC й 8 кейсів синхронізовані в обох TCM; readback визначень наведений у [фінальному звіті r2](../tech-map-excel-20261215-r2/report.md).

Фактичні 8 PASS цього виконання імпортовані окремо: production [прогін 596](http://tcm.local/test-runs/596), stage [прогін 274](http://localhost:18100/test-runs/274), environment dev, matched=8. Перевірено повторними GET: [production readback](tech-map-excel-20261215-r1-tcm-production-run.json), [stage readback](tech-map-excel-20261215-r1-tcm-stage-run.json). Наступний r2 збережений окремим прогоном в кожному середовищі, історію r1 не переписано.
