# CPMA-6748 · dev · 29 грудня 2026

[REQ-EQU-CASE](../../../REQ-EQU-CASE.md) · AC-01. Збереження регістру назви майна при редагуванні.

**Критерій виконано на dev.** Після збереження через «Редагувати» й оновлення сторінки видно Delta та Philips зі сталим тестовим префіксом. Дефект у цьому сценарії не відтворено. Усі три прогони CPMA-6748 синхронізовано з production і stage TCM.

## Повторний запуск з основного робочого дерева

29.12.2026 о 12:15 за Києвом завершено запуск із кореневого pom.xml після виправлення StorageFixture.awaitHierarchyRegistration. Maven зібрав 730 основних і 554 тестові файли з поточною версією StorageRegionArchiveFixture. [Докази](main-equipment.md) · [скріншот після оновлення](main-reload.png) · [Production TCM №838](http://tcm.local/test-runs/838) · [Stage TCM №516](http://localhost:18100/test-runs/516).

| Набір | PASS | FAIL | SKIP | Успішні кроки конфігурації |
|---|---:|---:|---:|---:|
| equipment-name-case на dev | 4 | 0 | 0 | 23 |
| Вибрані API та UI перевірки локацій на dev | 4 | 0 | 0 | 27 |
| framework локально | 195 | 0 | 0 | 15 |

TestNG та Allure підтвердили результати. У framework пройшли обидва методи RegressionSuiteCompletenessTest і новий hierarchyRegistrationWaitsForTheCreatedLocationWithoutClaimingIt. У TCM повторним GET звірено чотири результати CPMA-6748. Діагностика локацій і локальні тести фреймворку до прогону фічі не входять.

## Попередній прогін run3 в ізольованій копії

[Production TCM №837](http://tcm.local/test-runs/837) · ERP dev · 4 PASS, 0 FAIL, 0 SKIP. GET обох прогонів підтвердив відповідність статусів TestNG і Allure. По 23 успішні конфігураційні кроки у кожному прогоні.

| AC-01 → кейс | Автотест | Підсумок запланованих перевірок |
|---|---|---|
| [TC-EQU-CASE-UI-001](http://tcm.local/test-cases/3137) | [EquipmentNameCaseUiTest](../../../../src/test/java/com/erp/tests/ui/EquipmentNameCaseUiTest.java).reloadShowsEnteredNames | PASS · 23,279 с. [Delta](delta.png) і [Philips](philips.png) збережено. Після reload обидва рядки видимі, GET за ID підтверджує написання. |
| [TC-EQU-CASE-API-001](http://tcm.local/test-cases/3134) | [EquipmentNameCaseApiTest](../../../../src/test/java/com/erp/tests/functional/equipment/EquipmentNameCaseApiTest.java).preservesSpellingAndModel | PASS · 7,451 с. GET моделі 1093 підтвердив Delta, потім dELTa для двох одиниць без дубля. |
| [TC-EQU-CASE-API-002](http://tcm.local/test-cases/3135) | EquipmentNameCaseApiTest.respectsLocationPermissions | PASS · 23,386 с. Без права редагування 403 і незмінний запис 3764. На своїй локації 200, МАЯК → Маяк для 3763. |
| [TC-EQU-CASE-API-003](http://tcm.local/test-cases/3136) | EquipmentNameCaseApiTest.concurrentEditsPreserveOneSpelling | PASS · 11,675 с. Обидві пари PUT дали 200/200. Одна модель 1091, після різних варіантів збережено philips. HTTP-інтервали перетнулися, паралельність транзакцій БД не вимірювали. |

Фінальний framework suite дав 194 PASS, 0 FAIL, 0 SKIP у TestNG та Allure. Усі 15 конфігураційних кроків пройдено. Обидва методи RegressionSuiteCompletenessTest пройдено, включно зі звіркою ui.xml та regression.xml. Перевірено побайтову відповідність трьох Java-файлів фічі та чотирьох suite XML робочому дереву. Повну регресію ERP не запускали.

Очищення підтверджено повторними GET. За два прогони видалено 9 + 10 одиниць майна з надходженнями й тестові категорії. Власні моделі архівовані, кількість одиниць нульова. Усі 32 створені локації неактивні. Тимчасових користувачів деактивовано. Усі вісім звітів очищення мають errors=0.

## Умови попередніх запусків run2 і run3

У вихідному робочому дереві компіляція зупинилася до виконання тестів. Локальні зміни в StorageRegionArchiveFixture.java на рядках 70 і 81 викликають відсутній StorageFixture.awaitHierarchyRegistration. Для ізольованого запуску скопійовано pom.xml та src у target/cpma6748/build. Лише в копії StorageRegionArchiveFixture.java взято з HEAD b795b80ec3948bae53609fbf14258d4950bb6629. Цей клас не бере участі у сценаріях майна. Початковий файл не змінено.

Maven offline, TestNG suite `equipment-name-case`, env dev. Вимкнено масове очищення, Google Sheets та автоматичний імпорт TCM. Збережені результати синхронізовано через AI API окремо. [Перший прогін run2](run2.md) зафіксував 1 PASS, 3 FAIL у перевірках автотестів, 0 SKIP. Після виправлення повторено весь набір.

## Синхронізація

[Production TCM · REQ-EQU-CASE](http://tcm.local/projects/1?feature=244) · AC-01. Перевірено текст вимоги, критерій, кроки, зв'язки та автоматизацію чотирьох кейсів через GET. Збережено [перший прогін №836](http://tcm.local/test-runs/836).

[Stage TCM · REQ-EQU-CASE](http://localhost:18100/projects/1?feature=243) · AC-01 (1368). Перевірено зв’язки та автоматизацію кейсів [API-001](http://localhost:18100/test-cases/3136), [API-002](http://localhost:18100/test-cases/3137), [API-003](http://localhost:18100/test-cases/3138) та [UI-001](http://localhost:18100/test-cases/3139). Збережено [перший прогін №514](http://localhost:18100/test-runs/514) та [фінальний №515](http://localhost:18100/test-runs/515). Обидва мають статус COMPLETED, середовище dev. GET підтвердив збіг усіх восьми результатів, часу виконання й пояснень FAIL зі збереженими результатами production TCM.

Після початкового HTTP 500 перевірено запис журналу. На момент повторної перевірки стовпець revisions.created_at уже мав NOT NULL DEFAULT CURRENT_TIMESTAMP. Усі шість нових ревізій отримали час створення. [Докази й дані синхронізації](stage-sync.md).

## Ревізії Forgejo

Обидва git fetch forgejo успішні. Через локальні зміни в обох деревах не виконував checkout або merge. Читав отримані forgejo/develop через git show та git grep. Код не підтверджує версію розгортання.

| Репозиторій | Робоча гілка та HEAD | Локальна develop, власні коміти / відставання | Отримано і прочитано develop |
|---|---|---|---|
| [Backend](https://forgejo.faita.army/CandyShop/candyshop-backend.git) | codex/planerka 6a68b563ff5365ac38b79e34ad2c56f1e898ae7b | eee9e8ca9b1d5ddb8ca1730bfe1d551e9bf1c22a, 0 / 527 | e8564bbccdb0b3fecf35af8be55645caa772bea6 |
| [Frontend](https://forgejo.faita.army/CandyShop/candyshop-frontend.git) | codex/planerka 06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9 | 3d7bbc089eb320b8918e7a43f79492023f13a836, 0 / 632 | 827edaf1b69629c70b09acdee076169cf6cff01d |

Backend cf6e4371 змінює порівняння у EquipmentFacade та збереження спільної моделі через EquipmentService.getOrCreateModelSpelledAs. EquipmentController приймає multipart PUT із частиною request. Форма useEquipmentForm надсилає повний стан. Перевіряємо «Редагувати» в картці, окреме вбудоване редагування через PATCH поза цим сценарієм. Робочий endpoint https://dev.cukerochka.sbs, API https://dev.cukerochka.sbs/server.
