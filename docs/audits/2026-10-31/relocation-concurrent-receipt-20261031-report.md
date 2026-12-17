# Конкурентне прийняття різних переміщень — dev, 31.10.2026

> Пізніше 31.10.2026 користувач погодив новий контракт: 409 допустимий, після нього користувач оновлює дані й повторює прийняття; підсумок — два FINISHED і сумарно +2. Нижче збережено історичний результат за попереднім контрактом двох негайних 200. Цей FAIL не є поточною оцінкою погодженої гілки 409 і не замінює ретест повного повтору. Актуальні вимоги й кейс: [план](../../RECEIVED_DATE_TEST_PLAN.md), [зміна контракту](relocation-receipt-user-retry-contract.md).

Статус роботи агента: **частково виконано** лише через недоступність production TCM. Тести, dev-прогін, докази, cleanup і local TCM завершено. Стан продукту: **FAIL** погодженого конкурентного прийняття. Історичний HTTP 500 у цьому прогоні не відтворився: тепер отримано **200 + 409**. Scope — описаний конкурентний PUT resolve та близька API-регресія; продуктовий код не змінювався.

## Фактичне покриття

- REQ-EDIT_REL-009 / AC-03 → TC-REL-RECEIVED-DATE-006 → RelocationReceivedDateTest#concurrentDifferentTransfersBothPersist: **FAIL**. Окремі CREATED ID 27604/27605, актуальні version=0, по 1 одиниці ресурсу 6883; два прогріті API-клієнти/barrier; 409+200. GET: 27604 CREATED/receivedAt=null, 27605 FINISHED/receivedAt=2026-10-31T07:41:39.821525Z. Отримувач 0→1 замість 0→2; sender 98→98, контроль 7→7, сусідній ресурс 11→11. Дати відправлення не змінилися. Докази: [інтервали/стан/залишки](relocation-concurrent-receipt-20261031-evidence.md), [TestNG](relocation-concurrent-receipt-20261031-dev-testng.xml).
- AC-03 → TC-REL-RECEIVED-DATE-005 → concurrentSameTransferCreditsOnce: **PASS**, один 200/одна 409, рівно +1, FINISHED сьогодні, ізоляція. Перекриття 451.7297 мс; той самий ID 27606. Докази в тому самому [файлі](relocation-concurrent-receipt-20261031-evidence.md).
- AC-03 → TC-REL-RECEIVED-DATE-003 → internalAcceptanceUsesCurrentDateWithoutChangingSendDate: **PASS**, послідовне прийняття сьогодні, давня дата відправки незмінна, GET/журнал, +1 та ізоляція. AC-03 → TC-REL-RECEIVED-DATE-004 → replayDoesNotCreditTwice: **PASS**, повтор відхилено 4xx, дата й кількість не дублюються. [Фактичні результати](relocation-concurrent-receipt-20261031-results.json).
- UI одного кліку, зовнішні надходження/видачі AC-01/02 та нові рольові перевірки поза scope цього дефекту: предмет запиту — конкурентний PUT resolve. Ізоляцію перевіряє ADMIN на власних динамічних локаціях.
- Framework suite: **145 PASS / 0 FAIL / 0 SKIP**, configuration failures=0; RegressionSuiteCompletenessTest — PASS. [TestNG](relocation-concurrent-receipt-20261031-framework-verified-testng.xml), [підсумок](relocation-concurrent-receipt-20261031-framework-verified-testng.json). Початковий sandbox-прогін не є PASS: loopback-сервери заблоковано (Unable to establish loopback connection), його зупинено й виконано підтримуваний framework suite поза sandbox. Повторний прогін завершився BUILD SUCCESS.

API-підсумок: **3 PASS / 1 FAIL / 0 SKIP**, configuration failures=0. TestNG і Allure узгоджені. Нових класів/дублів не додано: доповнено існуючі конкурентні методи, клас уже є в relocations і regression. Повну ERP-регресію та UI не запускали: це вузький API-ретест дефекту, без зміни UI/контрактів інших доменів. AC-03 загалом не оголошено повністю виконаним.

## Відтворений дефект

**Назва:** одночасне прийняття двох різних переміщень одного ресурсу відхиляє одне з HTTP 409.

1. ADMIN створив власні sender=6964, recipient=6965, control=6966 під root=6963 і supplier=6967; ресурс 6883. Підготовано дві різні відправки 27604/27605 по 1 одиниці, CREATED.
2. Перед дією повторно прочитано обидва записи; version кожного=0. Два окремі API-клієнти авторизовано до старту. У payload кожного FINISHED, receivedDate=2026-10-31, власна version.
3. Через CyclicBarrier одночасно виконано PUT /api/v1/relocations/{id}/resolve?storageId=6965. Після обох відповідей, до assert і до cleanup, прочитано стани, дати та залишки.

Expected: два 200, два FINISHED поточною датою; recipient +2, sender та контроль без змін.

Actual: 27604 → **409** з повідомленням «Дані змінив інший користувач. Оновіть сторінку та повторіть дію»; 27605 → **200**. Клієнтське перекриття **584.574 мс**. Перше лишилося CREATED без receivedAt; друге FINISHED сьогодні. Recipient +1. Sender і контроль незмінні. Втрати або дублювання запасів не підтверджені: одиниця відхиленого прийняття залишається у незавершеному відправленні, доки його не завершить cleanup. Потрібне повторне прийняття сумісного відправлення.

Історичний прогін користувача 27453/27454 з HTTP 200/500 і перекриттям приблизно 538 мс не переписано. Поточний 409 не є доказом виконання погодженого контракту й не перетворений на PASS. Причину на рівні БД/серверних логів не встановлено. Клієнтське перекриття не доводить перекриття транзакцій БД. Незмінний дефект повторно не запускали.

## Cleanup

`cleanupReceivedDateStorages` — PASS; `Receipt cleanup verified` містить errors=0. Власне CREATED 27604 завершено послідовно вже після фіксації результату. Залишки прибрано, ресурси 6883/6884 деактивовано, локації 6963…6967 архівовано; active=false кожної підтверджено GET. Історичні переміщення 27604…27608 збережено як історію. Глобальний sweep вимкнено (`suite.artifact.sweep=false`); сторонні дані не прибирали. [Доказ cleanup](relocation-concurrent-receipt-20261031-evidence.md).

## Запуск та артефакти

Виконано `mvn test -Denv=dev -Dtest=RelocationReceivedDateTest#concurrentDifferentTransfersBothPersist+concurrentSameTransferCreditsOnce+internalAcceptanceUsesCurrentDateWithoutChangingSendDate+replayDoesNotCreditTwice -Dsuite.artifact.sweep=false -Dtcm.enabled=false` з окремою директорією Allure. Цільовий `-Dtest` не підключає suite reporting listeners, тому результати після звірення опубліковано явно. Одноразових suite XML не створювали.

Surefire у цьому pom пише в `${test.output.directory}/surefire-reports`; переданий `surefire.reportsDirectory` не перенаправив XML. Dev XML скопійовано в audit до завершення наступного framework-прогону. Allure кожного прогону розділено; збережено результати чотирьох кейсів і Markdown із фактичними доказами. Файли `*-dev.log` і `*-framework-verified.log` містять повні журнали запусків.

## Ревізії SUT

Обидва fetch origin успішні, але checkout/ff не виконані через локальні зміни, автоматичний stash/reset не застосовано. Свіжість прочитаного коду відносно develop не підтверджена; розгортання dev локальним кодом не доводиться.

- tk: branch codex/planerka; HEAD 6a68b563ff5365ac38b79e34ad2c56f1e898ae7b; origin/develop 4fccad1ed02a4ab9163181d91217b8e590033e41; локальна develop відстає на 32 коміти, власних комітів поза remote немає.
- tk-ui: branch codex/planerka; HEAD 06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9; origin/develop 4caf3780bebd6151f2cfcb2b36895e0c22cc8ab5; локальна develop відстає на 27 комітів, власних комітів поза remote немає.

## Доступ та TCM

Фактичний dev endpoint у конфігурації й журналі runner: https://dev.cukerochka.sbs/server. DNS Resolve-DnsName: 100.64.0.7; неавторизований GET users/me повернув 401, авторизація прогону — Playwright session cookies. Production ERP не тестувався.

Local TCM http://localhost:18100 project 1 прочитано: feature DB 128, AC-03 DB 614, TC-006 DB 2264; існуючі записи збережено. MCP tcm-ai налаштований на інший порт 8100, тому застосовано локальний AI API 18100.

Local TCM завершено: уточнено документацію вимоги, AC-03 та існуючий TC-006 без зміни стабільних ID. [REQ/AC](http://localhost:18100/projects/1?feature=128), [кейс](http://localhost:18100/test-cases/2264), [новий прогін 398](http://localhost:18100/test-runs/398). RemoteRunId `relocation-concurrent-receipt-dev-20261031-01`, ERP environment=dev. Імпорт: matched=4, unmatched=[], outOfScope=[]; 3 PASS/1 FAIL; прогін та executionStatus усіх чотирьох кейсів перечитано й звірено. AI import тут відповідає 405, використано підтримуваний /api/autotest/runs із локальним autotest token без виведення токена. [Метадані](relocation-concurrent-receipt-20261031-local-prepared.json), [повний readback прогону/вимоги/кейсів](relocation-concurrent-receipt-20261031-local-run-verified.json).

Production TCM http://tcm.lab: MCP fetch failed, прямий запит — DNS getaddrinfo failed, Resolve-DnsName timeout. **Заблоковано** читання й оновлення вимоги/AC/кейсу та імпорт результатів у production TCM; це єдина незавершена частина роботи агента. [Пакет метаданих](relocation-concurrent-receipt-20261031-production-pending.json) та [фактичний імпорт](relocation-concurrent-receipt-20261031-tcm-import.json) збережено. Умова продовження — доступний DNS/маршрут до tcm.lab. Перед застосуванням перечитати production записи й визначити його власні feature/AC DB IDs; не переносити local numeric IDs. Зберегти цей remoteRunId для ідемпотентного імпорту та повторно перевірити результат.
