# TCM actual run readback

```json
[
  {
    "endpoint": "http://tcm.local",
    "feature": "REQ-RES-INVOICE-NAMES",
    "imported": {
      "runId": 584,
      "matched": 8,
      "created": 8,
      "updated": 0,
      "skippedManual": 0,
      "skippedOutOfScope": 0,
      "unmatched": [],
      "outOfScope": []
    },
    "run": {
      "id": 584,
      "name": "AUTO CPMA-1298 ресурси та суміжні сценарії dev",
      "status": "COMPLETED",
      "environment": "dev",
      "version": null,
      "assignee": "autotest",
      "testPlanId": 87,
      "testPlanName": "AUTO TP REQ-RES-INVOICE-NAMES",
      "startedAt": "2026-12-14T11:30:12.022647",
      "completedAt": "2026-12-14T11:30:12.400677",
      "createdAt": "2026-12-14T11:30:12.02273",
      "items": [
        {
          "id": 21697,
          "testId": "TC-RES-INAMES-API-001",
          "title": "Глобальний пошук за назвою ресурсу та назвами накладних",
          "status": "PASS",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-RES-INAMES-API-001",
          "executedAt": "2026-12-14T13:26:58"
        },
        {
          "id": 21698,
          "testId": "TC-RES-INAMES-API-002",
          "title": "Пошук назв накладних зберігає видимість і пагінацію",
          "status": "PASS",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-RES-INAMES-API-002",
          "executedAt": "2026-12-14T13:27:03"
        },
        {
          "id": 21699,
          "testId": "TC-RES-INAMES-API-003",
          "title": "Анонімний користувач не читає назви накладних",
          "status": "PASS",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-RES-INAMES-API-003",
          "executedAt": "2026-12-14T13:26:56"
        },
        {
          "id": 21700,
          "testId": "TC-RES-INAMES-UI-001",
          "title": "Пунктирне підкреслення та tooltip усіх назв накладних",
          "status": "PASS",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-RES-INAMES-UI-001",
          "executedAt": "2026-12-14T13:27:51"
        },
        {
          "id": 21701,
          "testId": "TC-RES-INAMES-UI-002",
          "title": "Збіг лише в накладних показує дрібний підпис і підсвічування",
          "status": "PASS",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-RES-INAMES-UI-002",
          "executedAt": "2026-12-14T13:27:29"
        },
        {
          "id": 21702,
          "testId": "TC-RES-INAMES-UI-003",
          "title": "Підпис У накладній: показує відповідні назви; лапки необов’язкові",
          "status": "PASS",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-RES-INAMES-UI-003",
          "executedAt": "2026-12-14T13:27:37"
        },
        {
          "id": 21703,
          "testId": "TC-RES-INAMES-UI-004",
          "title": "Збіг у назві ресурсу приховує підпис накладної",
          "status": "PASS",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-RES-INAMES-UI-004",
          "executedAt": "2026-12-14T13:27:43"
        },
        {
          "id": 21704,
          "testId": "TC-RES-INAMES-UI-005",
          "title": "Картка через олівець показує назви накладних і після reload",
          "status": "PASS",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-RES-INAMES-UI-005",
          "executedAt": "2026-12-14T13:27:57"
        }
      ]
    },
    "cases": [
      {
        "id": 2527,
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
        "executionStatusAt": "2026-12-14T13:27:29",
        "executionStatusComment": null,
        "acceptanceCriterionId": 1059,
        "acId": "AC-03",
        "featureDbId": 204,
        "featureId": "REQ-RES-INVOICE-NAMES",
        "featureTitle": "Довідник ресурсів — назви з накладних",
        "steps": [
          {
            "stepOrder": 1,
            "actionText": "Пошук за alias нижнім регістром, потім canonical+alias term.",
            "expectedText": "Один дозволений рядок, дві відповідні назви в підписі, два mark; менший шрифт, однаковий колір mark."
          }
        ],
        "createdAt": "2026-11-25T13:59:11.135303",
        "updatedAt": "2026-12-14T11:30:12.275124"
      },
      {
        "id": 2528,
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
        "executionStatusAt": "2026-12-14T13:27:37",
        "executionStatusComment": null,
        "acceptanceCriterionId": 1059,
        "acId": "AC-03",
        "featureDbId": 204,
        "featureId": "REQ-RES-INVOICE-NAMES",
        "featureTitle": "Довідник ресурсів — назви з накладних",
        "steps": [
          {
            "stepOrder": 1,
            "actionText": "Пошук тільки за назвою накладної.",
            "expectedText": "Підпис починається У накладній: та містить точні відповідні назви. Уточнення користувача 2026-11-25: відсутність лапок є нормою, лапки не є критерієм приймання."
          }
        ],
        "createdAt": "2026-11-25T13:59:11.337673",
        "updatedAt": "2026-12-14T11:30:12.321374"
      },
      {
        "id": 2529,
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
        "executionStatusAt": "2026-12-14T13:27:43",
        "executionStatusComment": null,
        "acceptanceCriterionId": 1059,
        "acId": "AC-03",
        "featureDbId": 204,
        "featureId": "REQ-RES-INVOICE-NAMES",
        "featureTitle": "Довідник ресурсів — назви з накладних",
        "steps": [
          {
            "stepOrder": 1,
            "actionText": "Пошук term, спільний для canonical та alias; name-only; очистити; невідомий term.",
            "expectedText": "Підпис відсутній при canonical match і порожньому пошуку, mark в назві збережено; empty state правильний."
          }
        ],
        "createdAt": "2026-11-25T13:59:11.530064",
        "updatedAt": "2026-12-14T11:30:12.366552"
      },
      {
        "id": 2526,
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
        "executionStatusAt": "2026-12-14T13:27:51",
        "executionStatusComment": null,
        "acceptanceCriterionId": 1057,
        "acId": "AC-01",
        "featureDbId": 204,
        "featureId": "REQ-RES-INVOICE-NAMES",
        "featureTitle": "Довідник ресурсів — назви з накладних",
        "steps": [
          {
            "stepOrder": 1,
            "actionText": "Відкрити довідник у власній локації, навести на назву ресурсу.",
            "expectedText": "Computed underline/dotted/offset 3px як Тех. карта; tooltip має дві ACCOUNTING назви, без FLIGHT; plain без trigger."
          }
        ],
        "createdAt": "2026-11-25T13:59:10.934634",
        "updatedAt": "2026-12-14T11:30:12.234465"
      },
      {
        "id": 2530,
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
        "executionStatus": "PASS",
        "executionStatusSource": "AUTO",
        "executionStatusAt": "2026-12-14T13:27:57",
        "executionStatusComment": null,
        "acceptanceCriterionId": 1060,
        "acId": "AC-04",
        "featureDbId": 204,
        "featureId": "REQ-RES-INVOICE-NAMES",
        "featureTitle": "Довідник ресурсів — назви з накладних",
        "steps": [
          {
            "stepOrder": 1,
            "actionText": "Звірити всі назви в tooltip довідника, відкрити той самий ресурс олівцем, перезавантажити картку та відкрити сусідню картку без назв.",
            "expectedText": "Обидві ACCOUNTING назви видимі одразу і після reload; сусід не показує чужих назв."
          }
        ],
        "createdAt": "2026-11-25T13:59:11.709681",
        "updatedAt": "2026-12-14T11:30:12.40723"
      },
      {
        "id": 2525,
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
        "executionStatusAt": "2026-12-14T13:26:56",
        "executionStatusComment": null,
        "acceptanceCriterionId": 1061,
        "acId": "AC-05",
        "featureDbId": 204,
        "featureId": "REQ-RES-INVOICE-NAMES",
        "featureTitle": "Довідник ресурсів — назви з накладних",
        "steps": [
          {
            "stepOrder": 1,
            "actionText": "GET resources без автентифікації за alias.",
            "expectedText": "HTTP 401/403 без назв; повторний ADMIN GET незмінний."
          }
        ],
        "createdAt": "2026-11-25T13:59:10.72663",
        "updatedAt": "2026-12-14T11:30:12.194221"
      },
      {
        "id": 2523,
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
        "executionStatusAt": "2026-12-14T13:26:58",
        "executionStatusComment": null,
        "acceptanceCriterionId": 1058,
        "acId": "AC-02",
        "featureDbId": 204,
        "featureId": "REQ-RES-INVOICE-NAMES",
        "featureTitle": "Довідник ресурсів — назви з накладних",
        "steps": [
          {
            "stepOrder": 1,
            "actionText": "GET catalogue: canonical name, ACCOUNTING alias у трьох регістрах, FLIGHT, відсутній збіг.",
            "expectedText": "Точні ID без дублів; усі ACCOUNTING назви — JSON array; FLIGHT виключений; сусіди незмінні."
          }
        ],
        "createdAt": "2026-11-25T13:59:10.366662",
        "updatedAt": "2026-12-14T11:30:12.102152"
      },
      {
        "id": 2524,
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
        "executionStatusAt": "2026-12-14T13:27:03",
        "executionStatusComment": null,
        "acceptanceCriterionId": 1061,
        "acId": "AC-05",
        "featureDbId": 204,
        "featureId": "REQ-RES-INVOICE-NAMES",
        "featureTitle": "Довідник ресурсів — назви з накладних",
        "steps": [
          {
            "stepOrder": 1,
            "actionText": "Обмежена локація, alias, size=1, page=0/1; контрольна локація; canonical search.",
            "expectedText": "Тільки наданий ресурс, totalElements=1; недоступний sibling і контрольна локація без результатів."
          }
        ],
        "createdAt": "2026-11-25T13:59:10.551969",
        "updatedAt": "2026-12-14T11:30:12.150788"
      }
    ],
    "readbackVerified": true
  }
]
```
