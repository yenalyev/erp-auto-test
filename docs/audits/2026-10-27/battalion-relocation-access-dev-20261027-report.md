# Комірник — відкриття «Видати/Отримати» на батальйоні

Дата: 27.10.2026, Europe/Kyiv. ERP: **dev**, `https://dev.cukerochka.sbs/server`.
Предмет уточнено користувачем: 403 при відкритті розділу, а не при збереженні.
Додатково користувач підтвердив: дочірні склади доступні **лише з SUBTREE**.

## Висновок

**403 не відтворився** у трьох перевірених конфігураціях стандартного комірника.
Фінал: **2 PASS / 1 FAIL / 0 SKIP**, configuration failures **0**.
Знайдено окремий дефект: LOCATION лише на батальйоні розкриває переміщення дочірнього складу.
Початковий дефект не оголошено виправленим: точні гранти, батальйон і версія початкового інциденту невідомі.

## Перевірки

- `TC-BAT-REL-001` — **FAIL**. «Керівник локації» + «Екіпажі: облік», обидві LOCATION тільки на батальйоні. Відкриття, вкладки «Отримано»/«Видано», підсумки, ізоляція стороннього батальйону і незмінність залишків пройшли. У «В дорозі» API та UI показали зайве дочірнє переміщення.
- `TC-BAT-REL-002` — **PASS**. Ті самі ролі SUBTREE, `storageKinds=[LOCATION]`; склад доступний, екіпаж і точка поза областю грантів. Перевірено три вкладки й точні контрольні записи.
- `TC-BAT-REL-003` — **PASS**. Ті самі ролі SUBTREE без обмеження типів; склад, екіпаж і точка в області грантів. Перевірено три вкладки й контрольні записи.

В API відтворено UI scope: `senderIds`/`receiverIds` обраного батальйону та стани відповідної вкладки.
Є позитивні контролі власних відправлення, отримання й операції «В дорозі», окрема дочірня операція та сторонній батальйон.
Сторонні API-запити журналу й підсумків відхилено 403; це очікувана негативна перевірка, не 403 під час відкриття дозволеної сторінки.
Браузерні запити відкриття і перемикання вкладок не мали HTTP >=400.
Залишки всіх локацій порівняно до та після читання.

Автотест: [BattalionRelocationAccessUiTest](../../../src/test/java/com/erp/tests/ui/BattalionRelocationAccessUiTest.java).
Вимоги: [REQ-WMS-006 / AC-17](../../REQ-BAT-REL-ACCESS.md).
Suite: `battalion-relocation-access`; клас також у `relocations` і `regression`.

## Дефект: LOCATION батальйону розкриває переміщення дочірнього складу

Пріоритет: HIGH, вплив — порушення погодженого обмеження видимості переміщень.

1. Створити батальйон P, дочірній склад A і незалежну локацію C; додати окремі переміщення P→C та A→C у стані CREATED.
2. Надати користувачу лише дві ролі «Керівник локації» та «Екіпажі: облік» з LOCATION на P, без SUBTREE та грантів на A.
3. Увійти цим користувачем, обрати P і через sidebar відкрити «Видати/Отримати», вкладку «В дорозі».
4. Порівняти API `GET /relocations?states=CREATED&states=CANCELLED&senderIds=P&receiverIds=P` із UI.

**Expected:** лише дозволене переміщення P→C. A→C доступне лише з SUBTREE.

**Actual:** HTTP 200 і два рядки, включно з A→C. У прогоні P=5430, A=5431: дозволений ID=26395, зайвий ID=26398. UI показує маркери `TC-BAT-REL-001-active` і `TC-BAT-REL-001-child`.

Докази: [API query та відповідь](battalion-relocation-access-dev-20261027-03-evidence/TC-BAT-REL-001-api.md), [скрін вкладки](battalion-relocation-access-dev-20261027-03-evidence/f74a64da-5a1d-45bd-961a-ad6de7b783e2-attachment.png), [фактичний TestNG](battalion-relocation-access-dev-20261027-03-evidence/testng-results.xml), [результати й індекс скріншотів](battalion-relocation-access-dev-20261027-03-results.json).

Локальний код `tk/.../facade/RelocationFacade.java`, `augmentStoragesWithHierarchy` → `augmentStoragesWithChildren`, розширює senderIds/receiverIds через `getSubStoragesIncluding`. Це відповідає спостереженому ефекту; версію розгорнутого backend не звірено. `tk` і `tk-ui` не змінювалися.

## Виконання та історія

- `...dev-20261027-01`: компіляція зупинилася через іншу паралельну зміну — тестові класи виробництва з'явилися раніше за їх fixture. ERP-тести не виконувались, TCM run не вигадувався.
- `...dev-20261027-02`: **1 PASS, 0 FAIL, 2 SKIP** методів; **4 configuration failures**. Помилка власного cleanup: DELETE внутрішнього CREATED переміщення повертав 400 «Це переміщення вже не можна редагувати чи видалити». Наступні два методи були пропущені. [Історичний TestNG](battalion-relocation-access-dev-20261027-02-evidence/testng-results.xml), [дані](battalion-relocation-access-dev-20261027-02-results.json).
- `...dev-20261027-03`: після виправлення cleanup весь набір виконався, **2 PASS, 1 FAIL, 0 SKIP**, три cleanupScenario і retryCleanup — PASS. Невідоме очікування LOCATION уточнено користувачем; assert збережено, продуктову помилку не обходили.
- Framework: перший запуск **117 PASS / 1 FAIL** через відсутність двох інших класів у regression під час паралельної роботи; другий **118 PASS**; після зміни cleanup фінальний **121 PASS / 0 FAIL / 0 SKIP**, зокрема `RegressionSuiteCompletenessTest`. [Фінальний framework TestNG](battalion-relocation-framework-20261027-03-testng.xml). Початкові [01](battalion-relocation-framework-20261027-01-testng.xml) і [02](battalion-relocation-framework-20261027-02-testng.xml) збережені.

Запуск: `scripts/run_battalion_relocation_access_dev.ps1 -RunId battalion-relocation-access-dev-20261027-03`.
Framework: той самий runner з `-Suite framework -RunId battalion-relocation-framework-20261027-03`.
DB, SSH, масовий orphan sweep і зовнішні suite-listeners публікації вимкнено; результати синхронізовано явно після читання TestNG/Allure.

## Cleanup

Попередній прогін: [7 точних ID з успішних POST](battalion-relocation-access-dev-20261027-02-cleanup-manifest.json); [recovery SUCCESS](battalion-relocation-access-dev-20261027-02-cleanup-recovery.json). Усі 7 локацій мають active=false і порожні залишки, користувач деактивований, гранти відкликані, ресурс деактивований з GET-перевіркою. П'ять внутрішніх переміщень завершено.

Фінальний прогін: [облік створених артефактів](battalion-relocation-access-dev-20261027-03-owned-artifacts.json) — 21 локація, 3 ресурси, 3 користувачі, 15 переміщень. Хуки прибрали залишки, архівували локації з повторним GET, деактивували користувачів і відкликали гранти, деактивували ресурси. Cleanup PASS у всіх методах; незавершених переміщень не залишено. Історія 15 FINISHED переміщень лишається в архівованих тестових локаціях: внутрішні CREATED/FINISHED не підтримують DELETE. Сторонні дані не змінювалися.

## TCM

Оновлено існуючу `REQ-WMS-006`, додано стабільний `AC-17`, кейси `TC-BAT-REL-001…003`, automation=true і посилання на runnable Java-клас. Читання після запису перевірило зв'язки, статуси та FAIL-причину.

- Production TCM: [REQ/AC](http://tcm.lab/features/31/detail); [001](http://tcm.lab/test-cases/2218), [002](http://tcm.lab/test-cases/2219), [003](http://tcm.lab/test-cases/2220); [фінальний dev run 204](http://tcm.lab/test-runs/204), [історичний dev run 203](http://tcm.lab/test-runs/203).
- Local TCM, **18100**: [REQ/AC](http://localhost:18100/features/31/detail); [001](http://localhost:18100/test-cases/2121), [002](http://localhost:18100/test-cases/2122), [003](http://localhost:18100/test-cases/2123); [фінальний dev run 265](http://localhost:18100/test-runs/265), [історичний dev run 264](http://localhost:18100/test-runs/264).

Фактичні статуси фінальних прогонів: FAIL/PASS/PASS. Немає unmatched або outOfScope. В обох TCM environment=dev; production ERP не тестувалася.
Повторне читання: [production REQ/AC/кейси](battalion-relocation-access-dev-20261027-production-verified.json), [production run](battalion-relocation-access-dev-20261027-03-prod-tcm.json), [local run](battalion-relocation-access-dev-20261027-03-local-tcm.json).
TCM import зберігає `errorMessage` лише для FAIL/BLOCKED; причини історичних SKIP та cleanup додатково записано в документації вимоги й цьому звіті, статуси не підмінялися.

## Межі

Не перевірялись точні права початкового користувача, початковий батальйон та production ERP. Створення/збереження видачі чи отримання не є предметом цього запиту; переміщення для контролів підготував ADMIN. Повну ERP-регресію не запускали; виконано цільову рольову регресію та framework.
