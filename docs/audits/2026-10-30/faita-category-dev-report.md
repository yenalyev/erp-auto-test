# Файти: категорія у формі співставлення — dev, 30.10.2026

## Висновок

Стан останніх результатів дев’яти унікальних кейсів: **3 PASS / 6 FAIL / 0 SKIP**, configuration failures відсутні. Підтверджені **два дефекти основної вимоги й один дефект суміжного мультивибору**. Обидва AC-09 не прийняті. Погоджені AC не змінювалися під реалізацію.

Робота з тестами, доказами та cleanup виконана. Downstream-кроки після дефектів не оголошуються виконаними: додавання двох категорій, очищення, повний cancellation-readback і keyboard-пошук у формі редагування заблоковані FCAT-03 у першій формі. **Статус роботи агента: завершено з виявленими дефектами.** Докази, framework-перевірки, cleanup та синхронізація обох TCM завершені; стан продукту — фіча не готова до приймання.

Середовище: frontend `https://dev.cukerochka.sbs`, API `https://dev.cukerochka.sbs/server`, роль ADMIN через штатну браузерну OAuth-сесію. Production ERP не тестувався. Дата й час доказів — Europe/Kyiv (UTC+02 на дату прогону).

## Контракт і покриття

Джерело очікувань — запит користувача від 30.10.2026, [REQ-FAITA-MAP](../../REQ-FAITA-MAP.md) і [кейси](../../FAITA_EXPENSE_MAPPING_TEST_CASES.md).

- `REQ-FAITA-MAP-AMMO/AC-09` → `TC-FMAP-UI-020` → `FaitaMappingCategoryUiTest.ammoCreateCategoryFilter` → FAIL у виконанні 02: правильний default і пошук у «Боєприпас»; неможливо клацнути «Ініціатори». [Скріншот](faita-category-dev-20261030-02-evidence/TC-FMAP-UI-020-failure.png).
- Той самий AC → `TC-FMAP-UI-022` → `ammoEditCategoryFilter` → FAIL у виконанні 02 з тієї ж причини. [Скріншот](faita-category-dev-20261030-02-evidence/TC-FMAP-UI-022-failure.png).
- `REQ-FAITA-MAP-INIT/AC-09` → `TC-FMAP-UI-021` → `initiatorCreateCategoryFilter` → FAIL у виконанні 02: default містить дві категорії. [Скріншот](faita-category-dev-20261030-02-evidence/TC-FMAP-UI-021-failure.png).
- Той самий AC → `TC-FMAP-UI-023` → `initiatorEditCategoryFilter` → FAIL у виконанні 02: той самий неправильний default. [Скріншот](faita-category-dev-20261030-02-evidence/TC-FMAP-UI-023-failure.png).
- AMMO/AC-09 → `TC-FMAP-UI-024` → `ammoKeyboardCategoryFilterBothForms` → FAIL у виконанні 06: у створенні одиночні категорії і негативний пошук підтверджені, повторний пошук другої категорії заблокований FCAT-03. Редагування в цьому кейсі не виконане. [Докази 06](faita-category-dev-20261030-06-results.json).
- INIT/AC-09 → `TC-FMAP-UI-025` → `initiatorKeyboardCategoryFilterBothForms` → FAIL у виконанні 05: явні категорії «Ініціатори» / «Боєприпас» та негативний пошук у створенні підтверджені; далі FCAT-03. Редагування в цьому кейсі не виконане. [Докази 05](faita-category-dev-20261030-05-results.json).
- Суміжна регресія: навігація `TC-FMAP-UI-001` → `FaitaExpenseMappingUiTest.sidebarAndBothTabs` → PASS у 02. Відкриття правильної форми редагування та скасування `TC-FMAP-UI-014/015` → `ammoEditPencilOpensForm` / `initiatorEditPencilOpensForm` → PASS у 03.

До запуску нові AC і TC були додані в production TCM зі статусом NOT_RUN; локальний TCM синхронізовано з тим самим бізнес-контрактом. Початковий план: default → пошук контрольного UUID-маркера → інша категорія → неіснуюча назва → дві категорії → очищення → скасування → повторне читання. У mouse-сценаріях пізніші кроки заблоковані встановленим дефектом; це не незалежні дефекти пошуку.

Нових правил прав або видимості локацій у вимозі немає. Це глобальний довідник, локації та залишки не створюються. Перегони не зачіпають інваріант: локальний стан фільтра і читання каталогу; shared aliases, резервування та генерація номерів не змінюються. Перевірка збереження мапінгу, складських операцій та повна рольова матриця залишаються попереднім CRUD scope і не оголошуються повторно перевіреними.

## Дефекти

### FCAT-01: список категорій перекритий модальною формою

1. Відкрити «Словники Файти» → «Амуніція».
2. Відкрити «Співставити» у «Неспівставлені» або редагування у «Співставлені».
3. Розгорнути «Категорія», знайти «Ініціатори» та клацнути пункт.

Expected: пункт доступний для кліку, категорія змінюється й обмежує пошук «Ресурс».

Actual: popup намальований під формою; Playwright підтверджує перехоплення pointer events елементами dialog/overlay. Пункт видимий у DOM, але звичайний клік його не обирає. Примусові кліки та DOM-модифікації не застосовувалися.

Вплив: основний mouse-flow зміни категорії у створенні й редагуванні амуніції недоступний. Severity: MAJOR. Поширення на інші форми через спільний компонент — припущення; mouse-перевірки ініціаторів зупинилися раніше на неправильному default.

Докази: screenshots вище; [результати 02 зі stack/cause](faita-category-dev-20261030-02-results.json), початкові Playwright call logs у [результатах 01](faita-category-dev-20261030-01-results.json).

### FCAT-02: в ініціаторах типово вибрано зайву категорію

1. Відкрити «Словники Файти» → «Ініціатори».
2. Відкрити форму створення або редагування співставлення.
3. Переглянути початкові значення «Категорія».

Expected: тільки «Ініціатори».

Actual: «Детонатори» та «Ініціатори». Порушення відтворене окремо в обох формах. Додаткова категорія розширює налаштування пошуку поза погодженим початковим значенням.

Severity: MAJOR. Код `origin/develop` бере default із загальної `unitAnalyticsCategories.initiator`; це пояснює залежність від конфігурації, але не змінює вимогу користувача. Сам локальний код не є доказом deployed SHA.

### FCAT-03: повторний пошук другої категорії лишає попередній пункт

1. Відкрити форму співставлення; клавіатурою послідовно обрати одну категорію, потім іншу.
2. Для мультивибору очистити chips, знайти та обрати «Боєприпас».
3. Відкрити список і ввести «Ініціатори» реальними клавішними подіями.

Expected: список містить пункт «Ініціатори», який можна обрати другою категорією.

Actual: input містить «Ініціатори», але popup після очікування показує лише вже обраний «Боєприпас». Діагностика 06 зафіксувала рівно один `role=option`, `category-multi-select-item-6`; категорії 26 у DOM popup немає. `ariaHiddenAncestor=false`, `inertAncestor=false`: це не лише виключення прихованого пункту role-locator-ом. Відтворено після fill, явного перевідкриття та реальних key events; незмінні повтори після отримання DOM-доказу припинено.

Scope: суміжна регресія мультивибору; окрема вимога користувача на кількість одночасних категорій відсутня. Severity: MINOR. Причина на рівні внутрішнього стану компонента не встановлена; некоректний фактичний список підтверджений без припущення про конкретний рядок коду.

Докази: [скріншот 06](faita-category-dev-20261030-06-evidence/TC-FMAP-UI-024-failure.png), [DOM popup](faita-category-dev-20261030-06-evidence/9e7b150b-9a64-4865-9326-6b2d4eb67a79-attachment.txt), [повний результат 06](faita-category-dev-20261030-06-results.json). Аналогічний зупинений сценарій ініціаторів — [виконання 05](faita-category-dev-20261030-05-results.json).

## Реалізація тестів і перевірки

Нові файли: `src/test/java/com/erp/tests/ui/FaitaMappingCategoryUiTest.java`, `src/main/java/com/erp/pages/FaitaMappingCategoryPage.java`, `src/main/java/com/erp/fixtures/FaitaMappingCategoryFixture.java`.

Підтримуваний suite: `faita-mapping-categories.xml`; клас також доданий до `faita-expense-mapping.xml` і `regression.xml`. Додано шість стабільних `@TestCaseId`, Allure-кроки, скріншоти та JSON доказів пошуку з точними resource/category ID. Ресурсні запити перевіряються через реальні UI-дії, payload API-підготовки не підмінює предмет перевірки.

Суміжний page helper `expectEditTarget` уточнено до `button[role=combobox]`: новий category-input теж має role combobox, тому старий загальний locator став неоднозначним. У чинному mapping-fixture додано повторний GET після деактивації власного ресурсу.

Фінальний framework suite 04 на остаточних класах: **145 PASS / 0 FAIL / 0 SKIP**, включно з `RegressionSuiteCompletenessTest`; configuration failures немає. [TestNG framework](faita-category-framework-20261030-04-testng.xml). Скрипти збору/TCM проходять `python -m py_compile`; `git diff --check` для зачеплених tracked-файлів без помилок.

## Історія виконання

- 01: 0 PASS / 4 FAIL / 0 SKIP. Два mouse timeout на FCAT-01 і два неправильні defaults FCAT-02. [TestNG](faita-category-dev-20261030-01-testng.xml).
- 02: 1 PASS / 6 FAIL / 0 SKIP. Навігація PASS; чотири дефектні mouse/default сценарії лишилися FAIL. Два клавіатурні кейси не завершені: у 024 помилка helper Escape закрила батьківську форму (виправлено); 025 зупинився на неправильному default до відокремлення незалежного сценарію явного фільтрування. [TestNG](faita-category-dev-20261030-02-testng.xml).
- 03: 2 PASS / 2 FAIL / 0 SKIP. Суміжні edit-case 014/015 PASS; keyboard-case 024/025 зупинилися на повторному пошуку multi-select. [TestNG](faita-category-dev-20261030-03-testng.xml).
- 04: 0 PASS / 2 FAIL / 0 SKIP; повторний multi-select пошук заблокований. [TestNG](faita-category-dev-20261030-04-testng.xml).
- 05: 0 PASS / 2 FAIL / 0 SKIP після явного відкриття popup та реальних key events; одиночна зміна категорії й негативний ресурсний пошук PASS на рівні кроків, весь кейс FAIL. [TestNG](faita-category-dev-20261030-05-testng.xml).
- 06: 0 PASS / 1 FAIL / 0 SKIP; один цільовий діагностичний сценарій підтвердив FCAT-03 через DOM. [TestNG](faita-category-dev-20261030-06-testng.xml).

Усі ERP-виконання разом: 20 test executions, 3 PASS / 17 FAIL / 0 SKIP; це історія з повторними спробами, а не 20 унікальних кейсів. Останній стан дев’яти кейсів: 3 PASS / 6 FAIL. Для кожного запуску перевірені фактичні TestNG та Allure, configuration failures відсутні.

Помилки helper відокремлені від дефектів ERP; історичні FAIL не підмінюються PASS, повторні виконання мають окремі remoteRunId. Після встановлення продуктових дефектів незмінні mouse/default сценарії більше не повторюються.

## Код SUT

Докази: [ревізії](faita-category-source-revisions.json). Обидва `git fetch origin` успішні. Checkout не перемикався й fast-forward не виконувався через незбережені сторонні зміни; stash/reset не застосовувалися.

- `tk`: гілка `codex/planerka`, HEAD `6a68b563ff5365ac38b79e34ad2c56f1e898ae7b`; origin/develop `6479cfad4f2751f3020d7ff22819b49e6639239b`. Локальна develop: 0 власних комітів, 28 позаду; 67 dirty entries. Прочитаний контракт backend — доступний controller у checkout; актуальна remote-ревізія зафіксована, повна свіжість checkout не підтверджена.
- `tk-ui`: гілка `codex/planerka`, HEAD `06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9`; origin/develop `c710b23138b9261d7f809d8284252f5a0a15d5b1`. Локальна develop: 0 власних комітів, 26 позаду; 57 dirty entries. Актуальні `FaitaAliasDialog`, `ResourceAutocomplete`, `CategoryMultiSelect` і combobox прочитані через `git show origin/develop:...`, без модифікації SUT.

## Cleanup і TCM

Власні ресурси всіх завершених сценаріїв деактивовані; `readbackFailures=0` у cleanup attachments. Створення локацій, витрат чи shared mappings відсутнє. Два сусідні edit-regression сценарії створювали тільки власні aliases з UUID-маркерами; fixture видаляє їх у `@AfterMethod(alwaysRun=true)`. Фінальний [read-only SQL-аудит](faita-category-cleanup-readback.json) перевірив усі **28 власних ресурсів** за точними ID з логів: неактивні; aliases двох точних маркерів `fmap-2edd2d4a` / `fmap-3a78b52b` відсутні в обох таблицях. Чужі дані не змінювалися. Немає неприбраних локацій або складських записів, бо вони не створювалися.

Production TCM: [Амуніція / AC-09 і кейси](http://tcm.lab/projects/1?feature=162), [Ініціатори / AC-09 і кейси](http://tcm.lab/projects/1?feature=163). Local TCM: [Амуніція](http://localhost:18100/projects/1?feature=159), [Ініціатори](http://localhost:18100/projects/1?feature=160). Case ID 020…025 мають automation=true і відповідні UI automation ID, без дублів.

Production endpoint MCP звірено з конфігурацією: `http://tcm.lab`. Local MCP налаштований на застарілий 8100, тому використано прямий AI API `http://localhost:18100` з його локальним токеном. Токени не записуються у докази. Оновлені REQ/AC/TC повторно прочитані; [local readback контракту](faita-category-local-contract-readback.json). **Синхронізацію завершено:** в кожному TCM збережено й повторно прочитано 12 scope-прогонів усіх шести фактичних dev-виконань (20 test executions). Вимоги, тексти AC, поля шести кейсів, automation IDs та останні FAIL-статуси звірені з джерелом; для документації нормалізовано лише CRLF/LF. Історія збережена; root/AMMO/INIT scope розділені коректно, unmatched/outOfScope відсутні. [Production final readback](faita-category-production-final-readback.json), [local final readback](faita-category-local-final-readback.json). Старий локальний `.env` токен дав 401 до зміни об’єктів; використано чинний токен local MCP. Local AI import повертав 405, тому прогін опубліковано підтримуваним локальним autotest API з перевіркою scope і повторним AI GET; доступу до production ERP не було.

Скрипти: `scripts/sync_tcm_faita_categories.py`, `scripts/report_faita_categories.py`, `scripts/FaitaCategoryCleanupAudit.java`. [Payload контракту](faita-category-tcm-contract.json), [payload прогонів](faita-category-tcm-runs.json).


## Прямі посилання TCM на нові кейси

- TC-FMAP-UI-020: [production](http://tcm.lab/test-cases/by-test-id/TC-FMAP-UI-020), [local](http://localhost:18100/test-cases/by-test-id/TC-FMAP-UI-020).
- TC-FMAP-UI-021: [production](http://tcm.lab/test-cases/by-test-id/TC-FMAP-UI-021), [local](http://localhost:18100/test-cases/by-test-id/TC-FMAP-UI-021).
- TC-FMAP-UI-022: [production](http://tcm.lab/test-cases/by-test-id/TC-FMAP-UI-022), [local](http://localhost:18100/test-cases/by-test-id/TC-FMAP-UI-022).
- TC-FMAP-UI-023: [production](http://tcm.lab/test-cases/by-test-id/TC-FMAP-UI-023), [local](http://localhost:18100/test-cases/by-test-id/TC-FMAP-UI-023).
- TC-FMAP-UI-024: [production](http://tcm.lab/test-cases/by-test-id/TC-FMAP-UI-024), [local](http://localhost:18100/test-cases/by-test-id/TC-FMAP-UI-024).
- TC-FMAP-UI-025: [production](http://tcm.lab/test-cases/by-test-id/TC-FMAP-UI-025), [local](http://localhost:18100/test-cases/by-test-id/TC-FMAP-UI-025).


## Збережені прогони в обох TCM

- 01 / REQ-FAITA-MAP-AMMO: [production 324](http://tcm.lab/test-runs/324), [local 385](http://localhost:18100/test-runs/385); 0 PASS / 2 FAIL / 0 SKIP.
- 01 / REQ-FAITA-MAP-INIT: [production 325](http://tcm.lab/test-runs/325), [local 386](http://localhost:18100/test-runs/386); 0 PASS / 2 FAIL / 0 SKIP.
- 02 / REQ-FAITA-MAP-AMMO: [production 326](http://tcm.lab/test-runs/326), [local 387](http://localhost:18100/test-runs/387); 0 PASS / 3 FAIL / 0 SKIP.
- 02 / REQ-FAITA-MAP-INIT: [production 327](http://tcm.lab/test-runs/327), [local 388](http://localhost:18100/test-runs/388); 0 PASS / 3 FAIL / 0 SKIP.
- 02 / REQ-FAITA-MAP: [production 328](http://tcm.lab/test-runs/328), [local 389](http://localhost:18100/test-runs/389); 1 PASS / 0 FAIL / 0 SKIP.
- 03 / REQ-FAITA-MAP-INIT: [production 329](http://tcm.lab/test-runs/329), [local 390](http://localhost:18100/test-runs/390); 1 PASS / 1 FAIL / 0 SKIP.
- 03 / REQ-FAITA-MAP-AMMO: [production 330](http://tcm.lab/test-runs/330), [local 391](http://localhost:18100/test-runs/391); 1 PASS / 1 FAIL / 0 SKIP.
- 04 / REQ-FAITA-MAP-AMMO: [production 331](http://tcm.lab/test-runs/331), [local 392](http://localhost:18100/test-runs/392); 0 PASS / 1 FAIL / 0 SKIP.
- 04 / REQ-FAITA-MAP-INIT: [production 332](http://tcm.lab/test-runs/332), [local 393](http://localhost:18100/test-runs/393); 0 PASS / 1 FAIL / 0 SKIP.
- 05 / REQ-FAITA-MAP-INIT: [production 333](http://tcm.lab/test-runs/333), [local 394](http://localhost:18100/test-runs/394); 0 PASS / 1 FAIL / 0 SKIP.
- 05 / REQ-FAITA-MAP-AMMO: [production 334](http://tcm.lab/test-runs/334), [local 395](http://localhost:18100/test-runs/395); 0 PASS / 1 FAIL / 0 SKIP.
- 06 / REQ-FAITA-MAP-AMMO: [production 335](http://tcm.lab/test-runs/335), [local 396](http://localhost:18100/test-runs/396); 0 PASS / 1 FAIL / 0 SKIP.
