# Джерела, середовище та виконання

Дата: 2026-12-14, Europe/Kyiv. ERP frontend `https://dev.cukerochka.sbs`, backend `https://dev.cukerochka.sbs/server`.
Фактичні URL перевірено у конфігурації та логах запусків. Production ERP не тестувався.

| Репозиторій | Forgejo URL | Робоча гілка / HEAD | Отриманий develop / прочитана ревізія | Результат |
|---|---|---|---|---|
| backend, ../tk | https://forgejo.faita.army/CandyShop/candyshop-backend.git | codex/planerka / 6a68b563ff5365ac38b79e34ad2c56f1e898ae7b | 159b7b399bac56ff9400b529eb45cb045773899f | fetch forgejo успішний; dirty tree, checkout/merge не виконувалися; git show/grep отриманого ref |
| frontend, ../tk-ui | https://forgejo.faita.army/CandyShop/candyshop-frontend.git | codex/planerka / 06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9 | 11e2edf7922acb71588711bdeddfbd49c17bc069 | fetch forgejo успішний; dirty tree, checkout/merge не виконувалися; git show/grep отриманого ref |

Перед fetch перевірено branch, status і remotes; точні Forgejo URLs на remote `forgejo`, GitLab origin не використовувався. Початкова sandbox-відмова запису FETCH_HEAD усунена дозволеним fetch із мережевим доступом. `develop...forgejo/develop`: backend 0/451, frontend 0/557. Робочі дерева не змінювалися. Деплойований SHA ERP не встановлено; наявність функції доведена API/UI виконанням.

Обидва останні коміти Forgejo — CPMA-1298. Прочитано ResourceController, ResourceRequest/Response, ResponsibleUnit, ResourceMapper, ResourceRepository/Specifications, міграцію V263, ResourceProposal/Diff/ChangeRequestMapper, ExportDbFacade#createSheetResources; frontend ResourceForm/useResourceForm, ResourcesListPage, constants, resourceList, resourceChangeRequests та snapshotFields/SnapshotFieldValue.

## Знайдені зміни

- Ресурси: `responsibleUnit`, NONE за замовчуванням, nullable запит сумісний із legacy PUT; NONE/SZU у реалізації. Міграція додає NOT NULL DEFAULT NONE.
- Форма ADMIN: select, повний payload при save; каталог: колонка на широкому екрані, фільтр, URL-параметр unit, обидва шляхи пошуку JPA/native.
- Заявки на зміну: base/current/proposed/applied snapshot, diff та застосування служби.
- Excel ресурсів: одинадцята колонка «Відповідальна служба»; NONE порожньо, SZU = СЗУ.
- У коді цієї зміни не знайдено окремих нових колонок/фільтрів служби для залишків, переміщень, виробництва чи планів. Для них перевірено сумісність даних та обчислень, а не вигадану вимогу показувати службу скрізь.

## Команди

Компіляція: `mvn -o -q test-compile -DskipTests` — PASS.

Основний підтримуваний suite: `mvn -o -q test -Denv=dev -Dsuite=resource-responsible-unit -Dtcm.enabled=false -Dgoogle.sheets.enabled=false -Dsuite.artifact.sweep=false` із окремими каталогами Allure/Surefire для r1 та r2.

Суміжні перевірки після завершеної компіляції:

- `mvn -o -q surefire:test -Denv=dev -Dsuite=resource-invoice-names ...` — 8 PASS.
- `mvn -o -q surefire:test -Denv=dev -Dtest=ResourceExcelExportUiTest#resourcesDownloadHasIdAsFirstColumn ...` — 1 PASS; це одноразова перевірка реального UI download, результати імпортовано окремо.
- `mvn -o -q surefire:test -Denv=dev -Dsuite=framework ...` — 191 PASS, включно з RegressionSuiteCompletenessTest.

Google Sheets вимкнено. Перед запуском перевірені runner, BaseTest, fixtures та cleanup. Suite orphan sweep вимкнено; прибиралися лише власні ID. TCM listener вимкнено, фактичні результати імпортовано окремим скриптом із readback та стабільним remoteRunId.

Початковий запуск суміжного suite не виконав тестів через запуск одночасно з перекомпіляцією: тимчасово відсутній class у target/test-classes. Після завершення компіляції suite запущено успішно. Цей старт не вважається ERP-прогоном і для нього не вигадано TCM результатів.

Початковий r1: 12 PASS / 2 FAIL / 0 SKIP. UI FAIL був помилкою arrange (порожній обов’язковий Постачальник); виправлено власну fixture. Другий FAIL — продуктова цілісність Excel. r2 окремий, історію r1 збережено. API-008/009 не були в завантаженому bytecode r1; вони реально виконані у r2.
