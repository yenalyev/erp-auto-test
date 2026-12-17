# Видача ресурсів — швидке наповнення total партії

Дата: 17.12.2026, Europe/Kyiv. ERP: dev, `https://dev.cukerochka.sbs`, API `https://dev.cukerochka.sbs/server`.
Перед запуском endpoint перевірено HTTP GET: 200.

## Джерело коду

| Репозиторій | Forgejo URL | Checkout branch / HEAD | Отримана й прочитана develop | Результат |
|---|---|---|---|---|
| backend | https://forgejo.faita.army/CandyShop/candyshop-backend.git | codex/planerka / 6a68b563ff5365ac38b79e34ad2c56f1e898ae7b | ce3be478a26e9ed2bab044d93a2235bd7d3aa00c | fetch успішний; checkout не оновлювався через незбережені зміни; локальна develop має 0 власних комітів і відстає на 478 |
| frontend | https://forgejo.faita.army/CandyShop/candyshop-frontend.git | codex/planerka / 06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9 | 5a59a6f972e75f7e4e5c1710197644422079fe25 | fetch успішний; checkout не оновлювався через незбережені зміни; локальна develop має 0 власних комітів і відстає на 581 |

Читання SUT через git show отриманого ref; продуктові файли не змінено.
Frontend commit фічі: `01281d414d9293bfe46fb7c00d84322896fa9e80` (CPMA-6644).
Сам код не підтверджує розгортання на dev.

## План покриття перед запуском

| AC | TC | Метод | Статус |
|---|---|---|---|
| AC-10 | TC-REL-QF-UI-001 | maximumFillsOnlyTargetBatchAndRecalculatesTotal | Запланований |
| AC-11 | TC-REL-QF-UI-002 | nextBatchFillsOnlyPreviousEmptyValues | Запланований |
| AC-12 | TC-REL-QF-UI-003 | collapseRemovalAndOverLimitPreserveValues | Запланований |
| AC-13 | TC-REL-QF-UI-004 | confirmedQuickFillPersistsExactBatchesAndStock | Запланований |
| AC-13 | TC-REL-QF-API-003 | batchPayloadHonorsCreatedLocationPermissions | Запланований |
| AC-14 | TC-REL-QF-API-001 | concurrentMaximumCannotDoubleSpendBatch | Запланований |
| AC-14 | TC-REL-QF-API-002 | compatibleConcurrentBatchIssuesBothPersist | Запланований |

Ризик перегонів обов’язковий: дві форми можуть використати той самий максимум партії.
План регресії: згортання/зняття партії, ручні та дробові кількості, перевищення залишку,
ізоляція, права власника створеної локації, сумісне конкурентне списання; framework suite із RegressionSuiteCompletenessTest.
Окремі маршрути екіпажу/точки та редагування поза цим наскрізним прогоном; їх не оголошувати PASS.

## TCM

MCP tcm-ai-prod налаштований на застарілий tcm.lab, tcm-ai — localhost:8100.
Використовується AI API точних endpoint: http://tcm.local та http://localhost:18100, project 1.
Фактичні результати, cleanup і readback наведено нижче.

## Фактичний підсумок

**Статус роботи агента: виконано, виявлено дефект.** Підсумок останнього виконання кожного із семи кейсів: **6 PASS / 1 FAIL / 0 SKIP**. Це звірка окремих прогонів, а не вигаданий сукупний TCM-прогін.

**Стан продукту:** швидке наповнення і звичайна видача склад → склад працюють у перевіреному scope. AC-10–AC-13 підтверджені; AC-14 частково не виконаний: конкурентна видача максимуму повертає HTTP 500. Повністю успішною перевірку фічі не оголошено.

| AC | TC → метод | Останній результат | Доказ |
|---|---|---|---|
| AC-10 | [TC-REL-QF-UI-001 → maximumFillsOnlyTargetBatchAndRecalculatesTotal](../../../../src/test/java/com/erp/tests/ui/RelocationBatchQuickFillUiTest.java) | PASS | [TestNG](relocation-quick-fill-dev-r3-testng.md), [Allure](relocation-quick-fill-dev-r3-allure.md) |
| AC-11 | [TC-REL-QF-UI-002 → nextBatchFillsOnlyPreviousEmptyValues](../../../../src/test/java/com/erp/tests/ui/RelocationBatchQuickFillUiTest.java) | PASS | [TestNG](relocation-quick-fill-dev-r3-testng.md), [Allure](relocation-quick-fill-dev-r3-allure.md) |
| AC-12 | [TC-REL-QF-UI-003 → collapseRemovalAndOverLimitPreserveValues](../../../../src/test/java/com/erp/tests/ui/RelocationBatchQuickFillUiTest.java) | PASS | [TestNG](relocation-quick-fill-dev-r3-testng.md), [Allure](relocation-quick-fill-dev-r3-allure.md) |
| AC-13 | [TC-REL-QF-UI-004 → confirmedQuickFillPersistsExactBatchesAndStock](../../../../src/test/java/com/erp/tests/ui/RelocationBatchQuickFillUiTest.java) | PASS | [TestNG](relocation-quick-fill-dev-r4-testng.md), [Allure](relocation-quick-fill-dev-r4-allure.md) |
| AC-14 | [TC-REL-QF-API-001 → concurrentMaximumCannotDoubleSpendBatch](../../../../src/test/java/com/erp/tests/functional/relocation/RelocationBatchQuickFillApiTest.java) | FAIL | [TestNG](relocation-quick-fill-dev-r3-testng.md), [Allure](relocation-quick-fill-dev-r3-allure.md) |
| AC-14 | [TC-REL-QF-API-002 → compatibleConcurrentBatchIssuesBothPersist](../../../../src/test/java/com/erp/tests/functional/relocation/RelocationBatchQuickFillApiTest.java) | PASS | [TestNG](relocation-quick-fill-dev-r3-testng.md), [Allure](relocation-quick-fill-dev-r3-allure.md) |
| AC-13 | [TC-REL-QF-API-003 → batchPayloadHonorsCreatedLocationPermissions](../../../../src/test/java/com/erp/tests/functional/relocation/RelocationBatchQuickFillApiTest.java) | PASS | [TestNG](relocation-quick-fill-dev-r3-testng.md), [Allure](relocation-quick-fill-dev-r3-allure.md) |

### Історія виконання

| Спроба | PASS / FAIL / SKIP | Configuration failures | Пояснення |
|---|---|---|---|
| dev r1 | 0 / 0 / 0, не виконувався | Компіляція | Паралельна зміна PersonalProviderApiTest містила некоректний generic getMap; виправлено лише типи String,Object. Немає TCM-прогону, бо тестів не було. |
| [dev r2](relocation-quick-fill-dev-r2-testng.md) | 2 / 5 / 0 | 0 | Чотири UI timeout через помилку передумов: невиробничі партії не показуються звичайною формою. Окремий API FAIL: конкурентний HTTP 500. Обидва cleanup PASS. |
| [dev r3](relocation-quick-fill-dev-r3-testng.md) | 5 / 2 / 0 | 1 cleanup | Три UI PASS, два API PASS; API конкурентний HTTP 500 повторився на виробничих партіях. UI-збереження реально відбулося, але помилковий response predicate вимагав generateInvoice=false; waiter timeout і пропущений ID спричинили cleanup failure. |
| [dev r4](relocation-quick-fill-dev-r4-testng.md) | 1 / 0 / 0 | 0 | Лише цільовий UI-ретест збереження після виправлення predicate; точні GET партій/залишків і cleanup PASS. Конкурентний незмінний дефект не повторювали. |
| [framework final](relocation-quick-fill-framework-r3-testng.md) | 193 / 0 / 0 | 0 | Актуальні fixture/UI/API класи скомпільовані javac; framework suite PASS, RegressionSuiteCompletenessTest PASS. Попередні framework r1/r2 також 193 PASS. |

R3/R4 використовують виробничі партії 100, 12.5, 3.25. API-підготовка ADMIN; локації root, sender, recipient, control, supplier створюються динамічно, supplier передається через context. OWNER має права лише на явно передані створені локації. Сторонні локації та залишки не змінювали.

### Доведений дефект — неконтрольований HTTP 500 у конкурентній видачі максимуму

Кроки: створити партію 100 та контрольні партії 12.5 і 3.25; із одного snapshot підготувати дві видачі по 100 з тим самим batchUuid; прогріти авторизацію; запустити POST одночасно через CyclicBarrier.

Expected: одна видача прийнята, інша відхилена контрольованою бізнес-помилкою (400/409/412); точний залишок партії 0, контрольні партії незмінні.

Actual: HTTP 200 і HTTP 500 з текстом `Something went wrong`. R3: успішна видача 33711; source storage 18206, resource 18658, batchUuid `5997fcd2-7b4d-45a4-9b30-414b1c98569a`. Клієнтські інтервали перекриваються приблизно на 397 мс. GET підтвердив одноразове списання 100 та незмінні партії 12.5 і 3.25; подвійного списання не виявлено. Сумісні конкурентні видачі 2.5+3.25 збереглися без втрати змін.

Вплив: користувач отримує внутрішню помилку замість зрозумілого конфлікту залишку. Backend-причину без серверних логів не встановлено; її не підмінено припущенням. Продуктовий код не виправляли. Failing assert збережено у TC-REL-QF-API-001. Перекриття клієнтів не доводить перекриття транзакцій БД.

### Cleanup

Останній UI-ретест та обидва API-набори завершили tracked cleanup з GET архівації. Для r3 UI виконано [окреме recovery](r3-cleanup-recovery.md) лише за [точним manifest](r3-cleanup-manifest.md), без пошуку/видалення сторонніх даних. Видачу 33702 завершено; усі п’ять локацій цього набору архівовані, обидва ресурси неактивні, власні залишки нульові — перевірено GET. Оригінальний cleanup FAIL r3 збережено в історії. Історичні надходження та завершені переміщення залишено як аудит операцій.

Fixture тепер перед cleanup перечитує видачі свого exact sender і відстежує успішні POST навіть після падіння UI waiter. Recovery exit code 0; код/логи: scripts/RelocationQuickFillCleanup.java, target/relocation-quick-fill-cleanup-r3/run-r2.log.

### Синхронізація TCM

AC-10–AC-14 і сім кейсів з automation=true та посиланнями на код збережено в production і stage; попередні AC не змінено. Фактичні статуси кожного виконання імпортовано окремо з environment=dev, потім повторно прочитано. Сукупний підсумок не публікувався як окремий запуск.

| TCM | Вимога / кейси | Прогони | Readback |
|---|---|---|---|
| Production | [REQ-WMS-001-01-03, AC та кейси](http://tcm.local/projects/1?feature=17) | [r2:708](http://tcm.local/test-runs/708), [r3:711](http://tcm.local/test-runs/711), [r4:712](http://tcm.local/test-runs/712) | [Контракт](production-contract-readback.md), [фінальні статуси](production-final-readback.md) |
| Stage | [REQ-WMS-001-01-03, AC та кейси](http://localhost:18100/projects/1?feature=17) | [r2:380](http://localhost:18100/test-runs/380), [r3:383](http://localhost:18100/test-runs/383), [r4:384](http://localhost:18100/test-runs/384) | [Контракт](stage-contract-readback.md), [фінальні статуси](stage-final-readback.md) |

Початковий 400 від stage TCM був помилкою формату тестових даних: API testType має бути FUNCTIONAL. Виправлено; синхронізація та readback після цього успішні. Обхідних змін бізнес-AC для PASS не робили.

### Докази та межі

Вихідні TestNG XML, Allure та Maven logs збережено у target/relocation-quick-fill-dev-r2, dev-r3, dev-r4 та framework-r3. Стислі статуси і вибрані текстові вкладення збережено тут у Markdown, скріншоти — PNG. Нові runnable класи включені до regression.xml, relocations.xml та відповідного UI/domain suite. Одноразовий r4 `-Dtest=...#confirmedQuickFillPersistsExactBatchesAndStock` не завантажував XML listeners; результати опубліковано явним імпортом.

Не перевірено окремими наскрізними сценаріями: видача екіпажу/точці та редагування. Підстава scope: зміна у спільному RelocationItemRow, маршрути/permission endpoints цією зміною не змінювались; ці варіанти не оголошено PASS. Повна ERP-регресія не запускалась; суміжні перевірки включено до сценаріїв фічі, framework перевірено повністю.

Вибрані докази:
- [TC-REL-QF-UI-004 — before real confirmation](relocation-quick-fill-dev-r3-fd9c8e1b-6e27-44bb-a307-627b1431fb66-attachment.png)
- [TC-REL-QF-UI-001 — fractional maximum](relocation-quick-fill-dev-r3-95c6649c-111c-4f8f-8484-9e48079d6b17-attachment.png)
- [Concurrent client intervals](relocation-quick-fill-dev-r3-1a72e8cd-984b-4659-a5b5-f74eccc6c935-attachment.txt.md)
- [Concurrent batch GET verification](relocation-quick-fill-dev-r3-ac7e333d-b454-4ef4-b3eb-dc29e95a1a9f-attachment.txt.md)
- [Concurrent client intervals](relocation-quick-fill-dev-r3-c87ffad2-afe5-40cd-8fa4-9fcff28dc22e-attachment.txt.md)
- [Concurrent batch GET verification](relocation-quick-fill-dev-r3-3ca768e7-78dd-4246-9a46-b24658bca0e3-attachment.txt.md)
- [TC-REL-QF-UI-004 — before real confirmation](relocation-quick-fill-dev-r4-7288879f-0400-4e81-a841-87f8ad36db4c-attachment.png)
- [Saved quick-fill send](relocation-quick-fill-dev-r4-b3bf1169-d148-4633-a4e6-b3d126bdd7a9-attachment.txt.md)
