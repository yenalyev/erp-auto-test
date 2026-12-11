# CPMA-1264 — Видалення ресурсів із запиту на інвентаризацію

Перевірка 07.12.2026 на `dev`. UI `https://dev.cukerochka.sbs`, API `https://dev.cukerochka.sbs/server`. Контракт узято з опису користувача. Дві попередні Jira-сторі повернули `Login Required`, тому їхній вміст не використано. [CPMA-1160](http://10.10.10.10:8080/browse/CPMA-1160) · [CPMA-1166](http://10.10.10.10:8080/browse/CPMA-1166) · [Вимога й сценарії](../../../REQ-INV-REQUEST-RESOURCES.md)

Перевірку завершено. Три сценарії CPMA-1264 пройшли. Остаточний підсумок двох dev suite — **20 PASS, 1 FAIL, 0 SKIP**, без збоїв конфігурації. Єдиний FAIL стосується ручного розпізнавання причини в суміжній довідці. Framework — **191 PASS**, включно з `RegressionSuiteCompletenessTest`. [TestNG і Allure](execution.md)

## Покриття критеріїв

- **AC-01 — PASS.** `TC-INV-REMOVE-RES-UI-001` → `InventoryRequestHelpUiTest#requestFormHasNoResourceSelection`. Кнопка й редактор відсутні в порожній і заповненій формі. Скасування не змінило залишки, стан та історію. `TC-INV-HELP-UI-006` → `requestValidationAndPersistence` підтвердив фактичний POST з `storageId`, `reason` і `comment`, повторний GET і відображення одного запиту після перезавантаження. [Докази](execution.md)
- **AC-02 — PASS.** `TC-INV-REMOVE-RES-API-001` → `InventoryEventApiTest#legacyResourceActionsAreUnavailable`. Колишні PUT повернули 404 для редагування та 405 для застосування. Повторний GET підтвердив той самий процес і стан, залишки власної й контрольної локацій збережено. `TC-INV-COMMENTS-UI-010` підтвердив видалення дій і колонки з журналу. Суміжні перевірки пройшли звичайне відкриття, відхилення, проведення і скасування. [Докази](execution.md)
- **AC-03 — PASS для ідентифікованого прапорця.** `TC-INV-REMOVE-RES-API-002` → `InventoryRequestConfigApiTest#inventoryResourceSelectionFlagIsAbsent`. `GET /api/v1/app-config` повернув 200 без `canSubmitResources`. `TC-INV-REMOVE-RES-UI-001` підтвердив, що значення `devFlag:canSubmitResources=true` у браузері не повертає кнопку й редактор. Історія показує локальний прапорець. Окремого ключа app-config для цієї форми у доступних джерелах не знайдено, тому факт видалення такого ключа міграцією не підтверджений. [Докази](execution.md)

Перевірки охоплюють авторизованого адміністратора, локації цього прогону й окрему контрольну локацію. Окремі конкурентні виклики видалених дій не запускалися. Обидва маршрути недоступні, а перевірки послідовно підтвердили відсутність мутацій. Повний ERP suite не запускався. Зміну покрили suite форми й app-config, suite історії та `framework`.

Автотести. [Форма](../../../../src/test/java/com/erp/tests/ui/InventoryRequestHelpUiTest.java) · [Журнал](../../../../src/test/java/com/erp/tests/ui/InventoryEventUiTest.java) · [Колишні API-дії](../../../../src/test/java/com/erp/tests/functional/inventory/InventoryEventApiTest.java) · [App-config](../../../../src/test/java/com/erp/tests/functional/inventory/InventoryRequestConfigApiTest.java)

## Дефекти

### Суміжна довідка не розпізнає причину з коментаря

1. Відкрити «Залишки» → «Запросити інвентаризацію» для вибраної локації.
2. Ввести у коментар `  пЛаНоВиЙ пЕрЕрАхУнОк.  Зберегти цей текст.`

**Очікувано.** За `REQ-INV-HELP / AC-04` форму заповнює розпізнана причина й з’являється приклад. Введений текст зберігається.

**Фактично.** Поле «Причина» залишається порожнім, приклад відсутній, кнопка надсилання неактивна. Причину можна вибрати вручну. Відсутність автоматичного розпізнавання простежується у версії компонента перед зміною CPMA-1264. [Скриншот](evidence/TC-INV-HELP-UI-004-0.png)

## Ревізії Forgejo

- Backend. `git fetch forgejo` успішний. Робоча гілка `codex/planerka`, HEAD `6a68b563ff5365ac38b79e34ad2c56f1e898ae7b`. Прочитано отриману `forgejo/develop` `6bd33b7d90739a2f1daba9b93b6bea873a262bd3`. Локальний `develop` не має власних комітів і відстає на 389. Робоче дерево вже містило зміни, тому checkout не перемикався. Коміт `f3da14f5c86a6925040e4b9e8d4e200530c0db52` прибирає колишні маршрути. [Forgejo backend](https://forgejo.faita.army/CandyShop/candyshop-backend.git)
- Frontend. `git fetch forgejo` успішний. Робоча гілка `codex/planerka`, HEAD `06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9`. Прочитано отриману `forgejo/develop` `045caf7d768b8b10b85119d86b6288ff5cd38334`. Локальний `develop` не має власних комітів і відстає на 493. Робоче дерево вже містило зміни, тому checkout не перемикався. Коміт `ee0c69ee12571a2ae0a90fb0f3dc17a1149792e2` прибирає кнопку, редактор і дії з журналу. `dfc33655` додавав `devFlag:canSubmitResources` для форми інвентаризації. `3736cb09` додав `resource_change_requests` для окремої сторінки «Запити на ресурси». [Forgejo frontend](https://forgejo.faita.army/CandyShop/candyshop-frontend.git)

## Виправлення початкової перевірки

Перший прогін перевіряв `resource_change_requests`, прапорець окремої фічі. Його FAIL був помилкою тесту. Початкові дані збережено, кейс виправлено й запущено повторно.

## Cleanup

Хуки пройшли в обох запусках форми та в suite історії. Повторний GET підтвердив архівацію створених локацій. Окремим читанням підтверджено архівацію локації фреймворку й деактивацію 28 ресурсів та 3 користувачів suite історії. [Докази виконання](execution.md) · [Повторне читання](cleanup-readback.md)

## TCM

В обох TCM оновлено вимоги, критерії й кейси та перевірено їх повторним читанням. Два старі кейси застосування змін переведено в `DEPRECATED` зі збереженням історії. У початкових прогонах залишено примітку про помилковий прапорець. Виправлені прогони опубліковано окремо, збережені статуси звірено з TestNG і Allure.

- **Production.** [Вимога й кейси](http://tcm.local/features/213) · [Виправлений прогін CPMA-1264](http://tcm.local/test-runs/484) · [Історія інвентаризації](http://tcm.local/test-runs/483) · [Довідка](http://tcm.local/test-runs/485) · [Первинний прогін із приміткою](http://tcm.local/test-runs/481).
- **Stage.** [Вимога й кейси](http://localhost:18100/features/137) · [Виправлений прогін CPMA-1264](http://localhost:18100/test-runs/181) · [Історія інвентаризації](http://localhost:18100/test-runs/180) · [Довідка](http://localhost:18100/test-runs/182) · [Первинний прогін із приміткою](http://localhost:18100/test-runs/178).
