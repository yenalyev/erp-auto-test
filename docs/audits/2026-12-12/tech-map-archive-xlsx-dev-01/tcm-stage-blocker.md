# Stage TCM — блокування синхронізації

Очікуваний endpoint: `http://localhost:18100`, project `1`.

GET `/api/ai/projects/1/features/REQ-MFG-XLSX-TECH-MAPS` відхилений на рівні TCP: `ConnectionRefusedError / WinError 10061`. Перевірено також поза мережевим sandbox. До читання об'єкта, запису вимог, кейсів або результатів виконання не дійшло. Застарілий MCP `localhost:8100` не використано як заміну.

Локальний Docker daemon також недоступний: `dockerDesktopLinuxEngine` pipe відсутній. Сторонні сервіси чи їх налаштування не змінювалися.

## Підготовлені активи

- Вимога й AC: `docs/REQ-MFG-XLSX-TECH-MAPS.md`.
- Вісім кейсів та стабільні automation IDs: `scripts/sync_tcm_tech_map_excel.py`.
- Фактичні результати першого й фінального прогонів, готові import payload та докази: [01](tech-map-archive-dev-01-results.md), [02](tech-map-archive-dev-02-results.md).
- Виправлений cleanup і його повторна перевірка: [initial cleanup](initial-cleanup-recheck.md); фінальні cleanup-хуки обох класів PASS.

## Умова продовження

Відновлений AI API stage TCM на `localhost:18100` із чинним stage-токеном. Після цього із кореня репозиторію виконати:

```powershell
python -X utf8 scripts/sync_tcm_tech_map_excel.py --environment stage --preview --audit docs/audits/2026-12-12/tech-map-archive-xlsx-dev-01
python -X utf8 scripts/sync_tcm_tech_map_excel.py --environment stage --audit docs/audits/2026-12-12/tech-map-archive-xlsx-dev-01
python -X utf8 scripts/sync_tcm_tech_map_excel.py --environment stage --audit docs/audits/2026-12-12/tech-map-archive-xlsx-dev-01 --import-results .tmp/tech-map-archive-dev-01-tcm-results.json
python -X utf8 scripts/sync_tcm_tech_map_excel.py --environment stage --audit docs/audits/2026-12-12/tech-map-archive-xlsx-dev-01 --import-results .tmp/tech-map-archive-dev-02-tcm-results.json
```

Визначення й результати читати після запису; скрипт перевіряє readback. `remoteRunId` збережені для ідемпотентного імпорту. Усі результати належать ERP **dev**, незалежно від TCM, у який їх імпортовано. Якщо `.tmp` очищено, JSON payload можна відновити з розділу «TCM import payload» відповідного Markdown-звіту; історію configuration FAIL початкового прогону наведено в тому ж звіті.
