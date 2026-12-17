# «Записів» у «Видати/Отримати» — перевірка 2026-12-15

Середовище ERP: **dev**, frontend `https://dev.cukerochka.sbs`,
backend `https://dev.cukerochka.sbs/server`. Production ERP не використовувалося.

**Стан продукту у перевіреному scope: PASS — дефектів не виявлено.**
Фактичний dev-прогін: **6 PASS / 0 FAIL / 0 SKIP**, 3 унікальні TC;
configuration failures — 0, cleanup — PASS. Framework: **191 PASS / 0 FAIL / 0 SKIP**.
Усі 3 AC виконані в ресурсному журналі в межах описаного нижче покриття.
**Статус роботи агента: завершено** — автотести, перевірки framework,
докази, cleanup і синхронізація обох TCM завершені. Стан продукту оцінений
лише в зазначеному scope; повна ERP-регресія не запускалася.

## Контракт і план

Джерело: запит користувача та приклад екрана. [Вимоги](../../../REQ-REL-RECORD-COUNT.md).
Кількість означає кількість відфільтрованих переміщень за датою відправки,
а не кількість ресурсних рядків або їхню суму. Статуси відповідають поточному списку.

| AC | TC / метод | План / результат |
|---|---|---|
| AC-01 | TC-REL-COUNT-UI-001 / countsMovementsAcrossTabs | PASS ×4: Видано/Отримано=26, В дорозі=2, Втрачено=1; 1920/375 px; три позиції не множать N. [Приклад](evidence-r3/TC-REL-COUNT-UI-001-sent.png) |
| AC-02 | TC-REL-COUNT-UI-002 / filtersUpdateCountAndEmptySelectionShowsZero | PASS: сьогодні 26, позавчора 1, повернені 1, завершені 25; категорія AND виріб=0; відновлення 26. [Порожня вибірка](evidence-r3/TC-REL-COUNT-UI-002-empty.png) |
| AC-03 | TC-REL-COUNT-UI-003 / countCoversAllPagesAndSurvivesReload | PASS: 26 записів, UI сторінки 25+1, size=100, API size=1 з totalElements=26, reload=26. [Друга сторінка](evidence-r3/TC-REL-COUNT-UI-003-second-page.png) |

Регресія: вкладки зі списками переміщень, підсумки «Всього», реальні UI-фільтри,
незмінність трьох ресурсів на source/destination/control та GET історії до cleanup.
Нова модель прав не запитувалась; ADMIN перевіряє власні ізольовані дані.
Повна рольова матриця, непорожній журнал обладнання, Excel та обробка мережевих помилок
не входять у цей цільовий прогін. Розширені перевірки прав не слід вважати виконаними.
Race condition: новий лічильник читає `page.totalElements` і не змінює спільного стану;
нової операції з інваріантом залишків/резервів немає.

## Реалізація та джерела

- [Автотести](../../../../src/test/java/com/erp/tests/ui/RelocationRecordCountUiTest.java),
  [Page Object](../../../../src/main/java/com/erp/pages/RelocationRecordCountPage.java),
  [suite](../../../../src/test/resources/suites/relocation-record-count.xml).
- Наявна RelocationFiltersFixture доповнена окремим методом prepareRecordCount:
  усі батьківські й дочірні локації створюються динамічно, без конфігураційних ID.
  Стара prepare() зберігає попередній flow.
- Клас додано у regression, ui та relocations suites.
- [Forgejo revisions](source-revisions.md): fetch успішний для backend/frontend;
  checkout не перемикали через сторонні зміни. Читали виключно отриманий `forgejo/develop`.
  Backend `874ef25b1c9163257a930993ecf9f32ff581ad02`, frontend
  `edca5f01d3c5f39cca6722cb7b4ddf1ddb938681`.
  Frontend `RelocationTotals.tsx` / `useRelocationCount.ts` отримують N із
  відповіді списку. Наявність коду не доводить розгортання на dev.

## Перевірки

Початкові збірки не виконували тести через сторонні помилки компіляції:
DefectAttachmentFixture (`long cannot be dereferenced`, на наступній збірці вже відсутня),
дві class-level анотації Allure Description та виклик неіснуючого Playwright Response.json().
Дві анотації перетворено на коментарі зі збереженням тексту; JSON читається через JsonPath.
Продуктовий код не змінювався. Ці допоміжні виправлення не є перевіркою фічі вкладень.

[Фактичні TestNG/Allure результати та докази](relocation-count-dev-20261215-r3-results.md),
[TestNG XML](relocation-count-dev-20261215-r3-testng-results.xml),
[framework, зокрема RegressionSuiteCompletenessTest](framework-results.md).
Окремо збережено 18 Allure-скріншотів; головні кроки також у `evidence-r3/`.
На другій сторінці є лише один рядок, але «Записів: 26» та «Всього: 260 шт».

Runner: підтримуваний `relocation-record-count` suite, `env=dev`,
`use.database=false`, `ssh.enabled=false`, `suite.artifact.sweep=false`, Chrome;
вбудовані TCM/Sheets listeners вимкнені, фактичні результати синхронізовано окремо.
Прогін `relocation-count-dev-20261215-r3`, 14:02–14:08 Europe/Kyiv.
Build directory `target/relocation-count-dev-20261215-r2` повторно використано після
помилки компіляції: до r3 у ньому не було TestNG-виконання. Історичні прогони не перезаписувалися.

### Cleanup та ізоляція

До cleanup повторні GET підтвердили незмінність історії трьох станів та всіх 9
пар location/resource на source/destination/control. Cleanup завершився PASS:
stock прибрано, три власні ресурси деактивовані, дві категорії видалені;
шість локацій **16685–16690** архівовані, повторні GET перевірили `active=false`.
Сторонні дані не прибиралися; suite sweep вимкнено.
Залишилася незмінна внутрішня історія 31 переміщення **32972–33002** на архівних
локаціях — API не дозволяє видалення FINISHED/RETURNED. Це очікуваний retained history,
перелік ID збережений у результатах Allure, а не невиконаний cleanup.

## TCM

Вимоги, 3 AC та 3 автоматизовані кейси записані й повторно прочитані:

- [Production REQ 224](http://tcm.local/features/224),
  [TC-001](http://tcm.local/test-cases/2792),
  [TC-002](http://tcm.local/test-cases/2793),
  [TC-003](http://tcm.local/test-cases/2794), [readback](tcm-production-definitions.md).
- [Stage REQ 155](http://localhost:18100/features/155),
  [TC-001](http://localhost:18100/test-cases/1733),
  [TC-002](http://localhost:18100/test-cases/1734),
  [TC-003](http://localhost:18100/test-cases/1735), [readback](tcm-stage-definitions.md).

Конектори мали застарілі endpoint `tcm.lab` / `localhost:8100`;
використано AI API на погоджених `tcm.local` і `localhost:18100`.
Першу спробу синхронізації відхилив auto-review; повтор дозволено після наведення
явного погодження повного циклу з наданої користувачем навички та процедури TCM.
Фактичні результати перевірені перед імпортом: 6 виконань агреговано у 3 TC PASS.

- [Production прогін 605](http://tcm.local/test-runs/605),
  [readback результатів і кейсів](relocation-count-dev-20261215-r3-tcm-production-run.json).
- [Stage прогін 283](http://localhost:18100/test-runs/283),
  [readback результатів і кейсів](relocation-count-dev-20261215-r3-tcm-stage-run.json).

В обох TCM: environment=dev, matched=3, unmatched=[], усі 3 TC PASS;
збережені результати й executionStatus кейсів перевірені повторними GET.
Історичні прогони не змінювалися; remoteRunId `relocation-count-dev-20261215-r3`
дозволяє повторну синхронізацію цього самого виконання без дубля.
