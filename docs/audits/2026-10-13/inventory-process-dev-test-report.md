# Перевірка збереження інформації про інвентаризацію на dev

Дата: 13.10.2026. Вимога та кейси: [INVENTORY_PROCESS_TEST_PLAN.md](../../INVENTORY_PROCESS_TEST_PLAN.md).

> Історичний звіт порівняння з початковою вимогою. Після рішення описувати фактичну поведінку актуальний контракт і тест кейси наведено в [INVENTORY_PROCESS_TEST_PLAN.md](../../INVENTORY_PROCESS_TEST_PLAN.md), а успішні повторні прогони — в [новому звіті](inventory-process-as-built-dev-rerun.md). Наведені нижче падіння більше не є очікуваннями поточних автотестів.

## Реалізація

- `tk/InventoryFacade.requestInventory` створює `REQUESTED` із коментарем, `openInventory` переводить його в `OPEN`, `rejectInventory` зберігає пояснення, а подія завершення переводить процес у `CLOSED`.
- У `requestInventory` немає перевірки непорожньої причини. `OpenInventoryRequest.comment` також не має validation-анотації. Це узгоджується з результатом dev API нижче.
- `InventoryFacade.compileDiff` обчислює `beforeAmount` і `afterAmount`, але `InventoryDiff` зберігає тільки `resourceId`, `resourceName` та `diffAmount`. Повний результат «було / змінилося / стало» відновити з історії неможливо.
- У `tk-ui` для відхиленого запиту показано звичайну кнопку «Запросити інвентаризацію» та жовту підказку з поясненням. Одноразової червоної кнопки й popup немає.
- Для відкритого процесу кнопка на «Залишках» має напис «Інвентаризація» і `variant="outline"`; вимога задає зелену «Провести інвентаризацію».
- Сторінка адміністратора має вкладки «Запити / Відкриті / Закриті»; остання запитує разом `CLOSED` і `REJECTED`. Результат показано inline як delta через `DiffList`, без кнопки й popup. Діалог погодження має `commentRequired={false}`.

## Зміни в автотестах

- Додано `TC-INV-PROC-008` для обов'язкової причини запиту від адміністратора.
- Додано `TC-INV-PROC-UI-005` для сайдбару, вкладок і полів запиту та `TC-INV-PROC-UI-006` для історії проведення і popup результату.
- Розширено UI-кейси відхилення: пояснення у popup та повернення кнопки до звичайного стану; відкриття: перевірка напису кнопки.
- API-тести проведення тепер створюють окремого користувача з роллю керівника локації. Це усуває залежність від прав заздалегідь налаштованого `OWNER_1`, який у першому прогоні отримав `403` при `PUT /storages/{id}/inventory`.

## Запуск

Команда API-набору (PowerShell):

```powershell
mvn -o test '-Denv=dev' '-Dsuite=inventory-process' '-Dsuite.artifact.sweep=false' '-Dgoogle.sheets.enabled=false' '-Dtcm.enabled=false'
```

Перший прогін: **17 tests, 11 passed, 6 failed, 0 skipped**. `TC-INV-PROC-005` і новий `TC-INV-PROC-008` отримали `200` замість очікуваного `400` для whitespace-only причини. Чотири інші тести проведення зупинилися на `403` через права тестового `OWNER_1`; вони не доводять дефект збереження результату.

Після виправлення фікстури один повторний запуск скомпілював код, але dev тимчасово перестав віддавати сторінку авторизації: Playwright тричі чекав `#username` по 60 секунд. Контрольний `HEAD /server/api/v1/users/me` о 14:52 за Києвом повернув `503 Service Unavailable`. Після відновлення dev виконано повний повторний API-прогін: **17 tests, 14 passed, 3 failed, 0 skipped**. Три падіння відповідають вимогам:

1. `TC-INV-PROC-005`: причина лише з пробілів від owner прийнята (`200` замість `400`).
2. `TC-INV-PROC-008`: причина лише з пробілів від admin прийнята (`200` замість `400`).
3. `TC-INV-PROC-007`: історія містить `diffAmount: 3.0`, але не містить `beforeAmount` і `afterAmount`.

Проведення owner, одноразовість, стан `CLOSED`, admin-проведення та інші API-сценарії набору пройшли.

Команда адресних UI-кейсів:

```powershell
mvn -o test '-Denv=dev' '-Dtest=InventoryUiTest#ownerRequestsInventoryWithReasonUi+adminApprovesInventoryRequestUi+adminInventoryRequestPageShowsRequiredDetailsUi+adminCompletedInventoryHistoryShowsResultUi+ownerSeesRejectedInventoryRequestUi+ownerConductButtonActiveUi' '-Dsuite.artifact.sweep=false' '-Dgoogle.sheets.enabled=false' '-Dtcm.enabled=false'
```

Перший UI-прогін: **6 tests, 1 passed, 5 failed**. Два нові тести зупинилися на тестовому припущенні про `storage.name` у POST-відповіді (на dev воно `null`); один на передчасній перевірці ще не завантаженого рядка. Тести скориговано: назву локації читаємо окремим GET, рядок очікуємо явно.

Повторний прогін трьох скоригованих кейсів: **3 tests, 1 passed, 2 failed**. Погодження admin пройшло. Фактичні розбіжності UI:

1. `TC-INV-PROC-UI-005`: запит містить дату, локацію, автора та причину, але вкладки мають назви «Запити / Відкриті / Закриті» і кнопка погодження — «Відкрити» замість «Дозволити».
2. `TC-INV-PROC-UI-006`: завершений запис видно в історії з автором, причиною, локацією та датами, але в клітинці результату немає кнопки, що відкриває popup. UI показує delta inline.
3. `TC-INV-PROC-UI-003`: після відхилення червоної кнопки немає; тому сценарій одноразового popup не може продовжитися.
4. `TC-WMS-003-005`: owner може відкрити форму проведення, але кнопка називається «Інвентаризація» замість «Провести інвентаризацію».

`TC-INV-PROC-UI-001` (запит із причиною) і `TC-INV-PROC-UI-002` (погодження admin) пройшли. Локальна `mvn -o -q '-DskipTests' test-compile` пройшла успішно. SUT `tk` і `tk-ui` не змінювалися.
