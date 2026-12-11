# Регіони: погоджене оформлення архівних ресурсів

25.11.2026, Europe/Kyiv. ERP dev: https://dev.cukerochka.sbs; API: https://dev.cukerochka.sbs/server. Фактичні адреси підтверджено логом прогону. Production ERP не використовувався.

**Продукт у погодженому scope: PASS.** UI-ретест: **9 PASS / 0 FAIL / 0 SKIP**, configuration failures=0; усі 5 TC і всі 5 AC — PASS. Framework: **159 PASS / 0 FAIL / 0 SKIP**, configuration failures=0, RegressionSuiteCompletenessTest=PASS. Cleanup: **9/9 PASS**.

**Роботу агента завершено.** Вимоги, 5 AC, 5 автоматизованих кейсів і фактичний новий прогін синхронізовані в stage та production TCM, з перевіркою readback. Блокувань у погодженому scope немає. За новим контрактом дефектів не виявлено; початковий дефект оформлення ресурсів знято за явним рішенням користувача.

## Погоджений контракт

Джерело: останнє явне уточнення користувача 25.11.2026: «так дозволяю. приглушена назва та “Неактивний”, без перекреслення — вважаємо правильним».

- Архівний ресурс: приглушена назва без перекреслення, бейдж «Неактивний», без «Архів».
- Архівна локація/учасник: приглушена назва без перекреслення, бейдж «Неактивна», без «Архів».
- Активний і розархівований запис: назва не приглушена, без перекреслення та статусних бейджів.
- Пошук/reset/reload зберігають оформлення; відновлення та UI вилучення зберігають контрольні сутності й релевантні зв’язки.

Дефект попереднього прогону знято через явну зміну бізнес-вимоги. Це не виправлення продуктового коду й не зміна історичного FAIL на PASS. [Чинний REQ/5 AC](../../../REQ-REGION-ARCHIVE-MARKING.md), [план перед ретестом](plan.md).

## Автотести й перевірки коду

[Наявні тести](../../../../src/test/java/com/erp/tests/ui/StorageRegionArchiveMarkingUiTest.java) зі стабільними TC-RAM-UI-001–005 збережено. [Page Object](../../../../src/main/java/com/erp/pages/RegionArchiveMarkingPage.java) перевіряє computed muted-колір для всіх типів записів, відсутність перекреслення та «Архів», точний бейдж залежно від типу. Додаткова перевірка загальної кількості статусних бейджів виключає неправильну форму або зайвий бейдж. TC-003 Description оновлено під погоджений контракт.

Виконано Maven offline test-compile на Java 21: BUILD SUCCESS. XML suite та git diff --check пройшли. Нових runnable класів не створено; поточний клас у regression/ui/storage-regions/region-archive-marking.

Новий підтримуваний suite `region-archive-marking`, run ID `region-archive-marking-dev-20261125-accepted-resource-rule`; [runner](../../../../scripts/run_region_archive_marking.ps1). Окремі каталоги класів і доказів зберігають попередню історію. Параметри: env=dev, use.database=false, ssh.enabled=false, suite.artifact.sweep=false, tcm.enabled=false, google.sheets.enabled=false, framework.browser.channel=chrome. Автоматична публікація вимкнена; після перевірки TestNG/Allure результати синхронізуються окремим скриптом.

Повний framework suite: **159 PASS / 0 FAIL / 0 SKIP**, configuration failures=0, `RegressionSuiteCompletenessTest#allRunnableErpTestsAreRegisteredInRegressionSuite`=PASS. [XML](framework/testng-results.xml). Повторів framework у цьому уточненні не було.

## AC → TC → метод → результат і доказ

Усі методи — `StorageRegionArchiveMarkingUiTest`; до запуску зв’язки зафіксовані у [плані](plan.md). Фактичні [TestNG XML](region-archive-marking-dev-20261125-accepted-resource-rule/testng-results.xml), [результати TC й усіх виконань](region-archive-marking-dev-20261125-accepted-resource-rule-results.md), [скріншоти, DOM/CSS, GET і cleanup](region-archive-marking-dev-20261125-accepted-resource-rule-evidence.md). Allure підтверджує 9 passed, без failed/broken/skipped.

- **AC-01 — PASS:** TC-RAM-UI-001/002 → `archivedLocationsAreMarked` / `archivedMembersAreMarked`: архівна назва приглушена, без перекреслення; точний «Неактивна», без «Архів»; активні контролі без цих ознак. Перевірено всі чотири UI фази.
- **AC-02 — PASS:** TC-RAM-UI-003 → `archivedResourcesAreMarked`: два активні ресурси до архівації, потім target=12027 active=false, control=12028 active=true; приглушення, «Неактивний», без перекреслення й «Архів». [Скріншот](region-archive-marking-dev-20261125-accepted-resource-rule/c9eefc0f-c551-472f-9f84-0f01dcb177a8-attachment.png), [DOM/CSS initial](region-archive-marking-dev-20261125-accepted-resource-rule/ce6bc803-9c05-4e2c-ab53-00426ae56180-attachment.md), [GET target](region-archive-marking-dev-20261125-accepted-resource-rule/7b8f0698-25d6-4f7a-88d7-40b65e535533-attachment.md), [GET control](region-archive-marking-dev-20261125-accepted-resource-rule/6fe53429-e3ee-43fa-ab9b-6e7287b602c6-attachment.md).
- **AC-03 — PASS:** baseline й активні контролі TC-001/002/003; TC-RAM-UI-004 → `restorationKeepsMembershipAndActiveAppearance`, **3 PASS** для locations/members/resources: archive → unarchive, GET та UI reload, активні назви не приглушені, немає статусних бейджів або перекреслення; точний склад і control незмінні.
- **AC-04 — PASS:** TC-001/002/003 виконали реальні UI пошук/reset/reload. Архівний target має погоджене оформлення в initial/filtered/reset/reload; control зникає під час фільтра й повертається після reset. [DOM/CSS ресурсу після reload](region-archive-marking-dev-20261125-accepted-resource-rule/44ce7f0b-2d08-43d2-96d1-755d823320e8-attachment.md), решта фаз і типів — у доказовому індексі.
- **AC-05 — PASS:** TC-RAM-UI-005 → `archivedRowsRemainRemovable`, **3 PASS**: вибір архівного рядка й UI вилучення; GET містить тільки control, його API-рядок без змін, target лишається архівним, control активним.

## Cleanup

**9/9 cleanupMarking PASS**, configuration failures=0. AlwaysRun fixture видалила тільки власні регіони (повторний GET=404), архівувала створені локації та ресурси (повторний GET active=false). Перевірені ID й докази GET збережено в [індексі](region-archive-marking-dev-20261125-accepted-resource-rule-evidence.md). Сторонні дані не видалялися; масовий orphan sweep вимкнено.

## Межі та джерела

ADMIN у власних динамічних локаціях, регіонах та ресурсах; FULL_ACCESS для локацій і RESOURCES для ресурсів. Фіксовані owner/storage ID не використовуються. API arrange/mutate/GET та реальні UI вкладки, оформлення, пошук/reset/reload, checkbox і вилучення. Суміжна регресія охоплює відновлення й вилучення всіх трьох типів записів та ізоляцію control. Повна ERP-регресія не запускалася.

Інші ролі, історія, діалоги додавання, мобільний viewport, REGIONS-дубль спільної вкладки та пагінація понад 25 рядків поза погодженими AC. Окремий race-сценарій не потрібен: похідне відображення стану не змінює залишків, резервувань або унікальної нумерації.

[Forgejo URL, гілки, fetch, SHA та прочитані ревізії](../region-archive-marking-r1/source-review.md) збережено з первісної перевірки цього завдання. Продуктовий код у tk/tk-ui не змінювався. Наявність коду у Forgejo не використовується як доказ розгорнутого dev; UI результат визначає живий прогін.

## TCM: контракт і історія

Користувач явно дозволив запис до stage http://localhost:18100 та production http://tcm.local, project 1; попереднє дозвільне блокування знято. Використано конкретні AI API endpoint, оскільки MCP налаштований на застарілі адреси. Синхронізація — за явно викликаним [test-feature](../../../../.agents/skills/test-feature/SKILL.md).

- Stage: [REQ/AC](http://localhost:18100/projects/1?feature=198), [TC-RAM-UI-003](http://localhost:18100/test-cases/by-test-id/TC-RAM-UI-003), [readback вимоги, 5 AC та всіх 5 кейсів](stage-contract-readback.md).
- Production: [REQ/AC](http://tcm.local/projects/1?feature=200), [TC-RAM-UI-003](http://tcm.local/test-cases/by-test-id/TC-RAM-UI-003), [readback вимоги, 5 AC та всіх 5 кейсів](prod-contract-readback.md).

У кожному TCM збережені стабільні REQ/AC/TC ID, ACTIVE та automation=true. Документація й очікування відповідають останньому погодженню користувача. Після запису перевірені поля й зв’язки кожного кейсу та точні тексти AC.

Попередній прогін 25.11 за старим контрактом імпортовано зі справжнім **8 PASS / 1 FAIL виконань, 4 PASS / 1 FAIL за TC**, без переписування історії: [stage 476](http://localhost:18100/test-runs/476), [production 383](http://tcm.local/test-runs/383); [stage readback](region-archive-marking-dev-20261125-r1-stage-run-verified.md), [production readback](region-archive-marking-dev-20261125-r1-prod-run-verified.md). Він не оцінює нове погоджене правило. [Історичний звіт](../region-archive-marking-r1/report.md).

Новий ретест за погодженим правилом збережено окремо: [stage 478](http://localhost:18100/test-runs/478), [production 385](http://tcm.local/test-runs/385). У кожному — **5 PASS / 0 FAIL за TC**, що відповідає **9 PASS / 0 FAIL виконань**; environment=dev, remoteRunId=region-archive-marking-dev-20261125-accepted-resource-rule. [Stage readback прогону й executionStatus усіх 5 кейсів](region-archive-marking-dev-20261125-accepted-resource-rule-stage-run-verified.md), [production readback](region-archive-marking-dev-20261125-accepted-resource-rule-prod-run-verified.md). Unmatched/outOfScope немає. Імпорт виконано підтримуваним скриптом із наступною перевіркою прогонів і кейсів. Повторна синхронізація використовує стабільний remoteRunId без дублювання.
