# Відновлення stage TCM і синхронізація збережених результатів

Дата: 15.12.2026, Europe/Kyiv. Ціль: `http://localhost:18100`, project 1.
Підстава: явний запит запустити stage TCM і синхронізувати вимогу, кейси та два збережені прогони без повторного запуску ERP-тестів.

## Відновлення сервісу

В ізольованому Compose-проєкті `tcm-local` контейнер `tcm-local-postgres-1` був зупинений (exit 255),
а `tcm-local-tcm-1` перезапускався через відсутність з'єднання з `postgres`.
Запущено наявний контейнер БД командою `docker start tcm-local-postgres-1`,
після цього перезапущено `tcm-local-tcm-1`.
Збережені volumes і конфігурація використані без змін; образи не перебудовувалися.
Flyway перевірив 29 міграцій, schema version 28 актуальна, нових міграцій немає.
PostgreSQL і TCM мають Docker health `healthy`.
TCM доступний на `127.0.0.1:18100`, `/login` повертає HTTP 200 також через `localhost`.

ERP-тести та runner jobs не запускалися. Production TCM не змінювався.
Синхронізація виконується штатним `scripts/sync_tcm_equipment_bulk_edit.py --environment stage`.
MCP налаштований на інший порт; використовується AI API погодженого stage endpoint.

## Вимога й кейси

Оновлено існуючу [REQ-EQU-BULK-EDIT](http://localhost:18100/features/153), усі 6 AC та 9 автоматизованих кейсів зі збереженням стабільних business IDs.
Нових вимог, AC чи кейсів не створено; [definitions sync і перевірка](stage-definitions.md).
Збережені title, expectedResult, steps та automation links усіх кейсів перевірено повторним GET.
Окремо точно зіставлено документацію та повні тексти всіх 6 AC з локальною вимогою,
а також [TC-EQU-BULK-UI-001](http://localhost:18100/test-cases/1710), його feature/AC та automation=true.

## Збережені прогони

| remoteRunId | Stage TCM | Фактичні результати | ERP environment |
| --- | --- | --- | --- |
| `equipment-bulk-overflow-20261214-01` | [Прогін 268](http://localhost:18100/test-runs/268) | 8 PASS / 1 FAIL (помилка вимірювання тесту) | dev |
| `equipment-bulk-overflow-20261214-01-retest` | [Прогін 269](http://localhost:18100/test-runs/269) | 1 PASS | dev |

Використовуються початкові remoteRunId й executedAt від 14.12.2026.
FAIL не замінюється на PASS; успішний повтор зберігається окремим прогоном.
Джерела: `target/equipment-bulk-overflow-20261214-01/dev/tcm-payload.json` та
`target/equipment-bulk-overflow-20261214-01/retest/tcm-payload.json`.
Перший import: matched=9, created=9, unmatched=0, outOfScope=0;
другий: matched=1, created=1, unmatched=0, outOfScope=0.
Кожен прогін перечитано; склад кейсів, статуси, ERP environment, executedAt та пояснення технічного FAIL точно відповідають payload.
Докази: [прогін 268](attempt-1/stage-equipment-bulk-overflow-20261214-01-results.md),
[прогін 269](retest/stage-equipment-bulk-overflow-20261214-01-retest-results.md),
[остаточна звірка та SHA256 джерел](final-readback.md).

**Роботу завершено.** Stage TCM і PostgreSQL залишені в стані running/healthy.
Вимога, 6 AC, 9 кейсів та обидва прогони синхронізовані й перевірені.
ERP-тести повторно не запускалися; production TCM не змінювався.
Попереднє блокування stage зняте; історичні невдалі спроби від 14.12.2026 збережені.
