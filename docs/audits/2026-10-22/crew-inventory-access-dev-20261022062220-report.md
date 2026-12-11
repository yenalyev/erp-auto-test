# Повторний dev-прогін інвентаризації з комбінованими ролями

22.10.2026, ERP dev `https://dev.cukerochka.sbs`, Europe/Kiev (UTC+03:00).

**5 PASS, 2 FAIL, 0 SKIPPED. Configuration/cleanup failures: 0.**

## Результати

- **TC-CREW-INV-ACCESS-001 — FAIL:** прямі ролі «Екіпажі: облік» та «Керівник локації» на FLY_POINT. API проводить OPEN інвентаризацію з HTTP 200; UI перенаправляє з інвентаризації на `/analytics/production` до відкриття форми.
- **TC-CREW-INV-ACCESS-002 — FAIL:** ті самі прямі ролі на вільному CREW; те саме перенаправлення UI після успішного API-проведення.
- **TC-CREW-INV-ACCESS-003 — PASS:** успадковані права SUBTREE, точка вильоту, успішне проведення через API та UI.
- **TC-CREW-INV-ACCESS-004 — PASS:** успадковані права SUBTREE, екіпаж, успішне проведення через API та UI.
- **TC-CREW-INV-ACCESS-005 — PASS:** LOCATION на предку без успадкування, дочірня точка недоступна; API 403, редактор недоступний, повний процес та залишки незмінні.
- **TC-CREW-INV-ACCESS-006 — PASS:** та сама перевірка заборони для дочірнього екіпажу.
- **TC-CREW-INV-ACCESS-007 — PASS:** звичайна локація, прямі обидві ролі, успішне проведення через API та UI.

Попередня відповідь 502 у контрольному кейсі 007 не повторилася: повторні PUT після закриття процесу повернули очікуваний 403. Помилку 403 при першому проведенні доступного OPEN процесу не відтворено. Два дефекти доступу до маршруту UI з прямими ролями залишаються відтворюваними; очікування в тестах збережені.

У позитивних сценаріях перевірені R: 10→6, S=4, контрольний склад K/R=7, CLOSED, автор, коментар та єдина розбіжність R=-4. UI-сабміти надсилаються саме до цільової локації та повертають HTTP 200.

## TCM та докази

- [Production TCM](http://tcm.lab/projects/1?feature=146): run **158**, COMPLETED, environment **dev**, 7/7 збігів. [Перечитані результати](crew-inventory-access-dev-20261022062220-tcm-prod-run.json).
- [Stage TCM](http://localhost:18100/projects/1?feature=146): run **219**, COMPLETED, environment **dev**, 7/7 збігів. [Перечитані результати](crew-inventory-access-dev-20261022062220-tcm-stage-run.json).

В обох системах статуси відповідають фактичним виконанням, unmatched/out-of-scope немає. Попередні прогони збережені окремо.

[Повні результати, час виконання та скріншоти](crew-inventory-access-dev-20261022062220-results.json). [API точки з прямими правами](crew-inventory-access-dev-20261022062220-evidence/TC-CREW-INV-ACCESS-001-api-permission.md). [Успішний UI-сабміт точки](crew-inventory-access-dev-20261022062220-evidence/TC-CREW-INV-ACCESS-003-ui-submit.md). [Успішний UI-сабміт контрольної локації](crew-inventory-access-dev-20261022062220-evidence/TC-CREW-INV-ACCESS-007-ui-submit.md).

## Виконання

Запуск: `scripts/run_crew_inventory_access_dev.ps1 -RunId crew-inventory-access-dev-20261022062220`. Набір `crew-inventory-access`, Chrome, без JDBC/SSH, масове очищення вимкнене. Maven exit code 1 відповідає двом падінням UI. Власні тестові дані прибрано без помилок очищення.

Логи: `target/crew-inventory-access-dev-20261022062220/maven.log`; TestNG XML: `target/crew-inventory-access-dev-20261022062220/surefire-reports/testng-results.xml`. Код сценаріїв не змінювався. [Документація сценаріїв](../../CREW_INVENTORY_ACCESS_TEST_PLAN.md).
