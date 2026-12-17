# Довідник ресурсів — назви з накладних, 2026-11-26

Прогін `resource-invoice-names-dev-20261126` на ERP dev. UI — `https://dev.cukerochka.sbs`, API — `https://dev.cukerochka.sbs/server`. Під час попереднього прогону обидві назви були в підказці, але не відображалися в картці через олівець. [Попередній звіт](../../2026-11-25/resource-invoice-names-r1/accepted-contract-r2-report.md).

## Картка після перезавантаження

**Дефект на dev не відтворився.** Ресурс мав дві назви з накладних. Обидві були видимі в підказці, у картці через олівець і в тій самій картці після перезавантаження. У сусідній картці цих назв не було. [Підказка](<resource-invoice-names-dev-20261126/TC-RES-INAMES-UI-005 _ назви у tooltip перед відкриттям картки-15efd54c-afab-40ba-ae37-0e6ba895cd42-attachment.png>) · [Після відкриття](<resource-invoice-names-dev-20261126/TC-RES-INAMES-UI-005 _ картка після відкриття-d40aa34a-30fc-4c49-a854-55e3513f911e-attachment.png>) · [Після перезавантаження](<resource-invoice-names-dev-20261126/TC-RES-INAMES-UI-005 _ картка після перезавантаження-e9076fc3-b673-4779-9e81-e920f807ef8a-attachment.png>).

## Довідник і пошук

Основний набір завершився з **8 PASS, 0 FAIL, 0 SKIP**, без помилок конфігурації. Суміжний набір сортування завершився з **3 PASS, 0 FAIL, 0 SKIP**. [TestNG фічі](resource-invoice-names-dev-20261126-testng-results.xml) · [Allure та докази](resource-invoice-names-dev-20261126-evidence.md) · [TestNG сортування](adjacent-testng-results.xml).

- **AC-01 — PASS.** `TC-RES-INAMES-UI-001` / `namesHaveDottedUnderlineAndCompleteTooltip` підтвердив нижнє пунктирне підкреслення та обидві назви в підказці. Контрольний ресурс без назв не мав підказки.
- **AC-02 — PASS.** `TC-RES-INAMES-API-001/002` / `globalSearchReturnsCanonicalAndAccountingMatches`, `scopedSearchPreservesVisibilityAndPagination` і `TC-RES-INAMES-UI-002/004` підтвердили пошук за назвою ресурсу та накладної, незалежність від регістру і відсутність дублів рядка.
- **AC-03 — PASS.** `TC-RES-INAMES-UI-002/003/004` / `aliasOnlySearchShowsSmallHighlightedSubtitle`, `aliasSubtitleShowsMatchingInvoiceNames`, `canonicalNameMatchSuppressesInvoiceSubtitle` підтвердили дрібний підпис `У накладній:` з таким самим підсвічуванням збігу. Підпис зникає, якщо збіг є в назві ресурсу або пошук очищено.
- **AC-04 — PASS.** `TC-RES-INAMES-UI-005` / `resourceCardDisplaysInvoiceNamesAfterReload` підтвердив обидві назви після відкриття і перезавантаження.
- **AC-05 — PASS.** `TC-RES-INAMES-API-002/003` / `scopedSearchPreservesVisibilityAndPagination`, `anonymousCannotReadInvoiceAliases` підтвердили ізоляцію локації, пагінацію і заборону анонімного доступу. Повторне читання не виявило змін у даних ресурсів або прив'язках.

## Очищення даних

16 повторних перевірок підтвердили видалення 10 власних прив'язок і двох областей видимості (`313`, `314`), а також архівацію восьми ресурсів і шести локацій. Обидві конфігураційні перевірки очищення в наборі сортування пройшли. [Докази очищення](resource-invoice-names-dev-20261126-evidence.md) · [TestNG сортування](adjacent-testng-results.xml).

## TCM

В обох середовищах оновлено й перечитано вимогу, п'ять критеріїв приймання та вісім кейсів. Окремий прогін прив'язано до ERP dev. Після імпорту звірено всі вісім статусів PASS.

- Production · [Вимога й кейси](http://tcm.local/projects/1?feature=204) · [Прогін 398](http://tcm.local/test-runs/398) · [Readback](resource-invoice-names-dev-20261126-tcm-production-run.json).
- Stage · [Вимога й кейси](http://localhost:18100/projects/1?feature=201) · [Прогін 494](http://localhost:18100/test-runs/494) · [Readback](resource-invoice-names-dev-20261126-tcm-stage-run.json).

## Контракт і зміна тесту

`TC-RES-INAMES-UI-005` звіряє всі тестові назви в підказці, відкриває той самий ресурс олівцем, перевіряє адресу картки й видимість кожної назви після відкриття та після перезавантаження. Контрольна картка без назв не показує чужих назв. Після перевірки повторний GET звіряє дані ресурсів та прив'язки. Контракт підпису зберігає погоджену 25 листопада необов'язковість лапок. [Вимоги](../../../REQ-RES-INVOICE-NAMES.md) · [UI-тести](../../../../src/test/java/com/erp/tests/ui/ResourceInvoiceNamesUiTest.java) · [API-тести](../../../../src/test/java/com/erp/tests/functional/resource/ResourceInvoiceNamesApiTest.java).

Перевірка стосується читання й відображення. Прогін не змінює запаси й не перевіряє одночасне редагування прив'язок.

## Ревізії Forgejo

- Backend. `git fetch` успішно отримав `forgejo/develop` на `a1ab0e774a4c4a090f912806429356e1245384de`. Прочитано цей ref. Локальна `develop` відставала на 243 коміти й не мала власних. Робоче дерево `codex/planerka` на `6a68b563ff5365ac38b79e34ad2c56f1e898ae7b` мало локальні зміни. Коміт `ee3dae88` додає назви з накладних у відповідь ресурсу за ID. [Backend Forgejo](https://forgejo.faita.army/CandyShop/candyshop-backend.git).
- Frontend. `git fetch` успішно отримав `forgejo/develop` на `b174579ba2e4d60681a1e2eec6f042f2eda99c7b`. Прочитано цей ref. Локальна `develop` відставала на 339 комітів і не мала власних. Робоче дерево `codex/planerka` на `06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9` мало локальні зміни. Коміт `a631bddf` показує назви у формі редагування ресурсу. [Frontend Forgejo](https://forgejo.faita.army/CandyShop/candyshop-frontend.git).

Обидва checkout залишено на їхніх робочих гілках через наявні локальні зміни. Поведінку розгортання визначають результати прогону dev.

## Компіляція

Основний код тестового фреймворку скомпільовано на JDK 21. Перший `testCompile` завершився чотирма помилками в трьох сторонніх UI-класах, які викликали тоді відсутній `OperationHistoryPage.filterUsedOperations(String)`. Класи підтримуваних наборів `resource-invoice-names` і `framework` окремо скомпільовано `javac --release 21` на поточних основних класах і протестовано через Surefire. Для раннього запуску суміжного набору `resource-modified-sort` використано локальні класи попередньої збірки. [Перший лог компіляції](../../../../target/resource-invoice-names-dev-20261126-compile.log) · [Цільова компіляція](../../../../target/resource-invoice-names-dev-20261126/focused-compile-r2.log).

Коли метод історії операцій з'явився в робочому дереві, повторено повний `testCompile`. Збірка зупинилася в сторонньому `OrderFreeStockUiTest.java:59` через передачу `Page.GetByTextOptions` у `Locator.getByText`, який очікує `Locator.GetByTextOptions`. [Лог повторної компіляції](../../../../target/resource-invoice-names-dev-20261126/compile-retry.log).

## Framework

**160 PASS, 0 FAIL, 0 SKIP**, без помилок конфігурації. `RegressionSuiteCompletenessTest` пройшов. Перший запуск мав помилки відкриття локальних HTTP-серверів у sandbox. Повторний запуск із доступом до loopback пройшов. [Framework TestNG](framework-testng-results.xml).
