# Одночасне повернення обладнання зі списання — ретест dev

Окреме виконання запиту користувача від 29.10.2026. Endpoint ERP: `https://dev.cukerochka.sbs/server`; production ERP не тестується. Дані обладнання 2625 / локації 6505 з попереднього відтворення не змінюємо: тест створює власні динамічні локації та обладнання.

## Контракт і заплановане покриття

- AC-01 → TC-EQRH-API-001,002 → `restorePersistsInBothHistories`, `repeatedCyclesPreserveHistory`: заплановано одиночне повернення з коментарем/без, два послідовні цикли, збереження попередньої історії.
- AC-02 → TC-EQRH-UI-001 → `restoreVisibleAfterReopen`: заплановано повернення через UI, скасування, обидві історії після reload.
- AC-03 → TC-EQRH-API-003,004 → `anonymousRestoreCannotMutate`, `restoreDoesNotLeakAcrossLocations`: заплановано неавторизований доступ та ізоляцію.
- AC-03 → TC-EQRH-API-005 → `concurrentRestoreHasOneTransition`: заплановано два підготовлені AVAILABLE payload зі спільного RETIRED snapshot; прогріта ADMIN-сесія, barrier, інтервали запитів, рівно один новий однаковий запис в обох історіях, контрольна одиниця й інша локація незмінні.

Ризик гонки підтверджений попереднім прогоном: 200/200 та два записи з різницею 10 мс. Клієнтське перекриття не доводить перекриття транзакцій БД. Виконуємо один контрольований прогін; незмінний доведений дефект повторно не запускаємо заради PASS. Інші бізнес-ролі, експорт і повна ERP-регресія поза цим scope.

## Ревізії SUT

Fetch виконано успішно для обох репозиторіїв. Обидва мають локальні зміни на `codex/planerka`; checkout/merge не виконувалися. Свіжість робочих копій щодо develop не підтверджена; локальний код не доводить стан deployment.

- tk: прочитаний HEAD `6a68b563ff5365ac38b79e34ad2c56f1e898ae7b`; remote develop `8de83ab27570db8c35646fab34fa1ead94183696`; локальна develop має 0 власних комітів, відстає на 18.
- tk-ui: прочитаний HEAD `06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9`; remote develop `3483fbc3de2a30a951450c0d7cb175f75892ea03`; локальна develop має 0 власних комітів, відстає на 16.

Продуктовий код не редагувався. Існуючий API-тест доповнено підготовленими payload, збереженням обох відповідей, звіркою записів між історіями та ізоляцією іншої локації. Клас уже зареєстрований у regression і domain suites. Runner вимикає глобальний orphan sweep, DB/SSH та автоматичну публікацію; cleanup власних даних активний, результати синхронізуються окремо за фактом.

## Результати

Роботу агента завершено. На поточному dev дубль **не відтворено у трьох контрольованих конкурентних спробах**. Це результат перевірених виконань, а не доказ усунення попереднього race condition. Ревізія deployment і перекриття транзакцій БД не встановлені; попередній доведений FAIL збережений.

- Основний suite `equipment-concurrent-restore-dev-20261029-01`: **7 PASS / 0 FAIL / 0 SKIP**, configuration failures 0. Шість бізнес-кейсів, TC-EQRH-API-001 має два параметризовані виконання. [Summary](equipment-concurrent-restore-dev-20261029-01-summary.json), [TestNG](equipment-concurrent-restore-dev-20261029-01-evidence/testng-results.xml), [92 Allure attachments](equipment-concurrent-restore-dev-20261029-01-evidence/attachments.json).
- Окрема спроба `...-02`: **1 PASS / 0 FAIL / 0 SKIP**, configuration failures 0. [Summary](equipment-concurrent-restore-dev-20261029-02-summary.json), [TestNG](equipment-concurrent-restore-dev-20261029-02-evidence/testng-results.xml), [докази](equipment-concurrent-restore-dev-20261029-02-evidence/attachments.json).
- Окрема спроба `...-03`: **1 PASS / 0 FAIL / 0 SKIP**, configuration failures 0. [Summary](equipment-concurrent-restore-dev-20261029-03-summary.json), [TestNG](equipment-concurrent-restore-dev-20261029-03-evidence/testng-results.xml), [докази](equipment-concurrent-restore-dev-20261029-03-evidence/attachments.json).
- Разом продуктова перевірка: **9 PASS / 0 FAIL / 0 SKIP**. Framework: **145 PASS / 0 FAIL / 0 SKIP**, включно з `RegressionSuiteCompletenessTest#allRunnableErpTestsAreRegisteredInRegressionSuite`. [Фактичний framework TestNG](equipment-concurrent-restore-framework-20261029-01-testng-results.xml).

## Фактичне покриття AC

- **AC-01 → TC-EQRH-API-001 → #restorePersistsInBothHistories: PASS ×2.** З коментарем і без: один новий запис у двох історіях; списання збережене, контроль незмінний. **TC-EQRH-API-002 → #repeatedCyclesPreserveHistory: PASS:** два послідовні цикли, один запис на цикл. Первинні відповіді — індекс доказів основного suite.
- **AC-02 → TC-EQRH-UI-001 → #restoreVisibleAfterReopen: PASS.** Реальні UI-дії: скасування, підтвердження повернення, історія деталей та Історія операцій до/після reload. Скріншоти після reload перевірені візуально: [деталі](equipment-concurrent-restore-dev-20261029-01-evidence/71c0bbda-c26a-4a0e-9c60-83dd732d1dc1-attachment.png), [Історія операцій](equipment-concurrent-restore-dev-20261029-01-evidence/79983933-97fc-4f16-9ddd-a8ded12a4ea5-attachment.png).
- **AC-03 → TC-EQRH-API-003 → #anonymousRestoreCannotMutate: PASS:** 401/403, стан і обидві історії незмінні. **TC-EQRH-API-004 → #restoreDoesNotLeakAcrossLocations: PASS:** запис на source/root, target та контроль незмінні.
- **AC-03 → TC-EQRH-API-005 → #concurrentRestoreHasOneTransition: PASS ×3.** Кожна спроба: два підготовлені payload, прогріта ADMIN-сесія, barrier, 200/200, статус AVAILABLE, історія одиниці 2→3, локації 3→4; один і той самий новий запис у двох історіях. Попередні записи, контрольна одиниця та інша локація незмінні. AC-03 перевірено в заявлених сценаріях; атомарність за всіх можливих міжтранзакційних порядків не доведена.

## Конкурентні докази

1. Одиниця **2649**, локація **6604**, маркер `eqcomment-94590cb0`; перекриття **309.050 мс**. [Інтервали](equipment-concurrent-restore-dev-20261029-01-evidence/88ff0ddd-b4bf-4863-97e6-3572f8637d0c-attachment.txt), [історія одиниці після](equipment-concurrent-restore-dev-20261029-01-evidence/448d511c-35f5-4c0e-9358-54e7b7ea42ee-attachment.json), [історія локації після](equipment-concurrent-restore-dev-20261029-01-evidence/4283fd16-7e02-40e0-a7f9-59b10d674c29-attachment.json).
2. Одиниця **2660**, локація **6628**, маркер `eqcomment-fbf8ac8a`; перекриття **247.061 мс**. [Інтервали](equipment-concurrent-restore-dev-20261029-02-evidence/6284c9aa-026f-4fc1-83bc-e1004036b55a-attachment.txt), [історія одиниці після](equipment-concurrent-restore-dev-20261029-02-evidence/c5864615-4ea9-42f1-977c-f4edd6b1c62c-attachment.json), [історія локації після](equipment-concurrent-restore-dev-20261029-02-evidence/54af81e5-3b06-4cbe-8e02-3d7ae41377d4-attachment.json).
3. Одиниця **2662**, локація **6632**, маркер `eqcomment-7bc1db05`; перекриття **289.163 мс**. [Інтервали](equipment-concurrent-restore-dev-20261029-03-evidence/e10dfbde-7a5e-4b5e-98a7-6d2c967fda92-attachment.txt), [історія одиниці після](equipment-concurrent-restore-dev-20261029-03-evidence/6efa0f38-b1e0-49fd-b53d-4560ca2c6233-attachment.json), [історія локації після](equipment-concurrent-restore-dev-20261029-03-evidence/61d6f569-7637-492b-b3f1-ec321df4f14d-attachment.json).

Окремі повтори виконано через підтримуваний runner з `-ConcurrencyOnly` → Maven `-Dtest=EquipmentRestoreHistoryApiTest#concurrentRestoreHasOneTransition`. Suite listeners у діагностичних повторах не завантажуються; публікація виконана окремо за фактичними TestNG-результатами. Третій прогін повторно використав копію незмінених compiled classes у новому build-каталозі; TestNG, Allure, авторизація, дані та cleanup були новими.

## Історичний дефект і межа висновку

**Обладнання — одночасне повернення зі списання створює дубль в історії.** Кроки: списати одиницю → одночасно надіслати два AVAILABLE → прочитати обидві історії. Expected: один запис повернення. Історичний Actual: обладнання 2625 / локація 6505, 200/200, два записи з різницею 10 мс; вплив — подвійне відображення одного переходу. [Первинний звіт і докази](equipment-restore-history-dev-20261029.md). Історичний прогін [production №295](http://tcm.lab/test-runs/295) / [local №356](http://localhost:18100/test-runs/356) не перезаписано.

У fetched backend `origin/develop` `EquipmentFacade#changeStatus` уже має раннє повернення, якщо поточний статус дорівнює запитаному. Це доводить наявність перевірки у вихідному коді, але не встановлює SHA розгорнутого dev і не доводить захист від двох одночасних читань RETIRED. Підтвердження виправлення первинної причини потребує доказу атомарності/блокування або відповідного детермінованого інтеграційного сценарію у SUT. Новий продуктовий дефект у цьому прогоні не встановлено.

## Cleanup

**9 cleanup hooks PASS**, у всіх `errors=0`; прибрано власні надходження, співробітників і категорії, моделі архівовано, **36 локацій** архівовано з повторним GET. **16 одиниць** перед прибиранням надходжень перевірено як RETIRED. Історичні 2625/6505 не змінювалися.

Докази: сім cleanup attachments основного прогону в його індексі; [спроба 2](equipment-concurrent-restore-dev-20261029-02-evidence/4d4acfd5-f096-4764-8567-a9d242ce03e7-attachment.txt); attachment третьої спроби — індекс доказів `...-03`. Збоїв configuration/cleanup немає.

## TCM

Наявні REQ/AC/TC оновлено без дублів: документація REQ-EQU-RESTORE-HISTORY, AC-03, TC-EQRH-API-005. Очікування «один запис» збережено; automation=true, API ID і прив'язка до AC перевірені повторним читанням. Збережено окремі прогони з environment=dev та унікальними remoteRunId; шість кейсів основного suite і конкурентний кейс кожного повтору мають фактичні PASS.

- Production TCM: [вимога та AC](http://tcm.lab/projects/1?feature=191), [кейс](http://tcm.lab/test-cases/by-test-id/TC-EQRH-API-005), прогони [305](http://tcm.lab/test-runs/305), [306](http://tcm.lab/test-runs/306), [307](http://tcm.lab/test-runs/307). [Definitions readback](equipment-concurrent-restore-tcm-prod-definitions.json); readback кожного прогону — `equipment-concurrent-restore-dev-20261029-0N-tcm-prod-run.json`.
- Local TCM: [вимога та AC](http://localhost:18100/projects/1?feature=186), [кейс](http://localhost:18100/test-cases/by-test-id/TC-EQRH-API-005), прогони [366](http://localhost:18100/test-runs/366), [367](http://localhost:18100/test-runs/367), [368](http://localhost:18100/test-runs/368). [Definitions readback](equipment-concurrent-restore-tcm-local-definitions.json); readback кожного прогону — `equipment-concurrent-restore-dev-20261029-0N-tcm-local-run.json`.

Desktop-транспорт production MCP повертав `fetch failed`. Синхронізація завершена через той самий налаштований `tcm-ai-prod` MCP-server зі stdio на хості; endpoint та наявні об'єкти спочатку перевірені read-only. Local `tcm-ai` має інший endpoint (8100), тому використано явний API 18100. [Точний payload](equipment-concurrent-restore-tcm-payload.json); імпорт і readback виконано за збереженими фактичними результатами.
