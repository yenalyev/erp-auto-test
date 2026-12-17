# Попередня архівна версія техкарти в Excel — dev

Дата: 12.12.2026, Europe/Kyiv. Прогін: `tech-map-archive-xlsx-dev-01`.

## Контракт і scope

Джерело очікування — опис користувача: після зміни кількості виходу з 2 на 4 попередня версія має бути у відфільтрованому архівному списку та XLSX із початковими ID, назвою, статусом «Архівна» та кількостями. Очікування не змінюється під реалізацію.

ERP: `https://dev.cukerochka.sbs`, backend `https://dev.cukerochka.sbs/server`; endpoint підтверджується логом BaseTest і фактичними запитами. Production ERP не тестувалася.

Використано підтримуваний suite `tech-map-excel-export`: точні рядки трьох типів карт, активні/архівні записи, альтернативи, фільтри, порожній результат, батьківська локація, права читача, обидві UI-точки експорту та сценарій версіонування. API/UI класи вже включені в `regression.xml`, `technological-maps.xml`; UI-клас також у `ui.xml`.

Експорт читає дані й не змінює спільних залишків або лічильників. Конкурентне редагування не є предметом цього дефекту: сценарій послідовний, тому окремий тест перегонів не додавався.

## Зміни тестових активів

- `TechMapExcelExportUiTest#archivedPreviousVersionDownloadsAfterUiEdit`, `TC-TM-XLSX-UI-004`: редагування через рядок списку, реальний PUT форми, кількість 2 → 4, архівний UI-фільтр, справжнє завантаження й читання `Тех_карти`; ключові скріншоти в Allure.
- `TechMapExcelFixture#trackRevision`: відстеження нової версії для cleanup до assert; повторне читання обох рецептів і контрольних карт, збереження початкових складових і виходу 4 нової версії.
- `REQ-MFG-XLSX-TECH-MAPS/AC-02`: явно зафіксовано контракт попередньої архівної версії; стабільні REQ/AC/TC ID збережені.
- `scripts/sync_tcm_tech_map_excel.py`: додано визначення нового автоматизованого UI-кейса до чинної процедури TCM.

## AC → TC → автотест → результат

| AC | TC | Метод | Фактичний результат фінального прогону |
|---|---|---|---|
| AC-01 | TC-TM-XLSX-UI-001, UI-004 | techMapsButtonDownloadsFilteredWorkbook; archivedPreviousVersionDownloadsAfterUiEdit | PASS завантаження: обидва реальні UI-download відбулися, навіть у FAIL сценарію історії |
| AC-02: фільтри, архів, порожній результат | TC-TM-XLSX-API-001, UI-001 | exportsExactRowsForFiltersAndEmptyResult; techMapsButtonDownloadsFilteredWorkbook | PASS: точні рядки, окремо архівована актуальна карта, відсутність контрольних карт, порожні результати |
| AC-02: ієрархія | TC-TM-XLSX-API-002, UI-002 | parentLocationExportsSameMatchesAsList; parentLocationDownloadsVisibleChildTechMap | PASS: дочірня карта присутня, стороння гілка виключена |
| AC-02: права | TC-TM-XLSX-API-003 | scopedReaderCanExportOwnLocationOnly | PASS: свій експорт 200; стороння локація й глобальний без права — 403 без attachment |
| AC-02: попередня версія | TC-TM-XLSX-API-004, UI-004 | exportsArchivedVersionShownByList; archivedPreviousVersionDownloadsAfterUiEdit | FAIL: попереднього ID немає вже у списку; XLSX з заголовками й 0 рядків |
| AC-03 | TC-TM-XLSX-UI-003 | dataExportUsesSameWorkbookContract | PASS: рядки спільної карти однакові, власні контрольні карти у глобальному файлі звірені |
| AC-04 | API-001…004, UI-001…004 | Читання заголовків та точних рядків через TechMapExcelAssertions | PASS перевірених типів/статусів/альтернатив/заголовків; FAIL складу історичної карти, тому AC загалом не прийнято |

Докази кожного методу та вкладень: [фінальні результати](tech-map-archive-dev-02-results.md). AC-02 та AC-04 загалом FAIL; PASS інших сценаріїв не означає повне приймання фічі. Базові ролі ADMIN і створений читач перевірені; усі можливі ролі ERP й повна ERP-регресія не входили у scope.

## Фактичні прогони та дефект

1. [Початковий прогін](tech-map-archive-dev-01-results.md), 16:53–16:55 Europe/Kyiv: **6 PASS / 2 FAIL / 0 SKIP**, додатково 2 configuration FAIL у cleanup. Попередні ID 6084 та 6091 відсутні у списку; до download у цих двох методах виконання не дійшло. Помилка cleanup була у вимозі видимості історичного ID в архівному списку; інші дії cleanup відпрацювали. [Окрема повторна перевірка](initial-cleanup-recheck.md) підтвердила 8 архівованих локацій, 10 деактивованих ресурсів та явну деактивацію обох історичних карт із повторними GET. Історія початкового прогону збережена.
2. [Фінальний прогін](tech-map-archive-dev-02-results.md): **6 PASS / 2 FAIL / 0 SKIP**, **0 configuration failures**. Після виправлення cleanup та збору обох результатів soft assertions лишили очікуваний FAIL. Повторні GET обох рецептів і контрольних карт PASS, усі cleanup-хуки PASS.

**Назва дефекту:** Попередня версія після зміни кількості виходу відсутня в архівному списку й Excel.

Кроки: на власній виробничій локації створити карту з входом 1.5 та виходом 2; через меню рядка відкрити редагування, змінити вихід на 4 і зберегти; відфільтрувати за початковою назвою і статусом неактивних/архівних карт; натиснути Excel без зміни фільтрів.

Expected: попередній ID присутній у списку та у файлі з назвою, статусом «Архівна», входом 1.5 й виходом 2; нова активна версія з виходом 4 відсутня.

Actual: API-карта **6098** і UI-карта **6105** відсутні в архівних списках; обидва експорти HTTP 200 містять лише дев'ять заголовків, **0 рядків даних**. Нова версія і початкові рецепти підтверджені повторними GET. У реальному UI пункт статусу має назву «Неактивні», запит передає `isActive=false`.

- [API: список ID та порожній XLSX](tech-map-archive-dev-02-results.md).
- [UI: скріншот перед експортом](tech-map-archive-dev-02-evidence/f8a2d943-d3ad-4bfc-9cca-bd01ed889301-attachment.png).
- [UI: фактичний GET експорту](tech-map-archive-dev-02-evidence/16c523dc-3ee6-47a5-96fe-dae321d91c4f-attachment.txt).
- [UI: XLSX з 0 рядків](tech-map-archive-dev-02-evidence/9aa14720-a74c-4a02-b632-48275cb4ee76-attachment.xlsx).

Вплив: користувач не може отримати попередній рецепт через заявлений архівний список/експорт. Початкову конкретну розбіжність «є у списку, але немає в Excel», зокрема карту 6069, у цьому ізольованому ретесті не підтверджено: поведінка dev тепер інша. Доведено невідповідність погодженому очікуванню, а не виправлення вихідного дефекту. Зовнішній issue не створювався.

## Перевірка коду SUT

| Репозиторій Forgejo | Робоча гілка / HEAD | Локальна develop | Прочитаний cached forgejo/develop | Fetch / checkout |
|---|---|---|---|---|
| https://forgejo.faita.army/CandyShop/candyshop-backend.git | codex/planerka / `6a68b563ff5365ac38b79e34ad2c56f1e898ae7b` | `eee9e8ca9b1d5ddb8ca1730bfe1d551e9bf1c22a` | `71229514242d9e353d3d0c5b73610c1ef5d69b4b` | Fetch: credentials incorrect/expired. Дерево має сторонні зміни; checkout не змінювався. |
| https://forgejo.faita.army/CandyShop/candyshop-frontend.git | codex/planerka / `06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9` | `3d7bbc089eb320b8918e7a43f79492023f13a836` | `5fed7ef1d6890dfd8d75a4380c9cb892827f5453` | Fetch без інтерактивного входу: немає придатних credentials. Дерево має сторонні зміни; checkout не змінювався. |

Новий SHA не отримано; свіжість SUT-коду не підтверджено. `git log forgejo/develop..develop` порожній для обох репозиторіїв, але нечисті дерева забороняють оновлення checkout. Читалися тільки зазначені refs через `git show` / `git grep`, а не модифіковані робочі файли. Продуктовий код не редагувався. Версія розгорнутого dev не встановлена.

У прочитаній backend-ревізії `TechnologicalMapSpecifications#getByParameters` додає `NOT EXISTS` новішої версії групи; `TechnologicalMapExportService#writeSheet` використовує `getByParameters`. Frontend передає ті самі `storageIds/name/productTerm/ingredientTerm/isActive/type/tags/categoryIds` в експорт. Це свідчення реалізації, яке може відрізнятися від розгорнутого dev; воно не замінює фактичний ретест і не скасовує очікування користувача.

## Перевірки тестового коду

Фінальний `framework`: **191 PASS / 0 FAIL / 0 SKIP**, конфігураційних збоїв 0; `RegressionSuiteCompletenessTest#allRunnableErpTestsAreRegisteredInRegressionSuite` **PASS** — [перевірені результати](framework-results.md). Початковий запуск зупинився до тестів через неправильний виклик helper десеріалізації в новому тестовому коді; його виправлено перед успішним прогоном. Одноразовий запуск Maven із неекранованим dotted property також зупинився до TestNG; це не результати ERP.

Використано `mvn test -Denv=dev -Dsuite=tech-map-excel-export -Dtcm.enabled=false -Dsuite.artifact.sweep=false` з окремими каталогами TestNG/Allure для 01 і 02; TCM публікується явно після перевірки результатів. Suite sweep вимкнено; tracked cleanup залишено увімкненим. Тести не вимикались, очікувані asserts не послаблювались, SUT не виправлявся.

## TCM

MCP налаштовано на застарілі адреси (`localhost:8100`, `tcm.lab`), тому використовуються AI API потрібних середовищ: production `http://tcm.local`, stage `http://localhost:18100`, project 1. Токени не зберігаються у доказах.

Stage: з'єднання відхилено (`WinError 10061`) навіть поза sandbox. Вимоги, кейси та обидва прогони **не синхронізовані**. [Причина й готова процедура повторного запису](tcm-stage-blocker.md).

Production: вимога [REQ-MFG-XLSX-TECH-MAPS](http://tcm.local/features/211), 4 AC і 8 кейсів **збережені та перевірені GET** — [readback](tcm-production-definitions.md). Новий [TC-TM-XLSX-UI-004](http://tcm.local/test-cases/by-test-id/TC-TM-XLSX-UI-004), DB ID 2764, `automation=true`; API-кейс попередньої версії [TC-TM-XLSX-API-004](http://tcm.local/test-cases/by-test-id/TC-TM-XLSX-API-004) збережено з тим самим ID. [Стан до запису й погоджений payload](tcm-production-preview.md). Синхронізація обох прогонів завершена, результати й актуальні статуси кейсів перевірені GET.

Початковий прогін: [production TCM №577](http://tcm.local/test-runs/577), `remoteRunId=tech-map-archive-dev-01`, усі 8 результатів зіставлені, environment `dev`; [імпорт і readback](tech-map-archive-dev-01-tcm-production-run.md). Configuration-помилки cleanup та їх відновлення збережені у назві прогону, помилках FAIL-кейсів і звіті. Історичні прогони не перезаписувалися.

Фінальний прогін: [production TCM №578](http://tcm.local/test-runs/578), `remoteRunId=tech-map-archive-dev-02`, **6 PASS / 2 FAIL / 0 SKIP**, усі 8 результатів зіставлені, environment `dev`; [імпорт, readback та статуси кейсів](tech-map-archive-dev-02-tcm-production-run.md). Імпорти послідовні: 577 перед 578; поточні статуси відповідають фінальному виконанню. TCM API не має окремих run items для TestNG-конфігурацій, тому configuration failures і їх виправлення відображено у звітах та контексті початкового прогону, без підміни фактичних статусів тестів.

## Посилання на тестові активи

- [API автотести](../../../../src/test/java/com/erp/tests/functional/tech_map/TechMapExcelExportApiTest.java).
- [UI автотести](../../../../src/test/java/com/erp/tests/ui/TechMapExcelExportUiTest.java).
- [Fixture та cleanup](../../../../src/main/java/com/erp/fixtures/TechMapExcelFixture.java).
- [Вимога й AC](../../../../docs/REQ-MFG-XLSX-TECH-MAPS.md).
- [Підтримуваний suite](../../../../src/test/resources/suites/tech-map-excel-export.xml).

## Підсумок

Стан продукту: **виявлено дефект**, AC-02 та AC-04 не виконані для попередньої версії. Початкова розбіжність між списком і файлом не відтворилася, бо попередня версія зараз відсутня в обох.

Стан роботи агента: **частково виконано** через недоступний stage TCM. ERP API/UI-перевірки, потрібна суміжна регресія експорту, перевірки framework та cleanup завершені, докази збережені. Production-визначення, обидва прогони та актуальні статуси кейсів синхронізовані й перевірені. Для завершення повного циклу потрібні доступний stage AI API, запис визначень і обох прогонів із readback. Доступ до Forgejo також потрібен для підтвердження свіжості прочитаного SUT-коду.
