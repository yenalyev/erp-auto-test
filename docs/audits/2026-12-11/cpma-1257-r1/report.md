# CPMA-1257 — повторна перевірка Excel-експорту техкарт

11 грудня 2026, Europe/Kyiv. ERP: [dev](https://dev.cukerochka.sbs), фактичний API endpoint `https://dev.cukerochka.sbs/server`. Production ERP не тестувався. Джерело бізнес-контракту — опис користувача та [REQ-MFG-XLSX-TECH-MAPS](../../../REQ-MFG-XLSX-TECH-MAPS.md).

## Результат фічі

**6 PASS, 1 FAIL, 0 SKIP; configuration failures — 0.** Підтверджено один продуктовий дефект AC-02. Раніше зафіксований дефект батьківської локації більше не відтворюється в обох шарах. [Фактичні результати, XLSX і скріншоти](dev-r2/results.md) · [TestNG XML](dev-r2/surefire-reports/testng-results.xml).

Використано чинний підтримуваний suite `tech-map-excel-export`: чотири API та три UI методи. Дублі кейсів і тестів не створювались. Класи зареєстровані у `regression.xml`, `technological-maps.xml`; UI-клас також у `ui.xml`.

## AC → кейс → метод → результат і доказ

- **AC-01 — PASS.** `TC-TM-XLSX-UI-001` → `TechMapExcelExportUiTest#techMapsButtonDownloadsFilteredWorkbook`. Кнопка доступна у справжньому UI; Playwright отримав завантаження, прочитано аркуш і точні рядки відфільтрованої карти. [Скріншот кнопки та всіх застосованих фільтрів](dev-r2/allure-results/83ad0a8b-e10d-429e-ac2e-d323a070647a-attachment.png).
- **AC-02 — FAIL у частині попередніх архівних версій.** `TC-TM-XLSX-API-001` → `exportsExactRowsForFiltersAndEmptyResult` — PASS: назва, продукт, сировина, категорія, хештег, тип і статус у ризик-орієнтованих комбінаціях; порожні вибірки містять заголовки. `TC-TM-XLSX-API-003` → `scopedReaderCanExportOwnLocationOnly` — PASS: власна локація дає точний XLSX, стороння та глобальний експорт без права дають 403 без вкладення. [Результати](dev-r2/results.md).
- **AC-02, ієрархія — PASS.** `TC-TM-XLSX-API-002` → `parentLocationExportsSameMatchesAsList` і `TC-TM-XLSX-UI-002` → `parentLocationDownloadsVisibleChildTechMap`. Для API parent `15910`, child `15911`, visible map `6064`: список і XLSX узгоджені. Окремий UI workspace також експортує видиму карту нащадка. Контрольна карта поза ієрархією не потрапила у файл. [Результати і доказ GET](dev-r2/results.md).
- **AC-02, історична версія — FAIL.** `TC-TM-XLSX-API-004` → `exportsArchivedVersionShownByList`. У локації `15911` карта `tm-xlsx-ded80d13-history` після зміни виходу 2 → 4 має попередню версію `6069` та нову `6070`. GET архівного списку показує `6069`, а Excel із тим самим фільтром містить лише дев’ять заголовків, без обох очікуваних рядків. [Порожній оригінальний XLSX](dev-r2/allure-results/48398284-4253-4edf-b693-8352165af6f8-attachment.xlsx) · [assert та GET списку](dev-r2/results.md).
- **AC-03 — PASS на контрольних картах.** `TC-TM-XLSX-UI-003` → `dataExportUsesSameWorkbookContract`: реальні завантаження з «Техкарти» та «Експорт даних → Технологічні карти», однакові рядки спільної карти; глобальний файл містить власні контрольні карти трьох типів та обох статусів. Обидва endpoints у прочитаному backend викликають `TechnologicalMapExportService#export`. [Докази UI та файли](dev-r2/results.md).
- **AC-04 — PASS на підготовлених даних.** `TC-TM-XLSX-API-001`, `TC-TM-XLSX-UI-001`, `TC-TM-XLSX-UI-003` → перевірки `TechMapExcelAssertions#rows/assertRows`. Аркуш `Тех_карти`, дев’ять заголовків у заданому порядку, ID/назва карти, три українські типи, два статуси, ресурс, одиниця, кількість, Вхід/Вихід, назви двох альтернатив однієї групи та порожні групи звичайних складових. Перевірено дроби 1.5/0.25/0.75 і кілька виходів 2/3, точну кратність рядків. Після експорту повторні GET підтвердили незмінність власних карт. [Рядки та XLSX](dev-r2/results.md).

Не виконувались окрема вибірка понад 500 карт, legacy-карти без входів/виходів, усі можливі перестановки фільтрів і новий вибір кількох workspace одночасно. Це межі перевірки, а не PASS для неперевірених сценаріїв. Окремий конкурентний сценарій не потрібен: експорт читає рецепти й не змінює спільні залишки, резерви або лічильники.

## Дефект архівних версій

Очікування не змінювалося: файл повинен містити карти, показані списком із тими самими фільтрами. У свіжому backend `TechnologicalMapExportService#writeSheet` примусово встановлює `latestVersionOnly(true)` і для `isActive=false`. Це пояснює відсутність попередньої версії в XLSX. Сам по собі код не доводить розгортання: фактичну розбіжність підтверджено окремим dev-прогоном. Assert очікуваних рядків залишається FAIL; продуктовий код не виправлявся.

## Повторне отримання коду з Forgejo

Перша спроба fetch у sandbox не могла відкрити `.git/FETCH_HEAD`. Повторний fetch з дозволеним доступом успішний для обох точних Forgejo remotes; обидва checkout мають локальні зміни й тому не перемикалися та не оновлювалися. Читання — через `git show` / `git grep forgejo/develop`.

- **Backend:** `https://forgejo.faita.army/CandyShop/candyshop-backend.git`, remote `forgejo`, отримана гілка `develop`, SHA **`e0ed89f984c3005af2e25e75f5ce85c4adeb91fd`**; прочитано цей SHA. Робоча гілка `codex/planerka`, HEAD `6a68b563ff5365ac38b79e34ad2c56f1e898ae7b`, дерево не чисте. Локальна `develop` `eee9e8ca9b1d5ddb8ca1730bfe1d551e9bf1c22a`: 0 унікальних, 439 відсутніх комітів порівняно з отриманим ref. `export()` вже викликає `augmentWithHierarchy`, як і список; попередній дефект ієрархії пройшов ретест на dev.
- **Frontend:** `https://forgejo.faita.army/CandyShop/candyshop-frontend.git`, remote `forgejo`, отримана гілка `develop`, SHA **`dd5c25366ae0f34b63e82fbbc4475259c5819f87`**; прочитано цей SHA. Робоча гілка `codex/planerka`, HEAD `06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9`, дерево не чисте. Локальна `develop` `3d7bbc089eb320b8918e7a43f79492023f13a836`: 0 унікальних, 547 відсутніх комітів. `exportToExcel` передає `storageIds`, name/productTerm/ingredientTerm/isActive/type/tags/categoryIds у filtered endpoint.

Прочитано backend `ExportDbController`, `TechnologicalMapExportService`, `TechnologicalMapFacade`; frontend `useTechnologicalMapsList`, сторінку списку та export API. SUT робочі файли, локальні коміти й URL remotes збережено.

## Запуски та перевірки тестового коду

- **Фіча, dev-r2:** 6 PASS / 1 FAIL / 0 SKIP; без configuration failures. Ключі запуску: `-Denv=dev -Dsuite=tech-map-excel-export -Dtcm.enabled=false -Dtcm.outbox.only=true -Dsuite.artifact.sweep=false`; окремі каталоги Surefire/Allure та outbox. Payload публікації звірено з фактичними статусами TestNG та listener outbox.
- **Суміжна регресія, `resource-excel-export`:** 4 PASS / 0 FAIL / 0 SKIP; configuration failures — 0. Перевірено спільну сторінку «Експорт даних», точність ресурсних ID, заголовки та права. Попереднє дублювання ID зі звіту 4 грудня не відтворилося цими тестами. [Результати і докази](adjacent/results.md).
- **Framework:** 191 PASS / 0 FAIL / 0 SKIP. `RegressionSuiteCompletenessTest#allRunnableErpTestsAreRegisteredInRegressionSuite` — PASS. Локальні HTTP-фікстури виконано з дозволеним loopback; попередження cleanup у framework стосуються штучних відповідей тестів. [TestNG XML](framework/surefire-reports/testng-results.xml) · [Maven log](framework/maven.log).
- **Початкова спроба dev-r1:** 0 PASS / 0 продуктових FAIL / 7 SKIP; шість configuration failures через sandbox DNS/Playwright. До ERP дані не створювалися. Збережено окремо, результатом фічі не підміняє dev-r2. [Докази блокування](dev-r1/results.md).
- У `TechMapExcelAssertions#rows` додано збереження оригінальних XLSX до Allure перед парсингом. Збережено 20 XLSX/PNG вкладень основного прогону. Додано повторювані скрипти звіту й TCM sync; бізнесові assert не послаблено.

## Cleanup

Обидва `cleanupExportData` — PASS; вкладення обох fixture мають `errors=[]`. API-дані: локації `15910–15913`, ресурси `17833–17837`, карти `6064–6070` включно з версіями. UI-дані: локації `15914–15917`, ресурси `17838–17842`, карти `6071–6075`. Архівацію власних карт/ресурсів/локацій перевірено повторним GET; власні категорії видалено та перевірено відсутність у списку. Доступи тимчасового читача відкликано, користувача деактивовано, сесію ролі відновлено. Обидва cleanup суміжних ресурсних тестів — PASS. Сторонні або невідомі ID не очищалися; suite sweep вимкнено.

## TCM

Конектори налаштовано на застарілі адреси (`http://tcm.lab`, `http://localhost:8100`), тому використано AI API саме `http://tcm.local` та `http://localhost:18100`, project 1. Read-only preview підтвердив наявні стабільні REQ/AC/TC ID та 7 кейсів у кожному TCM. Автоматична перевірка спершу відхилила запис; після підтвердження явного дозволу в наданому користувачем скілі повтор дозволено.

В обох TCM оновлено й повторно прочитано вимогу, 4 AC та 7 автоматизованих кейсів. Імпортовано той самий фактичний ERP dev-прогін із `remoteRunId=cpma-1257-dev-20261211-r2`. Для кожного TCM підтверджено `matched=7`, порожні `unmatched/outOfScope`, `environment=dev`, усі сім статусів у run items та executionStatus кейсів. Дубльованих прогонів цього виконання не створювалось.

- **Production:** [вимога і кейси](http://tcm.local/features/211) · [прогін 554](http://tcm.local/test-runs/554) · [звірка визначень](tcm-production-definitions.md) · [машинний read-back прогону](cpma-1257-dev-20261211-r2-tcm-production-run.json).
- **Stage:** [вимога і кейси](http://localhost:18100/features/133) · [прогін 251](http://localhost:18100/test-runs/251) · [звірка визначень](tcm-stage-definitions.md) · [машинний read-back прогону](cpma-1257-dev-20261211-r2-tcm-stage-run.json).

### Публікація суміжної регресії

Після явного підтвердження користувача суміжний `resource-excel-export` опубліковано в обох TCM. Це фактичний ERP dev-прогін із незмінним `remoteRunId=cpma-1257-adjacent-dev-20261211-r1`: **4 PASS / 0 FAIL / 0 SKIP**. Перед імпортом payload звірено зі статусами TestNG, конфігурацією та listener outbox. Після імпорту в кожному TCM повторно прочитано run items та executionStatus усіх чотирьох кейсів: `matched=4`, `unmatched=[]`, `outOfScope=[]`, `environment=dev`, `readbackVerified=true`.

- **Production:** [прогін 555](http://tcm.local/test-runs/555) · [машинний read-back](cpma-1257-adjacent-dev-20261211-r1-tcm-production-run.json).
- **Stage:** [прогін 252](http://localhost:18100/test-runs/252) · [машинний read-back](cpma-1257-adjacent-dev-20261211-r1-tcm-stage-run.json). У stage початковий GET виявив відсутність `REQ-RES-EXPORT-ID`. Перед створенням перевірено відсутність вимоги й усіх чотирьох стабільних TC ID; додано вимогу, AC та кейси з чинного `RESOURCE_EXCEL_ID_TEST_PLAN.md` / `sync_tcm_resource_excel_id.py`, перевірено збережені поля й automation, після чого імпортовано прогін. [Вимога і кейси stage](http://localhost:18100/features/152) · [докази створення та read-back](adjacent-tcm-stage-definitions.md).

Початкове відхилення автоматичною перевіркою дозволів усунуто явним погодженням користувача. Непублікуваних результатів суміжного прогону не залишилось; ERP повторно не запускався.

## Статус роботи

Основний scope CPMA-1257 завершено: API/UI прогін, аналіз дефекту, докази, framework, cleanup, вимоги/кейси/результати в обох TCM і read-back. Стан продукту: AC-01/03/04 пройшли на покритих даних; AC-02 має підтверджений дефект, тому фіча не може вважатися повністю прийнятою.

**Роботу агента завершено:** основний та суміжний прогони, перевірки тестового коду, докази, cleanup і синхронізація обох TCM підтверджені. Продуктовий висновок залишається «виявлено дефект AC-02»: [TC-TM-XLSX-API-004](http://tcm.local/test-cases/2649) — попередня архівна версія зі списку відсутня в XLSX.
