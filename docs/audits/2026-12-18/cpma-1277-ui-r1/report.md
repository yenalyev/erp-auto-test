# CPMA-1277 — додаткова UI-перевірка

18.12.2026, Europe/Kyiv. ERP dev: https://dev.cukerochka.sbs/server, frontend https://dev.cukerochka.sbs.

AC-04 → TC-DIS-COMP-UI-001 → DisassembleComponentBatchUiTest#uiCreatesAndReopensSeparateComponentBatches → фінальний UI PASS, докази нижче.
Сценарій: створення двох складових через форму, автоматичні окремі номери, save, журнал, відкриття редактора, reload; GET різних UUID/залишків; скриншоти; cleanup. API scope та конкурентні перевірки попереднього запиту збережені окремо в ../../2026-12-17/cpma-1277-r1/report.md.

## Forgejo

Backend https://forgejo.faita.army/CandyShop/candyshop-backend.git: робоче дерево codex/planerka, HEAD 6a68b563ff5365ac38b79e34ad2c56f1e898ae7b, має сторонні зміни; fetch успішний, отримано/читано develop 1fa6154832c65495bfa6e598225488bc08f5fbcc. Локальний develop: 0 власних, 485 позаду. Checkout не змінено.
Frontend https://forgejo.faita.army/CandyShop/candyshop-frontend.git: робоче дерево codex/planerka, HEAD 06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9, має сторонні зміни; fetch успішний, отримано/читано develop 2a98f1857cf2a63ef5ccb789ae09b5f440a0e4c8. Локальний develop: 0 власних, 586 позаду. Checkout не змінено.
Код прочитано git show; реалізація не є доказом розгортання. UI selectors звірено з DisassembleCreateMultipleItemsPage, update page, journal table, ProductionShiftSelector.

## Фактичний результат

**UI r3: 1 PASS / 0 FAIL / 0 SKIP; усі configuration hooks, включно з cleanup, PASS.** Allure status passed. Обов’язковий framework на остаточному коді: **193 PASS / 0 FAIL / 0 SKIP**, RegressionSuiteCompletenessTest PASS. Попередні framework r1/r2 також 193 PASS кожний.

| AC → TC → автотест | Фактичний результат | Доказ |
|---|---|---|
| AC-04 → TC-DIS-COMP-UI-001 → DisassembleComponentBatchUiTest#uiCreatesAndReopensSeparateComponentBatches | PASS: журнал → посилання Розбір → продукт/техкарта → завантажені outputs → кількість 2.5 → автоматичні номери → реальний UI save | [Форма перед save](attempt-r3/screenshot-1.png), [журнал](attempt-r3/screenshot-2.png) |
| Той самий AC/TC: persistence через UI | PASS: обидва номери та кількості 1.25/3.75 у журналі, після натискання Редагувати та reload | [Редактор](attempt-r3/screenshot-3.png), [після reload](attempt-r3/screenshot-4.png) |
| Той самий AC/TC: server persistence та ізоляція | PASS: GET створеного розбору 17345, дві номенклатури, різні UUID; точні залишки, контрольна локація й сторонній ресурс незмінні | [Allure business evidence](attempt-r3/evidence.md), [TestNG XML](attempt-r3/testng-results.xml) |

### Створені партії

| Складова | Номер, автоматично запропонований UI | UUID, повторний GET | Кількість |
|---|---|---|---:|
| first, resource 18800 | Р-18.12.2026-18800-1 | 01b0582b-5b81-4086-ae26-50ec33504e44 | 1.25 |
| second, resource 18801 | Р-18.12.2026-18801-1 | 86319ad8-7746-4bd5-9d72-eda96afa9819 | 3.75 |

Ресурс для розбору 18799: 100→97.5; контрольний ресурс 18802: 7→7. На іншій власній локації input 100 і контроль 7 лишилися незмінними. API використовувався для arrange, GET-доказів і cleanup; сам розбір створено натисканням Зберегти всі у браузері. Редактор відкритий через дію журналу, а не прямою API-підміною. Повторний GET після UI reload підтвердив UUID та залишки.

## Історія прогонів

| Спроба | TestNG | Configuration failures | Причина / висновок |
|---|---|---:|---|
| r1 | 0 PASS / 1 FAIL / 0 SKIP | 1 cleanup | Помилка селектора: CTA — LINK, тест шукав BUTTON. Save не досягнуто. Cleanup помилково очікував видалення останньої зміни, що заборонено ERP. Власні локації й ресурси архівовані, остання зміна прив’язана лише до архівної локації. [Докази](attempt-r1/results.md) |
| r2 | 0 PASS / 1 FAIL / 0 SKIP | 0 | Тест увів amount=2.5 до завершення рендеру outputs техкарти; totals лишилися 0.5/1.5. Окремі автоматичні номери видимі, save не досягнуто. Додано очікування завантажених рядків перед мутацією, без послаблення assert. [Докази](attempt-r2/results.md) |
| r3 | **1 PASS / 0 FAIL / 0 SKIP** | **0** | Повний UI шлях та збережені окремі партії підтверджені. [Результати](attempt-r3/results.md) |

Спостереження r2 про швидке введення до завершення завантаження карти збережене як обмеження: такий швидкий сценарій не оцінювався окремим стабільним продуктовим тестом. Остаточний PASS стосується нормального сценарію з повністю завантаженою формою; він не доводить відсутність інших UI race conditions.

## Cleanup

r3 cleanup PASS: власний розбір 17345 видалено, техкарти деактивовано; локації 19176/19177/19178/19179 архівовані та перевірені GET; ресурси 18799/18800/18801/18802 неактивні за GET. Остання зміна зберігається лише на власній архівній main-локації, бо ERP забороняє її видалення; це обмеження явно перевірене GET списку змін і GET active=false локації. Історичні надходження та інвентаризації cleanup збережені на архівних локаціях. Сторонні дані не очищались. r2 cleanup PASS; у r1 помилкове очікування дало config FAIL, при цьому архівація власних локацій і ресурсів підтверджена. Докази кожної спроби збережені.

## Тестові активи

[UI-тест](../../../../src/test/java/com/erp/tests/ui/DisassembleComponentBatchUiTest.java); доповнено DisassembleCreateFormPage та DisassembleComponentBatchFixture. Клас зареєстровано у regression, production, ui та підтримуваному disassemble-component-batches suite. Запуск UI через штатний runner з -Dtest=DisassembleComponentBatchUiTest, публікація TCM виконувалась окремо, бо цей режим не завантажує suite listeners. Тестові credentials не зберігались у коді чи звіті.

## Межі та статус роботи

Додатковий погоджений UI scope AC-04 перевірений. Попередні API/конкурентні результати не переписані. Не запускалась повна ERP-регресія, мобільні breakpoint та матриця ролей; конкурентний інваріант уже перевірено API в попередньому завданні. Швидке введення до завантаження карти не входить у цей підтверджений PASS.

**Агент: роботу завершено в погодженому UI scope; cleanup та синхронізація обох TCM підтверджені.** Продукт: окремі партії кожної складової підтверджені через UI і повторний GET у перевіреному сценарії.

## TCM

REQ-MFG-DIS / AC-04: бізнес-текст AC збережено, документацію доповнено UI-покриттям. TC-DIS-COMP-UI-001 оновлено в production і stage, automation=true, uiAutomationIds=[TC-DIS-COMP-UI-001], API links порожні. Визначення й документація перечитані після запису.

Історичний r1 FAIL: [production 769](http://tcm.local/test-runs/769), [stage 441](http://localhost:18100/test-runs/441). r2 FAIL: [production 770](http://tcm.local/test-runs/770), [stage 442](http://localhost:18100/test-runs/442). Причини та фактичні часи збережені окремо, без підміни статусів на PASS.


| TCM | Вимога / AC | UI-кейс | Фінальний r3 |
|---|---|---|---|
| Production | [REQ-MFG-DIS / AC-04](http://tcm.local/features/99) | [TC-DIS-COMP-UI-001](http://tcm.local/test-cases/by-test-id/TC-DIS-COMP-UI-001) | [771 — 1 PASS](http://tcm.local/test-runs/771) |
| Stage | [REQ-MFG-DIS / AC-04](http://localhost:18100/features/99) | [TC-DIS-COMP-UI-001](http://localhost:18100/test-cases/by-test-id/TC-DIS-COMP-UI-001) | [443 — 1 PASS](http://localhost:18100/test-runs/443) |

Перевірено повторним GET: environment=dev; PASS UI-кейсу; executedAt=2026-12-18T09:34:03 збігається з TestNG XML; поточний executionStatus=PASS; feature/AC зв’язки збережені. [Production definitions](tcm-production-definitions.md), [stage definitions](tcm-stage-definitions.md), [production final run](attempt-r3/tcm-production-run.md), [stage final run](attempt-r3/tcm-stage-run.md). Причини й часи історичних FAIL також звірено з TestNG XML та збереженими actualResult в обох TCM. Історію не перезаписано.

Фінальна звірка: AC-04 має підтверджений UI PASS та докази; усі hooks остаточного запуску PASS; framework 193 PASS і completeness PASS; cleanup підтверджений; всі три UI-прогони та оновлені визначення звірені у двох TCM. Невиконаних дій у погодженому UI scope немає.


## Наступний UI lifecycle scope

За окремим запитом користувача перевірені редагування, видалення й перерахунок залишків. [Окремий lifecycle-звіт і докази](../cpma-1277-ui-lifecycle-r1/report.md). Історія цього UI create/reload прогону не змінена.
