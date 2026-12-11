# Зміна в Excel виробництва й розбирання — dev, 2 грудня 2026

ERP `dev` за адресою `https://dev.cukerochka.sbs`. Перевірка доступності сторінки повернула HTTP 200. Контракт описано у [REQ-MFG-XLSX-SHIFT](../../../REQ-MFG-XLSX-SHIFT.md). Застосовано Java 21.

## Покриття

**Підсумок dev-03 — 5/5 AC підтверджено.** 10 PASS, 0 FAIL, 0 SKIP, 0 збоїв конфігурації. [Рядки Excel, результати TestNG та скриншоти](shift-export-dev-03-results.md)

- AC-01 — журнал виробництва, `TC-MFG-XLSX-SHIFT-API-001` → `productionJournalExportsHistoricalShift` і `TC-MFG-XLSX-SHIFT-UI-001` → `productionDownloadMatchesVisibleShift`.
- AC-02 — журнал розбирання, `TC-MFG-XLSX-SHIFT-API-002` → `disassemblyJournalExportsHistoricalShift` і `TC-MFG-XLSX-SHIFT-UI-002` → `disassemblyDownloadMatchesVisibleShift`.
- AC-03 — аналітичний аркуш «Вироблено», `TC-MFG-XLSX-SHIFT-API-003` → `producedAnalyticsRepeatsShiftForEveryOutput` і `TC-MFG-XLSX-SHIFT-UI-003` → `producedAnalyticsDownloadsSelectedPeriod`.
- AC-04 — аналітичний аркуш «Розібрано», `TC-MFG-XLSX-SHIFT-API-004` → `disassembledAnalyticsRepeatsShiftForEveryOutput` і `TC-MFG-XLSX-SHIFT-UI-004` → `disassembledAnalyticsDownloadsSelectedPeriod`.
- AC-05 — обидва аркуші повного вивантаження, `TC-MFG-XLSX-SHIFT-API-005` → `fullAnalyticsExportHasBothShiftAwareSheets` і `TC-MFG-XLSX-SHIFT-UI-005` → `fullAnalyticsDownloadContainsBothWorksheets`.

Записи готуються в динамічній локації від імені ADMIN. Фікстура повторно читає довідник і записи після зміни імені та чисельності з 4 на 9. Контрольні записи без зміни та поза вибраним днем дозволяють перевірити порожні клітинки і період. Перевірка файлів порівнює рядки за бізнес-колонками, партіями та виходами. Журнал розбирання має один рядок предмета розбирання на запис. Аналітичний аркуш розбирання має рядок для кожного вихідного компонента. API додатково звіряє стан записів і запасів до та після завантаження.

Окрема перевірка перегонів для цього контракту не потрібна. Експорт читає збережені значення. Послідовна зміна довідника і повторне читання перевіряють залежність від історичної копії. Суміжний набір `disassemble-excel-export` перевіряє фільтри і раніше погоджені правила доступу.

## Ревізії SUT

- Backend `tk` — робоча гілка `codex/planerka`, HEAD `6a68b563ff5365ac38b79e34ad2c56f1e898ae7b`. Fetch успішний. Отримано й прочитано `forgejo/develop` `279ed5287620fc38907c2b1efe492baab46dff9a`. Локальний `develop` відставав на 349 комітів без власних комітів. Поточний checkout містив зміни і три коміти поза Forgejo develop. Реалізацію колонок знайдено в коміті `6b068d24bdbe8db80bdd9460f927f91a80d2c44a`. [Forgejo backend](https://forgejo.faita.army/CandyShop/candyshop-backend.git)
- Frontend `tk-ui` — робоча гілка `codex/planerka`, HEAD `06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9`. Fetch успішний. Отримано й прочитано `forgejo/develop` `317617b5ccf4cb1a35a26bf75a525ae481943bc3`. Локальний `develop` відставав на 445 комітів без власних комітів. Поточний checkout містив зміни і чотири коміти поза Forgejo develop. [Forgejo frontend](https://forgejo.faita.army/CandyShop/candyshop-frontend.git)

Через незбережені зміни обидві ревізії прочитано через `git show` і `git grep` із remote-tracking ref. Для розгорнутого середовища джерелом доказів є відповіді API, XLSX і браузерні сценарії.

## Збірка

Перший запуск на JDK 25 виявив помилку оголошення Allure-анотації та проблему з обробкою Lombok для тестів. Анотацію перенесено на тестові методи, повторні спроби використовували JDK 21. Початковий прогін фреймворку на Java 21 зупинився через імпорт `GrantScopeKind` у сторонньому `InventoryEventUiTest`. Після появи виправленого імпорту збірка основного набору зупинилася на відсутньому методі `row(String)` у `InventoryExpandedCommentsUiTest`. Для ізоляції прогону створено копію POM у `target/shift-export-isolated`, яка виключає з компіляції ці два сторонні файли. Підтримувані TestNG suite XML беруться з робочого дерева.

Перший прогін, який дійшов до ERP (`dev-02`), мав 10 SKIP, два збої підготовки та два збої cleanup. API редагування повертає нову версію зміни, тоді як початкова фікстура шукала попередній ID. У cleanup API відмовився видаляти єдину зміну на локації. Записи видалено, а локації архівовано з повторним GET. Версії змін залишилися на архівованих локаціях. У повторі фікстура бере ID з відповіді PUT і створює окрему зміну, яка залишається на ізольованій локації після архівації. Перевірка Excel фіксує саме бізнес-поля історичної копії.

## TCM

До запуску через AI API прочитано наявний `REQ-MFG-DIS` та виконано пошук за ключовими словами. Спільний контракт для п’яти Excel створено як дочірню вимогу `REQ-MFG-XLSX-SHIFT` під `REQ-MFG`. Поточні MCP-конектори налаштовані на інші адреси, тому використано погоджені AI API. GET підтвердив документ, п’ять AC, десять автоматизованих кейсів і зв’язки. [Production TCM, вимога №208](http://tcm.local/api/ai/projects/1/features/REQ-MFG-XLSX-SHIFT) · [Stage TCM, вимога №124](http://localhost:18100/api/ai/projects/1/features/REQ-MFG-XLSX-SHIFT)

Повторний GET прогонів і кейсів в обох TCM підтвердив `COMPLETED`, середовище ERP `dev` і статус PASS усіх десяти кейсів. У прогонах доступний повний перелік кейсів. [Production, прогін 453](http://tcm.local/test-runs/453) · [Stage, прогін 150](http://localhost:18100/test-runs/150)

## Суміжна регресія розбирання

`disassemble-excel-export` — 4 PASS, 0 FAIL, 0 SKIP, 0 збоїв конфігурації. Експорт із фільтрами локації, предмета й періоду зберіг дробову кількість, категорію й багаторядкові примітки. Перевірено право читання власної локації та ізоляцію негативних запитів до чужої локації, включно зі змішаними ID. Обидві процедури cleanup пройшли. [Результати суміжної регресії](shift-export-regression-results.md)

У production TCM імпортовано й повторно прочитано результати чотирьох наявних кейсів. У stage TCM відновлено попередньо погоджений AC-03 і чотири кейси `REQ-MFG-DIS` зі стабільними ID через підтримуваний скрипт. Повторне читання підтвердило всі чотири PASS. [Production, прогін 455](http://tcm.local/test-runs/455) · [Stage, прогін 154](http://localhost:18100/test-runs/154)

## Фреймворк

`framework` — 191 PASS, 0 FAIL, 0 SKIP. `RegressionSuiteCompletenessTest.allRunnableErpTestsAreRegisteredInRegressionSuite` — PASS. Стандартний набір виконано з доступом до локальних HTTP mock-серверів. Попередній запуск у sandbox зупинився на loopback і був перерваний.

## Cleanup

У `dev-03` обидва cleanup PASS. Видалено власні записи, використані зміни і надходження, деактивовано техкарти та ресурси. Повторні GET підтвердили архівування локацій API 14794–14797 та UI 14807, 14808, 14809 і 14811. Контрольна зміна залишається на кожній архівованій робочій локації відповідно до правила API про останню зміну.
