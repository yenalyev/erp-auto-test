# tcm-pending-contract

```json
{
  "feature": {
    "featureId": "REQ-REGION-ARCHIVE-MARKING",
    "parentFeatureId": "REQ-REGION-001",
    "module": "STR",
    "title": "Регіони — позначення архівних локацій і ресурсів",
    "priority": "HIGH",
    "description": "Архівний стан у складі регіону, активні контролі та регресія фільтрів і вилучення.",
    "documentation": "# REQ-REGION-ARCHIVE-MARKING — Архівні записи у регіонах\n\nДжерело: запит користувача 24.11.2026: «Регіони — підсвітити архівні локації і ресурси; як в словнику архівних локацій — перекреслено і бейдж архів».\n\nУточнення користувача 24.11.2026: для локацій погоджено поточне оформлення — приглушена назва без перекреслення та бейдж «Неактивна». Це правило поширюється на вкладки «Локації» та «Учасники». Очікування для ресурсів не змінене. Попередні результати прогонів зберігають історичний контракт.\n\nПовторний запит 25.11.2026 підтверджує AC-02: архівний ресурс у RESOURCES регіоні має перекреслену назву й бейдж «Архів», активний ресурс — звичайне оформлення. Відсутність цих ознак після пошуку та reload є дефектом. Перед архівацією автотести додатково перевіряють оформлення обох активних записів; стани окремих сутностей підтверджуються повторними GET та зберігаються в доказах.\n\n## Контракт\n\n- **AC-01:** У складі регіону архівні локації на вкладках «Локації» та «Учасники» залишаються видимими; назва приглушена, без перекреслення, поруч бейдж «Неактивна». Бейдж «Архів» для цих локацій не використовується.\n- **AC-02:** На вкладці «Ресурси» архівні ресурси залишаються видимими, назва перекреслена і поруч є бейдж «Архів».\n- **AC-03:** Активні записи не перекреслені та не мають бейджів «Архів» або «Неактивна»; назви активних локацій не приглушені. Після розархівування і повторного відкриття регіону оформлення відповідає активному стану; склад регіону та контрольні записи незмінні.\n- **AC-04:** Пошук за назвою, скидання фільтра та повторне завантаження зберігають правильне оформлення архівного запису.\n- **AC-05:** Архівний запис можна вилучити зі складу регіону через наявний UI; повторний GET підтверджує вилучення тільки вибраного зв’язку, контрольний запис збережено.\n\nAC-03–05 — близька регресія наявної поведінки. Політика доступу не змінюється; перевірка під ADMIN у власних регіонах. Нові правила видимості або можливість додавати вже архівні сутності не визначаються цим запитом. Перевіряється склад регіону, не картка одержувача, історія чи діалоги додавання. Вкладка учасників включена, бо її рядки також є локаціями.\n\n## План та трасування\n\nУсі методи у `StorageRegionArchiveMarkingUiTest`, suite `region-archive-marking`; стани готуються API, екран, вкладки, пошук і вилучення перевіряються реальними UI-діями.\n\n- **TC-RAM-UI-001 [AC-01, AC-03, AC-04]:** `archivedLocationsAreMarked` — власний FULL_ACCESS регіон, архівна та активна локації; початковий екран, пошук, скидання й reload; назва архівної приглушена без перекреслення, бейдж «Неактивна», без бейджа «Архів»; активний контроль без приглушення й статусних бейджів.\n- **TC-RAM-UI-002 [AC-01, AC-03, AC-04]:** `archivedMembersAreMarked` — вкладка учасників відкривається кліком; архівна локація приглушена без перекреслення, бейдж «Неактивна», без «Архів»; перевірити пошук/reset/reload та активний контроль.\n- **TC-RAM-UI-003 [AC-02, AC-03, AC-04]:** `archivedResourcesAreMarked` — власний RESOURCES регіон і два активні ресурси; перевірити UI baseline, архівувати target, GET target active=false/control active=true; перекреслена назва target й бейдж «Архів», активний control без статусних бейджів; пошук, скидання й reload зберігають оформлення та склад регіону.\n- **TC-RAM-UI-004 [AC-03]:** `restorationKeepsMembershipAndActiveAppearance` — три варіанти locations/members/resources; active → archive → unarchive, повторний GET і UI reload, точний склад незмінний.\n- **TC-RAM-UI-005 [AC-05]:** `archivedRowsRemainRemovable` — три варіанти; вибір архівного рядка, UI вилучення, повторний GET, контрольний запис і стан сутностей незмінні.\n\nДо виконання усі перевірки заплановані. Фактичні статуси і докази — в окремому звіті прогону.\n\n## Дані та ризики\n\nДинамічні root-локації, recipient і control через StorageRegionArchiveFixture; ізольовані ресурси з маркером часу. Архівування KEEP_ALL; active=false перевіряється GET. AlwaysRun cleanup: видалення власних регіонів, архівація локацій/ресурсів із повторним GET.\n\nОформлення є похідним читанням стану. Зміни залишків, резервування, номерів та конкурентного редагування не входять до фічі; окремий race-сценарій не потрібен. Повна ERP-регресія не запускається: достатні три типи списків, фільтри, відновлення, вилучення та framework suite.\n"
  },
  "criteria": [
    {
      "featureId": "REQ-REGION-ARCHIVE-MARKING",
      "acKey": "AC-01",
      "text": "У складі регіону архівні локації на вкладках «Локації» та «Учасники» залишаються видимими; назва приглушена, без перекреслення, поруч бейдж «Неактивна». Бейдж «Архів» для цих локацій не використовується."
    },
    {
      "featureId": "REQ-REGION-ARCHIVE-MARKING",
      "acKey": "AC-02",
      "text": "На вкладці «Ресурси» архівні ресурси залишаються видимими, назва перекреслена і поруч є бейдж «Архів»."
    },
    {
      "featureId": "REQ-REGION-ARCHIVE-MARKING",
      "acKey": "AC-03",
      "text": "Активні записи не перекреслені та не мають бейджів «Архів» або «Неактивна»; назви активних локацій не приглушені. Після розархівування і повторного відкриття регіону оформлення відповідає активному стану; склад регіону та контрольні записи незмінні."
    },
    {
      "featureId": "REQ-REGION-ARCHIVE-MARKING",
      "acKey": "AC-04",
      "text": "Пошук за назвою, скидання фільтра та повторне завантаження зберігають правильне оформлення архівного запису."
    },
    {
      "featureId": "REQ-REGION-ARCHIVE-MARKING",
      "acKey": "AC-05",
      "text": "Архівний запис можна вилучити зі складу регіону через наявний UI; повторний GET підтверджує вилучення тільки вибраного зв’язку, контрольний запис збережено."
    }
  ],
  "cases": [
    {
      "testId": "TC-RAM-UI-001",
      "featureId": "REQ-REGION-ARCHIVE-MARKING",
      "acKey": "AC-01",
      "title": "власний FULL_ACCESS регіон, архівна та активна локації",
      "description": "StorageRegionArchiveMarkingUiTest#archivedLocationsAreMarked; AC=AC-01, AC-03, AC-04; suite=region-archive-marking.\nвласний FULL_ACCESS регіон, архівна та активна локації; початковий екран, пошук, скидання й reload; назва архівної приглушена без перекреслення, бейдж «Неактивна», без бейджа «Архів»; активний контроль без приглушення й статусних бейджів.",
      "preconditions": "ERP dev; ADMIN; тільки динамічні власні локації, регіони та ресурси.",
      "testData": "Маркер ra-mark / ram; active і archived пара; alwaysRun cleanup з повторним GET.",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "власний FULL_ACCESS регіон, архівна та активна локації; початковий екран, пошук, скидання й reload; назва архівної приглушена без перекреслення, бейдж «Неактивна», без бейджа «Архів»; активний контроль без приглушення й статусних бейджів.",
          "expectedText": "власний FULL_ACCESS регіон, архівна та активна локації; початковий екран, пошук, скидання й reload; назва архівної приглушена без перекреслення, бейдж «Неактивна», без бейджа «Архів»; активний контроль без приглушення й статусних бейджів."
        }
      ],
      "expectedResult": "власний FULL_ACCESS регіон, архівна та активна локації; початковий екран, пошук, скидання й reload; назва архівної приглушена без перекреслення, бейдж «Неактивна», без бейджа «Архів»; активний контроль без приглушення й статусних бейджів.",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "tags": "regions,archive,marking,dev",
      "automation": true,
      "uiAutomationIds": [
        "TC-RAM-UI-001"
      ],
      "apiAutomationIds": []
    },
    {
      "testId": "TC-RAM-UI-002",
      "featureId": "REQ-REGION-ARCHIVE-MARKING",
      "acKey": "AC-01",
      "title": "вкладка учасників відкривається кліком",
      "description": "StorageRegionArchiveMarkingUiTest#archivedMembersAreMarked; AC=AC-01, AC-03, AC-04; suite=region-archive-marking.\nвкладка учасників відкривається кліком; архівна локація приглушена без перекреслення, бейдж «Неактивна», без «Архів»; перевірити пошук/reset/reload та активний контроль.",
      "preconditions": "ERP dev; ADMIN; тільки динамічні власні локації, регіони та ресурси.",
      "testData": "Маркер ra-mark / ram; active і archived пара; alwaysRun cleanup з повторним GET.",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "вкладка учасників відкривається кліком; архівна локація приглушена без перекреслення, бейдж «Неактивна», без «Архів»; перевірити пошук/reset/reload та активний контроль.",
          "expectedText": "вкладка учасників відкривається кліком; архівна локація приглушена без перекреслення, бейдж «Неактивна», без «Архів»; перевірити пошук/reset/reload та активний контроль."
        }
      ],
      "expectedResult": "вкладка учасників відкривається кліком; архівна локація приглушена без перекреслення, бейдж «Неактивна», без «Архів»; перевірити пошук/reset/reload та активний контроль.",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "tags": "regions,archive,marking,dev",
      "automation": true,
      "uiAutomationIds": [
        "TC-RAM-UI-002"
      ],
      "apiAutomationIds": []
    },
    {
      "testId": "TC-RAM-UI-003",
      "featureId": "REQ-REGION-ARCHIVE-MARKING",
      "acKey": "AC-02",
      "title": "власний RESOURCES регіон і два активні ресурси",
      "description": "StorageRegionArchiveMarkingUiTest#archivedResourcesAreMarked; AC=AC-02, AC-03, AC-04; suite=region-archive-marking.\nвласний RESOURCES регіон і два активні ресурси; перевірити UI baseline, архівувати target, GET target active=false/control active=true; перекреслена назва target й бейдж «Архів», активний control без статусних бейджів; пошук, скидання й reload зберігають оформлення та склад регіону.",
      "preconditions": "ERP dev; ADMIN; тільки динамічні власні локації, регіони та ресурси.",
      "testData": "Маркер ra-mark / ram; active і archived пара; alwaysRun cleanup з повторним GET.",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "власний RESOURCES регіон і два активні ресурси; перевірити UI baseline, архівувати target, GET target active=false/control active=true; перекреслена назва target й бейдж «Архів», активний control без статусних бейджів; пошук, скидання й reload зберігають оформлення та склад регіону.",
          "expectedText": "власний RESOURCES регіон і два активні ресурси; перевірити UI baseline, архівувати target, GET target active=false/control active=true; перекреслена назва target й бейдж «Архів», активний control без статусних бейджів; пошук, скидання й reload зберігають оформлення та склад регіону."
        }
      ],
      "expectedResult": "власний RESOURCES регіон і два активні ресурси; перевірити UI baseline, архівувати target, GET target active=false/control active=true; перекреслена назва target й бейдж «Архів», активний control без статусних бейджів; пошук, скидання й reload зберігають оформлення та склад регіону.",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "tags": "regions,archive,marking,dev",
      "automation": true,
      "uiAutomationIds": [
        "TC-RAM-UI-003"
      ],
      "apiAutomationIds": []
    },
    {
      "testId": "TC-RAM-UI-004",
      "featureId": "REQ-REGION-ARCHIVE-MARKING",
      "acKey": "AC-03",
      "title": "три варіанти locations/members/resources",
      "description": "StorageRegionArchiveMarkingUiTest#restorationKeepsMembershipAndActiveAppearance; AC=AC-03; suite=region-archive-marking.\nтри варіанти locations/members/resources; active → archive → unarchive, повторний GET і UI reload, точний склад незмінний.",
      "preconditions": "ERP dev; ADMIN; тільки динамічні власні локації, регіони та ресурси.",
      "testData": "Маркер ra-mark / ram; active і archived пара; alwaysRun cleanup з повторним GET.",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "три варіанти locations/members/resources; active → archive → unarchive, повторний GET і UI reload, точний склад незмінний.",
          "expectedText": "три варіанти locations/members/resources; active → archive → unarchive, повторний GET і UI reload, точний склад незмінний."
        }
      ],
      "expectedResult": "три варіанти locations/members/resources; active → archive → unarchive, повторний GET і UI reload, точний склад незмінний.",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "tags": "regions,archive,marking,dev",
      "automation": true,
      "uiAutomationIds": [
        "TC-RAM-UI-004"
      ],
      "apiAutomationIds": []
    },
    {
      "testId": "TC-RAM-UI-005",
      "featureId": "REQ-REGION-ARCHIVE-MARKING",
      "acKey": "AC-05",
      "title": "три варіанти",
      "description": "StorageRegionArchiveMarkingUiTest#archivedRowsRemainRemovable; AC=AC-05; suite=region-archive-marking.\nтри варіанти; вибір архівного рядка, UI вилучення, повторний GET, контрольний запис і стан сутностей незмінні.",
      "preconditions": "ERP dev; ADMIN; тільки динамічні власні локації, регіони та ресурси.",
      "testData": "Маркер ra-mark / ram; active і archived пара; alwaysRun cleanup з повторним GET.",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "три варіанти; вибір архівного рядка, UI вилучення, повторний GET, контрольний запис і стан сутностей незмінні.",
          "expectedText": "три варіанти; вибір архівного рядка, UI вилучення, повторний GET, контрольний запис і стан сутностей незмінні."
        }
      ],
      "expectedResult": "три варіанти; вибір архівного рядка, UI вилучення, повторний GET, контрольний запис і стан сутностей незмінні.",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "tags": "regions,archive,marking,dev",
      "automation": true,
      "uiAutomationIds": [
        "TC-RAM-UI-005"
      ],
      "apiAutomationIds": []
    }
  ]
}
```
