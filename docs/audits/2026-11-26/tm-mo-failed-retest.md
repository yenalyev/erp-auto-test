# CPMA-568. Ретест падінь суміжної регресії

26.11.2026, ERP dev. Базова вибірка містить 366 тестових FAIL, 36 SKIP і 16 збоїв конфігурації. Порівняння виконується за класом, методом і параметрами. Для трьох викликів зі свіжими ID локацій та ресурсів звірено стабільні варіанти FLY_POINT, CREW і fullA2. Два перенесені тести замовлень зіставлено за ID кейсу. [Початковий аудит падінь](../2026-11-25/tm-mo-failure-audit.md) · [Аудит SKIP](../2026-11-25/tm-mo-pass-skip-audit.md) · [Поточні машинні результати та попередні докази кожного виклику](../../../target/tm-mo-failed-retest-20261126-r1/results.json).

`forgejo/develop` отримано для backend `0763440acbf03bcb6bc988c830c1de65ef1b353d` і frontend `f62c5a47124061d4020d7351e0084acbdb4a1afb`. Контракти прочитано безпосередньо з цих ревізій. Обидва робочі дерева `codex/planerka` мали локальні зміни на `6a68b563ff5365ac38b79e34ad2c56f1e898ae7b` і `06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9` відповідно. [Backend](https://forgejo.faita.army/CandyShop/candyshop-backend.git) · [Frontend](https://forgejo.faita.army/CandyShop/candyshop-frontend.git).

<!-- Початок підсумку ретесту -->

## Підсумок

Станом на 10:23 за Києвом із 366 початкових FAIL **185** мають PASS, **179** повторно мають FAIL, **0** мають SKIP, **0** без точного повтору. Вилученого звіту стосуються **2** початкові падіння.

Із 36 початкових SKIP **23** мають PASS, **13** лишилися SKIP, **0** тепер мають FAIL. Виклики з новим SKIP після початкового FAIL враховано окремо.

[Покейсовий реєстр](../../../target/tm-mo-failed-retest-20261126-r1/failure-case-index.md).

## Завершені набори ERP dev

- `production` · 9 PASS, 27 FAIL, 3 SKIP, 0 збоїв конфігурації. [TestNG](../../../target/tm-mo-failed-retest-20261126-r1/production/surefire/testng-results.xml).
- `techmaps-rbac` · 15 PASS, 40 FAIL, 2 SKIP, 1 збоїв конфігурації. [TestNG](../../../target/tm-mo-failed-retest-20261126-r1/techmaps-rbac/surefire/testng-results.xml).
- `orders-project` · 66 PASS, 49 FAIL, 25 SKIP, 1 збоїв конфігурації. [TestNG](../../../target/tm-mo-failed-retest-20261126-r1/orders-project/surefire/testng-results.xml).
- `batches-defects` · 4 PASS, 4 FAIL, 0 SKIP, 0 збоїв конфігурації. [TestNG](../../../target/tm-mo-failed-retest-20261126-r1/batches-defects/surefire/testng-results.xml).
- `plans` · 14 PASS, 3 FAIL, 0 SKIP, 0 збоїв конфігурації. [TestNG](../../../target/tm-mo-failed-retest-20261126-r1/plans/surefire/testng-results.xml).
- `analytics` · 18 PASS, 2 FAIL, 1 SKIP, 1 збоїв конфігурації. [TestNG](../../../target/tm-mo-failed-retest-20261126-r1/analytics/surefire/testng-results.xml).
- `trace-adjacent` · 26 PASS, 24 FAIL, 0 SKIP, 1 збоїв конфігурації. [TestNG](../../../target/tm-mo-failed-retest-20261126-r1/trace-adjacent/surefire/testng-results.xml).
- `inventory-movements` · 19 PASS, 47 FAIL, 0 SKIP, 0 збоїв конфігурації. [TestNG](../../../target/tm-mo-failed-retest-20261126-r1/inventory-movements/surefire/testng-results.xml).

<!-- Кінець підсумку ретесту -->

## Відтворені дефекти ERP

- **`TC-TM-ADJ-API-002` · AC-03.** Створити виготовлення, зберегти його ID, видалити й повторити прямий GET. Запис зникає з журналу, списану сировину повернуто, вихідні залишки відновлено. Прямий GET до видаленого запису повернув HTTP 500 замість очікуваного 4xx. Відтворено для запису 17028 у тестовій локації 10448. [TestNG](../../../target/tm-mo-failed-retest-20261126-r1/production/surefire/testng-results.xml).
- **`TC-INV-REVERT-API-006`.** За паралельного скасування інвентаризації очікуваний залишок 5, фактичний 8. Сусідні контрольні залишки 10 і 7 збіглися. [Результати набору](../../../target/tm-mo-failed-retest-20261126-r1/inventory-movements/allure).
- **`TC-REL-USED-009/010`.** Після створення браку на 8 одиниць ERP дозволяє зменшити пов’язане надходження з 10 до 4. В обох сценаріях залишок сторонньої партії зменшився з 10 до 6. Очікування про атомарну відмову збережено. [TestNG](../../../target/tm-mo-failed-retest-20261126-r1/inventory-movements/surefire/testng-results.xml).
- **`TC-UI-PLANEXEC-016`.** У Excel виконання виробничого плану фільтри продукту й обраних позицій очищають значення в рядках аркуша «Розбір». Базовий XLSX містить ті самі рядки з кількостями. [TestNG](../../../target/tm-mo-failed-retest-20261126-r1/plans/surefire/testng-results.xml).
- **`TC-RVW-BOM-004`.** За видачі 5 виготовлених і 5 зовнішніх одиниць BOM-декомпозиція враховує витрату сировини для 10 виготовлених. Повтор відтворив 10 замість 5 для фіксованого компонента. [TestNG](../../../target/tm-mo-failed-retest-20261126-r1/trace-adjacent/surefire/testng-results.xml).
- **`TC-SHIFT-002`.** Користувач без прив’язки до власної тестової локації отримав 200 під час створення зміни. Повтор на новій локації дав той самий результат. Створену зміну відстежено й прибрано, локацію архівовано. У бекенді перевірка створення зміни викликає перевірку `shift::create` без ID локації. [TestNG](../../../target/tm-mo-failed-retest-20261126-r1/verify-shifts-recipe-final/surefire/testng-results.xml).

## Дефекти автотестів

- **`TC-ANL-001`.** Застарілий `/production/analytic/summary` повертає 404. Перевірка використовує актуальний `/production/analytic/assembly/timeline`, вимагає 200 із порожньою вибіркою на власній локації та 401/403 для анонімного запиту. Повторний GET підтвердив архівацію локації. **PASS.** [TestNG](../../../target/tm-mo-failed-retest-20261126-r1/verify-analytics-fix/surefire/testng-results.xml).
- **`TC-DICT-003`, `TC-PRICE-UI-001`, `TC-EQU-CAT-UI-001`, `TC-ANL-UI-001/002`.** Оновлено шлях до «Персонал» і назву групи «Ресурси». Для всіх п’яти переходів додано очікування точного URL перед знімком. **5 PASS.** [TestNG](../../../target/tm-mo-failed-retest-20261126-r1/verify-ui-shifts-final/surefire/testng-results.xml).
- **`TC-ANL-002` і `TC-ANL-UI-003`.** Кейс API отримує 404, UI не знаходить посилання, бо звіт аналітики замовлень вилучено. Застарілі смоуки та маршрути прибрано з автотестів. [Вилучення backend](https://forgejo.faita.army/CandyShop/candyshop-backend/commit/8e408693) · [Вилучення frontend](https://forgejo.faita.army/CandyShop/candyshop-frontend/commit/5ebe013b).
- **Зміни та редагування виробництва.** Контроль фікстури виявив два випадки. `TC-PROD-BATCH-009` очікував наявну зміну в порожній локації. `TC-SHIFT-001` виконував DELETE без другої активної зміни, тому отримував передбачений HTTP 400. У підготовці створено власні локації та зміни. Перевірка CRUD видаляє поточну версію, зберігає контрольну зміну й повторно читає список. Перевірка редагування повторно читає дату, кількість, техкарту, номер партії та зміну. Повний набір рецептів партій і CRUD зміни дали **11 PASS**. [TestNG](../../../target/tm-mo-failed-retest-20261126-r1/verify-shifts-recipe-final/surefire/testng-results.xml).
- **Доступ до скасування замовлення.** Три негативні запити передавали порожнє тіло, через що перевірка могла закінчуватися HTTP 400 до застосування правил доступу. Додано обов’язковий коментар, залишено очікування 403 у `TC-ORD-ADMIN-006`, `TC-ORD-024`, `TC-ORD-RBAC-006`. **3 PASS.** [TestNG](../../../target/tm-mo-failed-retest-20261126-r1/verify-order-rbac-final/surefire/testng-results.xml).
- **`TC-DEF-024`.** Фікстура шукала залишок у зовнішнього одержувача, складські залишки якого ERP не веде. Запит повернення тепер використовує UUID партії з документа видачі. Повернення й списання браку підтверджено. **PASS.** [TestNG](../../../target/tm-mo-failed-retest-20261126-r1/verify-defects-final/surefire/testng-results.xml).
- **`TC-MIB-017` і `TC-MIB-UI-017`.** Зовнішнє надходження без номера тепер створює індексну партію. Для перевірки партії невідомого походження фікстура створює її інвентаризацією у власній локації та переміщує за UUID. API і UI створили брак із правильним списанням. **2 PASS.** [TestNG](../../../target/tm-mo-failed-retest-20261126-r1/verify-unknown-defects/surefire/testng-results.xml).
- **Історія та аналітика планів.** Тести історії перевіряють ресурсні картки на вкладці «Ресурси», а «Виготовлено» на вкладці «Обладнання». У тесті переходу до аналітики планів очікується точний маршрут до читання фільтрів. **3 PASS.** [TestNG](../../../target/tm-mo-failed-retest-20261126-r1/verify-history-plan-final/surefire/testng-results.xml) · [Контракт вкладок](../../REQ-OPER-HIST-TABS.md).
- **Глобальні плани.** Видалення перенесено в меню «Дії з планом». Тест відкриває меню власного плану, перевіряє DELETE та збереження виробничих планів локацій. Фільтр зведеної таблиці тепер використовує дерево категорій. Тест вибирає дві видимі категорії за ID та підтверджує логіку OR. **2 PASS.** [TestNG](../../../target/tm-mo-failed-retest-20261126-r1/verify-global-plan-ui/surefire/testng-results.xml).
- **Журнал виробництва.** Підготовка створює два виготовлення з різними датами й категоріями у власній локації. Тест працює під її керівником, застосовує категорію через поточне дерево й зіставляє результати UI з API. **8 PASS**, включно з трьома сценаріями, які раніше пропускалися через порожній журнал. [TestNG](../../../target/tm-mo-failed-retest-20261126-r1/verify-production-journal-tree/surefire/testng-results.xml).
- **Фільтри замовлень.** Два попередні методи перенесено до `OrderFiltersTest` зі збереженням `TC-ORD-032` та `TC-ORD-UI-002`. Повтор обох актуальних методів дав **2 PASS**. [TestNG](../../../target/tm-mo-failed-retest-20261126-r1/verify-order-filter-successors/surefire/testng-results.xml).

## Погоджені правила партій

26.11.2026 погоджено індексний номер для одновихідної техкарти й можливість заміни альтернативи із підбором іншої партії. Попередні FAIL `TC-UI-PROD-BATCH-001/006/008–012` були викликані старими очікуваннями. Після оновлення **12 PASS, 0 FAIL, 0 SKIP** у класі `ProductionBatchRecipeConsistencyUiTest`. Окремо перевірено, що два рецепти одного виробу зберігаються в різні партії, повтор А збільшує його партію до 2, Б лишається 1, готовий виріб збільшується на 3, сировина списується за inputs, контрольна локація зберігає залишки. [План автоматичних номерів](../../PRODUCTION_DISASSEMBLE_AUTO_BATCH_TEST_PLAN.md) · [Контракт рецепта](../../BATCH_RECIPE_CONSISTENCY_TEST_PLAN.md) · [TestNG](../../../target/tm-mo-failed-retest-20261126-r1/verify-indexed-batches/surefire/testng-results.xml).

## Невиконані перевірки й розбіжності контракту

- **Замовлення.** Блок із 25 викликів пропущено після HTTP 401 на `/users/me` тестового актора. Ізольований повтор виконав усі 25 бізнес-перевірок і дав **19 PASS, 6 FAIL, 0 SKIP**. [Повтор бронювання](../../../target/tm-mo-failed-retest-20261126-r1/verify-order-booking-login/surefire/testng-results.xml).
- **Доступ до локацій.** Два UI-кейси після пропуску через мережу пройшли підготовку на повторі й зупинилися на готовності журналу виробництва. `TC-LOC-UI-002` не дійшов до перевірки редагування після вибору workspace. У `TC-LOC-UI-003` елементи журналу не стали видимими. За цими двома результатами права редагування й перемикання ще не підтверджено. [Ретест](../../../target/tm-mo-failed-retest-20261126-r1/verify-location-ui-retry/surefire/testng-results.xml).
- **Аналітика.** Повний Excel-експорт у широкому прогоні отримав SKIP після зміни розміру вибірки між двома читаннями з 2364 до 2365. Окремий ретест після завершення інших наборів підтвердив вміст повного Excel і підсумки за одиницями виміру. **PASS.** В аналітиці підрозділів позитивний контроль за періодом був порожній. [Початок](../../../target/tm-mo-failed-retest-20261126-r1/analytics/surefire/testng-results.xml) · [Ретест Excel](../../../target/tm-mo-failed-retest-20261126-r1/verify-analytics-export-quieter/surefire/testng-results.xml).

## Перевірка фреймворку

`framework` пройшов **159/159** після виправлень, включно з `RegressionSuiteCompletenessTest`. [TestNG](../../../target/tm-mo-failed-retest-20261126-r1/framework-journal-tree/surefire/testng-results.xml).

## Прибирання й TCM

Для першого прогону змін GET підтвердив відсутність активної версії 304, активну версію 305 видалено з HTTP 200. ERP відхилила видалення останніх змін 306 і 310. Власні локації 10422 та 10566 архівовано, повторний GET підтвердив `active=false`. [Прибирання змін](../../../target/tm-mo-failed-retest-20261126-r1/shift-cleanup.log) · [Підтвердження архівації](../../../target/tm-mo-failed-retest-20261126-r1/shift-location-cleanup.log).

Власний глобальний план 303, який залишився після збою UI, видалено після звірки його унікального опису. Повторний GET повернув 404. [Прибирання глобального плану](../../../target/tm-mo-failed-retest-20261126-r1/global-plan-cleanup.log).

Після TLS-збою у `NonSeriesTransferUiTest` із відповідей успішного створення відновлено точні ID. Підтверджено нульові залишки у власних локаціях. Два ресурси та чотири локації архівовано й повторно прочитано з `active=false`. [Підтвердження архівації](../../../target/tm-mo-failed-retest-20261126-r1/nsp-cleanup-readback.log).

У stage TCM результат `TC-TM-ADJ-API-002` повторно прочитано після публікації. Узгоджені правила внесено до `REQ-MFG-002-01 / AC-04` та `REQ-MFG-002-03 / AC-02`. Перевірено сім пов’язаних кейсів та їхні результати PASS. Production TCM `tcm.local` не резолвиться через DNS. Два вилучені смоуки звіту замовлень відсутні в stage TCM. [Падіння видаленого виробництва](http://localhost:18100/test-runs/483) · [Заміна альтернативи](http://localhost:18100/test-runs/484) · [Автоматичні номери партій](http://localhost:18100/test-runs/485) · [Звірка партій у TCM](../../../target/tm-mo-failed-retest-20261126-r1/tcm-batch-contract-verified.json).
