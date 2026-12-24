# CPMA-6635 evidence

```json
{
  "id": 2760,
  "testId": "TC-EQU-BULK-UI-002",
  "title": "Спільне джерело й стан Зберегти",
  "description": "EquipmentBulkEditUiTest#commonProviderPrefillAndDirtyState; docs/REQ-EQU-BULK-EDIT.md. AC links: AC-03",
  "priority": "HIGH",
  "severity": "MAJOR",
  "status": "ACTIVE",
  "testType": "UI",
  "preconditions": "ERP dev; ADMIN готує динамічні власні локації й марковані дані; окремий scoped актор для RBAC.",
  "testData": "Унікальний eqqty-uuid marker; GOVERNMENT / VOLUNTEER; групи ×2 та контрольні одиниці.",
  "expectedResult": "Усі 5 бейджів видимі; лічильник 2 од. лише в поточного МОУ. Один темний radio з ✓; Зараз у всіх: МОУ. Кожне альтернативне джерело обирається одноосібно з ✓ та enabled Save; повернення МОУ вимикає Save. Дані незмінні; до 3 позицій toggle відсутній.",
  "tags": "equipment,bulk-edit,CPMA-5854,automated",
  "author": "ai-mcp",
  "jiraIssueKey": null,
  "dependencies": null,
  "automation": true,
  "apiAutomationIds": [],
  "uiAutomationIds": [
    "TC-EQU-BULK-UI-002"
  ],
  "parameterized": false,
  "executionStatus": "PASS",
  "executionStatusSource": "AUTO",
  "executionStatusAt": "2026-12-15T09:57:06",
  "executionStatusComment": null,
  "acceptanceCriterionId": 1183,
  "acId": "AC-03",
  "featureDbId": 221,
  "featureId": "REQ-EQU-BULK-EDIT",
  "featureTitle": "CPMA-5854: Масове редагування майна",
  "steps": [
    {
      "stepOrder": 1,
      "actionText": "Вибрати групу ×2 з МОУ. Перевірити 5 бейджів довідника (МОУ, МАРІКЕЙТ, БГВ, АРСЕНАЛ, Інше), послідовно вибрати кожне альтернативне джерело й повернути МОУ; скасувати.",
      "expectedText": "Усі 5 бейджів видимі; лічильник 2 од. лише в поточного МОУ. Один темний radio з ✓; Зараз у всіх: МОУ. Кожне альтернативне джерело обирається одноосібно з ✓ та enabled Save; повернення МОУ вимикає Save. Дані незмінні; до 3 позицій toggle відсутній."
    },
    {
      "stepOrder": 2,
      "actionText": "Повторне читання всіх власних одиниць і контролю; cleanup власних акторів, отримань, моделей та локацій.",
      "expectedText": "Ізоляція збережена; cleanup підтверджено GET."
    }
  ],
  "createdAt": "2026-12-11T15:19:15.229809",
  "updatedAt": "2026-12-15T08:12:59.504377"
}
```
