# prod-contract-readback

```json
{
  "endpoint": "http://tcm.local",
  "feature": {
    "id": 200,
    "featureId": "REQ-REGION-ARCHIVE-MARKING",
    "title": "Регіони — позначення архівних локацій і ресурсів",
    "description": "Архівний стан у складі регіону, активні контролі та регресія фільтрів і вилучення.",
    "documentation": "# REQ-REGION-ARCHIVE-MARKING — Архівні записи у регіонах\n\nДжерело: запит користувача 24.11.2026: «Регіони — підсвітити архівні локації і ресурси; як в словнику архівних локацій — перекреслено і бейдж архів».\n\nУточнення користувача 24.11.2026: для локацій погоджено поточне оформлення — приглушена назва без перекреслення та бейдж «Неактивна». Це правило поширюється на вкладки «Локації» та «Учасники». Очікування для ресурсів не змінене. Попередні результати прогонів зберігають історичний контракт.\n\nПовторний запит 25.11.2026 підтверджує AC-02: архівний ресурс у RESOURCES регіоні має перекреслену назву й бейдж «Архів», активний ресурс — звичайне оформлення. Відсутність цих ознак після пошуку та reload є дефектом. Перед архівацією автотести додатково перевіряють оформлення обох активних записів; стани окремих сутностей підтверджуються повторними GET та зберігаються в доказах.\n\nОстаннє явне уточнення користувача 25.11.2026 скасовує попереднє очікування для ресурсів: «приглушена назва та “Неактивний”, без перекреслення — вважаємо правильним». Чинний контракт нижче оновлено за цією домовленістю; дефект оформлення ресурсів знято через зміну погодженої вимоги. Історичні FAIL та докази попереднього контракту зберігаються без зміни статусів.\n\n## Контракт\n\n- **AC-01:** У складі регіону архівні локації на вкладках «Локації» та «Учасники» залишаються видимими; назва приглушена, без перекреслення, поруч бейдж «Неактивна». Бейдж «Архів» для цих локацій не використовується.\n- **AC-02:** На вкладці «Ресурси» архівні ресурси залишаються видимими; назва приглушена, без перекреслення, поруч бейдж «Неактивний». Бейдж «Архів» не використовується.\n- **AC-03:** Активні записи не приглушені, не перекреслені та не мають бейджів «Архів», «Неактивна» або «Неактивний». Після розархівування і повторного відкриття регіону оформлення відповідає активному стану; склад регіону та контрольні записи незмінні.\n- **AC-04:** Пошук за назвою, скидання фільтра та повторне завантаження зберігають правильне оформлення архівного запису.\n- **AC-05:** Архівний запис можна вилучити зі складу регіону через наявний UI; повторний GET підтверджує вилучення тільки вибраного зв’язку, контрольний запис збережено.\n\nAC-03–05 — близька регресія наявної поведінки. Політика доступу не змінюється; перевірка під ADMIN у власних регіонах. Нові правила видимості або можливість додавати вже архівні сутності не визначаються цим запитом. Перевіряється склад регіону, не картка одержувача, історія чи діалоги додавання. Вкладка учасників включена, бо її рядки також є локаціями.\n\n## План та трасування\n\nУсі методи у `StorageRegionArchiveMarkingUiTest`, suite `region-archive-marking`; стани готуються API, екран, вкладки, пошук і вилучення перевіряються реальними UI-діями.\n\n- **TC-RAM-UI-001 [AC-01, AC-03, AC-04]:** `archivedLocationsAreMarked` — власний FULL_ACCESS регіон, архівна та активна локації; початковий екран, пошук, скидання й reload; назва архівної приглушена без перекреслення, бейдж «Неактивна», без бейджа «Архів»; активний контроль без приглушення й статусних бейджів.\n- **TC-RAM-UI-002 [AC-01, AC-03, AC-04]:** `archivedMembersAreMarked` — вкладка учасників відкривається кліком; архівна локація приглушена без перекреслення, бейдж «Неактивна», без «Архів»; перевірити пошук/reset/reload та активний контроль.\n- **TC-RAM-UI-003 [AC-02, AC-03, AC-04]:** `archivedResourcesAreMarked` — власний RESOURCES регіон і два активні ресурси; перевірити UI baseline, архівувати target, GET target active=false/control active=true; приглушена назва target без перекреслення, бейдж «Неактивний», без «Архів»; активний control не приглушений і без статусних бейджів; пошук, скидання й reload зберігають оформлення та склад регіону.\n- **TC-RAM-UI-004 [AC-03]:** `restorationKeepsMembershipAndActiveAppearance` — три варіанти locations/members/resources; active → archive → unarchive, повторний GET і UI reload, точний склад незмінний.\n- **TC-RAM-UI-005 [AC-05]:** `archivedRowsRemainRemovable` — три варіанти; вибір архівного рядка, UI вилучення, повторний GET, контрольний запис і стан сутностей незмінні.\n\nДо виконання усі перевірки заплановані. Фактичні статуси і докази — в окремому звіті прогону.\n\n## Дані та ризики\n\nДинамічні root-локації, recipient і control через StorageRegionArchiveFixture; ізольовані ресурси з маркером часу. Архівування KEEP_ALL; active=false перевіряється GET. AlwaysRun cleanup: видалення власних регіонів, архівація локацій/ресурсів із повторним GET.\n\nОформлення є похідним читанням стану. Зміни залишків, резервування, номерів та конкурентного редагування не входять до фічі; окремий race-сценарій не потрібен. Повна ERP-регресія не запускається: достатні три типи списків, фільтри, відновлення, вилучення та framework suite.\n",
    "module": "REGION",
    "priority": "HIGH",
    "status": "ACTIVE",
    "treeDepth": 2,
    "parentFeatureId": "REQ-REGION-001",
    "acceptanceCriteria": [
      {
        "id": 1023,
        "acId": "AC-01",
        "text": "У складі регіону архівні локації на вкладках «Локації» та «Учасники» залишаються видимими; назва приглушена, без перекреслення, поруч бейдж «Неактивна». Бейдж «Архів» для цих локацій не використовується.",
        "featureDbId": 200,
        "featureId": "REQ-REGION-ARCHIVE-MARKING",
        "featureTitle": "Регіони — позначення архівних локацій і ресурсів",
        "testIds": [
          "TC-RAM-UI-001",
          "TC-RAM-UI-002"
        ]
      },
      {
        "id": 1024,
        "acId": "AC-02",
        "text": "На вкладці «Ресурси» архівні ресурси залишаються видимими; назва приглушена, без перекреслення, поруч бейдж «Неактивний». Бейдж «Архів» не використовується.",
        "featureDbId": 200,
        "featureId": "REQ-REGION-ARCHIVE-MARKING",
        "featureTitle": "Регіони — позначення архівних локацій і ресурсів",
        "testIds": [
          "TC-RAM-UI-003"
        ]
      },
      {
        "id": 1025,
        "acId": "AC-03",
        "text": "Активні записи не приглушені, не перекреслені та не мають бейджів «Архів», «Неактивна» або «Неактивний». Після розархівування і повторного відкриття регіону оформлення відповідає активному стану; склад регіону та контрольні записи незмінні.",
        "featureDbId": 200,
        "featureId": "REQ-REGION-ARCHIVE-MARKING",
        "featureTitle": "Регіони — позначення архівних локацій і ресурсів",
        "testIds": [
          "TC-RAM-UI-004"
        ]
      },
      {
        "id": 1026,
        "acId": "AC-04",
        "text": "Пошук за назвою, скидання фільтра та повторне завантаження зберігають правильне оформлення архівного запису.",
        "featureDbId": 200,
        "featureId": "REQ-REGION-ARCHIVE-MARKING",
        "featureTitle": "Регіони — позначення архівних локацій і ресурсів",
        "testIds": []
      },
      {
        "id": 1027,
        "acId": "AC-05",
        "text": "Архівний запис можна вилучити зі складу регіону через наявний UI; повторний GET підтверджує вилучення тільки вибраного зв’язку, контрольний запис збережено.",
        "featureDbId": 200,
        "featureId": "REQ-REGION-ARCHIVE-MARKING",
        "featureTitle": "Регіони — позначення архівних локацій і ресурсів",
        "testIds": [
          "TC-RAM-UI-005"
        ]
      }
    ]
  },
  "cases": [
    {
      "id": 2470,
      "testId": "TC-RAM-UI-001",
      "title": "власний FULL_ACCESS регіон, архівна та активна локації",
      "description": "StorageRegionArchiveMarkingUiTest#archivedLocationsAreMarked; AC=AC-01, AC-03, AC-04; suite=region-archive-marking.\nвласний FULL_ACCESS регіон, архівна та активна локації; початковий екран, пошук, скидання й reload; назва архівної приглушена без перекреслення, бейдж «Неактивна», без бейджа «Архів»; активний контроль без приглушення й статусних бейджів.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN; тільки динамічні власні локації, регіони та ресурси.",
      "testData": "Маркер ra-mark / ram; active і archived пара; alwaysRun cleanup з повторним GET.",
      "expectedResult": "власний FULL_ACCESS регіон, архівна та активна локації; початковий екран, пошук, скидання й reload; назва архівної приглушена без перекреслення, бейдж «Неактивна», без бейджа «Архів»; активний контроль без приглушення й статусних бейджів.",
      "tags": "regions,archive,marking,dev",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-RAM-UI-001"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-11-24T17:10:29",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1023,
      "acId": "AC-01",
      "featureDbId": 200,
      "featureId": "REQ-REGION-ARCHIVE-MARKING",
      "featureTitle": "Регіони — позначення архівних локацій і ресурсів",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "власний FULL_ACCESS регіон, архівна та активна локації; початковий екран, пошук, скидання й reload; назва архівної приглушена без перекреслення, бейдж «Неактивна», без бейджа «Архів»; активний контроль без приглушення й статусних бейджів.",
          "expectedText": "власний FULL_ACCESS регіон, архівна та активна локації; початковий екран, пошук, скидання й reload; назва архівної приглушена без перекреслення, бейдж «Неактивна», без бейджа «Архів»; активний контроль без приглушення й статусних бейджів."
        }
      ],
      "createdAt": "2026-11-24T15:09:47.402123",
      "updatedAt": "2026-11-25T14:48:55.899304"
    },
    {
      "id": 2471,
      "testId": "TC-RAM-UI-002",
      "title": "вкладка учасників відкривається кліком",
      "description": "StorageRegionArchiveMarkingUiTest#archivedMembersAreMarked; AC=AC-01, AC-03, AC-04; suite=region-archive-marking.\nвкладка учасників відкривається кліком; архівна локація приглушена без перекреслення, бейдж «Неактивна», без «Архів»; перевірити пошук/reset/reload та активний контроль.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN; тільки динамічні власні локації, регіони та ресурси.",
      "testData": "Маркер ra-mark / ram; active і archived пара; alwaysRun cleanup з повторним GET.",
      "expectedResult": "вкладка учасників відкривається кліком; архівна локація приглушена без перекреслення, бейдж «Неактивна», без «Архів»; перевірити пошук/reset/reload та активний контроль.",
      "tags": "regions,archive,marking,dev",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-RAM-UI-002"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-11-24T17:11:04",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1023,
      "acId": "AC-01",
      "featureDbId": 200,
      "featureId": "REQ-REGION-ARCHIVE-MARKING",
      "featureTitle": "Регіони — позначення архівних локацій і ресурсів",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "вкладка учасників відкривається кліком; архівна локація приглушена без перекреслення, бейдж «Неактивна», без «Архів»; перевірити пошук/reset/reload та активний контроль.",
          "expectedText": "вкладка учасників відкривається кліком; архівна локація приглушена без перекреслення, бейдж «Неактивна», без «Архів»; перевірити пошук/reset/reload та активний контроль."
        }
      ],
      "createdAt": "2026-11-24T15:09:47.698296",
      "updatedAt": "2026-11-25T14:48:56.162047"
    },
    {
      "id": 2472,
      "testId": "TC-RAM-UI-003",
      "title": "власний RESOURCES регіон і два активні ресурси",
      "description": "StorageRegionArchiveMarkingUiTest#archivedResourcesAreMarked; AC=AC-02, AC-03, AC-04; suite=region-archive-marking.\nвласний RESOURCES регіон і два активні ресурси; перевірити UI baseline, архівувати target, GET target active=false/control active=true; приглушена назва target без перекреслення, бейдж «Неактивний», без «Архів»; активний control не приглушений і без статусних бейджів; пошук, скидання й reload зберігають оформлення та склад регіону.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN; тільки динамічні власні локації, регіони та ресурси.",
      "testData": "Маркер ra-mark / ram; active і archived пара; alwaysRun cleanup з повторним GET.",
      "expectedResult": "власний RESOURCES регіон і два активні ресурси; перевірити UI baseline, архівувати target, GET target active=false/control active=true; приглушена назва target без перекреслення, бейдж «Неактивний», без «Архів»; активний control не приглушений і без статусних бейджів; пошук, скидання й reload зберігають оформлення та склад регіону.",
      "tags": "regions,archive,marking,dev",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-RAM-UI-003"
      ],
      "parameterized": false,
      "executionStatus": "FAIL",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-11-24T17:11:19",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1024,
      "acId": "AC-02",
      "featureDbId": 200,
      "featureId": "REQ-REGION-ARCHIVE-MARKING",
      "featureTitle": "Регіони — позначення архівних локацій і ресурсів",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "власний RESOURCES регіон і два активні ресурси; перевірити UI baseline, архівувати target, GET target active=false/control active=true; приглушена назва target без перекреслення, бейдж «Неактивний», без «Архів»; активний control не приглушений і без статусних бейджів; пошук, скидання й reload зберігають оформлення та склад регіону.",
          "expectedText": "власний RESOURCES регіон і два активні ресурси; перевірити UI baseline, архівувати target, GET target active=false/control active=true; приглушена назва target без перекреслення, бейдж «Неактивний», без «Архів»; активний control не приглушений і без статусних бейджів; пошук, скидання й reload зберігають оформлення та склад регіону."
        }
      ],
      "createdAt": "2026-11-24T15:09:47.932611",
      "updatedAt": "2026-11-25T14:48:56.473353"
    },
    {
      "id": 2473,
      "testId": "TC-RAM-UI-004",
      "title": "три варіанти locations/members/resources",
      "description": "StorageRegionArchiveMarkingUiTest#restorationKeepsMembershipAndActiveAppearance; AC=AC-03; suite=region-archive-marking.\nтри варіанти locations/members/resources; active → archive → unarchive, повторний GET і UI reload, точний склад незмінний.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN; тільки динамічні власні локації, регіони та ресурси.",
      "testData": "Маркер ra-mark / ram; active і archived пара; alwaysRun cleanup з повторним GET.",
      "expectedResult": "три варіанти locations/members/resources; active → archive → unarchive, повторний GET і UI reload, точний склад незмінний.",
      "tags": "regions,archive,marking,dev",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-RAM-UI-004"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-11-24T17:12:18",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1025,
      "acId": "AC-03",
      "featureDbId": 200,
      "featureId": "REQ-REGION-ARCHIVE-MARKING",
      "featureTitle": "Регіони — позначення архівних локацій і ресурсів",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "три варіанти locations/members/resources; active → archive → unarchive, повторний GET і UI reload, точний склад незмінний.",
          "expectedText": "три варіанти locations/members/resources; active → archive → unarchive, повторний GET і UI reload, точний склад незмінний."
        }
      ],
      "createdAt": "2026-11-24T15:09:48.211567",
      "updatedAt": "2026-11-25T14:48:56.784134"
    },
    {
      "id": 2474,
      "testId": "TC-RAM-UI-005",
      "title": "три варіанти",
      "description": "StorageRegionArchiveMarkingUiTest#archivedRowsRemainRemovable; AC=AC-05; suite=region-archive-marking.\nтри варіанти; вибір архівного рядка, UI вилучення, повторний GET, контрольний запис і стан сутностей незмінні.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN; тільки динамічні власні локації, регіони та ресурси.",
      "testData": "Маркер ra-mark / ram; active і archived пара; alwaysRun cleanup з повторним GET.",
      "expectedResult": "три варіанти; вибір архівного рядка, UI вилучення, повторний GET, контрольний запис і стан сутностей незмінні.",
      "tags": "regions,archive,marking,dev",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-RAM-UI-005"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-11-24T17:11:36",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1027,
      "acId": "AC-05",
      "featureDbId": 200,
      "featureId": "REQ-REGION-ARCHIVE-MARKING",
      "featureTitle": "Регіони — позначення архівних локацій і ресурсів",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "три варіанти; вибір архівного рядка, UI вилучення, повторний GET, контрольний запис і стан сутностей незмінні.",
          "expectedText": "три варіанти; вибір архівного рядка, UI вилучення, повторний GET, контрольний запис і стан сутностей незмінні."
        }
      ],
      "createdAt": "2026-11-24T15:09:48.446381",
      "updatedAt": "2026-11-25T14:48:57.054161"
    }
  ],
  "verified": true
}
```
