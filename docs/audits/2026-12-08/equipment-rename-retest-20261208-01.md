# «Обладнання» → «Майно»: ретест 08.12.2026

> Уточнення після прогону: 08.12.2026 користувач прийняв розміщення
> «Майно → Моделі майна» як вимогу. Описаний нижче FAIL AC-03 є
> історичним результатом за попереднім контрактом, а не відкритим дефектом.
> [Нове погоджене виконання](equipment-rename-approved-navigation-20261208-02.md).

## Висновок

Обидва запитані ретести **PASS**: AC-06 (колонка XLSX) і AC-07 (каталог прав).
Прогін підтримуваного suite: **15 PASS / 1 FAIL / 0 SKIP**, configuration failures **0**.
Фіча: 7 PASS / 1 FAIL; суміжна підказка: 8 PASS. Framework: **191 PASS / 0 FAIL / 0 SKIP**;
`RegressionSuiteCompletenessTest#allRunnableErpTestsAreRegisteredInRegressionSuite` — PASS.

Попередні два дефекти від 07.12 на dev більше не відтворюються. Зберігається
окрема розбіжність із чинним AC-03 щодо навігації до моделей; повну фічу
не оголошено зеленою. За AC: 6 PASS / 1 FAIL (один із двох TC AC-03 не пройшов).

## Scope і контракт

Прямий запит користувача: повторно перевірити колонку «Майно» у файлі
«Історія операцій → Майно → Експорт» (AC-06) та нові назви каталогу прав
`GET /server/api/v1/access/catalog` (AC-07).
Очікування: модуль «Майно», право `equipment.read` — «Переглядати майно»;
системні назви й описи без старого терміна. Технічні ключі збережені.

ERP dev: https://dev.cukerochka.sbs, API https://dev.cukerochka.sbs/server/api/v1.
Авторизація через чинний Playwright login; ADMIN, для суміжної підказки також
динамічний PRIMARY_LOCATION_OWNER. Дані створюються fixtures, усі локації — динамічні.

Заплановано підтримуваний suite `equipment-terminology`: 8 TC фічі + 8 TC
суміжної підказки. Додатково `framework` із RegressionSuiteCompletenessTest.
Перегони не потрібні: читання системних назв не змінює спільні залишки,
резерви або нумерацію. Повна ERP/RBAC-регресія та виробниче обладнання
`/planning/equipment` поза цим scope; очікування для нього не змінюються.

## Джерела SUT

Обидва `git fetch forgejo` успішні. Робочі дерева містять сторонні зміни:
checkout/merge не виконувались; контракт прочитано через `git show` і `git grep`
саме з отриманого `forgejo/develop`.

- Backend: https://forgejo.faita.army/CandyShop/candyshop-backend.git;
  робоча гілка `codex/planerka`, HEAD `6a68b563ff5365ac38b79e34ad2c56f1e898ae7b`;
  локальна develop `eee9e8ca9b1d5ddb8ca1730bfe1d551e9bf1c22a`, 0 локальних / 408 віддалених комітів;
  отримана й прочитана ревізія `03b4964db660f125e89112722c4b6d9f7351adf8`.
  `PermissionCatalog.java`: `M_EQUIPMENT=Майно`, `EQUIPMENT_READ=Переглядати майно`.
- Frontend: https://forgejo.faita.army/CandyShop/candyshop-frontend.git;
  робоча гілка `codex/planerka`, HEAD `06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9`;
  локальна develop `3d7bbc089eb320b8918e7a43f79492023f13a836`, 0 локальних / 513 віддалених комітів;
  отримана й прочитана ревізія `e37a719497e0212d0f1805b6521f1d4abd10cb96`.
  `OperationHistoryPage.tsx#exportEquipmentHistory` передає
  `parentStorageId`, `fromDate`, `toDate` до `equipmentHistoryApi.exportByPeriod`;
  `EquipmentRelocationTable.tsx` має заголовок «Майно».

Локальний код не є доказом розгортання: висновок про dev робиться за прогоном.

## AC → TC → автотест → результат

- AC-01 → TC-EQU-NAME-UI-001 → `sidebarAndListUsePropertyNameAndKeepRoute` — PASS.
- AC-02 → TC-EQU-NAME-UI-002 → `createFormAdviceAndCancellationUsePropertyName` — PASS.
- AC-03 → TC-EQU-NAME-UI-003/004 → `categoriesTabUsesPropertyName` — PASS;
  `resourceDictionaryPropertyTabKeepsModelRoute` — FAIL: вкладки «Майно» на `/resources` немає.
- AC-04 → TC-EQU-NAME-UI-005 → `operationHistoryUsesPropertyTabAndPreservesData` — PASS.
- AC-05 → TC-EQU-NAME-UI-006 → `assignmentSendAndReturnDialogsUsePropertyNameWithoutSaving` — PASS.
- AC-06 → TC-EQU-NAME-UI-007 → `historyExportUsesPropertyColumnAndPreservesOwnRecord`:
  PASS: реальна UI-кнопка, download, читання XLSX, власний запис і системна колонка.
- AC-07 → TC-EQU-NAME-API-001 → `accessCatalogUsesPropertyNameForEquipmentPermissions`:
  PASS: точні module/read name, відсутність старого терміна, ключі й унікальність.

UI: [EquipmentTerminologyUiTest](../../../src/test/java/com/erp/tests/ui/EquipmentTerminologyUiTest.java).
API: [EquipmentTerminologyApiTest](../../../src/test/java/com/erp/tests/functional/equipment/EquipmentTerminologyApiTest.java).
Класи вже зареєстровані у `equipment`, `ui` (UI) та `regression`.
Assert очікуваного контракту збережений; SUT не редагувався.

## Виконання та докази

Run ID `equipment-rename-retest-20261208-01`; Java 21; suite `equipment-terminology`.
Окремий output `target/equipment-rename-retest-20261208-01`.
`tcm.outbox.only=true`: listener накопичує фактичні результати, після виконання
вони імпортуються окремо в обидва TCM. `suite.artifact.sweep=false` обмежує
cleanup даними поточного прогону; tracked cleanup fixtures залишається увімкненим.

- [Фактичні результати](equipment-rename-retest-20261208-01-results.json),
  [TestNG](equipment-rename-retest-20261208-01-evidence/testng-results.xml),
  [framework TestNG](equipment-rename-retest-20261208-01-evidence/framework-testng-results.xml).
- [Завантажений XLSX](equipment-rename-retest-20261208-01-evidence/0053c4bb-54e2-44f2-a187-3d6f01e26234-attachment.xlsx):
  заголовки «Дата; Майно; Склад/локація; Тип операції; Повідомлення; Коментар; Номер накладної»;
  власний запис `eqcomment-73a0481f available` збережений.
- [Каталог прав: сім релевантних записів](equipment-rename-retest-20261208-01-evidence/access-catalog-property.json):
  `module=Майно`, `equipment.read.name=Переглядати майно`, старий термін відсутній.
- [Скріншот розбіжності навігації](equipment-rename-retest-20261208-01-evidence/326aec99-5f0f-4beb-acc5-c6c9d7f7e18b-attachment.png).

`cleanupOwnedWorkspace` і `globalTeardown` — PASS. Власні одиниці 3408/3409/3410
списано, отримання видалено, GET одиниць — 404; моделі 1674/1675/1676 архівовано
з повторним читанням; співробітника й категорію видалено. Локації
15826/15827/15828/15829 архівовано, повторний GET підтвердив `active=false`.
[Cleanup manifest](equipment-rename-retest-20261208-01-evidence/bb76848f-9886-43b5-adef-27e826d4b7bd-attachment.txt)
містить `errors=0`. Suite також відкликав власний grant 6677 і деактивував
динамічного користувача; глобальний cleanup завершився без помилок.

## Окрема розбіжність AC-03

Назва: у довідниках ресурсів відсутня передбачена AC-03 вкладка «Майно».

Кроки: ADMIN → `/resources` → спробувати відкрити вкладку «Майно».
Expected: вкладка видима й відкриває `/equipment-models` за чинним REQ-EQU-NAME/AC-03.
Actual: вкладка відсутня; TC-EQU-NAME-UI-004 завершується timeout через 30 секунд.
Screenshot і TestNG вище доводять відсутність вкладки, а не збій авторизації.
Вплив: попередній шлях до моделей із довідників ресурсів недоступний.

Свіжий `sidebarItems.ts` свідомо розміщує `/equipment-models` як «Моделі майна»
у `equipmentGroup`. Це пояснює фактичну навігацію, проте не скасовує чинний
бізнес-контракт. AC і assert не переписувались під реалізацію. Для зміни
цього очікування потрібне окреме погодження нової навігації; це не блокує
висновок PASS щодо двох запитаних виправлень. Незмінний FAIL не повторювався.

## TCM

Фактична конфігурація MCP застаріла: `tcm-ai-prod=http://tcm.lab`,
`tcm-ai=http://localhost:8100`. Застосовано AI API за потрібними адресами
`http://tcm.local` і `http://localhost:18100`, project 1, відповідні токени
не виводились. До прогону оновлено існуючі REQ-EQU-NAME, 7 AC і 8 кейсів;
повторним читанням підтверджено документацію та зв'язки автоматизації.
Історичні результати 07.12 збережено.

- [Production requirement](http://tcm.local/features/215), [sync/readback](equipment-rename-retest-prod-sync.json).
- [Stage requirement](http://localhost:18100/features/143), [sync/readback](equipment-rename-retest-stage-sync.json).

Результати цього виконання синхронізовано без зміни історії 07.12:

- Production: [REQ-EQU-NAME, прогін 538](http://tcm.local/test-runs/538) —
  7 PASS / 1 FAIL; [REQ-EQU-HINT, прогін 539](http://tcm.local/test-runs/539) — 8 PASS.
  [Повний readback прогонів і кейсів](equipment-rename-retest-prod-runs.json).
- Stage: [REQ-EQU-NAME, прогін 239](http://localhost:18100/test-runs/239) —
  7 PASS / 1 FAIL; [REQ-EQU-HINT, прогін 240](http://localhost:18100/test-runs/240) — 8 PASS.
  [Повний readback прогонів і кейсів](equipment-rename-retest-stage-runs.json).

У кожному TCM: 16 результатів збігаються з TestNG; по 8 результатів кожної
фічі matched, unmatched/outOfScope порожні. Повторно прочитані статуси
кейсів та automation links. Два запитані кейси — PASS в обох TCM,
TC-EQU-NAME-UI-004 — FAIL. Однакові remoteRunId повторної доставки
оновлюють саме ці прогони. ERP-середовище результатів скрізь `dev`.

## Статус роботи

Роботу агента за запитаним scope завершено: обидва ретести виконані,
суміжна регресія та framework перевірені, докази збережені,
cleanup і синхронізація двох TCM підтверджені.
Стан продукту: обидва запитані виправлення працюють; чинний AC-03 має
окрему розбіжність навігації. Неперевірених дій у scope двох ретестів немає.
