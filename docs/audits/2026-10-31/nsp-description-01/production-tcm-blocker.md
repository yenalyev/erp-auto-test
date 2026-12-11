# Production TCM: синхронізацію заблоковано

Endpoint за конфігурацією: `http://tcm.lab`, project1, MCP `tcm-ai-prod`.

- `search_test_cases(q="несерійн")` → `fetch failed`.
- `get_feature(featureId="REQ-NON-SER-MAN")` → `fetch failed`.
- Прямий read-only запит до того самого endpoint поза sandbox → `URLError [Errno11001] getaddrinfo failed`.
- Production ERP не використовувався; перевірка ERP відбувалась лише на dev.
- Вимоги, кейси та результати production TCM не змінені. Повторна синхронізація потребує відновленого DNS/доступу до tcm.lab або справного MCP.

Підготовлені дані: `tcm-pending-payload.json`, окремі `*-tcm-import.json`. Спочатку прочитати поточні production feature/AC/cases, оновити AC-18 і п'ять кейсів зі збереженням інших вимог; імпортувати фактичні прогони з незмінними remoteRunId, використавши production feature DB ID; повторно прочитати й звірити записи. Local feature DB ID не переносити без перевірки.
