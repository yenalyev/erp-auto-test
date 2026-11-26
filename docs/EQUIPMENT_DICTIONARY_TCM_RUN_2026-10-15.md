# Повний прогін довідника «Обладнання» на dev — 15.10.2026

**13 PASS, 0 FAIL, 0 SKIP; один TestNG suite Equipment Dictionary.**
7 API та 6 UI, включно з узгодженими назвами «Назва моделі» та «Автор».
Початок: 2026-10-15T12:09:50 EEST; завершення: 2026-10-15T12:11:03 EEST; Europe/Kyiv.
Maven: BUILD SUCCESS, 1 хв 31 с.

## Результати

- TC-EQD-API-001: PASS (429 мс).
- TC-EQD-API-002: PASS (451 мс).
- TC-EQD-API-003: PASS (1675 мс).
- TC-EQD-API-004: PASS (2254 мс).
- TC-EQD-API-005: PASS (1724 мс).
- TC-EQD-API-006: PASS (2143 мс).
- TC-EQD-API-007: PASS (1304 мс).
- TC-EQD-UI-001: PASS (2412 мс).
- TC-EQD-UI-002: PASS (1767 мс).
- TC-EQD-UI-003: PASS (2463 мс).
- TC-EQD-UI-004: PASS (3755 мс).
- TC-EQD-UI-005: PASS (3944 мс).
- TC-EQD-UI-006: PASS (7507 мс).

## TCM

Production TCM, project 1, REQ-EQU-DICT:
детальний звіт цього фактичного виконання збережений у документації вимоги через mcp__tcm_ai_prod__update_feature
і перевірений повторним читанням. Специфікацію збережено.

**Окремий нативний Test Run не створений; execution statuses кейсів не оновлені.**
Поточний MCP має get/list test runs та get test case results, проте не має create/import run.
Autotest API відхилив налаштований reporting credential з HTTP 401 ще до виконання тестів.
За вказівкою користувача також перевірено наявний production MCP credential: API імпорту його не приймає (HTTP 401).
Локальний токен до production не застосовувався.

Для подальшого нативного імпорту готовий JSON із 13 фактичними результатами цього ж прогону:
[tcm-run-import.json](../target/equipment-dictionary-dev-results-1792055367381-366088/tcm-run-import.json).
Повторювати тести для імпорту не потрібно.
Операцію `import_test_run` реалізовано в TCM і відправлено в `master` комітом
`ad4205d87f265bdf1a210aeb00a49da37086189e` (`feat: import automated test runs through MCP`).
Вона використовує наявний AI-токен MCP, створює нативний Test Run та оновлює статуси
через стандартний імпортер. Повтор з тим самим `remoteRunId` оновлює наявний прогін.
Перевірки реалізації: 37 backend-тестів, включно з інтеграційним тестом PostgreSQL,
і тест реального MCP stdio-протоколу — успішні.

Після пушу виклик `import_test_run` зі збереженим JSON до production повернув
`405 Method Not Allowed`; endpoint `POST /api/ai/projects/1/test-runs/import`
ще не розгорнутий. Дані виконання не імпортовані. Потрібне оновлення production
backend до цього коміту; після нього використати той самий JSON і `remoteRunId`.

## Артефакти

Ідентифікатор виконання: equipment-dictionary-dev-results-1792055367381-366088.

- [Лог Maven](../target/equipment-dictionary-dev-results-1792055367381-366088.log).
- [JUnit XML](../target/equipment-dictionary-dev-results-1792055367381-366088/junit.xml).
- [TestNG XML](../target/equipment-dictionary-dev-results-1792055367381-366088/testng-results.xml).
- [Підсумок JSON](../target/equipment-dictionary-dev-results-1792055367381-366088/summary.json).

Власні отримання, категорії та локації прибрані; configuration failures немає.
Відоме обмеження DELETE equipment_model описане у [тест-плані](REQ-EQU-DICT.md).
