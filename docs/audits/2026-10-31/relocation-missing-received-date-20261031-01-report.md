# Прийняття переміщення без receivedDate — dev, 31.10.2026

Ідентифікатор виконання: `relocation-missing-received-date-dev-20261031-01`. Предмет — PUT resolve без receivedDate та близька API-регресія. ERP endpoint: `https://dev.cukerochka.sbs/server`. Очікування надано користувачем: HTTP 200, FINISHED, receivedAt поточним днем Europe/Kyiv, date відправлення незмінна. Продуктовий код не змінювався. Посилено [існуючий автотест](../../../src/test/java/com/erp/tests/functional/relocation/RelocationReceivedDateTest.java), стабільний TC ID збережено.

Стан продукту в перевіреному сценарії: **PASS, HTTP 500 не відтворився**. Прогін dev 10:27–10:30 Europe/Kyiv: **5 PASS / 0 FAIL / 0 SKIP**, configuration failures=0; Allure і TestNG узгоджені. Framework: **145 PASS / 0 FAIL / 0 SKIP**, configuration failures=0, RegressionSuiteCompletenessTest PASS. Статус роботи агента: **частково виконано через недоступність production TCM**; результати тестів від цього не змінюються.

## Фактичне покриття

- REQ-EDIT_REL-009 / AC-03 → TC-REL-RECEIVED-DATE-008 → `RelocationReceivedDateTest#acceptanceWithoutClientDateUsesToday`: **PASS**. Власник динамічної локації 6980; відправка 27612 від 27.10.2026, CREATED; version=0 після GET; receivedDate справді відсутня в JSON. PUT повернув **200 FINISHED**, GET підтвердив receivedAt=`2026-10-31T08:28:20.213431Z`, date=`2026-10-27`. Recipient 0→1, sender 99→99, control=7, sibling=11. Журнал підтвердив результат. [Запит/відповідь/збережений стан](relocation-missing-received-date-20261031-01-evidence.md).
- AC-03 → TC-REL-RECEIVED-DATE-003 → `internalAcceptanceUsesCurrentDateWithoutChangingSendDate`: **PASS**; явна сьогоднішня receivedDate, GET/журнал, незмінна дата надсилання, точні залишки й ізоляція. [TestNG](relocation-missing-received-date-20261031-01-dev-testng.xml).
- AC-03 → TC-REL-RECEIVED-DATE-004 → `replayDoesNotCreditTwice`: **PASS**; replay збереженого payload/version відхилено 4xx, дата незмінна, рівно одне зарахування та ізоляція. [Результати](relocation-missing-received-date-20261031-01-results.json).
- AC-03 → TC-REL-RECEIVED-DATE-005 → `concurrentSameTransferCreditsOnce`: **PASS**; ID 27613, два прогріті клієнти/barrier, клієнтське перекриття 558.3447 мс; один 200/один 409, рівно +1, FINISHED сьогодні та ізоляція. [Інтервали, відповіді, стан і залишки](relocation-missing-received-date-20261031-01-evidence.md).
- AC-03 → TC-REL-RECEIVED-DATE-007 → `onlyRecipientOwnerCanAccept`: **PASS**; сторонній власник 403 без зміни CREATED, receivedAt і залишку; власник отримувача 200 FINISHED сьогодні, +1 та ізоляція. [TestNG](relocation-missing-received-date-20261031-01-dev-testng.xml).

Ризик race condition є: прийняття зараховує запас. Використано чинну конкурентну перевірку одного переміщення зі спільною version. У ній receivedDate явна; конкурентне прийняття саме без поля окремо не перевіряється. Сумісне конкурентне прийняття різних переміщень TC-006 має окремий сьогоднішній звіт `relocation-concurrent-receipt-20261031-report.md` і не повторюється для цього дефекту. Клієнтське перекриття не доводить перекриття транзакцій БД.

UI одного кліку, зовнішні форми AC-01/02 та повна ERP-регресія поза scope: запит стосується конкретного API payload. AC-03 загалом не вважається повністю перевіреним за цим вузьким прогоном. Після змін виконується framework suite з RegressionSuiteCompletenessTest. Клас уже включено до relocations і regression; нових класів чи suite XML немає.

## Ревізії SUT та обмеження

Fetch origin успішний для обох репозиторіїв. Checkout/ff не виконано через локальні зміни; stash/reset не застосовано.

- tk: branch `codex/planerka`, прочитаний HEAD `6a68b563ff5365ac38b79e34ad2c56f1e898ae7b`, origin/develop `5793f9f390e66cb85daec73243df1fb0651b9cbd`. Локальна develop: 0 власних / 33 відсутні коміти.
- tk-ui: branch `codex/planerka`, прочитаний HEAD `06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9`, origin/develop `4caf3780bebd6151f2cfcb2b36895e0c22cc8ab5`. Локальна develop: 0 власних / 27 відсутніх комітів.

Свіжість checkout не підтверджена. Додатково прочитані відповідні blobs origin/develop без checkout: backend approve використовує `receivedDate.atTime(...)` без fallback для null; frontend FINISHED передає version без receivedDate. Цей код містить потенційну причину історичного збою, але **на dev запит успішний**. Ототожнювати прочитаний код із розгорнутою версією або стверджувати серверну причину поточного виконання неможливо без deployment SHA/логів. Нового продуктового дефекту за цим сценарієм не встановлено; історичний HTTP 500 не переписано як нібито помилковий.

## Виконання і cleanup

Запуск: `mvn test -Denv=dev -Dtest=RelocationReceivedDateTest#acceptanceWithoutClientDateUsesToday+internalAcceptanceUsesCurrentDateWithoutChangingSendDate+replayDoesNotCreditTwice+concurrentSameTransferCreditsOnce+onlyRecipientOwnerCanAccept -Dsuite.artifact.sweep=false -Dtcm.enabled=false -Dgoogle.sheets.enabled=false -Dallure.results.directory=target/allure-missing-date-dev-20261031-01`.

Це цільовий діагностичний ретест, без suite reporting listeners; результати після звірення публікуються явно. Використано чинні fixtures, ApiExecutor, endpoint definition та browser session auth. Одноразових suite XML немає. Framework запущено підтримуваним `-Dsuite=framework`, [XML](relocation-missing-received-date-20261031-01-framework-testng.xml), [перевірений підсумок](relocation-missing-received-date-20261031-01-framework-results.json). `git diff --check` змінених файлів PASS.

Фактичний endpoint у runner — `https://dev.cukerochka.sbs/server`; DNS 100.64.0.7, неавторизований users/me 401. Production ERP не тестувався. Окремі Allure директорії виключають змішування прогонів. [Dev log](relocation-missing-received-date-20261031-01-dev.log), [framework log](relocation-missing-received-date-20261031-01-framework.log). Допоміжний збирач доказів спочатку зупинився через відсутній Python tzdata; використано підтверджений XML/Maven часовий пояс EET UTC+02 для цього датованого прогону, після чого докази й фактичні execution times збережені. Це не помилка ERP або TestNG.

Cleanup **PASS**: configuration `cleanupReceivedDateStorages` успішна, `Receipt cleanup verified` errors=0. Трьох власних акторів деактивовано і перевірено enabled=false повторним GET. Запаси прибрано, ресурси 6892/6893 деактивовано, усі п'ять локацій 6978…6982 архівовано; active=false кожної перевірено GET. Історичні переміщення 27612…27616 лишилися історією. Глобальний sweep вимкнено; сторонні дані не прибирали. [Доказ cleanup](relocation-missing-received-date-20261031-01-evidence.md).

## TCM до запуску

Local endpoint явно перевірений: `http://localhost:18100`, project 1. MCP tcm-ai налаштований на 8100, тому використано AI API 18100. Існуючі REQ DB 128, AC-03 DB 614, TC-008 DB 2266 прочитано, оновлено без дублів та перевірено GET: документація, default поточної дати, кроки, API automation ID. [Read-before](relocation-missing-received-date-20261031-01-local-before.json), [readback](relocation-missing-received-date-20261031-01-local-prepared.json).

Production endpoint у конфігурації `http://tcm.lab`, project 1, tcm-ai-prod. Читання feature і case через MCP повернуло `fetch failed`. Читання/зміни/імпорт production поки не завершені; очікування продукту збережено незалежно від цього блокування.

## TCM після запуску та критерії завершення

Local TCM **завершено і перевірено**: [REQ/AC](http://localhost:18100/projects/1?feature=128), [TC-REL-RECEIVED-DATE-008](http://localhost:18100/test-cases/2266), [новий прогін 400](http://localhost:18100/test-runs/400). ERP environment=dev, remoteRunId=`relocation-missing-received-date-dev-20261031-01`. Імпорт matched=5, unmatched=[], outOfScope=[], статус COMPLETED; **5 PASS**, configuration failures=0. Feature/AC/TC перечитані, документація збігається з джерелом, automation links збережені, executionStatus усіх п'яти виконаних кейсів PASS перевірено окремим GET. [Повний readback](relocation-missing-received-date-20261031-01-local-run-verified.json), [фактичний payload](relocation-missing-received-date-20261031-01-tcm-import.json). Історичні прогони та попередні FAIL збережено.

AI import local повернув 405; використано штатний `/api/autotest/runs`. Перша спроба допоміжним скриптом додала до remoteRunId суфікс фічі: 65 символів проти ліміту 64 у TCM, отримано 500. Перед виправленим запитом прочитано останні прогони — такого виконання не було. Опубліковано з початковим ID (48 символів) без суфікса; прогін 400 збережений успішно. Це помилка підготовки імпорту, не дефект ERP і не причина змінювати PASS тестів.

Production TCM **заблоковано**: MCP `fetch failed`, DNS `tcm.lab` → `[Errno 11001] getaddrinfo failed`. Вимога/AC/TC та новий результат у production не синхронізовані. [Пакет для відновлення](relocation-missing-received-date-20261031-01-production-pending.json) збережено; numeric IDs local у production не передаються. Умова продовження — доступний DNS/маршрут до tcm.lab. Потім прочитати чинні production об'єкти, визначити його DB IDs, оновити лише погоджені поля, імпортувати той самий remoteRunId й перевірити readback. Жодних зовнішніх bug issues не створювали: дефект на поточному dev не відтворено.

Погоджене API-покриття та перевірки тестового коду виконані, докази збережені, cleanup і local TCM підтверджені. Єдина незавершена частина повного workflow — production TCM. Загальний AC-03 також містить UI та інші сценарії поза scope цього API-ретесту; PASS цього прогону не означає повну перевірку фічі.
