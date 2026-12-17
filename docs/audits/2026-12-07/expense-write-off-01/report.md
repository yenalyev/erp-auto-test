# Списання витрат — перевірка dev 07.12.2026

Статус роботи агента: **частково виконано** — тестування та stage TCM завершені;
production TCM заблоковано автоматичною перевіркою дозволів.
Стан продукту: **виявлено дефект**, фіча не проходить приймання повністю.
Контракт: [REQ-WMS-EXPENSE](../../../REQ-WMS-EXPENSE.md).
Погоджено користувачем: людей × годин, одна дата, вкладення у новій вкладці,
партія обирається при попартійному обліку. Решта — FIFO.
Подальше підтвердження від 07.12.2026: пошук за описом на МШП прийнято
як вимогу AC-07. TC-EXP-UI-004 залишається FAIL до реалізації; погодження
вимоги не означає проходження перевірки. Нового ERP-прогону не виконувалося.

## Фактичні результати

ERP лише **dev**: frontend `https://dev.cukerochka.sbs`, backend
`https://dev.cukerochka.sbs/server`. Endpoint підтверджений runner/config та
фактичними HTTP-запитами. Production ERP не тестувався.

- Останній результат кожного з 13 кейсів: **12 PASS / 1 FAIL / 0 SKIP**.
  Це зведення кількох окремих прогонів, не один запуск із 13 зеленими тестами.
  [Точні джерела кожного статусу](final-results.json).
- Усі 7 API кейсів пройшли в `expense-write-off-05-dev`.
- UI-002/003/005/006 пройшли в `expense-write-off-07-ui`; UI-001 — у
  `expense-write-off-11-navigation`. UI-004 правильно FAIL у
  `expense-write-off-10-description`.
- Суміжна підтримувана `low-value-write-off-form`: **26 PASS**, 0 FAIL/SKIP,
  16 унікальних кейсів. [Результати](mshp-results.json),
  [TestNG](expense-write-off-06-mshp/testng-results.xml).
- Фінальний `framework`: **191 PASS**, 0 FAIL/SKIP;
  `RegressionSuiteCompletenessTest#allRunnableErpTestsAreRegisteredInRegressionSuite`
  PASS. [Підсумок](framework-results.json), [TestNG](framework-testng-results.xml).
- Помилок конфігурації або cleanup у завершених ERP-прогонах немає.

## AC → кейс → автотест → результат і доказ

API: [ExpenseWriteOffApiTest](../../../../src/test/java/com/erp/tests/functional/storage/ExpenseWriteOffApiTest.java).
UI: [ExpenseWriteOffUiTest](../../../../src/test/java/com/erp/tests/ui/ExpenseWriteOffUiTest.java).

- **AC-01 PASS** → TC-EXP-UI-001 → `navigationFeatureAndColumns`:
  сайдбар, дві вкладки на A, кнопки й колонки; на B без фічі витрат
  МШП доступне через повторне відкриття групи після зміни workspace.
  [Доказ](expense-write-off-11-navigation/testng-results.xml).
- **AC-02 PASS** → TC-EXP-API-002 / UI-002 → `invalidRequestsAreAtomic`,
  `formValidationAndTimeControls`: обов'язковість, додатні кількості,
  перевищення, незмінні журнал/партії/залишки після відмови.
  [API](expense-write-off-05-dev/testng-results.xml),
  [UI](expense-write-off-07-ui/testng-results.xml).
- **AC-03 PASS** → TC-EXP-API-001 / UI-003 → `lifecycleRoundTrip`,
  `createEditDeleteAndAttachment`: повторні GET, точні дробові дельти,
  людино-години, контрольна локація без змін. Докази — API/UI вище.
- **AC-04 PASS** → TC-EXP-API-001/005, UI-003 → lifecycle, isolation,
  UI edit/delete: повний початковий залишок доступний при редагуванні,
  видалення відновлює склад; чужий storageId дає 403/404 без мутації.
  Докази — API/UI вище.
- **AC-05 PASS** → TC-EXP-API-003 / UI-005 → `fifoRestoresOriginalBatches`,
  `explicitBatchSelection`: зі старішої партії 6, з новішої 1 при FIFO=7;
  явна партія списується окремо й обидві повертаються до snapshot.
  Докази — API/UI вище.
- **AC-06 PASS** → TC-EXP-UI-002 → `formValidationAndTimeControls`:
  −/+, 4/6/8/12, 0,5 години, добуток, дата Kyiv сьогодні, локація,
  матеріали, перевищення й disabled submit. [Доказ](expense-write-off-07-ui/testng-results.xml).
- **AC-07 FAIL / частково перевірено** → TC-EXP-API-004 / UI-004 →
  `combinedFiltersAndExport`, `descriptionFiltersAndExcel`.
  Поєднані API-фільтри, пагінація, точні підсумки, вміст Excel та UI-фільтри
  списання витрат PASS. На МШП пошук за описом відсутній: правильний FAIL,
  функціональне застосування цього фільтра перевірити неможливо.
  [TestNG](expense-write-off-10-description/testng-results.xml),
  [скріншот](expense-write-off-10-description/b412983e-2e04-4ed2-9098-813adcca5ebc-attachment.png),
  [відфільтрований Excel](expense-write-off-10-description/expense-filtered.xlsx).
- **AC-08 PASS у перевірених сценаріях** → TC-EXP-UI-001/003 → колонки,
  створення/перегляд/редагування/видалення, один PNG у новій вкладці,
  точні байти вкладення й повторний GET метаданих. Докази — UI вище.
- **AC-09 PASS** → TC-EXP-API-005 / UI-006 → `locationAndPermissionIsolation`,
  `deniedUserCannotOpenExpense`: права тільки на власну A, без права
  списання API 403, сайдбар прихований, прямий UI 403.
  Докази — API/UI вище.
- **AC-10 PASS у клієнтських конкурентних сценаріях** → TC-EXP-API-006/007 →
  `concurrentConflictingAndCompatibleCreates`, `concurrentEditsAndDeletes`.
  2+2 прийняті окремо; 7+7 дають один успіх і контрольовану відмову;
  конкурентні PUT не змішують payload, залишок відповідає останньому запису;
  подвійний DELETE відновлює сировину рівно один раз.
  [Доказ](expense-write-off-05-dev/testng-results.xml), часові вікна —
  текстові attachments у цьому самому каталозі доказів.

Перегони: клієнтський barrier, прогріта авторизація, сумісні 2+2 та
конфліктні 7+7 із залишку 10. Повторний GET, точний залишок, контрольна
локація, унікальні ID і відсутність часткових записів. Часові вікна
клієнтів не доводять перекриття транзакцій БД.

## Первісні AC та межі

Первісні AC 1/2/3 покриті AC-02/03/04; AC про шаблони змін, персональні
сектори годин і багатоденний період виключені прямою відповіддю користувача.
Пресети й поле годин покриті AC-06. Вимогу завантаження/ZIP замінено
уточненням «файли в новій вкладці»; перевірено один PNG. Фільтри/Excel — AC-07.
Множинні вкладення та окремі PDF/DOC/DOCX-сценарії цим прогоном не покриті.
Повна ERP-регресія, собівартість і серійні активи поза цим запуском.

Чинну поведінку PageTabs додатково прочитано за запитом користувача:
за однієї дозволеної сторінки смуга прихована, зміна workspace може
перевести на першу дозволену сторінку; доступність МШП перевірена повторним
відкриттям «Списання». Це не дефект продукту в цьому звіті.

## Історія тестових помилок

Історію не переписано: початковий `04-dev` — 4 PASS / 7 FAIL через помилки
самих тестів (форма errors, локаль Excel, надто вузькі 404/blob очікування,
передумова PRODUCE для перемикача партій, локатори заголовків).
`05-dev` — 11 PASS / 2 FAIL локаторів; `07-ui` — 5 PASS / 1 FAIL
неповного навігаційного кроку. Вони виправлені й зачеплені перевірки повторені.
Попередній PASS UI-004 не є доказом пошуку МШП: виявлено гонку переходу,
додано очікування фактичного MШП-контрола, фінальний ретест правильно FAIL.
Незмінний доведений дефект повторно не запускався заради зеленого результату.

Початковий framework у sandbox припинив просування й був зупинений лише
за перевіреними PID цього запуску. Фінальний запуск поза sandbox має 191 PASS.

## Cleanup

Усі `cleanupExpense` у завершених прогонах PASS. Власні списання та
отримання видалені, повторні GET списань повернули 404; нульові складські
рядки прибрані без відкидання ненульового залишку. Локації та ресурси
архівовані з GET `active=false`. Права тестових акторів відкликані,
актори деактивовані; UI-актор додатково перевірений GET `enabled=false`.
Суміжні cleanup МШП також PASS. Невідомі/чужі дані не очищалися.
[Звірка](cleanup-verification.json); manifests власних ID з порожніми
`operations`/`receives` збережені у каталогах відповідних прогонів.

## Джерела коду

- Backend: `https://forgejo.faita.army/CandyShop/candyshop-backend.git`.
  Робоча гілка `codex/planerka`, HEAD `6a68b563ff5365ac38b79e34ad2c56f1e898ae7b`.
  Fetch завершився `Authentication failed` (credentials incorrect/expired).
  Прочитано наявний `forgejo/develop` `d500957702f88c62ecb43fce12e7dceef644abf3`.
  Свіжість backend не підтверджена; отриманого нового SHA немає.
- Frontend: `https://forgejo.faita.army/CandyShop/candyshop-frontend.git`.
  Робоча гілка `codex/planerka`, HEAD `06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9`.
  Fetch успішний; отримано і прочитано `forgejo/develop`
  `c77c841877311e6c279a0a268de9383c8d90e887`.
- Обидва дерева містили зміни користувача; checkout/merge не виконано.
  Локальна develop відстає від доступного ref на 390 backend / 497 frontend
  комітів, локальних комітів поза ref — 0. Читання через git show.
  Продуктові файли агент не змінював.

## TCM

Фактичні конфігурації MCP: tcm-ai → localhost:8100, tcm-ai-prod → tcm.lab.
Для цільових адрес використано AI API з відповідними окремими токенами,
без виведення токенів. Stage: [вимога](http://localhost:18100/projects/1?feature=141),
10 AC, 13 ACTIVE автоматизованих кейсів; документація, AC і останні
статуси кожного кейса повторно звірені з локальними результатами у
[tcm-final-readback.json](tcm-final-readback.json).

- [Початковий dev-прогін, stage 190](http://localhost:18100/test-runs/190).
- [Повторний dev-прогін, stage 191](http://localhost:18100/test-runs/191).
- [UI ретест, stage 192](http://localhost:18100/test-runs/192).
- [Підтверджений дефект пошуку, stage 195](http://localhost:18100/test-runs/195).
- [PASS навігації, stage 196](http://localhost:18100/test-runs/196).
- Суміжні вимоги: [REQ-MSHP](http://localhost:18100/projects/1?feature=129),
  [REQ-MSHP-FORM](http://localhost:18100/projects/1?feature=142).
  Відновлено відсутні кейси за канонічними наявними описами без дублів;
  9 + 7 кейсів, [прогін 193](http://localhost:18100/test-runs/193) і
  [прогін 194](http://localhost:18100/test-runs/194), разом 26 виконань PASS.
  [Перевірене збереження](stage-adjacent-sync.json).

Production `http://tcm.local`: автоматична перевірка дозволів двічі
відхилила запуск запису вимог/кейсів, бо не визнала інструкцію скіла
доказом явної згоди користувача на production-публікацію. Запис не виконано.
Готовий payload визначається `scripts/sync_tcm_expense_write_off.py` та
`docs/REQ-WMS-EXPENSE.md`; потрібне підтвердження користувача.
Суміжні кейси/прогони підготовлені у `scripts/sync_tcm_expense_adjacent.py`;
їхній production-запис також не виконувався. Ризик запитуваного дозволу —
зміна production-каталогу тестів і передавання туди внутрішніх вимог,
кейсів та фактичних dev-результатів, а не тестування production ERP.
