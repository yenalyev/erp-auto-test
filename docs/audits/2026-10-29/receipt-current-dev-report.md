# Прийняти отримання без вибору дати — dev, 29.10.2026

## Висновок

ERP: **виявлено дефекти**. Робота агента: **завершено з виявленими дефектами** — автотести, прогони, докази, cleanup та синхронізація local і production TCM виконані й перевірені. Користувач окремо погодив конкретний production-пакет після початкового блокування automatic approval review. Продуктовий код не змінювався.

Фактичний endpoint: UI `https://dev.cukerochka.sbs`, API `https://dev.cukerochka.sbs/server`. ERP production не тестувався. Java 21, Chrome, TestNG/RestAssured/Playwright, база даних і SSH вимкнені; suite sweep вимкнений, cleanup власних даних увімкнений. Часова зона вимог: Europe/Kyiv.

- Основний підтримуваний suite `received-date`: **8 PASS / 2 FAIL / 0 SKIP**, configuration failures=0.
- Додатковий цільовий запуск `RelocationReceivedDateTest#acceptanceWithoutClientDateUsesToday,RelocationOneDayLimitTest#tsukRecipientCanAlwaysAcceptOldRelocation`: **1 PASS / 1 FAIL / 0 SKIP**, configuration failures=0. `-Dtest` не публікує результати suite listeners; фактичні результати імпортовано окремо.
- Разом ERP: **9 PASS / 3 FAIL / 0 SKIP**.
- Framework після останнього тестового коду: **145 PASS / 0 FAIL / 0 SKIP**, `RegressionSuiteCompletenessTest#allRunnableErpTestsAreRegisteredInRegressionSuite` PASS. Перший sandbox-запуск завис на локальному HTTP; завершений лише його JVM, результати не зараховувались. Успішні повтори виконані з доступом до localhost. Остаточний XML — `receipt-current-framework-verified-testng.xml`.

## Погоджений контракт і scope

Запит користувача від 29.10.2026 замінює попередній AC-03 з модалкою й датою: «Прийняти» має працювати одним кліком; дата отримання — поточна, статус FINISHED, давня дата відправки не підміняє дату прийняття. AC-01/02 зовнішніх форм залишаються актуальними. REQ/AC/TC ID збережені: `REQ-EDIT_REL-009`, AC-01…03.

Локальний SUT ще містить старий date picker, але фактичний deployed UI відрізняється: **поля вибору дати вже немає; лишилася модалка з коментарем та підтвердженням**. Висновок зроблений за реальним UI та скріншотом, а не лише кодом.

Перевіряли ресурси, ADMIN, створеного власника отримувача та створеного власника сторонньої локації. Обладнання, окрему матрицю всіх бізнес-ролей і перехід календарної доби в цьому прогоні не виконували. Повна ERP-регресія не запускалась: виконані фіча, зовнішні форми дати та близька регресія давнього переміщення.

## AC → TC → код → результат і доказ

Автотести: `src/test/java/com/erp/tests/functional/relocation/RelocationReceivedDateTest.java`, `src/test/java/com/erp/tests/ui/RelocationReceivedDateUiTest.java`. Фікстура: `src/main/java/com/erp/fixtures/ReceivedDateFixture.java`. Обидва класи вже присутні у `received-date`, `relocations`, `functional`/`ui` та `regression`.

- AC-01 → TC-REL-RECEIVED-DATE-001 → `externalReceiveUsesSelectedDate` → PASS: минула дата зовнішнього отримання, відповідь і повторне читання журналу.
- AC-01 → TC-UI-REL-RECEIVED-DATE-002 → `receiveFormUsesChosenDateInReceivedJournal` → PASS: реальна UI-форма, вчорашня дата і повторний API-журнал.
- AC-02 → TC-REL-RECEIVED-DATE-002 → `externalSendUsesSelectedDateAsReceivedDate` → PASS: AUTO_FINISHED і правильна дата в журналі зовнішнього отримувача.
- AC-02 → TC-UI-REL-RECEIVED-DATE-003 → `externalSendFormUsesChosenDateInReceivedJournal` → PASS: реальна форма видачі назовні та перевірка журналу.
- AC-03 → TC-REL-RECEIVED-DATE-003 → `internalAcceptanceUsesCurrentDateWithoutChangingSendDate` → PASS: відправлено чотири дні тому, FINISHED сьогодні; збережені `date`/`receivedAt`, повторний GET/журнал, рівно +1 в отримувача, відправник і контрольні дані незмінні.
- AC-03 → TC-REL-RECEIVED-DATE-004 → `replayDoesNotCreditTwice` → PASS: повтор збереженого payload/version відхилений, рівно +1, receivedAt та контрольні дані незмінні.
- AC-03 → TC-REL-RECEIVED-DATE-005 → `concurrentSameTransferCreditsOnce` → PASS: реальні перекриті запити через barrier, один успіх та контрольована відмова, рівно +1 і незмінні контрольні дані.
- AC-03 → TC-REL-RECEIVED-DATE-006 → `concurrentDifferentTransfersBothPersist` → FAIL: для двох різних сумісних відправок одного ресурсу отримано 200/500. Assert очікуваних двох успіхів зупинив наступні перевірки +2/ізоляції: ці перевірки не вважаються виконаними. Відповіді й інтервали збережені.
- AC-03 → TC-REL-RECEIVED-DATE-007 → `onlyRecipientOwnerCanAccept` → PASS: сторонній власник отримав 403 без зміни стану/дати/залишку; власник отримувача отримав 200, FINISHED сьогодні і рівно +1; контрольні дані незмінні.
- AC-03 → TC-REL-RECEIVED-DATE-008 → `acceptanceWithoutClientDateUsesToday` → FAIL: FINISHED + version без receivedDate повертає 500; автоматичну дату та зарахування цього payload не підтверджено.
- AC-03 → TC-UI-REL-RECEIVED-DATE-001 → `recipientAcceptsImmediatelyWithCurrentDate` → FAIL: один клік відкриває модалку. Фактично немає поля дати. Перевірки завершення одним кліком, запису в UI «Отримано» після reload і UI-ізоляції не досягнуті. Cleanup пізніше завершує власні записи через API і не зараховується як виконання UI-AC.
- Близька регресія REQ-EDIT_REL/AC-08 → TC-REL-DATE-017 → `RelocationOneDayLimitTest#tsukRecipientCanAlwaysAcceptOldRelocation` → PASS: давнє переміщення у TSUK приймається сьогодні; зберігається стара дата відправки.

Підсумок: AC-01/02 у виконаних сценаріях PASS; AC-03 **не прийнятий** через UI-модалку й API 500. Часткові API PASS не доводять виконання всього UI-контракту.

## Дефекти

### 1. «Прийняти» відкриває модалку замість прийняття одним кліком

Кроки: створити внутрішнє відправлення датою 27.10.2026; обрати локацію отримувача, відкрити «Видати/Отримати» → «В дорозі»; один раз натиснути «Прийняти».

Expected: без модалки/вибору дати — FINISHED, отримано 29.10.2026, відправлено 27.10.2026.
Actual: «Підтвердити прийом?» з коментарем і кнопками «Скасувати»/«Підтвердити»; поля дати немає. Одного кліку недостатньо. Вплив: основний user flow не відповідає вимозі.

Доказ: `receipt-current-dev-20261029-evidence/b86a39b3-03e9-49fd-bbbe-258c5d48c09d-attachment.png`, TC-UI-REL-RECEIVED-DATE-001.

### 2. Прийняття без receivedDate завершується HTTP 500

Кроки: створити власне внутрішнє переміщення чотири дні тому; зберегти version; надіслати `PUT /relocations/{id}/resolve?storageId={recipient}` з `state=FINISHED`, актуальним version і без receivedDate.

Expected: автоматична поточна дата, FINISHED без зміни дати відправки. Невалідний запит у будь-якому разі не має спричиняти необроблений 500.
Actual: HTTP 500, `Something went wrong`. Вплив: payload без клієнтської дати не може завершити прийняття. З явно переданим receivedDate=сьогодні відповідний API-сценарій працює.

Локальні DTO/TS interface не позначають receivedDate обов'язковим; локальний service викликає `receivedDate.atTime(...)`. Це **гіпотеза причини**, не доказ ревізії розгорнутого backend. Прямий UI-payload після натискання кнопки підтвердження в модалці не знімався; API-дефект підтверджений окремо.

Докази: `receipt-current-adjacent-20261029-testng.xml`, `receipt-current-adjacent-20261029-results.json` та HTTP-вкладення у відповідному evidence-каталозі, TC-REL-RECEIVED-DATE-008.

### 3. Конкурентне прийняття двох різних відправок одного ресурсу повертає 500

Кроки: створити дві різні CREATED-відправки одного власного ресурсу з sender 6636 до recipient 6637; зберегти обидва snapshot/version; через barrier одночасно надіслати FINISHED з receivedDate=29.10.2026.

Expected: обидві сумісні операції завершуються коректно, два незалежні FINISHED, без втрати або дублювання зарахування; необроблений 500 неприпустимий.
Actual: id 27453 → 200, id 27454 → 500 `Something went wrong`. Клієнтські інтервали перекрилися приблизно на 538 мс. Перекриття транзакцій БД не вимірювалось; внутрішня причина 500 не встановлена. Вплив: одночасні дії різних отримувачів/вкладок можуть завершитись помилкою. Доведені помилки не повторювали незмінно заради зеленого статусу.

Доказ: TC-REL-RECEIVED-DATE-006, TestNG XML, JSON результатів та `Concurrent request intervals and responses` у `receipt-current-dev-20261029-evidence`.

## Ізоляція та cleanup

Нові API/UI сценарії використовують лише власні динамічні parent/sender/recipient/control/supplier і власні ресурси; приховану залежність ensureStock від загального постачальника прибрано з їхнього arrange. ID та відповіді створення збережені; сторонніх даних cleanup не торкався. Cleanup завершує власні CREATED, прибирає залишки, деактивує власні ресурси та архівує локації.

Основний прогін: API-локації 6635…6639 та UI-локації 6640…6644 — усі повторні GET active=false, cleanup errors=0; два створені користувачі перевірені disabled у @AfterClass. Історичні переміщення зберігаються як audit trail.

Додатковий прогін: owned POST manifest містить 22 локації 6645…6666. Первинний незалежний GET виявив активну службову локацію 6654, створену старою фікстурою TC-REL-DATE-017. Відновлення cleanup виконане лише для цього підтверджено власного ID, із перевіркою точної назви. Після recovery усі 22 active=false. Первинний невдалий readback збережений, а не перезаписаний. Окремий фінальний GET чотирьох акторів давнього сценарію підтвердив enabled=false і порожній список активних grants. Повний фінальний readback: `receipt-current-cleanup-final-readback.md`; Allure cleanup: `receipt-current-cleanup.json`.

## TCM

Local endpoint явно перевірений: `http://localhost:18100`, project 1. MCP `tcm-ai` налаштований на порт 8100, тому для local використано прямий AI API саме 18100. У локальному TCM оновлено документацію REQ-EDIT_REL-009 (DB id 128), AC-01…03, 11 кейсів фічі та пов'язаний TC-REL-DATE-017; усього **12 кейсів**, усі automation=true з посиланнями на код. Збережені title/description/expectedResult/steps/automation-зв'язки та документацію перечитано і звірено з джерелом.

- [Local вимога, AC і кейси](http://localhost:18100/projects/1?feature=128).
- [369 — основний, 8 PASS / 2 FAIL](http://localhost:18100/test-runs/369).
- [370 — TC-REL-DATE-017, PASS](http://localhost:18100/test-runs/370).
- [371 — без receivedDate, FAIL](http://localhost:18100/test-runs/371).

Кожен прогін перечитано: environment=dev, статуси item відповідають TestNG, збережені стабільні remoteRunId. Історичні прогони не змінювались. Джерела: `receipt-current-local-tcm-prepared.json`, `*-local-tcm-run.json`.

Production: [REQ-EDIT_REL-009, AC і кейси](http://tcm.lab/projects/1?feature=127), project 1. Після явного погодження користувачем пакета оновлено документацію фічі, AC-03 та 12 кейсів зі стабільними ID й посиланнями на код; AC-01/02 уже відповідали пакету. TC-REL-DATE-017 збережений під REQ-EDIT_REL/AC-08. Збережені documentation, title/description/expectedResult/steps, automation=true та зв'язки перечитано й звірено.

- [308 — основний, 8 PASS / 2 FAIL](http://tcm.lab/test-runs/308).
- [309 — без receivedDate, FAIL](http://tcm.lab/test-runs/309).
- [310 — TC-REL-DATE-017, PASS](http://tcm.lab/test-runs/310).

Перечитано кожен прогін і поточні статуси всіх 12 кейсів: environment=dev, matched=12, unmatched/outOfScope порожні, разом 9 PASS / 3 FAIL. Історичні прогони збережені; для ідемпотентності використані remoteRunId підготовленого пакета. Доказ: `receipt-current-production-tcm-verified.json`.

Початковий запис production був відхилений automatic approval review через непідтверджений destination/payload; користувач надав окреме явне погодження перед успішним застосуванням. Використано MCP tcm-ai-prod, без обходу блокування. Production ERP не тестувався.

## Ревізії SUT

Для обох виконано перевірки Git і успішний `git fetch origin`. Локальні develop не мають комітів поза origin/develop. Checkout/merge пропущено через незбережені локальні зміни; stash/reset не виконувались. Свіжість прочитаного коду **не підтверджена**; фактичний dev перевірено виконанням.

- tk: гілка `codex/planerka`, прочитано `6a68b563ff5365ac38b79e34ad2c56f1e898ae7b`; origin/develop `8de83ab27570db8c35646fab34fa1ead94183696`; робоче дерево не чисте.
- tk-ui: гілка `codex/planerka`, прочитано `06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9`; origin/develop `d9d6bfe15e5d912e66cdebf18c01ce2f06a86a2a`; робоче дерево не чисте.

Машинний запис — `receipt-current-source-revisions.json`. Документація контракту — `docs/RECEIVED_DATE_TEST_PLAN.md`; актуалізовані суміжні посилання у вимогах orders, редагування переміщень і дат видачі. Жодних комітів чи змін продуктових файлів агент не робив.
