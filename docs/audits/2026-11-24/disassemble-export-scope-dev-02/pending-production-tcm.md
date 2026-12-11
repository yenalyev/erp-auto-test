# Відкладені зміни production TCM — Розбір / Excel

24.11.2026 користувач явно попросив зберегти зміни для production TCM і заповнити
пізніше, оскільки сервіс недоступний. Чинний endpoint — `http://tcm.local`, project 1.
DNS цього hostname не працює. Не підміняти endpoint на `tcm.lab`.

Збережено [незмінний пакет](pending-production-tcm.json), без токенів:

- REQ-MFG-DIS, AC-03: експорт не розкриває недоступні локації; для змішаних ID
  допустимі 403 або 200 із точними дозволеними записами.
- Документація вимоги та чотири існуючі кейси TC-DIS-XLSX-API-001/002, UI-001/002.
- API-002 тепер перевіряє B, [A,B], [B,A], [A,A,B], незмінність snapshot і прав.
- Новий фактичний прогін ERP dev: 4 PASS / 0 FAIL / 0 SKIP, конфігураційних помилок немає.
- `remoteRunId=disassemble-export-scope-dev-20261124-02` для ідемпотентного імпорту.
- Cleanup підтверджений. Stage TCM уже синхронізовано: run 450.

Після відновлення сервісу прочитати актуальні feature/AC/cases. Оновити лише блок
`<!-- disassemble-excel:start -->` ... `<!-- disassemble-excel:end -->`, узгоджений
текст AC та кейси за стабільними ID; зберегти числові ID саме production TCM.
Імпортувати збережений прогін із тим самим remoteRunId, підставивши актуальний
production feature DB id. Повторним GET звірити тексти, зв'язки, automation=true,
статуси всіх чотирьох результатів та environment=dev. Історію зберегти.

Наявний runner синхронізації (перед виконанням звірити його константи з frozen JSON):

```powershell
python scripts/sync_tcm_disassemble_excel.py --base-url http://tcm.local --audit docs/audits/2026-11-24/disassemble-export-scope-dev-02/production-published --results docs/audits/2026-11-24/disassemble-export-scope-dev-02/feature-run-payload.json
```

Цю команду в поточному виконанні після вказівки користувача **не запускали**.
Майбутню автоматизацію не створювали. Джерело результатів і межі перевірки:
[звіт](report.md), [результати](feature-results.json).
