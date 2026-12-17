# Інвентаризація: облік екіпажів на батальйоні та складі

22.10.2026, ERP dev `https://dev.cukerochka.sbs`, Europe/Kiev (UTC+03:00).

**Нова матриця: 12 PASS, 0 FAIL, 0 SKIPPED. Configuration/cleanup failures: 0. Framework: 100 PASS.**

## Уточнена схема користувача

В одному сценарії користувач має два окремі призначення ролі «Екіпажі: облік»: на батальйоні B і на його складі W. «Керівник локації» призначений окремо на B. Це рівно три призначення двох ролей; інших ролей та індивідуальних призначень немає.

Ієрархія тесту: B (`LOCATION`, `milUnitType=BATALION`) → W (склад) → T (точка вильоту або вільний екіпаж). Контрольний склад K — окрема дитина B. Робочою локацією в браузері вибрано W. Обидва призначення «Екіпажі: облік» перевірені з LOCATION та SUBTREE без фільтра типів, оскільки конкретну область цієї ролі користувач не визначив.

Роль керівника перевірено з LOCATION та чотирма фільтрами SUBTREE: лише LOCATION; LOCATION+CREW; LOCATION+FLY_POINT; усі типи (`storageKinds=null`). Значення CREW та FLY_POINT незалежні. Тест перечитує точні призначення, фільтри й ефективне `inventory.adjust`; очікування визначене конфігурацією до запиту ефективних прав. Повторне надання того самого фільтрованого призначення не створює дубліката.

## Результати нових сценаріїв

Усі наведені кейси мають статус **PASS**.

- **008:** точка вильоту, облік LOCATION на B/W, керівник LOCATION на B — очікувані API 403 та недоступний редактор.
- **009:** та сама точка, керівник SUBTREE лише LOCATION — очікувана заборона.
- **010:** керівник SUBTREE LOCATION+CREW — точка вильоту не охоплена, очікувана заборона.
- **011:** керівник SUBTREE LOCATION+FLY_POINT — успішне проведення через API та UI.
- **012:** керівник SUBTREE всіх типів — успішне проведення через API та UI.
- **013–017:** облік SUBTREE на B/W, усі п'ять конфігурацій керівника — точка доступна через роль обліку; API та UI успішні в кожному кейсі.
- **018:** екіпаж, облік LOCATION на B/W, керівник SUBTREE LOCATION+CREW — API та UI успішні.
- **019:** екіпаж, облік LOCATION на B/W, керівник SUBTREE LOCATION+FLY_POINT — очікувана заборона.

Отже, **8 сценаріїв підтвердили дозволене проведення, 4 — коректну заборону**. Для дозволених цілей перенаправлення на аналітику та 403 при сабміті не відтворилися. У відхилених сценаріях API повернув 403, редактор недоступний, повний OPEN процес і залишки незмінні.

Для позитивних сценаріїв проведено два окремі OPEN процеси через API та UI: R 10→6, незмінний S=4, контрольний склад K/R=7, CLOSED, автор U, точний коментар, єдина розбіжність R=-4. Повторні PUT після закриття повернули 403 без зміни завершеного процесу. URL реального UI PUT відповідає цільовій локації; запит і HTTP 200 збережені в доказах.

Попередні FAIL 001/002 стосувалися іншого граничного сценарію: обидві ролі безпосередньо на CREW/FLY_POINT без доступної звичайної робочої локації. У цьому прогоні вони не виконувалися; їхні результати не підмінені PASS нової матриці. Нова перевірка не означає підтвердження виправлення того окремого перенаправлення.

## Документація, автоматизація та TCM

- [План і всі 19 сценаріїв](../../CREW_INVENTORY_ACCESS_TEST_PLAN.md): AC-25/26 залишені для 001–007, додано AC-27 для 008–019.
- Автотести: `CrewInventoryAccessUiTest`; клас уже зареєстрований у `ui` та `regression`. Окремий suite `crew-inventory-scope-matrix` виконує 12 нових методів.
- DTO запиту та відповіді доступу підтримують `storageKinds`; `AccessFixture` враховує фільтр при пошуку ідентичного призначення, зберігаючи сумісність наявних викликів без фільтра.
- [Production TCM](http://tcm.lab/projects/1?feature=146): run **161**, COMPLETED, environment **dev**, 12/12 збігів. [Результати](crew-inventory-scope-matrix-dev-20261022071155-tcm-prod-run.json), [19 збережених кейсів](crew-inventory-scope-matrix-tcm-prod-sync.json), [фінальна документація](crew-inventory-scope-matrix-tcm-prod-documentation.json).
- [Stage TCM](http://localhost:18100/projects/1?feature=146): run **222**, COMPLETED, environment **dev**, 12/12 збігів. [Результати](crew-inventory-scope-matrix-dev-20261022071155-tcm-stage-run.json), [19 збережених кейсів](crew-inventory-scope-matrix-tcm-stage-sync.json), [фінальна документація](crew-inventory-scope-matrix-tcm-stage-documentation.json).

Обидва імпорти перечитані: статуси відповідають фактичним виконанням, unmatched/out-of-scope немає. В обох TCM збережено документацію, три критерії та 19 ACTIVE кейсів з automation ID.

## Докази та виконання

[Фактичні результати, параметри областей ролей, час і скріншоти](crew-inventory-scope-matrix-dev-20261022071155-results.json).

- [UI сабміт точки — облік LOCATION, керівник включає FLY_POINT](crew-inventory-scope-matrix-dev-20261022071155-evidence/TC-CREW-INV-ACCESS-011-ui-submit.md).
- [UI сабміт точки — успадкований облік, керівник лише LOCATION](crew-inventory-scope-matrix-dev-20261022071155-evidence/TC-CREW-INV-ACCESS-013-ui-submit.md).
- [UI сабміт екіпажу — керівник включає CREW](crew-inventory-scope-matrix-dev-20261022071155-evidence/TC-CREW-INV-ACCESS-018-ui-submit.md).
- [Framework: 100/100 PASS](crew-inventory-scope-matrix-framework-results.json), включно з `RegressionSuiteCompletenessTest`.

Запуск: `scripts/run_crew_inventory_access_dev.ps1 -Suite crew-inventory-scope-matrix -RunId crew-inventory-scope-matrix-dev-20261022071155`. Maven exit code **0**. Chrome, без JDBC/SSH; масове очищення та автоматичний імпорт у runner вимкнені. Власні процеси, користувачі, рядки залишків, локації й ресурси прибрані без помилок очищення.

Лог: `target/crew-inventory-scope-matrix-dev-20261022071155/maven.log`; TestNG XML: `target/crew-inventory-scope-matrix-dev-20261022071155/surefire-reports/testng-results.xml`. Початкова компіляція завершилася до виконання ERP-тестів через сторонню фікстуру обладнання, додану під час складання. Після її появи повторне складання успішне; початковий журнал збережено як `build-initial.log`. Python-скрипти проходять `py_compile`, `git diff --check` не виявив помилок форматування змінених файлів.
