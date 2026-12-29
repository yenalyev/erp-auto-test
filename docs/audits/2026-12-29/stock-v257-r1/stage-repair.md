# Відновлення Stage TCM · 29.12.2026

[Проєкт 1 · REQ-REM-DATE](http://localhost:18100/projects/1?feature=231) · [Перевірені критерії та кейси](stage-actual.md)

## Причина та виправлення

Локальний сервіс tcm-local-tcm-1 на 127.0.0.1:18100 працює з БД tcm контейнера tcm-local-postgres-1. У її Flyway історії початкова версія 15 типу BASELINE. Міграція V12__revisions.sql для чистого встановлення передбачає created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP. Черговість BASELINE не гарантує застосування старих DDL. На цій БД колонка мала NOT NULL без DEFAULT. Точну подію, після якої залишилася така схема, не встановлено.

У RevisionJournal.write JDBC INSERT не заповнює created_at. Обробник @PrePersist сутності Revision під час JDBC INSERT не викликається. PostgreSQL відхиляв запис журналу ревізій і сервіс повертав 500.

Після перевірки БД, feature 231, baseline та стану колонки виконано в транзакції з lock_timeout 3s лише

```sql
ALTER TABLE public.revisions ALTER COLUMN created_at SET DEFAULT CURRENT_TIMESTAMP;
```

Обмеження NOT NULL залишилося чинним. Перед зміною і після неї до синхронізації — 1 369 рядків, max(id) 1502. Зміна зберігається в PostgreSQL. Старі рядки, файли сервісу, образи та міграції не змінювалися. Після відновлення старого дампа схеми варто повторно перевірити DEFAULT. Інші інсталяції TCM не змінювалися.

## Перевірка через AI API

Запис і повторне читання вимоги та AC-04, AC-07, AC-08 успішні. Усі шість нових кейсів збережено з automation=true, перевірено зв’язки, кроки, очікувані результати й ID автотестів. [API-005](http://localhost:18100/test-cases/3130), [API-006](http://localhost:18100/test-cases/3131), [API-007](http://localhost:18100/test-cases/3132), [UI-007](http://localhost:18100/test-cases/3133), [UI-008](http://localhost:18100/test-cases/3134), [MIG-001](http://localhost:18100/test-cases/3135).

| Запис | Середовище ERP | PASS | FAIL | Перевірка |
|---|---|---:|---:|---|
| [510](http://localhost:18100/test-runs/510) | local | 1 | 0 | [Міграції](stage-migration.md) |
| [511](http://localhost:18100/test-runs/511) | dev | 9 | 6 | [Початковий набір](stage-dev2.md) |
| [512](http://localhost:18100/test-runs/512) | dev | 4 | 1 | [Повторна звірка](stage-dev3.md) |
| [513](http://localhost:18100/test-runs/513) | local | 1 | 0 | [Розширена перевірка](stage-migration2.md) |

У 511 чотири параметри невалідної дати утворюють один кейс. 512 містить повтор п’яти кейсів після виправлення тестової передумови. Історію виконань збережено. Усі 22 результати повторно звірено за ID, середовищем і статусом. Кожен із чотирьох remote_run_id присутній рівно один раз. У БД після синхронізації 11 нових ревізій проєкту від 1510 до 1520, з них 0 без created_at.
