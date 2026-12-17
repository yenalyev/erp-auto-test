# CPMA-1290 — перевірка станів майна служби

Дата: 17.12.2026, Europe/Kyiv. ERP: `dev`, frontend `https://dev.cukerochka.sbs`, API `https://dev.cukerochka.sbs/server`. Production ERP не використовується. Джерело контракту — наданий опис Jira; посилання Jira не надано.

**Роботу завершено.** Фінальний прогін `equipment-state-dev-r3`: **8 PASS / 0 FAIL / 0 SKIP**, configuration failures 0, BUILD SUCCESS. Суміжна регресія: **4 PASS**. Framework після остаточних змін Java: **193 PASS**, включно з RegressionSuiteCompletenessTest. У межах описаних перевірок дефектів продукту не виявлено; всі 5 AC мають фактичні докази. Це не оцінка повної ERP-регресії чи production.

## Контракт і фактичне покриття

Вимога: [REQ-EQU-STATE](../../../REQ-EQU-STATE.md). Технічний AVAILABLE лишається сумісним; бізнес-стан читається з `state`. Ризик перегонів: одночасні зміни комплекту та його складової; застосовано процедуру concurrency.md, barrier, прогріту сесію та перевірку клієнтського перекриття.

| AC | TC | Метод | Результат / доказ |
| --- | --- | --- | --- |
| AC-01 | TC-EQS-API-001 | EquipmentStateApiTest.stockTransitReceiptAndIssuedFilters | PASS: видача зі служби, приймання, точні state-фільтри, вітрина служби, контроль |
| AC-01 | TC-EQS-UI-001 | EquipmentStateUiTest.stateLabelsAndFiltersPersist | PASS: точні UI labels, фільтрація та reload |
| AC-02 | TC-EQS-API-002 | EquipmentStateApiTest.repairRetireAndRestoreKeepPlace | 2 PASS: служба / інша локація; repair → restore → retire → restore, місце і служба збережені |
| AC-02 | TC-EQS-UI-001 | EquipmentStateUiTest.stateLabelsAndFiltersPersist | PASS: В ремонті / Списано |
| AC-03 | TC-EQS-API-003 | EquipmentStateApiTest.kitRepairRequiresTakingPartOut | PASS: пряма відмова, ремонт цілого комплекту, виймання і окремий ремонт без зміни комплекту та другої складової |
| AC-04 | TC-EQS-API-001, TC-EQS-UI-002 | stockTransitReceiptAndIssuedFilters; transitLocationShowsRouteThenRecipient | PASS: маршрут API і точний текст колонки Локація до / після приймання, reload |
| AC-05 | TC-EQS-API-004/005; контроль у всіх сценаріях | anonymousCannotChangeState; concurrentKitAndPartRepairStayUniform | PASS: anonymous та actor без equipment.update відхилені; два перекриті запити дають 200 для комплекту / 400 для включеної складової; єдиний стан і контроль збережені |

Для всіх рядків: [фактичні TestNG результати](equipment-state-dev-r3/results.md), [189 вибраних доказів та UI-скріншотів](equipment-state-dev-r3/evidence.md), [оригінальний XML](equipment-state-dev-r3/testng-results.xml). Конкурентний сценарій доводить перекриття клієнтських інтервалів, а не транзакцій БД.

Код: [EquipmentStateApiTest](../../../../src/test/java/com/erp/tests/functional/equipment/EquipmentStateApiTest.java), [EquipmentStateUiTest](../../../../src/test/java/com/erp/tests/ui/EquipmentStateUiTest.java), [fixture](../../../../src/main/java/com/erp/fixtures/EquipmentStateFixture.java), [page](../../../../src/main/java/com/erp/pages/EquipmentStatePage.java), [підтримуваний suite](../../../../src/test/resources/suites/equipment-state.xml). Класи включено також у equipment / ui / regression за призначенням.

## Ревізії SUT

Обидва checkout мають незакомічені сторонні зміни на гілці `codex/planerka`; checkout/merge не виконано. Робочі файли SUT не редагувалися. Код читається через `git show/grep forgejo/develop`.

| SUT | Forgejo remote | SHA робочого HEAD | SHA прочитаного ref | Fetch / оновлення |
| --- | --- | --- | --- | --- |
| Backend | https://forgejo.faita.army/CandyShop/candyshop-backend.git | 6a68b563ff5365ac38b79e34ad2c56f1e898ae7b | ae9bc8b64777034f00d7ad109fc2f76c044bb487 | fetch: Authentication failed, credentials incorrect/expired. Свіжість не підтверджена; використано попередній ref. Локальна develop 0 ahead / 482 behind цього ref. |
| Frontend | https://forgejo.faita.army/CandyShop/candyshop-frontend.git | 06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9 | 16ab0c0f4f1a638f2df694fc5745e5461a208c22 | fetch успішний; dirty tree не оновлено. Локальна develop 0 ahead / 585 behind ref. |

Backend EquipmentState.of використовує стан комплекту для включених складових. UI EquipmentStatusBadge читає state, equipmentLocation показує route.from → route.to. Це докази реалізації; результат dev визначається окремим фактичним прогоном.

## Запуск і обмеження

Підтримуваний suite `equipment-state.xml`, runner `scripts/run_equipment_state_dev.ps1`. Зовнішні listeners публікації вимкнено для контрольованої синхронізації фактичного XML після перевірки. Global artifact sweep вимкнено; cleanup тільки власних fixture IDs. Незмінні сторонні робочі правки збережені.

TCM конектори налаштовані на застарілі `tcm.lab` / `localhost:8100`, тому використано AI API фактичних `http://tcm.local` і `http://localhost:18100`, project 1. Перед створенням виконано пошук CPMA-1290, IN_STOCK, «стани майна»; до зміни кожний об'єкт прочитано, після — перевірено повторним GET. Історичні прогони не змінюються.

## Історія прогонів і суміжна регресія

| Прогін | Фактичний результат | Класифікація |
| --- | --- | --- |
| [dev-r1](equipment-state-dev-r1/results.md) | 5 PASS / 3 FAIL / 0 SKIP, config failures 0 | Два FAIL на arrange комплекту через пропущене обов'язкове provider; один FAIL через search за назвою у вітрині, де search призначений для інвентарного/серійного номера. Помилки тесту, не дефекти продукту. |
| [dev-r2](equipment-state-dev-r2/results.md) | 7 PASS / 1 FAIL / 0 SKIP, config failures 0 | provider виправлено; search помилку встановлено після компіляції r2. Його не переривали під час fixture lifecycle, щоб завершити cleanup. Незмінний search FAIL не вважається новим дефектом. |
| [dev-r3](equipment-state-dev-r3/results.md) | 8 PASS / 0 FAIL / 0 SKIP, config failures 0 | Виправлено тестовий search: запит обмежено власною унікальною службою, точні очікування ID збережені. Фінальний повний прогін 17:07–17:12 EET. |
| [adjacent-r1](equipment-state-adjacent-r1/results.md) | 4 PASS / 0 FAIL / 0 SKIP, config failures 0 | KitReceiptApiTest.receivesIndependentKitsAndAssignsEveryPart; EquipmentRestoreHistoryApiTest.restorePersistsInBothHistories (2 comments); anonymousRestoreCannotMutate. |
| [framework-r2](equipment-state-framework-r2/results.md) | 193 PASS / 0 FAIL / 0 SKIP | Запущено на фінальних compiled classes; RegressionSuiteCompletenessTest PASS. Перший framework-r1 також 193 PASS. |

Суміжний запуск використовував дозволений діагностичний `-Dtest` без suite publishing listeners; фактичні результати синхронізовано через AI API. Повну ERP-регресію не запускали: зміна тестів стосується лише обладнання та його станів. Експорт, адаптивність екрана, міграція production і нові правила бізнес-ролей не задані CPMA-1290 та не заявляються як перевірені.

## Cleanup

У фінальному прогоні всі 8 cleanup-методів PASS; усі 8 `CPMA-1290 cleanup`, `Service request cleanup` і `Equipment quantity cleanup` мають errors=0. Архівацію власних локацій і служб перевірено повторним GET; permission actor вимкнено й перечитано. Receipt-дані, які дозволено видалити, видалені та перевірені GET 404; моделі архівовані з equipmentCount=0. Переміщене майно, розкомплектовані комплекти й потрібні їм історичні записи залишені у RETIRED, відповідні локації неактивні. Це навмисне збереження історії, а не активні тестові залишки. Сторонні дані не прибиралися; global sweep вимкнено.

Докази: [cleanup та GET readback фінального прогону](equipment-state-dev-r3/evidence.md); [9 cleanup-доказів суміжного прогону](equipment-state-adjacent-r1/evidence.md). Попередні r1/r2 також завершили cleanup без configuration failures.

## TCM

Обидва TCM синхронізовані: вимога, 5 AC, 7 автоматизованих кейсів, фінальні результати і зв'язки перевірені повторним GET. Два параметри API-002 збережено в raw-executions; TCM має один агрегований PASS кейсу лише після PASS обох виконань. Таким чином 8 TestNG виконань відповідають 7 TCM items.

| TCM | Вимога / кейси | Фінальний прогін | Історія фічі | Суміжні прогони |
| --- | --- | --- | --- | --- |
| Production | [REQ-EQU-STATE, 5 AC](http://tcm.local/projects/1?feature=240); [API-001](http://tcm.local/test-cases/3051), [API-002](http://tcm.local/test-cases/3052), [API-003](http://tcm.local/test-cases/3053), [API-004](http://tcm.local/test-cases/3054), [API-005](http://tcm.local/test-cases/3055), [UI-001](http://tcm.local/test-cases/3056), [UI-002](http://tcm.local/test-cases/3057) | [754](http://tcm.local/test-runs/754) — 7 PASS | [r1: 750](http://tcm.local/test-runs/750), [r2: 753](http://tcm.local/test-runs/753) | [комплект: 748](http://tcm.local/test-runs/748), [відновлення: 749](http://tcm.local/test-runs/749) |
| Stage | [REQ-EQU-STATE, 5 AC](http://localhost:18100/projects/1?feature=170); [API-001](http://localhost:18100/test-cases/1985), [API-002](http://localhost:18100/test-cases/1986), [API-003](http://localhost:18100/test-cases/1987), [API-004](http://localhost:18100/test-cases/1988), [API-005](http://localhost:18100/test-cases/1989), [UI-001](http://localhost:18100/test-cases/1990), [UI-002](http://localhost:18100/test-cases/1991) | [427](http://localhost:18100/test-runs/427) — 7 PASS | [r1: 420](http://localhost:18100/test-runs/420), [r2: 423](http://localhost:18100/test-runs/423) | [комплект: 424](http://localhost:18100/test-runs/424), [відновлення: 425](http://localhost:18100/test-runs/425) |

Відсутню у stage суміжну [REQ-EQU-RESTORE-HISTORY](http://localhost:18100/projects/1?feature=171) і два виконані кейси відновлення скопійовано з поточних production-записів зі стабільними REQ/AC/TC ID; бізнес-очікування не змінювалися. Успішні source/readback, raw-executions, import payload та перевірені case executionStatus збережені поруч із цим звітом у Markdown. Невдалі технічні спроби публікації без scope не створили прогони; повторна публікація adjacent використовує ті самі remoteRunId.
