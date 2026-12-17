# UI-категоризація віддаленого майна

**Чинне групування задач — два імпруви (17.12.2026):** списання/сповіщення/причина SUPERSEDED об’єднані в IMP-EQU-SREQ-LIFECYCLE; віддалена UI-категоризація — окремий IMP-EQU-SREQ-REMOTE-CATEGORY. Фактичні результати й докази нижче збережені як історія перевірки. [Актуальна класифікація та TCM](../../2026-12-17/equipment-service-requests-improvements-r1/report.md).

Перевірка виконується на ERP dev за завданням користувача 17.12.2026. Служба має проставляти власну категорію позначеному віддаленому майну через UI без equipment.update фізичної локації. [План](plan.md), [36 активних кейсів](contract.md), [REQ](../../../REQ-EQU-SREQ.md).

**Виявлено продуктовий UI-блокер: служба не може пройти до призначення своєї категорії позначеному віддаленому майну з перевіреними правами на службу.** Фактичний прогін remote-category-ui-r1: **0 PASS / 1 FAIL / 0 SKIP**, configuration failures **0**. Роботу з перевірки, доказів, cleanup і синхронізації завершено; продуктовий сценарій не проходить.

AC-10 → **TC-EQU-SREQ-UI-016** → `remoteServiceCategoryCanBeAssignedThroughUiWithoutPhysicalUpdate` → **FAIL**. [TestNG/Allure, screenshots та cleanup](remote-category-ui-r1-results.md), [структурований UI/readback](remote-ui-readback.md). UI-015 з попереднього прогону лишається PASS у власному scope: UI на фізично власному майні та API для віддаленого. Цей PASS не доводив віддалений UI-маршрут і не переписаний.

## Новий дефект: віддалене позначене майно недоступне для UI-категоризації

Передумови: службою A позначені дві одиниці: remote **4098 / EQ-2026-2427** на фізичній локації **18117** та own **4099 / EQ-2026-2428** фізично на A (**18120**). Обидві ще без категорії служби. Непозначений контроль **4100** на **18118**. Усе створено ізольовано з маркером `eqqty-d41dc6e5`.

Фактичні effective права актора: **equipment.read/update на A=true**, equipment.read/location.read на 18117=true, **equipment.update на 18117/18118=false**. Це не помилка рольових передумов. Актор тією самою UI-сесією успішно створив категорію служби **3**, що додатково підтверджує доступ до категорій A.

Кроки відтворення:

1. У просторі A відкрити «Категорії майна», створити власну категорію служби. Довідник показує **2 одиниці** з категорією «Не вказано».
2. У «Майні служби» перевірити обидві одиниці, відкрити деталі remote. Remote видно; кнопки «Редагувати» в її картці немає.
3. Повернутись у «Категорії майна» й реально натиснути посилання **«2 одиниці»** без категорії.
4. Спробувати обрати remote для масового призначення категорії служби.

**Очікується:** віддалена одиниця доступна для вибору й UI-призначення категорії A без equipment.update на фізичну локацію. Після «Зберегти» GET повертає serviceCategory=3, service=A; локація, загальна категорія, стан та інші фізичні поля незмінні, own/control не змінені.

**Фактично:** перехід відкриває `/equipment?serviceCategory=none`, але таблиця містить лише own **4099**. Remote **4098** відсутня, обрати її та виконати bulk category/save неможливо. Жодного PUT categories/equipment браузер не надіслав. GET remote лишається **service=A, serviceCategory=null**; фізичні поля й own/control незмінні.

Реальний браузерний GET містить одночасно `storageIds=18120`, `serviceId=18120`, `serviceCategoryNotSet=true`. Remote фізично на **18117**, тому такий запит її виключає. [Повний URL, before/after та видимість UI](remote-ui-readback.md).

Докази:

- [Створена категорія A, посилання на 2 одиниці](screenshots/remote-category-ui-r1/1d2bc494-aaf3-4f03-a5e5-31d265dc291c-attachment.png).
- [Обидві одиниці видно у «Майні служби»](screenshots/remote-category-ui-r1/43056f00-0954-4f55-b60a-2ac1b61edffd-attachment.png).
- [Картка remote та доступні дії](screenshots/remote-category-ui-r1/dc308618-9b90-4976-9768-2c2d49ef71cf-attachment.png).
- [Після переходу в таблиці лише фізично власна одиниця](screenshots/remote-category-ui-r1/813f3121-3224-433c-8609-39fdea8efcc7-attachment.png).
- Effective права, GET snapshots та фактичний assertion збережені у [доказах виконання](remote-category-ui-r1-results.md). Assert очікуваної поведінки не послаблено; API-обхід не використовувався.

Це **один дефект доступності UI-категоризації**, а не дублікати за окремими екранами. Створення категорії працює. Прийняття запиту, «Моє» та сам API категоризації підтверджені попереднім marking-r2; поточний FAIL стосується маршруту користувача до віддаленої одиниці.

## Причина за кодом та заблоковані перевірки

Новий Forgejo fetch успішний для frontend і backend; dirty checkout не перемикали. [Ревізії, URL і endpoints](source-and-endpoints.md), [точні витяги коду](source-excerpts.md).

Frontend `5a59a6f9`: ServiceCategoriesPanel веде до `/equipment?serviceCategory=none`; EquipmentListPage надсилає `storageIds=selectedStorageIds` разом із serviceId. ServiceAssetsPage не передає onEdit у EquipmentDetailDialog, а кнопка загального редагування додатково залежить від equipment.update фізичної storage. Категорія форми в useEquipmentForm також визначається фізичною локацією. Окремого assign у цих assets немає; обидва callers serviceCategoryApi.assign — bulk і загальна форма.

Backend `ce3be478` для категоризації перевіряє equipment.update **на serviceId**, що узгоджується з попереднім API PASS. Фактичний UI-запит підтверджує проблему фізичного фільтра; fetched код не доводить точний SHA deployed ERP. Продуктовий код не змінювався.

**Заблоковані цим дефектом:** вибір remote у bulk UI, вибір і збереження категорії для неї, повторне UI-відкриття збереженої категорії, позитивний GET після UI save та наступна ізоляція B у цьому виконанні. Ці кроки не оголошуються PASS і не маскуються API-викликом. До блокування реально перевірені readback фізичних полів і незмінність own/control.

## Стан на момент UI-прогону до групування імпрувів

[36 активних кейсів за останніми фактичними виконаннями](combined-latest-results.md): **28 PASS / 8 FAIL / 0 SKIP**, **4 підтверджені розбіжності, тепер згруповані у два імпруви**:

1. Локаційний редактор обходить обмеження списання free/marked — API-010.
2. Не доставляються потрібні події сповіщень — API-009/015/016/018, UI-014. Залежні переходи, прочитання та інвалідація сповіщень залишаються заблокованими.
3. SUPERSEDED зберігає порожню причину замість «Прийнято службою <назва B>» — API-014.
4. **Новий:** UI-категоризація віддаленого позначеного майна недоступна — UI-016.

Перші три групи та їхні докази — у [попередньому звіті](../equipment-service-requests-marking-r1/report.md). Решта 35 кейсів цього разу не перезапускалася. Скасоване порівняння категорій не повертається до вимог/дефектів; новий дефект стосується призначення власної категорії служби. Попередні помилки helper та рольових передумов не зараховані до продуктового підсумку.

## Перевірка тестового коду та cleanup

[Framework — 193 PASS](framework-results.md), включно з RegressionSuiteCompletenessTest. UI-клас уже включений у equipment-service-requests, equipment, ui, regression; нового suite не створювали. [Хеші та відповідність compiled classes](tested-source-hashes.md). Новий кейс лишається runnable із FAIL очікуваної поведінки.

Cleanup та globalTeardown — **PASS**, configuration failures **0**. Категорію **3** видалено (204), повторний GET categories A=[]; service request/equipment cleanup мають errors=0. Власні receipts і майно прибрані, actor деактивований, моделі й 6 локацій/служб архівовані з readback. Retained retired history=[], незворотних переміщень немає. Сторонні дані не очищали; suite sweep=false. [Повний cleanup](remote-category-ui-r1-results.md).

## Обидва TCM

| Запис | Production | Stage |
|---|---|---|
| Оновлені вимоги, AC-10 та 36 кейсів | [REQ-EQU-SREQ](http://tcm.local/features/230) | [REQ-EQU-SREQ](http://localhost:18100/features/160) |
| remote-category-ui-r1: 1 продуктовий FAIL | [707](http://tcm.local/test-runs/707) | [379](http://localhost:18100/test-runs/379) |

Оновлення й readback **завершені в обох TCM**: визначення кейсів, UI-016 → AC-10 → REQ, автоматизація та всі **36 executionStatus** звірені з фактичними **28 PASS / 8 FAIL**. [Production readback](production-all-feature-results-verified.md), [stage readback](stage-all-feature-results-verified.md). Попередні прогони й UI-015 PASS збережено; API-002 лишається DEPRECATED. Зовнішніх issues не створювали.
