# Рев’ю покриття табів історії: права й локації

27.10.2026, Europe/Kyiv. **Початкове покриття було неповним. Додано 12 тестів; усього 20: 19 PASS, 1 FAIL, 0 SKIP. Framework — 112 PASS.**

Єдиний FAIL — підтверджене розкриття ресурсної історії дочірніх локацій користувачу з LOCATION-доступом лише до батька. Очікування ізоляції збережено в активному тесті.

## Що було пропущено та що додано

Початкові 8 тестів використовували ADMIN і перевіряли вміст, перемикання табів, пошук, період, порожні стани та клавіатуру. Доступ без адміністративного обходу й зміна workspace в них не перевірялися.

Розширено [вимогу](../../REQ-OPER-HIST-TABS.md) до 9 AC; усі 20 документованих кейсів мають автоматизацію. Новий клас — `OperationHistoryTabsAccessUiTest`:

- `009` — ресурсний читач A: обладнання приховане, equipment API=403; ресурсна A=200, стороння C і змішаний A+C=403 — PASS.
- `010` — equipment.read без права історії: API обладнання працює лише у scope A, маршрут історії=403; після надання inventory.history.read таб обладнання доступний — PASS.
- `011` — прямий /history з одним location.read: сторінка 403, обидва захищені API=403, дані не розкриваються — PASS.
- `012` — ADMIN у ресурсах A→B→«Всі локації»→A: storageIds, payload, рядки й картки відповідають workspace — PASS.
- `013` — такі самі живі переходи в обладнанні: parentStorageId, payload, рядки й картки без старих даних — PASS.
- `014` — керівник A+B: обидва таби, всі локації та повернення A; C відсутня в selector, UI й дозволених payload — PASS.
- `015` — ресурси A+B, обладнання лише A: після переходу на B старе обладнання A зникає; у всіх локаціях scopes двох історій не змішуються — PASS.
- `016` — вибір B, перемикання табів і reload зберігають workspace B та його дані — PASS.
- `017` — відкликання equipment.read блокує API тієї самої сесії, reload прибирає обладнання та зберігає ресурси — PASS.
- `018` — явні ALL-права читання без ADMIN дають очікуваний доступ A/B/C — PASS.
- `019` — SUBTREE на P охоплює A/B та виключає C в обох табах і API — PASS.
- `020` — LOCATION на P має виключати неавторизовані дочірні A/B — **FAIL**.

Права видавалися реальними Access API, підтверджувалися effective permissions. Перемикання виконувалися справжнім sidebar selector; ініціалізація localStorage не перезаписувала подальші перемикання чи reload. Відповіді UI/API не підмінялися.

## Дефект доступу — TC-HIST-TABS-UI-020

У прогоні: P=`5270`, A=`5271`, B=`5272`, стороння C=`5273`. Ізольований користувач `88eb7c90-687c-4a60-b83d-1d98a3cbbaaf` мав прямі LOCATION-гранти лише на P.

1. На A/B/C підтверджено `inventory.history.read=false` та `equipment.read=false`.
2. Запит `/api/v1/statistics/resource-operation-history?storageIds=5270&from=2026-10-27&to=2026-10-28` повернув 200 з двома ресурсними операціями дочірніх A/B.
3. Розкрито назви ресурсів, по 3 одиниці кожного, коментарі та підсумок 6. Дані відображено в картці «Отримано» й таблиці.
4. Прямий ресурсний запит A повернув 403. Історія обладнання P та примусовий запит A не розкрили дочірніх одиниць.

Очікування: LOCATION означає «лише ця локація»; запит батька не повинен обходити заборону читання дітей. SUBTREE є окремою перевіреною позитивною конфігурацією.

Докази:

- [Гранти, effective permissions і розкриті рядки](history-tabs-access-location-boundary-evidence.json).
- [Ресурсна відповідь P з чужими дочірніми операціями](history-tabs-access-dev-20261027-verified-evidence/location-parent-resource-response.json).
- [Відмова прямого ресурсу A](history-tabs-access-dev-20261027-verified-evidence/location-child-resource-denied.json).
- [Порожня відповідь обладнання P](history-tabs-access-dev-20261027-verified-evidence/location-parent-equipment-response.json).
- [Фактичні URL запитів із parent scope](history-tabs-access-dev-20261027-verified-evidence/location-parent-network.txt).

![LOCATION лише на батька: дочірні A/B у картці й таблиці](history-tabs-access-dev-20261027-verified-evidence/79d10406-5ba6-4d90-ae78-06cab0feed57-attachment.png)

Ймовірне пояснення в локальному backend: `StatisticsController.search` перевіряє права на передані storageIds, а `ResourceOperationHistoryFacade.search` розширює їх через `getAllChildren` перед вибіркою. Це висновок із локального коду; дефект розгорнутого dev підтверджений незалежними API/UI-доказами вище. Код продукту не змінювався.

Кейс має CRITICAL priority/severity та відмітку відомого дефекту. FAIL збережено до виправлення авторизації в продукті.

## Уточнений контракт доступу

`inventory.history.read` відкриває маршрут `/history`; `equipment.read` контролює обладнання додатково. Сам equipment.read дозволяє відповідний API, але сторінка без права історії показує 403. Це підтверджено джерелом route guard і прогоном `010`, який перевіряє стан до й після надання права.

Для користувача з equipment.read на A та без нього на B запит equipment history із parentStorageId=B повертає 200 з порожнім набором. Без equipment.read взагалі повертається 403. Тести перевіряють обидва контракти та відсутність витоку.

## Прогін і очищення

ERP dev, Chrome headless, 27.10.2026 **12:40:21–12:46:25 за Києвом**. Maven завершився з кодом 1 через реальний FAIL `020`; усі 20 тестів виконано, пропусків і помилок lifecycle немає.

```powershell
./scripts/run_operation_history_tabs_dev.ps1 -RunId history-tabs-access-dev-20261027-verified
```

- [Результати та індекс 59 скріншотів](history-tabs-access-dev-results.json).
- [TestNG XML, 19 PASS / 1 FAIL](history-tabs-access-dev-20261027-verified-testng.xml).
- [Framework XML, 112 PASS](history-tabs-access-framework-testng.xml).

Обидва класи включено в `operation-history-tabs`, `ui` та `regression`; перевірка реєстрації пройшла. Cleanup початкових 8 сценаріїв і нового класу — PASS. Створені користувачі деактивовані з readback enabled=false, їхні активні гранти відкликані. Власні отримання видалені, нульові складські рядки прибрані, ресурси й локації деактивовані з readback. Наведені runtime IDs після прогону очищені; для повторення використовується fixture.

Попередня спроба мала 14 PASS / 3 помилки тестових очікувань: порожній parentStorageId у режимі all та очікування завантаженої сторінки замість 403 для двох профілів. Після уточнення контракту виконано наведений повний прогін; його єдиний FAIL є продуктовим дефектом.

## TCM

Документація, 9 AC, 20 ACTIVE автоматизованих кейсів та фактичні результати синхронізовані й прочитані повторно.

- [Prod, feature 183](http://tcm.lab/projects/1?feature=183): прогін **177**, environment=`dev`, COMPLETED, 19 PASS / 1 FAIL. [Перевірка синхронізації](history-tabs-access-tcm-prod-sync.json), [readback прогону](history-tabs-access-tcm-prod-run.json).
- [Stage, feature 178](http://localhost:18100/projects/1?feature=178): прогін **238**, environment=`dev`, COMPLETED, 19 PASS / 1 FAIL. [Перевірка синхронізації](history-tabs-access-tcm-stage-sync.json), [readback прогону](history-tabs-access-tcm-stage-run.json).

В обох імпортах matched=20, unmatched=0, outOfScope=0. Статус дефектного кейсу — FAIL.
