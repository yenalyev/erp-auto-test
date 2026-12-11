# Порядок вкладок статистики виробництва

## Перевірка на dev

**Виконано.** У «Аналітика → Виробництво → Статистика» вкладка «За виробами» відображається першою у групі представлень і для «Виготовлення», і для «Розбору». Playwright перевірив розгорнуту версію ERP на `https://dev.cukerochka.sbs` під динамічним керівником локації. Результат **3 PASS, 0 FAIL, 0 SKIP**, без збоїв конфігурації TestNG. У цьому прогоні дефектів не виявлено.

- `REQ-ANL-PRODUCTION / AC-05` → `TC-ANL-UI-009` → `statisticsProductionTypeTabsFilterAndExportExcel` → **PASS**. Перевірено першу позицію для обох типів, перемикання п’яти представлень і трьох типів, рядок матеріалу у витратах несерійного виробництва та наявність цього матеріалу у валідному XLSX. [Виготовлення](assembly-tab-order.png) · [Розбір](disassembly-tab-order.png)

Критерій охоплює позицію вкладки. Сценарій перевіряє навігацію і читання даних, тому конкурентна зміна спільного стану для цього критерію відсутня.

## Суміжна регресія

- `REQ-ANL-PRODUCTION / AC-04` → `TC-ANL-UI-007` → `statisticsShowsCorrectNonSeriesExpenseSum` → **PASS**. Дві операції дають сумарну витрату `14`. [Витрати](non-series-expenses.png)
- `REQ-ANL-PRODUCTION-EXCEL / AC-03` → `TC-ANL-UI-015` → `excelWorkbookKeepsAllSheetsWithUnchangedEffectiveFilters` → **PASS**. Після перемикання представлення Excel містить ті самі п’ять аркушів.

Обсяг регресії обмежено сценаріями перемикання представлень, витрат та експорту в цьому класі. [Фактичні результати TestNG і Allure](results.md)

## Перевірки автотестів

`framework` — **191 PASS, 0 FAIL, 0 SKIP**. `RegressionSuiteCompletenessTest.allRunnableErpTestsAreRegisteredInRegressionSuite` — **PASS**. Клас `ProductionAnalyticsUiTest` зареєстрований у `production.xml`, `ui.xml` і `regression.xml`. [Результати](results.md)

## Очищення даних

`cleanupProductionAnalyticsFixture`, `classTeardown` і `globalTeardown` завершилися зі статусом **PASS**. Контрольний API GET для створених локацій `15035`, `15036`, `15037`, `15038`, `15039` повернув `HTTP 200` та `active=false`. [Звірка архівації](results.md#очищення)

## Синхронізація TCM

- **Production TCM, проєкт 1.** Уточнено наявні вимогу, `AC-05` і `TC-ANL-UI-009`. Після публікації повторне читання підтвердило зв’язки й три результати `PASS` із `environment=dev`. [Вимога](http://tcm.local/features/124) · [Кейс](http://tcm.local/test-cases/1449) · [Статистика й витрати](http://tcm.local/test-runs/475) · [Excel](http://tcm.local/test-runs/476)
- **Stage TCM, проєкт 1.** Відсутні вимоги, критерії та три кейси цього прогону відновлено під їхніми наявними бізнес-ID. Повторне читання підтвердило зв’язки, автоматизацію та три результати `PASS` із `environment=dev`. [Вимога](http://localhost:18100/features/134) · [Кейс](http://localhost:18100/test-cases/1493) · [Статистика й витрати](http://localhost:18100/test-runs/172) · [Excel](http://localhost:18100/test-runs/173)

## Ревізії Forgejo

- Backend `tk` · [Forgejo](https://forgejo.faita.army/CandyShop/candyshop-backend.git). Робоча гілка `codex/planerka`, HEAD `6a68b563ff5365ac38b79e34ad2c56f1e898ae7b`. `git fetch forgejo` успішний. Отримано й прочитано `forgejo/develop` `f3da14f5c86a6925040e4b9e8d4e200530c0db52`. Локальна `develop` мала 0 власних комітів і відставала на 356. Через наявні робочі зміни джерелом читання був отриманий ref.
- Frontend `tk-ui` · [Forgejo](https://forgejo.faita.army/CandyShop/candyshop-frontend.git). Робоча гілка `codex/planerka`, HEAD `06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9`. `git fetch forgejo` успішний. Отримано й прочитано `forgejo/develop` `ee0c69ee12571a2ae0a90fb0f3dc17a1149792e2`. Локальна `develop` мала 0 власних комітів і відставала на 461. Через наявні робочі зміни джерелом читання був отриманий ref. `ProductionBreakdownPanel` рендерить «За виробами» першою в групі для серійних типів операцій.
