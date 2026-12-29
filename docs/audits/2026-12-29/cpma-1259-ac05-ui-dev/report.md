# CPMA-1259 · AC-05 · Приймання без шаблону в UI на dev

**PASS для запитаного сценарію на dev.** Обидва приймання виконано з інтерфейсу. Після доукомплектування система автоматично закрила накладну. Первинний дефект із відмовою під час збереження неповного комплекту не відтворено.

## Фактичний прогін

Група `supplier-invoice-kits-ui`, suite `supplier-invoices`, прогін `cpma-1259-ac05-ui-dev-20261229-r1`. TestNG і Allure підтвердили **2 PASS, 0 FAIL, 0 SKIP**, 12 успішних конфігураційних кроків. [Результати й UUID](verification.md).

| AC-05 | Результат | Доказ |
| --- | --- | --- |
| TC-SIF-UI-021 · приймання без шаблону | PASS. Форма «Нове майно» → імпорт kit.xlsx → «Це комплект» → «Без шаблону» → дві складові, одна прийнята → «Зберегти й зіставити». HTTP 201. Комплект KIT-2026-0021, ID 3796, без специфікації. | [Форма](r1-abb726cf-32cf-485a-9f6e-845c22683b38-attachment.png), [відповіді та перевірки](TC-SIF-UI-021-r1.md) |
| TC-SIF-UI-021 · перед доукомплектуванням | PASS. Накладна ID 8 має статус «Внесено», показує нестачу блока живлення та недоступну кнопку закриття. У надходженні П-30234 модуль прийнятий, блок очікується. Статус надходження «Закрито за документами» стосується покриття прийнятої одиниці. | [Накладна](r1-8a284734-f4f2-4f23-a7c1-8b49e66a48a3-attachment.png), [склад до](r1-bf8e9933-e451-41aa-bc75-099fad2b5c61-attachment.png) |
| TC-SIF-UI-021 · після доукомплектування | PASS. «Прийняти складову» → серійний номер → «Підтвердити приймання». HTTP 200. Після повторного відкриття накладна «Закрито», обидві складові «Прийнято», повторне приймання недоступне. GET підтвердив комплект 3796, початковий модуль 3795, блок 3797, complete=true і незмінний зв’язок з надходженням 30234. | [Підтвердження](r1-1239b84b-5bb2-443d-b0a7-d78e611fcad3-attachment.png), [закрита накладна](r1-1579a718-a3d6-4026-814d-a77e0b732f15-attachment.png), [склад після](r1-b7cfdd78-5613-4c64-a493-1b3868721891-attachment.png) |
| TC-SIF-UI-008 · комплект із шаблоном | PASS. Після скасування повторно відкрито форму приймання, додано складову, закрито накладну 7. | [Скріншоти та відповіді](TC-SIF-UI-008-r1.md) |

## Окреме спостереження щодо дати

На [скріншоті після повторного відкриття](r1-b7cfdd78-5613-4c64-a493-1b3868721891-attachment.png) рядок блока живлення показує `29T10:32:51.872525Z.12.2026` за обраної дати `29.12.2026`. У GET комплекту (Allure 7873bfae) поле receivedAt має значення `2026-12-29T10:32:51.872525Z`. За прочитаною ревізією [ReceiptDocumentsDialog](https://forgejo.faita.army/CandyShop/candyshop-frontend/src/commit/827edaf1b69629c70b09acdee076169cf6cff01d/src/pages/supplier-invoices/ReceiptDocumentsDialog.tsx#L494) передає цю позначку часу у [formatDateToUI](https://forgejo.faita.army/CandyShop/candyshop-frontend/src/commit/827edaf1b69629c70b09acdee076169cf6cff01d/src/utils/dateTimeUtil.ts#L27). Функція розділяє рядок за дефісами, тому час опиняється між днем і місяцем. Це пояснює видимий результат. Формат дати виявлено візуально, він не входив до автоматичних перевірок AC-05.

## Перевірки та очищення

Обидва cleanupFlow успішні, errors=0. Скасовано власні накладні 7 і 8 зі звільненням зіставлень, видалено надходження, підтверджено відсутність обладнання і неактивність восьми локацій та чотирьох ресурсів. Скасовані накладні залишилися в історії. Загальне очищення вимкнено. Framework — 195 PASS, обидві перевірки RegressionSuiteCompletenessTest успішні. Повна ERP-регресія не входила до запиту.

## Синхронізація TCM

Обидва прогони прив’язані до ERP dev. Після імпорту повторно перевірено документацію, AC-05, зв’язки з кейсами та обидва результати. Історію API-ретесту збережено.

| TCM | Вимога | UI без шаблону | Суміжний UI | Прогін | Перевірка |
| --- | --- | --- | --- | --- | --- |
| Production | [AC-05](http://tcm.local/projects/1?feature=219) | [UI-021](http://tcm.local/test-cases/3139) | [UI-008](http://tcm.local/test-cases/2724) | [№840](http://tcm.local/test-runs/840) | [Звірка](tcm-production-r1.md) |
| Stage | [AC-05](http://localhost:18100/projects/1?feature=149) | [UI-021](http://localhost:18100/test-cases/3141) | [UI-008](http://localhost:18100/test-cases/1652) | [№519](http://localhost:18100/test-runs/519) | [Звірка](tcm-stage-r1.md) |

## План до запуску

| AC | Кейс і метод | Що заплановано |
| --- | --- | --- |
| AC-05 | TC-SIF-UI-021 · receivePlainKitAndCompleteInvoiceThroughUi | Через форму нового майна імпортувати накладну, прийняти одну з двох складових без шаблону, перевірити відкриту накладну, прийняти другу в тому самому комплекті та перевірити автоматичне закриття після повторного відкриття. |
| AC-05 | TC-SIF-UI-008 · kitCompositionPopupReturnsAndLatePartClosesInvoice | Суміжна регресія зі шаблоном, скасування та повторне відкриття форми пізньої складової. |

Звужений запит стосується UI. [API-ретест](../cpma-1259-ac05-dev/report.md) цього дня вже перевірив права анонімного запиту, конфлікт і сумісні конкурентні дії. У цьому прогоні новий шлях перевіряє послідовні дії ADMIN у власній локації. Для кроків приймання використовуються дії Playwright, API готує довідники, перевіряє стан і очищає дані.

## Передумови й контракт

- [AC-05](../../../REQ-SUPPLIER-INVOICE-FLOW.md) · [UI-тест](../../../../src/test/java/com/erp/tests/ui/SupplierInvoiceFlowUiTest.java#L567) · [Форма приймання](../../../../src/main/java/com/erp/pages/KitReceiptPage.java) · [Тестова накладна](../../../../src/main/java/com/erp/fixtures/SupplierInvoiceFlowFixture.java).
- ERP dev `https://dev.cukerochka.sbs`, API `https://dev.cukerochka.sbs/server`. У формі «Нове майно» пов’язану накладну створює імпорт Excel. Тест використовує один рядок із кількістю 1 та унікальним серійним номером. Створення або доукомплектування через API в основному сценарії не виконується.
- У [useEquipmentCreate](https://forgejo.faita.army/CandyShop/candyshop-frontend/src/commit/827edaf1b69629c70b09acdee076169cf6cff01d/src/pages/equipment/hooks/useEquipmentCreate.ts) імпорт задає invoiceLineIndex. У [kitReceiptState](https://forgejo.faita.army/CandyShop/candyshop-frontend/src/commit/827edaf1b69629c70b09acdee076169cf6cff01d/src/pages/equipment/receipt/kitReceiptState.ts) режим без шаблону передбачає specificationId=null і KEEP. [Валідатор](https://forgejo.faita.army/CandyShop/candyshop-backend/src/commit/e8564bbccdb0b3fecf35af8be55645caa772bea6/src/main/java/org/pm/tk/controller/validator/EquipmentReceiptValidator.java#L157) дозволяє відкладену складову за відсутності шаблону.

| Forgejo | Робоче дерево | Локальна develop | Прочитаний локальний ref forgejo/develop | Результат повторного fetch |
| --- | --- | --- | --- | --- |
| [Backend](https://forgejo.faita.army/CandyShop/candyshop-backend.git) | codex/planerka · `6a68b563ff5365ac38b79e34ad2c56f1e898ae7b` | `eee9e8ca9b1d5ddb8ca1730bfe1d551e9bf1c22a` | `e8564bbccdb0b3fecf35af8be55645caa772bea6` | Помилка автентифікації, новий SHA не отримано. Відносно наявного ref локальна develop має 0 власних комітів і відстає на 527, HEAD має 3 власних коміти. |
| [Frontend](https://forgejo.faita.army/CandyShop/candyshop-frontend.git) | codex/planerka · `06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9` | `3d7bbc089eb320b8918e7a43f79492023f13a836` | `827edaf1b69629c70b09acdee076169cf6cff01d` | Помилка автентифікації, новий SHA не отримано. Відносно наявного ref локальна develop має 0 власних комітів і відстає на 632, HEAD має 4 власних коміти. |

Свіжість цих ревізій та SHA розгорнутого dev не підтверджено. В обох робочих деревах є локальні зміни. Гілки не перемикали, merge не виконували, продуктовий код не змінювали.
