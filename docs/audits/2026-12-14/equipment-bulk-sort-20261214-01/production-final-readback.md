# Production TCM final readback

```json
{
  "endpoint": "http://tcm.local",
  "featureDbId": 221,
  "documentationMatchesSource": true,
  "acceptanceCriterion": {
    "id": 1184,
    "acId": "AC-04",
    "text": "AC-04. Збереження та ізоляція. Джерело змінюється в усіх вибраних одиниць і лише в них; решта бізнес-полів незмінна. Toast «Оновлено N одиниць майна» із відповідним відмінюванням. Таблиця перечитується зі збереженими фільтрами й сортуванням, вибір очищується. Зокрема, після вибору 2+1 одиниці з різними джерелами та встановлення «Назва DESC» кожний запит оновлення зберігає `sort=name,DESC,ignorecase`, пошук та область локації; видимі позиції залишаються в порядку назв DESC (уточнення користувача 14.12.2026).",
    "featureDbId": 221,
    "featureId": "REQ-EQU-BULK-EDIT",
    "featureTitle": "CPMA-5854: Масове редагування майна",
    "testIds": [
      "TC-EQU-BULK-API-001",
      "TC-EQU-BULK-UI-003"
    ]
  },
  "testCase": {
    "id": 2761,
    "testId": "TC-EQU-BULK-UI-003",
    "title": "Різні джерела: збереження фільтрів і Назва DESC після масового редагування",
    "description": "EquipmentBulkEditUiTest#mixedProvidersSaveAndPreserveFiltersAndSort; docs/REQ-EQU-BULK-EDIT.md. AC links: AC-03,AC-04",
    "priority": "HIGH",
    "severity": "MAJOR",
    "status": "ACTIVE",
    "testType": "UI",
    "preconditions": "ERP dev; ADMIN готує динамічні власні локації й марковані дані; окремий scoped актор для RBAC.",
    "testData": "Унікальний eqqty-uuid marker; GOVERNMENT / VOLUNTEER; групи ×2 та контрольні одиниці.",
    "expectedResult": "Спочатку немає вибору джерела, підказка про різні джерела, правильні лічильники. PUT 200 updated=3, toast, вибір очищено. Кожен reload зберігає sort=name,DESC,ignorecase і весь query, пошук та область локації; видимий порядок mixed-b → mixed-a. GET: тільки provider; контроль незмінний. Докази: payload, відповіді, query до/після, рядки й скріншоти.",
    "tags": "equipment,bulk-edit,CPMA-5854,automated",
    "author": "ai-mcp",
    "jiraIssueKey": null,
    "dependencies": null,
    "automation": true,
    "apiAutomationIds": [],
    "uiAutomationIds": [
      "TC-EQU-BULK-UI-003"
    ],
    "parameterized": false,
    "executionStatus": "PASS",
    "executionStatusSource": "AUTO",
    "executionStatusAt": "2026-12-14T17:57:00",
    "executionStatusComment": null,
    "acceptanceCriterionId": 1184,
    "acId": "AC-04",
    "featureDbId": 221,
    "featureId": "REQ-EQU-BULK-EDIT",
    "featureTitle": "CPMA-5854: Масове редагування майна",
    "steps": [
      {
        "stepOrder": 1,
        "actionText": "Вибрати дві позиції з різними джерелами (2+1 одиниці). Задати пошук та реальним кліком Назва DESC; перевірити порядок mixed-b → mixed-a. Відкрити Редагувати вибране (3), вибрати VOLUNTEER, зберегти й дочекатися reload.",
        "expectedText": "Спочатку немає вибору джерела, підказка про різні джерела, правильні лічильники. PUT 200 updated=3, toast, вибір очищено. Кожен reload зберігає sort=name,DESC,ignorecase і весь query, пошук та область локації; видимий порядок mixed-b → mixed-a. GET: тільки provider; контроль незмінний. Докази: payload, відповіді, query до/після, рядки й скріншоти."
      },
      {
        "stepOrder": 2,
        "actionText": "Повторне читання всіх власних одиниць і контролю; cleanup власних акторів, отримань, моделей та локацій.",
        "expectedText": "Ізоляція збережена; cleanup підтверджено GET."
      }
    ],
    "createdAt": "2026-12-11T15:19:42.965872",
    "updatedAt": "2026-12-14T16:01:06.776975"
  },
  "runId": 588,
  "remoteRunId": null,
  "runStatuses": [
    "PASS",
    "PASS",
    "PASS",
    "PASS",
    "PASS",
    "PASS",
    "PASS",
    "PASS",
    "PASS"
  ]
}
```
