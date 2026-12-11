# ACCOUNTING зіставлення — конкурентне збереження, dev, 24.11.2026

**Продукт: ретест дефекту PASS на dev; HTTP 500 не відтворено. Suite імпорту: 15 PASS / 0 FAIL / 0 SKIP; framework: 157 PASS / 0 FAIL / 0 SKIP. Робота агента: частково виконано лише через недоступність production TCM; заплановані тести, докази, cleanup та stage TCM завершено.** Історичні HTTP 200/500 і прогони збережені.

## Контракт і фактичне покриття

Джерело очікування — опис дефекту користувачем: два успішні запити й рівно одна трійка ACCOUNTING + externalId + resourceId. [Вимога](../../../REQ-REL-INVOICE-IMPORT.md), AC-08, існуючий стабільний TC-REL-IP-API-010; дубль кейсу не створюється. Тест переміщено з широкого AC-06 до окремого AC-08, AC-06 зберігає контракт UI отримання.

- **AC-08 → TC-REL-IP-API-010 → InvoiceImportApiTest.concurrentAccountingMappingsStayUnique → PASS.** Спільний порожній snapshot, два окремі прогріті HTTP-клієнти ADMIN, однакові payload до barrier, фактичне перекриття HTTP, 200/200, рівно один mapping у GET, ID відповідей дорівнюють ID з GET.
- У тому самому кейсі: послідовний replay зі збереженням повного запису та ID; незмінність mappings сусіднього ресурсу; сумісні одночасні mappings одного externalId на два ресурси, по одному запису на кожну трійку; попереднє mapping незмінне.
- **AC-01 → TC-REL-IP-API-001/002 → xlsxPreservesInvoiceValues / xlsPreservesInvoiceValues → 2 PASS.** Справжні XLSX/XLS та значення базового шаблону.
- **AC-02 → TC-REL-IP-API-003/008 → partialRowsRemainAvailable / accountingAliasOverridesNameSuggestions → 2 PASS.** MATCHED/SUGGESTED/UNMATCHED, нерозпізнаний рядок, пріоритет alias після replay.
- **AC-03 → TC-REL-IP-API-004/005/006 → unsupportedFileIsRejected / brokenWorkbookIsRejected / emptyWorkbookIsRejected → 3 PASS.** Контрольований 400 без мутацій.
- **AC-04 → TC-REL-IP-API-007 → recipientPermissionIsEnforced → PASS.** Динамічний owner, 200 на власну локацію / 403 на контрольну та ізоляція обох.
- **AC-05 → TC-REL-IP-UI-001/002 → uploadPreviewAndCancel / resolveRowsAndApplyToForm → 2 PASS.** Реальні upload/preview/cancel/apply; unknown і нульова кількість блокують apply.
- **AC-06 → TC-REL-IP-UI-004 → rememberedMappingAndReceiptPersist → PASS.** Реальний remember, повторний parse, submit отримання з файлом, GET та stock. [Ключовий UI-крок](accounting-mapping-race-dev-20261124-r1/4023dc9f-e3c6-47a8-8bc8-5f609c6ec8ec-attachment.png).
- **AC-07 → TC-REL-IP-API-009, TC-REL-IP-UI-003/005 → unknownTemplateReturnsUnrecognizedRows / invalidUploadDoesNotCallParser / unknownTemplateHasNoApplicableRows → 3 PASS.** Неприйнятний формат, >25 MiB, unknown template. Рівно 25 MiB та відсутність recipient окремо не виконані; це межі часткового покриття AC-07, не PASS цих варіантів.
- Загальний evidence всіх методів та статусів: [індекс результатів](accounting-mapping-race-dev-20261124-r1-results.json), [TestNG](accounting-mapping-race-dev-20261124-r1/testng-results.xml), 12 UI-скріншотів у каталозі прогону. Загальні межі Excel із [початкового звіту](../invoice-import-20261124-r1/report.md) зберігаються: довільні макети, формули/кілька аркушів та кілька однакових точних назв ресурсів окремо не перевірені.
- Нових правил доступу endpoint не заявлено. ADMIN виконує конкурентний сценарій; динамічний location owner і власна/контрольна локації входять до чинної регресії парсингу. Окрема повна RBAC-матриця збереження mappings поза вузьким scope дефекту.

Ризик перегонів обов'язковий: одночасна вставка однакової унікальної трійки у спільну таблицю. Одна конфліктна та одна сумісна пара за запуск; без повторення незмінного доведеного збою. Клієнтське HTTP-перекриття не доводить перекриття транзакцій БД; PASS цього сценарію не доводить відсутність усіх можливих перегонів.

## Середовище, запуск та ізоляція

Конфігурація dev: frontend `https://dev.cukerochka.sbs`, backend `https://dev.cukerochka.sbs/server`. Фактичні HTTP evidence підтверджують `POST https://dev.cukerochka.sbs/server/api/v1/resources/reconciliations`. Production ERP не тестувався. Прогін завершився 24.11.2026 о 15:54:50 Europe/Kyiv.

Підтримуваний suite: `invoice-import`, обидва класи вже зареєстровані в `regression.xml`. Запуск із окремими build/Allure-каталогами, `tcm.enabled=false`: фактичні результати публікуються окремим перевіреним імпортом у правильні TCM endpoints. Не створено тимчасових suite XML. `framework` запускається окремо після зміни Java, включно з RegressionSuiteCompletenessTest.

InvoiceImportFixture створює власні parent/recipient/control локації, два ресурси з UUID-маркером. Відсутні фіксовані location IDs та OWNER_1. Cleanup завжди видаляє mappings тільки власних ресурсів, включно з результатами несподівано успішного race, виконує GET порожніх mappings, архівує ресурси/локації та перевіряє active=false. Для UI отримання також видаляється власне переміщення та перевіряється відкат залишку.

## Результат конкурентного ретесту та cleanup

Однакові запити виконано о 15:50:53 Europe/Kyiv: `source=ACCOUNTING`, `externalId=IP4493752df930-same`, `externalName=IP4493752df930 external`, `resourceIds=[7411]`. **200/200**, обидві відповіді містять mapping **674**, HTTP перекриття **390,6323 мс**. GET показав рівно один запис; sibling 7412 не отримав цього mapping. Послідовний replay повернув той самий ID і не змінив повний запис, включно з audit-полями. [Час і відповіді](accounting-mapping-race-dev-20261124-r1/6908229e-2ebb-41df-9f29-1be1a0f1ed54-attachment.txt), [перший GET](accounting-mapping-race-dev-20261124-r1/9b558fef-7d46-4098-a1b2-c24f7874b15d-attachment.json).

Сумісна пара о 15:50:57: `externalId=IP4493752df930-shared`, ресурси 7411/7412; **200/200**, mapping **677/678**, перекриття **398,4448 мс**. GET підтвердив по одному запису на кожну трійку; mapping 674 не змінився. Каталог, залишки обох локацій та журнал залишилися незмінними. [Час і відповіді](accounting-mapping-race-dev-20261124-r1/2b93d14e-ad62-42cf-9b33-5aaeb2017295-attachment.txt).

Усі **15 cleanupImport PASS**, **globalTeardown PASS**, configuration failures **0**. Повторні GET підтвердили: **30 ресурсів active=false**, **45 локацій active=false**, власний RBAC-користувач enabled=false; mappings власних ресурсів видалено. Для race збережено окремі [7 HTTP cleanup exchanges](race-cleanup-verification.json), включно з двома фінальними порожніми GET для 7411/7412. UI отримання видалено, залишки повернулися до нуля; відповідний assertUnchanged відпрацював у PASS cleanup. Фінальний suite sweep не знайшов зареєстрованих локацій/областей, що потребують додаткового прибирання.

Висновок обмежено цим виконанням: початковий дефект не відтворено; це узгоджується зі зміною CPMA-1216 у свіжому Forgejo develop. Причинний зв'язок із конкретним deployed commit не доведено, оскільки SHA розгорнутого backend невідомий. Нових дефектів у запланованих сценаріях не виявлено.

## Перевірки тестового коду

`framework` r2: **157 PASS / 0 FAIL / 0 SKIP**, configuration failures **0**, у тому числі **RegressionSuiteCompletenessTest PASS**. [TestNG](framework-testng-results.xml), [стислий результат](framework-results.json). Перший sandbox-запуск зупинено без завершених результатів після тривалої відсутності прогресу; він не рахується як PASS або продуктовий FAIL. Повторний запуск поза sandbox завершився успішно; точну причину паузи першого процесу не встановлено. Python sync/report scripts перевірено через py_compile.

Команди завершених запусків (кожна з окремими build/Allure каталогами):

```powershell
mvn test -Denv=dev -Dsuite=invoice-import -Dtcm.enabled=false -Dtest.output.directory=target/accounting-mapping-race-20261124-r1 -Dallure.results.directory=target/accounting-mapping-race-20261124-r1/allure-results
mvn test -Denv=dev -Dsuite=framework -Dtest.output.directory=target/accounting-mapping-framework-20261124-r2 -Dallure.results.directory=target/accounting-mapping-framework-20261124-r2/allure-results
```

Тести: [InvoiceImportApiTest](../../../../src/test/java/com/erp/tests/functional/invoice/InvoiceImportApiTest.java), [InvoiceImportUiTest](../../../../src/test/java/com/erp/tests/ui/InvoiceImportUiTest.java), [fixture](../../../../src/main/java/com/erp/fixtures/InvoiceImportFixture.java). Змінено лише конкурентний API-кейс, його вимогу й інструменти збереження/синхронізації доказів. Повна ERP-регресія не запускалась: SUT не змінювався, суміжне покриття — підтримуваний invoice-import suite.

## Актуальність коду SUT

- Backend Forgejo: `https://forgejo.faita.army/CandyShop/candyshop-backend.git`. Робоча гілка `codex/planerka`, HEAD `6a68b563ff5365ac38b79e34ad2c56f1e898ae7b`, дерево містить сторонні зміни. `git fetch forgejo` успішний; отримано й прочитано `forgejo/develop` **d1d8d099161f6f03dbe2c9a398460d7b5cc851bc**. Локальний develop відстає на 230 комітів, власних комітів поза Forgejo develop немає (0/230). Checkout не оновлено через незбережені зміни; читання тільки `git show`/`git grep` отриманого ref.
- Frontend Forgejo: `https://forgejo.faita.army/CandyShop/candyshop-frontend.git`. Робоча гілка `codex/planerka`, HEAD `06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9`, дерево містить сторонні зміни. `git fetch forgejo` успішний; отримано й прочитано `forgejo/develop` **e72caa52e206b1d1f99230222b95a650fb832f7a**. Локальний develop відстає на 317 комітів, власних комітів немає (0/317). Checkout не оновлено з тієї самої причини.

У backend отриманого develop є commit `26e372d2`, CPMA-1216: ResourceReconciliationRepository.insertIfAbsent використовує `ON CONFLICT (source, external_id, resource_id) DO NOTHING`, service повторно читає mapping; facade сортує й унікалізує resourceIds. Frontend useRelocationCreateInput.applyInvoiceImport надсилає ACCOUNTING/externalId/externalName/resourceIds=[id] через Promise.allSettled. Наявність зміни в Git не підтверджує її розгортання; SHA розгорнутого dev backend наразі не встановлено. Продуктові файли не редагувалися.

## TCM

- Stage `http://localhost:18100`, project 1: вимогу, новий AC-08 (DB 996) та існуючий TC-REL-IP-API-010 (DB 2375) оновлено; GET підтвердив поля, незмінність інших AC й automation=true. [Readback](tcm-stage-records.json), [вимога](http://localhost:18100/projects/1?feature=194), [кейс](http://localhost:18100/test-cases/by-test-id/TC-REL-IP-API-010). Новий [прогін 449](http://localhost:18100/test-runs/449): **15 PASS**, matched=15, unmatched=0, outOfScope=0, environment=dev. [Import readback](accounting-mapping-race-dev-20261124-r1-tcm-stage-run.json) та [фінальний GET вимоги/кейсу/прогону](tcm-stage-final-readback.json) підтвердили всі статуси й зв'язки.
- Production `http://tcm.local`, project 1: DNS `getaddrinfo failed`, читання/синхронізація заблоковані. [Причина](tcm-production-blocked.json). Для продовження потрібна доступність tcm.local. Старі endpoints MCP (`localhost:8100`, `tcm.lab`) не використані як заміна.

Production TCM: не оновлено REQ/AC-08/TC і не імпортовано поточний прогін через DNS-блокування до першої зміни. Для продовження після відновлення tcm.local готові [definition payload](tcm-sync-payload.json), [фактичні результати](accounting-mapping-race-dev-20261124-r1-payload.json) та [скрипт](../../../../scripts/sync_tcm_accounting_mapping_race.py). Старі прогони й попередній FAIL залишилися в історії. Без підтвердженої production-синхронізації повний цикл не оголошується завершеним.
