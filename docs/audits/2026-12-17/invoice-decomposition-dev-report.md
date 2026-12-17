# CPMA-6658 — Декомпозиція ресурсів за номером накладної

Дата: 2026-12-17, Europe/Kyiv. ERP: **dev**, frontend `https://dev.cukerochka.sbs`, API `https://dev.cukerochka.sbs/server`. Production ERP не тестувався.

## Висновок

Основний погоджений контракт перевірено: фінальний прогін **8 PASS / 0 FAIL / 0 SKIP**, configuration failures — **0**. Продуктових дефектів у виконаних сценаріях не виявлено. Framework — **193 PASS / 0 FAIL / 0 SKIP**, включно з `RegressionSuiteCompletenessTest`.

Робота агента: завершено автоматизацію й виконання основного ризикорієнтованого scope, cleanup та синхронізацію двох TCM. Стан продукту: перевірені сценарії PASS; повне покриття всіх граничних варіантів не заявляється. Обмеження наведені нижче.

Контракт користувач підтвердив у цьому діалозі: вибрані накладні замінюють відправника, отримувача та період; ресурси, категорії та постачальник залишаються чинними. [Вимога й AC](../../REQ-RVW-INVOICE.md).

## AC → TC → метод → фактичний результат

До запуску всі перелічені перевірки були заплановані; нижче — результати окремого виконання `CPMA-6658-dev-20261217-r3`.

| AC | TC | Автотест / метод | Результат і доказ |
|---|---|---|---|
| AC-01 | TC-RVW-INV-API-001 | `ResourceViewerInvoiceApiTest#findInvoiceByNumber` | PASS: фрагмент номера, відсутність дублів у підказках, точний номер/сторони/стан CREATED; невідомий номер → `[]`. Колізія номера між відправниками окремо не створювалася. |
| AC-02 | TC-RVW-INV-API-002 | `#decomposeOnlyPickedInvoicesAndIsolateCache` | PASS: first → first+second → first; точні ID, BOM і суми 4 → 10 → 4; контрольна накладна виключена, залишки та контрольне переміщення незмінні. |
| AC-03 | TC-RVW-INV-API-003 | `#invoicesOverrideRouteAndPeriodButKeepTrackingTarget` | PASS: власний sender поза налаштованим деревом; невідповідні sender/receiver і період 2000 року ігноруються; сторонній ресурс/відсутня ціль не додають BOM; category-only і відповідний постачальник дають 4, невідповідний — порожній BOM. |
| AC-03, суміжна регресія | TC-RVW-INV-API-006 | `#ordinaryFiltersAndExportRemainScopedAfterInvoiceSearch` | PASS: без relocationIds звичайний маршрут містить три власні передачі, raw=12; XLSX має три точні номери; минулий період і відсутній receiver дають порожній результат. |
| AC-04 | TC-RVW-INV-UI-001 | `ResourceViewerInvoiceUiTest#searchByInvoiceShowsSelectedBomAndCanReset` | PASS: реальні UI-вибір ресурсу, lookup номера, застосування; request має relocationIds, видимі виріб/складова, сума 4; reset повертає звичайний режим. [Скріншот BOM](invoice-decomposition-evidence/rvw-invoice-dev-r3/2abfde6f-d514-48ec-8a5c-f78834d1074f-attachment.png). |
| AC-04 | TC-RVW-INV-UI-002 | `#unknownInvoiceBlocksSearchAndDuplicateDoesNotAddRow` | PASS: повторне додавання не дублює номер; невідомий номер блокує «Шукати», видалення відновлює кнопку. [Скріншот блокування](invoice-decomposition-evidence/rvw-invoice-dev-r3/b124a659-b0cc-4765-b39b-ddadfb699af5-attachment.png). |
| AC-05 | TC-RVW-INV-API-004 | `#exportContainsPickedInvoiceAndBomAmounts` | PASS: прочитаний справжній XLSX; один рядок, точний номер/виріб/складова, raw=4. [Незмінений XLSX](invoice-decomposition-evidence/rvw-invoice-dev-r3/db9bbf78-7c99-4c06-856c-592af5933538-attachment.xlsx). |
| AC-05 | TC-RVW-INV-API-005 | `#anonymousCannotReadInvoiceData` | PASS: invoice-numbers, invoices, relocations та export відповідають 401/403; залишки незмінні. |

Повні фактичні результати: [TestNG r3](invoice-decomposition-evidence/rvw-invoice-dev-r3/testng-results.xml), [результати всіх запусків](invoice-decomposition-results.json), [framework](invoice-decomposition-evidence/framework-final-testng.xml). У каталозі кожного прогону збережено Allure result JSON, вкладення API та cleanup.

## Зміни тестових активів і запуск

- [API-тести](../../../src/test/java/com/erp/tests/functional/resource_viewer/ResourceViewerInvoiceApiTest.java), [UI-тести](../../../src/test/java/com/erp/tests/ui/ResourceViewerInvoiceUiTest.java).
- [Ізольована фікстура](../../../src/main/java/com/erp/fixtures/ResourceViewerInvoiceFixture.java): власний parent, production, recipient і control; три власні ресурси, техкарта 2:1, виробнича партія та три накладні з кількостями 2/3/1. Жодних фіксованих ID або OWNER_1.
- Додано DTO, два endpoint у SSOT, UI-дії за `data-testid`; `ResourceTrackerActorScope` отримав можливість використати створену сценарієм локацію.
- Обидва класи включені в `regression.xml`, `resource-viewer.xml`, UI-клас також в `ui.xml`. Додано підтримуваний [resource-viewer-invoices.xml](../../../src/test/resources/suites/resource-viewer-invoices.xml).
- У RBAC YAML зареєстровано anonymous-перевірки lookup endpoint. Позитивні lookup з обов'язковими query/number перевіряє API-клас: legacy matrix не передає query-параметри. Сам legacy RBAC suite у цьому scope не запускався.

Фінальний feature-run:

```powershell
mvn test '-Denv=dev' '-Dsuite=resource-viewer-invoices' '-Duse.database=false' '-Dtcm.enabled=false' '-Dgoogle.sheets.enabled=false' '-Dsuite.artifact.sweep=false' '-Dsurefire.reportsDirectory=target/rvw-invoice-dev-r3/surefire-reports' '-Dallure.results.directory=target/rvw-invoice-dev-r3/allure-results'
```

TCM listener вимкнений для контрольованої публікації фактичної історії через AI API; результати передано окремим [скриптом звіту](../../../scripts/report_resource_viewer_invoices.py). Scope суміжної регресії — звичайні маршрут/період/receiver guard, BOM-кеш, category/supplier, XLSX; повну ERP-регресію не запускали.

## Історія й cleanup

| Прогін | PASS | FAIL | SKIP | Configuration failures | Причина / cleanup |
|---|---:|---:|---:|---:|---|
| r1 | 5 | 2 | 0 | 2 | API пройшли. UI-фікстура використовувала глобальну копію ролі без location-scoped `resource.read`, тому autocomplete не отримав 200. Cleanup намагався архівувати ресурс із відкритими передачами. Обидві помилки тестових активів виправлено. |
| r2 | 7 | 0 | 0 | 0 | UI на системній ролі власної локації; власні передачі завершуються перед обнуленням запасів та архівацією. Cleanup PASS. |
| r3 | 8 | 0 | 0 | 0 | Додано близьку регресію звичайного режиму й збережено XLSX. Cleanup PASS. |

Збої r1 не класифікуються як дефекти SUT. Історію не переписано. Його cleanup завершено окремо: перед мутаціями звірено точні ID та назви зі збереженими відповідями цього запуску; завершено шість власних передач, перевірено GET active=false восьми локацій і шести ресурсів. [Маніфест](invoice-decomposition-evidence/r1-cleanup-manifest.json), [підтвердження 20 сутностей](invoice-decomposition-evidence/r1-cleanup-recovered.json).

У r2/r3 cleanup завершує лише власні передачі, архівує власну техкарту, обнуляє залишки й архівує власні локації та ресурси; архівацію перевіряє повторним GET. Користувачів/допоміжні ролі прибирають чинні lifecycle hooks; configuration failures відсутні. Невідомі дані не видалялися.

## Актуальність SUT

Fetch обох Forgejo remote успішний. Обидва робочі дерева містили сторонні локальні зміни на `codex/planerka`; checkout/merge не виконувалися. Код читався через `git show` / `git grep forgejo/develop`. Локальна develop не мала комітів поза отриманою develop (backend 0/474, frontend 0/576). Продуктові файли не змінювалися.

| Репозиторій / Forgejo URL | Гілка робочого дерева / HEAD | Отримана й фактично прочитана forgejo/develop |
|---|---|---|
| [backend Forgejo](https://forgejo.faita.army/CandyShop/candyshop-backend.git) | codex/planerka / `6a68b563ff5365ac38b79e34ad2c56f1e898ae7b` | `d9fb9214825a4fa8b4ebb99fe7df4ca5dc9d1321` |
| [frontend Forgejo](https://forgejo.faita.army/CandyShop/candyshop-frontend.git) | codex/planerka / `06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9` | `f3d82db67879874ea5fb60962cbb941f9d6eafc8` |

Локальний код використано як доказ реалізації, а бізнес-очікування — з явного підтвердження користувача. Наявність зміни на dev підтверджена реальними API/UI виконаннями; точний SHA розгорнутого dev не встановлювався.

## TCM

Фактичні endpoint: production **http://tcm.local**, stage **http://localhost:18100**, project 1. MCP налаштовані на застарілі `tcm.lab` / порт 8100, тому використано AI API потрібних адрес із роздільними токенами. До змін об'єкти прочитано, після — перевірено збережені поля, зв'язки й статуси.

- Production: [REQ/AC і 8 кейсів](http://tcm.local/projects/1?feature=232), [r1 696](http://tcm.local/test-runs/696), [r2 697](http://tcm.local/test-runs/697), **[фінальний r3 698](http://tcm.local/test-runs/698)**. [Readback вимог/кейсів](invoice-decomposition-tcm-ai-prod-sync.json), [readback прогонів](invoice-decomposition-tcm-ai-prod-runs.json).
- Stage: [REQ/AC і 8 кейсів](http://localhost:18100/projects/1?feature=162), [r1 368](http://localhost:18100/test-runs/368), [r2 369](http://localhost:18100/test-runs/369), **[фінальний r3 370](http://localhost:18100/test-runs/370)**. [Readback вимог/кейсів](invoice-decomposition-tcm-ai-sync.json), [readback прогонів](invoice-decomposition-tcm-ai-runs.json).

Створено `REQ-RVW-INVOICE`, п'ять AC та вісім автоматизованих кейсів зі стабільними TC ID. У `REQ-RVW-FILTER` AC-03/04/07 і батьківській `REQ-RVW` AC-02/06 додано винятки режиму накладних зі збереженням незалежних очікувань. Останній стан усіх восьми кейсів — PASS. У ранніх прогонах TCM може показувати новий TC API-006 як NOT_RUN: фактично він з'явився лише у r3, PASS для попередніх запусків не імпортувався.

## Межі перевірки

- Основні сценарії всіх п'яти AC виконані; це не повна матриця кожного варіанта AC.
- Однаковий номер у різних відправників і вибір підмножини таких переміщень не перевірені: автоматизована підготовка тут використовує стандартну генерацію номера, без довільної зміни номерів або прямого запису в БД.
- Перенумерація/скасування після збереження UI-вибору, збереження вибору після reload і перемикання напрямку категорійного групування не входили до виконаних сценаріїв; для них потрібні окремі arrange → mutate → replay тести.
- Автентифікована роль без права відстеження окремо не запускалася. Перевірено позитивні API/UI права й анонімну відмову чотирьох endpoint.
- UI Excel-download окремо не виконувався: зміст XLSX перевірено через API з реальним UI payload, а UI-пошук виконано реальними діями.
- Ризик перегонів запису для фічі відсутній: пошук/декомпозиція/експорт — операції читання. Зміни запасів та генерація номерів у fixture є підготовкою; перевірено незмінність залишків після читань та ізоляцію різних ключів BOM-кешу.
