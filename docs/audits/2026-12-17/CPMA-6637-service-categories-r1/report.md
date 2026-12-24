# CPMA-6637: Категорії служби для позначеного майна

<!-- APPROVED FOREIGN CATEGORY READ -->
> **Рішення користувача 18.12.2026:** API-читання категорій чужої служби керівником іншої служби/локації з 200 не є багом. Попередній висновок щодо витоку відкликано; історичні результати нижче збережені за старим контрактом. [Актуальний список — 3 проблеми](../CPMA-6637-remaining-head-r1/confirmed-problems.md), [погоджена вимога](../../../REQ-EQU-SCAT.md).


<!-- REMAINING HEAD RETEST SUMMARY -->
> **Актуальний список після ретесту штатної ролі:** підтверджено 4 групи проблем (API чужого довідника, вітрина, Excel, перехід за кількістю). 8 перевірок: 2 PASS / 6 FAIL, cleanup 8/8. Пункт про створення категорії керівником відкликано. [Оновлений підсумок і докази](../CPMA-6637-remaining-head-r1/report.md). Нижче збережена історія первинного аудиту.


<!-- SERVICE HEAD RETEST CORRECTION -->
> **Уточнення після рольового ретесту:** пункт №2 не підтвердився для штатної ролі «Керівник локації (служби)»: API та UI — 2 PASS. Попередній 403 був для іншого актора без цієї ролі. Висновок щодо керівника служби відкликано; історичні результати нижче збережені. [Ретест, рольові докази й TCM](../CPMA-6637-service-head-r1/report.md). Інші чотири групи дефектів цим ретестом не перевірялися.


## Фактичний підсумок

Роботу агента завершено з виявленими дефектами. Продукт **не пройшов приймання**: останні результати 24 кейсів CPMA-6637 — **17 PASS / 7 FAIL / 0 SKIP**. Суміжна регресія — **3 PASS**. П’ять груп дефектів наведені нижче. Підсумок AC: **9 PASS / 6 FAIL**; окремі гілки фільтрації не виконані через відсутні елементи UI, це не повне підтвердження фічі.

Остаточний framework: **193 PASS / 0 FAIL / 0 SKIP**, включно з `RegressionSuiteCompletenessTest`. Загалом було 32 ERP-виконання (21 PASS, 11 FAIL) з початковими спробами та окремими повторними перевірками; ці історичні результати збережені, не замінені на зелені. У всіх ERP-прогонах **0 configuration failures** та **32/32 PASS cleanup hooks**, без SKIP. Підготовка/очищення — лише власні динамічні сутності; повторні GET підтвердили порожні довідники, видалені отримання/майно, архівовані моделі, деактивованих акторів та локації. Фізичні бізнес-поля й незалежні контрольні сутності звірялися у сценаріях.

## Фактичні прогони

| Виконання | PASS / FAIL / SKIP | Доказ |
|---|---|---|
| `cpma-6637-dev-r1` | 9 / 11 / 0 | [cpma-6637-dev-r1-actual-results.md](cpma-6637-dev-r1-actual-results.md) |
| `cpma-6637-supplement-r1` | 6 / 0 / 0 | [cpma-6637-supplement-r1-actual-results.md](cpma-6637-supplement-r1-actual-results.md) |
| `cpma-6637-bulk-r2` | 3 / 0 / 0 | [cpma-6637-bulk-r2-actual-results.md](cpma-6637-bulk-r2-actual-results.md) |
| `cpma-6637-confirm-r2` | 1 / 0 / 0 | [cpma-6637-confirm-r2-actual-results.md](cpma-6637-confirm-r2-actual-results.md) |
| `cpma-6637-bulk-r3` | 1 / 0 / 0 | [cpma-6637-bulk-r3-actual-results.md](cpma-6637-bulk-r3-actual-results.md) |
| `cpma-6637-service-ownership-r1` | 1 / 0 / 0 | [cpma-6637-service-ownership-r1-actual-results.md](cpma-6637-service-ownership-r1-actual-results.md) |
| `cpma-6637-framework-r4` | 193 / 0 / 0 | [cpma-6637-framework-r4-actual-results.md](cpma-6637-framework-r4-actual-results.md) |

Початковий `dev-r1` містив три UI bulk-сценарії з майном поза фізичною локацією служби. Вони не дійшли до редактора через відсутність рядків у звичайному `/equipment` workspace служби. `bulk-r2` перевірив ті самі бізнес-дії на майні, фізично розташованому у службі: 3 PASS. Це не доводить, що remote-flow виправлено; невдалий count drilldown та початкові спроби збережені як докази обмеження. У `UI-004` початковий FAIL був помилкою тесту: шукали `dialog`, тоді як підтвердження є `alertdialog`. Виправлено селектор, `confirm-r2` — PASS; це не дефект продукту.

Додатковий `supplement-r1` перевірив inline порожню/дубльовану назву з кирилицею, UI-ізоляцію служби Б, race призначення категорії зі зняттям позначки та три суміжні регресійні сценарії. Усі 6 PASS. Клієнтські інтервали конкурентних запитів перекриваються; перекриття транзакцій БД не доведено. Одиничний barrier-сценарій зняття позначки є спостереженням цього прогону, а не доказом відсутності всіх можливих перегонів.

Початковий remote `UI-006` стартував о 17:01:13, на 11 секунд пізніше за PASS фізичного bulk у `bulk-r2`. TCM правильно зберігав пізніший FAIL як поточний статус цього TC. `bulk-r3` — окремий фінальний запуск поточного сценарію після завершення обох попередніх виконань; PASS опублікований з його фактичним часом, без ручної зміни timestamp чи стирання remote FAIL.

Після явного уточнення користувача додано `API-010`, прогін `service-ownership-r1`: **PASS**. Співробітник А з equipment.read/update лише на А та без equipment.update фізичної локації призначив свою категорію позначеному А майну. Категорія Б відхилена; дія співробітника Б зі своєю категорією пропустила майно А без змін. Зняття лише категорії зберегло позначку А, глобальну категорію й контрольне майно Б. Це підтверджує уточнену бізнес-дію від імені служби, а не лише від ADMIN. Вимоги та TCM доповнені цим уточненням без зміни попередніх AC.

## AC → TC → результат і межі

TC у таблиці мають префікс `TC-EQU-SCAT-`; повні методи й останній прогін — у наступній таблиці.

| AC | TC | Фактичний висновок / доказ / невиконане |
|---|---|---|
| AC-01 | API-001, API-007, UI-001 | **FAIL** доступу будь-якого співробітника: API-007 → 403; ADMIN create/list/search/0 → PASS. Створення/перейменування/видалення звичайним співробітником далі не перевірені після відмови create. |
| AC-02 | API-001, API-008, UI-002, UI-013 | **PASS**: create/rename дублі, blank create, точні UI помилки, cancel; конкурентна унікальність назв; inline кириличний дубль. |
| AC-03 | API-001 | **PASS** однакова назва A/B, повторні GET, незалежні довідники. |
| AC-04 | API-002, UI-003 | **FAIL** UI: GET показує нову назву, але рядок вітрини не містить бейджа категорії. |
| AC-05 | API-002, UI-004 | **PASS** confirm/cancel/delete; GET null, майно/позначка збережені. Скрін підтверджує N=1. |
| AC-06 | UI-005 | **PASS** empty delete без підтвердження, контрольний запис незмінний. |
| AC-07 | API-003, API-010, UI-006 | **PASS** API для віддаленого майна від ADMIN та співробітника своєї служби без update фізичної локації; чужа категорія відхилена, Б не змінює майно А. UI для фізичного майна служби: 2/3, warning до save, інвентарний номер пропущеного, GET. Remote UI bulk у початковому прогоні заблокований робочим списком. |
| AC-08 | UI-007 | **PASS** default keep при save provider зберігає дві різні категорії. |
| AC-09 | API-003, UI-007 | **PASS** явне clear, повторний GET позначених/контрольної одиниць. |
| AC-10 | UI-008, UI-013 | **PASS** inline create/autoselect/assign; blank/duplicate/cancel. UI на фізичному майні служби; remote bulk обмежений як AC-07. |
| AC-11 | UI-003, UI-009, UI-010 | **FAIL**: колонка/бейдж відсутні; drilldown веде на інший екран. Категорійний фільтр і його комбінації не виконані: UI-009 зупинився на відсутній колонці; скрін показує відсутність відповідного dropdown. Збіг count з результатом UI фільтра не перевірений. |
| AC-12 | API-004, API-009 | **PASS** sequential remove/remark не повертає категорію; конкурентний unmark/assign залишає service/category null. |
| AC-13 | API-005, API-006, UI-012, UI-014 | **FAIL** API privacy: location editor та B editor читають A (200). UI ізоляція — PASS. Запити mutation виконані; загальний negative assert зупинився на першому неочікуваному list=200, ізоляція даних підтверджена GET. |
| AC-14 | UI-009 | **FAIL** ADMIN не бачить категорійної колонки; скрін фіксує відсутність відповідного фільтра. Застосування фільтра не виконане. |
| AC-15 | UI-011 | **FAIL** реально завантажений XLSX не має колонки «Категорія служби». Перевірка значення конкретної одиниці заблокована відсутністю колонки. |

## Останній результат кожного автотесту

| TC | AC / метод | Результат / прогін | Production / stage TCM |
|---|---|---|---|
| TC-EQU-SCAT-API-001 | AC-03 / `namesAreRequiredUniqueWithinServiceAndIndependentAcrossServices` | **PASS** / `cpma-6637-dev-r1` | [production](http://tcm.local/test-cases/3031) / [stage](http://localhost:18100/test-cases/1966) |
| TC-EQU-SCAT-API-002 | AC-04 / `renameAndDeleteKeepMarkAndNeighboringEquipment` | **PASS** / `cpma-6637-dev-r1` | [production](http://tcm.local/test-cases/3033) / [stage](http://localhost:18100/test-cases/1968) |
| TC-EQU-SCAT-API-003 | AC-07 / `mixedAssignAndClearOnlyTouchMarkedUnits` | **PASS** / `cpma-6637-dev-r1` | [production](http://tcm.local/test-cases/3034) / [stage](http://localhost:18100/test-cases/1965) |
| TC-EQU-SCAT-API-004 | AC-12 / `unmarkAndRemarkNeverRestoreCategory` | **PASS** / `cpma-6637-dev-r1` | [production](http://tcm.local/test-cases/3032) / [stage](http://localhost:18100/test-cases/1967) |
| TC-EQU-SCAT-API-005 | AC-13 / `locationEditorCannotReadServiceCategoryDirectory` | **FAIL** / `cpma-6637-dev-r1` | [production](http://tcm.local/test-cases/3035) / [stage](http://localhost:18100/test-cases/1969) |
| TC-EQU-SCAT-API-006 | AC-13 / `foreignServiceCannotReadOrMutateCategory` | **FAIL** / `cpma-6637-dev-r1` | [production](http://tcm.local/test-cases/3036) / [stage](http://localhost:18100/test-cases/1970) |
| TC-EQU-SCAT-API-007 | AC-01 / `serviceEmployeeCanMaintainOwnCategoriesWithoutPhysicalUpdate` | **FAIL** / `cpma-6637-dev-r1` | [production](http://tcm.local/test-cases/3037) / [stage](http://localhost:18100/test-cases/1971) |
| TC-EQU-SCAT-API-008 | AC-02 / `concurrentUniqueNamesStayUniqueAndDistinctNamesPersist` | **PASS** / `cpma-6637-dev-r1` | [production](http://tcm.local/test-cases/3038) / [stage](http://localhost:18100/test-cases/1972) |
| TC-EQU-SCAT-API-009 | AC-12 / `concurrentUnmarkAndAssignmentCannotResurrectServiceOrCategory` | **PASS** / `cpma-6637-supplement-r1` | [production](http://tcm.local/test-cases/3058) / [stage](http://localhost:18100/test-cases/1992) |
| TC-EQU-SCAT-API-010 | AC-07 / `markingServiceAssignsOnlyOwnCategoryWithoutPhysicalLocationUpdate` | **PASS** / `cpma-6637-service-ownership-r1` | [production](http://tcm.local/test-cases/3061) / [stage](http://localhost:18100/test-cases/1997) |
| TC-EQU-SCAT-UI-001 | AC-01 / `createSearchAndZeroCount` | **PASS** / `cpma-6637-dev-r1` | [production](http://tcm.local/test-cases/3040) / [stage](http://localhost:18100/test-cases/1973) |
| TC-EQU-SCAT-UI-002 | AC-02 / `blankDuplicateRenameAndCancel` | **PASS** / `cpma-6637-dev-r1` | [production](http://tcm.local/test-cases/3039) / [stage](http://localhost:18100/test-cases/1976) |
| TC-EQU-SCAT-UI-003 | AC-04 / `renameAppearsOnServiceAsset` | **FAIL** / `cpma-6637-dev-r1` | [production](http://tcm.local/test-cases/3041) / [stage](http://localhost:18100/test-cases/1974) |
| TC-EQU-SCAT-UI-004 | AC-05 / `deleteUsedCategoryWithConfirmation` | **PASS** / `cpma-6637-confirm-r2` | [production](http://tcm.local/test-cases/3042) / [stage](http://localhost:18100/test-cases/1975) |
| TC-EQU-SCAT-UI-005 | AC-06 / `deleteEmptyCategoryWithoutConfirmation` | **PASS** / `cpma-6637-dev-r1` | [production](http://tcm.local/test-cases/3043) / [stage](http://localhost:18100/test-cases/1977) |
| TC-EQU-SCAT-UI-006 | AC-07 / `mixedBulkShowsWarningAndChangesOnlyTwo` | **PASS** / `cpma-6637-bulk-r3` | [production](http://tcm.local/test-cases/3044) / [stage](http://localhost:18100/test-cases/1978) |
| TC-EQU-SCAT-UI-007 | AC-08 / `keepDefaultAndExplicitClear` | **PASS** / `cpma-6637-bulk-r2` | [production](http://tcm.local/test-cases/3046) / [stage](http://localhost:18100/test-cases/1979) |
| TC-EQU-SCAT-UI-008 | AC-10 / `inlineCreateSelectsAndAssignsCategory` | **PASS** / `cpma-6637-bulk-r2` | [production](http://tcm.local/test-cases/3045) / [stage](http://localhost:18100/test-cases/1980) |
| TC-EQU-SCAT-UI-009 | AC-14 / `serviceAssetsColumnAndCombinedCategoryFilters` | **FAIL** / `cpma-6637-dev-r1` | [production](http://tcm.local/test-cases/3050) / [stage](http://localhost:18100/test-cases/1981) |
| TC-EQU-SCAT-UI-010 | AC-11 / `countLinkOpensServiceAssetsFilteredByCategory` | **FAIL** / `cpma-6637-dev-r1` | [production](http://tcm.local/test-cases/3047) / [stage](http://localhost:18100/test-cases/1983) |
| TC-EQU-SCAT-UI-011 | AC-15 / `downloadedExcelContainsServiceCategoryAndValue` | **FAIL** / `cpma-6637-dev-r1` | [production](http://tcm.local/test-cases/3048) / [stage](http://localhost:18100/test-cases/1982) |
| TC-EQU-SCAT-UI-012 | AC-13 / `locationEditorCannotSeePrivateServiceCategory` | **PASS** / `cpma-6637-dev-r1` | [production](http://tcm.local/test-cases/3049) / [stage](http://localhost:18100/test-cases/1984) |
| TC-EQU-SCAT-UI-013 | AC-10 / `inlineCategoryValidatesBlankDuplicateAndCancel` | **PASS** / `cpma-6637-supplement-r1` | [production](http://tcm.local/test-cases/3059) / [stage](http://localhost:18100/test-cases/1993) |
| TC-EQU-SCAT-UI-014 | AC-13 / `serviceBDirectoryShowsOnlyOwnCategories` | **PASS** / `cpma-6637-supplement-r1` | [production](http://tcm.local/test-cases/3060) / [stage](http://localhost:18100/test-cases/1994) |

Суміжна регресія `TC-EQU-SREQ-API-010/011/012` — 3 PASS: права списання, зняття позначки лише дозволеним актором і лічильники/фільтр фізичної локації. Це не перевірка категорійного фільтра. Первинні REQ/AC/TC зв’язки цих кейсів збережені.

## П’ять груп дефектів

1. **API розкриває довідник чужої служби** (AC-13, major). Кроки: A має категорію; створити location editor або B editor без прав на A; GET `/services/{A}/categories`. Expected: 403/404, назв немає. Actual: 200 з назвою/кількістю категорій A. Вплив: витік внутрішньої класифікації. Тести API-005/006; category-list readback та role prerequisites у Allure.
2. **Звичайний співробітник своєї служби не може створити категорію** (AC-01, major). Кроки: actor має equipment.read і service-request.decide на A, без equipment.update; POST `{name}` у A. Expected за CPMA-6637: 201, доступ будь-якому співробітнику. Actual: 403. Вплив: внутрішня класифікація залежить від права фізичного редагування обладнання. Тест API-007. Рольова передумова в тесті явна; прив’язка «співробітник служби» відтворена scoped читанням/роботою із запитами у службі.
3. **Вітрина не показує категорію служби** (AC-04/11/14, major). Кроки: позначити й категоризувати майно, перейменувати категорію, відкрити Майно служби як ADMIN. Expected: колонка після загальної категорії, актуальний бейдж і категорійний фільтр. Actual: категорія збережена в GET, але колонки/бейджа/відповідного фільтра на екрані немає. Вплив: користувач не бачить внутрішню розмітку й не може виконати категорійний пошук. Тести UI-003/009.
4. **Excel вітрини не містить категорію служби** (AC-15, major). Кроки: відкрити вітрину з категоризованим майном → Експорт в Excel → прочитати XLSX. Expected: заголовок «Категорія служби» та відповідне значення. Actual: такого заголовка немає серед 13 колонок. Вплив: розмітка відсутня у звіті. Тест UI-011; workbook і headers збережені.
5. **Кількість у довіднику веде не на Майно служби** (AC-11, major). Кроки: позначити віддалене майно, призначити категорію, натиснути count=1. Expected: `/equipment/service/assets` з відповідним фільтром і позначеною одиницею. Actual: `/equipment?serviceCategory={id}`, робочий список фізичного майна служби не показує віддалену одиницю. Вплив: drilldown та remote bulk категоризація недоступні. Тест UI-010; початкові UI-006/007/008 блокувалися відсутніми рядками. Попередній суміжний `TC-EQU-SREQ-UI-016` знайдений у TCM, його історія не змінювалась і сам тест у цьому виклику не запускався.

## Докази

- [TC-EQU-SCAT-UI-009 — actual service assets columns and filters](evidence/cpma-6637-dev-r1/7972ad9f-cb2d-4033-a7a6-4d48ad5918c5-attachment.png)
- [TC-EQU-SCAT-UI-003 — renamed service category in assets](evidence/cpma-6637-dev-r1/8640e788-7a10-455a-87ac-bdc4a54c0266-attachment.png)
- [TC-EQU-SCAT-UI-010 — count drilldown destination](evidence/cpma-6637-dev-r1/067f1a6d-e29b-43a3-9e32-e471789043b7-attachment.png)
- [CPMA-6637 downloaded Excel](evidence/cpma-6637-dev-r1/86d13cda-0748-4b33-b6b6-52e07f9ff272-attachment.xlsx)
- [Workbook headers](evidence/cpma-6637-dev-r1/52816192-f418-4025-bd82-f33ae59e1e44-attachment.txt)
- [TC-EQU-SCAT-UI-006 — mixed eligibility before save](evidence/cpma-6637-bulk-r2/b5abcddf-baa0-44ca-a300-d5f8885f0392-attachment.png)
- [TC-EQU-SCAT-UI-004 — used category confirmation](evidence/cpma-6637-confirm-r2/dfb2d2ec-8a4a-4614-8579-4b2232e6f663-attachment.png)
- [Foreign service cannot categorize marked A equipment](evidence/cpma-6637-service-ownership-r1/6a93a2a2-3332-4f7b-bb8b-7eb77c248e6e-attachment.json)

Повні статуси, конфігураційні результати, cleanup hooks і перелік скопійованих доказів — у `*-actual-results.md`. Авторизаційні логи не копіювалися. Компіляція виконувалась у незалежних каталогах target; чисті додаткові прогони використовували готові класи через surefire:test. Загальний regression ERP не запускався: тестовий scope обмежено фічею та трьома суміжними сценаріями.

## TCM — підтверджене збереження

- **production**: [REQ-EQU-SCAT](http://tcm.local/features/239) — документація, усі 15 AC та 24 automated ACTIVE кейси перевірені повторним GET.
  - [cpma-6637-dev-r1](http://tcm.local/test-runs/746)
  - [cpma-6637-supplement-r1](http://tcm.local/test-runs/747)
  - [cpma-6637-bulk-r2](http://tcm.local/test-runs/752)
  - [cpma-6637-confirm-r2](http://tcm.local/test-runs/755)
  - [cpma-6637-bulk-r3](http://tcm.local/test-runs/756)
  - [cpma-6637-service-ownership-r1](http://tcm.local/test-runs/757)
  - [cpma-6637-supplement-r1-regression](http://tcm.local/test-runs/751)
  - [Фінальний readback](production-final-sync-verified.md): 27 фактичних статусів, зв’язки 24 основних і 3 суміжних кейсів, 7 записів прогонів.
- **stage**: [REQ-EQU-SCAT](http://localhost:18100/features/169) — документація, усі 15 AC та 24 automated ACTIVE кейси перевірені повторним GET.
  - [cpma-6637-dev-r1](http://localhost:18100/test-runs/418)
  - [cpma-6637-supplement-r1](http://localhost:18100/test-runs/419)
  - [cpma-6637-bulk-r2](http://localhost:18100/test-runs/422)
  - [cpma-6637-confirm-r2](http://localhost:18100/test-runs/426)
  - [cpma-6637-bulk-r3](http://localhost:18100/test-runs/428)
  - [cpma-6637-service-ownership-r1](http://localhost:18100/test-runs/429)
  - [cpma-6637-supplement-r1-regression](http://localhost:18100/test-runs/421)
  - [Фінальний readback](stage-final-sync-verified.md): 27 фактичних статусів, зв’язки 24 основних і 3 суміжних кейсів, 7 записів прогонів.

Stage/production TCM містять результати **ERP dev**. Шість фактичних ERP-виконань подані як 7 TCM-записів на середовище: суміжні SREQ-кейси одного supplement-прогону імпортовані окремо у свій первинний feature scope. Початковий mixed-scope імпорт зі skippedOutOfScope=3 виявлений перевіркою, три результати перенесені окремим записом; вони не загублені й не приписані іншій вимозі. Після виправлення форматування executedAt використано LocalDateTime за контрактом TCM; стенд відхилив попередній payload з offset до створення прогону. Ці технічні спроби не є ERP-прогонами. Повторна синхронізація вже імпортованих результатів виконувала GET без нового POST; історію збережено.

Підсумковий статус роботи агента: **завершено з дефектами**. Статус продукту: **FAIL**, 6 AC не прийняті; невиконані залежні перевірки перелічені в матриці. SUT і сторонні робочі зміни не редагувалися, зовнішні баг-тікети не створювалися.

## Тестові активи та джерела

- [API тести](../../../../src/test/java/com/erp/tests/functional/equipment/ServiceCategoryApiTest.java)
- [UI тести](../../../../src/test/java/com/erp/tests/ui/ServiceCategoryUiTest.java)
- [Вимоги CPMA-6637](../../../REQ-EQU-SCAT.md)
- [План до запуску, середовище та історія підготовки](plan-and-source.md)

ERP endpoint перевірений: frontend `https://dev.cukerochka.sbs`, API `https://dev.cukerochka.sbs/server`. Дата 17.12.2026, Europe/Kyiv. Production ERP не тестувався.

## Джерела й актуальність реалізації


Надані користувачем вимоги — джерело очікувань. Додатковий [Claude artifact](https://claude.ai/artifact/JJF9rqTb4kru6vxnccVpuy#page-dcb81aee8d83) недоступний через web tool; його вміст не використовувався й не вигадувався.

| Репозиторій / Forgejo | Робоча гілка / HEAD | Fetch develop / фактично прочитаний SHA | Оновлення checkout |
|---|---|---|---|
| backend `https://forgejo.faita.army/CandyShop/candyshop-backend.git` | `codex/planerka` / `6a68b563ff5365ac38b79e34ad2c56f1e898ae7b` | `ae9bc8b64777034f00d7ad109fc2f76c044bb487` | Fetch успішний після sandbox escalation; дерево dirty, checkout не змінювався. Локальна develop: 0 локальних / 482 віддалених комітів. Читання через git show/grep forgejo/develop. |
| frontend `https://forgejo.faita.army/CandyShop/candyshop-frontend.git` | `codex/planerka` / `06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9` | `16ab0c0f4f1a638f2df694fc5745e5461a208c22` | Fetch успішний після sandbox escalation; дерево dirty, checkout не змінювався. Локальна develop: 0 локальних / 585 віддалених комітів. Читання через git show/grep forgejo/develop. |

Прочитані ServiceCategoryController/Validator/Facade/Service, ServiceCategoriesPanel, ServiceCategoryField, BulkEditDialog та ServiceAssetsPage. Локальний код не доводить стан розгортання.

