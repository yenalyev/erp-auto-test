# Повторна синхронізація зі stage TCM

Дата: 14.12.2026, Europe/Kyiv. Підстава: явний запит повторити синхронізацію вимоги, кейсів і двох збережених прогонів без запуску ERP-тестів.
Ціль: `http://localhost:18100`, project 1. Production TCM не змінювався.

**Статус: заблоковано доступністю stage TCM.**

Виконано штатний sync script з новим явним параметром `--environment stage`.
Перша спроба й повторна поза мережевою пісочницею завершилися однаково:
`<urlopen error [WinError 10061] No connection could be made because the target machine actively refused it>`.
[Збережена помилка](stage-sync-error.md).
Запит зупинився на початковому GET пошуку кейсів; жодного запису в stage не виконано.
Повторювати залежні імпорти за незмінної відмови з'єднання немає підстав.

| Частина | Результат |
| --- | --- |
| REQ-EQU-BULK-EDIT, 6 AC, 9 кейсів | Не синхронізовано: endpoint відхиляє з'єднання |
| `equipment-bulk-overflow-20261214-01`: 8 PASS / 1 технічний FAIL | Не імпортовано: те саме блокування |
| `equipment-bulk-overflow-20261214-01-retest`: 1 PASS | Не імпортовано: те саме блокування |
| ERP-тести | Не запускалися |
| Production TCM | Не змінювався; історичні прогони 589 і 590 збережені |

Обидва native payload на місці й читаються:
`target/equipment-bulk-overflow-20261214-01/dev/tcm-payload.json` і
`target/equipment-bulk-overflow-20261214-01/retest/tcm-payload.json`.
Їхні архівні копії: [перший прогін](../attempt-1/results-payload.md), [ретест](../retest/results-payload.md).
Визначення вимоги й кейсів збережені в `docs/REQ-EQU-BULK-EDIT.md` та `scripts/sync_tcm_equipment_bulk_edit.py`.

Для продовження потрібен доступний stage TCM за погодженою адресою.
Після цього виконати definitions sync, два imports з початковими remoteRunId та readback.
Повторний запуск ERP-тестів не потрібен. Параметр `--environment stage` обмежує всі ці операції лише stage TCM.
Синтаксис оновленого Python script перевірено через `py_compile`.
