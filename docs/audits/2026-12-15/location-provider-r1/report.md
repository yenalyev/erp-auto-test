# Джерело постачання локації — dev, location-provider-r1

Дата: 2026-12-15, Europe/Kyiv. Фінальний dev-прогін: **8 PASS / 0 FAIL / 0 SKIP**.
Статус роботи агента: **завершено** у погодженому scope.
Оцінка продукту: у погодженому scope 6 AC дефектів не виявлено.
Контракт: [REQ-LOC-PROVIDER](../../../REQ-LOC-PROVIDER.md).
Уточнення користувача: наявне «Джерело постачання» є запитаним полем.

## Середовище та джерела

ERP frontend: https://dev.cukerochka.sbs ; backend:
https://dev.cukerochka.sbs/server . Незалогінений GET users/me → 401,
доступність підтверджена поза sandbox. Production ERP не використовувався.

| SUT | Forgejo URL | Гілка/HEAD робочого дерева | Отриманий і прочитаний develop | Оновлення |
|---|---|---|---|---|
| Backend | https://forgejo.faita.army/CandyShop/candyshop-backend.git | codex/planerka, 6a68b563ff5365ac38b79e34ad2c56f1e898ae7b | f41fd163a4e5dd2d10cc02989afe71e2739ce0cf | fetch forgejo PASS; дерево брудне, checkout не змінено; HEAD має 3 коміти поза develop, develop — 500 поза HEAD |
| Frontend | https://forgejo.faita.army/CandyShop/candyshop-frontend.git | codex/planerka, 06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9 | 01281d414d9293bfe46fb7c00d84322896fa9e80 | fetch forgejo PASS; дерево брудне, checkout не змінено; HEAD має 4 коміти поза develop, develop — 611 поза HEAD |

Читання через git show/grep forgejo/develop: StorageRequest/Response,
EquipmentProvider, StorageController, StorageService, StorageUpdatePage,
StorageForm, StorageInfoCard, storage-columns, типи API й Select Clear.
Код не доводить розгортання. Локальна develop не має власних комітів поза
Forgejo; робочі зміни та локальні гілки збережені.

Локальні develop: backend `eee9e8ca9b1d5ddb8ca1730bfe1d551e9bf1c22a`
(0 власних / 459 вхідних комітів), frontend
`3d7bbc089eb320b8918e7a43f79492023f13a836` (0 / 570).

Framework: **191 PASS / 0 FAIL / 0 SKIP**, включно з
`RegressionSuiteCompletenessTest.allRunnableErpTestsAreRegisteredInRegressionSuite`.
[Перелік результатів](framework-r1.md). Початкова спроба у sandbox не
дійшла до тестів через заборону запису Maven cache; фактичний успішний
прогін виконано поза sandbox офлайн (`mvn -o test -Dsuite=framework`).

Після всіх виправлень framework запущено повторно: **191 PASS / 0 FAIL /
0 SKIP**, `RegressionSuiteCompletenessTest` PASS.
[Фінальні результати framework](framework-final.md).

## AC → кейс → виконуваний метод → результат

| AC | TC-LOC-PROVIDER-… | Автотест | Фактичний результат r3 та доказ |
|---|---|---|---|
| 01 | API-001 | StorageProviderApiTest.optionalCreateAndRead | PASS — POST без ключа, null, GOVERNMENT/ARSENAL; GET та filtered list; isolation |
| 02 | UI-001 | StorageProviderUiTest.adminEditsAndClearsWithReload | PASS — МОУ → АРСЕНАЛ → Clear; Save/GET/reopen/reload; 6 ключових PNG |
| 03 | API-002 | StorageProviderApiTest.updateClearAndPreserveMetadata | PASS — зміна й null, alias через shared DTO factory; повний payload решти полів незмінний |
| 03 | API-005 | StorageProviderApiTest.archiveAndUnarchivePreserveProvider | PASS — GET active false/true, provider та метадані збережено |
| 03 | UI-002 | StorageProviderUiTest.cancelDoesNotPersistProvider | PASS — ARSENAL без Save → Cancel → МОУ; точний persisted snapshot; PNG |
| 04 | API-004 | StorageProviderApiTest.readerAndAnonymousCannotEdit | PASS — scoped reader GET 200; PUT 403, anonymous 401/403; target/parent/control без змін |
| 05 | API-003 | StorageProviderApiTest.unknownProviderCannotMutate | PASS — UNKNOWN_PROVIDER та government → 400; target/parent/control без змін |
| 06 | API-006 | StorageProviderApiTest.concurrentSavesPersistWholePayload | PASS — реальне клієнтське перекриття, обидва PUT 200; persisted snapshot одного успішного payload, control без змін |

Для всіх рядків: [фактичні TestNG/Allure результати та cleanup](location-provider-dev-20261215-r3-execution.md),
[10 PNG ключових і фінальних UI-станів](location-provider-dev-20261215-r3-screenshots.md).
Результати підтверджують наведені сценарії, а не вичерпну матрицю всіх
можливих значень, типів локації та ролей.

Автотести: [API](../../../../src/test/java/com/erp/tests/functional/storage/StorageProviderApiTest.java),
[UI](../../../../src/test/java/com/erp/tests/ui/StorageProviderUiTest.java),
[fixtures](../../../../src/main/java/com/erp/fixtures/StorageProviderFixture.java),
[Page Object](../../../../src/main/java/com/erp/pages/StorageProviderPage.java).

Підтримуваний suite: location-provider; API включено у functional,
UI у ui, обидва класи у regression. Framework suite та
RegressionSuiteCompletenessTest обов'язкові після змін.
Суміжна регресія в suite: metadata/relation/parent/features, редагування alias,
archive/unarchive, відхилені зміни, Cancel, parent/control isolation.

## Межі

Перегони: два повні PUT зі спільного snapshot; barrier, прогріта авторизація,
часи nanoTime, перевірка перекриття й цілого успішного payload.
Це не доказ одночасності транзакцій БД і не контракт merge stale PUT.
Повний закритий довідник фондів користувач не визначав; окремий літерал
FUND не вигадувався. Перевіряються явні приклади МОУ та Арсенал.

## Cleanup і TCM

Cleanup **PASS**: у r3 всі 28 ID із успішних власних POST архівовані,
GET `active=false` для кожного є в самому прогоні; configuration failures/skips=0.
Тестовий reader і grants прибрані чинною UserFixture. Разом r1/r2/r3 —
84 власні локації з підтвердженим GET, 3 тестові reader-користувачі.
Сторонні дані не прибиралися; recovery-мутації не знадобилися.
Додатковий [фінальний read-only GET](omitted-cleanup-readback.md) підтвердив
для кожного з 3 власних users `enabled=false` та `activeGrants=0`.

TCM production http://tcm.local, stage http://localhost:18100, project 1.
Конектори в config вказують старі endpoint tcm.lab та localhost:8100;
використано AI API точних потрібних адрес із токенами відповідного середовища.
Пошук «Приналежність» знайшов лише іншу фічу REQ-REM-COL (Excel),
«Джерело постачання» — жодного кейса; provider — лише кейси обладнання.
Створено окрему REQ-LOC-PROVIDER без дублювання цих вимог.
Readback evidence вимог/кейcів зберігається поруч у tcm-*-records.md.

Вимога й 6 AC: [production REQ-LOC-PROVIDER](http://tcm.local/features/223),
[stage REQ-LOC-PROVIDER](http://localhost:18100/features/154).
Кейси зі стабільними TC-LOC-PROVIDER ID:

| Кейс | Production TCM | Stage TCM |
|---|---|---|
| API-001 | [2784](http://tcm.local/test-cases/2784) | [1725](http://localhost:18100/test-cases/1725) |
| API-002 | [2785](http://tcm.local/test-cases/2785) | [1726](http://localhost:18100/test-cases/1726) |
| API-003 | [2786](http://tcm.local/test-cases/2786) | [1727](http://localhost:18100/test-cases/1727) |
| API-004 | [2787](http://tcm.local/test-cases/2787) | [1728](http://localhost:18100/test-cases/1728) |
| API-005 | [2788](http://tcm.local/test-cases/2788) | [1729](http://localhost:18100/test-cases/1729) |
| API-006 | [2789](http://tcm.local/test-cases/2789) | [1730](http://localhost:18100/test-cases/1730) |
| UI-001 | [2790](http://tcm.local/test-cases/2790) | [1731](http://localhost:18100/test-cases/1731) |
| UI-002 | [2791](http://tcm.local/test-cases/2791) | [1732](http://localhost:18100/test-cases/1732) |

[Production readback](tcm-production-records.md), [stage readback](tcm-stage-records.md).

Фінальний окремий прогін `location-provider-dev-20261215-r3`, ERP environment=dev:
[production TCM №600](http://tcm.local/test-runs/600),
[stage TCM №278](http://localhost:18100/test-runs/278).
В обох зіставлено всі 8 результатів; прогін та актуальні статуси кожного
кейса повторно прочитані й дорівнюють PASS.
[Production import/readback](location-provider-dev-20261215-r3-tcm-production.md),
[stage import/readback](location-provider-dev-20261215-r3-tcm-stage.md).
Історичні прогони r1/r2 збережені окремо.

Повна ERP-регресія не запускалась: зміна тестових DTO/factory/schema та
ізольоване поле локації перевірені domain suite із суміжними сценаріями,
базовою інфраструктурою та перевіркою повноти regression suite.

Фактичний runner: `mvn -o test -Denv=dev -Dsuite=location-provider
-Dtcm.enabled=false -Dgoogle.sheets.enabled=false -Dsuite.artifact.sweep=false
-Duse.database=false`, з окремими reports/Allure каталогами для r1/r2/r3.
Вбудовану публікацію вимкнено; точні результати імпортовано скриптом
`scripts/sync_tcm_location_provider.py` у два явні TCM endpoint.
Секрети не входять до звіту чи збережених доказів; копіювалися лише
статуси, безпечні ID/cleanup-поля, інтервали перегонів і PNG.

## Історія прогонів та виправлення автоматизації

- **r1: 7 PASS / 1 FAIL / 0 SKIP**, configuration failures/skips=0.
  UI-001 зупинився на getByRole(Clear): Radix Select.Icon має aria-hidden,
  хоча хрестик видимий. Виправлено тільки тестовий селектор на явний
  `[aria-label='Clear']`, звичайний Playwright click із перевіркою actionability.
  Assert збереження й очищення не змінено. [Результати](location-provider-dev-20261215-r1-execution.md),
  [PNG](location-provider-dev-20261215-r1-screenshots.md).
  TCM: [production 598](http://tcm.local/test-runs/598),
  [stage 276](http://localhost:18100/test-runs/276), обидва readback PASS.
- **r2: 7 PASS / 1 FAIL / 0 SKIP**, configuration failures/skips=0.
  UI-001 PASS включно з очищенням. API-004 отримав різний `milInfo`
  контрольної локації: null → view із тим самим ID/назвою; жодне збережене
  поле, `provider`, `updatedAt` чи `updatedBy` не змінилося.
  Причина помилки тесту: snapshot до готовності read model. У прочитаній
  Forgejo ревізії `StorageFacade.getById` додає milInfo із
  `StorageHierarchyHolder.findStorageViewBy`, а `onNewStorageCreated`
  має `@Async @TransactionalEventListener` і заповнює cache.
  У r3 prepare очікує milInfo із правильним ID для parent/target/control
  перед початковими snapshot; exact-state asserts збережено повністю.
  [Результати](location-provider-dev-20261215-r2-execution.md),
  [PNG](location-provider-dev-20261215-r2-screenshots.md).
  TCM: [production 599](http://tcm.local/test-runs/599),
  [stage 277](http://localhost:18100/test-runs/277).

У r1 та r2 власні локації (по **28**) архівовані. Для двох raw POST
без provider cleanup був виконаний, але fixture не додала ID до свого
контрольного GET-списку; додано `trackCreated` і
[окремо підтверджено GET](omitted-cleanup-readback.md) `active=false`
для 16565 та 16593. Решта по 27 GET readback є у відповідних Allure-прогонах;
зібраний evidence перевіряє всі 28 успішних POST ID кожного виконання.
Зовнішніх змін чи повторної архівації для цих двох ID не було.
