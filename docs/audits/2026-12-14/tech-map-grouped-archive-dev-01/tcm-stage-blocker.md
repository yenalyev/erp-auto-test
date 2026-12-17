# Stage TCM — недоступний endpoint

14.12.2026, очікуваний endpoint `http://localhost:18100`, project 1. GET вимоги `REQ-MFG-XLSX-TECH-MAPS` відхилено на рівні TCP: `ConnectionRefusedError / WinError 10061`, перевірка виконувалася поза мережевим sandbox.

Вимогу, AC і кейси stage не вдалося прочитати, тому записи не змінювалися. Результати нового dev-прогону також не синхронізовані зі stage. Застарілий MCP `localhost:8100` не використано як заміну.

Після відновлення stage AI API потрібні читання поточного стану, запис нових визначень та імпорт фактичних результатів із readback:

```powershell
python -X utf8 scripts/sync_tcm_tech_map_excel.py --environment stage --preview --audit docs/audits/2026-12-14/tech-map-grouped-archive-dev-01
python -X utf8 scripts/sync_tcm_tech_map_excel.py --environment stage --audit docs/audits/2026-12-14/tech-map-grouped-archive-dev-01
python -X utf8 scripts/sync_tcm_tech_map_excel.py --environment stage --audit docs/audits/2026-12-14/tech-map-grouped-archive-dev-01 --import-results .tmp/tech-map-grouped-archive-dev-20261214-01-tcm-results.json
```

Нові визначення містяться у `docs/REQ-MFG-XLSX-TECH-MAPS.md` та `scripts/sync_tcm_tech_map_excel.py`; стабільні ID збережено. Import payload зберігається також у Markdown-звіті результатів цього прогону, щоб його можна було відновити після очищення `.tmp`. Повторно використовувати `remoteRunId=tech-map-grouped-archive-dev-20261214-01` для ідемпотентного імпорту; environment результатів — ERP `dev`. Старі прогони 577/578 не змінювати.
