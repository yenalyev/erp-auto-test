# Повернення обладнання: конкурентний ретест dev, 2026-12-17

Ідентифікатор: `equipment-return-race-r1`. ERP: `dev`, фактичний backend `https://dev.cukerochka.sbs/server`, підтверджений логами HTTP і прогону. Ретест API завершено: **5 PASS / 0 FAIL / 0 SKIP**, configuration failures — 0. Дефект у цьому прогоні не відтворено. Підготовка частково заблокована: свіжість SUT не підтверджена через відмову авторизації Forgejo. Продуктовий код не змінювався.

## Контракт і фактичне покриття

Джерело очікувань: опис дефекту користувача, REQ-EQU-004 / AC-05, AC-06; REQ-OPER-HIST / AC-21 для доступу. HTTP другого повернення може бути успішним ідемпотентним або контрольованою відмовою; визначальний інваріант — одна збережена подія, а не код другого запиту.

| AC | TC | Метод EquipmentAssignmentHistoryApiTest | Результат |
|---|---|---|---|
| AC-05/06, API частина | TC-EQ-AH-API-001 | assignmentAndReturnShareOneHistory | PASS: звичайне закріплення/повернення, примітки, обидві історії, ізоляція |
| AC-06, конкурентне повернення | TC-EQ-AH-API-002 | concurrentReturnCreatesOneHistoryEvent | PASS: 3 свіжі ASSIGNED snapshot, barrier, A/B, перекриття, точний приріст +1, попередні події збережені, закріплення закрито |
| AC-06, сумісна конкуренція | TC-EQ-AH-API-004 | concurrentReturnsOfDifferentUnitsRemainIsolated | PASS: різні одиниці на спільній локації, +1 кожній/+2 локації, ізоляція |
| AC-06, повтор | TC-EQ-AH-API-005 | repeatedReturnDoesNotChangeSavedHistory | PASS: повтор B після успішного A не змінює detail та обидві історії |
| REQ-OPER-HIST/AC-21, API доступ | TC-EQ-AH-API-003 | assignmentHistoryRespectsLocationAccess | PASS: scoped reader, заборона writes/anonymous, ізоляція |

Докази для кожного TC: [фактичний TestNG](api-testng-results.md), [індекс 83 збережених Allure attachments](evidence.md). [Тести](../../../../src/test/java/com/erp/tests/functional/equipment/EquipmentAssignmentHistoryApiTest.java), [fixture](../../../../src/main/java/com/erp/fixtures/EquipmentRestoreHistoryFixture.java), [вимога](../../../REQ-EQU-004-equipment-history.md).

Ризик перегонів прямий: два переходи зі спільного ASSIGNED можуть подвоїти аудит. Авторизація прогрівається; використовується CyclicBarrier і два потоки, записуються monotonic та UTC часи, HTTP статуси й відповіді. Клієнтське перекриття не доводить перекриття транзакцій БД. Перша доведена невідповідність припиняє повтори. Клас уже включено до `regression.xml`, `equipment.xml`, `equipment-history.xml`; нова група `equipment-assignment-api` обмежує підтримуваний suite лише API цього контракту.

UI-представлення, міграції AC-07/08 та production rollout поза scope цього API дефекту. Повна ERP-регресія не потрібна; суміжна регресія — lifecycle, повтор, незалежна конкуренція й доступ.

## Ревізії SUT

Fetch Forgejo спочатку блокував sandbox (`FETCH_HEAD`), після дозволеного запуску повернув Authentication failed для обох репозиторіїв: облікові дані некоректні або прострочені. Свіжість коду не підтверджена. Обидва робочі дерева змінені, тому checkout/merge не виконувалися; прочитано наявні remote-tracking refs через `git show`, без використання змінених файлів.

| Репозиторій і Forgejo URL | Робоча гілка / HEAD | Новий fetched SHA | Фактично прочитаний forgejo/develop |
|---|---|---|---|
| backend, https://forgejo.faita.army/CandyShop/candyshop-backend.git | codex/planerka / 6a68b563ff5365ac38b79e34ad2c56f1e898ae7b | Не отримано: authentication failed | 9340d4c783f4ff825eff8cbeebcd7ac3e07c5d93 |
| frontend, https://forgejo.faita.army/CandyShop/candyshop-frontend.git | codex/planerka / 06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9 | Не отримано: authentication failed | b229a255c44298090114f542ba5382248e091e26 |

Локальні develop не мають власних комітів поза цими refs; відставання 476/579 комітів відповідно. Це не доказ свіжості refs. Backend `EquipmentFacade.returnAssignment` у прочитаній ревізії використовує `entityManager.refresh(..., PESSIMISTIC_WRITE)` і перевіряє ASSIGNED у транзакції. Frontend `equipmentApi.returnAssignment` передає PUT із `AssignmentReturnRequest`. Розгорнутий SHA dev невідомий; локальний код не доводить наявність виправлення на dev.

## Результати, cleanup та TCM

Нових дефектів не виявлено. Для однієї одиниці в усіх трьох раундах запит A отримав HTTP 400, B — HTTP 200. У відповідях відмови контрольована валідація, а не HTTP 500. Після повторного читання в кожній історії ADDED, ASSIGNED, один RETURNED із B: 3 події, AVAILABLE, currentAssignee=null, returnedAt заповнено. Контрольні одиниці та інша локація незмінні.

| Раунд | Equipment ID | HTTP A/B | Клієнтське перекриття |
|---|---|---|---|
| 1 | 4074 | 400/200 | 249.084 ms |
| 2 | 4076 | 400/200 | 239.6711 ms |
| 3 | 4078 | 400/200 | 226.5872 ms |
| Сумісна конкуренція | 4080 / 4081 | 200/200 | 245.4012 ms |

[Повні HTTP відповіді, інтервали та cleanup manifests](race-and-cleanup-summary.md). У сумісному сценарії примітки A/B збережено у відповідних одиниць без змішування.

Framework: **193 PASS / 0 FAIL / 0 SKIP**, включно з `RegressionSuiteCompletenessTest.allRunnableErpTestsAreRegisteredInRegressionSuite` — PASS; [фактичний XML](framework-testng-results.md), [консоль](framework-console.md). Python helpers пройшли `py_compile`; синхронізацію й збір доказів фактично виконано. Після тестових змін додаткових змін Java не було.

Команди перевірок:

```powershell
mvn test -Denv=dev -Dsuite=framework -Dsurefire.reportsDirectory=target/equipment-return-race-r1/framework -Dallure.results.directory=target/equipment-return-race-r1/framework-allure
mvn test -Denv=dev -Dsuite=equipment-history -Dgroups=equipment-assignment-api -Dbackend.url=https://dev.cukerochka.sbs/server -Dbase.url=https://dev.cukerochka.sbs -Dtcm.enabled=false -Dgoogle.sheets.enabled=false -Dsurefire.reportsDirectory=target/equipment-return-race-r1/api -Dallure.results.directory=target/equipment-return-race-r1/api-allure
```

Cleanup підтверджено всіма шістьма fixture manifests, `errors=0`, і всіма `@AfterMethod` PASS. Власні 14 одиниць 4070–4083 та receipts видалено (GET одиниць 404), моделі архівовано з повторним читанням, шістьох співробітників і категорії видалено. 24 власні локації 18048–18071 архівовано з GET `active=false`. Scoped reader деактивований, перевірено GET `enabled=false`. Чужі дані не видалялися. Часткові session cookie diagnostics у збереженій консолі редаговано; токени не збережено.

TCM: AC-06 і документація вимоги уточнені, наявний TC-002 розширений без зміни погодженого Expected; додані TC-004/005 з automation=true, AC-06 та посиланнями на виконані методи. Кожен запис і прогін перевірено повторним GET. Історичні результати, зокрема FAIL 2026-12-16, збережено. Конектори налаштовані на інші адреси (`tcm.lab`, localhost:8100), тому використано AI API правильних endpoint, project 1, з відповідними токенами без їх виведення.

| TCM | Вимога | Оновлені кейси | Нові прогони dev | GET докази |
|---|---|---|---|---|
| Production | [REQ-EQU-004 / AC-06](http://tcm.local/projects/1?feature=106) | [002](http://tcm.local/test-cases/by-test-id/TC-EQ-AH-API-002), [004](http://tcm.local/test-cases/by-test-id/TC-EQ-AH-API-004), [005](http://tcm.local/test-cases/by-test-id/TC-EQ-AH-API-005) | [702: 4 PASS](http://tcm.local/test-runs/702), [703: доступ 1 PASS](http://tcm.local/test-runs/703) | [REQ/TC](production-definitions-verified.md), [702](production-REQ-EQU-004-run-verified.md), [703](production-REQ-OPER-HIST-run-verified.md) |
| Stage | [REQ-EQU-004 / AC-06](http://localhost:18100/projects/1?feature=106) | [002](http://localhost:18100/test-cases/by-test-id/TC-EQ-AH-API-002), [004](http://localhost:18100/test-cases/by-test-id/TC-EQ-AH-API-004), [005](http://localhost:18100/test-cases/by-test-id/TC-EQ-AH-API-005) | [374: 4 PASS](http://localhost:18100/test-runs/374), [375: доступ 1 PASS](http://localhost:18100/test-runs/375) | [REQ/TC](stage-definitions-verified.md), [374](stage-REQ-EQU-004-run-verified.md), [375](stage-REQ-OPER-HIST-run-verified.md) |

Статус роботи агента: ретест, суміжна API-регресія, cleanup та TCM завершені; отримання свіжого коду частково заблоковано. Для завершення цієї частини потрібні чинні Forgejo credentials. Стан продукту: PASS у виконаному API scope, початковий дефект не відтворено; це не підтвердження відсутності всіх можливих перегонів або повної готовності всієї фічі.

## Доповнення TCM за повторним запитом користувача

Документацію REQ-EQU-004 доповнено актуальною вимогою, переліком виконаних TC, результатами трьох конкурентних раундів, cleanup, посиланнями на прогони й межами перевірки. У REQ-OPER-HIST додано фактичний API-ретест AC-21 без зміни інших AC. Докази повторного GET: [production](production-operations-documentation-verified.md), [stage](stage-operations-documentation-verified.md) та таблиця перевірених REQ/TC вище.

Факти перевірок усіх п’яти результатів і шлях доказів додано до документації вимог. AI import TCM відкидає errorMessage для PASS під час агрегації, тому actualResult для успішних автоматизованих результатів лишається порожнім; фактичні пояснення доступні в документації фічі та `*-actual-result-notes.md`. Синхронізується саме виконання `equipment-return-race-dev-20261217-r1`; нові тести не запускалися. Повторний імпорт використовує попередній remoteRunId; перевіряються ті самі run ID, незмінність статусів і початкового часу виконання. Перед змінами збережено snapshots у файлах `*-resync-before.md`; після — `*-run-verified.md`.
