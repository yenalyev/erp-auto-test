# Excel історії обладнання — dev — 28.10.2026

Статус роботи агента: **завершено з виявленим дефектом**. Стан продукту: **AC6 FAIL**, фіча не готова за всіма погодженими критеріями. За останнім фактичним результатом кожного з 9 перевірених кейсів: **8 PASS, 1 FAIL, 0 SKIP**. Вимоги користувача від 28.10.2026; ERP `https://dev.cukerochka.sbs`, backend `/server`. Production ERP не тестувалася.

## Контракт і ревізії

- Backend checkout: `codex/planerka`, HEAD `6a68b563ff5365ac38b79e34ad2c56f1e898ae7b`; frontend checkout: `codex/planerka`, HEAD `06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9`. Обидва мають сторонні незбережені зміни, тому checkout/merge не виконані.
- `git fetch origin` успішний в обох. Після уточнення користувача виправлено `development` → `develop` у `.cursor/rules/sut-no-modify.mdc` і `.agents/skills/test-feature/SKILL.md`.
- Прочитаний актуальний backend через `git show origin/develop`: `7d3a16ed3d81e82db95c231c71ef43e49a09eebc`; локальна develop має 0 власних комітів і відстає на 3. Прочитаний frontend origin/develop: `787b0a24a264a344173f922b2cdd8515a0bc6dd0`; локальна develop має 0 власних комітів і відстає на 4. Робочі файли SUT не змінено. Ревізія розгорнутого dev не встановлена з локального Git.
- Підтверджений клієнтський GET: `/api/v1/equipment/history/export?parentStorageId=P&fromDate=YYYY-MM-DD&toDate=YYYY-MM-DD`. JSON використовує `/api/v1/equipment/history` з тими самими фільтрами. XLSX має 7 колонок; дата в Europe/Kyiv, `dd.MM.yyyy HH:mm`.
- UI: окремі equipment/resource кнопки; JSON обладнання — непагінований список, таблиця має групування дат і date jump bar. Умовна перевірка всіх сторінок не застосовується до поточного UI.
- Користувач уточнив, що окремої специфікації змішаного payload немає. Повторений scalar `parentStorageId=P&parentStorageId=C` є діагностикою; не зараховується як PASS/FAIL погодженого контракту змішаного запиту.
- Експорт читає історію й не змінює спільні залишки, резерви чи номери: окремого конкурентного тесту не потрібно. Два переміщення в arrange сценарію 028 виконуються послідовно.

## Фактичне покриття AC користувача

- **AC1 PASS** → TCM AC-12 → TC-HIST-TABS-UI-023/024/028 → `parentSubtreeEquipmentScopeAndExportAvailability`, `parentLocationEquipmentExcelContainsOnlyParent`, `equipmentExportUsesHistoricalOperationLocation`. Реальні API/UI XLSX, сім полів. У фінальному 028 накладна підготовлена підтримуваним Invoice API; непорожні invoice/comment звірені в обох файлах із JSON. Докази: `equipment-history-excel-dev-20261028-03-evidence/historical-location-equipment-{api,ui}.xlsx` та `.rows.json`.
- **AC2 PASS** → AC-12/13 → 023/024/028. Точне multiset-порівняння всіх рядків XLSX із JSON та контроль видимих рядків; без пропусків, дублів і ресурсних рядків. У поточному UI пагінації немає, тому умовний багатосторінковий сценарій не застосовується.
- **AC3 PASS** → AC-13 → 024 → `parentLocationEquipmentExcelContainsOnlyParent`. JSON/UI/API XLSX/UI Download містять лише P, рівно 1 операцію; A/B/D/C виключені. Докази: `equipment-history-excel-dev-20261028-01-evidence/location-equipment-{api,ui}.xlsx` та `.rows.json`.
- **AC4 PASS** → AC-12 → 023 → `parentSubtreeEquipmentScopeAndExportAvailability`. Browser export передає лише parentStorageId=P і період; рівно 4 P/A/B/D без C. Effective permissions P/A/B/D підтверджені. Докази: `equipment-history-excel-dev-20261028-02-evidence/subtree-equipment-{api,ui}.xlsx` та `.rows.json`; первинний скрін таблиці `equipment-history-excel-dev-20261028-01-evidence/2fef63ed-faa0-406a-b36e-370c4a5b574c-attachment.png`.
- **AC5 PASS** → AC-13 → 024/028 → `equipmentExportUsesHistoricalOperationLocation`. Повторний GET підтвердив поточні місця після A→C/C→A. У дозволеній A рівно три події: ADDED/SENT вихідного обладнання і RECEIVED вхідного. Сторонні ADDED/SENT C виключені, попри поточне місце вхідного обладнання в A. Докази фінального 028: JSON `equipment-history-excel-dev-20261028-03-evidence/f7dd7f6d-9495-4c54-9805-57c117f29503-attachment.json`, API/UI XLSX та скріншоти того самого прогону.
- **AC6 FAIL** → AC-16 → 027 → `equipmentExportEnforcesPermissionsAndRequestedLocations`, регресія 009/011 PASS. Resource-only дає 403; UI без equipment.read приховує таб, без inventory.history.read забороняє маршрут. Прямі заборонені A/D/C дають **200 замість 403**, кожен файл має лише заголовки. Витоку рядків у цих контрольних запитах не виявлено. Змішаний формат не визначено: повторений scalar повернув 200, але це лише діагностика, не підтверджений PASS/FAIL цієї частини AC.
- **AC7 PASS** → AC-14/15 → 025/026 → `emptyEquipmentPeriodDownloadsHeadersOnly`, `equipmentExcelShowsLoadingAndGenerationError`. Порожні JSON/UI/API XLSX/UI Download; сім заголовків без операцій. При затриманому equipment export — disabled «Генерація файлу...», після контрольованого HTTP503 — видимий toast і доступна кнопка. HTTP503 у 026 інжектований лише для UI-перевірки; окремі реальні 503 під час cleanup описані нижче.
- **AC8 PASS** → AC-12/AC-10 → 023/021. Ресурсний Download окремий; позитивний P=7 без equipment-маркерів. Workspace і період збережені після round trip між табами.

Сім AC підтверджено; AC6 має доведений дефект і неформалізовану частину щодо змішаного payload. Повної відповідності фічі всім AC не оголошено.

## Дефект: заборонена локація повертає XLSX замість 403

Пріоритет P2, функціональне порушення API-контракту, без доведеного витоку даних.

1. ADMIN створює P → A/B, A → D та сторонню C; по операції обладнання на кожній.
2. Ізольованому користувачу без ADMIN надати LOCATION equipment.read лише на P; підтвердити відсутність effective permissions A/D/C. Позитивний експорт P містить одну операцію.
3. Тим самим користувачем виконати GET `/server/api/v1/equipment/history/export?parentStorageId=<A|D|C>&fromDate=2026-10-28&toDate=2026-10-29`.

Expected: **403**, оскільки запитана локація поза дозволеною областю.

Actual: **200**, валідний XLSX із заголовками без операцій. Відтворено для A=5624, D=5627, C=5626 у першому прогоні. Докази: TC-027 у `equipment-history-excel-dev-20261028-01-testng.xml`, три `Forbidden equipment export response` XLSX і статуси в `equipment-history-excel-dev-20261028-01-evidence/safe-attachment-index.json`.

Причина за прочитаним origin/develop: `EquipmentController.export` перевіряє наявність будь-якого equipment.read, а `EquipmentFacade.exportRelocationHistoryByStorages` делегує фільтрацію списку без окремої відмови для запитаного забороненого parentStorageId. Фільтрація дає порожній список, який успішно експортується. Це пояснення коду узгоджується з фактичною dev-відповіддю; продуктовий код не змінено.

## Автотести й запуск

Розширено `OperationHistoryTabsAccessUiTest`, P/C тепер є динамічними незалежними root-локаціями, без прихованого `getOwner1StorageId`. Клас уже зареєстрований у `ui`, `operation-history-tabs`, `regression`. Додано підтримуваний domain suite `operation-history-equipment-export`, доповнено `operation-history-export` та runner.

- Фінальний `equipment-history-excel-framework-20261028-04`: **142 PASS, 0 FAIL, 0 SKIP**, `RegressionSuiteCompletenessTest#allRunnableErpTestsAreRegisteredInRegressionSuite` PASS; configuration failures відсутні. Попередні framework-прогони 01/02/03 також 142 PASS; їхні XML збережено.
- `equipment-history-excel-dev-20261028-01`: **7 PASS, 2 FAIL, 0 SKIP**; додатково **1 configuration failure cleanupAccessData**. TC-027 — дефект продукту. TC-028 — помилка тесту (очікувався інший коментар) та cleanup, який приховав первинну помилку; XLSX після переміщень тоді не було перевірено. Реальні HTTP503 `no available server` перервали очищення. Власні помилки виправлено, первинні результати не змінено.
- `equipment-history-excel-dev-20261028-02`: **1 PASS (023), 1 FAIL (028), 0 SKIP**; configuration failures відсутні, cleanup PASS. 028 зупинився на підготовці: асинхронна накладна не з’явилась за 45 секунд. Одноразова діагностика підтримуваного Invoice API для власного transfer26807 повернула 200 PDF, 122052 bytes, exists=true (`equipment-history-excel-invoice-probe.json`). Підготовку переведено на цей API, бізнес-assert не послаблено.
- `equipment-history-excel-dev-20261028-03`: **1 PASS (028), 0 FAIL, 0 SKIP**, configuration failures відсутні; cleanup PASS. Перевірено історичну локацію, три очікувані операції, непорожні коментар/номер накладної, JSON/UI/API XLSX/UI Download.
- Підсумок за останнім результатом кожного кейсу: 009/011/021/023/024/025/026/028 PASS, 027 FAIL. Незмінний продуктовий FAIL 027 повторно не запускався. Повна ERP-регресія не потрібна; виконано цільову фічу та регресію прав/ресурсного експорту.

## Cleanup і TCM

**Cleanup завершено й підтверджено readback.** Для першого прогону: 11 користувачів disabled, grants=0; 7 ресурсів inactive; 9 локацій inactive, inventory rows=0; 6 одиниць обладнання видалено, 2 RETIRED. Усі 35 створених сутностей перевірено за точним ownership-manifest зі збережених успішних POST, без збереження паролів. Докази: `equipment-history-excel-cleanup-manifest.json`, `equipment-history-excel-cleanup-recovery.json`.

Користувач явно погодив RETIRED і збереження незмінного аудиту після автоматичного блокування цього кроку. У 028 FINISHED-переміщення й початкові отримання переміщених одиниць збережено; самі одиниці RETIRED, локації архівовані. Аналогічний погоджений cleanup наступних ретестів підтверджено fixture-GET і PASS усіх lifecycle-методів; safe cleanup attachments збережено у evidence-каталогах прогонів 02/03. Первинний cleanup FAIL збережений у TestNG і TCM; публікація дозволена лише після перевірки recovery усіх ID саме цього прогону. Guard без recovery, як і раніше, блокує публікацію.

Production TCM `http://tcm.lab`, project 1: feature DB 183, оновлено AC-12, додано AC-13–16, оновлено TC-023, додано TC-024–028. Документація, AC, кейси та automation IDs повторно прочитані й збігаються. Local TCM `http://localhost:18100`, project 1: feature DB 178, 16 AC та 28 кейсів синхронізовано й перевірено; файл `equipment-history-excel-tcm-local-sync.json`. MCP `tcm-ai` налаштований на 8100, тому для local використано AI API строго 18100.

Вимоги й кейси: [production feature183](http://tcm.lab/projects/1?feature=183), [local feature178](http://localhost:18100/projects/1?feature=178). Змінені кейси production: [023](http://tcm.lab/test-cases/2208), [024](http://tcm.lab/test-cases/2254), [025](http://tcm.lab/test-cases/2255), [026](http://tcm.lab/test-cases/2256), [027](http://tcm.lab/test-cases/2257), [028](http://tcm.lab/test-cases/2258). Local: [023](http://localhost:18100/test-cases/2117), [024](http://localhost:18100/test-cases/2163), [025](http://localhost:18100/test-cases/2164), [026](http://localhost:18100/test-cases/2165), [027](http://localhost:18100/test-cases/2166), [028](http://localhost:18100/test-cases/2167).

Прогони production: [239 — 7 PASS/2 FAIL](http://tcm.lab/test-runs/239), [240 — 1 PASS/1 FAIL](http://tcm.lab/test-runs/240), [241 — фінальний PASS028](http://tcm.lab/test-runs/241). Local: [300 — 7 PASS/2 FAIL](http://localhost:18100/test-runs/300), [301 — 1 PASS/1 FAIL](http://localhost:18100/test-runs/301), [302 — фінальний PASS028](http://localhost:18100/test-runs/302). Усі три виконання в обох TCM повторно прочитані: COMPLETED, environment=dev, точні статуси збігаються з TestNG; unmatched/outOfScope відсутні. Історичні прогони 27.10 не змінено. Несинхронізованих вимог, кейсів або результатів цього виклику немає.

Фінальні readback вимог/кейcів: `equipment-history-excel-tcm-prod-final-readback.json`, `equipment-history-excel-tcm-local-final-readback.json`; readback кожного прогону — `equipment-history-excel-dev-20261028-0{1,2,3}-tcm-{prod,local}-run.json`. Останні статуси змінених кейсів в обох TCM: 023/024/025/026/028 PASS, 027 FAIL.

У фінальному 028 власна накладна **56501** присутня в рядку SENT обох XLSX; у ADDED без накладної та RECEIVED без згенерованого номера клітинки порожні, як у JSON. Після завершення кожного з трьох прогонів збережено погоджену незмінну історію двох переміщених одиниць; разом 6 власних одиниць RETIRED і 6 FINISHED-переміщень із receipt anchors, решта відстежених активів очищена/архівована. Для прогону 03 обидві cleanup-fixture та історичний cleanup мають PASS; конфігураційних збоїв немає.
