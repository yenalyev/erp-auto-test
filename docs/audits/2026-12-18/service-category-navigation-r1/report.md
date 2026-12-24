# UI-015: адаптація навігації та суміжна перевірка

ERP dev: https://dev.cukerochka.sbs; API https://dev.cukerochka.sbs/server. Дата Europe/Kyiv: 18.12.2026. Scope користувача: адаптувати UI-015, повторити суміжну перевірку, залишити блокер віддаленої категоризації відкритим.

## Зміна та фактичне покриття

`EquipmentListPage.openWithSearch(name)` відкриває підтримуваний маршрут `/equipment?q=<name>` і перевіряє значення пошуку. Bare `/equipment` у просторі служби навмисно перенаправляє на вітрину; query дозволяє відкрити список. UI-015 тепер використовує унікальну назву власного майна, після чого зберігає попередні реальні UI bulk дії. Додано screenshot списку; API не підміняє UI-призначення категорії власній одиниці.

| AC → TC → метод | Фактичний результат |
|---|---|
| REQ-EQU-SREQ AC-10 → UI-015 → acceptClaimAndOwnServiceCategoryHaveNoCategoryProfileBlocker | **PASS**: UI прийняття requested, claim direct, filtered own list → bulk category create/save; GET own, API assignment remote, GET categoryCount=3; збережені фізичні поля, control/B; cleanup |
| AC-10 → API-012 → markedEquipmentCountsInServiceDashboardAndLocationFilters | **PASS**: службові лічильники й assets за фізичною локацією |
| AC-10 → UI-016 | Не перезапускається за scope користувача. Попередній FAIL чинний; query у UI-015 не доводить і не виправляє віддалене UI-призначення |
| Framework | **193 PASS**, включно з RegressionSuiteCompletenessTest після зміни тестів |

Очікування, ролі й асерти категоризації не послаблені; динамічні локації та scoped actor, ADMIN arrange, fixture cleanup із повторним GET; sweep=false. Нового конкурентного сценарію ця навігаційна адаптація не додає. Неперевірені частини віддаленої категоризації з [попереднього звіту](../remote-category-ui-r2/report.md) залишаються відкритими.

## Код SUT

Backend: Forgejo https://forgejo.faita.army/CandyShop/candyshop-backend.git, fetch успішний, прочитано forgejo/develop `5822b4c7f6594e23210e2164324aa00fb9118998`; checkout `codex/planerka`, HEAD `6a68b563ff5365ac38b79e34ad2c56f1e898ae7b`.

Frontend: Forgejo https://forgejo.faita.army/CandyShop/candyshop-frontend.git, fetch відхилено через incorrect/expired credentials; свіжість не підтверджена. Прочитано наявний forgejo/develop `b90c0cc03f435b5cc2f157b9a776ca33ce32eb76`, `src/pages/equipment/pages/EquipmentListPage.tsx`: redirect лише за відсутності query. Checkout `codex/planerka`, HEAD `06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9`. Обидва робочі дерева мають локальні зміни; checkout не перемикали, SUT не редагували. Фактичний deployed маршрут перевіряється UI-прогоном.

## Виконання

Статус роботи агента: **виконано в погодженому scope**. Суміжна перевірка: **2 PASS / 0 FAIL / 0 SKIP**, configuration failures=0. [TestNG/Allure, GET і cleanup](service-category-adjacent-nav-20261218-r1-results.md), [підсумки](execution-summary.md), [TestNG XML](service-category-adjacent-nav-20261218-r1/testng-results.xml).

UI-015 пройшов filtered list → вибір власного майна → створення службової категорії → UI save → повторний GET. Requested/direct отримали категорію через API тим самим actor; перевірені updated=2/skipped=[], serviceCategory всіх трьох, categoryCount=3, фізичні поля/контроль і категорії B. [Скриншот списку](screenshots/service-category-adjacent-nav-20261218-r1/cd424683-66af-416e-adbb-231577136d40-attachment.png), [категорія перед UI save](screenshots/service-category-adjacent-nav-20261218-r1/af5a9d42-eb8f-4881-bfdd-a2da4deb8004-attachment.png).

Cleanup обох методів і globalTeardown: **PASS**. Власна категорія service=20067 видалена, GET categories порожній; request 136 прибраний; users деактивовані, власне майно/receipts видалено, моделі й 12 створених локацій/служб архівовані з readback. Маркери eqqty-364f5772 та eqqty-f698da54, errors=0, retained retired history=[]. Сторонні дані не очищалися.

Framework: **193 PASS / 0 FAIL / 0 SKIP**, configuration failures=0, completeness PASS. [Машинний підсумок](service-category-adjacent-nav-framework-20261218-r1-summary.md), [XML](service-category-adjacent-nav-framework-20261218-r1/testng-results.xml), [SHA256 протестованих джерел](source-hashes.md). Клас уже присутній у regression/domain/ui suites; нових runnable класів немає. git diff --check пройшов.

Статус продукту: **віддалене UI-призначення категорії лишається заблокованим**, UI-016 не перезапускався, його FAIL та історія не змінені. Ці 2 PASS не означають повне покриття AC-10 і не закривають UI save/reopen/refresh/negative/concurrency віддаленої категоризації.

Код: [helper](../../../../src/main/java/com/erp/pages/EquipmentListPage.java), [UI-015](../../../../src/test/java/com/erp/tests/ui/EquipmentServiceRequestUiTest.java), [синхронізація](../../../../scripts/verify_service_category_navigation.py).

## TCM

Навігаційні кроки UI-015 оновлені зі збереженням ID й автоматизації, вимоги/AC та UI-016 незмінні. [Production readback](production-definitions-verified.md), [stage readback](stage-definitions-verified.md). Кейси: [production UI-015](http://tcm.local/test-cases/2959), [stage UI-015](http://localhost:18100/test-cases/1893). Вимоги: [production REQ 230](http://tcm.local/features/230), [stage REQ 160](http://localhost:18100/features/160).

Синхронізація результатів **завершена в обох TCM**, новий прогін: [production 812](http://tcm.local/test-runs/812), [stage 484](http://localhost:18100/test-runs/484). GET підтвердив 2 PASS у кожному прогоні та останні статуси UI-015/API-012: [production](production-latest-results-verified.md), [stage](stage-latest-results-verified.md). Старі FAIL-прогони збережені. UI-016 повторно прочитано після імпорту: об'єкт незмінний, executionStatus=FAIL — [production](production-blocker-preserved.md), [stage](stage-blocker-preserved.md).
