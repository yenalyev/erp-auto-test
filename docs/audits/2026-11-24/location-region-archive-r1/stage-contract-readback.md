# stage-contract-readback

```json
{
  "endpoint": "http://localhost:18100",
  "feature": {
    "id": 197,
    "featureId": "REQ-LOC-REGION-ARCHIVE",
    "title": "Регіони локації та перевірки перед ручним архівуванням",
    "description": "Усі ролі регіонів у картці, контрольоване архівування, атомарні відмови, історія та права. Відкриті А–Д не погоджені.",
    "documentation": "# REQ-LOC-REGION-ARCHIVE — Регіони локації та ручне архівування\n\nДжерело: AC користувача від 24.11.2026; уточнення: остаточних рішень А–Д немає, оглянути реалізацію. Середовище перевірки — ERP dev, https://dev.cukerochka.sbs, backend /server. Production ERP не використовується.\n\n## Погоджений контракт\n\n- **AC-01:** Картка показує всі регіони локації з режимом і ролями MEMBER (отримує доступ), LOCATION (видима учасникам), RECIPIENT (доставка); кілька ролей одного регіону об'єднані в один рядок. Назва веде на регіон.\n- **AC-02:** За відсутності регіонів видно «Локація не входить до жодного регіону». Список присутній також в архівованій картці.\n- **AC-03:** Кожне ручне архівування зі списку, ієрархії та обох сторінок закриття точки вильоту показує поточні регіони з ролями до зміни даних. «Скасувати» нічого не змінює.\n- **AC-04:** «Прибрати й архівувати» архівує локацію та прибирає MEMBER і LOCATION з усіх регіонів; чужі учасники, локації й одержувачі не змінюються. Поведінка RECIPIENT лишається відкритим питанням А.\n- **AC-05:** «Архівувати без змін у регіонах» архівує локацію без зміни регіональних зв'язків. Без регіонів поточне архівування зберігається.\n- **AC-06:** Залишки блокують архівування повідомленням «Видалення не можливе через наявні не нульові залишки ресурсів: …»; активні дочірні локації — «Видалення не можливе - існують активні дочірні локації». За відмови регіони та дані локації не змінюються.\n- **AC-07:** Прибирання з регіонів відображене в історії змін кожного зачепленого регіону.\n- **AC-08:** Розархівування не повертає зв'язки, прибрані під час архівування; повторне додавання виконує адміністратор.\n- **AC-09:** Без «Довідник локацій: редагувати» не можна архівувати або прибирати з регіонів. Читач картки бачить регіони без можливості змінювати список.\n- **AC-10:** Перед архівуванням локації з регіонами показане точне запитання «Локація входить до регіонів. Прибрати її з них?» та дії «Прибрати й архівувати», «Архівувати без змін у регіонах», «Скасувати».\n\n## Межі та відкриті питання\n\nА: блокування одержувача не погоджене. Б: збереження історичних назв у документах не погоджене. В: автоматичне архівування з Файти не погоджене. Г: напрямок прямого доступу потребує окремої продуктової перевірки; зміна «Доступ до» поза scope. Д: вибір окремих регіонів не погоджений. Ці пропозиції не перетворені на AC або PASS.\n\nОглянута реалізація: DELETE з `regionUnenrollmentScope=KEEP_ALL|UNENROLL_ALL`, за замовчуванням KEEP_ALL; UNENROLL_ALL прибирає лише MEMBER/LOCATION. UI попереджає, що одержувач лишається; використовує радіовибір «Залишити в регіонах» / «Виключити з усіх регіонів» та кнопку «Архівувати». Це доказ реалізації, не зміна погоджених текстів AC-10. Картка також містить додавання/виключення регіонів для уповноваженого адміністратора: розширення реалізації поза запитаним scope.\n\nПерегони: два архівування учасників спільного регіону можуть втратити чужий зв'язок. Заплановано реальний паралельний сценарій із barrier, прогрівом авторизації, інтервалами клієнтських запитів та GET контрольних зв'язків. Перекриття клієнтів не доводить одночасність транзакцій БД. Конкурентне додавання нової ролі під час архівування — окрема непокрита межа.\n\n## Автоматизовані сценарії та трасування\n\nУсі методи runnable; підтримувані suites: `location-region-archive`, `storage-regions`, `regression`. Для UI також `ui`. До прогону статус усіх сценаріїв — заплановано; фактичні результати та докази додаються у звіт окремого прогону.\n\n- **TC-LRA-API-001 [AC-01]:** `StorageRegionArchiveTest#allRolesAreDeduplicatedAndPaginated` — динамічні регіони, три ролі в одному рядку, режими FULL_ACCESS/REGIONS, три сторінки size=1, сторонній регіон виключено.\n- **TC-LRA-API-002 [AC-04, AC-07, AC-08]:** `StorageRegionArchiveTest#unenrollAllIsPersistedAuditedAndNotRestored` — реальний DELETE UNENROLL_ALL, GET локації та ролей, історія обох регіонів, unarchive і повторне читання. Контрольні зв'язки збережено.\n- **TC-LRA-API-003 [AC-05, AC-02]:** `StorageRegionArchiveTest#explicitAndDefaultKeepPreserveArchivedMemberships` — KEEP_ALL і legacy без query; GET усіх зв'язків архівованої локації без змін.\n- **TC-LRA-API-004 [AC-06]:** `StorageRegionArchiveTest#activeChildBlocksArchiveWithoutChangingRegions` — власна активна дитина, відмова 400, точне повідомлення, незмінність регіонів та активності.\n- **TC-LRA-API-005 [AC-06]:** `StorageRegionArchiveTest#stockBlocksArchiveWithoutChangingRegions` — власний ресурс із залишком 3, відмова 400, точне повідомлення, snapshot залишків і регіонів незмінний.\n- **TC-LRA-API-006 [AC-09]:** `StorageRegionArchiveTest#readerCanReadButCannotArchiveOrUnenroll` — окремий actor locations.view + LOCATION location.read на target без locations.manage, GET дозволений, обидва DELETE і пряме прибирання MEMBER заборонені, стан незмінний.\n- **TC-LRA-API-007 [AC-05]:** `StorageRegionArchiveTest#noRegionsArchivesNormally` — порожня динамічна локація архівується без нового query-параметра.\n- **TC-LRA-API-008 [AC-04]:** `StorageRegionArchiveTest#concurrentArchivesDoNotLoseUnrelatedMemberships` — дві локації спільного регіону архівуються конкурентно; контрольний MEMBER/LOCATION/RECIPIENT збережений.\n- **TC-LRA-UI-001 [AC-01]:** `StorageRegionArchiveUiTest#cardShowsMergedRolesModeAndNavigableRegion` — реальна картка, три ролі, режим у title, один рядок на регіон, клік на назву й URL регіону.\n- **TC-LRA-UI-002 [AC-02]:** `StorageRegionArchiveUiTest#emptyAndArchivedCardsKeepRegionSection` — точний порожній стан; архівована картка з двома регіонами й ролями.\n- **TC-LRA-UI-003 [AC-03]:** `StorageRegionArchiveUiTest#everyManualEntryShowsRegionsAndCancelDoesNotMutate` — п'ять входів: картка, список, ієрархія, закриття точки, архівування екіпажу на закритті точки; список/ролі до архівування, Cancel та GET незмінного стану.\n- **TC-LRA-UI-004 [AC-04, AC-05, AC-08]:** `StorageRegionArchiveUiTest#bothUiChoicesPersistAndUnarchiveDoesNotRestoreRemovedLinks` — обидва реальні UI-вибори, перевірка query і GET, UI unarchive та повторний GET.\n- **TC-LRA-UI-005 [AC-10]:** `StorageRegionArchiveUiTest#archiveDialogUsesAgreedQuestionAndActionLabels` — точні погоджені тексти, screenshot фактичного діалогу перед assert; відхилення зберігається як FAIL.\n- **TC-LRA-UI-006 [AC-09]:** `StorageRegionArchiveUiTest#readerSeesRegionsWithoutMutationActions` — новий читач locations.view + LOCATION location.read на target без locations.manage бачить регіони; немає архівування, додавання чи вилучення.\n\n- **TC-LRA-API-009 [AC-01, AC-02]:** `StorageRegionArchiveTest#recipientOnlyRegionsAreListedBeforeAndAfterArchive` — локація тільки RECIPIENT у FULL_ACCESS/REGIONS без MEMBER/LOCATION; обидва регіони мають бути в списку до і після KEEP_ALL. Відсутність такої ролі не узгоджуємо з SQL-фільтром.\n- **TC-LRA-UI-007 [AC-01]:** `StorageRegionArchiveUiTest#recipientOnlyRegionIsVisibleInCard` — реальна картка одержувача без інших ролей показує посилання, режим і RECIPIENT.\n\nCleanup: лише створені в цьому fixture ID; спочатку регіони, потім локації (діти перед батьками), повторні GET кожного ID; ресурс та actor прибираються в alwaysRun hooks. Жодних OWNER_1 або конфігураційних ID локацій.\n",
    "module": "LOC",
    "priority": "HIGH",
    "status": "ACTIVE",
    "treeDepth": 1,
    "parentFeatureId": "REQ-STR",
    "acceptanceCriteria": [
      {
        "id": 997,
        "acId": "AC-01",
        "text": "Картка показує всі регіони локації з режимом і ролями MEMBER (отримує доступ), LOCATION (видима учасникам), RECIPIENT (доставка); кілька ролей одного регіону об'єднані в один рядок. Назва веде на регіон.",
        "featureDbId": 197,
        "featureId": "REQ-LOC-REGION-ARCHIVE",
        "featureTitle": "Регіони локації та перевірки перед ручним архівуванням",
        "testIds": [
          "TC-LRA-API-001",
          "TC-LRA-API-009",
          "TC-LRA-UI-001",
          "TC-LRA-UI-007"
        ]
      },
      {
        "id": 998,
        "acId": "AC-02",
        "text": "За відсутності регіонів видно «Локація не входить до жодного регіону». Список присутній також в архівованій картці.",
        "featureDbId": 197,
        "featureId": "REQ-LOC-REGION-ARCHIVE",
        "featureTitle": "Регіони локації та перевірки перед ручним архівуванням",
        "testIds": [
          "TC-LRA-UI-002"
        ]
      },
      {
        "id": 999,
        "acId": "AC-03",
        "text": "Кожне ручне архівування зі списку, ієрархії та обох сторінок закриття точки вильоту показує поточні регіони з ролями до зміни даних. «Скасувати» нічого не змінює.",
        "featureDbId": 197,
        "featureId": "REQ-LOC-REGION-ARCHIVE",
        "featureTitle": "Регіони локації та перевірки перед ручним архівуванням",
        "testIds": [
          "TC-LRA-UI-003"
        ]
      },
      {
        "id": 1000,
        "acId": "AC-04",
        "text": "«Прибрати й архівувати» архівує локацію та прибирає MEMBER і LOCATION з усіх регіонів; чужі учасники, локації й одержувачі не змінюються. Поведінка RECIPIENT лишається відкритим питанням А.",
        "featureDbId": 197,
        "featureId": "REQ-LOC-REGION-ARCHIVE",
        "featureTitle": "Регіони локації та перевірки перед ручним архівуванням",
        "testIds": [
          "TC-LRA-API-002",
          "TC-LRA-API-008",
          "TC-LRA-UI-004"
        ]
      },
      {
        "id": 1001,
        "acId": "AC-05",
        "text": "«Архівувати без змін у регіонах» архівує локацію без зміни регіональних зв'язків. Без регіонів поточне архівування зберігається.",
        "featureDbId": 197,
        "featureId": "REQ-LOC-REGION-ARCHIVE",
        "featureTitle": "Регіони локації та перевірки перед ручним архівуванням",
        "testIds": [
          "TC-LRA-API-003",
          "TC-LRA-API-007"
        ]
      },
      {
        "id": 1002,
        "acId": "AC-06",
        "text": "Залишки блокують архівування повідомленням «Видалення не можливе через наявні не нульові залишки ресурсів: …»; активні дочірні локації — «Видалення не можливе - існують активні дочірні локації». За відмови регіони та дані локації не змінюються.",
        "featureDbId": 197,
        "featureId": "REQ-LOC-REGION-ARCHIVE",
        "featureTitle": "Регіони локації та перевірки перед ручним архівуванням",
        "testIds": [
          "TC-LRA-API-004",
          "TC-LRA-API-005"
        ]
      },
      {
        "id": 1003,
        "acId": "AC-07",
        "text": "Прибирання з регіонів відображене в історії змін кожного зачепленого регіону.",
        "featureDbId": 197,
        "featureId": "REQ-LOC-REGION-ARCHIVE",
        "featureTitle": "Регіони локації та перевірки перед ручним архівуванням",
        "testIds": []
      },
      {
        "id": 1004,
        "acId": "AC-08",
        "text": "Розархівування не повертає зв'язки, прибрані під час архівування; повторне додавання виконує адміністратор.",
        "featureDbId": 197,
        "featureId": "REQ-LOC-REGION-ARCHIVE",
        "featureTitle": "Регіони локації та перевірки перед ручним архівуванням",
        "testIds": []
      },
      {
        "id": 1005,
        "acId": "AC-09",
        "text": "Без «Довідник локацій: редагувати» не можна архівувати або прибирати з регіонів. Читач картки бачить регіони без можливості змінювати список.",
        "featureDbId": 197,
        "featureId": "REQ-LOC-REGION-ARCHIVE",
        "featureTitle": "Регіони локації та перевірки перед ручним архівуванням",
        "testIds": [
          "TC-LRA-API-006",
          "TC-LRA-UI-006"
        ]
      },
      {
        "id": 1006,
        "acId": "AC-10",
        "text": "Перед архівуванням локації з регіонами показане точне запитання «Локація входить до регіонів. Прибрати її з них?» та дії «Прибрати й архівувати», «Архівувати без змін у регіонах», «Скасувати».",
        "featureDbId": 197,
        "featureId": "REQ-LOC-REGION-ARCHIVE",
        "featureTitle": "Регіони локації та перевірки перед ручним архівуванням",
        "testIds": [
          "TC-LRA-UI-005"
        ]
      }
    ]
  },
  "cases": [
    {
      "id": 2400,
      "testId": "TC-LRA-API-001",
      "title": "динамічні регіони, три ролі в одному рядку, режими FULL_ACCESS/REGIONS, три сторінки size=1, сторонній регіон виключено.",
      "description": "StorageRegionArchiveTest#allRolesAreDeduplicatedAndPaginated; AC=AC-01; suite=location-region-archive.\nдинамічні регіони, три ролі в одному рядку, режими FULL_ACCESS/REGIONS, три сторінки size=1, сторонній регіон виключено.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev. ADMIN створює власні динамічні локації та регіони; рольові тести — окремий actor locations.view + LOCATION location.read на власну target; locations.manage відсутній.",
      "testData": "Власні ID та ra- маркер; cleanup у alwaysRun з GET readback. Без фіксованих локацій.",
      "expectedResult": "динамічні регіони, три ролі в одному рядку, режими FULL_ACCESS/REGIONS, три сторінки size=1, сторонній регіон виключено.",
      "tags": "locations,regions,archive,dev,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-LRA-API-001"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "NOT_RUN",
      "executionStatusSource": "AUTO",
      "executionStatusAt": null,
      "executionStatusComment": null,
      "acceptanceCriterionId": 997,
      "acId": "AC-01",
      "featureDbId": 197,
      "featureId": "REQ-LOC-REGION-ARCHIVE",
      "featureTitle": "Регіони локації та перевірки перед ручним архівуванням",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "динамічні регіони, три ролі в одному рядку, режими FULL_ACCESS/REGIONS, три сторінки size=1, сторонній регіон виключено.",
          "expectedText": "динамічні регіони, три ролі в одному рядку, режими FULL_ACCESS/REGIONS, три сторінки size=1, сторонній регіон виключено."
        }
      ],
      "createdAt": "2026-11-24T14:10:01.755193",
      "updatedAt": "2026-11-24T14:27:30.276381"
    },
    {
      "id": 2401,
      "testId": "TC-LRA-API-002",
      "title": "реальний DELETE UNENROLL_ALL, GET локації та ролей, історія обох регіонів, unarchive і повторне читання. Контрольні зв'язки збережено.",
      "description": "StorageRegionArchiveTest#unenrollAllIsPersistedAuditedAndNotRestored; AC=AC-04, AC-07, AC-08; suite=location-region-archive.\nреальний DELETE UNENROLL_ALL, GET локації та ролей, історія обох регіонів, unarchive і повторне читання. Контрольні зв'язки збережено.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev. ADMIN створює власні динамічні локації та регіони; рольові тести — окремий actor locations.view + LOCATION location.read на власну target; locations.manage відсутній.",
      "testData": "Власні ID та ra- маркер; cleanup у alwaysRun з GET readback. Без фіксованих локацій.",
      "expectedResult": "реальний DELETE UNENROLL_ALL, GET локації та ролей, історія обох регіонів, unarchive і повторне читання. Контрольні зв'язки збережено.",
      "tags": "locations,regions,archive,dev,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-LRA-API-002"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "NOT_RUN",
      "executionStatusSource": "AUTO",
      "executionStatusAt": null,
      "executionStatusComment": null,
      "acceptanceCriterionId": 1000,
      "acId": "AC-04",
      "featureDbId": 197,
      "featureId": "REQ-LOC-REGION-ARCHIVE",
      "featureTitle": "Регіони локації та перевірки перед ручним архівуванням",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "реальний DELETE UNENROLL_ALL, GET локації та ролей, історія обох регіонів, unarchive і повторне читання. Контрольні зв'язки збережено.",
          "expectedText": "реальний DELETE UNENROLL_ALL, GET локації та ролей, історія обох регіонів, unarchive і повторне читання. Контрольні зв'язки збережено."
        }
      ],
      "createdAt": "2026-11-24T14:10:08.138877",
      "updatedAt": "2026-11-24T14:27:37.078263"
    },
    {
      "id": 2402,
      "testId": "TC-LRA-API-003",
      "title": "KEEP_ALL і legacy без query",
      "description": "StorageRegionArchiveTest#explicitAndDefaultKeepPreserveArchivedMemberships; AC=AC-05, AC-02; suite=location-region-archive.\nKEEP_ALL і legacy без query; GET усіх зв'язків архівованої локації без змін.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev. ADMIN створює власні динамічні локації та регіони; рольові тести — окремий actor locations.view + LOCATION location.read на власну target; locations.manage відсутній.",
      "testData": "Власні ID та ra- маркер; cleanup у alwaysRun з GET readback. Без фіксованих локацій.",
      "expectedResult": "KEEP_ALL і legacy без query; GET усіх зв'язків архівованої локації без змін.",
      "tags": "locations,regions,archive,dev,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-LRA-API-003"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "NOT_RUN",
      "executionStatusSource": "AUTO",
      "executionStatusAt": null,
      "executionStatusComment": null,
      "acceptanceCriterionId": 1001,
      "acId": "AC-05",
      "featureDbId": 197,
      "featureId": "REQ-LOC-REGION-ARCHIVE",
      "featureTitle": "Регіони локації та перевірки перед ручним архівуванням",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "KEEP_ALL і legacy без query; GET усіх зв'язків архівованої локації без змін.",
          "expectedText": "KEEP_ALL і legacy без query; GET усіх зв'язків архівованої локації без змін."
        }
      ],
      "createdAt": "2026-11-24T14:10:14.468551",
      "updatedAt": "2026-11-24T14:27:43.984127"
    },
    {
      "id": 2403,
      "testId": "TC-LRA-API-004",
      "title": "власна активна дитина, відмова 400, точне повідомлення, незмінність регіонів та активності.",
      "description": "StorageRegionArchiveTest#activeChildBlocksArchiveWithoutChangingRegions; AC=AC-06; suite=location-region-archive.\nвласна активна дитина, відмова 400, точне повідомлення, незмінність регіонів та активності.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev. ADMIN створює власні динамічні локації та регіони; рольові тести — окремий actor locations.view + LOCATION location.read на власну target; locations.manage відсутній.",
      "testData": "Власні ID та ra- маркер; cleanup у alwaysRun з GET readback. Без фіксованих локацій.",
      "expectedResult": "власна активна дитина, відмова 400, точне повідомлення, незмінність регіонів та активності.",
      "tags": "locations,regions,archive,dev,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-LRA-API-004"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "NOT_RUN",
      "executionStatusSource": "AUTO",
      "executionStatusAt": null,
      "executionStatusComment": null,
      "acceptanceCriterionId": 1002,
      "acId": "AC-06",
      "featureDbId": 197,
      "featureId": "REQ-LOC-REGION-ARCHIVE",
      "featureTitle": "Регіони локації та перевірки перед ручним архівуванням",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "власна активна дитина, відмова 400, точне повідомлення, незмінність регіонів та активності.",
          "expectedText": "власна активна дитина, відмова 400, точне повідомлення, незмінність регіонів та активності."
        }
      ],
      "createdAt": "2026-11-24T14:10:20.901769",
      "updatedAt": "2026-11-24T14:27:50.858088"
    },
    {
      "id": 2404,
      "testId": "TC-LRA-API-005",
      "title": "власний ресурс із залишком 3, відмова 400, точне повідомлення, snapshot залишків і регіонів незмінний.",
      "description": "StorageRegionArchiveTest#stockBlocksArchiveWithoutChangingRegions; AC=AC-06; suite=location-region-archive.\nвласний ресурс із залишком 3, відмова 400, точне повідомлення, snapshot залишків і регіонів незмінний.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev. ADMIN створює власні динамічні локації та регіони; рольові тести — окремий actor locations.view + LOCATION location.read на власну target; locations.manage відсутній.",
      "testData": "Власні ID та ra- маркер; cleanup у alwaysRun з GET readback. Без фіксованих локацій.",
      "expectedResult": "власний ресурс із залишком 3, відмова 400, точне повідомлення, snapshot залишків і регіонів незмінний.",
      "tags": "locations,regions,archive,dev,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-LRA-API-005"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "NOT_RUN",
      "executionStatusSource": "AUTO",
      "executionStatusAt": null,
      "executionStatusComment": null,
      "acceptanceCriterionId": 1002,
      "acId": "AC-06",
      "featureDbId": 197,
      "featureId": "REQ-LOC-REGION-ARCHIVE",
      "featureTitle": "Регіони локації та перевірки перед ручним архівуванням",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "власний ресурс із залишком 3, відмова 400, точне повідомлення, snapshot залишків і регіонів незмінний.",
          "expectedText": "власний ресурс із залишком 3, відмова 400, точне повідомлення, snapshot залишків і регіонів незмінний."
        }
      ],
      "createdAt": "2026-11-24T14:10:27.625751",
      "updatedAt": "2026-11-24T14:27:58.484943"
    },
    {
      "id": 2405,
      "testId": "TC-LRA-API-006",
      "title": "окремий actor locations.view + LOCATION location.read на target без locations.manage, GET дозволений, обидва DELETE і пряме прибирання MEMBER заборонені, стан незмінний.",
      "description": "StorageRegionArchiveTest#readerCanReadButCannotArchiveOrUnenroll; AC=AC-09; suite=location-region-archive.\nокремий actor locations.view + LOCATION location.read на target без locations.manage, GET дозволений, обидва DELETE і пряме прибирання MEMBER заборонені, стан незмінний.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev. ADMIN створює власні динамічні локації та регіони; рольові тести — окремий actor locations.view + LOCATION location.read на власну target; locations.manage відсутній.",
      "testData": "Власні ID та ra- маркер; cleanup у alwaysRun з GET readback. Без фіксованих локацій.",
      "expectedResult": "окремий actor locations.view + LOCATION location.read на target без locations.manage, GET дозволений, обидва DELETE і пряме прибирання MEMBER заборонені, стан незмінний.",
      "tags": "locations,regions,archive,dev,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-LRA-API-006"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "NOT_RUN",
      "executionStatusSource": "AUTO",
      "executionStatusAt": null,
      "executionStatusComment": null,
      "acceptanceCriterionId": 1005,
      "acId": "AC-09",
      "featureDbId": 197,
      "featureId": "REQ-LOC-REGION-ARCHIVE",
      "featureTitle": "Регіони локації та перевірки перед ручним архівуванням",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "окремий actor locations.view + LOCATION location.read на target без locations.manage, GET дозволений, обидва DELETE і пряме прибирання MEMBER заборонені, стан незмінний.",
          "expectedText": "окремий actor locations.view + LOCATION location.read на target без locations.manage, GET дозволений, обидва DELETE і пряме прибирання MEMBER заборонені, стан незмінний."
        }
      ],
      "createdAt": "2026-11-24T14:10:34.416811",
      "updatedAt": "2026-11-24T14:28:05.353157"
    },
    {
      "id": 2406,
      "testId": "TC-LRA-API-007",
      "title": "порожня динамічна локація архівується без нового query-параметра.",
      "description": "StorageRegionArchiveTest#noRegionsArchivesNormally; AC=AC-05; suite=location-region-archive.\nпорожня динамічна локація архівується без нового query-параметра.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev. ADMIN створює власні динамічні локації та регіони; рольові тести — окремий actor locations.view + LOCATION location.read на власну target; locations.manage відсутній.",
      "testData": "Власні ID та ra- маркер; cleanup у alwaysRun з GET readback. Без фіксованих локацій.",
      "expectedResult": "порожня динамічна локація архівується без нового query-параметра.",
      "tags": "locations,regions,archive,dev,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-LRA-API-007"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "NOT_RUN",
      "executionStatusSource": "AUTO",
      "executionStatusAt": null,
      "executionStatusComment": null,
      "acceptanceCriterionId": 1001,
      "acId": "AC-05",
      "featureDbId": 197,
      "featureId": "REQ-LOC-REGION-ARCHIVE",
      "featureTitle": "Регіони локації та перевірки перед ручним архівуванням",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "порожня динамічна локація архівується без нового query-параметра.",
          "expectedText": "порожня динамічна локація архівується без нового query-параметра."
        }
      ],
      "createdAt": "2026-11-24T14:10:41.090558",
      "updatedAt": "2026-11-24T14:28:12.231967"
    },
    {
      "id": 2407,
      "testId": "TC-LRA-API-008",
      "title": "дві локації спільного регіону архівуються конкурентно",
      "description": "StorageRegionArchiveTest#concurrentArchivesDoNotLoseUnrelatedMemberships; AC=AC-04; suite=location-region-archive.\nдві локації спільного регіону архівуються конкурентно; контрольний MEMBER/LOCATION/RECIPIENT збережений.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev. ADMIN створює власні динамічні локації та регіони; рольові тести — окремий actor locations.view + LOCATION location.read на власну target; locations.manage відсутній.",
      "testData": "Власні ID та ra- маркер; cleanup у alwaysRun з GET readback. Без фіксованих локацій.",
      "expectedResult": "дві локації спільного регіону архівуються конкурентно; контрольний MEMBER/LOCATION/RECIPIENT збережений.",
      "tags": "locations,regions,archive,dev,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-LRA-API-008"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "NOT_RUN",
      "executionStatusSource": "AUTO",
      "executionStatusAt": null,
      "executionStatusComment": null,
      "acceptanceCriterionId": 1000,
      "acId": "AC-04",
      "featureDbId": 197,
      "featureId": "REQ-LOC-REGION-ARCHIVE",
      "featureTitle": "Регіони локації та перевірки перед ручним архівуванням",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "дві локації спільного регіону архівуються конкурентно; контрольний MEMBER/LOCATION/RECIPIENT збережений.",
          "expectedText": "дві локації спільного регіону архівуються конкурентно; контрольний MEMBER/LOCATION/RECIPIENT збережений."
        }
      ],
      "createdAt": "2026-11-24T14:10:47.870858",
      "updatedAt": "2026-11-24T14:28:19.202338"
    },
    {
      "id": 2408,
      "testId": "TC-LRA-UI-001",
      "title": "реальна картка, три ролі, режим у title, один рядок на регіон, клік на назву й URL регіону.",
      "description": "StorageRegionArchiveUiTest#cardShowsMergedRolesModeAndNavigableRegion; AC=AC-01; suite=location-region-archive.\nреальна картка, три ролі, режим у title, один рядок на регіон, клік на назву й URL регіону.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev. ADMIN створює власні динамічні локації та регіони; рольові тести — окремий actor locations.view + LOCATION location.read на власну target; locations.manage відсутній.",
      "testData": "Власні ID та ra- маркер; cleanup у alwaysRun з GET readback. Без фіксованих локацій.",
      "expectedResult": "реальна картка, три ролі, режим у title, один рядок на регіон, клік на назву й URL регіону.",
      "tags": "locations,regions,archive,dev,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-LRA-UI-001"
      ],
      "parameterized": false,
      "executionStatus": "NOT_RUN",
      "executionStatusSource": "AUTO",
      "executionStatusAt": null,
      "executionStatusComment": null,
      "acceptanceCriterionId": 997,
      "acId": "AC-01",
      "featureDbId": 197,
      "featureId": "REQ-LOC-REGION-ARCHIVE",
      "featureTitle": "Регіони локації та перевірки перед ручним архівуванням",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "реальна картка, три ролі, режим у title, один рядок на регіон, клік на назву й URL регіону.",
          "expectedText": "реальна картка, три ролі, режим у title, один рядок на регіон, клік на назву й URL регіону."
        }
      ],
      "createdAt": "2026-11-24T14:10:54.381693",
      "updatedAt": "2026-11-24T14:28:26.060119"
    },
    {
      "id": 2409,
      "testId": "TC-LRA-UI-002",
      "title": "точний порожній стан",
      "description": "StorageRegionArchiveUiTest#emptyAndArchivedCardsKeepRegionSection; AC=AC-02; suite=location-region-archive.\nточний порожній стан; архівована картка з двома регіонами й ролями.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev. ADMIN створює власні динамічні локації та регіони; рольові тести — окремий actor locations.view + LOCATION location.read на власну target; locations.manage відсутній.",
      "testData": "Власні ID та ra- маркер; cleanup у alwaysRun з GET readback. Без фіксованих локацій.",
      "expectedResult": "точний порожній стан; архівована картка з двома регіонами й ролями.",
      "tags": "locations,regions,archive,dev,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-LRA-UI-002"
      ],
      "parameterized": false,
      "executionStatus": "NOT_RUN",
      "executionStatusSource": "AUTO",
      "executionStatusAt": null,
      "executionStatusComment": null,
      "acceptanceCriterionId": 998,
      "acId": "AC-02",
      "featureDbId": 197,
      "featureId": "REQ-LOC-REGION-ARCHIVE",
      "featureTitle": "Регіони локації та перевірки перед ручним архівуванням",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "точний порожній стан; архівована картка з двома регіонами й ролями.",
          "expectedText": "точний порожній стан; архівована картка з двома регіонами й ролями."
        }
      ],
      "createdAt": "2026-11-24T14:11:01.122857",
      "updatedAt": "2026-11-24T14:28:32.75279"
    },
    {
      "id": 2410,
      "testId": "TC-LRA-UI-003",
      "title": "п'ять входів: картка, список, ієрархія, закриття точки, архівування екіпажу на закритті точки",
      "description": "StorageRegionArchiveUiTest#everyManualEntryShowsRegionsAndCancelDoesNotMutate; AC=AC-03; suite=location-region-archive.\nп'ять входів: картка, список, ієрархія, закриття точки, архівування екіпажу на закритті точки; список/ролі до архівування, Cancel та GET незмінного стану.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev. ADMIN створює власні динамічні локації та регіони; рольові тести — окремий actor locations.view + LOCATION location.read на власну target; locations.manage відсутній.",
      "testData": "Власні ID та ra- маркер; cleanup у alwaysRun з GET readback. Без фіксованих локацій.",
      "expectedResult": "п'ять входів: картка, список, ієрархія, закриття точки, архівування екіпажу на закритті точки; список/ролі до архівування, Cancel та GET незмінного стану.",
      "tags": "locations,regions,archive,dev,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-LRA-UI-003"
      ],
      "parameterized": false,
      "executionStatus": "NOT_RUN",
      "executionStatusSource": "AUTO",
      "executionStatusAt": null,
      "executionStatusComment": null,
      "acceptanceCriterionId": 999,
      "acId": "AC-03",
      "featureDbId": 197,
      "featureId": "REQ-LOC-REGION-ARCHIVE",
      "featureTitle": "Регіони локації та перевірки перед ручним архівуванням",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "п'ять входів: картка, список, ієрархія, закриття точки, архівування екіпажу на закритті точки; список/ролі до архівування, Cancel та GET незмінного стану.",
          "expectedText": "п'ять входів: картка, список, ієрархія, закриття точки, архівування екіпажу на закритті точки; список/ролі до архівування, Cancel та GET незмінного стану."
        }
      ],
      "createdAt": "2026-11-24T14:11:07.848168",
      "updatedAt": "2026-11-24T14:28:39.584314"
    },
    {
      "id": 2411,
      "testId": "TC-LRA-UI-004",
      "title": "обидва реальні UI-вибори, перевірка query і GET, UI unarchive та повторний GET.",
      "description": "StorageRegionArchiveUiTest#bothUiChoicesPersistAndUnarchiveDoesNotRestoreRemovedLinks; AC=AC-04, AC-05, AC-08; suite=location-region-archive.\nобидва реальні UI-вибори, перевірка query і GET, UI unarchive та повторний GET.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev. ADMIN створює власні динамічні локації та регіони; рольові тести — окремий actor locations.view + LOCATION location.read на власну target; locations.manage відсутній.",
      "testData": "Власні ID та ra- маркер; cleanup у alwaysRun з GET readback. Без фіксованих локацій.",
      "expectedResult": "обидва реальні UI-вибори, перевірка query і GET, UI unarchive та повторний GET.",
      "tags": "locations,regions,archive,dev,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-LRA-UI-004"
      ],
      "parameterized": false,
      "executionStatus": "NOT_RUN",
      "executionStatusSource": "AUTO",
      "executionStatusAt": null,
      "executionStatusComment": null,
      "acceptanceCriterionId": 1000,
      "acId": "AC-04",
      "featureDbId": 197,
      "featureId": "REQ-LOC-REGION-ARCHIVE",
      "featureTitle": "Регіони локації та перевірки перед ручним архівуванням",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "обидва реальні UI-вибори, перевірка query і GET, UI unarchive та повторний GET.",
          "expectedText": "обидва реальні UI-вибори, перевірка query і GET, UI unarchive та повторний GET."
        }
      ],
      "createdAt": "2026-11-24T14:11:14.520837",
      "updatedAt": "2026-11-24T14:28:46.317317"
    },
    {
      "id": 2412,
      "testId": "TC-LRA-UI-005",
      "title": "точні погоджені тексти, screenshot фактичного діалогу перед assert",
      "description": "StorageRegionArchiveUiTest#archiveDialogUsesAgreedQuestionAndActionLabels; AC=AC-10; suite=location-region-archive.\nточні погоджені тексти, screenshot фактичного діалогу перед assert; відхилення зберігається як FAIL.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev. ADMIN створює власні динамічні локації та регіони; рольові тести — окремий actor locations.view + LOCATION location.read на власну target; locations.manage відсутній.",
      "testData": "Власні ID та ra- маркер; cleanup у alwaysRun з GET readback. Без фіксованих локацій.",
      "expectedResult": "точні погоджені тексти, screenshot фактичного діалогу перед assert; відхилення зберігається як FAIL.",
      "tags": "locations,regions,archive,dev,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-LRA-UI-005"
      ],
      "parameterized": false,
      "executionStatus": "NOT_RUN",
      "executionStatusSource": "AUTO",
      "executionStatusAt": null,
      "executionStatusComment": null,
      "acceptanceCriterionId": 1006,
      "acId": "AC-10",
      "featureDbId": 197,
      "featureId": "REQ-LOC-REGION-ARCHIVE",
      "featureTitle": "Регіони локації та перевірки перед ручним архівуванням",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "точні погоджені тексти, screenshot фактичного діалогу перед assert; відхилення зберігається як FAIL.",
          "expectedText": "точні погоджені тексти, screenshot фактичного діалогу перед assert; відхилення зберігається як FAIL."
        }
      ],
      "createdAt": "2026-11-24T14:11:21.542886",
      "updatedAt": "2026-11-24T14:28:53.053357"
    },
    {
      "id": 2413,
      "testId": "TC-LRA-UI-006",
      "title": "новий читач locations.view + LOCATION location.read на target без locations.manage бачить регіони",
      "description": "StorageRegionArchiveUiTest#readerSeesRegionsWithoutMutationActions; AC=AC-09; suite=location-region-archive.\nновий читач locations.view + LOCATION location.read на target без locations.manage бачить регіони; немає архівування, додавання чи вилучення.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev. ADMIN створює власні динамічні локації та регіони; рольові тести — окремий actor locations.view + LOCATION location.read на власну target; locations.manage відсутній.",
      "testData": "Власні ID та ra- маркер; cleanup у alwaysRun з GET readback. Без фіксованих локацій.",
      "expectedResult": "новий читач locations.view + LOCATION location.read на target без locations.manage бачить регіони; немає архівування, додавання чи вилучення.",
      "tags": "locations,regions,archive,dev,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-LRA-UI-006"
      ],
      "parameterized": false,
      "executionStatus": "NOT_RUN",
      "executionStatusSource": "AUTO",
      "executionStatusAt": null,
      "executionStatusComment": null,
      "acceptanceCriterionId": 1005,
      "acId": "AC-09",
      "featureDbId": 197,
      "featureId": "REQ-LOC-REGION-ARCHIVE",
      "featureTitle": "Регіони локації та перевірки перед ручним архівуванням",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "новий читач locations.view + LOCATION location.read на target без locations.manage бачить регіони; немає архівування, додавання чи вилучення.",
          "expectedText": "новий читач locations.view + LOCATION location.read на target без locations.manage бачить регіони; немає архівування, додавання чи вилучення."
        }
      ],
      "createdAt": "2026-11-24T14:11:28.472597",
      "updatedAt": "2026-11-24T14:29:00.013181"
    },
    {
      "id": 2414,
      "testId": "TC-LRA-API-009",
      "title": "локація тільки RECIPIENT у FULL_ACCESS/REGIONS без MEMBER/LOCATION",
      "description": "StorageRegionArchiveTest#recipientOnlyRegionsAreListedBeforeAndAfterArchive; AC=AC-01, AC-02; suite=location-region-archive.\nлокація тільки RECIPIENT у FULL_ACCESS/REGIONS без MEMBER/LOCATION; обидва регіони мають бути в списку до і після KEEP_ALL. Відсутність такої ролі не узгоджуємо з SQL-фільтром.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev. ADMIN створює власні динамічні локації та регіони; рольові тести — окремий actor locations.view + LOCATION location.read на власну target; locations.manage відсутній.",
      "testData": "Власні ID та ra- маркер; cleanup у alwaysRun з GET readback. Без фіксованих локацій.",
      "expectedResult": "локація тільки RECIPIENT у FULL_ACCESS/REGIONS без MEMBER/LOCATION; обидва регіони мають бути в списку до і після KEEP_ALL. Відсутність такої ролі не узгоджуємо з SQL-фільтром.",
      "tags": "locations,regions,archive,dev,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-LRA-API-009"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "NOT_RUN",
      "executionStatusSource": "AUTO",
      "executionStatusAt": null,
      "executionStatusComment": null,
      "acceptanceCriterionId": 997,
      "acId": "AC-01",
      "featureDbId": 197,
      "featureId": "REQ-LOC-REGION-ARCHIVE",
      "featureTitle": "Регіони локації та перевірки перед ручним архівуванням",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "локація тільки RECIPIENT у FULL_ACCESS/REGIONS без MEMBER/LOCATION; обидва регіони мають бути в списку до і після KEEP_ALL. Відсутність такої ролі не узгоджуємо з SQL-фільтром.",
          "expectedText": "локація тільки RECIPIENT у FULL_ACCESS/REGIONS без MEMBER/LOCATION; обидва регіони мають бути в списку до і після KEEP_ALL. Відсутність такої ролі не узгоджуємо з SQL-фільтром."
        }
      ],
      "createdAt": "2026-11-24T14:17:40.437296",
      "updatedAt": "2026-11-24T14:29:06.85"
    },
    {
      "id": 2415,
      "testId": "TC-LRA-UI-007",
      "title": "реальна картка одержувача без інших ролей показує посилання, режим і RECIPIENT.",
      "description": "StorageRegionArchiveUiTest#recipientOnlyRegionIsVisibleInCard; AC=AC-01; suite=location-region-archive.\nреальна картка одержувача без інших ролей показує посилання, режим і RECIPIENT.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev. ADMIN створює власні динамічні локації та регіони; рольові тести — окремий actor locations.view + LOCATION location.read на власну target; locations.manage відсутній.",
      "testData": "Власні ID та ra- маркер; cleanup у alwaysRun з GET readback. Без фіксованих локацій.",
      "expectedResult": "реальна картка одержувача без інших ролей показує посилання, режим і RECIPIENT.",
      "tags": "locations,regions,archive,dev,automated",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-LRA-UI-007"
      ],
      "parameterized": false,
      "executionStatus": "NOT_RUN",
      "executionStatusSource": "AUTO",
      "executionStatusAt": null,
      "executionStatusComment": null,
      "acceptanceCriterionId": 997,
      "acId": "AC-01",
      "featureDbId": 197,
      "featureId": "REQ-LOC-REGION-ARCHIVE",
      "featureTitle": "Регіони локації та перевірки перед ручним архівуванням",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "реальна картка одержувача без інших ролей показує посилання, режим і RECIPIENT.",
          "expectedText": "реальна картка одержувача без інших ролей показує посилання, режим і RECIPIENT."
        }
      ],
      "createdAt": "2026-11-24T14:17:47.043451",
      "updatedAt": "2026-11-24T14:29:13.550177"
    }
  ],
  "verified": true
}
```
