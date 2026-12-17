# Експорт ресурсів — прийнятий заголовок «Ідентифікатор»

Дата: 2026-10-28, Europe/Kyiv. Роботу завершено. Стан продукту за актуальним AC-01: **PASS**.

Користувач явно прийняв назву «Ідентифікатор» як вимогу замість початкового «ID». Оновлено контракт, точні asserts, описи тестів, вимогу/AC та чотири кейси в обох TCM. REQ-RES-EXPORT-ID, AC-01 і TC ID збережено. Початкові FAIL за старою вимогою залишено в [історичному звіті](resource-id-20261028-report.md) та прогонах production 237 / local 298; новий прогін має окремий remoteRunId `resource-id-accepted-dev-20261028-r1`.

## Перевірка

ERP **dev**: frontend `https://dev.cukerochka.sbs`, backend `https://dev.cukerochka.sbs/server`; фактичні URL перевірено в конфігурації та виконаних запитах. Production ERP не запускався. TestNG 2026-10-28 12:08–12:09: **4 PASS / 0 FAIL / 0 SKIP**, configuration failures: **0**.

AC-01: перша колонка має точний заголовок `Ідентифікатор`, значення відповідає ресурсу цього рядка.

- **TC-RES-XLS-ID-API-001 → ResourceExcelExportApiTest#idIsFirstColumnAndLegacyHeadersArePreserved → PASS.** HTTP 200, XLSX, аркуш «Словник ресурсів», A1=Ідентифікатор, точний порядок усіх десяти колонок. [Файл](resource-id-accepted-20261028-evidence/TC-RES-XLS-ID-API-001.xlsx).
- **TC-RES-XLS-ID-API-002 → ResourceExcelExportApiTest#idsMatchResourcesAndDoNotShiftMetadata → PASS.** Java assert пройшов перевірку заголовка й усіх рядків: **5667** позитивних непорожніх унікальних ID; точні рядки активного **6253** й архівованого **6254**, назви/одиниці/категорії, заповнені властивості та порожні клітинки, статуси. Повторні GET обох ресурсів не показали змін. [Файл](resource-id-accepted-20261028-evidence/TC-RES-XLS-ID-API-002.xlsx).
- **TC-RES-XLS-ID-API-003 → ResourceExcelExportApiTest#anonymousCannotDownloadResourceIds → PASS.** Неавторизований запит відхилено, Content-Disposition відсутній, контрольні ресурси незмінні. Суміжна регресія захисту каталогу.
- **TC-RES-XLS-ID-UI-001 → ResourceExcelExportUiTest#resourcesDownloadHasIdAsFirstColumn → PASS.** Реальні UI-дії: Експорт даних → Ресурси (Довідник) → Експорт в Excel. GET без query/body, HTTP 200, завантажений файл перевірено повними Java asserts: заголовки, **5669** унікальних непорожніх ID та точні рядки власних ресурсів **6255/6256**. Повторні GET незмінні. [Файл](resource-id-accepted-20261028-evidence/TC-RES-XLS-ID-UI-001.xlsx), [вибір типу](resource-id-accepted-20261028-evidence/TC-RES-XLS-ID-UI-001-selected.png), [фінальний стан](resource-id-accepted-20261028-evidence/TC-RES-XLS-ID-UI-001-final.png).

Різниця на два рядки між API та UI пояснюється створенням двох UI-ресурсів після API-класу. Архівовані записи включені до глобального експорту.

Суміжна регресія охоплює дев'ять старих колонок, метадані, порожні значення, активність, унікальність ID, незмінність даних та автентифікацію. Невиконаних перевірок погодженого AC немає. Порожній глобальний каталог, повна рольова матриця, інші типи експорту й повна ERP-регресія поза scope [плану](../../RESOURCE_EXCEL_ID_TEST_PLAN.md). Відповідність кожного глобального ID окремому GET не перевірялася; відповідність ID звірено для ізольованих контрольних ресурсів, непорожність/унікальність — для всіх рядків. Ризик конкурентної мутації відсутній для зміни заголовка read-only експорту.

## Framework і cleanup

Framework suite: **142 PASS / 0 FAIL / 0 SKIP**. `RegressionSuiteCompletenessTest#allRunnableErpTestsAreRegisteredInRegressionSuite` — **PASS**. [Framework TestNG](resource-id-accepted-20261028-framework-testng.xml). Python-скрипти пройшли py_compile; staged diff — git diff --check.

Cleanup: **PASS**, усі створені ресурси **6253, 6254, 6255, 6256** архівовано, повторні GET підтвердили `active=false`. Обидва cleanup hooks завершилися успішно; чужі дані, локації та залишки не змінювалися. [Підсумок, cleanup і додаткова перевірка XLSX](resource-id-accepted-20261028-results.json), [TestNG feature run](resource-id-accepted-20261028-testng.xml). Allure збережено в `target/resource-id-accepted-dev-20261028-r1/allure-results/`.

## Синхронізація TCM

Production TCM `http://tcm.lab`, project 1:

- [REQ-RES-EXPORT-ID / AC-01 і кейси](http://tcm.lab/projects/1?feature=187).
- Кейси [API-001](http://tcm.lab/test-cases/2250), [API-002](http://tcm.lab/test-cases/2251), [API-003](http://tcm.lab/test-cases/2252), [UI-001](http://tcm.lab/test-cases/2253).
- Новий [прогін 238](http://tcm.lab/test-runs/238): **4 PASS**, ERP environment=dev. [Readback вимоги/кейсів](resource-id-accepted-20261028-tcm-prod-sync.json), [прогін і кінцеві статуси кейсів](resource-id-accepted-20261028-tcm-prod-run.json).

Dev/local TCM `http://localhost:18100`, project 1:

- [REQ-RES-EXPORT-ID / AC-01 і кейси](http://localhost:18100/projects/1?feature=182).
- Кейси [API-001](http://localhost:18100/test-cases/2159), [API-002](http://localhost:18100/test-cases/2160), [API-003](http://localhost:18100/test-cases/2161), [UI-001](http://localhost:18100/test-cases/2162).
- Новий [прогін 299](http://localhost:18100/test-runs/299): **4 PASS**, ERP environment=dev. [Readback вимоги/кейсів](resource-id-accepted-20261028-tcm-local-sync.json), [прогін і статуси кейсів](resource-id-accepted-20261028-tcm-local-run.json).

В обох TCM повторно прочитано й звірено документацію, AC, поля/automation-зв'язки кейсів, результати й кінцеві executionStatus=PASS. Немає unmatched/outOfScope. Фактичний [payload](resource-id-accepted-20261028-run-payload.json) зберігає нові timestamps. Старі прогони не переписувалися.

## Коміт

`7bb124f7c2da1fab89dfd9e6dcc0533765571b06` — `test: cover resource Excel identifier column`.

Закомічено 13 файлів: API endpoint, UI download helper, fixture/assertions, три API-тести й один UI-тест, suite і реєстрації functional/ui/regression, актуальний план та скрипти синхронізації/збереження доказів. У спільних змінених файлах закомічено лише фрагменти цього завдання через окремий index patch; сторонні зміни збережені в робочому дереві. Результати й файли цього звіту збережені локально в docs/audits; вони не входять у коміт тестів.

Продуктовий код не редагувався; фікс у SUT не потрібний за новим погодженим контрактом. Для оновлення контракту та ретесту не використовували локальний SUT як доказ розгорнутого стану. Деталі прочитаних раніше ревізій і неможливості оновити development збережені в історичному звіті.
