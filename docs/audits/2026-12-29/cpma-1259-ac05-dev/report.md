# CPMA-1259 · AC-05 · ERP dev · 29 грудня 2026

**Дефект на dev не відтворено.** Приймання неповного комплекту без шаблону повернуло HTTP 201. Накладна залишалася відкритою до приймання другої складової. Повторний GET підтвердив той самий комплект і закриту накладну.

## Фактичні результати

Окремий прогін `cpma-1259-ac05-dev-20261229-r1`. TestNG, Allure та локальні результати listener збігаються за всіма чотирма кейсами. **4 PASS, 0 FAIL, 0 SKIP**. Успішно виконано 23 конфігураційні кроки.

| AC-05 · результат і доказ | Перевірено на dev |
| --- | --- |
| [TC-SIF-API-012 · PASS](TC-SIF-API-012-r1.md) | HTTP 201. Комплект 3787 без шаблону з модулем 3786, очікуваним блоком живлення 5 і накладною 5. Попри matched=1 накладна ENTERED. Після HTTP 401 для анонімного запиту стан незмінний. ADMIN отримав HTTP 200. GET повернув той самий модуль, блок 3788 та complete=true. Накладна CLOSED, зв’язок з комплектом 3787 та надходженням 30228 збережено. |
| [TC-SIF-API-031 · PASS](TC-SIF-API-031-r1.md) | Комплект 3776. Одночасне приймання однієї складової дало HTTP 200 і 400, збережено лише PSU-B. Перекриття 655,57 мс. Кабель і антену прийнято паралельно з HTTP 200 і 200, перекриття 676,64 мс. GET підтвердив усі чотири ролі, серійні номери та CLOSED для накладної 3. Перекриття клієнтських запитів не доводить одночасності транзакцій БД. |
| [TC-SIF-API-011 · PASS](TC-SIF-API-011-r1.md) | Комплект 3784 залишився на v1 після створення v2. Після отримання блока накладна 4 закрилася, історія містить PART_RECEIVED. |
| [TC-SIF-UI-008 · PASS](TC-SIF-UI-008-r1.md) | У попапі видно отриману й очікувану складові. Скасування повернуло до складу. Після підтвердження в UI комплект 3790 повний, накладна 6 закрита. Додано три скріншоти. |

### Очищення та перевірки тестового коду

Усі чотири cleanup-методи пройшли з errors=0. Накладні 3–6 скасовано зі звільненням зіставлень, історію збережено. Надходження видалено, обладнання перевірено через GET із 404. Для 16 локацій, включно із сервісами, та восьми ресурсів повторне читання підтвердило архівацію. Витяги в кожному кейсі містять ID та результати очищення. У журналі Allure є попередження про підстановку параметра id в назві кроку під час очищення. Результати перевірено за фактичними відповідями та конфігураційними кроками.

Локальний suite framework дав 195 PASS, 0 FAIL, 0 SKIP, 15 успішних конфігураційних кроків. Обидві перевірки RegressionSuiteCompletenessTest пройшли. [Зведення TestNG та Allure](verification.md). Повну ERP-регресію не запускали, обсяг обмежено AC-05. Код продукту не змінювали.

## TCM

Проєкт 1. В обох TCM оновлено документацію вимоги, AC-05 та сценарії. Для API-031 додано окремий автоматизований кейс. У кожному середовищі створено один новий прогін ERP dev. Після запису повторно перевірено документацію, критерій, зв’язки з чотирма кейсами та результати 4 PASS. Попередні прогони збережено.

| TCM | Вимога | Кейс ретесту | Суміжні кейси | Прогін dev | Доказ |
| --- | --- | --- | --- | --- | --- |
| Production | [AC-05](http://tcm.local/projects/1?feature=219) | [API-012](http://tcm.local/test-cases/2717) | [API-011](http://tcm.local/test-cases/2716), [API-031](http://tcm.local/test-cases/3138), [UI-008](http://tcm.local/test-cases/2724) | [№839](http://tcm.local/test-runs/839) | [Повторне читання](tcm-production-r1.md) |
| Stage | [AC-05](http://localhost:18100/projects/1?feature=149) | [API-012](http://localhost:18100/test-cases/1645) | [API-011](http://localhost:18100/test-cases/1644), [API-031](http://localhost:18100/test-cases/3140), [UI-008](http://localhost:18100/test-cases/1652) | [№517](http://localhost:18100/test-runs/517) | [Повторне читання](tcm-stage-r1.md) |

## План до запуску

| AC | Кейс | Метод | Запланована перевірка |
| --- | --- | --- | --- |
| 05 | TC-SIF-API-012 | kitWithoutTemplateKeepsAgreedCompositionAndAcceptsLatePart | KEEP без specificationId, дві складові, одна очікується, відмова анонімному запиту, повторні GET до та після доукомплектування |
| 05 | TC-SIF-API-031 | concurrentLatePartsPreserveAgreedKit | Конфлікт за одну складову, потім дві сумісні дії в одному комплекті, точний склад та статус документа |
| 05 | TC-SIF-API-011 | kitUsesReceivedTemplateVersionAndClosesAfterLatePart | Незмінність версії v1 після створення v2 та закриття після отримання останньої складової |
| 05 | TC-SIF-UI-008 | kitCompositionPopupReturnsAndLatePartClosesInvoice | Суміжний UI зі шаблоном, перегляд складу, скасування, підтвердження |

Обсяг ретесту визначено за наданим API-дефектом. Інші критерії CPMA-1259 та первинне введення без шаблону в UI не входять до цього прогону. Ризик перегонів пов’язаний із повторним створенням обладнання та втратою одночасних змін одного комплекту.

## Контракт та ревізії

[Вимога](../../../REQ-SUPPLIER-INVOICE-FLOW.md) і кроки користувача визначають очікування. [Попередній HTTP 400 на parts[1].received](../../2026-12-18/cpma-1259-r1/cpma-1259-dev-20261218-r1/f62039b6-6b63-44a2-aa39-c4f88b714438-attachment.md) збережено в історії. Новий прогін використовує ERP dev `https://dev.cukerochka.sbs/server`. SHA розгорнутого сервера невідомий.

| Forgejo | Робоча гілка та HEAD до і після | Локальна develop | Отриманий і прочитаний forgejo/develop | Результат |
| --- | --- | --- | --- | --- |
| [Backend](https://forgejo.faita.army/CandyShop/candyshop-backend.git) | codex/planerka · `6a68b563ff5365ac38b79e34ad2c56f1e898ae7b` | `eee9e8ca9b1d5ddb8ca1730bfe1d551e9bf1c22a` | `e8564bbccdb0b3fecf35af8be55645caa772bea6` | fetch успішний. develop попереду на 0, позаду на 527. HEAD має 3 власних коміти та незбережені в Git зміни. |
| [Frontend](https://forgejo.faita.army/CandyShop/candyshop-frontend.git) | codex/planerka · `06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9` | `3d7bbc089eb320b8918e7a43f79492023f13a836` | `827edaf1b69629c70b09acdee076169cf6cff01d` | fetch успішний. develop попереду на 0, позаду на 632. HEAD має 4 власних коміти та незбережені в Git зміни. |

В обох репозиторіях гілки не перемикали, merge не виконували. Код прочитано через git show та git grep. У backend [EquipmentReceiptValidator.mayWait](https://forgejo.faita.army/CandyShop/candyshop-backend/src/commit/e8564bbccdb0b3fecf35af8be55645caa772bea6/src/main/java/org/pm/tk/controller/validator/EquipmentReceiptValidator.java#L157) дозволяє очікування за відсутності шаблону. [Зміна від 23 грудня](https://forgejo.faita.army/CandyShop/candyshop-backend/commit/003aea61d0b741c24952eaf78fdfc4467e06fe9a) містить приклад із рядком UNKNOWN та invoiceLineIndex=0. У frontend [canBePending](https://forgejo.faita.army/CandyShop/candyshop-frontend/src/commit/827edaf1b69629c70b09acdee076169cf6cff01d/src/pages/equipment/receipt/kitReceiptState.ts#L212) також дозволяє відкладену складову без шаблону.

Тести виконуються через [API-клас](../../../../src/test/java/com/erp/tests/functional/invoice/SupplierInvoiceFlowApiTest.java) і [UI-клас](../../../../src/test/java/com/erp/tests/ui/SupplierInvoiceFlowUiTest.java) у групі `supplier-invoice-kits` штатного suite `supplier-invoices`. Обидва класи входять до regression.xml. Дані готує ADMIN у динамічних локаціях. Перевірка прав охоплює анонімне приймання пізньої складової. Повна матриця ролей не входить до AC-05. Загальне очищення, пряму публікацію listener та Google Sheets вимкнено.
