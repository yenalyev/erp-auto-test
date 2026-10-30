# Несерійне виробництво — ретест description=null

Дата: 30.10.2026, Europe/Kyiv. Run ID: `nsp-null-description-dev-20261030`.
ERP: `https://dev.cukerochka.sbs`; API: `https://dev.cukerochka.sbs/server`.
Роль: ADMIN. Preflight API `/api/v1/users/me` без авторизації повернув HTTP 401.
Вимога: [REQ-NSP-EXCEL](../../REQ-NSP-EXCEL.md), AC-10.

## Контракт і план до запуску

Валідний POST `/api/v1/non-series-production` з `description=null` має повернути
HTTP 200, зберегти запис без опису; Excel цього запису має порожню комірку «Опис».
Поточний UI-контракт додає `productKind=STOCK` до `newProduct` (назва, одиниця,
категорія), `amount=1`, `workerQty=2`, поточні start/end, власний storageId,
`resourceUsageList=[]`. UI зазвичай передає рядок; API-сценарій навмисно передає null.
Допускається нормалізація null у порожній рядок; literal null у GET не вимагається.

- AC-10 → TC-NSP-XLSX-API-011 → `createsNullDescriptionAndExportsBlank`: заплановано
  POST HTTP 200, повторний GET, порожній опис у XLSX, точний приріст готового виробу
  на 1, незмінні попередні записи, сировина й контрольна локація.
- AC-10 → TC-NSP-XLSX-API-010 → `exportsDescriptionsIncludingEmptyValues`: заплановано
  порожній рядок, Unicode, спецсимволи, переноси рядка, кілька матеріалів.
- AC-01–09 → TC-NSP-XLSX-API-001–009: заплановано суміжну регресію експорту,
  фільтрів, пагінації, кількостей та незмінності даних після GET.
- AC-01–10 → TC-NSP-XLSX-UI-001–005: заплановано реальні UI download, XLSX,
  скріншоти, фільтри й ізоляцію локацій. UI не є доказом передачі null у POST.

Нові правила доступу, інші ролі, режими NONE/EQUIPMENT та повна ERP-регресія поза
scope цього дефекту ADMIN/STOCK. Конкурентний сценарій не потрібен для нормалізації
опису: кожен запит створює унікальний newProduct, спільна сировина не споживається,
не змінюються алгоритми залишків, резервування чи генерації номерів. Точну зміну
залишку й ізоляцію перевірено послідовним сценарієм; це не висновок про весь stock-flow.

## Код SUT і свіжість

`git fetch origin` успішний в обох репозиторіях. Checkout не оновлювався через
наявні зміни; stash/reset/перемикання гілки не виконувалися. Обидві локальні develop
мають 0 власних / 25 відсутніх remote-комітів. Файли контракту додатково прочитані
через `git show origin/develop`, без зміни продуктового коду.

- `tk`: гілка `codex/planerka`, HEAD `6a68b563ff5365ac38b79e34ad2c56f1e898ae7b`;
  remote/read SHA `be3b3d90160961af1e0475e67a0fc6757c868ae5`; dirty: 67 записів status.
- `tk-ui`: гілка `codex/planerka`, HEAD `06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9`;
  remote/read SHA `9c387d742ba5964ddad3d56daee7d62f26965ebd`; dirty: 57 записів status.

У remote mapper уже є `@Mapping(target="description", defaultValue="")` для create
та merge. Останній коміт цього файлу — `7f03136b27218521bb8b9c2ef6ccf585aaeedf38`,
`CPMA-1087 Несерійне виробництво — HTTP 500 при створенні запису з description=null`.
Це доказ реалізації виправлення, а не його розгортання. Поточний результат dev
визначається виключно прогоном нижче. Свіжість dirty checkout не підтверджена.

## Зміни тестів і запуск

Повторно використано стабільний `TC-NSP-XLSX-API-011`, без дублювання кейса.
Фікстура експорту передає актуальний `productKind=STOCK` і вимагає HTTP 200;
null-тест перевіряє siblings та контрольну локацію. Класи вже включені до
`regression.xml`, `non-series-production` та підтримуваного `non-series-excel-export`.

Java 21, Maven offline, suite `non-series-excel-export`, env=dev,
`framework.browser.channel=chrome`. DB/SSH, глобальний orphan sweep та автоматична
публікація вимкнені; tracked cleanup активний. Логи/Allure:
`target/nsp-null-description-dev-20261030/`. Після змін запускається `framework`,
включно з `RegressionSuiteCompletenessTest`.

## TCM

Під час початкової спроби спробовано прочитати production REQ-NSP-EXCEL і API-011 через
`tcm-ai-prod`: обидва виклики повернули `fetch failed`. Окремий preflight поза
sandbox підтвердив: `tcm.lab` не резолвиться; local `localhost:18100` відхиляє
з'єднання IPv4/IPv6. MCP `tcm-ai` налаштовано на 8100 й для local не використано.
Тоді не вдалося прочитати актуальний каталог; записів без попереднього читання не змінено.

Користувач підтвердив незмінність адрес. Повторна перевірка 30.10.2026 підтвердила
доступність production та local TCM (local доступний через IPv4, початкова IPv6-спроба
не відповідала). Об'єкти прочитано до змін; потім оновлено документацію REQ-NSP-EXCEL,
уточнення AC-10 про HTTP 200 на null та чотири кроки/API-прив'язку чинного
TC-NSP-XLSX-API-011. Бізнес-очікування відокремлено від історичного дефекту.
REQ/AC/TC не дублювалися; стабільні business і DB ID збережені.

Оновлені записи, підтверджені повторним GET:
[prod вимога](http://tcm.lab/features/154/detail),
[local вимога](http://localhost:18100/features/154/detail),
[prod API-011](http://tcm.lab/test-cases/by-test-id/TC-NSP-XLSX-API-011),
[local API-011](http://localhost:18100/test-cases/by-test-id/TC-NSP-XLSX-API-011).

Результати імпортовано з незмінним `remoteRunId=nsp-null-description-dev-20261030`;
нових ERP-запусків для синхронізації не виконували. Для кожного TCM створено один
прогін цього виконання, **COMPLETED, dev, 16 PASS / 0 FAIL / 0 SKIP**,
matched=16, unmatched=[], outOfScope=[].

- Production: [run 322](http://tcm.lab/test-runs/322), feature DB ID=154,
  AC-10 DB ID=954, API-011 DB ID=2337, поточний executionStatus=PASS.
  Production читання, зміни й імпорт виконані через `tcm-ai-prod`.
- Local: [run 383](http://localhost:18100/test-runs/383), feature DB ID=154,
  AC-10 DB ID=914, API-011 DB ID=2246, поточний executionStatus=PASS.
  Каталог оновлено через AI API 18100; імпорт після HTTP 405 AI endpoint виконано
  через підтримуваний `/api/autotest/runs` з локальним autotest token без його виводу.
- Повторними GET звірено однакову документацію, AC-10, усі змінені поля й чотири
  кроки кейса, automation=true, API automation ID, прив'язку до правильного AC,
  статус кейса та всі 16 результатів. Інші дев'ять AC збережені без зміни тексту й ID.
- Історичний [prod null FAIL run 290](http://tcm.lab/test-runs/290) і
  [local null FAIL run 348](http://localhost:18100/test-runs/348) прочитано повторно:
  API-011 залишається FAIL саме в історичних прогонах.
- Докази read-before/read-after та збережених прогонів:
  [production](non-series-null-description-prod-sync.json),
  [local](non-series-null-description-local-sync.json),
  [local import](nsp-null-description-dev-20261030-local-tcm.json).

## Фактичний результат

Бізнес-методи завершені: **16 PASS / 0 FAIL / 0 SKIP** (11 API + 5 UI).
Null-регресія тепер PASS: створено запис 1331, продукт 6818, локація 6945;
POST і повторний GET повернули HTTP 200, `description=""`, `amount=1`, `workerQty=2`.
Приріст готового виробу +1; решта залишків і попередніх записів обох локацій незмінні.
В Excel C1=`Опис`, C2 порожня, B2 містить назву саме цього виробу.

[Sanitized HTTP та перевірка OOXML](non-series-null-description-http-evidence.md),
[файл null-сценарію](non-series-null-description.xlsx).
Збережено 37 завантажених XLSX і 14 UI-скріншотів у Allure.

Framework виконано через `mvn -o surefire:test -Dsuite=framework` в окремому build
`target/nsp-null-description-framework-20261030` на копії саме щойно скомпільованих
classes/test-classes. **145 PASS / 0 FAIL / 0 SKIP**, configuration failures=0;
`RegressionSuiteCompletenessTest.allRunnableErpTestsAreRegisteredInRegressionSuite=PASS`.
[Фактичний TestNG framework](non-series-null-description-framework-testng.xml).

Фінальний suite завершено з Maven exit=0: **16 PASS / 0 FAIL / 0 SKIP**,
ignored=0, configuration failures=0. Усі конфігураційні методи, включно з обома
`cleanupExportData` та suite teardown, PASS. Тривалість TestNG — 383.7 с.

## Трасованість після виконання

Усі наведені ID мають префікс `TC-NSP-XLSX-`. API-методи містяться в
[NonSeriesExcelExportApiTest](../../../src/test/java/com/erp/tests/functional/non_series_production/NonSeriesExcelExportApiTest.java),
UI — у [NonSeriesExcelExportUiTest](../../../src/test/java/com/erp/tests/ui/NonSeriesExcelExportUiTest.java).
Фактичні статуси й час кожного методу — у [TestNG XML](nsp-null-description-dev-20261030-testng.xml)
та [індексі результатів і доказів](nsp-null-description-dev-20261030-results.json).

- AC-01 → API-001/002/004/005, UI-001 → PASS: вибірка, назва, матеріал, включні дати.
- AC-02 → API-005, UI-002 → PASS: AND фільтрів та всі матеріали знайденого виробу.
- AC-03 → API-006, UI-002 → PASS: зміна й очищення умов у наступних файлах.
- AC-04 → API-006, UI-003 → PASS: порожня вибірка, XLSX лише із заголовками.
- AC-05 → API-007, UI-004 → PASS: export усіх сторінок, зокрема з другої UI-сторінки.
- AC-06 → API-001/003, UI-001/005 → PASS: заголовки, типи, поля, матеріали й виріб без сировини.
- AC-07 → API-007, UI-004 → PASS: межі локацій, записи й залишки незмінні після export.
- AC-08 → API-008, UI-005 → PASS: кількості на одиницю, включно з дробовими.
- AC-09 → API-009, UI-005 → PASS: розраховані кількості, кілька матеріалів, без сировини.
- AC-10 → API-010 `exportsDescriptionsIncludingEmptyValues`, API-011
  `createsNullDescriptionAndExportsBlank`, UI-005 `downloadsQuantityAndDescriptionColumns`
  → PASS: текст/Unicode/спецсимволи/newline/порожній рядок/null на create, повторний GET,
  реальний XLSX з порожньою коміркою. API-011 також перевіряє точний stock delta та siblings.

## Докази, cleanup і стан роботи

- [Фінальний TestNG](nsp-null-description-dev-20261030-testng.xml),
  [37 XLSX + 14 скріншотів та статуси](nsp-null-description-dev-20261030-results.json).
- [HTTP null-сценарію](non-series-null-description-http-evidence.md),
  [його XLSX](non-series-null-description.xlsx),
  [framework TestNG](non-series-null-description-framework-testng.xml).
- [Підтвердження cleanup](non-series-null-description-cleanup.md): власні виробництва
  та отримання видалені, складські рядки прибрані, продукти й сировина архівовані
  з повторним GET; active=false всіх 8 локацій: 6943–6950. Configuration failures=0.
- [Фактичний TCM import](nsp-null-description-dev-20261030-tcm-import.json):
  remoteRunId, environment=dev, 16 фактичних PASS; опубліковано та перевірено
  в production run 322 та local run 383. Feature DB ID підтверджено актуальним GET.

Історичний FAIL від 29.10.2026 збережено без змін. Нових продуктових дефектів у scope
не виявлено; описаний HTTP 500 на dev не відтворюється. Продуктовий код не змінювався.

Статус перевірки продукту: погоджений null-сценарій і суміжна API/UI-регресія PASS;
AC-10 підтверджений, разом із повторно виконаними AC-01–09. Повна ERP-регресія та
виключені вище ролі/режими не перевірялися.

Статус роботи агента: **завершено** — тести, докази, cleanup, оновлення REQ/AC/TC
та публікація фактичного прогону в обидва TCM завершені. Збережені дані перевірено
повторним читанням; початкове блокування доступу усунуто. Погоджений scope виконано.

## Перевірка окремого коміту description=null

На запит користувача null-сценарій та мінімальні залежності відібрано окремо від
попередніх незакомічених змін Excel. До snapshot входять API-011, STOCK/newProduct
моделі, збережений productResource, актуальна response schema, ізольована підготовка
та cleanup і перевірка опису XLSX. Інші нові Excel-кейси, зміни статусних фільтрів,
кількостей і UI залишено поза цим комітом.

Snapshot зібрано з HEAD та лише відібраних файлів у тимчасовому каталозі `target/`;
робочі файли не підмінялися. `mvn -o test -Dsuite=framework` —
**85 PASS / 0 FAIL / 0 SKIP**, configuration failures=0, включно з
`RegressionSuiteCompletenessTest`:
[TestNG ізольованого snapshot](non-series-null-description-commit-framework-testng.xml).
Це окрема перевірка складу коміту; наведені вище 16 dev PASS і 145 framework PASS
залишаються результатами повного робочого набору під час початкового ретесту.
