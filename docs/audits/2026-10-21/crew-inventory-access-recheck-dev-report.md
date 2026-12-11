# Інвентаризація з ролями «Екіпажі: облік» та «Керівник локації» — повторна перевірка

21.10.2026, ERP dev `https://dev.cukerochka.sbs`, Europe/Kiev (UTC+03:00).

**Повний прогін: 4 PASS, 3 FAIL, 0 SKIPPED. Окремий повтор контрольного кейсу 007: PASS.** В обох спробах виконання сценаріїв немає configuration/cleanup failures.

## Результати

- **001 — FAIL**, прямі обидві ролі на FLY_POINT: API проводить OPEN процес з HTTP 200, але UI замість інвентаризації відкриває `/analytics/production`.
- **002 — FAIL**, прямі обидві ролі на вільному CREW: той самий результат API та перенаправлення UI.
- **003 — PASS**, обидві ролі SUBTREE на предку точки вильоту: API та UI успішно проводять два окремі OPEN процеси.
- **004 — PASS**, обидві ролі SUBTREE на предку екіпажу: API та UI успішні.
- **005 — PASS**, обидві ролі LOCATION на предку точки без успадкування: API 403, редактор недоступний, повний процес та залишки незмінні.
- **006 — PASS**, той самий негативний сценарій для екіпажу.
- **007 — FAIL у повному прогоні**: перше API-проведення звичайної локації успішне, але повторний PUT вже закритого процесу повернув 502 замість очікуваного 403. До UI ця спроба не дійшла.
- **007 — PASS в окремому повторі**: API та UI успішні, обидва повторні PUT після закриття повернули 403. Відповідь 502 не повторилася.

Початкову помилку 403 при першому проведенні OPEN процесу не відтворено. Підтверджено проблему доступу до маршруту UI для прямих ролей на CREW/FLY_POINT без доступної звичайної робочої локації; у цих сценаріях форма недоступна до сабміту. Очікування успішного доступу в тестах збережене.

В успішних сценаріях перевірені R: 10→6, незмінний S=4, контрольний склад K/R=7, CLOSED, автор U, точний коментар та єдина розбіжність R=-4. Нові користувачі мають рівно дві задані ролі, без глобальних та індивідуальних дозволів.

## Автоматизація та докази

У `CrewInventoryAccessUiTest` посилено перевірку реального сабміту: HTTP 200 та адреса саме `/api/v1/storages/{targetId}/inventory`; URL, HTTP-статус і тіло запиту зберігаються в Allure та копіюються у докази. Негативні сценарії перевіряють повну незмінність процесу також після відкриття забороненого редактора. Скрипти звіту й імпорту підтримують окремі повтори з явним TestNG XML та збереженням первинного прогону.

- [Документація та сім сценаріїв](../../CREW_INVENTORY_ACCESS_TEST_PLAN.md).
- [Фактичні результати повного прогону](crew-inventory-access-recheck-dev-results.json), [результат повтору 007](crew-inventory-access-control-recheck-dev-results.json).
- [API-проведення точки з прямими правами](crew-inventory-access-recheck-evidence/TC-CREW-INV-ACCESS-001-api-permission.md).
- [Успішний UI-сабміт точки з успадкованими правами](crew-inventory-access-recheck-evidence/TC-CREW-INV-ACCESS-003-ui-submit.md).
- [Успішний UI-сабміт контрольної локації у повторі](crew-inventory-access-control-recheck-evidence/TC-CREW-INV-ACCESS-007-ui-submit.md).

## TCM

У project 1, feature `REQ-CREW-INVENTORY` документація, AC-25/26 та сім ACTIVE автоматизованих кейсів звірені повторним читанням. Кожен кейс має відповідний UI automation ID та API-перевірки в тому самому автотесті.

- [Production TCM](http://tcm.lab/projects/1?feature=146): повний run **152**, 7/7 збігів; повтор run **153**, 1/1 збіг. [Синхронізація](crew-inventory-access-recheck-tcm-prod-sync.json), [повний прогін](crew-inventory-access-recheck-tcm-prod-run.json), [повтор](crew-inventory-access-control-recheck-tcm-prod-run.json).
- [Stage TCM](http://localhost:18100/projects/1?feature=146): повний run **214**, 7/7 збігів; повтор run **215**, 1/1 збіг. [Синхронізація](crew-inventory-access-recheck-tcm-stage-sync.json), [повний прогін](crew-inventory-access-recheck-tcm-stage-run.json), [повтор](crew-inventory-access-control-recheck-tcm-stage-run.json).

Усі чотири записи COMPLETED, environment `dev`, без unmatched/out-of-scope. Початкові FAIL не перезаписані успішним повтором.

## Запуск та перевірки

Компіляція виконана runner-ом `scripts/run_crew_inventory_access_dev.ps1 -RunId crew-inventory-access-dev-20261021-recheck`. Перша спроба в sandbox зупинилася на авторизації через `ERR_NAME_NOT_RESOLVED`, до підготовки сценаріїв; вона не імпортована як перевірка продукту. Фактичні dev-сценарії виконані поза sandbox через `mvn surefire:test -Denv=dev -Dsuite=crew-inventory-access` з уже скомпільованими класами, вимкненими JDBC/SSH, масовим cleanup та автоматичним імпортом. Логи: `target/crew-inventory-access-dev-20261021-recheck/retry-maven.log` та `control-maven.log`. Повтор використовує [ізольований suite XML](crew-inventory-access-control-recheck.xml).

Власні дані обох dev-спроб прибрані без помилок очищення. Python-скрипти проходять `py_compile`; `git diff --check` для змінених файлів не виявив помилок.

Обов'язковий **framework: 99 PASS, 1 FAIL, 0 SKIPPED**. `RegressionSuiteCompletenessTest` виявив відсутність двох сторонніх класів у `regression.xml`: `com.erp.tests.functional.analytics.RelocationExportColumnsApiTest` та `com.erp.tests.ui.RelocationExportColumnsUiTest`. `CrewInventoryAccessUiTest` зареєстрований у `ui` та `regression`. [Фактичний результат framework](crew-inventory-access-recheck-framework-results.json).
