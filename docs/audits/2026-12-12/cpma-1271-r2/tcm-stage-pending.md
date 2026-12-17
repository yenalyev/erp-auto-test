# Stage TCM — синхронізація заблокована

2026-12-12, Europe/Kyiv. Погоджений endpoint http://localhost:18100, project 1. Перевірка доступності повернула WinError 10061: машина відхилила TCP-з'єднання. Конектор tcm-ai налаштований на localhost:8100, тому його не використано замість погодженого endpoint.

REQ-INVNAME-EXPORT, AC-01–04, сім TC-INVNAME-EXP-API/UI кейсів та результати поточного r2 не синхронізовані до stage. Фактичний стан stage не підтверджений. Production TCM обробляється незалежно через http://tcm.local.

Після відновлення stage виконати з кореня erp-auto-test:

```powershell
python scripts/sync_tcm_invoice_name_export.py --environment stage --audit-dir docs/audits/2026-12-12/cpma-1271-r2
python scripts/sync_tcm_invoice_name_export.py --environment stage --audit-dir docs/audits/2026-12-12/cpma-1271-r2 --import-results docs/audits/2026-12-12/cpma-1271-r2/cpma-1271-dev-20261212-r2-tcm-payload.json
python scripts/sync_tcm_invoice_name_export.py --environment stage --audit-dir docs/audits/2026-12-12/cpma-1271-r2 --verify-results docs/audits/2026-12-12/cpma-1271-r2/cpma-1271-dev-20261212-r2-tcm-payload.json
```

Суміжний прогін публікується окремо до REQ-REL-COL через наявний transport.import_results з environment=stage та payload cpma-1271-adjacent-dev-20261212-r2-tcm-payload.json. Перед імпортом прочитати наявні REQ/кейси, після — перевірити run items і executionStatus кейсів. Зберігати remoteRunId r2 для ідемпотентного повтору. Повторний ERP-прогін лише для публікації збережених фактичних результатів не потрібний.
