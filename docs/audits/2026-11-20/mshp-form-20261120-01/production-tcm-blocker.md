# Production TCM — блокування синхронізації

Endpoint http://tcm.lab, project1, MCP tcm-ai-prod. MCP get_feature REQ-MSHP повернув fetch failed; незалежний прямий AI GET власним production-токеном не дійшов до сервера: Errno11001 getaddrinfo failed. Production-об'єкти цього виклику не прочитані, змін і імпортів у production TCM не виконано. Production ERP не тестувався.

Local TCM18100 спочатку був недоступний через зупинений tcm-local-postgres-1; backend логував UnknownHostException: postgres та перезапускався. Запущено тільки цей наявний контейнер PostgreSQL, без зміни конфігурації/даних. PostgreSQL і TCM стали healthy; local-синхронізація виконується незалежно від production.

Після відновлення DNS/доступу production застосувати підготовлену вимогу/AC/кейси та фактичні окремі прогони. Команда виконується з кореня erp-auto-test, читає поточні об'єкти перед змінами, зберігає стабільні ID і перечитує після:

```powershell
python scripts/sync_tcm_mshp_form.py --environment production --audit docs/audits/2026-11-20/mshp-form-20261120-01 --results docs/audits/2026-11-20/mshp-form-20261120-01/mshp-form-dev-20261120-01/feature-tcm-import.json docs/audits/2026-11-20/mshp-form-20261120-01/mshp-form-dev-20261120-02/feature-tcm-import.json --regression-results docs/audits/2026-11-20/mshp-form-20261120-01/mshp-form-dev-20261120-01/regression-tcm-import.json docs/audits/2026-11-20/mshp-form-20261120-01/mshp-form-dev-20261120-02/regression-tcm-import.json docs/audits/2026-11-20/mshp-form-20261120-01/mshp-form-ui-retest-20261120-03/regression-tcm-import.json
```

RemoteRunId кожного виконання стабільний. Початкові SKIP позначені TEST_SETUP_ERROR; два історичні FAIL регресії позначені TEST_BUILD_ERROR, успішний ретест окремий. Історичні статуси не переписуються. Нові вимоги/6 AC/7 кейсів і3 зміни наявних кейсів збережені у tcm-pending-payload.json. Облікових даних у файлах немає.
