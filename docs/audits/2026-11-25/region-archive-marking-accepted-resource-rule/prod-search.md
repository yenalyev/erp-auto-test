# prod-search

```json
{
  "parent": {
    "id": 72,
    "featureId": "REQ-REGION-001",
    "title": "Області видимості локацій",
    "description": "Адміністратор керує областями видимості локацій та їхніми учасниками. Область визначає, яких одержувачів бачить підрозділ, під якою назвою і куди фактично спрямовується видача.",
    "documentation": "## Доступ до одержувачів\n\nАдміністратор створює область видимості локацій, додає до неї локації й підрозділи-учасники, змінює склад або видаляє область. Керівник підрозділу не може сам керувати областями. Підрозділ у режимі «Регіони» без наданого доступу бачить у списку одержувачів лише себе.\n\nОбласть у режимі «Регіони» показується учаснику під назвою області. Видача на цю назву спрямовується до пов’язаної локації-одержувача. Область у режимі «Повний доступ» показує назви її локацій; якщо для локації задано власну назву для показу, користувач бачить її. Кілька областей об’єднують доступні локації без дублів.\n\nАдміністратор може окремо відкрити підрозділу конкретну локацію. Вона з’являється під власною назвою; після відкликання адресного доступу зникає зі списку. Одержувач, на якому вимкнено переміщення, для видачі не пропонується.\n\n## Межа доступу\n\nКористувач повинен видавати ресурси лише одержувачам зі свого доступного списку. Спроба видати на сторонню локацію або після відкликання доступу має завершуватися відмовою без зміни залишку. Відомий розрив прямої видачі описано в REQ-REGION: інтерфейс приховує сторонніх одержувачів, але перевірку на сервері ще потрібно підтвердити й виправити.\n\n## Примітка для перевірки\n\nAC-01–AC-26 охоплюють керування областями, склад списку, адресний доступ і видачу. Пов’язані кейси TC-STR-REG-*, TC-STR-NAMES-*, TC-REL-VIS-* та TC-UI-REL-VIS-*. Технічні коди й датовані результати — у docs/REQ-REGION.md.",
    "module": "REGION",
    "priority": "MEDIUM",
    "status": "ACTIVE",
    "treeDepth": 1,
    "parentFeatureId": "REQ-REGION",
    "acceptanceCriteria": [
      {
        "id": 191,
        "acId": "AC-01",
        "text": "Адміністратор може створити область видимості локацій.",
        "featureDbId": 72,
        "featureId": "REQ-REGION-001",
        "featureTitle": "Області видимості локацій",
        "testIds": [
          "TC-STR-REG-001"
        ]
      },
      {
        "id": 192,
        "acId": "AC-02",
        "text": "Адміністратор може знайти потрібну область видимості за її назвою у списку.",
        "featureDbId": 72,
        "featureId": "REQ-REGION-001",
        "featureTitle": "Області видимості локацій",
        "testIds": [
          "TC-STR-REG-002"
        ]
      },
      {
        "id": 193,
        "acId": "AC-03",
        "text": "Адміністратор може відкрити область видимості та переглянути її налаштування, локації й учасників.",
        "featureDbId": 72,
        "featureId": "REQ-REGION-001",
        "featureTitle": "Області видимості локацій",
        "testIds": [
          "TC-STR-REG-003"
        ]
      },
      {
        "id": 194,
        "acId": "AC-04",
        "text": "Адміністратор може змінити налаштування області видимості.",
        "featureDbId": 72,
        "featureId": "REQ-REGION-001",
        "featureTitle": "Області видимості локацій",
        "testIds": [
          "TC-STR-REG-004"
        ]
      },
      {
        "id": 195,
        "acId": "AC-05",
        "text": "Адміністратор може видалити область видимості.",
        "featureDbId": 72,
        "featureId": "REQ-REGION-001",
        "featureTitle": "Області видимості локацій",
        "testIds": [
          "TC-STR-REG-005"
        ]
      },
      {
        "id": 196,
        "acId": "AC-06",
        "text": "Адміністратор може додавати локації до області видимості та вилучати їх із неї.",
        "featureDbId": 72,
        "featureId": "REQ-REGION-001",
        "featureTitle": "Області видимості локацій",
        "testIds": [
          "TC-STR-REG-010"
        ]
      },
      {
        "id": 197,
        "acId": "AC-07",
        "text": "Адміністратор може додавати підрозділи як учасників області видимості та вилучати їх.",
        "featureDbId": 72,
        "featureId": "REQ-REGION-001",
        "featureTitle": "Області видимості локацій",
        "testIds": [
          "TC-STR-REG-012"
        ]
      },
      {
        "id": 198,
        "acId": "AC-08",
        "text": "Під час налаштування області адміністратор може знайти й вибрати локації з доступного списку.",
        "featureDbId": 72,
        "featureId": "REQ-REGION-001",
        "featureTitle": "Області видимості локацій",
        "testIds": [
          "TC-STR-REG-015"
        ]
      },
      {
        "id": 199,
        "acId": "AC-09",
        "text": "Керівник локації не може самостійно створювати, змінювати або видаляти області видимості.",
        "featureDbId": 72,
        "featureId": "REQ-REGION-001",
        "featureTitle": "Області видимості локацій",
        "testIds": [
          "TC-STR-REG-RBAC-001"
        ]
      },
      {
        "id": 200,
        "acId": "AC-10",
        "text": "Адміністратор може окремо від області відкрити підрозділу доступ до конкретної локації.",
        "featureDbId": 72,
        "featureId": "REQ-REGION-001",
        "featureTitle": "Області видимості локацій",
        "testIds": [
          "TC-STR-REG-050"
        ]
      },
      {
        "id": 201,
        "acId": "AC-11",
        "text": "Після відкликання адресного доступу локація зникає зі списку доступних цьому підрозділу.",
        "featureDbId": 72,
        "featureId": "REQ-REGION-001",
        "featureTitle": "Області видимості локацій",
        "testIds": [
          "TC-STR-REG-050b"
        ]
      },
      {
        "id": 202,
        "acId": "AC-12",
        "text": "Адміністратор може переглянути, яким підрозділам відкрито доступ до конкретної локації.",
        "featureDbId": 72,
        "featureId": "REQ-REGION-001",
        "featureTitle": "Області видимості локацій",
        "testIds": [
          "TC-STR-REG-054"
        ]
      },
      {
        "id": 203,
        "acId": "AC-13",
        "text": "Підрозділ у режимі «Регіони» без додаткового доступу бачить лише власну локацію.",
        "featureDbId": 72,
        "featureId": "REQ-REGION-001",
        "featureTitle": "Області видимості локацій",
        "testIds": [
          "TC-STR-REG-020",
          "TC-STR-REG-022"
        ]
      },
      {
        "id": 204,
        "acId": "AC-14",
        "text": "У режимі «Всі локації» підрозділ бачить широку структуру, а в режимі «Регіони» — лише відкриті йому локації.",
        "featureDbId": 72,
        "featureId": "REQ-REGION-001",
        "featureTitle": "Області видимості локацій",
        "testIds": [
          "TC-STR-REG-021"
        ]
      },
      {
        "id": 205,
        "acId": "AC-15",
        "text": "Керівник підрозділу в режимі «Регіони» бачить у списку власних підрозділів лише ті, до яких має доступ.",
        "featureDbId": 72,
        "featureId": "REQ-REGION-001",
        "featureTitle": "Області видимості локацій",
        "testIds": [
          "TC-STR-REG-033"
        ]
      },
      {
        "id": 206,
        "acId": "AC-16",
        "text": "Область у режимі «Регіони» показується учаснику під назвою області замість назв локацій усередині неї.",
        "featureDbId": 72,
        "featureId": "REQ-REGION-001",
        "featureTitle": "Області видимості локацій",
        "testIds": [
          "TC-REL-VIS-005",
          "TC-STR-REG-030"
        ]
      },
      {
        "id": 207,
        "acId": "AC-17",
        "text": "Область у режимі «Повний доступ» показує учаснику назви локацій, які входять до області.",
        "featureDbId": 72,
        "featureId": "REQ-REGION-001",
        "featureTitle": "Області видимості локацій",
        "testIds": [
          "TC-STR-REG-031"
        ]
      },
      {
        "id": 208,
        "acId": "AC-18",
        "text": "Якщо для локації області «Повний доступ» задано назву для показу, користувач бачить цю назву замість звичайної.",
        "featureDbId": 72,
        "featureId": "REQ-REGION-001",
        "featureTitle": "Області видимості локацій",
        "testIds": [
          "TC-STR-REG-040"
        ]
      },
      {
        "id": 209,
        "acId": "AC-19",
        "text": "Якщо підрозділу відкрито кілька областей, доступні локації об’єднуються без повторів.",
        "featureDbId": 72,
        "featureId": "REQ-REGION-001",
        "featureTitle": "Області видимості локацій",
        "testIds": [
          "TC-STR-NAMES-002",
          "TC-STR-REG-032",
          "TC-STR-REG-034",
          "TC-STR-REG-035"
        ]
      },
      {
        "id": 210,
        "acId": "AC-20",
        "text": "Локація, що входить до двох областей, з’являється у списку доступних одержувачів один раз.",
        "featureDbId": 72,
        "featureId": "REQ-REGION-001",
        "featureTitle": "Області видимості локацій",
        "testIds": [
          "TC-STR-REG-014"
        ]
      },
      {
        "id": 211,
        "acId": "AC-21",
        "text": "Локація, відкрита адресним доступом, показується під власною назвою.",
        "featureDbId": 72,
        "featureId": "REQ-REGION-001",
        "featureTitle": "Області видимості локацій",
        "testIds": [
          "TC-STR-REG-052"
        ]
      },
      {
        "id": 212,
        "acId": "AC-22",
        "text": "Користувач може видати ресурси одержувачу, відкритому йому через область видимості.",
        "featureDbId": 72,
        "featureId": "REQ-REGION-001",
        "featureTitle": "Області видимості локацій",
        "testIds": [
          "TC-REL-VIS-001",
          "TC-REL-VIS-003",
          "TC-REL-VIS-007"
        ]
      },
      {
        "id": 213,
        "acId": "AC-23",
        "text": "Видача одержувачу поза областями та адресним доступом має відхилятися без зміни залишку відправника.",
        "featureDbId": 72,
        "featureId": "REQ-REGION-001",
        "featureTitle": "Області видимості локацій",
        "testIds": [
          "TC-REL-VIS-002",
          "TC-REL-VIS-004"
        ]
      },
      {
        "id": 214,
        "acId": "AC-24",
        "text": "Видача на назву області в режимі «Регіони» спрямовується до локації-одержувача, закріпленої за областю.",
        "featureDbId": 72,
        "featureId": "REQ-REGION-001",
        "featureTitle": "Області видимості локацій",
        "testIds": [
          "TC-REL-VIS-009",
          "TC-UI-REL-VIS-003"
        ]
      },
      {
        "id": 215,
        "acId": "AC-25",
        "text": "Після відкликання адресного доступу повторна видача на цю локацію має відхилятися без зміни залишку.",
        "featureDbId": 72,
        "featureId": "REQ-REGION-001",
        "featureTitle": "Області видимості локацій",
        "testIds": [
          "TC-REL-VIS-008"
        ]
      },
      {
        "id": 216,
        "acId": "AC-26",
        "text": "У виборі «Кому відправляю» не показуються локації, до яких користувач не має доступу.",
        "featureDbId": 72,
        "featureId": "REQ-REGION-001",
        "featureTitle": "Області видимості локацій",
        "testIds": [
          "TC-STR-NAMES-001",
          "TC-UI-REL-010",
          "TC-UI-REL-VIS-001",
          "TC-UI-REL-VIS-002"
        ]
      }
    ]
  },
  "archiveCases": [
    {
      "id": 1422,
      "testId": "TC-API-PLANEXEC-003",
      "title": "Історія після архівування техкарти",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-05",
      "featureId": "REQ-PLAN-EXECUTION-IMPROVEMENT"
    },
    {
      "id": 1100,
      "testId": "TC-CREW-ANL-001",
      "title": "Аналітика екіпажів — залишки екіпажів — приховувати архівні екіпажі",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "FAIL",
      "acId": "AC-25",
      "featureId": "REQ-CREW-STOCK"
    },
    {
      "id": 2103,
      "testId": "TC-EQA-API-001",
      "title": "Архівація списаної моделі зі збереженням історії",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-01",
      "featureId": "REQ-EQU-ARCHIVE"
    },
    {
      "id": 2104,
      "testId": "TC-EQA-API-002",
      "title": "Залишки AVAILABLE та IN_REPAIR блокують архівацію",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-02",
      "featureId": "REQ-EQU-ARCHIVE"
    },
    {
      "id": 2105,
      "testId": "TC-EQA-API-003",
      "title": "Активне переміщення блокує архівацію",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-02",
      "featureId": "REQ-EQU-ARCHIVE"
    },
    {
      "id": 2106,
      "testId": "TC-EQA-API-004",
      "title": "Зняття останнього блокера та повторна архівація",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-02",
      "featureId": "REQ-EQU-ARCHIVE"
    },
    {
      "id": 2107,
      "testId": "TC-EQA-API-005",
      "title": "Статус із назвою категорією та пагінацією",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-04",
      "featureId": "REQ-EQU-ARCHIVE"
    },
    {
      "id": 2108,
      "testId": "TC-EQA-API-006",
      "title": "Suggestions виключає архів із результатів пошуку",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-03",
      "featureId": "REQ-EQU-ARCHIVE"
    },
    {
      "id": 2109,
      "testId": "TC-EQA-UI-001",
      "title": "Типовий фільтр показує активні моделі",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "PASS",
      "acId": "AC-04",
      "featureId": "REQ-EQU-ARCHIVE"
    },
    {
      "id": 2110,
      "testId": "TC-EQA-UI-002",
      "title": "Перемикання статусу та перетин фільтрів",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "PASS",
      "acId": "AC-04",
      "featureId": "REQ-EQU-ARCHIVE"
    },
    {
      "id": 2111,
      "testId": "TC-EQA-UI-003",
      "title": "Скасування архівації не змінює модель",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "PASS",
      "acId": "AC-01",
      "featureId": "REQ-EQU-ARCHIVE"
    },
    {
      "id": 2112,
      "testId": "TC-EQA-UI-004",
      "title": "Підтвердження архівації та збереження після reload",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "PASS",
      "acId": "AC-01",
      "featureId": "REQ-EQU-ARCHIVE"
    },
    {
      "id": 2113,
      "testId": "TC-EQA-UI-005",
      "title": "Залишки та обладнання в дорозі блокують кнопку",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "PASS",
      "acId": "AC-02",
      "featureId": "REQ-EQU-ARCHIVE"
    },
    {
      "id": 2114,
      "testId": "TC-EQA-UI-006",
      "title": "Автокомпліт форми показує лише активну модель",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "PASS",
      "acId": "AC-03",
      "featureId": "REQ-EQU-ARCHIVE"
    },
    {
      "id": 2115,
      "testId": "TC-EQA-UI-007",
      "title": "Повторна валідація залишку під час підтвердження",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "PASS",
      "acId": "AC-02",
      "featureId": "REQ-EQU-ARCHIVE"
    },
    {
      "id": 1535,
      "testId": "TC-FPA-001",
      "title": "Адміністратор архівує порожню точку",
      "status": "ACTIVE",
      "priority": "CRITICAL",
      "severity": "CRITICAL",
      "testType": "UI",
      "executionStatus": "NOT_RUN",
      "acId": "AC-01",
      "featureId": "REQ-CREW-004"
    },
    {
      "id": 1536,
      "testId": "TC-FPA-002",
      "title": "Комірник архівує порожню точку з двома ролями",
      "status": "ACTIVE",
      "priority": "CRITICAL",
      "severity": "CRITICAL",
      "testType": "UI",
      "executionStatus": "NOT_RUN",
      "acId": "AC-01",
      "featureId": "REQ-CREW-004"
    },
    {
      "id": 1537,
      "testId": "TC-FPA-003",
      "title": "Активний екіпаж блокує архівацію точки в UI та API",
      "status": "ACTIVE",
      "priority": "CRITICAL",
      "severity": "CRITICAL",
      "testType": "UI",
      "executionStatus": "NOT_RUN",
      "acId": "AC-02",
      "featureId": "REQ-CREW-004"
    },
    {
      "id": 1538,
      "testId": "TC-FPA-004",
      "title": "Переміщення екіпажу й архівація точки",
      "status": "ACTIVE",
      "priority": "CRITICAL",
      "severity": "CRITICAL",
      "testType": "UI",
      "executionStatus": "NOT_RUN",
      "acId": "AC-02",
      "featureId": "REQ-CREW-004"
    },
    {
      "id": 1539,
      "testId": "TC-FPA-005",
      "title": "Залишок блокує архівацію точки",
      "status": "ACTIVE",
      "priority": "CRITICAL",
      "severity": "CRITICAL",
      "testType": "UI",
      "executionStatus": "NOT_RUN",
      "acId": "AC-03",
      "featureId": "REQ-CREW-004"
    },
    {
      "id": 1540,
      "testId": "TC-FPA-006",
      "title": "Повернення до архівації після врегулювання залишку",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "NOT_RUN",
      "acId": "AC-04",
      "featureId": "REQ-CREW-004"
    },
    {
      "id": 1541,
      "testId": "TC-FPA-007",
      "title": "Вантаж у дорозі не блокує",
      "status": "ACTIVE",
      "priority": "CRITICAL",
      "severity": "CRITICAL",
      "testType": "UI",
      "executionStatus": "NOT_RUN",
      "acId": "AC-03",
      "featureId": "REQ-CREW-004"
    },
    {
      "id": 1542,
      "testId": "TC-FPA-008",
      "title": "Ручне зняття резерву",
      "status": "ACTIVE",
      "priority": "CRITICAL",
      "severity": "CRITICAL",
      "testType": "UI",
      "executionStatus": "NOT_RUN",
      "acId": "AC-03",
      "featureId": "REQ-CREW-004"
    },
    {
      "id": 1543,
      "testId": "TC-FPA-009",
      "title": "Архівація екіпажу не списує залишок точки",
      "status": "ACTIVE",
      "priority": "CRITICAL",
      "severity": "CRITICAL",
      "testType": "UI",
      "executionStatus": "NOT_RUN",
      "acId": "AC-02",
      "featureId": "REQ-CREW-004"
    },
    {
      "id": 1544,
      "testId": "TC-FPA-010",
      "title": "Екіпажі й залишок одночасно",
      "status": "ACTIVE",
      "priority": "CRITICAL",
      "severity": "CRITICAL",
      "testType": "UI",
      "executionStatus": "NOT_RUN",
      "acId": "AC-05",
      "featureId": "REQ-CREW-004"
    },
    {
      "id": 1545,
      "testId": "TC-FPA-011",
      "title": "Скасування і помилки форм",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "NOT_RUN",
      "acId": "AC-04",
      "featureId": "REQ-CREW-004"
    },
    {
      "id": 1546,
      "testId": "TC-FPA-012",
      "title": "Права й ізоляція іншого батальйону",
      "status": "ACTIVE",
      "priority": "CRITICAL",
      "severity": "CRITICAL",
      "testType": "UI",
      "executionStatus": "NOT_RUN",
      "acId": "AC-01",
      "featureId": "REQ-CREW-004"
    },
    {
      "id": 1547,
      "testId": "TC-FPA-013",
      "title": "Екіпаж, доданий перед підтвердженням, блокує DELETE",
      "status": "ACTIVE",
      "priority": "CRITICAL",
      "severity": "CRITICAL",
      "testType": "UI",
      "executionStatus": "NOT_RUN",
      "acId": "AC-05",
      "featureId": "REQ-CREW-004"
    },
    {
      "id": 1548,
      "testId": "TC-FPA-014",
      "title": "Стан після архівації",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "NOT_RUN",
      "acId": "AC-06",
      "featureId": "REQ-CREW-004"
    },
    {
      "id": 557,
      "testId": "TC-GP-046",
      "title": "Архівація техкарти з майбутнього global-plan snapshot заборонена",
      "status": "ACTIVE",
      "priority": "CRITICAL",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-GP-16",
      "featureId": "REQ-GLOBAL-PLAN"
    },
    {
      "id": 560,
      "testId": "TC-GP-049",
      "title": "Архівація техкарти дозволена, якщо global plan не має snapshot",
      "status": "ACTIVE",
      "priority": "CRITICAL",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-GP-16",
      "featureId": "REQ-GLOBAL-PLAN"
    },
    {
      "id": 1198,
      "testId": "TC-GP-056",
      "title": "Архівація техкарти дозволена для суто історичного snapshot",
      "status": "ACTIVE",
      "priority": "CRITICAL",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "NOT_RUN",
      "acId": "AC-GP-16",
      "featureId": "REQ-GLOBAL-PLAN"
    },
    {
      "id": 1202,
      "testId": "TC-GP-060",
      "title": "Replacement-техкарта після архівації працює в новому глобальному плані",
      "status": "ACTIVE",
      "priority": "CRITICAL",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "NOT_RUN",
      "acId": "AC-GP-16",
      "featureId": "REQ-GLOBAL-PLAN"
    },
    {
      "id": 1204,
      "testId": "TC-GP-062",
      "title": "Історичний GP: архів M1 з snapshot + нова M2 працює в новому актуальному плані",
      "status": "ACTIVE",
      "priority": "CRITICAL",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "NOT_RUN",
      "acId": "AC-GP-16",
      "featureId": "REQ-GLOBAL-PLAN"
    },
    {
      "id": 1205,
      "testId": "TC-GP-UI-062",
      "title": "Історична версія та нова техкарта не перешкоджають декомпозиції плану",
      "status": "ACTIVE",
      "priority": "CRITICAL",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "NOT_RUN",
      "acId": "AC-GP-16",
      "featureId": "REQ-GLOBAL-PLAN"
    },
    {
      "id": 2188,
      "testId": "TC-HIST-TABS-UI-021",
      "title": "Ізоляція дочірніх локацій у Excel-експорті",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "PASS",
      "acId": "AC-10",
      "featureId": "REQ-OPER-HIST-TABS"
    },
    {
      "id": 2258,
      "testId": "TC-HIST-TABS-UI-028",
      "title": "Scope Excel визначається локацією події після переміщення обладнання",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "PASS",
      "acId": "AC-13",
      "featureId": "REQ-OPER-HIST-TABS"
    },
    {
      "id": 2361,
      "testId": "TC-INV-LEAF-UI-004",
      "title": "Дочірній запас і перехід після архівації",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "PASS",
      "acId": "AC-13",
      "featureId": "REQ-WMS-007"
    },
    {
      "id": 2507,
      "testId": "TC-LRA-API-001",
      "title": "динамічні регіони, три ролі в одному рядку, режими FULL_ACCESS/REGIONS, три сторінки size=1, сторонній регіон виключено.",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-01",
      "featureId": "REQ-LOC-REGION-ARCHIVE"
    },
    {
      "id": 2508,
      "testId": "TC-LRA-API-002",
      "title": "реальний DELETE UNENROLL_ALL, GET локації та ролей, історія обох регіонів, unarchive і повторне читання. Контрольні зв'язки збережено.",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-04",
      "featureId": "REQ-LOC-REGION-ARCHIVE"
    },
    {
      "id": 2509,
      "testId": "TC-LRA-API-003",
      "title": "KEEP_ALL і legacy без query",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-05",
      "featureId": "REQ-LOC-REGION-ARCHIVE"
    },
    {
      "id": 2510,
      "testId": "TC-LRA-API-004",
      "title": "власна активна дитина, відмова 400, точне повідомлення, незмінність регіонів та активності.",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-06",
      "featureId": "REQ-LOC-REGION-ARCHIVE"
    },
    {
      "id": 2511,
      "testId": "TC-LRA-API-005",
      "title": "власний ресурс із залишком 3, відмова 400, точне повідомлення, snapshot залишків і регіонів незмінний.",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-06",
      "featureId": "REQ-LOC-REGION-ARCHIVE"
    },
    {
      "id": 2512,
      "testId": "TC-LRA-API-006",
      "title": "окремий actor locations.view + LOCATION location.read на target без locations.manage, GET дозволений, обидва DELETE і пряме прибирання MEMBER заборонені, стан незмінний.",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-09",
      "featureId": "REQ-LOC-REGION-ARCHIVE"
    },
    {
      "id": 2513,
      "testId": "TC-LRA-API-007",
      "title": "порожня динамічна локація архівується без нового query-параметра.",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-05",
      "featureId": "REQ-LOC-REGION-ARCHIVE"
    },
    {
      "id": 2514,
      "testId": "TC-LRA-API-008",
      "title": "дві локації спільного регіону архівуються конкурентно",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-04",
      "featureId": "REQ-LOC-REGION-ARCHIVE"
    },
    {
      "id": 2521,
      "testId": "TC-LRA-API-009",
      "title": "локація тільки RECIPIENT у FULL_ACCESS/REGIONS без MEMBER/LOCATION",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-01",
      "featureId": "REQ-LOC-REGION-ARCHIVE"
    },
    {
      "id": 2515,
      "testId": "TC-LRA-UI-001",
      "title": "реальна картка, три ролі, режим у title, один рядок на регіон, клік на назву й URL регіону.",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "PASS",
      "acId": "AC-01",
      "featureId": "REQ-LOC-REGION-ARCHIVE"
    },
    {
      "id": 2516,
      "testId": "TC-LRA-UI-002",
      "title": "точний порожній стан",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "PASS",
      "acId": "AC-02",
      "featureId": "REQ-LOC-REGION-ARCHIVE"
    },
    {
      "id": 2517,
      "testId": "TC-LRA-UI-003",
      "title": "п'ять входів: картка, список, ієрархія, закриття точки, архівування екіпажу на закритті точки",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "PASS",
      "acId": "AC-03",
      "featureId": "REQ-LOC-REGION-ARCHIVE"
    },
    {
      "id": 2518,
      "testId": "TC-LRA-UI-004",
      "title": "обидва реальні UI-вибори, перевірка query і GET, UI unarchive та повторний GET.",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "PASS",
      "acId": "AC-04",
      "featureId": "REQ-LOC-REGION-ARCHIVE"
    },
    {
      "id": 2519,
      "testId": "TC-LRA-UI-005",
      "title": "погоджений користувачем поточний заголовок, опис, радіовибір KEEP_ALL/UNENROLL_ALL, KEEP_ALL за замовчуванням, єдина кнопка «Архівувати», Cancel та незмінні GET snapshots до підтвердження",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "PASS",
      "acId": "AC-10",
      "featureId": "REQ-LOC-REGION-ARCHIVE"
    },
    {
      "id": 2520,
      "testId": "TC-LRA-UI-006",
      "title": "новий читач locations.view + LOCATION location.read на target без locations.manage бачить регіони",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "PASS",
      "acId": "AC-09",
      "featureId": "REQ-LOC-REGION-ARCHIVE"
    },
    {
      "id": 2522,
      "testId": "TC-LRA-UI-007",
      "title": "одна реальна картка одержувача без інших ролей показує обидва регіони FULL_ACCESS/REGIONS: точна назва-посилання, режим, тільки «Одержувач», без стороннього регіону",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "PASS",
      "acId": "AC-01",
      "featureId": "REQ-LOC-REGION-ARCHIVE"
    },
    {
      "id": 91,
      "testId": "TC-MFG-022",
      "title": "Може архівувати техкарту якщо є доступ до редагування",
      "status": "ACTIVE",
      "priority": "MEDIUM",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-01",
      "featureId": "REQ-MFG-001-04"
    },
    {
      "id": 94,
      "testId": "TC-MFG-025",
      "title": "Не можна архівувати техкарту якщо немає права редагування",
      "status": "ACTIVE",
      "priority": "MEDIUM",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-01",
      "featureId": "REQ-MFG-001-04"
    },
    {
      "id": 494,
      "testId": "TC-MFG-026",
      "title": "Заборона деактивації єдиної техкарти в активному плані",
      "status": "ACTIVE",
      "priority": "CRITICAL",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-01",
      "featureId": "REQ-MFG-001-04"
    },
    {
      "id": 495,
      "testId": "TC-MFG-027",
      "title": "Заборона деактивації — продукт лише у майбутньому плані",
      "status": "ACTIVE",
      "priority": "CRITICAL",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-01",
      "featureId": "REQ-MFG-001-04"
    },
    {
      "id": 496,
      "testId": "TC-MFG-028",
      "title": "Деактивація дозволена при альтернативній активній техкарті",
      "status": "ACTIVE",
      "priority": "CRITICAL",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-01",
      "featureId": "REQ-MFG-001-04"
    },
    {
      "id": 497,
      "testId": "TC-MFG-029",
      "title": "Деактивація дозволена без плану на продукт",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-01",
      "featureId": "REQ-MFG-001-04"
    },
    {
      "id": 498,
      "testId": "TC-MFG-030",
      "title": "Owner і Admin — однакова заборона при plan guard",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-01",
      "featureId": "REQ-MFG-001-04"
    },
    {
      "id": 1752,
      "testId": "TC-MFG-ACCESS-003",
      "title": "Керівник архівує техкарту своєї локації",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "NOT_RUN",
      "acId": "AC-03",
      "featureId": "REQ-MFG-001-01"
    },
    {
      "id": 1753,
      "testId": "TC-MFG-ACCESS-004",
      "title": "Адміністратор архівує техкарту локації",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "NOT_RUN",
      "acId": "AC-04",
      "featureId": "REQ-MFG-001-01"
    },
    {
      "id": 2470,
      "testId": "TC-RAM-UI-001",
      "title": "власний FULL_ACCESS регіон, архівна та активна локації",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "PASS",
      "acId": "AC-01",
      "featureId": "REQ-REGION-ARCHIVE-MARKING"
    },
    {
      "id": 2471,
      "testId": "TC-RAM-UI-002",
      "title": "вкладка учасників відкривається кліком",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "PASS",
      "acId": "AC-01",
      "featureId": "REQ-REGION-ARCHIVE-MARKING"
    },
    {
      "id": 2472,
      "testId": "TC-RAM-UI-003",
      "title": "власний RESOURCES регіон, архівний і активний ресурси",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "FAIL",
      "acId": "AC-02",
      "featureId": "REQ-REGION-ARCHIVE-MARKING"
    },
    {
      "id": 2473,
      "testId": "TC-RAM-UI-004",
      "title": "три варіанти locations/members/resources",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "PASS",
      "acId": "AC-03",
      "featureId": "REQ-REGION-ARCHIVE-MARKING"
    },
    {
      "id": 2474,
      "testId": "TC-RAM-UI-005",
      "title": "три варіанти",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "PASS",
      "acId": "AC-05",
      "featureId": "REQ-REGION-ARCHIVE-MARKING"
    },
    {
      "id": 609,
      "testId": "TC-RES-WTMAP-001",
      "title": "У виборі активних виробів немає архівних і складових",
      "status": "ACTIVE",
      "priority": "CRITICAL",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "SKIPPED",
      "acId": "AC-07",
      "featureId": "REQ-PLN-001"
    },
    {
      "id": 610,
      "testId": "TC-RES-WTMAP-002",
      "title": "У виборі деактивованих виробів немає активних",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "SKIPPED",
      "acId": "AC-07",
      "featureId": "REQ-PLN-001"
    },
    {
      "id": 2251,
      "testId": "TC-RES-XLS-ID-API-002",
      "title": "ID відповідають ресурсам без зміщення метаданих",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-01",
      "featureId": "REQ-RES-EXPORT-ID"
    },
    {
      "id": 2253,
      "testId": "TC-RES-XLS-ID-UI-001",
      "title": "Реальний Excel ресурсів з UI містить Ідентифікатор першою колонкою",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "PASS",
      "acId": "AC-01",
      "featureId": "REQ-RES-EXPORT-ID"
    },
    {
      "id": 417,
      "testId": "TC-STR-006",
      "title": "Локація — архівація (деактивація)",
      "status": "ACTIVE",
      "priority": "CRITICAL",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-03",
      "featureId": "REQ-STR"
    },
    {
      "id": 418,
      "testId": "TC-STR-007",
      "title": "Локація — розархівація (unarchive)",
      "status": "ACTIVE",
      "priority": "CRITICAL",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-03",
      "featureId": "REQ-STR"
    },
    {
      "id": 419,
      "testId": "TC-STR-008",
      "title": "Локація — повторне використання назви після архівації",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-03",
      "featureId": "REQ-STR"
    },
    {
      "id": 2539,
      "testId": "TC-TM-ADJ-UI-003",
      "title": "Кінцеві карти ресурсу через другий вихід",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "PASS",
      "acId": "AC-08",
      "featureId": "REQ-MFG-MULTI-OUTPUT"
    },
    {
      "id": 2032,
      "testId": "TC-TM-CAT-API-005",
      "title": "Порожній результат, очищення та ізоляція типу й архіву",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "NOT_RUN",
      "acId": "AC-05",
      "featureId": "REQ-MFG-001-03"
    },
    {
      "id": 2198,
      "testId": "TC-UA-API-001",
      "title": "Обмеження джерела отримань",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-05",
      "featureId": "REQ-UA-001"
    },
    {
      "id": 471,
      "testId": "TC-UI-CREW-004",
      "title": "UI — залишки екіпажу на /unit-management",
      "status": "DEPRECATED",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "FAIL",
      "acId": "AC-11",
      "featureId": "REQ-CREW-003"
    },
    {
      "id": 476,
      "testId": "TC-UI-CREW-010",
      "title": "UI — режим екіпажів без обраного crew",
      "status": "DEPRECATED",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-12",
      "featureId": "REQ-CREW-003"
    },
    {
      "id": 477,
      "testId": "TC-UI-CREW-011",
      "title": "UI — toggle інвентаризації після вибору crew",
      "status": "DEPRECATED",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "FAIL",
      "acId": "AC-13",
      "featureId": "REQ-CREW-003"
    },
    {
      "id": 1433,
      "testId": "TC-UI-PLANEXEC-023",
      "title": "Active/Archived у popup",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "NOT_RUN",
      "acId": "AC-03",
      "featureId": "REQ-PLAN-EXECUTION-IMPROVEMENT"
    },
    {
      "id": 1436,
      "testId": "TC-UI-PLANEXEC-025",
      "title": "Planned після архівування ресурсу",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "NOT_RUN",
      "acId": "AC-05",
      "featureId": "REQ-PLAN-EXECUTION-IMPROVEMENT"
    },
    {
      "id": 1437,
      "testId": "TC-UI-PLANEXEC-026",
      "title": "Out-of-plan після архівування",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "NOT_RUN",
      "acId": "AC-05",
      "featureId": "REQ-PLAN-EXECUTION-IMPROVEMENT"
    },
    {
      "id": 1440,
      "testId": "TC-UI-PLANEXEC-029",
      "title": "Пошук за назвою Active/Archived",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "NOT_RUN",
      "acId": "AC-03",
      "featureId": "REQ-PLAN-EXECUTION-IMPROVEMENT"
    },
    {
      "id": 2197,
      "testId": "TC-UI-UA-007",
      "title": "Числовий порядок залишків",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "PASS",
      "acId": "AC-06",
      "featureId": "REQ-UA-001"
    },
    {
      "id": 24,
      "testId": "TC-WMS-005",
      "title": "Фільтр \"Продукт\" розділу Видати/Отримати",
      "status": "ACTIVE",
      "priority": "MEDIUM",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "SKIPPED",
      "acId": "AC-04",
      "featureId": "REQ-WMS-006"
    }
  ]
}
```
