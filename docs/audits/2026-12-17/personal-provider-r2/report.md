# «Особисте» при отриманні майна — повторна перевірка

**Продукт: усі 7 AC PASS на dev; дефектів у виконаному scope не виявлено.**
**Статус роботи агента: завершено.** Усі перевірки scope виконані, cleanup та синхронізація обох TCM підтверджені.

Запит 2026-12-17: додати бейдж/кнопку «Особисте» у «Джерело постачання».
Застосовано test-feature; повторно використовуються наявні runnable API/UI
тести без дублювання. Середовище ERP — dev:
`https://dev.cukerochka.sbs`, API `https://dev.cukerochka.sbs/server`.

## AC → TC → метод → результат

До запуску всі перевірки були заплановані; нижче фактичні результати
TestNG/Allure та повторних GET. [Докази кожного TC і 5 UI-скріншотів](personal-provider-20261217-dev-r2-evidence.md).
Префікс TC — `TC-EQU-PERSONAL-`.

| AC | TC / метод | Перевірка | Результат |
|---|---|---|---|
| AC-01 | UI-001 / selectsPersonalIndependentlyAndPersistsAfterReload | Кнопка, стан вибору, перемикання, незалежні позиції | PASS: UI дії й PNG |
| AC-02 | API-001 / personalAndExistingSourcePersistIndependently; UI-001 | PERSONAL count=2 + GOVERNMENT, GET та картка після reload, ізоляція | PASS: збережено джерела, GET і картка після reload |
| AC-03 | UI-002 / receivesPersonalKitAndAllParts | UI отримання комплекту, GET kit і трьох складових | PASS: 201, kit і 3 parts PERSONAL, правильні kitId/location, унікальні номери |
| AC-04 | API-002 / missingOrUnknownSourceRejectsWholeReceipt; API-003 / personalDoesNotBypassLocationPermissions; UI-001 | null/unknown, обов'язковість, scoped owner у чужій локації, атомарна відмова | PASS: обидва invalid rows 400, немає нового майна; чужа локація недоступна; UI save disabled без джерела |
| AC-05 | API-004 / concurrentPersonalReceiptsKeepUniqueNumbers | Один спільний ручний номер, 201 + 400/409 зі зрозумілою причиною | PASS: 409 + 201, пояснення зайнятого номера; HTTP overlap 310.3345 мс; майно 1→2, отримання 1→2 |
| AC-06 | API-005 / rejectedConcurrentReceiptRollsBackAllPositions | Повний rollback включно з вільною попередньою позицією, точний GET та ізоляція | PASS: 409 + 201, HTTP overlap 392.9688 мс; майно 1→3, отримання 1→2; лише 2 позиції переможця, відсутні моделі/позиції відхиленого запиту |
| AC-07 | API-006 / concurrentDistinctManualNumbersPersistIndependently; API-007 / concurrentAutomaticNumbersRemainUnique | Різні ручні й автоматичні номери, точні незалежні дані | PASS: 201 + 201 в обох сценаріях, без дублів; HTTP overlap 343.2328 / 370.3971 мс; майно 1→3, отримання 1→3; контроль незмінний |

Суміжна регресія включена до підтримуваного `equipment-provider` suite:
чинні джерела, комплекти, валідація, location RBAC, унікальність номерів.
Повна ERP-регресія, експорт, фільтри та редагування джерела поза запитом.
Ризик перегонів є через генерацію інвентарних номерів; перевіряються
конкурентні HTTP із прогрітими клієнтами та barrier. HTTP overlap не доводить
перекриття транзакцій БД. Усі локації динамічні, arrange через ADMIN,
рольові дії через створеного scoped owner. Cleanup лише власних ID;
загальний sweep вимкнений.

## Актуальність SUT

Forgejo fetch обох репозиторіїв успішний після sandbox escalation.
Обидва checkout мають незбережені сторонні зміни, тому не оновлювалися.
Читання через git show/git grep `forgejo/develop`; продуктовий код не редагувався.
Локальні develop відстають від Forgejo: backend 478, frontend 581 коміт;
локальних комітів develop поза отриманим ref немає.
[Прочитані фрагменти реалізації](source-contract.md): ProviderPicker має radio/aria-checked;
PERSONAL відповідає «Особисте»; useEquipmentCreate надсилає items[].provider та
kits[].provider у реальному multipart. EquipmentReceiptFacade.receive транзакційний;
provider комплекту передається всім складовим. Висновок про dev базується на
фактичному прогоні, а не лише коді.

| SUT | Forgejo URL | Checkout branch / HEAD | Отримана та прочитана ревізія |
|---|---|---|---|
| Backend | https://forgejo.faita.army/CandyShop/candyshop-backend.git | codex/planerka / 6a68b563ff5365ac38b79e34ad2c56f1e898ae7b | ce3be478a26e9ed2bab044d93a2235bd7d3aa00c |
| Frontend | https://forgejo.faita.army/CandyShop/candyshop-frontend.git | codex/planerka / 06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9 | 5a59a6f972e75f7e4e5c1710197644422079fe25 |

## Виконання, cleanup та TCM

| Прогін | PASS | FAIL | SKIP | Configuration failures/skips |
|---|---:|---:|---:|---:|
| personal-provider-20261217-dev-r2 | 10 | 0 | 0 | 0 |
| personal-provider-20261217-framework-r2 | 193 | 0 | 0 | 0 |

10 TestNG invocations відповідають 9 TCM-кейсам: API-002 має два data rows.
Обидва процеси Maven завершилися з exit code 0. Запущено підтримуваний
`equipment-provider` suite без тимчасових suite XML та без виключень компіляції.
Наявні тести повторно використані; нових дублюючих тестів не додавали.
Фактичний endpoint і SHA256 виконаних джерел: [контекст](execution-context.md).
Framework: [193 PASS і RegressionSuiteCompletenessTest PASS](framework-evidence.md).

Тести: [PersonalProviderApiTest](../../../../src/test/java/com/erp/tests/functional/equipment/PersonalProviderApiTest.java),
[PersonalProviderUiTest](../../../../src/test/java/com/erp/tests/ui/PersonalProviderUiTest.java),
[fixture](../../../../src/main/java/com/erp/fixtures/PersonalProviderFixture.java),
[suite](../../../../src/test/resources/suites/equipment-provider.xml).
Обидва класи включені до regression, UI-клас також до ui.

**Cleanup 10/10 PASS**: власні отримання й одиниці видалені, GET одиниць 404;
моделі/шаблон архівовані; 20 ресурсів і 5 динамічних користувачів деактивовані;
30 catalog локацій і 10 service локацій архівовані з GET active=false.
Загальний sweep вимкнений; сторонні дані не прибирались.
[TestNG/configuration та cleanup readback](cleanup-summary.md).
Для service локацій перевірка GET active=false виконується в cleanup-коді;
в окремому підсумку 30 записів Cleanup storage — catalog локації.

MCP endpoints у конфігурації застарілі: localhost:8100 та tcm.lab.
Для TCM використовуються AI API production `http://tcm.local` і stage
`http://localhost:18100`, project 1. Production TCM не є production ERP.
Вимога, 7 AC та 9 runnable кейсів оновлені без дублів; тексти, зв'язки й
automation IDs повторно прочитані та звірені в обох середовищах:
[production definitions](tcm-production-definitions.md), [stage definitions](tcm-stage-definitions.md).

| Артефакт | Production TCM | Stage TCM |
|---|---|---|
| Вимога і 7 AC | [231](http://tcm.local/features/231) | [161](http://localhost:18100/features/161) |
| TC-EQU-PERSONAL-API-001 | [2918](http://tcm.local/test-cases/2918) | [1852](http://localhost:18100/test-cases/1852) |
| TC-EQU-PERSONAL-API-002 | [2919](http://tcm.local/test-cases/2919) | [1853](http://localhost:18100/test-cases/1853) |
| TC-EQU-PERSONAL-API-003 | [2920](http://tcm.local/test-cases/2920) | [1854](http://localhost:18100/test-cases/1854) |
| TC-EQU-PERSONAL-API-004 | [2921](http://tcm.local/test-cases/2921) | [1855](http://localhost:18100/test-cases/1855) |
| TC-EQU-PERSONAL-API-005 | [2962](http://tcm.local/test-cases/2962) | [1900](http://localhost:18100/test-cases/1900) |
| TC-EQU-PERSONAL-API-006 | [2963](http://tcm.local/test-cases/2963) | [1901](http://localhost:18100/test-cases/1901) |
| TC-EQU-PERSONAL-API-007 | [2964](http://tcm.local/test-cases/2964) | [1902](http://localhost:18100/test-cases/1902) |
| TC-EQU-PERSONAL-UI-001 | [2922](http://tcm.local/test-cases/2922) | [1856](http://localhost:18100/test-cases/1856) |
| TC-EQU-PERSONAL-UI-002 | [2923](http://tcm.local/test-cases/2923) | [1857](http://localhost:18100/test-cases/1857) |
| Новий dev-прогін, 9 PASS кейсів | [715](http://tcm.local/test-runs/715) | [387](http://localhost:18100/test-runs/387) |

Результати опубліковані та повторно прочитані: [production](personal-provider-20261217-dev-r2-20261217-tcm-production-run.md), [stage](personal-provider-20261217-dev-r2-20261217-tcm-stage-run.md).
Звірені 9/9 matched, environment=dev, усі item statuses та executionStatus кейсів PASS.
Історичні прогони збережено. Повторна публікація цього виконання використовує
стабільний remoteRunId `personal-provider-20261217-dev-r2-20261217`.
