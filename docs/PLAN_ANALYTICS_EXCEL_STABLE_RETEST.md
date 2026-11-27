# Повтор Excel-перевірок на стабільній вибірці

Ретест `TC-PLAN-ANL-XLSX-API-001`, `002`, `003` для ERP dev, 27.10.2026. Історичні результати не змінюються; кожне виконання отримує новий remoteRunId.

Повний каталог не звужується до штучного списку ресурсів. Для `API-003` запит export залишається без resourceIds/categoryIds; для `API-001` залишаються page=1/size=1 в export; для `API-002` повторюються всі дев’ять варіантів, включно з попередньо невдалими трьома місяцями.

Режим `-Dplan.analytics.export.requireStableDataset=true`:

- Читає повну початкову вибірку двічі з інтервалом п’ять секунд.
- Порівнює IDs, метадані, усі сім показників кожного рядка, підсумки за одиницею та повний набір категорій.
- Безпосередньо перед кожним експортом отримує актуальну повну вибірку, після експорту читає її повторно й перевіряє незмінність.
- Після підтвердження стабільності порівнює всі рядки й числові комірки XLSX з початковою вибіркою. Перевірки вмісту не послаблюються; зміна джерела не перетворюється на PASS.
- Зберігає обидва snapshots і справжній XLSX у Allure. Розмір сторінки rows — 2000, щоб скоротити часовий проміжок між читаннями; усі фактичні сторінки все одно читаються.

Дані ERP лише читаються. Немає блокування чужих запусків, запису до SUT або cleanup даних.

```powershell
mvn test -Denv=dev "-Dtest=PlanAnalyticsExcelExportApiTest#workbookIncludesAllPagesAndTotalsByUnit+exportMatchesFilteredRows+exportWithoutSelectionContainsWholeCatalog" -Dplan.analytics.export.requireStableDataset=true -Duse.database=false -Dssh.enabled=false -Dsuite.artifact.sweep=false -Dtcm.enabled=false -Dgoogle.sheets.enabled=false -Dframework.browser.channel=chrome
```

Запуск через `-Dtest` не використовує suite listeners публікації; фактичні результати синхронізуються окремо через чинний reporter. Клас уже входить у `functional`, `regression` і `plan-analytics-usage-split`. Після зміни тестового коду виконується `framework`.

## Фактичний ретест 27.10.2026

Три кейси підтверджені як PASS на ERP dev: 11 різних сценаріїв із незмінними повними вибірками до/після експорту. Перша спроба: 10 PASS / 1 FAIL через додавання двох ресурсів; окремий повтор API-003: 1 PASS. Framework: 112 PASS. Історію збережено. Production TCM: прогони 195 та 198; local TCM: 255 та 259. Деталі й справжні XLSX — у [звіті ретесту](audits/2026-10-27/plan-analytics-excel-stable-dev-20261027-report.md).
