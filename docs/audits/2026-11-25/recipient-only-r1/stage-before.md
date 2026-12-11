# TCM before

```json
{
  "endpoint": "http://localhost:18100",
  "feature": {
    "id": 197,
    "featureId": "REQ-LOC-REGION-ARCHIVE",
    "title": "Регіони локації та перевірки перед ручним архівуванням",
    "description": "Усі ролі регіонів у картці, контрольоване архівування, атомарні відмови, історія та права. Відкриті А–Д не погоджені.",
    "documentation": "# REQ-LOC-REGION-ARCHIVE — Регіони локації та ручне архівування\n\nДжерело: AC користувача від 24.11.2026; уточнення: остаточних рішень А–Д немає, оглянути реалізацію. Подальше рішення користувача від 24.11.2026: поточні тексти й дії діалогу архівування залишити як є; це погоджена зміна AC-04/05/10, а не продуктовий дефект. Середовище перевірки — ERP dev, https://dev.cukerochka.sbs, backend /server. Production ERP не використовується.\n\n## Погоджений контракт\n\n- **AC-01:** Картка показує всі регіони локації з режимом і ролями MEMBER (отримує доступ), LOCATION (видима учасникам), RECIPIENT (доставка); кілька ролей одного регіону об'єднані в один рядок. Назва веде на регіон.\n- **AC-02:** За відсутності регіонів видно «Локація не входить до жодного регіону». Список присутній також в архівованій картці.\n- **AC-03:** Кожне ручне архівування зі списку, ієрархії та обох сторінок закриття точки вильоту показує поточні регіони з ролями до зміни даних. «Скасувати» нічого не змінює.\n- **AC-04:** Вибір «Виключити з усіх регіонів» із наступним натисканням «Архівувати» архівує локацію та прибирає MEMBER і LOCATION з усіх регіонів; чужі учасники, локації й одержувачі не змінюються. Поведінка RECIPIENT лишається відкритим питанням А.\n- **AC-05:** Вибір «Залишити в регіонах» із наступним натисканням «Архівувати» архівує локацію без зміни регіональних зв'язків. Без регіонів поточне архівування зберігається.\n- **AC-06:** Залишки блокують архівування повідомленням «Видалення не можливе через наявні не нульові залишки ресурсів: …»; активні дочірні локації — «Видалення не можливе - існують активні дочірні локації». За відмови регіони та дані локації не змінюються.\n- **AC-07:** Прибирання з регіонів відображене в історії змін кожного зачепленого регіону.\n- **AC-08:** Розархівування не повертає зв'язки, прибрані під час архівування; повторне додавання виконує адміністратор.\n- **AC-09:** Без «Довідник локацій: редагувати» не можна архівувати або прибирати з регіонів. Читач картки бачить регіони без можливості змінювати список.\n- **AC-10:** Перед архівуванням локації з регіонами показано заголовок «Архівувати локацію?» й опис «Локація стане неактивною. Оберіть, що зробити з її регіонами.». Є радіовибір «Залишити в регіонах» (KEEP_ALL, вибрано за замовчуванням) / «Виключити з усіх регіонів» (UNENROLL_ALL), одна кнопка «Архівувати» та «Скасувати». Перемикання вибору й Cancel не змінюють локацію або регіони до підтвердження.\n\n## Межі та відкриті питання\n\nА: блокування одержувача не погоджене. Б: збереження історичних назв у документах не погоджене. В: автоматичне архівування з Файти не погоджене. Г: напрямок прямого доступу потребує окремої продуктової перевірки; зміна «Доступ до» поза scope. Д: вибір окремих регіонів не погоджений. Ці пропозиції не перетворені на AC або PASS.\n\nОглянута реалізація: DELETE з `regionUnenrollmentScope=KEEP_ALL|UNENROLL_ALL`, за замовчуванням KEEP_ALL; UNENROLL_ALL прибирає лише MEMBER/LOCATION. UI попереджає, що одержувач лишається; радіовибір «Залишити в регіонах» / «Виключити з усіх регіонів» та кнопку «Архівувати» явно погоджено користувачем у подальшому уточненні. Це рішення стосується текстів і дій діалогу; питання А–Д не закриває. Картка також містить додавання/виключення регіонів для уповноваженого адміністратора: розширення реалізації поза запитаним scope.\n\nПерегони: два архівування учасників спільного регіону можуть втратити чужий зв'язок. Заплановано реальний паралельний сценарій із barrier, прогрівом авторизації, інтервалами клієнтських запитів та GET контрольних зв'язків. Перекриття клієнтів не доводить одночасність транзакцій БД. Конкурентне додавання нової ролі під час архівування — окрема непокрита межа.\n\n## Автоматизовані сценарії та трасування\n\nУсі методи runnable; підтримувані suites: `location-region-archive`, `storage-regions`, `regression`. Для UI також `ui`. До прогону статус усіх сценаріїв — заплановано; фактичні результати та докази додаються у звіт окремого прогону.\n\n- **TC-LRA-API-001 [AC-01]:** `StorageRegionArchiveTest#allRolesAreDeduplicatedAndPaginated` — динамічні регіони, три ролі в одному рядку, режими FULL_ACCESS/REGIONS, три сторінки size=1, сторонній регіон виключено.\n- **TC-LRA-API-002 [AC-04, AC-07, AC-08]:** `StorageRegionArchiveTest#unenrollAllIsPersistedAuditedAndNotRestored` — реальний DELETE UNENROLL_ALL, GET локації та ролей, історія обох регіонів, unarchive і повторне читання. Контрольні зв'язки збережено.\n- **TC-LRA-API-003 [AC-05, AC-02]:** `StorageRegionArchiveTest#explicitAndDefaultKeepPreserveArchivedMemberships` — KEEP_ALL і legacy без query; GET усіх зв'язків архівованої локації без змін.\n- **TC-LRA-API-004 [AC-06]:** `StorageRegionArchiveTest#activeChildBlocksArchiveWithoutChangingRegions` — власна активна дитина, відмова 400, точне повідомлення, незмінність регіонів та активності.\n- **TC-LRA-API-005 [AC-06]:** `StorageRegionArchiveTest#stockBlocksArchiveWithoutChangingRegions` — власний ресурс із залишком 3, відмова 400, точне повідомлення, snapshot залишків і регіонів незмінний.\n- **TC-LRA-API-006 [AC-09]:** `StorageRegionArchiveTest#readerCanReadButCannotArchiveOrUnenroll` — окремий actor locations.view + LOCATION location.read на target без locations.manage, GET дозволений, обидва DELETE і пряме прибирання MEMBER заборонені, стан незмінний.\n- **TC-LRA-API-007 [AC-05]:** `StorageRegionArchiveTest#noRegionsArchivesNormally` — порожня динамічна локація архівується без нового query-параметра.\n- **TC-LRA-API-008 [AC-04]:** `StorageRegionArchiveTest#concurrentArchivesDoNotLoseUnrelatedMemberships` — дві локації спільного регіону архівуються конкурентно; контрольний MEMBER/LOCATION/RECIPIENT збережений.\n- **TC-LRA-UI-001 [AC-01]:** `StorageRegionArchiveUiTest#cardShowsMergedRolesModeAndNavigableRegion` — реальна картка, три ролі, режим у title, один рядок на регіон, клік на назву й URL регіону.\n- **TC-LRA-UI-002 [AC-02]:** `StorageRegionArchiveUiTest#emptyAndArchivedCardsKeepRegionSection` — точний порожній стан; архівована картка з двома регіонами й ролями.\n- **TC-LRA-UI-003 [AC-03]:** `StorageRegionArchiveUiTest#everyManualEntryShowsRegionsAndCancelDoesNotMutate` — п'ять входів: картка, список, ієрархія, закриття точки, архівування екіпажу на закритті точки; список/ролі до архівування, Cancel та GET незмінного стану.\n- **TC-LRA-UI-004 [AC-04, AC-05, AC-08]:** `StorageRegionArchiveUiTest#bothUiChoicesPersistAndUnarchiveDoesNotRestoreRemovedLinks` — обидва реальні UI-вибори, перевірка query і GET, UI unarchive та повторний GET.\n- **TC-LRA-UI-005 [AC-10]:** `StorageRegionArchiveUiTest#archiveDialogUsesAgreedQuestionAndActionLabels` — погоджений користувачем поточний заголовок, опис, радіовибір KEEP_ALL/UNENROLL_ALL, KEEP_ALL за замовчуванням, єдина кнопка «Архівувати», Cancel та незмінні GET snapshots до підтвердження; screenshots обох виборів. Попередній FAIL за старим текстовим контрактом зберігається в історії прогону 451.\n- **TC-LRA-UI-006 [AC-09]:** `StorageRegionArchiveUiTest#readerSeesRegionsWithoutMutationActions` — новий читач locations.view + LOCATION location.read на target без locations.manage бачить регіони; немає архівування, додавання чи вилучення.\n\n- **TC-LRA-API-009 [AC-01, AC-02]:** `StorageRegionArchiveTest#recipientOnlyRegionsAreListedBeforeAndAfterArchive` — локація тільки RECIPIENT у FULL_ACCESS/REGIONS без MEMBER/LOCATION; обидва регіони мають бути в списку до і після KEEP_ALL. Відсутність такої ролі не узгоджуємо з SQL-фільтром.\n- **TC-LRA-UI-007 [AC-01]:** `StorageRegionArchiveUiTest#recipientOnlyRegionIsVisibleInCard` — реальна картка одержувача без інших ролей показує посилання, режим і RECIPIENT.\n\nCleanup: лише створені в цьому fixture ID; спочатку регіони, потім локації (діти перед батьками), повторні GET кожного ID; ресурс та actor прибираються в alwaysRun hooks. Жодних OWNER_1 або конфігураційних ID локацій.\n",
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
        "text": "Вибір «Виключити з усіх регіонів» із наступним натисканням «Архівувати» архівує локацію та прибирає MEMBER і LOCATION з усіх регіонів; чужі учасники, локації й одержувачі не змінюються. Поведінка RECIPIENT лишається відкритим питанням А.",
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
        "text": "Вибір «Залишити в регіонах» із наступним натисканням «Архівувати» архівує локацію без зміни регіональних зв'язків. Без регіонів поточне архівування зберігається.",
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
        "text": "Перед архівуванням локації з регіонами показано заголовок «Архівувати локацію?» й опис «Локація стане неактивною. Оберіть, що зробити з її регіонами.». Є радіовибір «Залишити в регіонах» (KEEP_ALL, вибрано за замовчуванням) / «Виключити з усіх регіонів» (UNENROLL_ALL), одна кнопка «Архівувати» та «Скасувати». Перемикання вибору й Cancel не змінюють локацію або регіони до підтвердження.",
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
      "executionStatus": "FAIL",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-11-24T16:28:19",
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
      "updatedAt": "2026-11-24T14:31:47.709541"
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
      "executionStatus": "FAIL",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-11-24T16:29:20",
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
      "updatedAt": "2026-11-24T14:31:47.921215"
    }
  ]
}
```
