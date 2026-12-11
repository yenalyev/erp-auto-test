# Production TCM — синхронізація заблокована

2026-10-31 Europe/Kyiv. Endpoint http://tcm.lab, project1, server tcm-ai-prod.

MCP get_feature REQ-NSP-OUTPUT повернув `fetch failed`. Незалежний прямий GET AI API з production-обліковими даними свого MCP також не дістався сервера: `URLError: [Errno 11001] getaddrinfo failed` для tcm.lab. Токени не виводилися й не копіювалися до доказів.

Поточні production-об'єкти не прочитані, жодних змін production TCM у цьому виклику не виконано. Local TCM http://localhost:18100 оновлюється незалежно. Production ERP не тестується.

Після відновлення DNS/доступу застосувати вузьке оновлення AC-01 і UI001, прочитати всі11 кейсів та імпортувати фактичний результат:

```powershell
python scripts/sync_tcm_nsp_output_retest.py --environment production --audit C:/Users/gigam/IdeaProjects/erp-auto-test/docs/audits/2026-10-31/nsp-output-20261031-01 --results C:/Users/gigam/IdeaProjects/erp-auto-test/docs/audits/2026-10-31/nsp-output-dev-20261031-02-tcm-import.json
```

Скрипт зберігає before, змінює лише дочірню REQ-NSP-OUTPUT/AC-01/UI001, перевіряє незмінність решти AC, automation-зв'язки й повторно читає прогін. RemoteRunId стабільний, повторний імпорт не створює новий прогін цього самого виконання.
