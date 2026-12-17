# Експорт ресурсів — ID у першій колонці Excel

Дата: 2026-10-28, Europe/Kyiv. Прогін: `resource-id-dev-20261028`, 11:40–11:41.

## Висновок

Роботу агента завершено: реалізовано й виконано погоджене покриття, збережено файли/скріншоти, підтверджено cleanup і синхронізацію обох TCM. Стан продукту: **виявлено дефект**, AC-01 не виконано повністю. Перший заголовок — `Ідентифікатор`, очікується точний `ID` за запитом користувача. Значення ID та суміжні дані перевірено окремою діагностикою незмінених файлів після зупинки assert на заголовку.

Середовище ERP: **dev**, frontend `https://dev.cukerochka.sbs`, backend `https://dev.cukerochka.sbs/server`; фактичні URL підтверджені конфігурацією прогону та виконаними API-запитами. Production ERP не тестувався.

Фактичний TestNG: **1 PASS / 3 FAIL / 0 SKIP**, configuration failures: **0**. Усі три FAIL мають одну продуктову причину — неправильний точний заголовок першої колонки. Автотести не послаблено, повторного ERP-прогону незмінного дефекту не було.

## AC → TC → метод → фактичний результат і доказ

Єдиний погоджений AC: **AC-01** — перша колонка має назву `ID`, значення відповідає ID ресурсу цього рядка. До запуску всі наведені сценарії були заплановані в [плані](../../RESOURCE_EXCEL_ID_TEST_PLAN.md) і обох TCM.

- **TC-RES-XLS-ID-API-001 → ResourceExcelExportApiTest#idIsFirstColumnAndLegacyHeadersArePreserved → FAIL.** GET без query/body як ADMIN повернув 200 та валідний XLSX, аркуш «Словник ресурсів». Заголовок A1=`Ідентифікатор`; дев'ять старих колонок у правильному порядку. [API XLSX](resource-id-20261028-evidence/TC-RES-XLS-ID-API-001.xlsx).
- **TC-RES-XLS-ID-API-002 → ResourceExcelExportApiTest#idsMatchResourcesAndDoNotShiftMetadata → FAIL** на обов'язковому точному заголовку, до Java assert значень рядків. Додаткова діагностика цього ж незміненого [API XLSX](resource-id-20261028-evidence/TC-RES-XLS-ID-API-002.xlsx) підтвердила позитивні непорожні унікальні ID у всіх **5663** рядках, точні ID/метадані власних ресурсів **6249/6250**, властивості й порожні клітинки, статуси «Активний»/«Архівований». Діагностика не замінює FAIL на PASS.
- **TC-RES-XLS-ID-UI-001 → ResourceExcelExportUiTest#resourcesDownloadHasIdAsFirstColumn → FAIL.** Реальні UI-дії: Експорт даних → Ресурси (Довідник) → Експорт в Excel; зафіксовано GET потрібного endpoint без query/body, 200 і download. A1=`Ідентифікатор`. [UI XLSX](resource-id-20261028-evidence/TC-RES-XLS-ID-UI-001.xlsx), [скріншот вибору](resource-id-20261028-evidence/TC-RES-XLS-ID-UI-001-selected.png), [стан при FAIL](resource-id-20261028-evidence/TC-RES-XLS-ID-UI-001-failure.png). Діагностика файлу підтвердила позитивні унікальні ID у **5665** рядках, точні дані власних ресурсів **6251/6252** та збереження решти колонок. Різниця кількості рядків проти API очікувана: UI створив ще два ресурси після API-класу; архівовані входять до експорту.
- **TC-RES-XLS-ID-API-003 → ResourceExcelExportApiTest#anonymousCannotDownloadResourceIds → PASS.** Неавторизований запит відхилено, XLSX/Content-Disposition відсутній. Це регресія захисту каталогу, а не підтвердження назви `ID`.

До перевірки заголовка API/UI виконали повторні GET власних ресурсів; повні JSON snapshot обох ресурсів кожного сценарію залишилися незмінними. Дані рядків після FAIL перевірялись локально без нових ERP-запитів скриптом `scripts/report_resource_excel_id.py` із порівнянням XML книги та початкових GET-відповідей. Числові XML значення на кшталт `6251.0` нормалізовано до відображуваного цілого `6251`, сам XLSX не змінювався.

Підсумок AC: позиція та значення ID підтверджені; **точна назва — FAIL**. Неперевірених частин погодженого AC не залишилось; повна рольова матриця, порожній глобальний каталог, експорт «Усе» й інші типи експорту поза scope за [планом](../../RESOURCE_EXCEL_ID_TEST_PLAN.md). Перевірка всіх ID на непорожність/унікальність охопила багато серверних сторінок (поточна реалізація читає по 500), але зіставлення кожного глобального рядка з окремим GET не виконувалося: точні ID звірені на власних контрольних ресурсах.

## Тестові зміни й перевірки коду

- `src/main/java/com/erp/api/endpoints/ApiEndpointDefinition.java`: EXPORT_RESOURCES_GET.
- `src/main/java/com/erp/pages/ExportAnalyticsPage.java`: вибір ресурсів, реальний download із контролем запиту.
- `src/main/java/com/erp/fixtures/ResourceExportFixture.java`: ізольовані активний/архівований ресурси, GET snapshot, cleanup.
- `src/main/java/com/erp/utils/assertions/ResourceExportAssertions.java`: читання книги, точний заголовок/порядок, ID та рядки.
- `src/test/java/com/erp/tests/functional/resource/ResourceExcelExportApiTest.java`: три API-тести.
- `src/test/java/com/erp/tests/ui/ResourceExcelExportUiTest.java`: UI-тест.
- Підтримуваний suite `resource-excel-export.xml`; класи також зареєстровані у `regression.xml`, API у `functional.xml`, UI у `ui.xml`.

Java 21; `mvn -o test -Denv=dev -Dsuite=resource-excel-export -Dtest.output.directory=target/resource-id-dev-20261028 -Duse.database=false -Dssh.enabled=false -Dtcm.enabled=false -Dgoogle.sheets.enabled=false -Dframework.browser.channel=chrome`. Фактичні результати окремо синхронізовано в обидва TCM після перевірки, listeners публікації при цьому запуску вимкнені.

Framework suite: **142 PASS / 0 FAIL / 0 SKIP**, включно з **RegressionSuiteCompletenessTest#allRunnableErpTestsAreRegisteredInRegressionSuite — PASS**. Перша sandbox-спроба була інфраструктурною: loopback заборонено, локальні HTTP сервери framework не запустилися. Повтор із дозволеним loopback успішний. [Фінальний framework TestNG](resource-id-framework-testng.xml), [історична sandbox-спроба](resource-id-framework-sandbox-attempt-testng.xml). Python-скрипти пройшли `py_compile`; `git diff --check` для змінених наявних файлів успішний. Повна ERP-регресія не запускалася: зміна тестового покриття одного read-only експорту, суміжна регресія включена в сценарії вище.

## Ревізії SUT

- **tk:** прочитана гілка `codex/planerka`, HEAD `6a68b563ff5365ac38b79e34ad2c56f1e898ae7b`. `git fetch origin` успішний. `origin/development` відсутня, SHA для неї немає; робоче дерево має локальні зміни. Оновлення/перемикання не виконувалося. Свіжість локального коду щодо запитаної `development` не підтверджена.
- **tk-ui:** прочитана гілка `codex/planerka`, HEAD `06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9`. Fetch успішний. `origin/development` відсутня, SHA для неї немає; робоче дерево має локальні зміни. Оновлення/перемикання не виконувалося. Свіжість локального коду щодо запитаної `development` не підтверджена.
- **erp-auto-test:** HEAD до змін `5979bd05b487f429c3b3f6881ffd944f7eeeb972`; робоче дерево містило сторонні зміни, які збережено.

Прочитані контракти: ExportDbController#exportResources, ExportDbFacade#createSheetResources; tk-ui ExportAnalyticsPage.tsx і exportAnalytics.ts. У локальному backend коді колонки ID немає; розгорнутий dev має іншу реалізацію з `Ідентифікатор`. Висновок про dev спирається на його фактичні XLSX.

## Cleanup

**PASS.** Створені тільки чотири ресурси **6249, 6250, 6251, 6252**. API cleanup для 6249/6250 та UI cleanup для 6251/6252 завершилися успішно, повторний GET кожного підтвердив `active=false`. Архівовані записи закономірно залишаються в глобальному експорті; це погоджений механізм cleanup ресурсів. Локації, області видимості, залишки, користувачі та сторонні записи не змінювалися. [Машинний підсумок та діагностика](resource-id-20261028-results.json).

## TCM

Обидва TCM: project 1, REQ-RES-EXPORT-ID / AC-01, чотири ACTIVE автоматизовані кейси зі стабільними TC ID та зв'язками з методами. Вимоги не переписано під `Ідентифікатор`.

- **Production:** [вимога/AC і кейси](http://tcm.lab/projects/1?feature=187); кейси [API-001](http://tcm.lab/test-cases/2250), [API-002](http://tcm.lab/test-cases/2251), [API-003](http://tcm.lab/test-cases/2252), [UI-001](http://tcm.lab/test-cases/2253); [прогін 237](http://tcm.lab/test-runs/237). Вимоги, документація, поля/зв'язки кейсів, чотири результати та кінцеві executionStatus повторно прочитані й перевірені. [Readback вимог/кейсів](resource-id-20261028-tcm-prod-readback.json), [readback прогону](resource-id-20261028-tcm-prod-run.json).
- **Local:** endpoint **http://localhost:18100**, [вимога/AC і кейси](http://localhost:18100/projects/1?feature=182); кейси [API-001](http://localhost:18100/test-cases/2159), [API-002](http://localhost:18100/test-cases/2160), [API-003](http://localhost:18100/test-cases/2161), [UI-001](http://localhost:18100/test-cases/2162); [прогін 298](http://localhost:18100/test-runs/298). Документація, AC, кейси, статуси й середовище dev повторно прочитані й звірені. [Sync/readback](resource-id-20261028-tcm-local-sync.json), [прогін/readback](resource-id-20261028-tcm-local-run.json).

MCP `tcm-ai` налаштований на порт 8100, тому для local використано прямий AI API на правильному 18100. Локальний AI import повертає 405; використано штатний `/api/autotest/runs`. Початковий fallback повертав 500 `TestPlan not found` через створення нового плану в незавершеній зовнішній транзакції й читання його з REQUIRES_NEW. Штатний preflight `/api/autotest/suites/ac/888` зберіг план до імпорту й усунув блокування без зміни сервера. Скрізь використано той самий remoteRunId; фактично створено один перевірений прогін у кожному TCM, історію збережено. [Повний payload фактичного виконання](resource-id-20261028-run-payload.json).

## Докази

- [TestNG feature run](resource-id-dev-testng.xml).
- [Підсумок, configuration/cleanup і діагностика XLSX](resource-id-20261028-results.json).
- Каталог `resource-id-20261028-evidence/`: оригінальні API/UI XLSX і ключові UI PNG.
- Allure: `target/resource-id-dev-20261028/allure-results/` містить результати, API steps, початкові JSON-відповіді й cleanup attachments.

Дефект оформлено в підсумковій відповіді в чаті: відтворення через UI, Expected `ID`, Actual `Ідентифікатор`, вплив — невідповідність точній назві колонки в погодженій вимозі. Продуктовий код не редагувався.

