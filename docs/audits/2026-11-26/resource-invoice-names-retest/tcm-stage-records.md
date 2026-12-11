# TCM records readback

```json
{
  "endpoint": "http://localhost:18100",
  "sync": {
    "baseUrl": "http://localhost:18100",
    "feature": {
      "created": false,
      "updated": true
    },
    "acceptanceCriteria": {
      "created": [],
      "updated": [
        "AC-01",
        "AC-02",
        "AC-03",
        "AC-04",
        "AC-05"
      ]
    },
    "testCases": {
      "created": [],
      "updated": [
        "TC-RES-INAMES-API-001",
        "TC-RES-INAMES-API-002",
        "TC-RES-INAMES-API-003",
        "TC-RES-INAMES-UI-001",
        "TC-RES-INAMES-UI-002",
        "TC-RES-INAMES-UI-003",
        "TC-RES-INAMES-UI-004",
        "TC-RES-INAMES-UI-005"
      ]
    },
    "verification": {
      "featureId": "REQ-RES-INVOICE-NAMES",
      "parentFeatureId": null,
      "status": "ACTIVE",
      "documentationLength": 4065,
      "documentationSha256": "c66bed3b2bf048d0824ec339e998c90b707d0a31a1a34f41228f660333eeaf98",
      "sourceDocumentationSha256": "c66bed3b2bf048d0824ec339e998c90b707d0a31a1a34f41228f660333eeaf98",
      "requiredAcPresent": true,
      "managedAcCount": 5,
      "managedCaseCount": 8,
      "automatedCaseCount": 8,
      "manualCaseCount": 0,
      "allCasesPresent": true,
      "documentationMatchesSource": true,
      "testCases": {
        "TC-RES-INAMES-API-001": {
          "featureId": "REQ-RES-INVOICE-NAMES",
          "acId": "AC-02",
          "status": "ACTIVE",
          "apiAutomationIds": [
            "TC-RES-INAMES-API-001"
          ],
          "uiAutomationIds": [],
          "stepCount": 1
        },
        "TC-RES-INAMES-API-002": {
          "featureId": "REQ-RES-INVOICE-NAMES",
          "acId": "AC-05",
          "status": "ACTIVE",
          "apiAutomationIds": [
            "TC-RES-INAMES-API-002"
          ],
          "uiAutomationIds": [],
          "stepCount": 1
        },
        "TC-RES-INAMES-API-003": {
          "featureId": "REQ-RES-INVOICE-NAMES",
          "acId": "AC-05",
          "status": "ACTIVE",
          "apiAutomationIds": [
            "TC-RES-INAMES-API-003"
          ],
          "uiAutomationIds": [],
          "stepCount": 1
        },
        "TC-RES-INAMES-UI-001": {
          "featureId": "REQ-RES-INVOICE-NAMES",
          "acId": "AC-01",
          "status": "ACTIVE",
          "apiAutomationIds": [],
          "uiAutomationIds": [
            "TC-RES-INAMES-UI-001"
          ],
          "stepCount": 1
        },
        "TC-RES-INAMES-UI-002": {
          "featureId": "REQ-RES-INVOICE-NAMES",
          "acId": "AC-03",
          "status": "ACTIVE",
          "apiAutomationIds": [],
          "uiAutomationIds": [
            "TC-RES-INAMES-UI-002"
          ],
          "stepCount": 1
        },
        "TC-RES-INAMES-UI-003": {
          "featureId": "REQ-RES-INVOICE-NAMES",
          "acId": "AC-03",
          "status": "ACTIVE",
          "apiAutomationIds": [],
          "uiAutomationIds": [
            "TC-RES-INAMES-UI-003"
          ],
          "stepCount": 1
        },
        "TC-RES-INAMES-UI-004": {
          "featureId": "REQ-RES-INVOICE-NAMES",
          "acId": "AC-03",
          "status": "ACTIVE",
          "apiAutomationIds": [],
          "uiAutomationIds": [
            "TC-RES-INAMES-UI-004"
          ],
          "stepCount": 1
        },
        "TC-RES-INAMES-UI-005": {
          "featureId": "REQ-RES-INVOICE-NAMES",
          "acId": "AC-04",
          "status": "ACTIVE",
          "apiAutomationIds": [],
          "uiAutomationIds": [
            "TC-RES-INAMES-UI-005"
          ],
          "stepCount": 1
        }
      }
    }
  },
  "feature": {
    "id": 201,
    "featureId": "REQ-RES-INVOICE-NAMES",
    "title": "Довідник ресурсів — назви з накладних",
    "description": "Tooltip назв, пошук canonical/ACCOUNTING, умовний підпис з highlight, назви в картці через олівець. Контракт користувача 2026-11-25.",
    "documentation": "# REQ-RES-INVOICE-NAMES — Довідник ресурсів: назви з накладних\n\nКонтракт користувача від 2026-11-25. ERP для перевірки: `dev`,\nUI `https://dev.cukerochka.sbs`, API `https://dev.cukerochka.sbs/server`.\nНазви в накладних — прив'язані до ресурсу `ACCOUNTING` reconciliations;\n`FLIGHT` перевіряється як контрольне інше джерело.\n\n## Критерії приймання\n\n- **AC-01.** Назва ресурсу з назвами в накладних має нижнє пунктирне\n  підкреслення й tooltip при наведенні, як «Тех. карта» на «Виробництво».\n  Tooltip показує всі його назви в накладних. Без назв цей стиль відсутній.\n- **AC-02.** Поле пошуку довідника шукає і за назвою ресурсу, і за назвою\n  в накладних. Частковий регістронезалежний пошук зберігає поточну семантику\n  пошуку назви. Кілька відповідних назв одного ресурсу не дублюють рядок.\n- **AC-03.** Коли збіг лише в накладній, під назвою ресурсу показано дрібний\n  текст `У накладній: …` зі збігом, підсвіченим так само, як у назві.\n  Уточнення користувача 2026-11-25: відсутність лапок є нормою; лапки\n  не є критерієм приймання.\n  Якщо сама назва ресурсу містить пошук або пошук порожній, підпис відсутній.\n  Для кількох відповідних назв перевіряються всі збіги; їх порядок не задано.\n- **AC-04.** Картка ресурсу також показує назви в накладних, у тому числі\n  після перезавантаження. Користувач уточнив: це картка через олівець у\n  довіднику — `/resources/update/:id`. Ресурс без назв не успадковує чужі назви.\n- **AC-05.** Регресія: пошук зберігає ізоляцію обмеженої локації, правильні\n  `content/count/pagination` та наявну заборону анонімного доступу.\n  Читання не змінює ресурси чи mappings.\n\n## Автоматизовані сценарії\n\n- `TC-RES-INAMES-API-001` → AC-01/02: глобальний пошук за власною назвою та\n  двома ACCOUNTING назвами; JSON array назв, регістр, порожній результат,\n  відсутність FLIGHT збігів і дублів, повторне читання сусідів.\n- `TC-RES-INAMES-API-002` → AC-02/05: ті самі назви в обмеженій локації,\n  недоступний ресурс з відповідною назвою, size=1 і наступна сторінка,\n  порожня контрольна локація.\n- `TC-RES-INAMES-API-003` → AC-05: anonymous отримує 401/403 без витоку назв.\n- `TC-RES-INAMES-UI-001` → AC-01: реальний hover, computed CSS, всі назви,\n  негативний контроль ресурсу без назв.\n- `TC-RES-INAMES-UI-002` → AC-02/03: реальний пошук, видимий рядок, дві\n  назви у дрібному підписі, mark і колір як у назві, недоступний sibling відсутній.\n- `TC-RES-INAMES-UI-003` → AC-03: префікс `У накладній:` і точні відповідні\n  назви; наявність або відсутність лапок не впливає на результат.\n- `TC-RES-INAMES-UI-004` → AC-02/03: збіг у власній назві приховує підпис,\n  name-only, очищення й відсутній збіг.\n- `TC-RES-INAMES-UI-005` → AC-04: звірити всі назви в підказці довідника,\n  відкрити той самий ресурс олівцем і звірити назви до та після\n  перезавантаження. Сусідня картка не показує чужих назв.\n\nМетоди: `ResourceInvoiceNamesApiTest`, `ResourceInvoiceNamesUiTest`.\nПідтримуваний suite: `resource-invoice-names`; класи також у `regression`,\nAPI у `functional`, UI у `ui`.\n\n## Дані, cleanup та межі\n\n`ResourceInvoiceNamesFixture` створює чотири власні ресурси з маркером\n`rin-*`, п'ять reconciliations, власні root/restricted/control локації та\nобласть видимості. Наявні одиниця вимірювання/категорія лише читаються.\nCleanup завжди видаляє власні mappings і область, деактивує ресурси та\nлокації, підтверджує стан повторними GET. Складські операції не потрібні.\n\nРизик race condition низький: предмет фічі — читання та відображення;\nзапаси, резервування й спільна генерація номерів не змінюються.\nКонкурентне редагування mappings перевіряється окремою фічею.\nПовна матриця бізнес-ролей і ERP-регресія не входять у цей вузький прогін.\n\n## Запуск\n\n```powershell\nmvn test '-Denv=dev' '-Dsuite=resource-invoice-names' '-Dtcm.enabled=false' '-Dgoogle.sheets.enabled=false' '-Dsuite.artifact.sweep=false'\nmvn test '-Dsuite=framework' '-Dtcm.enabled=false' '-Dgoogle.sheets.enabled=false'\n```\n\nTCM синхронізується окремим скриптом після перевірки фактичного TestNG,\nщоб прив'язати результати до обох правильних endpoints і не дублювати прогони.\n",
    "module": "RES",
    "priority": "HIGH",
    "status": "ACTIVE",
    "treeDepth": 0,
    "parentFeatureId": null,
    "acceptanceCriteria": [
      {
        "id": 1031,
        "acId": "AC-01",
        "text": "Назва ресурсу з назвами накладних має пунктирне нижнє підкреслення як Тех. карта на Виробництво; hover tooltip показує всі назви. Без назв — без цього стилю.",
        "featureDbId": 201,
        "featureId": "REQ-RES-INVOICE-NAMES",
        "featureTitle": "Довідник ресурсів — назви з накладних",
        "testIds": [
          "TC-RES-INAMES-UI-001"
        ]
      },
      {
        "id": 1032,
        "acId": "AC-02",
        "text": "Поле пошуку шукає за назвою ресурсу і назвами в накладних; зберігає частковий регістронезалежний пошук без дублювання рядка за кількома aliases.",
        "featureDbId": 201,
        "featureId": "REQ-RES-INVOICE-NAMES",
        "featureTitle": "Довідник ресурсів — назви з накладних",
        "testIds": [
          "TC-RES-INAMES-API-001"
        ]
      },
      {
        "id": 1033,
        "acId": "AC-03",
        "text": "Якщо пошук є в назві накладної, але відсутній у назві ресурсу, під назвою показано дрібний текст У накладній: …. Збіг підсвічено як у назві. За canonical match або порожнього пошуку підпис відсутній. Уточнення користувача 2026-11-25: відсутність лапок є нормою; лапки не є критерієм приймання.",
        "featureDbId": 201,
        "featureId": "REQ-RES-INVOICE-NAMES",
        "featureTitle": "Довідник ресурсів — назви з накладних",
        "testIds": [
          "TC-RES-INAMES-UI-002",
          "TC-RES-INAMES-UI-003",
          "TC-RES-INAMES-UI-004"
        ]
      },
      {
        "id": 1034,
        "acId": "AC-04",
        "text": "Картка ресурсу через олівець /resources/update/:id теж показує назви в накладних одразу й після reload. Маршрут явно підтверджено користувачем 2026-11-25.",
        "featureDbId": 201,
        "featureId": "REQ-RES-INVOICE-NAMES",
        "featureTitle": "Довідник ресурсів — назви з накладних",
        "testIds": [
          "TC-RES-INAMES-UI-005"
        ]
      },
      {
        "id": 1035,
        "acId": "AC-05",
        "text": "Регресія: пошук зберігає область видимості локації, правильні content/count/pagination та заборону anonymous; читання не змінює ресурси й mappings.",
        "featureDbId": 201,
        "featureId": "REQ-RES-INVOICE-NAMES",
        "featureTitle": "Довідник ресурсів — назви з накладних",
        "testIds": [
          "TC-RES-INAMES-API-002",
          "TC-RES-INAMES-API-003"
        ]
      }
    ]
  },
  "cases": [
    {
      "id": 2453,
      "testId": "TC-RES-INAMES-API-001",
      "title": "Глобальний пошук за назвою ресурсу та назвами накладних",
      "description": "src/test/java/com/erp/tests/functional/resource/ResourceInvoiceNamesApiTest.java#globalSearchReturnsCanonicalAndAccountingMatches\nGET catalogue: canonical name, ACCOUNTING alias у трьох регістрах, FLIGHT, відсутній збіг.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN; власні root/restricted/control локації, чотири ресурси rin-* та ACCOUNTING/FLIGHT mappings. Наявні unit/category лише читаються.",
      "testData": "Після виконання: delete власних mappings/region, deactivate ресурсів і локацій, повторний GET active=false.",
      "expectedResult": "Точні ID без дублів; усі ACCOUNTING назви — JSON array; FLIGHT виключений; сусіди незмінні.",
      "tags": "resources,invoice-names,accounting,automated,dev",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-RES-INAMES-API-001"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-11-25T16:20:40",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1032,
      "acId": "AC-02",
      "featureDbId": 201,
      "featureId": "REQ-RES-INVOICE-NAMES",
      "featureTitle": "Довідник ресурсів — назви з накладних",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "GET catalogue: canonical name, ACCOUNTING alias у трьох регістрах, FLIGHT, відсутній збіг.",
          "expectedText": "Точні ID без дублів; усі ACCOUNTING назви — JSON array; FLIGHT виключений; сусіди незмінні."
        }
      ],
      "createdAt": "2026-11-25T13:57:01.196811",
      "updatedAt": "2026-11-26T09:20:37.688382"
    },
    {
      "id": 2454,
      "testId": "TC-RES-INAMES-API-002",
      "title": "Пошук назв накладних зберігає видимість і пагінацію",
      "description": "src/test/java/com/erp/tests/functional/resource/ResourceInvoiceNamesApiTest.java#scopedSearchPreservesVisibilityAndPagination\nОбмежена локація, alias, size=1, page=0/1; контрольна локація; canonical search.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN; власні root/restricted/control локації, чотири ресурси rin-* та ACCOUNTING/FLIGHT mappings. Наявні unit/category лише читаються.",
      "testData": "Після виконання: delete власних mappings/region, deactivate ресурсів і локацій, повторний GET active=false.",
      "expectedResult": "Тільки наданий ресурс, totalElements=1; недоступний sibling і контрольна локація без результатів.",
      "tags": "resources,invoice-names,accounting,automated,dev",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-RES-INAMES-API-002"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-11-25T16:20:47",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1035,
      "acId": "AC-05",
      "featureDbId": 201,
      "featureId": "REQ-RES-INVOICE-NAMES",
      "featureTitle": "Довідник ресурсів — назви з накладних",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Обмежена локація, alias, size=1, page=0/1; контрольна локація; canonical search.",
          "expectedText": "Тільки наданий ресурс, totalElements=1; недоступний sibling і контрольна локація без результатів."
        }
      ],
      "createdAt": "2026-11-25T13:57:05.749528",
      "updatedAt": "2026-11-26T09:20:42.417205"
    },
    {
      "id": 2455,
      "testId": "TC-RES-INAMES-API-003",
      "title": "Анонімний користувач не читає назви накладних",
      "description": "src/test/java/com/erp/tests/functional/resource/ResourceInvoiceNamesApiTest.java#anonymousCannotReadInvoiceAliases\nGET resources без автентифікації за alias.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "FUNCTIONAL",
      "preconditions": "ERP dev; ADMIN; власні root/restricted/control локації, чотири ресурси rin-* та ACCOUNTING/FLIGHT mappings. Наявні unit/category лише читаються.",
      "testData": "Після виконання: delete власних mappings/region, deactivate ресурсів і локацій, повторний GET active=false.",
      "expectedResult": "HTTP 401/403 без назв; повторний ADMIN GET незмінний.",
      "tags": "resources,invoice-names,accounting,automated,dev",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [
        "TC-RES-INAMES-API-003"
      ],
      "uiAutomationIds": [],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-11-25T16:20:35",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1035,
      "acId": "AC-05",
      "featureDbId": 201,
      "featureId": "REQ-RES-INVOICE-NAMES",
      "featureTitle": "Довідник ресурсів — назви з накладних",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "GET resources без автентифікації за alias.",
          "expectedText": "HTTP 401/403 без назв; повторний ADMIN GET незмінний."
        }
      ],
      "createdAt": "2026-11-25T13:57:10.337844",
      "updatedAt": "2026-11-26T09:20:46.92941"
    },
    {
      "id": 2456,
      "testId": "TC-RES-INAMES-UI-001",
      "title": "Пунктирне підкреслення та tooltip усіх назв накладних",
      "description": "src/test/java/com/erp/tests/ui/ResourceInvoiceNamesUiTest.java#namesHaveDottedUnderlineAndCompleteTooltip\nВідкрити довідник у власній локації, навести на назву ресурсу.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN; власні root/restricted/control локації, чотири ресурси rin-* та ACCOUNTING/FLIGHT mappings. Наявні unit/category лише читаються.",
      "testData": "Після виконання: delete власних mappings/region, deactivate ресурсів і локацій, повторний GET active=false.",
      "expectedResult": "Computed underline/dotted/offset 3px як Тех. карта; tooltip має дві ACCOUNTING назви, без FLIGHT; plain без trigger.",
      "tags": "resources,invoice-names,accounting,automated,dev",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-RES-INAMES-UI-001"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-11-25T16:21:54",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1031,
      "acId": "AC-01",
      "featureDbId": 201,
      "featureId": "REQ-RES-INVOICE-NAMES",
      "featureTitle": "Довідник ресурсів — назви з накладних",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Відкрити довідник у власній локації, навести на назву ресурсу.",
          "expectedText": "Computed underline/dotted/offset 3px як Тех. карта; tooltip має дві ACCOUNTING назви, без FLIGHT; plain без trigger."
        }
      ],
      "createdAt": "2026-11-25T13:57:14.930486",
      "updatedAt": "2026-11-26T09:20:51.534145"
    },
    {
      "id": 2457,
      "testId": "TC-RES-INAMES-UI-002",
      "title": "Збіг лише в накладних показує дрібний підпис і підсвічування",
      "description": "src/test/java/com/erp/tests/ui/ResourceInvoiceNamesUiTest.java#aliasOnlySearchShowsSmallHighlightedSubtitle\nПошук за alias нижнім регістром, потім canonical+alias term.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN; власні root/restricted/control локації, чотири ресурси rin-* та ACCOUNTING/FLIGHT mappings. Наявні unit/category лише читаються.",
      "testData": "Після виконання: delete власних mappings/region, deactivate ресурсів і локацій, повторний GET active=false.",
      "expectedResult": "Один дозволений рядок, дві відповідні назви в підписі, два mark; менший шрифт, однаковий колір mark.",
      "tags": "resources,invoice-names,accounting,automated,dev",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-RES-INAMES-UI-002"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-11-25T16:21:27",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1033,
      "acId": "AC-03",
      "featureDbId": 201,
      "featureId": "REQ-RES-INVOICE-NAMES",
      "featureTitle": "Довідник ресурсів — назви з накладних",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Пошук за alias нижнім регістром, потім canonical+alias term.",
          "expectedText": "Один дозволений рядок, дві відповідні назви в підписі, два mark; менший шрифт, однаковий колір mark."
        }
      ],
      "createdAt": "2026-11-25T13:57:19.41196",
      "updatedAt": "2026-11-26T09:20:56.23639"
    },
    {
      "id": 2458,
      "testId": "TC-RES-INAMES-UI-003",
      "title": "Підпис У накладній: показує відповідні назви; лапки необов’язкові",
      "description": "src/test/java/com/erp/tests/ui/ResourceInvoiceNamesUiTest.java#aliasSubtitleShowsMatchingInvoiceNames\nПошук тільки за назвою накладної.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN; власні root/restricted/control локації, чотири ресурси rin-* та ACCOUNTING/FLIGHT mappings. Наявні unit/category лише читаються.",
      "testData": "Після виконання: delete власних mappings/region, deactivate ресурсів і локацій, повторний GET active=false.",
      "expectedResult": "Підпис починається У накладній: та містить точні відповідні назви. Уточнення користувача 2026-11-25: відсутність лапок є нормою, лапки не є критерієм приймання.",
      "tags": "resources,invoice-names,accounting,automated,dev",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-RES-INAMES-UI-003"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-11-25T16:21:37",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1033,
      "acId": "AC-03",
      "featureDbId": 201,
      "featureId": "REQ-RES-INVOICE-NAMES",
      "featureTitle": "Довідник ресурсів — назви з накладних",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Пошук тільки за назвою накладної.",
          "expectedText": "Підпис починається У накладній: та містить точні відповідні назви. Уточнення користувача 2026-11-25: відсутність лапок є нормою, лапки не є критерієм приймання."
        }
      ],
      "createdAt": "2026-11-25T13:57:24.094452",
      "updatedAt": "2026-11-26T09:21:00.967096"
    },
    {
      "id": 2459,
      "testId": "TC-RES-INAMES-UI-004",
      "title": "Збіг у назві ресурсу приховує підпис накладної",
      "description": "src/test/java/com/erp/tests/ui/ResourceInvoiceNamesUiTest.java#canonicalNameMatchSuppressesInvoiceSubtitle\nПошук term, спільний для canonical та alias; name-only; очистити; невідомий term.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN; власні root/restricted/control локації, чотири ресурси rin-* та ACCOUNTING/FLIGHT mappings. Наявні unit/category лише читаються.",
      "testData": "Після виконання: delete власних mappings/region, deactivate ресурсів і локацій, повторний GET active=false.",
      "expectedResult": "Підпис відсутній при canonical match і порожньому пошуку, mark в назві збережено; empty state правильний.",
      "tags": "resources,invoice-names,accounting,automated,dev",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-RES-INAMES-UI-004"
      ],
      "parameterized": false,
      "executionStatus": "PASS",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-11-25T16:21:45",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1033,
      "acId": "AC-03",
      "featureDbId": 201,
      "featureId": "REQ-RES-INVOICE-NAMES",
      "featureTitle": "Довідник ресурсів — назви з накладних",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Пошук term, спільний для canonical та alias; name-only; очистити; невідомий term.",
          "expectedText": "Підпис відсутній при canonical match і порожньому пошуку, mark в назві збережено; empty state правильний."
        }
      ],
      "createdAt": "2026-11-25T13:57:28.736565",
      "updatedAt": "2026-11-26T09:21:05.487929"
    },
    {
      "id": 2460,
      "testId": "TC-RES-INAMES-UI-005",
      "title": "Картка через олівець показує назви накладних і після reload",
      "description": "src/test/java/com/erp/tests/ui/ResourceInvoiceNamesUiTest.java#resourceCardDisplaysInvoiceNamesAfterReload\nЗвірити всі назви в tooltip довідника, відкрити той самий ресурс олівцем, перезавантажити картку та відкрити сусідню картку без назв.",
      "priority": "HIGH",
      "severity": "MAJOR",
      "status": "ACTIVE",
      "testType": "UI",
      "preconditions": "ERP dev; ADMIN; власні root/restricted/control локації, чотири ресурси rin-* та ACCOUNTING/FLIGHT mappings. Наявні unit/category лише читаються.",
      "testData": "Після виконання: delete власних mappings/region, deactivate ресурсів і локацій, повторний GET active=false.",
      "expectedResult": "Обидві ACCOUNTING назви видимі одразу і після reload; сусід не показує чужих назв.",
      "tags": "resources,invoice-names,accounting,automated,dev",
      "author": "ai-mcp",
      "jiraIssueKey": null,
      "dependencies": null,
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-RES-INAMES-UI-005"
      ],
      "parameterized": false,
      "executionStatus": "FAIL",
      "executionStatusSource": "AUTO",
      "executionStatusAt": "2026-11-25T16:22:02",
      "executionStatusComment": null,
      "acceptanceCriterionId": 1034,
      "acId": "AC-04",
      "featureDbId": 201,
      "featureId": "REQ-RES-INVOICE-NAMES",
      "featureTitle": "Довідник ресурсів — назви з накладних",
      "steps": [
        {
          "stepOrder": 1,
          "actionText": "Звірити всі назви в tooltip довідника, відкрити той самий ресурс олівцем, перезавантажити картку та відкрити сусідню картку без назв.",
          "expectedText": "Обидві ACCOUNTING назви видимі одразу і після reload; сусід не показує чужих назв."
        }
      ],
      "createdAt": "2026-11-25T13:57:33.212013",
      "updatedAt": "2026-11-26T09:21:10.180465"
    }
  ],
  "readbackVerified": true
}
```
