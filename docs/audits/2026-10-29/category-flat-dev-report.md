# Фільтр категорій — пласка структура: dev, 29.10.2026

Роботу завершено в погодженому scope. ERP dev: **14 UI PASS / 0 FAIL / 0 SKIP**, 0 configuration failures; **145 framework PASS / 0 FAIL / 0 SKIP**. Cleanup PASS. Пласке відображення та збережене охоплення нащадків підтверджені; дефектів продукту в цьому scope не виявлено.

## Контракт

Запит: пласке однорівневе відображення категорій у Словнику ресурсів, Техкартах, Виробництві, Видати/Отримати. Явне уточнення користувача: вибір усіх нащадків зберегти, змінити лише відображення. [Вимога](../../REQ-CATEGORY-FLAT.md).

Фактичний ERP endpoint перевірено конфігурацією і логом runner: `https://dev.cukerochka.sbs`, backend `https://dev.cukerochka.sbs/server`. ERP production не тестувався.

## Код продукту та свіжість

`git fetch origin` успішний в обох репозиторіях. Перемикання на develop/fast-forward не виконувалося: робочі дерева мають сторонні незбережені зміни (67 і 51 рядок porcelain відповідно). Автоматичний stash/reset не застосовувався. Локальні develop не містять комітів поза origin/develop (count=0); це не робить брудні поточні checkout придатними для перемикання.

- tk: гілка `codex/planerka`; прочитаний HEAD `6a68b563ff5365ac38b79e34ad2c56f1e898ae7b`; remote develop `b5aa68e3d9407377750db914e78c6d7af2141a2a`.
- tk-ui: гілка `codex/planerka`; прочитаний HEAD `06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9`; remote develop `89b17bb131ee24e541f16bdce28b14fba76e9e3c`.

Свіжість локального checkout не підтверджено. Його компоненти `hierarchical-category-select.tsx` і `hierarchical-category-multi-select.tsx` використовують вкладені відступи `8 + depth * 18` px. Вони виявилися застарілими щодо dev. Додатково без зміни checkout прочитано **git show origin/develop**: актуальні `CategoryMultiSelect.tsx`, `combobox-multiple.tsx`, `combobox.tsx`, сторінки й hooks усіх чотирьох розділів; backend `TechnologicalMapFacade.java` розгортає категорії через `resourceCategoryService.withSubcategories`. Отже, бізнес-очікування перевіряється складом результатів, а не застарілим припущенням про розгортання ID лише в UI. SHA розгорнутого dev не встановлювався; висновок ґрунтується на реальному UI-прогоні.

## Покриття

- AC-01 → TC-CAT-FLAT-UI-001 → FlatCategoryFiltersUiTest#resourcesAreFlat → **PASS**, [скріншот](category-flat-20261029-retest-evidence/f5852f3e-c5bc-4857-8d19-867594aa307c-attachment.png), [геометрія](category-flat-20261029-retest-evidence/95915d5e-3971-4177-8bba-d712a3238b55-attachment.txt). У всіх чотирьох категорій x=432, padding=6px.
- AC-02 → TC-CAT-FLAT-UI-002 → #techMapsAreFlat → **PASS**, [скріншот](category-flat-20261029-retest-evidence/65ea4178-5975-4b0a-bb1b-03b1478f94b9-attachment.png), [геометрія](category-flat-20261029-retest-evidence/39bb0250-68b5-4c9f-a5a7-a1954e25490f-attachment.txt).
- AC-03 → TC-CAT-FLAT-UI-003 → #productionIsFlat → **PASS**, [скріншот](category-flat-20261029-retest-evidence/3b7d4635-d9ae-42a6-bf79-7f801aaf9c2a-attachment.png), [геометрія](category-flat-20261029-retest-evidence/812ded92-bb0c-4742-9ba6-629f1d2371cc-attachment.txt). У всіх чотирьох категорій x=526, padding=6px.
- AC-04 → TC-CAT-FLAT-UI-004 → #relocationsAreFlat(active/sent/received/lost) → **4 PASS**, [В дорозі](category-flat-20261029-retest-evidence/1b558b04-8e5b-49ad-ab89-baebaf06e26d-attachment.png), [Видано](category-flat-20261029-retest-evidence/b7edaac5-80b7-496a-9cb8-ea1436962a34-attachment.png), [Отримано](category-flat-20261029-retest-evidence/e21729d3-dd67-4795-94e8-782ae75e453f-attachment.png), [Втрачено](category-flat-20261029-retest-evidence/d329743b-545c-4f16-9cae-e42968932c37-attachment.png).
- AC-05 → TC-CAT-FLAT-UI-005/006/007/008 → #resourceSelection / #techMapSelection / #productionSelection / #relocationSelection → **7 PASS**. Підтверджені root→root/child/grandchild, child→child/grandchild, OR зі sibling та очищення на всіх сторінках і чотирьох вкладках. Приклади: [техкарти](category-flat-20261029-retest-evidence/bf05f78e-6705-4d85-8ce8-3a78d662a967-attachment.png), [переміщення](category-flat-20261029-retest-evidence/21e47822-4000-48fb-988f-e7440008ce29-attachment.png); усі GET і screenshots — у [маніфесті результатів](category-flat-20261029-retest-results.json).

Відображення: реальні UI-дії, видимість категорій root→child→grandchild та sibling без розгортання, координата тексту й padding; Allure screenshot та вимірювання перед assert. Регресія: root повертає власні рядки root/child/grandchild без sibling; root+sibling — усі чотири; окремий child — child/grandchild без root/sibling; очищення chips — усі чотири. Фактичний GET і точний набір категорій запиту перевіряються разом із UI-рядками. Вантаж переміщення розгортається реальною дією «Ще N позицій». Тести не мокають API. Категорії перечитуються після кожного методу для перевірки незмінності.

Власні журнали містять рядки кожної категорії: 4 вихідні ресурси, 4 техкарти, 4 записи виробництва, змішані переміщення для всіх вкладок. Експорт, пагінація, мобільні розміри та повна матриця RBAC поза scope: вимога змінює структуру селектора. Конкурентні сценарії не потрібні: фільтр виконує читання без зміни залишків/резервів/нумерації; stock-операції застосовуються тільки для ізольованої підготовки.

## Прогони

1. `category-flat-20261029-initial`: sandbox DNS `ERR_NAME_NOT_RESOLVED` під час login. 14 UI invocation SKIP, 0 фактичних UI PASS/FAIL; setup і cleanup configuration failures. Власні дані не створено. Cleanup на порожній fixture скориговано, щоб не звертатися до API без власних категорій.
2. `category-flat-20261029-dev`: 14 FAIL через застарілі локатори старого hierarchical selector; 0 configuration failures, cleanup PASS. Це помилка автотесту, не доказ дефекту продукту.
3. `category-flat-20261029-corrected`: 14 SKIP, 1 setup failure — зовнішньому отриманню не передано batch. Cleanup PASS; fixture виправлено.
4. `category-flat-20261029-final`: 14 SKIP, 1 setup failure — send передавав null batches. Cleanup PASS; fixture виправлено на реальні UUID власних зовнішніх партій.
5. `category-flat-20261029-verified`: 7 PASS / 7 FAIL, 0 configuration failures. Пласке відображення на всіх сторінках PASS; регресія впала через Escape, що очищає закритий новий combobox, і точний локатор назви вантажу без суфікса. Cleanup PASS. [Фактичні результати](category-flat-20261029-verified-results.json); production TCM [історичний run 299](http://tcm.lab/test-runs/299).
6. `category-flat-20261029-ui-final`: 10 PASS / 4 FAIL, 0 configuration failures. Словник, техкарти, виробництво та всі 7 перевірок відображення PASS; у вантажі не було розгорнуто приховані позиції. Cleanup PASS. Дію розгортання додано; [результати](category-flat-20261029-ui-final-results.json).
7. `category-flat-20261029-complete`: 10 PASS / 4 FAIL, 0 configuration failures; cleanup PASS. Локатор тексту «Ще N позицій» не відкривав responsive details. Замінено на штатну кнопку «Показати подробиці» з aria-label. Це виправлення user flow автотесту.
8. `category-flat-20261029-retest`: **14 PASS / 0 FAIL / 0 SKIP**, 0 configuration failures; cleanup PASS. 8 кейсів дають 14 виконань, оскільки TC-004 і TC-008 параметризовані чотирма вкладками. [Фінальні результати та маніфест доказів](category-flat-20261029-retest-results.json).
9. Framework: sandbox мав заборонений loopback і configuration failures, тому його перервано після діагностики; повтори поза sandbox дали **145 PASS / 0 FAIL / 0 SKIP**, включно з RegressionSuiteCompletenessTest. [framework-retest на остаточній реалізації — 145 PASS](category-flat-20261029-framework-retest-results.json).

## Дані та cleanup

FlatCategoryFilterFixture створює власні source (production feature), recipient і зовнішній supplier; чотири категорії з UUID; raw і 4 вихідні ресурси; 4 техкарти, 4 записи виготовлення й 5 переміщень (сировина, отримання виробів, active/sent/lost). ADMIN; фіксовані локації/OWNER_1 не використовуються. Виробництва створюються після переміщень, щоб їхні партії не були витрачені та могли бути видалені cleanup.

Cleanup: видалення інциденту, завершення власних active переміщень; видалення власних виробництв, архівація техкарт; versioned видалення тільки власних залишків; переведення власних ресурсів до існуючої категорії та архівація з GET active=false; видалення категорій у зворотному порядку та GET відсутності; архівація трьох власних локацій і GET active=false. Остаточний cleanup **PASS**, errors=0: категорії 150–153 відсутні, локації 6590/6591/6592 архівовані, власні ресурси неактивні. [Cleanup evidence](category-flat-20261029-retest-evidence/e7ca1308-737a-40a0-ab8f-c4a1cfdfbf9f-attachment.txt). Завершена immutable історія переміщень 27429–27433 лишається за обмеженням API; нових активних тестових сутностей не залишено. У попередніх завершених спробах cleanup теж PASS.

## TCM

- Production: [REQ-CATEGORY-FLAT та всі кейси](http://tcm.lab/projects/1?feature=192); 5 AC, 8 ACTIVE автоматизованих кейсів. Остаточні поля й зв'язки перечитано: [readback](category-flat-prod-final-metadata-readback.json). Прямі посилання: [TC-001](http://tcm.lab/test-cases/by-test-id/TC-CAT-FLAT-UI-001), [TC-008](http://tcm.lab/test-cases/by-test-id/TC-CAT-FLAT-UI-008).
- Local: [REQ-CATEGORY-FLAT та всі кейси](http://localhost:18100/projects/1?feature=187); 5 AC, 8 ACTIVE автоматизованих кейсів. [Метадані та PASS усіх 8 кейсів, перечитані після імпорту](category-flat-local-final-metadata-readback.json); [синхронізація та результат прогону](category-flat-local-final-sync.json). Прямі посилання: [TC-001](http://localhost:18100/test-cases/by-test-id/TC-CAT-FLAT-UI-001), [TC-008](http://localhost:18100/test-cases/by-test-id/TC-CAT-FLAT-UI-008).
- Початковий токен .env дав 401. Читання токена local MCP з приватної конфігурації було відхилено automatic approval review; після явного дозволу користувача токен використано без виведення значення, синхронізацію перевірено повторним GET.
- Local AI import повертає 405. Запасний шлях з autotest token був відхилений automatic approval review; після окремого явного дозволу користувача використано TCM_AUTOTEST_TOKEN з `.env` самого сервісу TCM (`../tcm/.env`) без виведення значення. Історичний [local run 360](http://localhost:18100/test-runs/360) імпортовано через підтримуваний `/api/autotest/runs`, після окремої підготовки scope plan; 8 results перечитано, unmatched/outOfScope порожні.
- Production: остаточний [run 301](http://tcm.lab/test-runs/301), 8 PASS, environment=dev, matched=8, unmatched/outOfScope порожні. [Повторне читання результатів](category-flat-prod-final-run-readback.json).
- Local: остаточний [run 362](http://localhost:18100/test-runs/362), **8 PASS**, environment=dev, matched=8, unmatched/outOfScope порожні; результат перечитано й звірено з TestNG. Автоматичні listeners вимкнено, щоб уникнути дублів; remoteRunId стабільний для кожного виконання.

## Тести та відтворення

- [FlatCategoryFiltersUiTest](../../../src/test/java/com/erp/tests/ui/FlatCategoryFiltersUiTest.java).
- [FlatCategoryFilterPage](../../../src/main/java/com/erp/pages/FlatCategoryFilterPage.java).
- [FlatCategoryFilterFixture](../../../src/main/java/com/erp/fixtures/FlatCategoryFilterFixture.java).
- [Підтримуваний suite category-filters](../../../src/test/resources/suites/category-filters.xml); клас включено до ui та regression.

Стандартний запуск із Java 21 і встановленим Chrome:

```powershell
mvn test '-Denv=dev' '-Dsuite=category-filters' '-Duse.database=false' '-Dssh.enabled=false' '-Dsuite.artifact.sweep=false' '-Dtcm.enabled=false' '-Dgoogle.sheets.enabled=false' '-Dframework.browser.channel=chrome'
mvn test '-Denv=dev' '-Dsuite=framework' '-Dtcm.enabled=false' '-Dgoogle.sheets.enabled=false'
```

Фінальні повтори використовували підтримувані suite XML через `mvn surefire:test` та окремі каталоги вже скомпільованих класів: [runner](../../../scripts/run_category_flat_compiled.ps1). Виправлені fixture/POM перекомпільовано Java 21 з тим самим dependency classpath до копіювання у фінальний run. Одноразових XML не створювали; SUT не редагували.
