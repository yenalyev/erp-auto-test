# Аналітика — Підрозділи — правки: dev

Дата: 2026-10-27, Europe/Kyiv. Фактичний backend: `https://dev.cukerochka.sbs/server`.
Висновок: **примітка й числове сортування підтверджені; обмеження джерела переміщень не підтверджене через блокування виконання**. Фічу повністю перевіреною не вважаємо.

## Результат вимог

- **AC-04 — PASS.** На реальній сторінці є «Використано та отримано (від цукрарні)». Примітка залишається після вимкнення всіх категорій через UI.
- **AC-06 — PASS.** Створені ізольовані батальйони 10,2,1 показані в порядку 1,2,10 на вкладках «За період» і «Залишки». Усі власні рядки присутні, нульові суми збережено, «Разом» останній. Відповіді API не підмінялися.
- **AC-05 — BLOCKED.** Користувач підтвердив постійне обмеження джерела Цукрарнею. Підготовлено власний ресурс, джерело-нащадок Цукрарні, сторонній корінь і батальйон-отримувач. Підтверджені переміщення 7+5 одиниць створили фізичний залишок 12, але позитивне отримання не стало видимим в аналітиці за 75 секунд: `receivedAmount=0`. Локальний SUT читає матеріалізоване подання з погодинним оновленням; фактичну свіжість dev-подання окремо довести не вдалося. Це не підтверджує правильність фільтра й не виключає продуктового дефекту. У заключній спробі API-arrange заблокований таймаутом OAuth-логіну до форми `#username`.

## Фактичні прогони

Підсумки нижче — **кількість TestNG-виконань**, без configuration methods.

- Початковий domain suite, **13:30:29**: **3 PASS / 4 FAIL / 3 SKIP**, додатково один configuration FAIL у cleanup. [TestNG](unit-analytics-initial-20261027T133029-testng.xml), [деталі й докази](unit-analytics-initial-20261027T133029-results.json).
- Повтор нових перевірок, **13:38:27**: **3 PASS / 0 FAIL / 3 SKIP**, один configuration FAIL архівації ресурсу через нульові складські рядки. [TestNG](unit-analytics-cleanup-retry-20261027T133827-testng.xml), [деталі](unit-analytics-cleanup-retry-20261027T133827-results.json).
- Заключний прогін нових перевірок, **13:41:49**: **3 PASS / 0 FAIL / 3 SKIP**, один configuration FAIL `prepareOwnMovements` через OAuth timeout. Власні API-дані цього виконання не створено; UI-дані прибрано. [TestNG](unit-analytics-verified-20261027T134149-testng.xml), [деталі](unit-analytics-verified-20261027T134149-results.json).
- Framework: **112 PASS / 0 FAIL / 0 SKIP**, `RegressionSuiteCompletenessTest` — PASS. [TestNG](unit-analytics-framework-112-pass.xml). Для локальних HTTP-серверів framework використано запуск із мережевим доступом.

Чотири FAIL початкового suite — TC-UI-UA-001–004: поточний `UNIT_ANALYST` (`3bat`) не має `unit-analytics::view/read`, сторінка повертає 403. Це блокування передумов суміжної регресії, а не підтверджені дефекти трьох правок. Перевірки ізоляції дерева й незалежності залишків від періоду під цим актором не виконані. Права спільного акаунта не змінювалися.

TC-UA-API-001 має три DataProvider-виконання. У TCM вони агреговані в один кейс зі статусом SKIPPED, сумарною тривалістю та причиною. Тому початковий TCM-прогін містить 8 кейсів для 10 виконань, наступні — 4 кейси для 6 виконань. PASS опубліковано лише для фактично пройдених UI-кейсів.

## Cleanup

Виправлено фікстуру тестів: завершені внутрішні переміщення та використані якорі надходжень не можна видаляти. Перед архівацією явно прибираються версійовані рядки **лише власного ресурсу**, включно з нульовими; потім архівуються власні локації та ресурс із повторним читанням.

- Початковий ресурс **6042**, локації **5287,5288,5289,5290,5291**: деактивовано, складські рядки прибрано. [Підтвердження recovery](unit-analytics-initial-cleanup-recovery.json).
- Ресурс другого виконання **6047**, локації **5310,5313,5314,5315,5317**: деактивовано, складські рядки прибрано. [Підтвердження recovery](unit-analytics-second-cleanup-recovery.json).
- Власні батальйони UI-тестів архівовані в `finally`; повторне читання `active=false` пройшло. Докази є в Allure-вкладеннях кожного прогону.
- Незмінна історія переміщень залишається в SUT. Чужі записи не видалялися. Первинні configuration failures збережені в історії; recovery не перетворює їх на PASS.

Остаточну версію фікстури скомпільовано окремо; заключний запуск зроблено через `mvn surefire:test` на підготовлених класах із групою `unit-analytics-corrections`. Повний підтримуваний запуск із компіляцією: `mvn test -Denv=dev -Dsuite=unit-analytics`.

## Автотести й докази

- [Вимоги, AC і повні кроки](../../REQ-UA-001-cukrarnia-corrections.md).
- [UI-тести](../../../src/test/java/com/erp/tests/ui/UnitAnalyticsUiTest.java).
- [API-тест](../../../src/test/java/com/erp/tests/functional/analytics/UnitAnalyticsCorrectionsApiTest.java).
- [Фікстура та cleanup](../../../src/main/java/com/erp/fixtures/UnitAnalyticsCorrectionsFixture.java).
- [Підтримуваний domain suite](../../../src/test/resources/suites/unit-analytics.xml); новий API-клас також зареєстрований у `regression.xml`, UI-клас — у `ui.xml` та `regression.xml`.
- [Скріншот заголовка](unit-analytics-verified-20261027T134149-evidence/a9ab5164-4bc7-48e9-9296-d6819ad84077-attachment.png), [порожній стан](unit-analytics-verified-20261027T134149-evidence/c071cc29-7e41-42ef-84a9-28f452e816a3-attachment.png).
- [Порядок за період](unit-analytics-verified-20261027T134149-evidence/f3497376-c191-4717-87ce-e89e89f41ff4-attachment.png), [порядок залишків](unit-analytics-verified-20261027T134149-evidence/bd366da6-a125-47a6-a153-0c33a84f5d87-attachment.png).
- [Індекс прогонів і всіх збережених вкладень](unit-analytics-run-index.json).

## TCM

**Production — синхронізовано та прочитано повторно.** [REQ-UA-001, AC-04–06](http://tcm.lab/projects/1?feature=92); збережено попередні AC-01–03. Кейси з виконуваними автотестами та automation=true:
[TC-UI-UA-005](http://tcm.lab/test-cases/2195), [TC-UI-UA-006](http://tcm.lab/test-cases/2196), [TC-UI-UA-007](http://tcm.lab/test-cases/2197), [TC-UA-API-001](http://tcm.lab/test-cases/2198).

Фактичні прогони ERP **dev** у production TCM: [початковий №184](http://tcm.lab/test-runs/184), [cleanup retry №183](http://tcm.lab/test-runs/183), [заключний №185](http://tcm.lab/test-runs/185). Збіг статусів, scope, зв'язків і environment перевірено через MCP. [Readback](unit-analytics-production-verified.json).

**Local — вимоги та кейси синхронізовано й прочитано повторно; результати прогонів не імпортовано.** [REQ-UA-001](http://localhost:18100/projects/1?feature=92),
[TC-UI-UA-005](http://localhost:18100/test-cases/2109), [TC-UI-UA-006](http://localhost:18100/test-cases/2110), [TC-UI-UA-007](http://localhost:18100/test-cases/2111), [TC-UA-API-001](http://localhost:18100/test-cases/2112).
У readback цих кейсів лишається NOT_RUN. Конектор `tcm-ai` налаштований на порт 8100, тому використано погоджений `http://localhost:18100` напряму. AI endpoint імпорту повертає **405**, підтримуваний autotest endpoint — **500 Internal Server Error**. Подальше повторення цього незмінного збою припинено.

[Local readback вимог і кейсів](unit-analytics-local-readback.json), [помилка імпорту](unit-analytics-local-verified-run.json). Дані для повторної синхронізації з тими самими remoteRunId збережено:
[початковий payload](unit-analytics-initial-20261027T133029-tcm-import.json), [cleanup retry payload](unit-analytics-cleanup-retry-20261027T133827-tcm-import.json), [заключний payload](unit-analytics-verified-20261027T134149-tcm-import.json).

## Неперевірене

Потрібен контрольований повтор AC-05 після доступного OAuth-логіну й підтвердженої актуалізації аналітичного подання. Також лишається суміжна регресія TC-UI-UA-001–004 із належно підготовленим актором. Продуктові репозиторії `tk` і `tk-ui` не змінювалися; зовнішні баг-тікети не створювалися.
