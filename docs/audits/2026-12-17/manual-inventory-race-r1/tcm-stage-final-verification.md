# TCM final readback

```json
{
  "endpoint": "http://localhost:18100",
  "feature": {
    "id": 161,
    "featureId": "REQ-EQU-PERSONAL",
    "title": "Особисте у джерелах постачання при отриманні майна",
    "description": "Запит 2026-12-16: нова кнопка Особисте при отриманні; API/UI та суміжні інваріанти отримання.",
    "documentation": "# REQ-EQU-PERSONAL — «Особисте» при отриманні майна\n\nДжерело: запит користувача 2026-12-16 — додати бейдж/кнопку «Особисте»\nу «Джерело постачання» при отриманні майна. Середовище перевірки — dev.\nОсновний контракт — нова опція у формі отримання; суміжні перевірки\nзбереження, комплектів, прав і номерів захищають чинний процес отримання.\nЦе джерело майна, а не окрема фіча редагування джерела локації.\n\n## Критерії приймання\n\n- **AC-01:** У формі отримання поряд із чинними джерелами доступна кнопка\n  «Особисте». Вибір видимий; перемикання залишає одне джерело в позиції.\n  Джерела різних позицій незалежні.\n- **AC-02:** Отримання з «Особисте» зберігає цей вибір у кожній створеній\n  одиниці, включно з count > 1; інші джерела в тому самому отриманні\n  зберігаються незалежно. Повторний GET та картка після reload показують\n  збережене значення. Контрольна одиниця й сусідня локація не змінюються.\n- **AC-03:** Спільне джерело позиції комплекту застосовується до комплекту\n  і його складових при отриманні; нове «Особисте» також зберігається.\n- **AC-04:** Нове джерело не обходить чинну обов'язковість вибору,\n  валідацію значення та права на локацію; відхилення не створює майна.\n- **AC-05:** Отримання з «Особисте» зберігає чинний інваріант унікальності\n  інвентарних номерів: два користувачі одночасно надсилають різні позиції\n  з одним вільним ручним номером; рівно одне отримання повертає HTTP 201,\n  інше — HTTP 400 або 409 з поясненням, що інвентарний номер уже зайнятий.\n  HTTP 500 неприпустимий. Уточнення: запит користувача 2026-12-17, CPMA-6665.\n- **AC-06:** Після відхилення конкурентного запиту повторний GET майна,\n  отримань і залишків підтверджує відсутність його часткових даних,\n  включно з незалежною вільною позицією перед конфліктною. Успішне отримання\n  містить лише власні дані; контрольне майно та сусідні залишки незмінні.\n- **AC-07:** Два конкурентні отримання з різними вільними ручними номерами\n  повертають HTTP 201, кожне з точними власними даними після GET; номери\n  унікальні, контрольне майно й сусідні залишки незмінні. Суміжна регресія:\n  два порожні номери генеруються незалежно без дублів.\n\n## Автоматизація та межі\n\nРеальний multipart `request` на `EQUIPMENT_POST_RECEIPTS`; frontend\n`useEquipmentCreate` передає `items[].provider` / `kits[].provider`.\nЛітерал реалізації — `PERSONAL`; очікувана назва з запиту — «Особисте».\nЧинні джерела не замінюються. Повний список enum не є окремою вимогою.\n\nAPI: `PersonalProviderApiTest`, UI: `PersonalProviderUiTest`, підтримуваний\nsuite `equipment-provider`; класи також у `regression`, UI-клас у `ui`.\nFixture створює всі локації, контрольну одиницю, категорію та шаблон.\nCleanup видаляє власні надходження й одиниці, архівує моделі/шаблон/локації\nта перевіряє результати повторним GET. RBAC використовує нового scoped owner.\n\nКонкурентні сценарії потрібні через генерацію номерів зі спільного стану.\nДва прогріті клієнти й barrier перевіряють перекриття HTTP; це не є доказом\nперекриття транзакцій БД. Експорт, редагування та фільтри джерела не входять\nу запит про кнопку при отриманні.\n\nЗвіт: [dev, 2026-12-16](audits/2026-12-16/personal-provider-r1/report.md).\nРетест CPMA-6665: [dev, 2026-12-17](audits/2026-12-17/manual-inventory-race-r1/report.md).\n",
    "module": "EQU",
    "priority": "HIGH",
    "status": "ACTIVE",
    "treeDepth": 0,
    "parentFeatureId": null,
    "acceptanceCriteria": [
      {
        "id": 804,
        "acId": "AC-01",
        "text": "У формі отримання поряд із чинними джерелами доступна кнопка «Особисте». Вибір видимий; перемикання залишає одне джерело в позиції. Джерела різних позицій незалежні.",
        "featureDbId": 161,
        "featureId": "REQ-EQU-PERSONAL",
        "featureTitle": "Особисте у джерелах постачання при отриманні майна",
        "testIds": [
          "TC-EQU-PERSONAL-UI-001"
        ]
      },
      {
        "id": 805,
        "acId": "AC-02",
        "text": "Отримання з «Особисте» зберігає цей вибір у кожній створеній одиниці, включно з count > 1; інші джерела в тому самому отриманні зберігаються незалежно. Повторний GET та картка після reload показують збережене значення. Контрольна одиниця й сусідня локація не змінюються.",
        "featureDbId": 161,
        "featureId": "REQ-EQU-PERSONAL",
        "featureTitle": "Особисте у джерелах постачання при отриманні майна",
        "testIds": [
          "TC-EQU-PERSONAL-API-001"
        ]
      },
      {
        "id": 806,
        "acId": "AC-03",
        "text": "Спільне джерело позиції комплекту застосовується до комплекту і його складових при отриманні; нове «Особисте» також зберігається.",
        "featureDbId": 161,
        "featureId": "REQ-EQU-PERSONAL",
        "featureTitle": "Особисте у джерелах постачання при отриманні майна",
        "testIds": [
          "TC-EQU-PERSONAL-UI-002"
        ]
      },
      {
        "id": 807,
        "acId": "AC-04",
        "text": "Нове джерело не обходить чинну обов'язковість вибору, валідацію значення та права на локацію; відхилення не створює майна.",
        "featureDbId": 161,
        "featureId": "REQ-EQU-PERSONAL",
        "featureTitle": "Особисте у джерелах постачання при отриманні майна",
        "testIds": [
          "TC-EQU-PERSONAL-API-002",
          "TC-EQU-PERSONAL-API-003"
        ]
      },
      {
        "id": 808,
        "acId": "AC-05",
        "text": "Отримання з «Особисте» зберігає чинний інваріант унікальності інвентарних номерів: два користувачі одночасно надсилають різні позиції з одним вільним ручним номером; рівно одне отримання повертає HTTP 201, інше — HTTP 400 або 409 з поясненням, що інвентарний номер уже зайнятий. HTTP 500 неприпустимий. Уточнення: запит користувача 2026-12-17, CPMA-6665.",
        "featureDbId": 161,
        "featureId": "REQ-EQU-PERSONAL",
        "featureTitle": "Особисте у джерелах постачання при отриманні майна",
        "testIds": [
          "TC-EQU-PERSONAL-API-004"
        ]
      },
      {
        "id": 824,
        "acId": "AC-06",
        "text": "Після відхилення конкурентного запиту повторний GET майна, отримань і залишків підтверджує відсутність його часткових даних, включно з незалежною вільною позицією перед конфліктною. Успішне отримання містить лише власні дані; контрольне майно та сусідні залишки незмінні.",
        "featureDbId": 161,
        "featureId": "REQ-EQU-PERSONAL",
        "featureTitle": "Особисте у джерелах постачання при отриманні майна",
        "testIds": [
          "TC-EQU-PERSONAL-API-005"
        ]
      },
      {
        "id": 825,
        "acId": "AC-07",
        "text": "Два конкурентні отримання з різними вільними ручними номерами повертають HTTP 201, кожне з точними власними даними після GET; номери унікальні, контрольне майно й сусідні залишки незмінні. Суміжна регресія: два порожні номери генеруються незалежно без дублів.",
        "featureDbId": 161,
        "featureId": "REQ-EQU-PERSONAL",
        "featureTitle": "Особисте у джерелах постачання при отриманні майна",
        "testIds": [
          "TC-EQU-PERSONAL-API-006",
          "TC-EQU-PERSONAL-API-007"
        ]
      }
    ]
  },
  "cases": [
    {
      "id": 1852,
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
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T12:38:46",
      "executionStatusComment": null,
      "acceptanceCriterionId": 805,
      "acId": "AC-02",
      "featureDbId": 161,
      "featureId": "REQ-EQU-PERSONAL",
      "featureTitle": "Особисте у джерелах постачання при отриманні майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Multipart: PERSONAL count=2 і GOVERNMENT count=1; GET кожної одиниці.",
          "expectedText": "Три одиниці з точними джерелами й локацією; унікальні номери; контроль незмінний."
        }
      ],
      "createdAt": "2026-12-16T13:16:36.74146",
      "updatedAt": "2026-12-17T10:42:31.879081"
    },
    {
      "id": 1853,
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
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T12:38:01",
      "executionStatusComment": null,
      "acceptanceCriterionId": 807,
      "acId": "AC-04",
      "featureDbId": 161,
      "featureId": "REQ-EQU-PERSONAL",
      "featureTitle": "Особисте у джерелах постачання при отриманні майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Два data rows: null, UNKNOWN_PERSONAL; сусідня валідна PERSONAL позиція.",
          "expectedText": "400; жодної нової одиниці; контрольний snapshot та локація незмінні."
        }
      ],
      "createdAt": "2026-12-16T13:16:40.96237",
      "updatedAt": "2026-12-17T10:42:31.927913"
    },
    {
      "id": 1854,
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
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T12:39:17",
      "executionStatusComment": null,
      "acceptanceCriterionId": 807,
      "acId": "AC-04",
      "featureDbId": 161,
      "featureId": "REQ-EQU-PERSONAL",
      "featureTitle": "Особисте у джерелах постачання при отриманні майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Новий scoped owner recipient пробує отримання PERSONAL у чужу supplier локацію.",
          "expectedText": "403/404; жодного майна на supplier; recipient і контроль незмінні."
        }
      ],
      "createdAt": "2026-12-16T13:16:45.284436",
      "updatedAt": "2026-12-17T10:42:31.978515"
    },
    {
      "id": 1855,
      "testId": "TC-EQU-PERSONAL-API-004",
      "title": "Конфлікт ручного інвентарного номера має зрозумілу відмову",
      "description": "src/test/java/com/erp/tests/functional/equipment/PersonalProviderApiTest.java#concurrentPersonalReceiptsKeepUniqueNumbers",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN arrange; усі локації, категорія, контрольна одиниця і scoped owner створені fixture.",
      "testData": "Унікальний marker; cleanup лише власних ID з GET перевірками. suite=equipment-provider.",
      "expectedResult": "HTTP overlap>0; рівно 201 + 400/409 із поясненням зайнятого інвентарного номера; без 500. GET: одна нова одиниця й одне отримання з власними даними; контроль незмінний. Також AC-06.",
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
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T12:37:07",
      "executionStatusComment": null,
      "acceptanceCriterionId": 808,
      "acId": "AC-05",
      "featureDbId": 161,
      "featureId": "REQ-EQU-PERSONAL",
      "featureTitle": "Особисте у джерелах постачання при отриманні майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "ADMIN і створений scoped owner: прогріті сесії, barrier; два multipart PERSONAL count=1 з одним вільним ручним номером і різними назвами/серійними номерами.",
          "expectedText": "HTTP overlap>0; рівно 201 + 400/409 із поясненням зайнятого інвентарного номера; без 500. GET: одна нова одиниця й одне отримання з власними даними; контроль незмінний. Також AC-06."
        }
      ],
      "createdAt": "2026-12-16T13:16:49.664477",
      "updatedAt": "2026-12-17T10:42:32.024941"
    },
    {
      "id": 1900,
      "testId": "TC-EQU-PERSONAL-API-005",
      "title": "Відхилений конкурентний запит відкочується повністю",
      "description": "src/test/java/com/erp/tests/functional/equipment/PersonalProviderApiTest.java#rejectedConcurrentReceiptRollsBackAllPositions",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN arrange; усі локації, категорія, контрольна одиниця і scoped owner створені fixture.",
      "testData": "Унікальний marker; cleanup лише власних ID з GET перевірками. suite=equipment-provider.",
      "expectedResult": "201 + 400/409 з поясненням; рівно одне отримання і дві його одиниці, жодної позиції чи моделі від відхиленого запиту. Точні inventory/serial/name/description, контроль і сусідні залишки незмінні.",
      "tags": "equipment,receipt,personal,automated,dev",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-EQU-PERSONAL-API-005"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T12:45:15",
      "executionStatusComment": null,
      "acceptanceCriterionId": 824,
      "acId": "AC-06",
      "featureDbId": 161,
      "featureId": "REQ-EQU-PERSONAL",
      "featureTitle": "Особисте у джерелах постачання при отриманні майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Два користувачі й barrier: у кожному multipart спочатку незалежна вільна позиція, потім позиція зі спільним ручним номером. Повторний GET реєстру майна, отримань, моделей та залишків.",
          "expectedText": "201 + 400/409 з поясненням; рівно одне отримання і дві його одиниці, жодної позиції чи моделі від відхиленого запиту. Точні inventory/serial/name/description, контроль і сусідні залишки незмінні."
        }
      ],
      "createdAt": "2026-12-17T10:26:31.152052",
      "updatedAt": "2026-12-17T10:46:34.41478"
    },
    {
      "id": 1901,
      "testId": "TC-EQU-PERSONAL-API-006",
      "title": "Різні вільні ручні номери зберігаються незалежно",
      "description": "src/test/java/com/erp/tests/functional/equipment/PersonalProviderApiTest.java#concurrentDistinctManualNumbersPersistIndependently",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN arrange; усі локації, категорія, контрольна одиниця і scoped owner створені fixture.",
      "testData": "Унікальний marker; cleanup лише власних ID з GET перевірками. suite=equipment-provider.",
      "expectedResult": "HTTP overlap>0; 201 + 201; GET двох одиниць і двох отримань з точними власними даними; унікальні номери; контроль і сусідні залишки незмінні.",
      "tags": "equipment,receipt,personal,automated,dev",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-EQU-PERSONAL-API-006"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T12:36:12",
      "executionStatusComment": null,
      "acceptanceCriterionId": 825,
      "acId": "AC-07",
      "featureDbId": 161,
      "featureId": "REQ-EQU-PERSONAL",
      "featureTitle": "Особисте у джерелах постачання при отриманні майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Два прогріті користувачі й barrier: різні вільні ручні inventoryNumber, name, serialNumber, description; PERSONAL.",
          "expectedText": "HTTP overlap>0; 201 + 201; GET двох одиниць і двох отримань з точними власними даними; унікальні номери; контроль і сусідні залишки незмінні."
        }
      ],
      "createdAt": "2026-12-17T10:26:35.593771",
      "updatedAt": "2026-12-17T10:42:32.121056"
    },
    {
      "id": 1902,
      "testId": "TC-EQU-PERSONAL-API-007",
      "title": "Конкурентна генерація автоматичних номерів без дублів",
      "description": "src/test/java/com/erp/tests/functional/equipment/PersonalProviderApiTest.java#concurrentAutomaticNumbersRemainUnique",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN arrange; усі локації, категорія, контрольна одиниця і scoped owner створені fixture.",
      "testData": "Унікальний marker; cleanup лише власних ID з GET перевірками. suite=equipment-provider.",
      "expectedResult": "HTTP overlap>0; 201 + 201; два різні непорожні номери; GET двох одиниць і отримань з власними даними; контроль і сусідні залишки незмінні.",
      "tags": "equipment,receipt,personal,automated,dev",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-EQU-PERSONAL-API-007"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T12:34:54",
      "executionStatusComment": null,
      "acceptanceCriterionId": 825,
      "acId": "AC-07",
      "featureDbId": 161,
      "featureId": "REQ-EQU-PERSONAL",
      "featureTitle": "Особисте у джерелах постачання при отриманні майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Два прогріті користувачі й barrier: порожні inventoryNumber, різні name, serialNumber, description; PERSONAL.",
          "expectedText": "HTTP overlap>0; 201 + 201; два різні непорожні номери; GET двох одиниць і отримань з власними даними; контроль і сусідні залишки незмінні."
        }
      ],
      "createdAt": "2026-12-17T10:26:40.049514",
      "updatedAt": "2026-12-17T10:42:32.184492"
    },
    {
      "id": 1856,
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
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T12:41:16",
      "executionStatusComment": null,
      "acceptanceCriterionId": 804,
      "acId": "AC-01",
      "featureDbId": 161,
      "featureId": "REQ-EQU-PERSONAL",
      "featureTitle": "Особисте у джерелах постачання при отриманні майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Форма отримання: без джерела save disabled; Особисте → МОУ → Особисте; друга позиція МОУ; UI submit; reload та картка.",
          "expectedText": "Чинні кнопки видимі; один активний вибір; позиції незалежні; GET PERSONAL/GOVERNMENT; картка показує Особисте після reload. Також покриває AC-02."
        }
      ],
      "createdAt": "2026-12-16T13:16:54.118125",
      "updatedAt": "2026-12-17T10:42:32.247272"
    },
    {
      "id": 1857,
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
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-12-17T12:40:34",
      "executionStatusComment": null,
      "acceptanceCriterionId": 806,
      "acId": "AC-03",
      "featureDbId": 161,
      "featureId": "REQ-EQU-PERSONAL",
      "featureTitle": "Особисте у джерелах постачання при отриманні майна",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Обрати шаблон з трьома одиницями; Особисте; реальний UI submit; GET kit і всіх parts.",
          "expectedText": "201; комплект і три складові мають PERSONAL, правильні kitId/location та унікальні номери; контроль незмінний."
        }
      ],
      "createdAt": "2026-12-16T13:16:58.619908",
      "updatedAt": "2026-12-17T10:42:32.311285"
    }
  ],
  "readbackVerified": true
}
```
