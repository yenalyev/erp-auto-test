# Швидкі опції у словниках Файти

Перевірка від 26.11.2026 для `REQ-FAITA-MAP/AC-02`. ERP `dev` використовував frontend `https://dev.cukerochka.sbs` і API `https://dev.cukerochka.sbs/server`.

## Результат

Роботу завершено. На dev `r4` отримав **3 PASS, 0 FAIL, 0 SKIP**, усі 12 комбінацій опції, вкладки та форми пройшли. У TestNG відсутні збої конфігурації, Allure підтвердив виконання чотирьох кроків форми для кожного кейсу. Дефектів швидкого вибору за перевіреним критерієм не виявлено. [TestNG](../../../../target/faita-quick-options-20261126/r4/surefire/testng-results.xml) · [Allure та 12 знімків](allure-evidence.md)

Cleanup підтверджено через успішні `uiTestTeardown`, `classTeardown` і `globalTeardown`. Списки співставлень були синтетичними, запити збереження перехоплено до відправлення. Серверних тестових сутностей для архівації чи видалення не створено.

## Покриття

Погоджена поведінка — три кнопки підставляють відповідний ресурс у формі співставлення. Зі спільної форми та формулювання завдання взято покриття обох режимів і вкладок. Кожен кейс перевіряє «Амуніція» / «Ініціатори» та створення / редагування.

- `AC-02` → `TC-FMAP-UI-026` → `selectUnknownResource` → PASS 4/4 для «Невідомий ресурс з ЖБД». [Докази](allure-evidence.md#tc-fmap-ui-026)
- `AC-02` → `TC-FMAP-UI-027` → `selectUnknownWarhead` → PASS 4/4 для «Невідоме БЧ з ЖБД». [Докази](allure-evidence.md#tc-fmap-ui-027)
- `AC-02` → `TC-FMAP-UI-028` → `selectUnknownInitiator` → PASS 4/4 для «Невідомий ініціатор з ЖБД». [Докази](allure-evidence.md#tc-fmap-ui-028)

Перевірки використовують ADMIN і фактичні GET конфігурації та цільових ресурсів. Playwright підставляє синтетичні рядки, натискає кнопки й перевіряє точний шлях і тіло запитів збереження, перехоплених до відправлення на сервер. Суміжна регресія охоплює початковий стан, збереження чинних значень множника та співставлення за назвою в payload, скасування й повторне відкриття. Серверне збереження та рольова матриця належать до CRUD-покриття. Швидкий вибір змінює локальний стан форми й не має спільного інваріанта для перевірки конкурентними діями.

[Вимога](../../../REQ-FAITA-MAP.md) · [Тест-кейси](../../../FAITA_EXPENSE_MAPPING_TEST_CASES.md) · [Автотести](../../../../src/test/java/com/erp/tests/ui/FaitaMappingQuickOptionsUiTest.java)

## Ревізії Forgejo

- Backend [candyshop-backend](https://forgejo.faita.army/CandyShop/candyshop-backend.git). Робоче дерево `codex/planerka` на `6a68b563ff5365ac38b79e34ad2c56f1e898ae7b` мало локальні зміни. `git fetch forgejo` успішний. Локальний `develop` мав 0 власних комітів і відставав на 243. Міграції конфігурації прочитано з отриманого `forgejo/develop` на `a1ab0e774a4c4a090f912806429356e1245384de`.
- Frontend [candyshop-frontend](https://forgejo.faita.army/CandyShop/candyshop-frontend.git). Робоче дерево `codex/planerka` на `06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9` мало локальні зміни. `git fetch forgejo` успішний. Локальний `develop` мав 0 власних комітів і відставав на 339. Форму, конфігурацію та payload прочитано з отриманого `forgejo/develop` на `b174579ba2e4d60681a1e2eec6f042f2eda99c7b`.

Обидва checkout залишилися на поточних гілках через локальні зміни. Поведінка на dev перевірялася окремим прогоном.

## Історія перевірки

- `r1` — 0 PASS, 3 FAIL, 0 SKIP. Java-шаблон перехоплення не працював у JavaScript, тому тести зупинилися до взаємодії з формою. Помилкові знімки видалено, власних записів в ERP цей прогін не створював. [TestNG](../../../../target/faita-quick-options-20261126/surefire/testng-results.xml) · [Production TCM](http://tcm.local/test-runs/397) · [Stage TCM](http://localhost:18100/test-runs/493)
- `r2` — компіляція зупинилася через відсутні файли класів у спільному `target/classes` під час паралельної збірки. TestNG і Allure не створили результатів. Для подальшої збірки використано окремий `test.output.directory`.
- `r3` — 0 PASS, 3 FAIL, 0 SKIP. У формі створення на вкладці «Амуніція» всі три кнопки підставили потрібні ресурси. Тест зупинився на порівнянні однакових JSON-чисел, представлених різними типами вузлів Jackson. Перевірку виправлено зі збереженням точного порівняння всього payload. [TestNG](../../../../target/faita-quick-options-20261126/r3/surefire/testng-results.xml) · [Production TCM](http://tcm.local/test-runs/399) · [Stage TCM](http://localhost:18100/test-runs/495)

## Framework і повнота регресії

`framework` в ізольованому каталозі збірки — 160 PASS, 0 FAIL, 0 SKIP. `RegressionSuiteCompletenessTest#allRunnableErpTestsAreRegisteredInRegressionSuite` — PASS. Новий клас входить до `faita-mapping-quick-options`, `faita-expense-mapping` і `regression`. [TestNG](../../../../target/faita-quick-options-20261126/framework-isolated/surefire/testng-results.xml)

## Синхронізація вимоги та кейсів

В обох TCM повторно прочитано документацію, `AC-02`, три автоматизовані кейси та результати `r4`. Обидва записи прогону мають середовище ERP `dev` і відповідають трьом PASS у TestNG.

- Production TCM. [Вимога](http://tcm.local/features/160) · [TC-FMAP-UI-026](http://tcm.local/test-cases/by-test-id/TC-FMAP-UI-026) · [TC-FMAP-UI-027](http://tcm.local/test-cases/by-test-id/TC-FMAP-UI-027) · [TC-FMAP-UI-028](http://tcm.local/test-cases/by-test-id/TC-FMAP-UI-028) · [Прогін 400](http://tcm.local/test-runs/400) · [Звірка вимоги](prod-tcm-contract.md) · [Звірка прогону](prod-tcm-faita-quick-options-dev-20261126-r4.md)
- Stage TCM. [Вимога](http://localhost:18100/features/157) · [TC-FMAP-UI-026](http://localhost:18100/test-cases/by-test-id/TC-FMAP-UI-026) · [TC-FMAP-UI-027](http://localhost:18100/test-cases/by-test-id/TC-FMAP-UI-027) · [TC-FMAP-UI-028](http://localhost:18100/test-cases/by-test-id/TC-FMAP-UI-028) · [Прогін 496](http://localhost:18100/test-runs/496) · [Звірка вимоги](stage-tcm-contract.md) · [Звірка прогону](stage-tcm-faita-quick-options-dev-20261126-r4.md)
