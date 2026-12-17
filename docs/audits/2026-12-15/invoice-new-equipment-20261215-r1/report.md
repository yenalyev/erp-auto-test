# Створення моделі майна з рядка накладної постачальника

Дата: 2026-12-15, Europe/Kyiv. ERP: **dev**, `https://dev.cukerochka.sbs`, API `https://dev.cukerochka.sbs/server`. Scope підтверджено користувачем: `/supplier-invoices`, нова модель довідника майна.

Статус роботи: **виконано, виявлено дефект продукту**. Стан продукту: основне створення моделі працює; виявлено дефект редактора. Первинне дослідження, URL/гілки/SHA Forgejo, отримані й фактично прочитані ревізії та причина читання через Git без checkout: [preparation.md](preparation.md). Розгорнутий SHA dev не встановлено; локальні SHA не видаються за ревізію середовища.

## Контракт і покриття

Додано AC-11 до наявної `REQ-SUPPLIER-INVOICE-FLOW`, без зміни AC-01…AC-10. Крім підтвердженого основного сценарію перевіряються збереження й інваріанти каталогу: відсутність дублів, атомарність відмови, чинні права, ізоляція й конкурентність. Редагування та ідентифікація — зачеплена регресія спільного вибору моделі. Продуктовий код не змінюється.

| AC-11: аспект | TC | Метод | Результат / доказ |
|---|---|---|---|
| Створення чернетки, внесеної накладної, повторне читання та повторне використання назви | TC-SIF-API-024 | `newModelPersistsAndExistingNameIsReused` | PASS — [основний прогін](invoice-new-model-dev-20261215-r1-evidence.md) |
| Порожня/архівна назва та невалідний сусідній рядок не залишають нових записів | TC-SIF-API-025 | `invalidNewModelRequestsAreAtomic` | PASS — [основний прогін](invoice-new-model-dev-20261215-r1-evidence.md) |
| Повний snapshot редагування UNKNOWN новою моделлю | TC-SIF-API-026 | `editCreatesNewModelWithoutChangingSiblings` | FAIL — HTTP 500; [точний request/response](edit-http-evidence.md), [прогін](invoice-new-model-dev-20261215-r1-evidence.md) |
| Два конкурентні створення: спільна назва / різні назви | TC-SIF-API-027 | `concurrentNewModelNamesRemainUniqueAndIsolated` | PASS — [основний прогін](invoice-new-model-dev-20261215-r1-evidence.md); overlap 640.4171 / 402.7576 мс |
| Anonymous і користувач лише на власній recipient не обходять права через нову назву | TC-SIF-API-028 | `newModelNameCannotBypassInvoicePermissions` | PASS — [основний прогін](invoice-new-model-dev-20261215-r1-evidence.md) |
| Реальний UI create → Внести → реєстр → картка → редактор; до save модель відсутня | TC-SIF-UI-015 | `newModelCanBeCreatedAndReopenedThroughInvoiceUi` | PASS — [основний прогін зі скріншотами](invoice-new-model-dev-20261215-r1-evidence.md) |
| Скасування pending моделі й регресія вибору наявної моделі → чернетка | TC-SIF-UI-016 | `cancelNewModelDoesNotPersistAndExistingModelRemainsSelectable` | PASS — [основний прогін зі скріншотами](invoice-new-model-dev-20261215-r1-evidence.md) |
| Реальне редагування UNKNOWN новою моделлю через UI | TC-SIF-UI-017 | `editNewModelThroughInvoiceUi` | FAIL — той самий HTTP 500; [стан форми](invoice-new-model-dev-20261215-r1/65ad9a09-e35d-4cab-b0e5-0faf014a19a5-attachment.png), [прогін](invoice-new-model-dev-20261215-r1-evidence.md) |
| Окрема ідентифікація UNKNOWN новою моделлю, стабільні ID/назва й контроль | TC-SIF-API-029 | `identifyCreatesNewModelWithoutChangingControlInvoice` | PASS — [ідентифікація](invoice-new-model-identify-dev-20261215-r1-evidence.md) |
| Реальна UI ідентифікація → збереження → reload та GET | TC-SIF-UI-018 | `identifyNewModelThroughInvoiceUi` | PASS — [ідентифікація зі скріншотами](invoice-new-model-identify-dev-20261215-r1-evidence.md) |

Нові методи розширюють існуючі класи, вже включені до `supplier-invoices.xml`, `regression.xml`; UI клас також включений до `ui.xml`. Нових класів чи одноразових suite XML немає.

## Фактичне виконання

| Прогін / підтримуваний suite | Scope | PASS / FAIL / SKIP | Configuration failures | Доказ |
|---|---|---|---|---|
| `invoice-new-model-dev-20261215-r1`, `supplier-invoices` | `supplier-invoice-new-model`, первинні 8 кейсів | 6 / 2 / 0 | 0 | [TestNG/Allure і скріншоти](invoice-new-model-dev-20261215-r1-evidence.md) |
| `invoice-new-model-adjacent-dev-20261215-r1`, `supplier-invoices` | `supplier-invoice-adjacent`: API-001/003/007/008, UI-001 | 5 / 0 / 0 | 0 | [Суміжна регресія](invoice-new-model-adjacent-dev-20261215-r1-evidence.md) |
| `invoice-new-model-identify-dev-20261215-r1`, `supplier-invoices` | `supplier-invoice-model-identify`: API-029, UI-018 | 2 / 0 / 0 | 0 | [Окреме покриття ідентифікації](invoice-new-model-identify-dev-20261215-r1-evidence.md) |
| `framework`, до виділення ідентифікації | Перевірки тестового коду | 192 / 0 / 0 | 0 | [Framework](framework.md) |
| `framework`, після останніх змін Java | Фінальний тестовий код | 192 / 0 / 0 | 0 | [Framework final](framework-final.md) |

Підсумок фічі за унікальними кейсами: **8 PASS / 2 FAIL / 0 SKIP** (10 TC). Суміжна ERP-регресія: **5 PASS**. Обидві framework-перевірки включають PASS `RegressionSuiteCompletenessTest.allRunnableErpTestsAreRegisteredInRegressionSuite`. Перший Maven процес повернув exit 1 через правильні FAIL продукту; це не помилка компіляції чи конфігурації.

Первинні TC-API-026/UI-017 об'єднували редагування й ідентифікацію; HTTP 500 першого кроку не дозволив виконати другу частину. Ідентифікацію винесено в API-029/UI-018, запущено лише їх. Історію першого виконання збережено; його Allure назви містять попередні імена методів. Сценарії доведеного збою редактора повторно не запускались. Assert успішного збереження лишився незмінним; актуальні `@Description` фіксують відомий дефект.

Фіча не має повного PASS по AC-11: редагування наявної UNKNOWN-позиції новою моделлю не зберігається. Через HTTP 500 не виконані наступні перевірки успішного редагування: persisted model link, повторне відкриття оновленого рядка, сталість його ID/бухгалтерської назви та контрольного рядка після успішного save. Вони лишаються в червоних автотестах. Приймання фізичних одиниць — окремий flow; у scope цієї фічі перевірено, що створення моделі не створює надходжень і не змінює запаси. Повна ERP-регресія не запускалась; виконано релевантну суміжну.

## Виявлена розбіжність

Реальна UI форма чернетки з UNKNOWN і контрольним ресурсним рядком дозволяє змінити вид першого на «Майно», вибрати «Створити модель» та натиснути «Зберегти». `PUT /api/v1/supplier-invoices/{id}` повертає **500 `Something went wrong`** замість збереження. API payload відтворює ту саму дію, включно зі snapshot `id/version`, новим `equipmentModelName`, збереженою документарною назвою й контрольним рядком. Підтверджено API та UI незалежно; основне створення і окрема ідентифікація пройшли.

Доказ: [точний PUT і відповідь](edit-http-evidence.md), [скріншот форми](invoice-new-model-dev-20261215-r1/65ad9a09-e35d-4cab-b0e5-0faf014a19a5-attachment.png). Початкові власні invoice ID: 141 (API), 153 (UI); обидва прибрані cleanup. Користувач не може завершити цей варіант редагування. Продуктовий код не виправлявся; зовнішній баг-тікет не створювався.

Гіпотеза для розробника, **не підтверджена логами dev**: у прочитаній backend ревізії `SupplierInvoiceFacade.applyLines` змінює `kind` керованого рядка до запиту `modelOf`; запит пошуку/створення моделі може спричинити auto-flush рядка EQUIPMENT ще без `equipment_model_id`, всупереч `ck_supplier_invoice_line_kind` з V245. Доступу до server-side trace не використовувалось; спостережуваний факт — HTTP 500 на валідній UI дії.

## Ізоляція та конкуренція

Fixtures створюють власні root/supplier/recipient/service локації й ресурси з унікальним маркером. ADMIN — підготовка; scoped actor створюється динамічно лише для recipient. Ресурси/запаси та контрольні документи перевіряються повторним GET. Всі успішні invoice ID відстежуються; cleanup також знаходить незареєстровану успішну UI/конкурентну відповідь лише на власному supplier.

Дві фази race використовують незалежні прогріті API клієнти, спільний barrier, start/end timestamps та перевірку позитивного HTTP overlap. Одна фаза має спільну нову назву, інша — різні. Перевіряються обидві накладні, конкретні назви/кількості/ID моделей і незмінний контроль. Клієнтське перекриття HTTP не доводить одночасність транзакцій БД.

Cleanup видаляє власні чернетки, скасовує власні внесені документи, архівує моделі й локації та перевіряє повторним GET. Внесена скасована накладна та архівна модель лишаються в історії. Fixture доповнено архівацією моделей навіть за відсутності категорії. **Для всіх 15 виконаних ERP кейсів cleanup PASS, errors=0**, включно з двома FAIL: [перевірка cleanup](cleanup.md). Докази архівації моделей, локацій та видалення чернеток у after-fixture вкладеннях звітів прогонів. Suite sweep вимкнено; прибиралися власні tracked дані.

## TCM

Планові визначення записано та прочитано повторно: production `http://tcm.local`, feature DB 219, AC-11 DB 1218; stage `http://localhost:18100`, feature DB 149, AC-11 DB 763. Спочатку 8 кейсів, після виділення ідентифікації — **10 ACTIVE автоматизованих кейсів**. AC-01…AC-10 та їхні ID збережені; REQ/TC не дублювались.

- План: [production](tcm-production-planned-definitions.md), [stage](tcm-stage-planned-definitions.md).
- Реалізовані визначення і перевірка полів/зв'язків: [production](tcm-production-implemented-definitions.md), [stage](tcm-stage-implemented-definitions.md).
- Результати трьох фактичних прогонів імпортовано окремо з власними `remoteRunId`, ERP environment=`dev`; історичні результати зберігаються. FAIL містить посилання на шлях доказів у репозиторії. Hosted Allure URL не заявляється.

## TCM: збережені вимоги, кейси й прогони

| TCM | REQ / AC-11 | Основні 8 кейсів | Суміжні 5 | Ідентифікація 2 |
|---|---|---|---|---|
| production | [REQ/AC](http://tcm.local/features/219/detail) | [616](http://tcm.local/test-runs/616) — 6 PASS / 2 FAIL | [617](http://tcm.local/test-runs/617) — 5 PASS / 0 FAIL | [618](http://tcm.local/test-runs/618) — 2 PASS / 0 FAIL |
| stage | [REQ/AC](http://localhost:18100/features/149/detail) | [294](http://localhost:18100/test-runs/294) — 6 PASS / 2 FAIL | [295](http://localhost:18100/test-runs/295) — 5 PASS / 0 FAIL | [296](http://localhost:18100/test-runs/296) — 2 PASS / 0 FAIL |

Всі 6 TCM прогонів перевірено повторним читанням: ERP `environment=dev`, правильні назви, статуси й кількості, 0 unmatched/outOfScope. Кожне виконання імпортовано зі стабільним `remoteRunId` із відповідного payload; AI GET повертає назву прогону, але не окреме поле remoteRunId. Усі 10 нових кейсів ACTIVE з прив’язками до виконуваних автотестів.

| Кейси AC-11 | production | stage |
|---|---|---|
| TC-SIF-API-024 | [2831](http://tcm.local/test-cases/2831) | [1772](http://localhost:18100/test-cases/1772) |
| TC-SIF-API-025 | [2832](http://tcm.local/test-cases/2832) | [1773](http://localhost:18100/test-cases/1773) |
| TC-SIF-API-026 | [2833](http://tcm.local/test-cases/2833) | [1774](http://localhost:18100/test-cases/1774) |
| TC-SIF-API-027 | [2834](http://tcm.local/test-cases/2834) | [1775](http://localhost:18100/test-cases/1775) |
| TC-SIF-API-028 | [2835](http://tcm.local/test-cases/2835) | [1776](http://localhost:18100/test-cases/1776) |
| TC-SIF-API-029 | [2839](http://tcm.local/test-cases/2839) | [1780](http://localhost:18100/test-cases/1780) |
| TC-SIF-UI-015 | [2836](http://tcm.local/test-cases/2836) | [1777](http://localhost:18100/test-cases/1777) |
| TC-SIF-UI-016 | [2837](http://tcm.local/test-cases/2837) | [1778](http://localhost:18100/test-cases/1778) |
| TC-SIF-UI-017 | [2838](http://tcm.local/test-cases/2838) | [1779](http://localhost:18100/test-cases/1779) |
| TC-SIF-UI-018 | [2840](http://tcm.local/test-cases/2840) | [1781](http://localhost:18100/test-cases/1781) |

Повторне читання прогонів і статусів кейсів:

- [production: invoice-new-model-dev-20261215-r1](invoice-new-model-dev-20261215-r1-tcm-production-run.md)
- [production: invoice-new-model-adjacent-dev-20261215-r1](invoice-new-model-adjacent-dev-20261215-r1-tcm-production-run.md)
- [production: invoice-new-model-identify-dev-20261215-r1](invoice-new-model-identify-dev-20261215-r1-tcm-production-run.md)
- [stage: invoice-new-model-dev-20261215-r1](invoice-new-model-dev-20261215-r1-tcm-stage-run.md)
- [stage: invoice-new-model-adjacent-dev-20261215-r1](invoice-new-model-adjacent-dev-20261215-r1-tcm-stage-run.md)
- [stage: invoice-new-model-identify-dev-20261215-r1](invoice-new-model-identify-dev-20261215-r1-tcm-stage-run.md)

Статус роботи агента: **виконано, виявлено дефект продукту**. Всі 10 кейсів виконано, докази/cleanup/TCM підтверджені. Стан продукту: **AC-11 частково підтверджено — редактор має HTTP 500**; перевірки успішного збереження після цієї зміни залишаються невиконаними через дефект. Умова ретесту — виправлення й розгортання редактора на dev; повторити API-026/UI-017 та близьку регресію окремим прогоном.

