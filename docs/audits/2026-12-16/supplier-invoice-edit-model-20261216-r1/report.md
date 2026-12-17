# Ретест HTTP 500 під час створення моделі в редакторі накладної

2026-12-16, Europe/Kyiv. ERP **dev**: UI `https://dev.cukerochka.sbs/supplier-invoices`, API `https://dev.cukerochka.sbs/server/api/v1`. Перед запуском фактичний endpoint перевірено: anonymous users/me повернув 401; тести авторизувалися через чинну браузерну сесію.

**Стан продукту: дефект у погодженому сценарії не відтворюється.** `TC-SIF-API-026` та `TC-SIF-UI-017` — PASS. Нова ACTIVE модель зберігається й прив’язується до того самого рядка; бухгалтерська назва та ресурсний рядок незмінні; картка та повторно відкритий редактор показують збережені дані. Нових дефектів у виконаному scope не виявлено.

**Робота агента: виконано, cleanup і синхронізація обох TCM підтверджені.** Погоджені критерії цього дефекту підтверджено. Повна ERP-регресія не запускалася; результати не поширюються на всі AC-01…AC-11 вимоги.

## Покриття критеріїв користувача

| AC цього дефекту | TC → автотест / метод | Фактичний результат і доказ |
|---|---|---|
| Чернетка UNKNOWN + ресурсний рядок → повний edit snapshot → нова модель → успішний PUT | TC-SIF-API-026 → SupplierInvoiceFlowApiTest.editCreatesNewModelWithoutChangingSiblings | PASS, assert 2xx; [відповіді PUT і повторних GET](edit-api-readback.md), [прогін](supplier-invoice-edit-model-dev-20261216-r1-evidence.md) |
| Реальні UI дії «Редагувати» → «Майно» → нова назва → «Створити модель» → «Зберегти» | TC-SIF-UI-017 → SupplierInvoiceFlowUiTest.editNewModelThroughInvoiceUi | PASS, [свіже виконання та скріншоти](supplier-invoice-edit-verified-dev-20261216-r1-evidence.md) |
| Одна нова модель в довіднику, правильний зв’язок та сталі ID | TC-SIF-API-026 / TC-SIF-UI-017 → ті самі методи, catalogue GET + invoice GET | PASS, ACTIVE і точна відповідність equipmentModelId; [API readback](edit-api-readback.md), [UI/API readback](supplier-invoice-edit-verified-dev-20261216-r1-evidence.md) |
| Бухгалтерська назва та інший рядок незмінні | TC-SIF-API-026 / TC-SIF-UI-017 → порівняння назви та повного snapshot сусіднього рядка | PASS, [API](edit-api-readback.md), [свіжий UI прогін](supplier-invoice-edit-verified-dev-20261216-r1-evidence.md) |
| Повторне відкриття показує збережені дані | TC-SIF-UI-017 → reload картки, повторне відкриття редактора, assert моделі/назви/ресурсу/кількості 2 | PASS, [редактор після повторного відкриття](supplier-invoice-edit-verified-dev-20261216-r1/8a53c62e-d61d-4dcd-b8ea-994929ab00b8-attachment.png) |

## Регресія й виконання

| Прогін | Scope | PASS / FAIL / SKIP | Configuration failures |
|---|---|---|---|
| [supplier-invoice-edit-model-dev-20261216-r1](supplier-invoice-edit-model-dev-20261216-r1-evidence.md) | supplier-invoices, group supplier-invoice-new-model: API-024…029, UI-015…018 | 10 / 0 / 0 | 0 |
| [supplier-invoice-edit-verified-dev-20261216-r1](supplier-invoice-edit-verified-dev-20261216-r1-evidence.md) | UI-017 зі свіжого збирання та суміжні API-018/020 | 3 / 0 / 0 | 0 |
| [Framework зі свіжого збирання](framework-verified.md) | HTTP/auth/fixtures/TCM infrastructure, RegressionSuiteCompletenessTest | 193 / 0 / 0 | 0 |

Всього ERP: **13 виконань PASS для 12 унікальних TC**, UI-017 виконано двічі. Попередній framework також мав 193 PASS: [первинна перевірка](framework.md).

Основний прогін перевірив також створення й нормалізоване повторне використання назви (API-024), порожні/архівні назви й атомарність відмов (API-025), конкурентні однакові/різні назви (API-027), права anonymous і динамічного scoped actor (API-028), окрему ідентифікацію UNKNOWN (API-029/UI-018), UI create/reopen (UI-015), скасування pending моделі й вибір наявної (UI-016). Кожен TC/метод та докази наведено в [основному прогоні](supplier-invoice-edit-model-dev-20261216-r1-evidence.md).

Суміжна AC-09/10: API-018 `editingDocumentFieldsPreservesMatchedReceiptAndSibling` підтвердив незмінність надходження, покриття й сусіднього рядка; API-020 `concurrentDocumentEditsRejectLostUpdateAndAllowIndependentInvoices` — одну успішну конфліктну зміну та один 409, відсутність змішаних полів/manualSum, успішні незалежні зміни, сталі залишки/покриття. [Докази суміжних сценаріїв](supplier-invoice-edit-verified-dev-20261216-r1-evidence.md).

Перегони виконано незалежними прогрітими клієнтами через barrier; HTTP overlap перевірено для обох фаз API-027 та конфліктних/незалежних редагувань API-020. HTTP overlap не доводить перекриття транзакцій БД. Процедуру concurrency.md прочитано до запуску.

## Зміни тестів і надійність доказів

Доповнено чинний [SupplierInvoiceFlowUiTest](../../../../src/test/java/com/erp/tests/ui/SupplierInvoiceFlowUiTest.java): перевірка бухгалтерської назви на картці, повторне відкриття редактора та assert збереженої моделі, назви й сусіднього ресурсу/кількості; додано ключові скріншоти. [API-026](../../../../src/test/java/com/erp/tests/functional/invoice/SupplierInvoiceFlowApiTest.java) вже відтворював потрібний повний snapshot, його assert не змінювався. Класи присутні в regression.xml і supplier-invoices.xml, UI клас — також у ui.xml. Нових класів або тимчасових suite XML не створено.

У першому прогоні Maven використав раніше скомпільований UI-клас, тому він підтверджує первинні перевірки картки/API, але **не** додані перевірки редактора. Після виявлення створено окремий build `target/sif-edit-verified-build-20261216`, перекомпільовано 701 main і 520 test sources та перевірено наявність нового assert/скріншота у bytecode. Framework і розширений UI-017 виконано з цього build; початкову історію збережено. Фактичні нові UI скріншоти також присутні в [окремому прогоні](supplier-invoice-edit-verified-dev-20261216-r1-evidence.md).

Дві суміжні API-перевірки та свіжий UI-017 запущено точковим `-Dtest=...#method+method,...#method`; він не завантажує suite TCM listeners. Результати обох ERP прогонів імпортовано явно з різними remoteRunId. Локальні докази наведено тут; hosted Allure URL не заявляється.

## Код SUT і середовище

Обидва fetch із правильних Forgejo URL успішні. Обидва робочі дерева брудні, тому develop не перемикався й не зливався; читання виконано через git show / git grep отриманого forgejo/develop. URL, гілки, SHA робочих дерев, отримані й прочитані SHA та результати порівняння локального develop: [source-provenance.md](source-provenance.md).

Backend `7a98f91b978b2aad1a2c805f1549447981a25f97` містить CPMA-6647: applyLines визначає модель до зміни kind керованого рядка, щоб проміжний стан не порушував ck_supplier_invoice_line_kind під час flush. Frontend отримано на `edca5f01d3c5f39cca6722cb7b4ddf1ddb938681`; перевірено SupplierInvoiceFormDialog та invoiceLines.toLineRequest. SHA реально розгорнутого dev окремо не встановлено; висновок про dev базується на фактичних API/UI тестах. Продуктовий код не редагувався.

## Cleanup

ADMIN створював власні динамічні parent/supplier/recipient/service локації та ресурси з маркером; рольовий тест використовував створеного scoped actor. Фіксовані location ID та OWNER_1 не застосовувалися. Глобальний orphan sweep вимкнено; cleanup працював лише з власними даними.

**Усі 13 after-fixtures PASS, errors=0.** Перевірено повторним GET видалення власних чернеток, CANCELLED для внесених документів, архівацію моделей, active=false для ресурсів і локацій; динамічний actor вимкнений. Скасовані документи й архівні моделі залишаються в історії за чинною політикою cleanup. Докази: [10 основних cleanup](supplier-invoice-edit-model-dev-20261216-r1-cleanup.md), [3 cleanup свіжого/суміжного прогону](supplier-invoice-edit-verified-dev-20261216-r1-cleanup.md); вкладення GET та архівації є у відповідних evidence.md.

## TCM

Уточнено [локальний контракт AC-11](../../../REQ-SUPPLIER-INVOICE-FLOW.md) та оновлено наявні REQ/AC-11 і два ключові кейси без дублів. Прочитано об’єкти до зміни й після; ID та інші AC збережено. Визначення: [production readback](tcm-production-implemented-definitions.md), [stage readback](tcm-stage-implemented-definitions.md).

| TCM | Вимога / AC-11 | API-026 | UI-017 | Основний прогін |
|---|---|---|---|---|
| production | [REQ/AC](http://tcm.local/features/219/detail) | [кейс](http://tcm.local/test-cases/2833) | [кейс](http://tcm.local/test-cases/2838) | [653](http://tcm.local/test-runs/653), 10 PASS |
| stage | [REQ/AC](http://localhost:18100/features/149/detail) | [кейс](http://localhost:18100/test-cases/1774) | [кейс](http://localhost:18100/test-cases/1779) | [330](http://localhost:18100/test-runs/330), 10 PASS |

Основний прогін повторно прочитано: [production](supplier-invoice-edit-model-dev-20261216-r1-tcm-production-run.md), [stage](supplier-invoice-edit-model-dev-20261216-r1-tcm-stage-run.md), ERP environment=dev, matched=10, unmatched/outOfScope=0.

Окремий свіжий/суміжний прогін: production [654](http://tcm.local/test-runs/654), stage [331](http://localhost:18100/test-runs/331), по 3 PASS. Повторне читання збережених результатів і статусів кейсів: [production](supplier-invoice-edit-verified-dev-20261216-r1-tcm-production-run.md), [stage](supplier-invoice-edit-verified-dev-20261216-r1-tcm-stage-run.md); ERP environment=dev, matched=3, unmatched/outOfScope=0. Історичні прогони збережено. Обидва нові remoteRunId відрізняються; дублювання одного виконання немає.
