# REQ-EQU-NAME — Перейменувати «Обладнання» на «Майно»

Джерело: прямий запит користувача від 07.12.2026. Середовище перевірки: dev,
https://dev.cukerochka.sbs, backend https://dev.cukerochka.sbs/server.

## Область і очікування

Користувацька назва модуля обліку `/equipment` — «Майно». Відповідні форми,
діалоги, довідники, підказки та історія використовують цю назву у відповідних
відмінках. Технічні маршрути, API, ID і дані зберігаються.

Виробниче обладнання `/planning/equipment` є іншою сутністю; його назва
залишається поза цим scope. Назви введених користувачами записів та історичні
коментарі не підлягають автоматичній заміні. Підказка класифікації зберігає
зміст REQ-EQU-HINT, замінюючи термін відповідно до нового запиту.

## Критерії приймання та трасування

- AC-01: бічне меню та вкладка списку — «Майно», дія — «Додати майно»;
  UI-перехід відкриває `/equipment`. TC-EQU-NAME-UI-001 →
  `EquipmentTerminologyUiTest.sidebarAndListUsePropertyNameAndKeepRoute`.
- AC-02: форма — «Нове майно», дія — «Додати ще одне майно»; повна
  класифікаційна підказка вживає «майно». Додавання позиції працює,
  скасування повертає до списку без збереження. TC-EQU-NAME-UI-002 →
  `createFormAdviceAndCancellationUsePropertyName`.
- AC-03: у групі «Майно» вкладка «Категорії майна» відкриває `/equipment-categories`,
  вкладка «Моделі майна» — `/equipment-models`. Наявність вкладки «Майно»
  у довідниках ресурсів не вимагається. Погоджено користувачем 08.12.2026.
  TC-EQU-NAME-UI-003 → `categoriesTabUsesPropertyName`;
  TC-EQU-NAME-UI-004 → `propertyGroupModelsTabKeepsModelRoute`.
- AC-04: історія операцій показує вкладку та назви майна без старого
  терміна, збережена одиниця доступна після переходу. TC-EQU-NAME-UI-005 →
  `operationHistoryUsesPropertyTabAndPreservesData`.
- AC-05: діалоги мають назви «Закріпити майно», «Передати майно»,
  «Повернути майно». Їх відкриття та скасування не змінюють основні та
  контрольну одиниці. TC-EQU-NAME-UI-006 →
  `assignmentSendAndReturnDialogsUsePropertyNameWithoutSaving`.
- AC-06: експорт історії з UI зберігає власне отримання і використовує
  системний заголовок «Майно» у вмісті XLSX. TC-EQU-NAME-UI-007 →
  `historyExportUsesPropertyColumnAndPreservesOwnRecord`.
- AC-07: каталог прав обліку майна використовує «Майно» у модулі й
  новий термін у назвах/описах прав, зберігаючи технічні ключі `equipment.*`
  та `equipment-category.*`. TC-EQU-NAME-API-001 →
  `EquipmentTerminologyApiTest.accessCatalogUsesPropertyNameForEquipmentPermissions`.

Кожен UI-сценарій додатково перевіряє відсутність бізнес-записів від UI й
повторний GET трьох власних одиниць. Дані та всі локації створюються
`EquipmentCommentFixture` через ADMIN, прибираються її cleanup із GET-перевіркою.
Зміна назв не має інваріанта спільного стану; race condition перевірка не потрібна.

## Запуск

Підтримуваний suite: `mvn test -Denv=dev -Dsuite=equipment-terminology`.
Клас також включений до `equipment`, `ui` та `regression`.
Перевірка framework: `mvn test -Dsuite=framework`.

Заплановано: усі 8 TC (7 UI + 1 API). Фактичні результати й обмеження зберігаються у
`docs/audits/2026-12-07/equipment-rename-dev-20261207-01.md`.

## Ретест 08.12.2026

Повторний запит користувача стосується AC-06 (колонка «Майно» в реальному
UI-експорті історії) та AC-07 (модуль «Майно», назва права
`equipment.read` — «Переглядати майно», відсутність старого терміна).
Технічні ключі прав мають залишитися доступними й унікальними.
Заплановано повторити підтримуваний `equipment-terminology` suite:
8 TC фічі та 8 суміжних TC підказки; framework і перевірку повноти regression.
Попередні результати зберігаються як історія. Новий звіт:
`docs/audits/2026-12-08/equipment-rename-retest-20261208-01.md`.

Фактично на dev: AC-06 та AC-07 — PASS; suite 15 PASS / 1 FAIL / 0 SKIP,
framework 191 PASS. FAIL TC-EQU-NAME-UI-004: на `/resources` немає передбаченої
AC-03 вкладки «Майно»; реалізація переносить моделі до групи «Майно».
Це історичний результат до погодження нової навігації. Cleanup підтверджено.

## Погодження навігації 08.12.2026

Користувач прийняв поточне розміщення моделей як вимогу: бічне меню
«Майно» → вкладка «Моделі майна» → `/equipment-models`.
AC-03 і TC-EQU-NAME-UI-004 оновлені зі збереженням стабільних ID.
Попередній FAIL залишається в історії прогону 538/239 і більше не є
відкритим дефектом щодо поточного контракту. Нове виконання:
`docs/audits/2026-12-08/equipment-rename-approved-navigation-20261208-02.md`.

Новий прогін за погодженим контрактом: **16 PASS / 0 FAIL / 0 SKIP**
(8 TC фічі та 8 TC підказки), configuration failures 0;
framework **191 PASS**, включно з RegressionSuiteCompletenessTest.
AC-01…AC-07 — PASS у визначеному scope. Cleanup підтверджено.
