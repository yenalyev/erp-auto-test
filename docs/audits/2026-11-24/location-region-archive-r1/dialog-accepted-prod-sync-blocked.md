# dialog-accepted-prod-sync-blocked

```json
{
  "endpoint": "http://tcm.local",
  "error": "<urlopen error [Errno 11001] getaddrinfo failed>",
  "pending": {
    "feature": {
      "featureId": "REQ-LOC-REGION-ARCHIVE",
      "parentFeatureId": "REQ-STR",
      "module": "STR",
      "title": "Регіони локації та перевірки перед ручним архівуванням",
      "priority": "HIGH",
      "description": "Усі ролі регіонів у картці, контрольоване архівування, атомарні відмови, історія та права. Відкриті А–Д не погоджені.",
      "documentation": "# REQ-LOC-REGION-ARCHIVE — Регіони локації та ручне архівування\n\nДжерело: AC користувача від 24.11.2026; уточнення: остаточних рішень А–Д немає, оглянути реалізацію. Подальше рішення користувача від 24.11.2026: поточні тексти й дії діалогу архівування залишити як є; це погоджена зміна AC-04/05/10, а не продуктовий дефект. Середовище перевірки — ERP dev, https://dev.cukerochka.sbs, backend /server. Production ERP не використовується.\n\n## Погоджений контракт\n\n- **AC-01:** Картка показує всі регіони локації з режимом і ролями MEMBER (отримує доступ), LOCATION (видима учасникам), RECIPIENT (доставка); кілька ролей одного регіону об'єднані в один рядок. Назва веде на регіон.\n- **AC-02:** За відсутності регіонів видно «Локація не входить до жодного регіону». Список присутній також в архівованій картці.\n- **AC-03:** Кожне ручне архівування зі списку, ієрархії та обох сторінок закриття точки вильоту показує поточні регіони з ролями до зміни даних. «Скасувати» нічого не змінює.\n- **AC-04:** Вибір «Виключити з усіх регіонів» із наступним натисканням «Архівувати» архівує локацію та прибирає MEMBER і LOCATION з усіх регіонів; чужі учасники, локації й одержувачі не змінюються. Поведінка RECIPIENT лишається відкритим питанням А.\n- **AC-05:** Вибір «Залишити в регіонах» із наступним натисканням «Архівувати» архівує локацію без зміни регіональних зв'язків. Без регіонів поточне архівування зберігається.\n- **AC-06:** Залишки блокують архівування повідомленням «Видалення не можливе через наявні не нульові залишки ресурсів: …»; активні дочірні локації — «Видалення не можливе - існують активні дочірні локації». За відмови регіони та дані локації не змінюються.\n- **AC-07:** Прибирання з регіонів відображене в історії змін кожного зачепленого регіону.\n- **AC-08:** Розархівування не повертає зв'язки, прибрані під час архівування; повторне додавання виконує адміністратор.\n- **AC-09:** Без «Довідник локацій: редагувати» не можна архівувати або прибирати з регіонів. Читач картки бачить регіони без можливості змінювати список.\n- **AC-10:** Перед архівуванням локації з регіонами показано заголовок «Архівувати локацію?» й опис «Локація стане неактивною. Оберіть, що зробити з її регіонами.». Є радіовибір «Залишити в регіонах» (KEEP_ALL, вибрано за замовчуванням) / «Виключити з усіх регіонів» (UNENROLL_ALL), одна кнопка «Архівувати» та «Скасувати». Перемикання вибору й Cancel не змінюють локацію або регіони до підтвердження.\n\n## Межі та відкриті питання\n\nА: блокування одержувача не погоджене. Б: збереження історичних назв у документах не погоджене. В: автоматичне архівування з Файти не погоджене. Г: напрямок прямого доступу потребує окремої продуктової перевірки; зміна «Доступ до» поза scope. Д: вибір окремих регіонів не погоджений. Ці пропозиції не перетворені на AC або PASS.\n\nОглянута реалізація: DELETE з `regionUnenrollmentScope=KEEP_ALL|UNENROLL_ALL`, за замовчуванням KEEP_ALL; UNENROLL_ALL прибирає лише MEMBER/LOCATION. UI попереджає, що одержувач лишається; радіовибір «Залишити в регіонах» / «Виключити з усіх регіонів» та кнопку «Архівувати» явно погоджено користувачем у подальшому уточненні. Це рішення стосується текстів і дій діалогу; питання А–Д не закриває. Картка також містить додавання/виключення регіонів для уповноваженого адміністратора: розширення реалізації поза запитаним scope.\n\nПерегони: два архівування учасників спільного регіону можуть втратити чужий зв'язок. Заплановано реальний паралельний сценарій із barrier, прогрівом авторизації, інтервалами клієнтських запитів та GET контрольних зв'язків. Перекриття клієнтів не доводить одночасність транзакцій БД. Конкурентне додавання нової ролі під час архівування — окрема непокрита межа.\n\n## Автоматизовані сценарії та трасування\n\nУсі методи runnable; підтримувані suites: `location-region-archive`, `storage-regions`, `regression`. Для UI також `ui`. До прогону статус усіх сценаріїв — заплановано; фактичні результати та докази додаються у звіт окремого прогону.\n\n- **TC-LRA-API-001 [AC-01]:** `StorageRegionArchiveTest#allRolesAreDeduplicatedAndPaginated` — динамічні регіони, три ролі в одному рядку, режими FULL_ACCESS/REGIONS, три сторінки size=1, сторонній регіон виключено.\n- **TC-LRA-API-002 [AC-04, AC-07, AC-08]:** `StorageRegionArchiveTest#unenrollAllIsPersistedAuditedAndNotRestored` — реальний DELETE UNENROLL_ALL, GET локації та ролей, історія обох регіонів, unarchive і повторне читання. Контрольні зв'язки збережено.\n- **TC-LRA-API-003 [AC-05, AC-02]:** `StorageRegionArchiveTest#explicitAndDefaultKeepPreserveArchivedMemberships` — KEEP_ALL і legacy без query; GET усіх зв'язків архівованої локації без змін.\n- **TC-LRA-API-004 [AC-06]:** `StorageRegionArchiveTest#activeChildBlocksArchiveWithoutChangingRegions` — власна активна дитина, відмова 400, точне повідомлення, незмінність регіонів та активності.\n- **TC-LRA-API-005 [AC-06]:** `StorageRegionArchiveTest#stockBlocksArchiveWithoutChangingRegions` — власний ресурс із залишком 3, відмова 400, точне повідомлення, snapshot залишків і регіонів незмінний.\n- **TC-LRA-API-006 [AC-09]:** `StorageRegionArchiveTest#readerCanReadButCannotArchiveOrUnenroll` — окремий actor locations.view + LOCATION location.read на target без locations.manage, GET дозволений, обидва DELETE і пряме прибирання MEMBER заборонені, стан незмінний.\n- **TC-LRA-API-007 [AC-05]:** `StorageRegionArchiveTest#noRegionsArchivesNormally` — порожня динамічна локація архівується без нового query-параметра.\n- **TC-LRA-API-008 [AC-04]:** `StorageRegionArchiveTest#concurrentArchivesDoNotLoseUnrelatedMemberships` — дві локації спільного регіону архівуються конкурентно; контрольний MEMBER/LOCATION/RECIPIENT збережений.\n- **TC-LRA-UI-001 [AC-01]:** `StorageRegionArchiveUiTest#cardShowsMergedRolesModeAndNavigableRegion` — реальна картка, три ролі, режим у title, один рядок на регіон, клік на назву й URL регіону.\n- **TC-LRA-UI-002 [AC-02]:** `StorageRegionArchiveUiTest#emptyAndArchivedCardsKeepRegionSection` — точний порожній стан; архівована картка з двома регіонами й ролями.\n- **TC-LRA-UI-003 [AC-03]:** `StorageRegionArchiveUiTest#everyManualEntryShowsRegionsAndCancelDoesNotMutate` — п'ять входів: картка, список, ієрархія, закриття точки, архівування екіпажу на закритті точки; список/ролі до архівування, Cancel та GET незмінного стану.\n- **TC-LRA-UI-004 [AC-04, AC-05, AC-08]:** `StorageRegionArchiveUiTest#bothUiChoicesPersistAndUnarchiveDoesNotRestoreRemovedLinks` — обидва реальні UI-вибори, перевірка query і GET, UI unarchive та повторний GET.\n- **TC-LRA-UI-005 [AC-10]:** `StorageRegionArchiveUiTest#archiveDialogUsesAgreedQuestionAndActionLabels` — погоджений користувачем поточний заголовок, опис, радіовибір KEEP_ALL/UNENROLL_ALL, KEEP_ALL за замовчуванням, єдина кнопка «Архівувати», Cancel та незмінні GET snapshots до підтвердження; screenshots обох виборів. Попередній FAIL за старим текстовим контрактом зберігається в історії прогону 451.\n- **TC-LRA-UI-006 [AC-09]:** `StorageRegionArchiveUiTest#readerSeesRegionsWithoutMutationActions` — новий читач locations.view + LOCATION location.read на target без locations.manage бачить регіони; немає архівування, додавання чи вилучення.\n\n- **TC-LRA-API-009 [AC-01, AC-02]:** `StorageRegionArchiveTest#recipientOnlyRegionsAreListedBeforeAndAfterArchive` — локація тільки RECIPIENT у FULL_ACCESS/REGIONS без MEMBER/LOCATION; обидва регіони мають бути в списку до і після KEEP_ALL. Відсутність такої ролі не узгоджуємо з SQL-фільтром.\n- **TC-LRA-UI-007 [AC-01]:** `StorageRegionArchiveUiTest#recipientOnlyRegionIsVisibleInCard` — реальна картка одержувача без інших ролей показує посилання, режим і RECIPIENT.\n\nCleanup: лише створені в цьому fixture ID; спочатку регіони, потім локації (діти перед батьками), повторні GET кожного ID; ресурс та actor прибираються в alwaysRun hooks. Жодних OWNER_1 або конфігураційних ID локацій.\n"
    },
    "criteria": [
      {
        "acKey": "AC-01",
        "text": "Картка показує всі регіони локації з режимом і ролями MEMBER (отримує доступ), LOCATION (видима учасникам), RECIPIENT (доставка); кілька ролей одного регіону об'єднані в один рядок. Назва веде на регіон.",
        "featureId": "REQ-LOC-REGION-ARCHIVE"
      },
      {
        "acKey": "AC-02",
        "text": "За відсутності регіонів видно «Локація не входить до жодного регіону». Список присутній також в архівованій картці.",
        "featureId": "REQ-LOC-REGION-ARCHIVE"
      },
      {
        "acKey": "AC-03",
        "text": "Кожне ручне архівування зі списку, ієрархії та обох сторінок закриття точки вильоту показує поточні регіони з ролями до зміни даних. «Скасувати» нічого не змінює.",
        "featureId": "REQ-LOC-REGION-ARCHIVE"
      },
      {
        "acKey": "AC-04",
        "text": "Вибір «Виключити з усіх регіонів» із наступним натисканням «Архівувати» архівує локацію та прибирає MEMBER і LOCATION з усіх регіонів; чужі учасники, локації й одержувачі не змінюються. Поведінка RECIPIENT лишається відкритим питанням А.",
        "featureId": "REQ-LOC-REGION-ARCHIVE"
      },
      {
        "acKey": "AC-05",
        "text": "Вибір «Залишити в регіонах» із наступним натисканням «Архівувати» архівує локацію без зміни регіональних зв'язків. Без регіонів поточне архівування зберігається.",
        "featureId": "REQ-LOC-REGION-ARCHIVE"
      },
      {
        "acKey": "AC-06",
        "text": "Залишки блокують архівування повідомленням «Видалення не можливе через наявні не нульові залишки ресурсів: …»; активні дочірні локації — «Видалення не можливе - існують активні дочірні локації». За відмови регіони та дані локації не змінюються.",
        "featureId": "REQ-LOC-REGION-ARCHIVE"
      },
      {
        "acKey": "AC-07",
        "text": "Прибирання з регіонів відображене в історії змін кожного зачепленого регіону.",
        "featureId": "REQ-LOC-REGION-ARCHIVE"
      },
      {
        "acKey": "AC-08",
        "text": "Розархівування не повертає зв'язки, прибрані під час архівування; повторне додавання виконує адміністратор.",
        "featureId": "REQ-LOC-REGION-ARCHIVE"
      },
      {
        "acKey": "AC-09",
        "text": "Без «Довідник локацій: редагувати» не можна архівувати або прибирати з регіонів. Читач картки бачить регіони без можливості змінювати список.",
        "featureId": "REQ-LOC-REGION-ARCHIVE"
      },
      {
        "acKey": "AC-10",
        "text": "Перед архівуванням локації з регіонами показано заголовок «Архівувати локацію?» й опис «Локація стане неактивною. Оберіть, що зробити з її регіонами.». Є радіовибір «Залишити в регіонах» (KEEP_ALL, вибрано за замовчуванням) / «Виключити з усіх регіонів» (UNENROLL_ALL), одна кнопка «Архівувати» та «Скасувати». Перемикання вибору й Cancel не змінюють локацію або регіони до підтвердження.",
        "featureId": "REQ-LOC-REGION-ARCHIVE"
      }
    ],
    "cases": [
      {
        "testId": "TC-LRA-API-001",
        "featureId": "REQ-LOC-REGION-ARCHIVE",
        "acKey": "AC-01",
        "title": "динамічні регіони, три ролі в одному рядку, режими FULL_ACCESS/REGIONS, три сторінки size=1, сторонній регіон виключено.",
        "description": "StorageRegionArchiveTest#allRolesAreDeduplicatedAndPaginated; AC=AC-01; suite=location-region-archive.\nдинамічні регіони, три ролі в одному рядку, режими FULL_ACCESS/REGIONS, три сторінки size=1, сторонній регіон виключено.",
        "preconditions": "ERP dev. ADMIN створює власні динамічні локації та регіони; рольові тести — окремий actor locations.view + LOCATION location.read на власну target; locations.manage відсутній.",
        "testData": "Власні ID та ra- маркер; cleanup у alwaysRun з GET readback. Без фіксованих локацій.",
        "expectedResult": "динамічні регіони, три ролі в одному рядку, режими FULL_ACCESS/REGIONS, три сторінки size=1, сторонній регіон виключено.",
        "steps": [
          {
            "stepOrder": 1,
            "actionText": "динамічні регіони, три ролі в одному рядку, режими FULL_ACCESS/REGIONS, три сторінки size=1, сторонній регіон виключено.",
            "expectedText": "динамічні регіони, три ролі в одному рядку, режими FULL_ACCESS/REGIONS, три сторінки size=1, сторонній регіон виключено."
          }
        ],
        "status": "ACTIVE",
        "priority": "HIGH",
        "severity": "MAJOR",
        "testType": "FUNCTIONAL",
        "tags": "locations,regions,archive,dev,automated",
        "automation": true,
        "apiAutomationIds": [
          "TC-LRA-API-001"
        ],
        "uiAutomationIds": []
      },
      {
        "testId": "TC-LRA-API-002",
        "featureId": "REQ-LOC-REGION-ARCHIVE",
        "acKey": "AC-04",
        "title": "реальний DELETE UNENROLL_ALL, GET локації та ролей, історія обох регіонів, unarchive і повторне читання. Контрольні зв'язки збережено.",
        "description": "StorageRegionArchiveTest#unenrollAllIsPersistedAuditedAndNotRestored; AC=AC-04, AC-07, AC-08; suite=location-region-archive.\nреальний DELETE UNENROLL_ALL, GET локації та ролей, історія обох регіонів, unarchive і повторне читання. Контрольні зв'язки збережено.",
        "preconditions": "ERP dev. ADMIN створює власні динамічні локації та регіони; рольові тести — окремий actor locations.view + LOCATION location.read на власну target; locations.manage відсутній.",
        "testData": "Власні ID та ra- маркер; cleanup у alwaysRun з GET readback. Без фіксованих локацій.",
        "expectedResult": "реальний DELETE UNENROLL_ALL, GET локації та ролей, історія обох регіонів, unarchive і повторне читання. Контрольні зв'язки збережено.",
        "steps": [
          {
            "stepOrder": 1,
            "actionText": "реальний DELETE UNENROLL_ALL, GET локації та ролей, історія обох регіонів, unarchive і повторне читання. Контрольні зв'язки збережено.",
            "expectedText": "реальний DELETE UNENROLL_ALL, GET локації та ролей, історія обох регіонів, unarchive і повторне читання. Контрольні зв'язки збережено."
          }
        ],
        "status": "ACTIVE",
        "priority": "HIGH",
        "severity": "MAJOR",
        "testType": "FUNCTIONAL",
        "tags": "locations,regions,archive,dev,automated",
        "automation": true,
        "apiAutomationIds": [
          "TC-LRA-API-002"
        ],
        "uiAutomationIds": []
      },
      {
        "testId": "TC-LRA-API-003",
        "featureId": "REQ-LOC-REGION-ARCHIVE",
        "acKey": "AC-05",
        "title": "KEEP_ALL і legacy без query",
        "description": "StorageRegionArchiveTest#explicitAndDefaultKeepPreserveArchivedMemberships; AC=AC-05, AC-02; suite=location-region-archive.\nKEEP_ALL і legacy без query; GET усіх зв'язків архівованої локації без змін.",
        "preconditions": "ERP dev. ADMIN створює власні динамічні локації та регіони; рольові тести — окремий actor locations.view + LOCATION location.read на власну target; locations.manage відсутній.",
        "testData": "Власні ID та ra- маркер; cleanup у alwaysRun з GET readback. Без фіксованих локацій.",
        "expectedResult": "KEEP_ALL і legacy без query; GET усіх зв'язків архівованої локації без змін.",
        "steps": [
          {
            "stepOrder": 1,
            "actionText": "KEEP_ALL і legacy без query; GET усіх зв'язків архівованої локації без змін.",
            "expectedText": "KEEP_ALL і legacy без query; GET усіх зв'язків архівованої локації без змін."
          }
        ],
        "status": "ACTIVE",
        "priority": "HIGH",
        "severity": "MAJOR",
        "testType": "FUNCTIONAL",
        "tags": "locations,regions,archive,dev,automated",
        "automation": true,
        "apiAutomationIds": [
          "TC-LRA-API-003"
        ],
        "uiAutomationIds": []
      },
      {
        "testId": "TC-LRA-API-004",
        "featureId": "REQ-LOC-REGION-ARCHIVE",
        "acKey": "AC-06",
        "title": "власна активна дитина, відмова 400, точне повідомлення, незмінність регіонів та активності.",
        "description": "StorageRegionArchiveTest#activeChildBlocksArchiveWithoutChangingRegions; AC=AC-06; suite=location-region-archive.\nвласна активна дитина, відмова 400, точне повідомлення, незмінність регіонів та активності.",
        "preconditions": "ERP dev. ADMIN створює власні динамічні локації та регіони; рольові тести — окремий actor locations.view + LOCATION location.read на власну target; locations.manage відсутній.",
        "testData": "Власні ID та ra- маркер; cleanup у alwaysRun з GET readback. Без фіксованих локацій.",
        "expectedResult": "власна активна дитина, відмова 400, точне повідомлення, незмінність регіонів та активності.",
        "steps": [
          {
            "stepOrder": 1,
            "actionText": "власна активна дитина, відмова 400, точне повідомлення, незмінність регіонів та активності.",
            "expectedText": "власна активна дитина, відмова 400, точне повідомлення, незмінність регіонів та активності."
          }
        ],
        "status": "ACTIVE",
        "priority": "HIGH",
        "severity": "MAJOR",
        "testType": "FUNCTIONAL",
        "tags": "locations,regions,archive,dev,automated",
        "automation": true,
        "apiAutomationIds": [
          "TC-LRA-API-004"
        ],
        "uiAutomationIds": []
      },
      {
        "testId": "TC-LRA-API-005",
        "featureId": "REQ-LOC-REGION-ARCHIVE",
        "acKey": "AC-06",
        "title": "власний ресурс із залишком 3, відмова 400, точне повідомлення, snapshot залишків і регіонів незмінний.",
        "description": "StorageRegionArchiveTest#stockBlocksArchiveWithoutChangingRegions; AC=AC-06; suite=location-region-archive.\nвласний ресурс із залишком 3, відмова 400, точне повідомлення, snapshot залишків і регіонів незмінний.",
        "preconditions": "ERP dev. ADMIN створює власні динамічні локації та регіони; рольові тести — окремий actor locations.view + LOCATION location.read на власну target; locations.manage відсутній.",
        "testData": "Власні ID та ra- маркер; cleanup у alwaysRun з GET readback. Без фіксованих локацій.",
        "expectedResult": "власний ресурс із залишком 3, відмова 400, точне повідомлення, snapshot залишків і регіонів незмінний.",
        "steps": [
          {
            "stepOrder": 1,
            "actionText": "власний ресурс із залишком 3, відмова 400, точне повідомлення, snapshot залишків і регіонів незмінний.",
            "expectedText": "власний ресурс із залишком 3, відмова 400, точне повідомлення, snapshot залишків і регіонів незмінний."
          }
        ],
        "status": "ACTIVE",
        "priority": "HIGH",
        "severity": "MAJOR",
        "testType": "FUNCTIONAL",
        "tags": "locations,regions,archive,dev,automated",
        "automation": true,
        "apiAutomationIds": [
          "TC-LRA-API-005"
        ],
        "uiAutomationIds": []
      },
      {
        "testId": "TC-LRA-API-006",
        "featureId": "REQ-LOC-REGION-ARCHIVE",
        "acKey": "AC-09",
        "title": "окремий actor locations.view + LOCATION location.read на target без locations.manage, GET дозволений, обидва DELETE і пряме прибирання MEMBER заборонені, стан незмінний.",
        "description": "StorageRegionArchiveTest#readerCanReadButCannotArchiveOrUnenroll; AC=AC-09; suite=location-region-archive.\nокремий actor locations.view + LOCATION location.read на target без locations.manage, GET дозволений, обидва DELETE і пряме прибирання MEMBER заборонені, стан незмінний.",
        "preconditions": "ERP dev. ADMIN створює власні динамічні локації та регіони; рольові тести — окремий actor locations.view + LOCATION location.read на власну target; locations.manage відсутній.",
        "testData": "Власні ID та ra- маркер; cleanup у alwaysRun з GET readback. Без фіксованих локацій.",
        "expectedResult": "окремий actor locations.view + LOCATION location.read на target без locations.manage, GET дозволений, обидва DELETE і пряме прибирання MEMBER заборонені, стан незмінний.",
        "steps": [
          {
            "stepOrder": 1,
            "actionText": "окремий actor locations.view + LOCATION location.read на target без locations.manage, GET дозволений, обидва DELETE і пряме прибирання MEMBER заборонені, стан незмінний.",
            "expectedText": "окремий actor locations.view + LOCATION location.read на target без locations.manage, GET дозволений, обидва DELETE і пряме прибирання MEMBER заборонені, стан незмінний."
          }
        ],
        "status": "ACTIVE",
        "priority": "HIGH",
        "severity": "MAJOR",
        "testType": "FUNCTIONAL",
        "tags": "locations,regions,archive,dev,automated",
        "automation": true,
        "apiAutomationIds": [
          "TC-LRA-API-006"
        ],
        "uiAutomationIds": []
      },
      {
        "testId": "TC-LRA-API-007",
        "featureId": "REQ-LOC-REGION-ARCHIVE",
        "acKey": "AC-05",
        "title": "порожня динамічна локація архівується без нового query-параметра.",
        "description": "StorageRegionArchiveTest#noRegionsArchivesNormally; AC=AC-05; suite=location-region-archive.\nпорожня динамічна локація архівується без нового query-параметра.",
        "preconditions": "ERP dev. ADMIN створює власні динамічні локації та регіони; рольові тести — окремий actor locations.view + LOCATION location.read на власну target; locations.manage відсутній.",
        "testData": "Власні ID та ra- маркер; cleanup у alwaysRun з GET readback. Без фіксованих локацій.",
        "expectedResult": "порожня динамічна локація архівується без нового query-параметра.",
        "steps": [
          {
            "stepOrder": 1,
            "actionText": "порожня динамічна локація архівується без нового query-параметра.",
            "expectedText": "порожня динамічна локація архівується без нового query-параметра."
          }
        ],
        "status": "ACTIVE",
        "priority": "HIGH",
        "severity": "MAJOR",
        "testType": "FUNCTIONAL",
        "tags": "locations,regions,archive,dev,automated",
        "automation": true,
        "apiAutomationIds": [
          "TC-LRA-API-007"
        ],
        "uiAutomationIds": []
      },
      {
        "testId": "TC-LRA-API-008",
        "featureId": "REQ-LOC-REGION-ARCHIVE",
        "acKey": "AC-04",
        "title": "дві локації спільного регіону архівуються конкурентно",
        "description": "StorageRegionArchiveTest#concurrentArchivesDoNotLoseUnrelatedMemberships; AC=AC-04; suite=location-region-archive.\nдві локації спільного регіону архівуються конкурентно; контрольний MEMBER/LOCATION/RECIPIENT збережений.",
        "preconditions": "ERP dev. ADMIN створює власні динамічні локації та регіони; рольові тести — окремий actor locations.view + LOCATION location.read на власну target; locations.manage відсутній.",
        "testData": "Власні ID та ra- маркер; cleanup у alwaysRun з GET readback. Без фіксованих локацій.",
        "expectedResult": "дві локації спільного регіону архівуються конкурентно; контрольний MEMBER/LOCATION/RECIPIENT збережений.",
        "steps": [
          {
            "stepOrder": 1,
            "actionText": "дві локації спільного регіону архівуються конкурентно; контрольний MEMBER/LOCATION/RECIPIENT збережений.",
            "expectedText": "дві локації спільного регіону архівуються конкурентно; контрольний MEMBER/LOCATION/RECIPIENT збережений."
          }
        ],
        "status": "ACTIVE",
        "priority": "HIGH",
        "severity": "MAJOR",
        "testType": "FUNCTIONAL",
        "tags": "locations,regions,archive,dev,automated",
        "automation": true,
        "apiAutomationIds": [
          "TC-LRA-API-008"
        ],
        "uiAutomationIds": []
      },
      {
        "testId": "TC-LRA-UI-001",
        "featureId": "REQ-LOC-REGION-ARCHIVE",
        "acKey": "AC-01",
        "title": "реальна картка, три ролі, режим у title, один рядок на регіон, клік на назву й URL регіону.",
        "description": "StorageRegionArchiveUiTest#cardShowsMergedRolesModeAndNavigableRegion; AC=AC-01; suite=location-region-archive.\nреальна картка, три ролі, режим у title, один рядок на регіон, клік на назву й URL регіону.",
        "preconditions": "ERP dev. ADMIN створює власні динамічні локації та регіони; рольові тести — окремий actor locations.view + LOCATION location.read на власну target; locations.manage відсутній.",
        "testData": "Власні ID та ra- маркер; cleanup у alwaysRun з GET readback. Без фіксованих локацій.",
        "expectedResult": "реальна картка, три ролі, режим у title, один рядок на регіон, клік на назву й URL регіону.",
        "steps": [
          {
            "stepOrder": 1,
            "actionText": "реальна картка, три ролі, режим у title, один рядок на регіон, клік на назву й URL регіону.",
            "expectedText": "реальна картка, три ролі, режим у title, один рядок на регіон, клік на назву й URL регіону."
          }
        ],
        "status": "ACTIVE",
        "priority": "HIGH",
        "severity": "MAJOR",
        "testType": "UI",
        "tags": "locations,regions,archive,dev,automated",
        "automation": true,
        "apiAutomationIds": [],
        "uiAutomationIds": [
          "TC-LRA-UI-001"
        ]
      },
      {
        "testId": "TC-LRA-UI-002",
        "featureId": "REQ-LOC-REGION-ARCHIVE",
        "acKey": "AC-02",
        "title": "точний порожній стан",
        "description": "StorageRegionArchiveUiTest#emptyAndArchivedCardsKeepRegionSection; AC=AC-02; suite=location-region-archive.\nточний порожній стан; архівована картка з двома регіонами й ролями.",
        "preconditions": "ERP dev. ADMIN створює власні динамічні локації та регіони; рольові тести — окремий actor locations.view + LOCATION location.read на власну target; locations.manage відсутній.",
        "testData": "Власні ID та ra- маркер; cleanup у alwaysRun з GET readback. Без фіксованих локацій.",
        "expectedResult": "точний порожній стан; архівована картка з двома регіонами й ролями.",
        "steps": [
          {
            "stepOrder": 1,
            "actionText": "точний порожній стан; архівована картка з двома регіонами й ролями.",
            "expectedText": "точний порожній стан; архівована картка з двома регіонами й ролями."
          }
        ],
        "status": "ACTIVE",
        "priority": "HIGH",
        "severity": "MAJOR",
        "testType": "UI",
        "tags": "locations,regions,archive,dev,automated",
        "automation": true,
        "apiAutomationIds": [],
        "uiAutomationIds": [
          "TC-LRA-UI-002"
        ]
      },
      {
        "testId": "TC-LRA-UI-003",
        "featureId": "REQ-LOC-REGION-ARCHIVE",
        "acKey": "AC-03",
        "title": "п'ять входів: картка, список, ієрархія, закриття точки, архівування екіпажу на закритті точки",
        "description": "StorageRegionArchiveUiTest#everyManualEntryShowsRegionsAndCancelDoesNotMutate; AC=AC-03; suite=location-region-archive.\nп'ять входів: картка, список, ієрархія, закриття точки, архівування екіпажу на закритті точки; список/ролі до архівування, Cancel та GET незмінного стану.",
        "preconditions": "ERP dev. ADMIN створює власні динамічні локації та регіони; рольові тести — окремий actor locations.view + LOCATION location.read на власну target; locations.manage відсутній.",
        "testData": "Власні ID та ra- маркер; cleanup у alwaysRun з GET readback. Без фіксованих локацій.",
        "expectedResult": "п'ять входів: картка, список, ієрархія, закриття точки, архівування екіпажу на закритті точки; список/ролі до архівування, Cancel та GET незмінного стану.",
        "steps": [
          {
            "stepOrder": 1,
            "actionText": "п'ять входів: картка, список, ієрархія, закриття точки, архівування екіпажу на закритті точки; список/ролі до архівування, Cancel та GET незмінного стану.",
            "expectedText": "п'ять входів: картка, список, ієрархія, закриття точки, архівування екіпажу на закритті точки; список/ролі до архівування, Cancel та GET незмінного стану."
          }
        ],
        "status": "ACTIVE",
        "priority": "HIGH",
        "severity": "MAJOR",
        "testType": "UI",
        "tags": "locations,regions,archive,dev,automated",
        "automation": true,
        "apiAutomationIds": [],
        "uiAutomationIds": [
          "TC-LRA-UI-003"
        ]
      },
      {
        "testId": "TC-LRA-UI-004",
        "featureId": "REQ-LOC-REGION-ARCHIVE",
        "acKey": "AC-04",
        "title": "обидва реальні UI-вибори, перевірка query і GET, UI unarchive та повторний GET.",
        "description": "StorageRegionArchiveUiTest#bothUiChoicesPersistAndUnarchiveDoesNotRestoreRemovedLinks; AC=AC-04, AC-05, AC-08; suite=location-region-archive.\nобидва реальні UI-вибори, перевірка query і GET, UI unarchive та повторний GET.",
        "preconditions": "ERP dev. ADMIN створює власні динамічні локації та регіони; рольові тести — окремий actor locations.view + LOCATION location.read на власну target; locations.manage відсутній.",
        "testData": "Власні ID та ra- маркер; cleanup у alwaysRun з GET readback. Без фіксованих локацій.",
        "expectedResult": "обидва реальні UI-вибори, перевірка query і GET, UI unarchive та повторний GET.",
        "steps": [
          {
            "stepOrder": 1,
            "actionText": "обидва реальні UI-вибори, перевірка query і GET, UI unarchive та повторний GET.",
            "expectedText": "обидва реальні UI-вибори, перевірка query і GET, UI unarchive та повторний GET."
          }
        ],
        "status": "ACTIVE",
        "priority": "HIGH",
        "severity": "MAJOR",
        "testType": "UI",
        "tags": "locations,regions,archive,dev,automated",
        "automation": true,
        "apiAutomationIds": [],
        "uiAutomationIds": [
          "TC-LRA-UI-004"
        ]
      },
      {
        "testId": "TC-LRA-UI-005",
        "featureId": "REQ-LOC-REGION-ARCHIVE",
        "acKey": "AC-10",
        "title": "погоджений користувачем поточний заголовок, опис, радіовибір KEEP_ALL/UNENROLL_ALL, KEEP_ALL за замовчуванням, єдина кнопка «Архівувати», Cancel та незмінні GET snapshots до підтвердження",
        "description": "StorageRegionArchiveUiTest#archiveDialogUsesAgreedQuestionAndActionLabels; AC=AC-10; suite=location-region-archive.\nпогоджений користувачем поточний заголовок, опис, радіовибір KEEP_ALL/UNENROLL_ALL, KEEP_ALL за замовчуванням, єдина кнопка «Архівувати», Cancel та незмінні GET snapshots до підтвердження; screenshots обох виборів. Попередній FAIL за старим текстовим контрактом зберігається в історії прогону 451.",
        "preconditions": "ERP dev. ADMIN створює власні динамічні локації та регіони; рольові тести — окремий actor locations.view + LOCATION location.read на власну target; locations.manage відсутній.",
        "testData": "Власні ID та ra- маркер; cleanup у alwaysRun з GET readback. Без фіксованих локацій.",
        "expectedResult": "погоджений користувачем поточний заголовок, опис, радіовибір KEEP_ALL/UNENROLL_ALL, KEEP_ALL за замовчуванням, єдина кнопка «Архівувати», Cancel та незмінні GET snapshots до підтвердження; screenshots обох виборів. Попередній FAIL за старим текстовим контрактом зберігається в історії прогону 451.",
        "steps": [
          {
            "stepOrder": 1,
            "actionText": "погоджений користувачем поточний заголовок, опис, радіовибір KEEP_ALL/UNENROLL_ALL, KEEP_ALL за замовчуванням, єдина кнопка «Архівувати», Cancel та незмінні GET snapshots до підтвердження; screenshots обох виборів. Попередній FAIL за старим текстовим контрактом зберігається в історії прогону 451.",
            "expectedText": "погоджений користувачем поточний заголовок, опис, радіовибір KEEP_ALL/UNENROLL_ALL, KEEP_ALL за замовчуванням, єдина кнопка «Архівувати», Cancel та незмінні GET snapshots до підтвердження; screenshots обох виборів. Попередній FAIL за старим текстовим контрактом зберігається в історії прогону 451."
          }
        ],
        "status": "ACTIVE",
        "priority": "HIGH",
        "severity": "MAJOR",
        "testType": "UI",
        "tags": "locations,regions,archive,dev,automated",
        "automation": true,
        "apiAutomationIds": [],
        "uiAutomationIds": [
          "TC-LRA-UI-005"
        ]
      },
      {
        "testId": "TC-LRA-UI-006",
        "featureId": "REQ-LOC-REGION-ARCHIVE",
        "acKey": "AC-09",
        "title": "новий читач locations.view + LOCATION location.read на target без locations.manage бачить регіони",
        "description": "StorageRegionArchiveUiTest#readerSeesRegionsWithoutMutationActions; AC=AC-09; suite=location-region-archive.\nновий читач locations.view + LOCATION location.read на target без locations.manage бачить регіони; немає архівування, додавання чи вилучення.",
        "preconditions": "ERP dev. ADMIN створює власні динамічні локації та регіони; рольові тести — окремий actor locations.view + LOCATION location.read на власну target; locations.manage відсутній.",
        "testData": "Власні ID та ra- маркер; cleanup у alwaysRun з GET readback. Без фіксованих локацій.",
        "expectedResult": "новий читач locations.view + LOCATION location.read на target без locations.manage бачить регіони; немає архівування, додавання чи вилучення.",
        "steps": [
          {
            "stepOrder": 1,
            "actionText": "новий читач locations.view + LOCATION location.read на target без locations.manage бачить регіони; немає архівування, додавання чи вилучення.",
            "expectedText": "новий читач locations.view + LOCATION location.read на target без locations.manage бачить регіони; немає архівування, додавання чи вилучення."
          }
        ],
        "status": "ACTIVE",
        "priority": "HIGH",
        "severity": "MAJOR",
        "testType": "UI",
        "tags": "locations,regions,archive,dev,automated",
        "automation": true,
        "apiAutomationIds": [],
        "uiAutomationIds": [
          "TC-LRA-UI-006"
        ]
      },
      {
        "testId": "TC-LRA-API-009",
        "featureId": "REQ-LOC-REGION-ARCHIVE",
        "acKey": "AC-01",
        "title": "локація тільки RECIPIENT у FULL_ACCESS/REGIONS без MEMBER/LOCATION",
        "description": "StorageRegionArchiveTest#recipientOnlyRegionsAreListedBeforeAndAfterArchive; AC=AC-01, AC-02; suite=location-region-archive.\nлокація тільки RECIPIENT у FULL_ACCESS/REGIONS без MEMBER/LOCATION; обидва регіони мають бути в списку до і після KEEP_ALL. Відсутність такої ролі не узгоджуємо з SQL-фільтром.",
        "preconditions": "ERP dev. ADMIN створює власні динамічні локації та регіони; рольові тести — окремий actor locations.view + LOCATION location.read на власну target; locations.manage відсутній.",
        "testData": "Власні ID та ra- маркер; cleanup у alwaysRun з GET readback. Без фіксованих локацій.",
        "expectedResult": "локація тільки RECIPIENT у FULL_ACCESS/REGIONS без MEMBER/LOCATION; обидва регіони мають бути в списку до і після KEEP_ALL. Відсутність такої ролі не узгоджуємо з SQL-фільтром.",
        "steps": [
          {
            "stepOrder": 1,
            "actionText": "локація тільки RECIPIENT у FULL_ACCESS/REGIONS без MEMBER/LOCATION; обидва регіони мають бути в списку до і після KEEP_ALL. Відсутність такої ролі не узгоджуємо з SQL-фільтром.",
            "expectedText": "локація тільки RECIPIENT у FULL_ACCESS/REGIONS без MEMBER/LOCATION; обидва регіони мають бути в списку до і після KEEP_ALL. Відсутність такої ролі не узгоджуємо з SQL-фільтром."
          }
        ],
        "status": "ACTIVE",
        "priority": "HIGH",
        "severity": "MAJOR",
        "testType": "FUNCTIONAL",
        "tags": "locations,regions,archive,dev,automated",
        "automation": true,
        "apiAutomationIds": [
          "TC-LRA-API-009"
        ],
        "uiAutomationIds": []
      },
      {
        "testId": "TC-LRA-UI-007",
        "featureId": "REQ-LOC-REGION-ARCHIVE",
        "acKey": "AC-01",
        "title": "реальна картка одержувача без інших ролей показує посилання, режим і RECIPIENT.",
        "description": "StorageRegionArchiveUiTest#recipientOnlyRegionIsVisibleInCard; AC=AC-01; suite=location-region-archive.\nреальна картка одержувача без інших ролей показує посилання, режим і RECIPIENT.",
        "preconditions": "ERP dev. ADMIN створює власні динамічні локації та регіони; рольові тести — окремий actor locations.view + LOCATION location.read на власну target; locations.manage відсутній.",
        "testData": "Власні ID та ra- маркер; cleanup у alwaysRun з GET readback. Без фіксованих локацій.",
        "expectedResult": "реальна картка одержувача без інших ролей показує посилання, режим і RECIPIENT.",
        "steps": [
          {
            "stepOrder": 1,
            "actionText": "реальна картка одержувача без інших ролей показує посилання, режим і RECIPIENT.",
            "expectedText": "реальна картка одержувача без інших ролей показує посилання, режим і RECIPIENT."
          }
        ],
        "status": "ACTIVE",
        "priority": "HIGH",
        "severity": "MAJOR",
        "testType": "UI",
        "tags": "locations,regions,archive,dev,automated",
        "automation": true,
        "apiAutomationIds": [],
        "uiAutomationIds": [
          "TC-LRA-UI-007"
        ]
      }
    ]
  }
}
```
