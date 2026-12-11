# Production TCM недоступний

Endpoint: http://tcm.lab, project 1, tcm-ai-prod.

- MCP search_test_cases: fetch failed.
- Прямий AI API зі штатним токеном, поза sandbox: URLError [Errno 11001] getaddrinfo failed.
- DNS-ім’я tcm.lab не розв’язується; production записи не прочитані й не змінені.
- Pending контракт/кейси: tcm-pending-payload.json; результати буде збережено окремо після фактичного запуску.
- Умова продовження: відновлений DNS/мережевий доступ до tcm.lab. Після цього виконати scripts/sync_tcm_crew_return_no_cash.py --environment production з --audit та --results, перевірити readback.
- Local MCP tcm-ai фактично налаштований на http://localhost:8100; він не використаний для local TCM. Прямий local API на http://localhost:18100 доступний.
