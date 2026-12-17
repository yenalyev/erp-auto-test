# Причина дублювання ресурсів у Excel та зв'язок із CPMA-1298

2026-12-14, Europe/Kyiv. ERP dev. Продуктовий код і дані не змінювалися.

**Причина — OFFSET-пагінація по 500 рядків без ORDER BY, під час якої PostgreSQL змінює custom Seq Scan на generic Index Scan. Поле відповідальної служби не є причиною дублювання.** Старий набір колонок без responsible_unit відтворив ті самі повтори й пропуски; небезпечний цикл експорту є в коді ще від 2026-04-15.

## Контрольований експеримент

Один snapshot dev PostgreSQL 17.5: transaction_read_only=on, REPEATABLE READ, plan_cache_mode=auto. Тільки SELECT, EXPLAIN і локальний statement_timeout; наприкінці ROLLBACK та закриття connection. Жодних INSERT/UPDATE/DELETE/DDL.

Таблиця resource: **17 402 рядки, 17 402 унікальні ID**, PRIMARY KEY(id). Дубльованих ресурсів у БД немає. Міграція V263 додавання служби успішна.

| Вибірка тих самих даних | Рядків | Унікальних ID | Повторених ID | Пропущених ID |
|---|---:|---:|---:|---:|
| Поточні колонки зі службою, bind-параметри, без сортування | 17 402 | 16 931 | **471** | **471** |
| Старі колонки без responsible_unit, ті самі параметри | 17 402 | 16 931 | **471** | **471** |
| Поточні колонки + ORDER BY id | 17 402 | 17 402 | **0** | **0** |
| Поточні колонки без сортування, prepareThreshold=0 тільки в моєму Statement | 17 402 | 17 402 | 0 | 0 |

У старій і поточній проєкціях однакові **всі ID та позиції повторів, а також списки пропущених ресурсів**. ID 6346 повторився у рядках 3822 і 5760, як у справжньому Excel.

Докази: [повний SQL-дослід](database-bound-predicate-probe.md), [автоматичні звірки](causal-comparison.md), [код відтворення](../../../../scripts/ResourceExportPaginationProbe.java).

## Механізм

ExportDbFacade#createSheetResources викликає ResourceService#getByParameters → repository.findAll(specification, pageable):

```java
resourceService.getByParameters(
    ResourceFilter.builder().build(),
    PageRequest.of(pageNumber, PAGE_SIZE)); // 500; Sort не передано
```

Порожній ResourceFilter залишає тільки predicate id > 0. Новий фільтр служби не додає умови, бо responsibleUnit=null.

У pg_stat_statements знайдено фактичний нормалізований Hibernate SQL **зі службою і без неї**:

```sql
SELECT ... FROM resource r1_0
WHERE r1_0.id > $1
OFFSET $2 ROWS FETCH FIRST $3 ROWS ONLY
```

Тут немає ORDER BY або JOIN, який множив би ресурсні рядки. [SQL із dev](actual-export-statements.md).

На свіжому JDBC connection із default prepareThreshold=5:

| Порція, від нуля | Стан |
|---|---|
| 0–3 | Unnamed statement, custom Seq Scan |
| 4–8 | Named prepared statement; п'ять custom plans, Seq Scan |
| **9** | **generic_plans=1, custom_plans=5; Index Scan по resource_pkey** |
| 10–34 | Продовження з generic Index Scan |

До переходу OFFSET відраховує позиції у фізичному порядку таблиці, після — у порядку індексу ID. Один ресурс потрапляє в уже прочитаний і ще не прочитаний діапазони; інші не потрапляють до жодної порції. Так отримано **471 повтор і 471 пропуск без конкурентних змін даних**.

EXPLAIN EXECUTE підтверджує generic Index Scan з Index Cond: (id > $1). Документація відповідає вимірам: [pgJDBC server prepare](https://jdbc.postgresql.org/documentation/server-prepare/) — default prepareThreshold=5; [PostgreSQL PREPARE](https://www.postgresql.org/docs/17/sql-prepare.html) — вибір generic plan після п'яти custom виконань; [LIMIT/OFFSET](https://www.postgresql.org/docs/17/queries-limit.html) — потреба передбачуваного ORDER BY для узгодженої пагінації.

## Збіг із проблемним Excel і нестабільність

Для файла TC-RES-XLS-ID-API-002 r2 порівняно SHA-256 послідовності ID кожної повної порції: **34 із 34 точно збігаються** з відтворенням. Усі 471 повторений ID і номери їхніх рядків теж збігаються.

Історичний файл має 17 400 рядків; поточна БД — 17 402, бо пізніший UI-тест створив ще два ресурси. Вони змінюють лише неповну останню порцію. Тепер на контрольованому snapshot доведено й **471 пропущений ID**. Приклади: 405, 810, 873, 1172, 1981; повний список у SQL-доказах.

Початкові діагностичні SELECT з буквальним id > 0 не відтворили помилки: на всіх порціях лишався Seq Scan. Важливий параметризований id > ?, як у Hibernate: generic plan не знає значення 0 і обирає індекс. Спрощені негативні контрольні спроби збережено: [literal](database-probe.md), [prepared із literal predicate](database-prepared-probe.md).

План кешується в межах connection. Новий HTTP export може отримати зі pool вже прогріте з'єднання та від початку читати за одним індексним порядком. Це пояснює, чому чисті файли можливі з тим самим кодом. У збережених чистих книгах усі порції впорядковані за ID від початку; у проблемних — фізичний порядок для 0–8, індексний із 9.

Стан application pool під час історичних запитів не знімався: конкретний cache state чистого HTTP виконання не доведений напряму. Причина повторів доведена окремим ізольованим відтворенням, що збіглося з файлом.

## Зв'язок зі службою

1. Diff CPMA-1298 додає в export тільки заголовок та одинадцяту клітинку; цикл, page size і PageRequest не змінені.
2. Predicate відповідальної служби тут не використовується, оскільки фільтр порожній.
3. Вибірка без responsible_unit відтворила ідентичні 471 повтор і пропуск.
4. Цикл без Sort є в commit **d3f98297 від 2026-04-15**, а також у прямому батьківському commit фічі **981ddcfed605f6f3e02e71ec7e7c062f5ce3c9f6**.

Це **давній дефект експорту, виявлений регресією фічі**. Перезапуск/зміна SQL могли змінити прогрітість cache і момент прояву; вплив конкретного деплою/міграції на історичний cache не встановлювався. Старий backend окремо не деплоївся, БД до міграції не відновлювали.

## Рекомендоване виправлення

Мінімальна продуктова зміна — стабільне сортування за унікальним ID:

```java
PageRequest.of(pageNumber, PAGE_SIZE, Sort.by(Sort.Direction.ASC, "id"))
```

Контроль ORDER BY id повернув усі 17 402 ресурси рівно один раз, включно з переходом на generic plan. prepareThreshold=0 використано лише як діагностичний контроль: без ORDER BY порядок не стає гарантованим, тому це не рекомендований fix.

Якщо потрібен консистентний export під час конкурентних INSERT/DELETE, окремо визначити snapshot policy або keyset pagination. Це додатковий ризик, а не причина доведеного відтворення.

## Ревізії та межі

Backend Forgejo: https://forgejo.faita.army/CandyShop/candyshop-backend.git. Робоче дерево ../tk: codex/planerka, HEAD 6a68b563ff5365ac38b79e34ad2c56f1e898ae7b, dirty; не змінювалося. Прочитано раніше отриману ревізію **159b7b399bac56ff9400b529eb45cb045773899f**, її батька та історію. Повторний fetch тепер відхилено Forgejo через credentials; найновішу ревізію повторно не підтверджено. Фактичний dev SQL звірено незалежно через pg_stat_statements.

Це цільова SQL/файлова діагностика. Новий TestNG-прогін не вигадувався; попередній FAIL TC-RES-XLS-ID-API-002 збережено. Runnable API/UI-тести та framework не змінювалися, тому їх не перезапускали. Diagnostic Java source виконується окремо з scripts.

Cleanup: сутності не створювалися; транзакції завершено rollback. Driver settings і timeout діяли лише в моїх з'єднаннях. SUT та глобальні DB settings не змінювалися.

## TCM

Production: [наявний кейс TC-RES-XLS-ID-API-002](http://tcm.local/test-cases/2251) доповнено причиною й доказами; expectedResult та executionStatus=FAIL збережено. Оновлено документацію [REQ-RES-EXPORT-ID](http://tcm.local/features/187/detail), бізнес-AC не змінено. [Повторне читання збереженого](tcm-production-diagnosis-readback.md) підтвердило поля й automation IDs. Новий TestNG run не створювався, попередній [583](http://tcm.local/test-runs/583) лишився історичним.

Stage http://localhost:18100 повторно відмовив у з'єднанні: [блокування](tcm-stage-blocked.md). Діагностичну примітку та оновлену документацію там не записано; для продовження потрібен доступний stage endpoint.
