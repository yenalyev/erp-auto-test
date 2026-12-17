# TCM definitions readback

```json
{
  "endpoint": "http://tcm.local",
  "searches": {
    "Особисте": [
      {
        "id": 2904,
        "testId": "TC-EQU-SREQ-API-004",
        "title": "Не моє і повернення ізольовані між A/B",
        "status": "ACTIVE",
        "priority": "HIGH",
        "severity": "MAJOR",
        "testType": "FUNCTIONAL",
        "executionStatus": "NOT_RUN",
        "acId": "AC-09",
        "featureId": "REQ-EQU-SREQ"
      }
    ],
    "PERSONAL": [],
    "provider": [
      {
        "id": 2290,
        "testId": "TC-EQC-UI-006",
        "title": "Коментар передачі через реальну форму",
        "status": "ACTIVE",
        "priority": "HIGH",
        "severity": "MAJOR",
        "testType": "UI",
        "executionStatus": "PASS",
        "acId": "AC-05",
        "featureId": "REQ-EQU-COMMENT"
      },
      {
        "id": 2755,
        "testId": "TC-EQU-BULK-API-001",
        "title": "Змінюється лише джерело всіх вибраних одиниць",
        "status": "ACTIVE",
        "priority": "HIGH",
        "severity": "MAJOR",
        "testType": "FUNCTIONAL",
        "executionStatus": "PASS",
        "acId": "AC-04",
        "featureId": "REQ-EQU-BULK-EDIT"
      },
      {
        "id": 2757,
        "testId": "TC-EQU-BULK-API-003",
        "title": "Scoped права й атомарна відмова змішаного вибору",
        "status": "ACTIVE",
        "priority": "HIGH",
        "severity": "MAJOR",
        "testType": "FUNCTIONAL",
        "executionStatus": "PASS",
        "acId": "AC-05",
        "featureId": "REQ-EQU-BULK-EDIT"
      },
      {
        "id": 2758,
        "testId": "TC-EQU-BULK-API-004",
        "title": "Конкурентне збереження не залишає змішаної партії",
        "status": "ACTIVE",
        "priority": "HIGH",
        "severity": "MAJOR",
        "testType": "FUNCTIONAL",
        "executionStatus": "PASS",
        "acId": "AC-06",
        "featureId": "REQ-EQU-BULK-EDIT"
      },
      {
        "id": 2760,
        "testId": "TC-EQU-BULK-UI-002",
        "title": "Спільне джерело й стан Зберегти",
        "status": "ACTIVE",
        "priority": "HIGH",
        "severity": "MAJOR",
        "testType": "UI",
        "executionStatus": "PASS",
        "acId": "AC-03",
        "featureId": "REQ-EQU-BULK-EDIT"
      },
      {
        "id": 2761,
        "testId": "TC-EQU-BULK-UI-003",
        "title": "Різні джерела: збереження фільтрів і Назва DESC після масового редагування",
        "status": "ACTIVE",
        "priority": "HIGH",
        "severity": "MAJOR",
        "testType": "UI",
        "executionStatus": "PASS",
        "acId": "AC-04",
        "featureId": "REQ-EQU-BULK-EDIT"
      },
      {
        "id": 2762,
        "testId": "TC-EQU-BULK-UI-004",
        "title": "Помилка у модалці та успішний повтор",
        "status": "ACTIVE",
        "priority": "HIGH",
        "severity": "MAJOR",
        "testType": "UI",
        "executionStatus": "PASS",
        "acId": "AC-05",
        "featureId": "REQ-EQU-BULK-EDIT"
      },
      {
        "id": 2784,
        "testId": "TC-LOC-PROVIDER-API-001",
        "title": "Опційне джерело при створенні та повторне читання",
        "status": "ACTIVE",
        "priority": "HIGH",
        "severity": "MAJOR",
        "testType": "FUNCTIONAL",
        "executionStatus": "PASS",
        "acId": "AC-01",
        "featureId": "REQ-LOC-PROVIDER"
      },
      {
        "id": 2785,
        "testId": "TC-LOC-PROVIDER-API-002",
        "title": "Зміна, очищення й звичайне редагування зберігають метадані",
        "status": "ACTIVE",
        "priority": "HIGH",
        "severity": "MAJOR",
        "testType": "FUNCTIONAL",
        "executionStatus": "PASS",
        "acId": "AC-03",
        "featureId": "REQ-LOC-PROVIDER"
      },
      {
        "id": 2786,
        "testId": "TC-LOC-PROVIDER-API-003",
        "title": "Невідомий provider відхилено без зміни даних",
        "status": "ACTIVE",
        "priority": "HIGH",
        "severity": "MAJOR",
        "testType": "FUNCTIONAL",
        "executionStatus": "PASS",
        "acId": "AC-05",
        "featureId": "REQ-LOC-PROVIDER"
      },
      {
        "id": 2787,
        "testId": "TC-LOC-PROVIDER-API-004",
        "title": "Reader і anonymous не змінюють джерело",
        "status": "ACTIVE",
        "priority": "HIGH",
        "severity": "MAJOR",
        "testType": "FUNCTIONAL",
        "executionStatus": "PASS",
        "acId": "AC-04",
        "featureId": "REQ-LOC-PROVIDER"
      },
      {
        "id": 2788,
        "testId": "TC-LOC-PROVIDER-API-005",
        "title": "Архівація та розархівація зберігають джерело",
        "status": "ACTIVE",
        "priority": "HIGH",
        "severity": "MAJOR",
        "testType": "FUNCTIONAL",
        "executionStatus": "PASS",
        "acId": "AC-03",
        "featureId": "REQ-LOC-PROVIDER"
      },
      {
        "id": 2789,
        "testId": "TC-LOC-PROVIDER-API-006",
        "title": "Конкурентні PUT зберігають цілий snapshot",
        "status": "ACTIVE",
        "priority": "HIGH",
        "severity": "MAJOR",
        "testType": "FUNCTIONAL",
        "executionStatus": "PASS",
        "acId": "AC-06",
        "featureId": "REQ-LOC-PROVIDER"
      },
      {
        "id": 2790,
        "testId": "TC-LOC-PROVIDER-UI-001",
        "title": "ADMIN обирає, змінює та очищає джерело після reload",
        "status": "ACTIVE",
        "priority": "HIGH",
        "severity": "MAJOR",
        "testType": "UI",
        "executionStatus": "PASS",
        "acId": "AC-02",
        "featureId": "REQ-LOC-PROVIDER"
      },
      {
        "id": 2791,
        "testId": "TC-LOC-PROVIDER-UI-002",
        "title": "Скасування зміни джерела не зберігає форму",
        "status": "ACTIVE",
        "priority": "HIGH",
        "severity": "MAJOR",
        "testType": "UI",
        "executionStatus": "PASS",
        "acId": "AC-03",
        "featureId": "REQ-LOC-PROVIDER"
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
      }
    ]
  },
  "feature": {
    "id": 231,
    "featureId": "REQ-EQU-PERSONAL",
    "title": "Особисте у джерелах постачання при отриманні майна",
    "description": "Запит 2026-12-16: нова кнопка Особисте при отриманні; API/UI та суміжні інваріанти отримання.",
    "documentation": "# REQ-EQU-PERSONAL — «Особисте» при отриманні майна\n\nДжерело: запит користувача 2026-12-16 — додати бейдж/кнопку «Особисте»\nу «Джерело постачання» при отриманні майна. Середовище перевірки — dev.\nОсновний контракт — нова опція у формі отримання; суміжні перевірки\nзбереження, комплектів, прав і номерів захищають чинний процес отримання.\nЦе джерело майна, а не окрема фіча редагування джерела локації.\n\n## Критерії приймання\n\n- **AC-01:** У формі отримання поряд із чинними джерелами доступна кнопка\n  «Особисте». Вибір видимий; перемикання залишає одне джерело в позиції.\n  Джерела різних позицій незалежні.\n- **AC-02:** Отримання з «Особисте» зберігає цей вибір у кожній створеній\n  одиниці, включно з count > 1; інші джерела в тому самому отриманні\n  зберігаються незалежно. Повторний GET та картка після reload показують\n  збережене значення. Контрольна одиниця й сусідня локація не змінюються.\n- **AC-03:** Спільне джерело позиції комплекту застосовується до комплекту\n  і його складових при отриманні; нове «Особисте» також зберігається.\n- **AC-04:** Нове джерело не обходить чинну обов'язковість вибору,\n  валідацію значення та права на локацію; відхилення не створює майна.\n- **AC-05:** Отримання з «Особисте» зберігає чинний інваріант унікальності\n  інвентарних номерів: сумісні конкурентні отримання успішні, спільний ручний\n  номер створюється лише одним запитом, без часткового збереження іншого.\n\n## Автоматизація та межі\n\nРеальний multipart `request` на `EQUIPMENT_POST_RECEIPTS`; frontend\n`useEquipmentCreate` передає `items[].provider` / `kits[].provider`.\nЛітерал реалізації — `PERSONAL`; очікувана назва з запиту — «Особисте».\nЧинні джерела не замінюються. Повний список enum не є окремою вимогою.\n\nAPI: `PersonalProviderApiTest`, UI: `PersonalProviderUiTest`, підтримуваний\nsuite `equipment-provider`; класи також у `regression`, UI-клас у `ui`.\nFixture створює всі локації, контрольну одиницю, категорію та шаблон.\nCleanup видаляє власні надходження й одиниці, архівує моделі/шаблон/локації\nта перевіряє результати повторним GET. RBAC використовує нового scoped owner.\n\nКонкурентні сценарії потрібні через генерацію номерів зі спільного стану.\nДва прогріті клієнти й barrier перевіряють перекриття HTTP; це не є доказом\nперекриття транзакцій БД. Експорт, редагування та фільтри джерела не входять\nу запит про кнопку при отриманні.\n\nЗвіт: [dev, 2026-12-16](audits/2026-12-16/personal-provider-r1/report.md).\n",
    "module": "EQU",
    "priority": "HIGH",
    "status": "ACTIVE",
    "treeDepth": 0,
    "parentFeatureId": null,
    "acceptanceCriteria": [
      {
        "id": 1269,
        "acId": "AC-01",
        "text": "У формі отримання поряд із чинними джерелами доступна кнопка «Особисте». Вибір видимий; перемикання залишає одне джерело в позиції. Джерела різних позицій незалежні.",
        "featureDbId": 231,
        "featureId": "REQ-EQU-PERSONAL",
        "featureTitle": "Особисте у джерелах постачання при отриманні майна",
        "testIds": [
          "TC-EQU-PERSONAL-UI-001"
        ]
      },
      {
        "id": 1270,
        "acId": "AC-02",
        "text": "Отримання з «Особисте» зберігає цей вибір у кожній створеній одиниці, включно з count > 1; інші джерела в тому самому отриманні зберігаються незалежно. Повторний GET та картка після reload показують збережене значення. Контрольна одиниця й сусідня локація не змінюються.",
        "featureDbId": 231,
        "featureId": "REQ-EQU-PERSONAL",
        "featureTitle": "Особисте у джерелах постачання при отриманні майна",
        "testIds": [
          "TC-EQU-PERSONAL-API-001"
        ]
      },
      {
        "id": 1271,
        "acId": "AC-03",
        "text": "Спільне джерело позиції комплекту застосовується до комплекту і його складових при отриманні; нове «Особисте» також зберігається.",
        "featureDbId": 231,
        "featureId": "REQ-EQU-PERSONAL",
        "featureTitle": "Особисте у джерелах постачання при отриманні майна",
        "testIds": [
          "TC-EQU-PERSONAL-UI-002"
        ]
      },
      {
        "id": 1272,
        "acId": "AC-04",
        "text": "Нове джерело не обходить чинну обов'язковість вибору, валідацію значення та права на локацію; відхилення не створює майна.",
        "featureDbId": 231,
        "featureId": "REQ-EQU-PERSONAL",
        "featureTitle": "Особисте у джерелах постачання при отриманні майна",
        "testIds": [
          "TC-EQU-PERSONAL-API-002",
          "TC-EQU-PERSONAL-API-003"
        ]
      },
      {
        "id": 1273,
        "acId": "AC-05",
        "text": "Отримання з «Особисте» зберігає чинний інваріант унікальності інвентарних номерів: сумісні конкурентні отримання успішні, спільний ручний номер створюється лише одним запитом, без часткового збереження іншого.",
        "featureDbId": 231,
        "featureId": "REQ-EQU-PERSONAL",
        "featureTitle": "Особисте у джерелах постачання при отриманні майна",
        "testIds": [
          "TC-EQU-PERSONAL-API-004"
        ]
      }
    ]
  },
  "cases": [
    {
      "id": 2918,
      "testId": "TC-EQU-PERSONAL-API-001",
      "title": "Особисте та МОУ зберігаються незалежно",
      "description": "src/test/java/com/erp/tests/functional/equipment/PersonalProviderApiTest.java#personalAndExistingSourcePersistIndependently",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN arrange; усі локації, категорія, контрольна одиниця і scoped owner створені fixture.",
      "testData": "Унікальний marker; cleanup лише власних ID з GET перевірками. suite=equipment-provider.",
      "expectedResult": "Три одиниці з точними джерелами й локацією; унікальні номери; контроль незмінний.",
      "tags": "equipment,receipt,personal,automated,dev",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-EQU-PERSONAL-API-001"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "NOT_RUN",
      "executionStatusSource": "AUTO",
      "executionStatusAt": null,
      "executionStatusComment": null,
      "acceptanceCriterionId": 1270,
      "acId": "AC-02",
      "featureDbId": 231,
      "featureId": "REQ-EQU-PERSONAL",
      "featureTitle": "Особисте у джерелах постачання при отриманні майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Multipart: PERSONAL count=2 і GOVERNMENT count=1; GET кожної одиниці.",
          "expectedText": "Три одиниці з точними джерелами й локацією; унікальні номери; контроль незмінний."
        }
      ],
      "createdAt": "2026-12-16T13:16:02.610327",
      "updatedAt": "2026-12-16T13:16:02.642943"
    },
    {
      "id": 2919,
      "testId": "TC-EQU-PERSONAL-API-002",
      "title": "Порожнє й невідоме джерело відхиляються атомарно",
      "description": "src/test/java/com/erp/tests/functional/equipment/PersonalProviderApiTest.java#missingOrUnknownSourceRejectsWholeReceipt",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN arrange; усі локації, категорія, контрольна одиниця і scoped owner створені fixture.",
      "testData": "Унікальний marker; cleanup лише власних ID з GET перевірками. suite=equipment-provider.",
      "expectedResult": "400; жодної нової одиниці; контрольний snapshot та локація незмінні.",
      "tags": "equipment,receipt,personal,automated,dev",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-EQU-PERSONAL-API-002"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "NOT_RUN",
      "executionStatusSource": "AUTO",
      "executionStatusAt": null,
      "executionStatusComment": null,
      "acceptanceCriterionId": 1272,
      "acId": "AC-04",
      "featureDbId": 231,
      "featureId": "REQ-EQU-PERSONAL",
      "featureTitle": "Особисте у джерелах постачання при отриманні майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Два data rows: null, UNKNOWN_PERSONAL; сусідня валідна PERSONAL позиція.",
          "expectedText": "400; жодної нової одиниці; контрольний snapshot та локація незмінні."
        }
      ],
      "createdAt": "2026-12-16T13:16:02.843804",
      "updatedAt": "2026-12-16T13:16:02.875949"
    },
    {
      "id": 2920,
      "testId": "TC-EQU-PERSONAL-API-003",
      "title": "Особисте не обходить права локації",
      "description": "src/test/java/com/erp/tests/functional/equipment/PersonalProviderApiTest.java#personalDoesNotBypassLocationPermissions",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN arrange; усі локації, категорія, контрольна одиниця і scoped owner створені fixture.",
      "testData": "Унікальний marker; cleanup лише власних ID з GET перевірками. suite=equipment-provider.",
      "expectedResult": "403/404; жодного майна на supplier; recipient і контроль незмінні.",
      "tags": "equipment,receipt,personal,automated,dev",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-EQU-PERSONAL-API-003"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "NOT_RUN",
      "executionStatusSource": "AUTO",
      "executionStatusAt": null,
      "executionStatusComment": null,
      "acceptanceCriterionId": 1272,
      "acId": "AC-04",
      "featureDbId": 231,
      "featureId": "REQ-EQU-PERSONAL",
      "featureTitle": "Особисте у джерелах постачання при отриманні майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Новий scoped owner recipient пробує отримання PERSONAL у чужу supplier локацію.",
          "expectedText": "403/404; жодного майна на supplier; recipient і контроль незмінні."
        }
      ],
      "createdAt": "2026-12-16T13:16:03.033784",
      "updatedAt": "2026-12-16T13:16:03.062591"
    },
    {
      "id": 2921,
      "testId": "TC-EQU-PERSONAL-API-004",
      "title": "Конкурентні отримання Особисте зберігають унікальні номери",
      "description": "src/test/java/com/erp/tests/functional/equipment/PersonalProviderApiTest.java#concurrentPersonalReceiptsKeepUniqueNumbers",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN arrange; усі локації, категорія, контрольна одиниця і scoped owner створені fixture.",
      "testData": "Унікальний marker; cleanup лише власних ID з GET перевірками. suite=equipment-provider.",
      "expectedResult": "HTTP overlap>0; 2 сумісні успіхи, 1 конфліктний успіх та 400/409; точні кількості й джерела після GET, без дублів.",
      "tags": "equipment,receipt,personal,automated,dev",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-EQU-PERSONAL-API-004"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "NOT_RUN",
      "executionStatusSource": "AUTO",
      "executionStatusAt": null,
      "executionStatusComment": null,
      "acceptanceCriterionId": 1273,
      "acId": "AC-05",
      "featureDbId": 231,
      "featureId": "REQ-EQU-PERSONAL",
      "featureTitle": "Особисте у джерелах постачання при отриманні майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Два прогріті клієнти й barrier: авто номери, потім спільний ручний номер.",
          "expectedText": "HTTP overlap>0; 2 сумісні успіхи, 1 конфліктний успіх та 400/409; точні кількості й джерела після GET, без дублів."
        }
      ],
      "createdAt": "2026-12-16T13:16:03.21918",
      "updatedAt": "2026-12-16T13:16:03.249043"
    },
    {
      "id": 2922,
      "testId": "TC-EQU-PERSONAL-UI-001",
      "title": "Кнопка Особисте, незалежні позиції та збереження після reload",
      "description": "src/test/java/com/erp/tests/ui/PersonalProviderUiTest.java#selectsPersonalIndependentlyAndPersistsAfterReload",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN arrange; усі локації, категорія, контрольна одиниця і scoped owner створені fixture.",
      "testData": "Унікальний marker; cleanup лише власних ID з GET перевірками. suite=equipment-provider.",
      "expectedResult": "Чинні кнопки видимі; один активний вибір; позиції незалежні; GET PERSONAL/GOVERNMENT; картка показує Особисте після reload. Також покриває AC-02.",
      "tags": "equipment,receipt,personal,automated,dev",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-EQU-PERSONAL-UI-001"
      ],
      "parameterized": false,
      "executionStatus": "NOT_RUN",
      "executionStatusSource": "AUTO",
      "executionStatusAt": null,
      "executionStatusComment": null,
      "acceptanceCriterionId": 1269,
      "acId": "AC-01",
      "featureDbId": 231,
      "featureId": "REQ-EQU-PERSONAL",
      "featureTitle": "Особисте у джерелах постачання при отриманні майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Форма отримання: без джерела save disabled; Особисте → МОУ → Особисте; друга позиція МОУ; UI submit; reload та картка.",
          "expectedText": "Чинні кнопки видимі; один активний вибір; позиції незалежні; GET PERSONAL/GOVERNMENT; картка показує Особисте після reload. Також покриває AC-02."
        }
      ],
      "createdAt": "2026-12-16T13:16:03.451951",
      "updatedAt": "2026-12-16T13:16:03.481333"
    },
    {
      "id": 2923,
      "testId": "TC-EQU-PERSONAL-UI-002",
      "title": "Особисте зберігається у комплекті та складових",
      "description": "src/test/java/com/erp/tests/ui/PersonalProviderUiTest.java#receivesPersonalKitAndAllParts",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN arrange; усі локації, категорія, контрольна одиниця і scoped owner створені fixture.",
      "testData": "Унікальний marker; cleanup лише власних ID з GET перевірками. suite=equipment-provider.",
      "expectedResult": "201; комплект і три складові мають PERSONAL, правильні kitId/location та унікальні номери; контроль незмінний.",
      "tags": "equipment,receipt,personal,automated,dev",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-EQU-PERSONAL-UI-002"
      ],
      "parameterized": false,
      "executionStatus": "NOT_RUN",
      "executionStatusSource": "AUTO",
      "executionStatusAt": null,
      "executionStatusComment": null,
      "acceptanceCriterionId": 1271,
      "acId": "AC-03",
      "featureDbId": 231,
      "featureId": "REQ-EQU-PERSONAL",
      "featureTitle": "Особисте у джерелах постачання при отриманні майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Обрати шаблон з трьома одиницями; Особисте; реальний UI submit; GET kit і всіх parts.",
          "expectedText": "201; комплект і три складові мають PERSONAL, правильні kitId/location та унікальні номери; контроль незмінний."
        }
      ],
      "createdAt": "2026-12-16T13:16:03.633547",
      "updatedAt": "2026-12-16T13:16:03.66334"
    }
  ],
  "verification": {
    "baseUrl": "http://tcm.local",
    "feature": {
      "created": true,
      "updated": false
    },
    "acceptanceCriteria": {
      "created": [
        "AC-01",
        "AC-02",
        "AC-03",
        "AC-04",
        "AC-05"
      ],
      "updated": []
    },
    "testCases": {
      "created": [
        "TC-EQU-PERSONAL-API-001",
        "TC-EQU-PERSONAL-API-002",
        "TC-EQU-PERSONAL-API-003",
        "TC-EQU-PERSONAL-API-004",
        "TC-EQU-PERSONAL-UI-001",
        "TC-EQU-PERSONAL-UI-002"
      ],
      "updated": []
    },
    "verification": {
      "featureId": "REQ-EQU-PERSONAL",
      "parentFeatureId": null,
      "status": "ACTIVE",
      "documentationLength": 2427,
      "documentationSha256": "473d07f5fffcbce117666d36b91b7b60ae1af52f3f62df4317c0adc84a2f2f2e",
      "sourceDocumentationSha256": "473d07f5fffcbce117666d36b91b7b60ae1af52f3f62df4317c0adc84a2f2f2e",
      "requiredAcPresent": true,
      "managedAcCount": 5,
      "managedCaseCount": 6,
      "automatedCaseCount": 6,
      "manualCaseCount": 0,
      "allCasesPresent": true,
      "documentationMatchesSource": true,
      "testCases": {
        "TC-EQU-PERSONAL-API-001": {
          "featureId": "REQ-EQU-PERSONAL",
          "acId": "AC-02",
          "status": "ACTIVE",
          "apiAutomationIds": [
            "TC-EQU-PERSONAL-API-001"
          ],
          "uiAutomationIds": [],
          "stepCount": 1
        },
        "TC-EQU-PERSONAL-API-002": {
          "featureId": "REQ-EQU-PERSONAL",
          "acId": "AC-04",
          "status": "ACTIVE",
          "apiAutomationIds": [
            "TC-EQU-PERSONAL-API-002"
          ],
          "uiAutomationIds": [],
          "stepCount": 1
        },
        "TC-EQU-PERSONAL-API-003": {
          "featureId": "REQ-EQU-PERSONAL",
          "acId": "AC-04",
          "status": "ACTIVE",
          "apiAutomationIds": [
            "TC-EQU-PERSONAL-API-003"
          ],
          "uiAutomationIds": [],
          "stepCount": 1
        },
        "TC-EQU-PERSONAL-API-004": {
          "featureId": "REQ-EQU-PERSONAL",
          "acId": "AC-05",
          "status": "ACTIVE",
          "apiAutomationIds": [
            "TC-EQU-PERSONAL-API-004"
          ],
          "uiAutomationIds": [],
          "stepCount": 1
        },
        "TC-EQU-PERSONAL-UI-001": {
          "featureId": "REQ-EQU-PERSONAL",
          "acId": "AC-01",
          "status": "ACTIVE",
          "apiAutomationIds": [],
          "uiAutomationIds": [
            "TC-EQU-PERSONAL-UI-001"
          ],
          "stepCount": 1
        },
        "TC-EQU-PERSONAL-UI-002": {
          "featureId": "REQ-EQU-PERSONAL",
          "acId": "AC-03",
          "status": "ACTIVE",
          "apiAutomationIds": [],
          "uiAutomationIds": [
            "TC-EQU-PERSONAL-UI-002"
          ],
          "stepCount": 1
        }
      }
    }
  },
  "readbackVerified": true
}
```
