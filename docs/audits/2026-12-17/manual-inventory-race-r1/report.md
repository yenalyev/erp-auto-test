# CPMA-6665 — ретест конкурентних ручних інвентарних номерів

## Актуальний повний прогін r4

**2026-12-17: 10 PASS / 0 FAIL / 0 SKIP**, configuration failures/skips = 0,
Maven BUILD SUCCESS. **10/10 cleanup PASS**; усі три AC первісного запиту
підтверджені в одному повному equipment-provider suite після виправлень.
9 TCM-кейсів PASS (10 invocations через два data rows API-002).

[Звіт r4, AC, конкурентні відповіді та cleanup](full-suite-r4.md),
[повні API/UI докази й 5 PNG](manual-inventory-race-dev-r4-evidence.md).
Синхронізація й readback підтверджені: [production run 714](http://tcm.local/test-runs/714),
[stage run 386](http://localhost:18100/test-runs/386).
Історію нижче збережено; єдині FAIL старих прогонів були помилками тесту.


2026-12-17, Europe/Kyiv. **Продукт: усі 3 AC запиту PASS на dev; HTTP 500
не відтворився.** Конфліктні отримання повернули 201 + 409 зі зрозумілим
поясненням; атомарність і сумісні отримання підтверджені повторними GET.
**Статус роботи агента: завершено.** Cleanup і синхронізація обох TCM підтверджені.

ERP: frontend `https://dev.cukerochka.sbs`, API `https://dev.cukerochka.sbs/server`.
Фактичні runtime endpoints звірені з конфігурацією. Production ERP не тестувався.
SUT не редагувався; зміни лише в тестах, fixture, scripts і документації.

## Фактичні результати

| Виконання | PASS | FAIL | SKIP | Configuration failures/skips | Cleanup |
|---|---:|---:|---:|---:|---|
| Повний equipment-provider, dev r4 | 10 | 0 | 0 | 0 | 10/10 PASS |
| Повний equipment-provider, dev r2 | 9 | 1 | 0 | 0 | 10/10 PASS |
| Цільовий rollback, dev r3 | 1 | 0 | 0 | 0 | 1/1 PASS |
| Framework r3, остаточний код | 193 | 0 | 0 | 0 | ERP не створювався |

Єдиний FAIL r2 — помилка тесту: порожній serialNumber у companion-позиції
нормалізується API в null, assert очікував порожній рядок. Даним цієї позиції
задано явні унікальні serialNumber і description; очікування не послаблювали.
Повторено лише зачеплений сценарій: **PASS**. У межах r3 інші 9 незмінних PASS r2 не повторювалися.
Після цього весь suite повторено в r4: 10 PASS в одному виконанні;
історичні результати r2/r3 збережено окремо.
Нових продуктових дефектів не виявлено.

[Повний dev r2: TestNG, Allure, API та 5 UI PNG](manual-inventory-race-dev-r2-evidence.md).
[Цільовий dev r3 і cleanup](manual-inventory-race-dev-r3-evidence.md).
[Остаточний framework і completeness](framework-r3.md).

## AC → TC → автотест → результат

До запуску всі перевірки були заплановані. Після виконання звірено:

| AC запиту / REQ-EQU-PERSONAL | TC / метод PersonalProviderApiTest | Фактичний результат |
|---|---|---|
| AC-1 / AC-05: один успіх і зрозумілий конфлікт без 500 | API-004 / concurrentPersonalReceiptsKeepUniqueNumbers | PASS r2: 201 + 409; overlap 400.3724 мс; майно 1→2, отримання 1→2 |
| AC-2 / AC-06: повний rollback і незмінні дані | API-004; API-005 / rejectedConcurrentReceiptRollsBackAllPositions | PASS r3: 201 + 409; overlap 319.8107 мс; майно 1→3, отримання 1→2; рівно дві позиції переможця; немає моделей/позицій відхиленого запиту |
| AC-3 / AC-07: різні вільні ручні номери | API-006 / concurrentDistinctManualNumbersPersistIndependently | PASS r2: 201 + 201; overlap 369.1924 мс; майно 1→3, отримання 1→3; точні власні дані |
| Суміжна регресія авто номерів / AC-07 | API-007 / concurrentAutomaticNumbersRemainUnique | PASS r2: 201 + 201; overlap 453.6604 мс; два різні непорожні номери, точні власні дані |

Усі TC мають префікс `TC-EQU-PERSONAL-`. [Зведення з точними відповідями та
інваріантами](coverage.md). Фактичне повідомлення 409:
«Інвентарний номер вже використовується в іншому отриманні. Вкажіть інший
номер і повторіть».

Суміжна регресія r2: PERSONAL + GOVERNMENT і count>1, invalid provider
(null/unknown, два data rows), location RBAC, UI кнопка/незалежні позиції/
збереження після reload і комплект зі складовими — PASS. Це 9 TCM-кейсів
і 10 TestNG invocations (API-002 має 2 rows).

## Тести, дані та cleanup

- [PersonalProviderApiTest](../../../../src/test/java/com/erp/tests/functional/equipment/PersonalProviderApiTest.java): збережено API-004, додано API-005…007.
- [PersonalProviderFixture](../../../../src/main/java/com/erp/fixtures/PersonalProviderFixture.java): повторні GET реєстрів, докази та перевірка повноти сторінки.
- [Вимоги](../../../REQ-EQU-PERSONAL.md), [runner](../../../../scripts/run_equipment_provider_dev.ps1), [підтримуваний suite](../../../../src/test/resources/suites/equipment-provider.xml).

Клас уже включений до equipment-provider і regression; UI-клас також у ui.
RegressionSuiteCompletenessTest PASS. Python scripts проходять py_compile;
git diff --check для змінених активів без помилок.

ADMIN створює власні parent/recipient/supplier/service локації, категорію,
контрольну одиницю та ресурси. Два користувачі — ADMIN і власний scoped owner;
окремі прогріті сесії, CyclicBarrier, monotonic start/end. Payload — реальний
multipart request із PERSONAL та власними name/inventoryNumber/serialNumber/
description/invoiceNumber. У rollback-сценарії вільна незалежна позиція
передує конфліктній. GET звіряє точні поля, ID одиниць у кожному отриманні,
приріст реєстрів, відсутність часткових моделей і незмінність попереднього
майна, контрольної одиниці, supplier і сусідніх ресурсних залишків.

Усі **21 cleanup** трьох dev-виконань PASS (r1 10, r2 10, r3 1).
Власні отримання й одиниці видалені (GET 404), моделі архівовані,
ресурси/динамічні користувачі деактивовані, власні локації архівовані
з повторним GET active=false. Загальний sweep, JDBC/SSH і зовнішня
listener-публікація вимкнені; fixture cleanup увімкнений. Сторонні дані
не прибирались. Cleanup докази наведено в evidence кожного прогону.

## Актуальність коду


Обидва fetch forgejo успішні після дозволеного sandbox escalation.
Checkout не оновлювалися через сторонні зміни; GitLab origin не використано.
Локальна develop проти forgejo/develop: backend 0/478, frontend 0/581.
Читання через git show/git grep отриманого forgejo/develop; SUT не редагувався.

| SUT | Forgejo URL | Checkout branch / SHA | Отримана і прочитана ревізія |
|---|---|---|---|
| Backend | https://forgejo.faita.army/CandyShop/candyshop-backend.git | codex/planerka / 6a68b563ff5365ac38b79e34ad2c56f1e898ae7b | ce3be478a26e9ed2bab044d93a2235bd7d3aa00c |
| Frontend | https://forgejo.faita.army/CandyShop/candyshop-frontend.git | codex/planerka / 06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9 | 5a59a6f972e75f7e4e5c1710197644422079fe25 |

Backend ExceptionHandlerConfig: коміт d9fb9214 CPMA-6665 зіставляє unique
constraint equipment_inventory_number_uidx з equipment.inventoryNumber.taken
і HTTP 409. messages.properties містить українське пояснення зайнятого номера.
EquipmentReceiptFacade.receive @Transactional створює одиниці та одне initial
transfer. useEquipmentCreate передає trim inventoryNumber/name у multipart
request. Наявність коду не доводить його розгортання; висновок лише з dev.


[Збережені фрагменти отриманої ревізії](source-contract.md).

## TCM

AI API за явними endpoint: production `http://tcm.local`, stage
`http://localhost:18100`, project 1. Вимоги, 7 AC і 9 runnable кейсів
синхронізовані, тексти/зв’язки/automation IDs перевірені повторним GET.
TCM production не означає production ERP: усі результати environment=dev.

| Артефакт | Production TCM | Stage TCM |
|---|---|---|
| Вимоги й AC | [feature 231](http://tcm.local/features/231) | [feature 161](http://localhost:18100/features/161) |
| API-004, початковий конфлікт | [2921](http://tcm.local/test-cases/2921) | [1855](http://localhost:18100/test-cases/1855) |
| API-005, атомарність | [2962](http://tcm.local/test-cases/2962) | [1900](http://localhost:18100/test-cases/1900) |
| API-006, різні ручні номери | [2963](http://tcm.local/test-cases/2963) | [1901](http://localhost:18100/test-cases/1901) |
| API-007, автоматичні номери | [2964](http://tcm.local/test-cases/2964) | [1902](http://localhost:18100/test-cases/1902) |
| Повний dev r4: 9 PASS кейсів | [run 714](http://tcm.local/test-runs/714) | [run 386](http://localhost:18100/test-runs/386) |
| Повний dev r2: 8 PASS / 1 FAIL кейсів | [run 710](http://tcm.local/test-runs/710) | [run 382](http://localhost:18100/test-runs/382) |
| Цільовий dev r3: 1 PASS | [run 713](http://tcm.local/test-runs/713) | [run 385](http://localhost:18100/test-runs/385) |

API-002 DataProvider rows агреговані консервативно: PASS лише якщо обидва PASS.
R2 має 9 PASS invocations, але 8 PASS TCM-кейсів. R3 оновлює останній статус
API-005 окремим історичним прогоном; r2 не переписувався.

[Production definitions readback](tcm-production-definitions.md),
[stage definitions readback](tcm-stage-definitions.md).
Фінальний readback підтвердив останній PASS усіх 9 пов’язаних кейсів,
7 AC, тексти вимог, automation=true та зв’язки: [production](tcm-production-final-verification.md),
[stage](tcm-stage-final-verification.md). Окремі прогони і їхні фактичні
статуси збережено; єдиний FAIL r2 має пояснення тестової причини.
Повні збережені r2/r3 run readbacks — у файлах `*-tcm-*-run.md` цієї папки.

## Історія та межі перевірки

Перший dev r1: 0 PASS / 10 FAIL / 0 SKIP invocations, 0 configuration
failures, 10/10 cleanup PASS. Власна помилка helper: кореневий totalElements
замість page.totalElements, NPE до конкурентних POST. Обидва helper
виправлено. [Докази r1](manual-inventory-race-dev-r1-evidence.md),
[production history 709](http://tcm.local/test-runs/709),
[stage history 381](http://localhost:18100/test-runs/381).
Framework r1/r2 також 193 PASS кожен: [r1](framework-r1.md), [r2](framework-r2.md).

Усі 3 AC запиту мають фактичний PASS. Повна ERP-регресія, stress/load,
production ERP та відображення конфлікту в реальному UI не перевірялися:
надані AC визначають HTTP-контракт і збережені дані; UI джерела виконано як
суміжну регресію. Чотири контрольовані пари перевіряють клієнтський HTTP
overlap, не доводять overlap транзакцій БД і не покривають усі можливі
interleavings. SHA розгортання dev не підтверджений; висновок базується
на фактичній runtime поведінці, а не лише на локальному коді.
