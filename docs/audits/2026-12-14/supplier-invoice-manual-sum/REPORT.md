# Ручна сума позиції накладної — dev, 2026-12-14

Перевірки ERP завершено: **5/5 AC підтверджено**, актуальний результат **19 унікальних сценаріїв PASS / 0 FAIL / 0 SKIP**, з них 14 сценаріїв фічі/полів і 5 суміжної регресії. Продуктових дефектів у цьому scope не виявлено. Фінальний framework — **191 PASS / 0 FAIL / 0 SKIP**. Усі 24 after-method cleanup успішні. Production TCM синхронізовано й перевірено. Статус роботи агента: **частково виконано**, оскільки stage TCM недоступний.

Контракт: [REQ-SUPPLIER-INVOICE-FLOW / AC-10](../../../REQ-SUPPLIER-INVOICE-FLOW.md), останні п’ять AC користувача від 2026-12-14. Фактичний endpoint перед прогоном: `https://dev.cukerochka.sbs` відповів HTTP 200; API `https://dev.cukerochka.sbs/server`. Продуктовий код не змінювався. Ревізія розгортання dev не підтверджена.

## Походження коду

| Репозиторій Forgejo | Гілка / HEAD робочого дерева | Отриманий і прочитаний develop | Результат |
|---|---|---|---|
| [candyshop-backend.git](https://forgejo.faita.army/CandyShop/candyshop-backend.git) | codex/planerka / `6a68b563ff5365ac38b79e34ad2c56f1e898ae7b` | `5606ab57170b2f1f6801de487ccf340aeaccf20e` | Fetch успішний. develop `eee9e8ca9b1d5ddb8ca1730bfe1d551e9bf1c22a`, 0 локальних / 456 віддалених комітів. Дерево змінене, checkout/merge не виконувалися; читання через git show/grep forgejo/develop. |
| [candyshop-frontend.git](https://forgejo.faita.army/CandyShop/candyshop-frontend.git) | codex/planerka / `06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9` | `68eaf08ecae8827ea2b027bc9c1aca872c16f390` | Fetch успішний. develop `3d7bbc089eb320b8918e7a43f79492023f13a836`, 0 локальних / 564 віддалених комітів. Дерево змінене, checkout/merge не виконувалися; читання через git show/grep forgejo/develop. |

Forgejo remote перевірений за точним URL, GitLab origin не використовувався. Перша спроба fetch у sandbox отримала Permission denied для FETCH_HEAD; повтор із дозволеним розширенням доступу успішний. Код реалізує manualSum як persisted override, sum як effective amount, unitPrice nullable. UI надсилає manualSum, тому попередній API-017 оновлено з поля sum на справжній payload. Історичні прогони 2026-12-11 збережено.

## План покриття

| AC користувача → стабільний AC TCM | TC → метод | Початковий статус |
|---|---|---|
| 1: create/edit 99.99 без ціни → AC-10 | API-021 `manualSumWithoutPriceSurvivesCreateAndFullEdit`; API-023 `positionsManualSumWithoutPricePreservesCoverageAndSibling`; UI-012 `manualSumWithoutPricePersistsAcrossUiCreateAndEdit`; UI-014 `positionsDialogSavesManualSumWithoutPrice` | Заплановано |
| 2: автоматичні 20.50 → 30.75 → AC-10 | API-022 `automaticSumUpdatesUntilManualOverrideIsSaved`; UI-013 `automaticSumRecalculatesThroughUiAndAfterReopen` | Заплановано |
| 3: override 20.50 → 99.99 → AC-10 | API-017 `manualSumIsPersistedInsteadOfRecalculated`; UI-009 `manualSumCanBeEnteredAndSurvivesSaveAndReopen` | Заплановано |
| 4: кількість, перше введення/зміна ціни → AC-10 | API-021/022; UI-009/012 | Заплановано |
| 5: card/editor/API після reopen → AC-10 | API-021/023; UI-009/012/013/014 | Заплановано |

Усі TC мають префікс `TC-SIF-`. Наявні класи зареєстровані в supplier-invoices.xml/regression.xml, UI-клас також у ui.xml; нові runnable класи не створювалися.

Суміжна регресія: документарні поля/порожня ціна/нульова ціна, matched receipt і stock isolation; existing API-020 розширено одночасними manualSum 99.99/88.88 з одного version snapshot та незалежними змінами двох накладних. Ризик lost update є, тому використано два прогріті клієнти, barrier та вимір HTTP overlap; це не доказ одночасності транзакцій БД. Окремо запланована чинна рольова перевірка API-008 і lifecycle API-001/003/007/UI-001. Максимуми/округлення, очищення manualSum, повна ERP-регресія не входять у погоджений вузький scope.

Fixtures створюють власні root/supplier/recipient/service та два ресурси з унікальним маркером. ADMIN для arrange; рольовий тест створює scoped actor. AfterMethod cleanup відстежує власні ID, видаляє чернетки, скасовує внесені накладні, архівує ресурси/локації з GET; скасовані документи залишаються історією. Фактичний cleanup буде звірено з результатами.

## TCM перед виконанням

MCP-конектори вказують старі адреси localhost:8100 / tcm.lab, тому використовується AI API з явними адресами. Production http://tcm.local project 1: оновлення AC-10 та восьми кейсів перевірено GET, [readback](tcm-production-planned-definitions.md), [фіча 219](http://tcm.local/features/219/detail). Нові кейси спочатку DRAFT без automation links до реалізації. Stage http://localhost:18100: ConnectionRefused (WinError 10061), читання й синхронізація заблоковані; іншу адресу не підставляємо. Перед завершенням production буде оновлено з посиланнями на виконувані тести та фактичними результатами, stage залишається залежністю від доступності.

## Фактичні прогони

| Виконання | PASS | FAIL | SKIP | Configuration failures | Докази |
|---|---:|---:|---:|---:|---|
| r1: поля та ручна сума, 14 тестів | 13 | 1 | 0 | 0 | [TestNG/Allure](supplier-invoice-manual-sum-dev-20261214-r1-evidence.md), [cleanup](supplier-invoice-manual-sum-dev-20261214-r1-cleanup.md) |
| r2: уточнені edit-тести та суміжна регресія, 10 тестів | 10 | 0 | 0 | 0 | [TestNG/Allure](supplier-invoice-manual-sum-dev-20261214-r2-evidence.md), [cleanup](supplier-invoice-manual-sum-dev-20261214-r2-cleanup.md) |
| framework після початкових змін | 191 | 0 | 0 | 0 | [результат](framework-r1.md) |
| framework після фінальних змін | 191 | 0 | 0 | 0 | [результат](framework-final.md) |

Єдиний FAIL r1 — **помилка тесту TC-SIF-UI-014**, а не продукту: він створив внесену накладну й очікував EDIT_LINES без обов’язкового reopen. Доступний контракт дозволяє цю дію лише після перевідкриття; таймаут очікування кнопки підтверджений [скріншотом](supplier-invoice-manual-sum-dev-20261214-r1/8744e866-a3d0-4732-963a-02d4fbd3920c-attachment.png). Підготовку виправлено на накладну з власного надходження → картка → reopen із причиною → редактор позицій. Повтор r2 PASS. Початковий FAIL залишено в історії й позначено TEST ERROR у TCM payload, статус не змінювався на PASS заднім числом.

У r2 також виконано нові точні перевірки, що змінені кількості/ціни збереглися разом із ручною сумою; UI-012 включає перше введення ціни після повторного відкриття. Повторів незмінного доведеного продуктового збою немає. За всі 24 виконання: **23 PASS / 1 FAIL**, останній результат кожного з **19** унікальних TC — PASS. Компіляцію не зараховано як бізнес-перевірку.

## AC → TC → метод → результат і доказ

У таблиці всі TC мають префікс `TC-SIF-` і належать стабільному REQ-SUPPLIER-INVOICE-FLOW / AC-10. Методи розташовані в [API-тесті](../../../../src/test/java/com/erp/tests/functional/invoice/SupplierInvoiceFlowApiTest.java) та [UI-тесті](../../../../src/test/java/com/erp/tests/ui/SupplierInvoiceFlowUiTest.java).

| AC користувача | TC / метод | Фактичний результат |
|---|---|---|
| 1: створити/редагувати 99.99 без ціни | API-021 `manualSumWithoutPriceSurvivesCreateAndFullEdit`; API-023 `positionsManualSumWithoutPricePreservesCoverageAndSibling`; UI-012 `manualSumWithoutPricePersistsAcrossUiCreateAndEdit`; UI-014 `positionsDialogSavesManualSumWithoutPrice` | **PASS**. API sum/manualSum=99.99, unitPrice=null; UI створення, повний editor і positions editor. UI-012 додатково змінює суму на 88.88 без ціни та перевіряє повторне відкриття. [r1 API-023](supplier-invoice-manual-sum-dev-20261214-r1-evidence.md), [r2 API-021/UI-012/UI-014](supplier-invoice-manual-sum-dev-20261214-r2-evidence.md). |
| 2: без ручного вводу 2×10.25 → кількість 3 → 30.75 | API-022 `automaticSumUpdatesUntilManualOverrideIsSaved`; UI-013 `automaticSumRecalculatesThroughUiAndAfterReopen` | **PASS**. UI автоматичний preview 20.50 → 30.75, після save/reopen кількість 4 → 41.00; GET manualSum=null. [r1 UI-013](supplier-invoice-manual-sum-dev-20261214-r1-evidence.md), [r2 API-022](supplier-invoice-manual-sum-dev-20261214-r2-evidence.md). |
| 3: ручні 99.99 замість автоматичних 20.50 | API-017 `manualSumIsPersistedInsteadOfRecalculated`; UI-009 `manualSumCanBeEnteredAndSurvivesSaveAndReopen` | **PASS**. Реальний multipart manualSum=99.99 та UI input; ефективна сума 99.99 після GET/save/reopen. [r1 API-017](supplier-invoice-manual-sum-dev-20261214-r1-evidence.md), [r2 UI-009](supplier-invoice-manual-sum-dev-20261214-r2-evidence.md). |
| 4: зміна кількості, перше введення/зміна ціни не перезаписують 99.99 | API-021/022, UI-009/012 — методи вище | **PASS**. API без ціни → amount=3 → price=10.25 → amount=4/price=5; UI-009 amount=3/price=5, після reopen amount=4/price=7; UI-012 перше введення price=10.25 та очищення ціни залишають 99.99. [r2](supplier-invoice-manual-sum-dev-20261214-r2-evidence.md). |
| 5: card/editor/API зберігають ручну суму, порожню ціну та пріоритет | API-021/023, UI-009/012/014 — методи вище | **PASS**. Картка показує 99,99 і прочерк ціни; форма повторно відкриває 99.99 з порожнім input ціни; API повертає sum/manualSum=99.99/unitPrice=null. Подальші правки не скидають manualSum. [r1 API-023](supplier-invoice-manual-sum-dev-20261214-r1-evidence.md), [r2 UI](supplier-invoice-manual-sum-dev-20261214-r2-evidence.md). |

Окремий наочний доказ створення: [ручні 99.99 за порожньої ціни](supplier-invoice-manual-sum-dev-20261214-r1/ca37ab65-6d00-40a1-ace8-b56f7ea7919d-attachment.png). Повторне відкриття без ціни та зміна суми: [редактор](supplier-invoice-manual-sum-dev-20261214-r1/453ebba0-8c12-4a6b-ab7a-478cf5ae1e59-attachment.png). Allure містить явні скріншоти ключових UI-кроків та фінального стану кожного UI-тесту.

## Регресія, ізоляція та cleanup

- API-016/018/019 та UI-010/011 — **5 PASS r1**: поля документа, необов’язкова й нульова ціна, точні сусідні записи, зіставлення, покриття та складські залишки.
- API-020 — **PASS r1**: конкурентні редагування manualSum 99.99/88.88 одного version snapshot мають одного переможця й один 409, сума та код переможця не змішані. Незалежні накладні зберігають власні значення. HTTP overlap позитивний; межа висновку — перекриття запитів клієнтів, не транзакцій БД. [Докази конкурентних запитів](supplier-invoice-manual-sum-dev-20261214-r1-cleanup.md).
- API-001/003/007/008 та UI-001 — **5 PASS r2**: приймання разом із документом, часткове надходження за різні дні, видалення/звільнення лише потрібного рядка, права, UI-чернетка з реєстру. API-008 додатково відхиляє повний PUT із manualSum від anonymous та scoped owner, перевіряє незмінність документа й покриття.
- У r1 усі **14**, у r2 усі **10** after-method cleanup мають `errors=0`. Configuration failures, зокрема cleanup, відсутні. Власні чернетки видалено з GET 404, внесені документи скасовано з GET CANCELLED/matched=0, власні надходження видалено, ресурси/локації архівовано з повторними GET. Scoped actor деактивований із GET enabled=false. Скасовані документи лишаються історією. [r1 cleanup](supplier-invoice-manual-sum-dev-20261214-r1-cleanup.md), [r2 cleanup](supplier-invoice-manual-sum-dev-20261214-r2-cleanup.md).

## Зміни й відтворення

Додано шість методів: API-021/022/023 та UI-012/013/014. Наявні API-017/UI-009 переведено на актуальний контракт; API-020 перевіряє конкурентний manualSum; API-008 перевіряє права на його редагування. У [fixture](../../../../src/main/java/com/erp/fixtures/SupplierInvoiceFlowFixture.java) додано читання повного editable snapshot, включно з manualSum і nullable unitPrice, та replay PUT. Єдиний новий endpoint — SUPPLIER_INVOICE_UPDATE у SSOT. Жодних фіксованих ID локацій або OWNER_1 у нових сценаріях немає.

Використано підтримуваний supplier-invoices suite з групами, без одноразових XML. Реєстрацію наявних класів у domain/UI/regression suite перевірено; RegressionSuiteCompletenessTest PASS після фінальних змін. Python sync-скрипт пройшов py_compile; TCM-операції перевіряються фактичним readback.

```powershell
$env:JAVA_HOME='C:\Users\gigam\.jdks\corretto-21.0.9'
mvn test '-Denv=dev' '-Dsuite=supplier-invoices' '-Dgroups=supplier-invoice-fields,supplier-invoice-manual-sum' '-Duse.database=false' '-Dtcm.enabled=false' '-Dsurefire.reportsDirectory=target/sim-r1-surefire' '-Dallure.results.directory=target/sim-r1-allure'
mvn test '-Denv=dev' '-Dsuite=supplier-invoices' '-Dgroups=supplier-invoice-manual-sum-edit,supplier-invoice-adjacent' '-Duse.database=false' '-Dtcm.enabled=false' '-Dsurefire.reportsDirectory=target/sim-r2-surefire' '-Dallure.results.directory=target/sim-r2-allure'
mvn test '-Denv=dev' '-Dsuite=framework' '-Dsurefire.reportsDirectory=target/sim-framework-final-surefire' '-Dallure.results.directory=target/sim-framework-final-allure'
```

Історичний r1 відтворює стан тесту до виправлення UI-014; поточний код містить виправлення. Для нового запуску слід обрати нові report/allure directories, щоб не змішувати докази. `tcm.enabled=false` залишає публікацію явному importer, а не suite listener; обидва TestNG/Allure прогони зібрано окремо.

## Фінальна синхронізація TCM

Production [REQ/AC/TC, feature 219](http://tcm.local/features/219/detail): десять ACTIVE автоматизованих кейсів та AC-08/09/10 перевірено повторними GET, [фінальні визначення](tcm-production-implemented-definitions.md). Стабільні ID збережені; зміст AC-08/09 не переписувався під реалізацію, інші AC не змінено. Поля й кроки кожного керованого кейсу звірено з кодом. Результати r1/r2 опубліковано як окремі виконання зі стабільними remoteRunId, щоб повторна синхронізація не створювала дубль:

- [Прогін 586 / r1](http://tcm.local/test-runs/586): 13 PASS / 1 FAIL / 0 SKIP, matched=14, unmatched/outOfScope порожні; [readback прогону й кейсів](supplier-invoice-manual-sum-dev-20261214-r1-tcm-production-run.md). FAIL UI-014 збережено як помилку тесту.
- [Прогін 587 / r2](http://tcm.local/test-runs/587): 10 PASS / 0 FAIL / 0 SKIP, matched=10, unmatched/outOfScope порожні; [readback прогону й кейсів](supplier-invoice-manual-sum-dev-20261214-r2-tcm-production-run.md). Обидва прогони COMPLETED і environment=dev, статуси всіх items та відповідних кейсів перевірені.

Після обох імпортів окремим GET повторно звірено **всі 19 актуальних ACTIVE кейсів**: executionStatus=PASS та правильний featureId; [фінальна перевірка production](tcm-final-verification.md).

Stage недоступний: `ConnectionRefused / WinError 10061` для погодженого `http://localhost:18100`. [Історичне посилання на фічу 149](http://localhost:18100/features/149/detail) взято з попереднього аудиту, поточний стан не підтверджено через відсутність з’єднання. Вимоги, нові/оновлені кейси й обидва результати **не синхронізовані зі stage**. [Збережені payload та умова продовження](tcm-stage-pending-results.md); [скрипт синхронізації](../../../../scripts/sync_tcm_supplier_invoice_manual_sum.py) може повторити визначення та імпорт після відновлення endpoint. Production TCM і ERP dev — різні системи; production ERP не тестувався.

Статус продукту в погодженому scope: **5/5 AC PASS, дефектів не виявлено**. Статус роботи агента: **частково виконано через недоступність stage TCM**. Невиконаних бізнес-AC немає; невиконана дія — синхронізація stage REQ/AC/TC і двох прогонів. Для завершення потрібна доступність погодженого stage endpoint, після чого sync/readback мають бути повторені. Повна ERP-регресія та неузгоджені граничні правила суми не заявляються як виконані.
