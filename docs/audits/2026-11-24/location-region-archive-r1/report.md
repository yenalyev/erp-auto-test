# Регіони локації та перевірки перед архівуванням — dev

Дата: 24.11.2026, Europe/Kyiv. ERP: https://dev.cukerochka.sbs; backend https://dev.cukerochka.sbs/server. Production ERP не використовувався.

**Актуальне рішення від 24.11.2026:** користувач погодив поточні тексти та дії діалогу; розбіжність №2 знята й не переноситься в Jira. Залишається один продуктовий дефект — відсутні регіони одержувача без MEMBER/LOCATION. Нові очікування й ретест: [погоджений діалог](dialog-accepted.md).

Актуальний підсумок: **14 PASS / 2 FAIL / 0 SKIP** за 16 TC; UI-005 пройшов окремо за новим контрактом у [прогоні 454](http://localhost:18100/test-runs/454). Framework після оновлення — 157 PASS, cleanup підтверджено. [Заключна перевірка TCM](dialog-accepted-stage-final-verification.md).

Історичні результати до цього уточнення за 16 TC: **13 PASS / 3 FAIL / 0 SKIP**. Параметризовані перевірки: 19 PASS / 3 FAIL; це зведення покриття двох початкових прогонів, не окремий прогін. Суміжна регресія локацій: 3 PASS. Framework: 157 PASS, включно з RegressionSuiteCompletenessTest. Історичні прогони не переписувалися.

**Стан роботи агента: частково виконано.** Погоджене тестування, автотести, докази, cleanup і stage TCM завершено. Production TCM заблоковано DNS; непогоджені питання та межі перевірок перелічено нижче. Фіча не оголошується повністю перевіреною.

## Тести та виконання

- [API-тести](../../../../src/test/java/com/erp/tests/functional/storage/StorageRegionArchiveTest.java), [UI-тести](../../../../src/test/java/com/erp/tests/ui/StorageRegionArchiveUiTest.java).
- [Fixture з динамічними ID і cleanup readback](../../../../src/main/java/com/erp/fixtures/StorageRegionArchiveFixture.java), [Page Object](../../../../src/main/java/com/erp/pages/StorageRegionArchivePage.java).
- [Погоджений контракт і план TC](../../../REQ-LOC-REGION-ARCHIVE.md), [джерела та відкриті питання](source-review.md), [докази й TestNG XML](evidence-index.md).
- Підтримуваний suite `location-region-archive` включає фічу та StorageDeactivationTest; класи також зареєстровано у storage-regions/regression, UI-клас — у ui.
- Початковий `mvn -o test -Denv=dev -Dsuite=location-region-archive` із `use.database=false`, `ssh.enabled=false`, `suite.artifact.sweep=false`, `tcm.enabled=false`, `google.sheets.enabled=false`, `framework.browser.channel=chrome`: **23 виконання, 18 PASS / 5 FAIL / 0 SKIP**, configuration failures=0. [XML](location-region-archive-dev-r1/testng-results.xml).
- Чотири початкові FAIL спричинили тестові помилки: читач мав лише locations.view без права location.read на target; UI-локатор has помилково повторював scope картки всередині рядка. Їх виправлено. Один FAIL відповідав тодішньому текстовому контракту діалогу; пізніше користувач явно погодив поточний UI.
- Ретест `mvn -o surefire:test -Dtest=...` виконав шість змінених/нових сценаріїв: **4 PASS / 2 FAIL / 0 SKIP**, configuration failures=0. [XML](location-region-archive-dev-r2/testng-results.xml). Через -Dtest listeners suite не публікували результат; його імпортовано явно після перевірки XML/Allure.
- Для ретесту взято класи успішної Maven-компіляції; змінені Page Object і два тестові класи перекомпільовано `javac --release 21 -proc:none` з classpath поточного Maven dependency:build-classpath. Після фінальних змін framework повторно запущено на цих класах: **157 PASS / 0 FAIL / 0 SKIP**. [XML](location-region-archive-framework-postfix/testng-results.xml).
- Перший framework запуск у sandbox був перерваний після заборони локального HTTP bind. Успішні наступні запуски відбулися з доступом до локальних сокетів; неповний запуск не зарахований як PASS.

## Покриття AC → TC → автотест → результат

- **AC-01 — частково PASS, дефект.** API-001 → allRolesAreDeduplicatedAndPaginated: PASS, усі три ролі в одному рядку, два режими, сторінки size=1, сторонній регіон виключено. UI-001 → cardShowsMergedRolesModeAndNavigableRegion: PASS після виправлення локатора, реальний клік на регіон. API-009 → recipientOnlyRegionsAreListedBeforeAndAfterArchive: FAIL, [] замість двох регіонів. UI-007 → recipientOnlyRegionIsVisibleInCard: FAIL, рядок одержувача відсутній. [Докази ретесту](evidence-index.md#location-region-archive-dev-r2).
- **AC-02 — частково PASS.** UI-002 → emptyAndArchivedCardsKeepRegionSection: PASS, точний порожній стан та список архівованої локації. API-003 → explicitAndDefaultKeepPreserveArchivedMemberships: PASS у двох параметрах. Перевірка архівованого одержувача без інших ролей у API-009 не дійшла до архівування через початковий дефект списку; цей край не підтверджено.
- **AC-03 — PASS для показу та Cancel усіх входів.** UI-003 → everyManualEntryShowsRegionsAndCancelDoesNotMutate: п'ять PASS — картка, список, ієрархія, закриття точки, архівування екіпажу при закритті точки. Список регіонів/ролі показаний до мутації; Cancel зберігає active=true та точні membership snapshots. Submit двох режимів виконано з картки в UI-004; окремий submit кожного режиму з кожного іншого входу не дублювали.
- **AC-04 — PASS у перевірених сценаріях.** API-002 → unenrollAllIsPersistedAuditedAndNotRestored та UI-004 → bothUiChoicesPersistAndUnarchiveDoesNotRestoreRemovedLinks: PASS, MEMBER/LOCATION видалені з обох регіонів, active=false, контрольні зв'язки та одержувач не змінені. API-008 → concurrentArchivesDoNotLoseUnrelatedMemberships: PASS, два реальні одночасні архівування спільного регіону, клієнтські інтервали перекриваються, контроль збережений.
- **AC-05 — PASS.** API-003: KEEP_ALL і legacy без query зберігають точні зв'язки; API-007 → noRegionsArchivesNormally: порожній список і звичайне архівування; UI-004: реальний KEEP_ALL та GET після UI дії. Три суміжні TC-STR-006/007/008 також PASS.
- **AC-06 — PASS на API.** API-004 → activeChildBlocksArchiveWithoutChangingRegions і API-005 → stockBlocksArchiveWithoutChangingRegions: точний 400 і повідомлення, active=true, membership snapshots незмінні; залишок 3 і всі складські рядки незмінні. Відображення цих двох помилок на UI не запускалося окремо.
- **AC-07 — PASS на API.** API-002 читає історію обох регіонів; записи містять ім'я локації та STORAGE_ARCHIVED. JSON історії збережено в доказах. Окремий UI-перегляд історії не виконувався.
- **AC-08 — PASS.** API-002 та UI-004: реальне розархівування, повторний GET active=true і відсутні прибрані зв'язки; KEEP_ALL зберігає попередні зв'язки.
- **AC-09 — PASS після виправлення передумови.** API-006 → readerCanReadButCannotArchiveOrUnenroll: ізольований actor locations.view + LOCATION location.read на власну target, locations.manage=false; effective permissions перевірено, GET картки=200, GET регіонів=200. Обидва archive scope та прямі DELETE MEMBER/LOCATION=403, стан незмінний. UI-006 → readerSeesRegionsWithoutMutationActions: PASS, регіони видно, архівування/додавання/вилучення відсутні.
- **AC-10 — первісний FAIL за старим контрактом; поточний UI погоджено користувачем.** UI-005 → archiveDialogUsesAgreedQuestionAndActionLabels оновлено під нові AC-04/05/10, зі збереженням стабільного TC ID. Попередні screenshot, XML та прогін 451 збережено. [Новий ретест](dialog-accepted.md).

Повні ідентифікатори наведено у [REQ/TC](../../../REQ-LOC-REGION-ARCHIVE.md); префікси API/ UI вище означають TC-LRA-API-/TC-LRA-UI-.

## Дефект 1: одержувач без MEMBER/LOCATION не бачить своїх регіонів у картці

Кроки:

1. ADMIN створює власну локацію та регіони FULL_ACCESS і REGIONS, де вона recipientStorage.
2. Не додає її як MEMBER або LOCATION.
3. Виконує GET /storages/{id}/regions і відкриває картку локації.

Expected: обидва регіони повертаються; UI показує назви-посилання, режими та роль «Одержувач».

Actual: API повертає content=[]; UI не показує рядок регіону (count=0). Вплив: адміністратор не бачить всі регіони, а перед архівуванням може не побачити роль одержувача. Це дефект списку, незалежний від відкритого питання А про дозвіл архівування.

Доказ: TC-LRA-API-009 і TC-LRA-UI-007, [ретест](location-region-archive-dev-r2/testng-results.xml), [скріншоти та індекс](evidence-index.md). За кодом SQL відбирає регіони лише за MEMBER/LOCATION і виводить RECIPIENT лише разом із LOCATION; див. [джерела](source-review.md).

## Історична розбіжність 2: поточний діалог погоджено, дефект знято

Рішення користувача: «Тексти та дії діалогу архівування локації не відповідають критеріям приймання - залишаємо як є». Отже нижче наведено початкові кроки й очікування лише для історії; Jira-дефект за ними не потрібен. Чинний контракт — радіовибір і одна кнопка «Архівувати».

Кроки:

1. Створити локацію-учасника двох регіонів.
2. Відкрити її картку та натиснути «Архівувати».

Expected: «Локація входить до регіонів. Прибрати її з них?»; дії «Прибрати й архівувати», «Архівувати без змін у регіонах», «Скасувати».

Actual: заголовок «Архівувати локацію?», інший опис, радіовибір «Залишити в регіонах»/«Виключити з усіх регіонів» та одна кнопка «Архівувати». Вплив: обидва бізнес-режими працюють, але явний UI-контракт AC-10 не виконано. Доказ: TC-LRA-UI-005, [початковий XML](location-region-archive-dev-r1/testng-results.xml), [screenshot](evidence-index.md).

## Cleanup та ізоляція

В обох dev-прогонах **усі cleanup hooks PASS**, configuration failures і SKIP відсутні. Кожен fixture видаляє тільки власні створені регіони, потім архівує свої локації від дітей до батьків. Для кожного region ID повторний GET=404; для кожної локації повторний GET підтверджує active=false. Списки перевірених ID прикріплені як Cleanup verified IDs до Allure та скопійовані в [докази](evidence-index.md).

Ізольований ресурс зі stock-сценарію обнулено при cleanup та деактивовано. Тестові actors деактивовані через UserFixture; scoped grants не давали locations.manage. Сторонні дані не видалялися, масового sweep немає. Контрольні локації/учасники/одержувачі перевірено до cleanup.

## TCM

- Stage: [вимога з 10 AC](http://localhost:18100/projects/1?feature=197), [16 автоматизованих кейсів](http://localhost:18100/test-cases/by-test-id/TC-LRA-API-001). У [readback](stage-contract-readback.md) перевірено документацію, тексти AC, зв'язки, automation=true і API/UI IDs.
- Основний [прогін 451](http://localhost:18100/test-runs/451): 14 агрегованих TC, 9 PASS / 5 FAIL; чотири FAIL початкової тестової підготовки залишено в історії. [Перевірений імпорт](location-region-archive-dev-r1-stage-run-verified.md).
- Суміжна [регресія 452](http://localhost:18100/test-runs/452): 3 PASS, [readback](location-region-archive-dev-r1-regression-stage-run-verified.md).
- Окремий [ретест 453](http://localhost:18100/test-runs/453): 4 PASS / 2 FAIL, [readback](location-region-archive-dev-r2-stage-run-verified.md). На момент цього ретесту статуси 16 кейсів: 13 PASS / 3 FAIL; [історична перевірка](stage-final-verification.md). Після погодження діалогу UI-005 — PASS у новому прогоні 454; актуальні статуси 14 PASS / 2 FAIL. Старі прогони лишаються без змін.
- AI import повернув 405; використано підтримуваний `/api/autotest/runs` після GET suite scope. Перевіряються unmatched/outOfScope, environment=dev, run items та executionStatus кожного TC.
- Production TCM `http://tcm.local`, project 1: **DNS getaddrinfo failed**, у тому числі поза sandbox. REQ/AC/TC та жоден прогін у production не синхронізовані; payload і [скрипт](../../../../scripts/sync_tcm_location_region_archive.py) збережено для повторення після відновлення DNS. Не використано старий MCP endpoint `http://tcm.lab`.

## Неперевірені частини й умова продовження

Питання А–Д лишаються непогодженими. Реалізовано KEEP_ALL/UNENROLL_ALL, одержувач зберігається; автоматичне архівування Файти використовує KEEP_ALL; вибору окремих регіонів немає. За кодом прямий доступ із картки А до Б означає, що користувачі Б бачать А. Живий доступ, історичні назви документів і запуск синхронізації Файти не тестувалися. Деталі та точні SHA/результати fetch — у [source-review](source-review.md).

Не перевірені конкурентне додавання нового зв'язку під час архівування, перекриття саме транзакцій БД та архівований RECIPIENT-only край, який заблокований дефектом списку. Повну ERP-регресію не запускали; scope суміжної регресії — життєвий цикл локації.

Для завершення production TCM синхронізації потрібне відновлення резолвінгу tcm.local. Для повного продуктового ретесту — виправлення дефекту списку одержувача й погодження відкритих рішень; продуктовий код цим завданням не змінювався.
