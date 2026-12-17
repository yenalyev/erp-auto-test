# Ретест: збереження Назва DESC після масового редагування майна

Run: `equipment-bulk-sort-20261214-01`. Дата: 14.12.2026, Europe/Kyiv.
Джерело очікувань: опис дефекту користувача та REQ-EQU-BULK-EDIT / AC-04.
Середовище ERP: dev, UI `https://dev.cukerochka.sbs`, API `https://dev.cukerochka.sbs/server`.
Доступ до UI підтверджено HTTP 200 до запуску. Production ERP не тестується.

## Контракт і scope

Після вибору двох позицій (2+1 одиниці) з різними джерелами, пошуку й
реального кліку «Назва DESC» збереження VOLUNTEER має залишати
`sort=name,DESC,ignorecase` у кожному reload, зберігати пошук/область локації
та видимий порядок назв DESC. Очікуються PUT 200 / updated=3, toast,
очищений вибір, зміна лише provider вибраних одиниць і незмінний контроль.

Розширено наявний `TC-EQU-BULK-UI-003`; новий дубль кейса не створюється.
Він уже включений у equipment-bulk-edit, equipment, ui та regression.
Суміжна регресія — весь підтримуваний equipment-bulk-edit (4 API + 5 UI).
Framework suite перевіряє тестову інфраструктуру та RegressionSuiteCompletenessTest.
Повна ERP-регресія не потрібна для локальної зміни одного UI-сценарію.

Сортування саме по собі змінює тільки GET та клієнтський стан. Для суміжного
масового редагування існує ризик конкурентного запису provider, тому suite
включає API-004: barrier, HTTP overlap, однакові й конфліктні джерела,
єдине фінальне джерело та незмінний контроль. HTTP overlap не доводить
перекриття транзакцій БД.

## Актуальність SUT

Fetch обох точних Forgejo remotes успішний. Checkout не оновлено: обидва
мають сторонні зміни на `codex/planerka`; автоматичний stash/reset не виконувалися.
Контракт читався через `git show forgejo/develop` / `git grep forgejo/develop`.
Локальні develop не мають власних комітів поза відповідним Forgejo develop:
backend `0 / 456`, frontend `0 / 564` (left/right count).

| SUT | Forgejo URL | Гілка і HEAD робочого дерева | Отриманий і прочитаний develop SHA |
| --- | --- | --- | --- |
| Backend | https://forgejo.faita.army/CandyShop/candyshop-backend.git | codex/planerka, `6a68b563ff5365ac38b79e34ad2c56f1e898ae7b` | `5606ab57170b2f1f6801de487ccf340aeaccf20e` |
| Frontend | https://forgejo.faita.army/CandyShop/candyshop-frontend.git | codex/planerka, `06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9` | `68eaf08ecae8827ea2b027bc9c1aca872c16f390` |

UI: EquipmentListPage → ServerTable (`persistSorting`, `defaultSorting`);
BulkEditDialog → `PUT /equipment/provider`, body `{ids,provider}`;
backend EquipmentController → EquipmentFacade.updateProvider (transactional).
У прочитаному develop вже є збереження persisted sorting при зміні deps.
Це не доводить, що код розгорнутий на dev: висновок визначається UI-прогоном.

## AC → TC → метод → результат і доказ

Усі наведені перевірки фактично виконані. Джерело статусів —
[TestNG/Allure summary](execution-summary.md); це покриття конкретних
сценаріїв, а не доказ усіх можливих комбінацій фільтрів, ролей і даних.

| AC | TC | Метод | Результат |
| --- | --- | --- | --- |
| AC-04: DESC, фільтри, save, toast, selection, GET та контроль | TC-EQU-BULK-UI-003 | EquipmentBulkEditUiTest.mixedProvidersSaveAndPreserveFiltersAndSort | PASS; [докази](evidence/index.md), [query](evidence/queries.md), [рядки](evidence/rows.md) |
| AC-04: точні зміни, повтор і один ID, контроль двох локацій | TC-EQU-BULK-API-001 | EquipmentBulkEditApiTest.changesOnlyProviderForEverySelectedUnit | PASS; execution-summary.md |
| AC-01, AC-02: лічильник, список, scroll, reopen | TC-EQU-BULK-UI-001 | groupedCountCollapsedListScrollAndReopen | PASS; execution-summary.md |
| AC-03: prefill, dirty, cancel | TC-EQU-BULK-UI-002 | commonProviderPrefillAndDirtyState | PASS; execution-summary.md |
| AC-05: payload та атомарна відмова | TC-EQU-BULK-API-002 | invalidRequestChangesNoUnits | PASS; execution-summary.md |
| AC-01, AC-05: scoped права | TC-EQU-BULK-API-003 | scopedPermissionsRejectEntireMixedSelection | PASS; execution-summary.md |
| AC-05: UI error / retry | TC-EQU-BULK-UI-004 | rejectedSaveKeepsDialogSelectionAndSupportsRetry | PASS; execution-summary.md |
| AC-01: прихована дія для читача | TC-EQU-BULK-UI-005 | readerCannotSeeBulkEditAction | PASS; execution-summary.md |
| AC-06: конкурентність | TC-EQU-BULK-API-004 | concurrentBatchesPreserveAtomicProvider | PASS; [HTTP intervals](evidence/concurrency.md), execution-summary.md |

## Фактичний результат ретесту

Дефект **не відтворюється на dev 14.12.2026**. Після збереження запит
залишається ідентичним початковому:

```text
page=0&size=100&name=eqqty-faf6d11d-mixed&states=IN_STOCK&states=ISSUED&states=ASSIGNED&states=IN_REPAIR&states=IN_MODIFICATION&storageIds=16387&nonSeries=false&sort=name,DESC,ignorecase
```

Реальний PUT: `{"ids":[3592,3593,3594],"provider":"VOLUNTEER"}`,
відповідь HTTP 200, `{"updated":3}`. Toast видимий, вибір очищено,
пошук збережений, mixed-b залишається перед mixed-a ×2. Повторними GET
підтверджено новий provider усіх трьох одиниць, незмінність інших
бізнес-полів і контрольного запису. Продуктовий код агент не змінював.

![Назва DESC перед збереженням](evidence/before-save.png)

![Після збереження: DESC, пошук, toast та очищений вибір](evidence/after-save.png)

## Прогони та cleanup

Підтримуваний runner: `mvn test -Denv=dev -Dsuite=equipment-bulk-edit -Dtcm.enabled=false`.
Автоматичну публікацію відключено для явної синхронізації з перевіреними
endpoint, окремими run IDs та збереження історії. Тестові дані — ADMIN,
динамічні власні root/target/control/supplier, UUID marker; scoped актори
прив'язані до створених локацій. Cleanup завжди виконується fixtures і
повторними GET перевіряє одиниці, моделі, категорії, акторів та локації.
Фактичний cleanup підтверджено: **9/9 cleanup PASS**, усі дев'ять
`Equipment quantity cleanup` мають `errors=0`; **48/48 configuration
entries PASS**, configuration failures немає. Докази з точними маркерами,
локаціями та видаленими ID: [cleanup](evidence/cleanup.md).

Підтримуваний feature suite: **9 PASS / 0 FAIL / 0 SKIP**, ігнорованих
тестів немає; 4 API та 5 UI. Тривалість Maven 5 хв 46 с,
завершено 17:58:23 Europe/Kyiv.

Завершальний framework після змін: **191 PASS / 0 FAIL / 0 SKIP**,
`RegressionSuiteCompletenessTest.allRunnableErpTestsAreRegisteredInRegressionSuite`
PASS. [Framework summary](framework-summary.md). Первинний framework
також мав 191 PASS. Оригінальні native build logs, TestNG XML і Allure
results збережені в `target/equipment-bulk-sort-20261214-01/`;
ключові докази основного сценарію додатково архівовані тут у Markdown/PNG.

## TCM

Погоджені адреси: production `http://tcm.local`, stage `http://localhost:18100`, project 1.
MCP налаштовані на інші адреси (`http://tcm.lab`, `http://localhost:8100`),
тому використовується AI API погоджених endpoint з відповідними токенами.
Production доступний поза мережевою пісочницею. Оновлено існуючі
[вимогу / 6 AC](http://tcm.local/features/221) та 9 кейсів, зокрема
[TC-EQU-BULK-UI-003](http://tcm.local/test-cases/2761). REQ/AC/TC ID і
automation links збережені; нові дублікати кейсів не створено.
[Перевірка визначень](production-definitions.md).

Створено окремий [прогін 588](http://tcm.local/test-runs/588), ERP `dev`,
remoteRunId `equipment-bulk-sort-20261214-01`: matched=9, unmatched=0,
outOfScope=0, **9 PASS**. Історичні FAIL-прогони 11.12 не переписано.
[Import та readback](production-equipment-bulk-sort-20261214-01-results.md),
[остаточна звірка вимоги, AC-04, кейса і прогону](production-final-readback.md).

Stage `http://localhost:18100` двічі відхилив з'єднання: **WinError 10061**.
Визначення та новий прогін у stage не синхронізовані. Докази:
[визначення](stage-definitions-error.md), [результати](stage-sync-error.md).
[Фактичний payload для повторної публікації](results-payload.md) збережено;
для продовження потрібен доступ до stage на погодженій адресі, після чого
слід виконати definitions sync, import того самого remoteRunId та readback.
Повторний ERP-прогін для цього не потрібен. Токени й cookies не включені
до звіту або архівованих доказів.

## Статус

**Стан продукту:** заявлений дефект не відтворюється на dev; усі дев'ять
виконаних сценаріїв PASS, нових дефектів не виявлено.

**Покриття:** AC-04 перевірено за початковими кроками дефекту; суміжні
AC-01–06 мають фактичні PASS наведених сценаріїв. Не перевірялися всі
інші поля/напрямки сортування, міжсторінковий порядок, повна матриця
ролей та всі комбінації фільтрів — поза scope цього ретесту.

**Робота агента: частково виконано.** Реалізація тесту, dev-перевірки,
framework, докази, cleanup та production TCM завершені. Єдина незавершена
частина — синхронізація stage TCM через недоступність endpoint.
