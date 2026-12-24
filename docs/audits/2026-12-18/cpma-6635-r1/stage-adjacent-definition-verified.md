# CPMA-6635 evidence

```json
{
  "endpoint": "http://localhost:18100",
  "case": {
    "id": 1711,
    "testId": "TC-EQU-BULK-UI-002",
    "title": "Спільне джерело й стан Зберегти",
    "description": "EquipmentBulkEditUiTest#commonProviderPrefillAndDirtyState; docs/REQ-EQU-BULK-EDIT.md. AC links: AC-03\n\n## CPMA-6635 — перевірка 18.12.2026\nСуміжна регресія CPMA-6635. Погоджена REQ-EQU-PERSONAL додала шосте джерело Особисте. EquipmentBulkEditUiTest#commonProviderPrefillAndDirtyState перевіряє всі 6 опцій; один вибір, dirty state, cancel та GET незмінності збережені.",
    "priority": "HIGH",
    "severity": "MAJOR",
    "status": "ACTIVE",
    "testType": "UI",
    "preconditions": "ERP dev; ADMIN готує динамічні власні локації й марковані дані; окремий scoped актор для RBAC.",
    "testData": "Унікальний eqqty-uuid marker; GOVERNMENT / VOLUNTEER; групи ×2 та контрольні одиниці.",
    "expectedResult": "Усі 6 бейджів видимі; лічильник 2 од. лише в поточного МОУ. Один темний radio з ✓; Зараз у всіх: МОУ. Кожне альтернативне джерело обирається одноосібно з ✓ та enabled Save; повернення МОУ вимикає Save. Дані незмінні; до 3 позицій toggle відсутній.",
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
    "acceptanceCriterionId": 733,
    "acId": "AC-03",
    "featureDbId": 153,
    "featureId": "REQ-EQU-BULK-EDIT",
    "featureTitle": "CPMA-5854: Масове редагування майна",
    "steps": [
      {
        "stepOrder": 1,
        "actionText": "Вибрати групу ×2 з МОУ. Перевірити 6 бейджів довідника (МОУ, МАРІКЕЙТ, БГВ, АРСЕНАЛ, Інше, Особисте), послідовно вибрати кожне альтернативне джерело й повернути МОУ; скасувати.",
        "expectedText": "Усі 6 бейджів видимі; лічильник 2 од. лише в поточного МОУ. Один темний radio з ✓; Зараз у всіх: МОУ. Кожне альтернативне джерело обирається одноосібно з ✓ та enabled Save; повернення МОУ вимикає Save. Дані незмінні; до 3 позицій toggle відсутній."
      }
    ],
    "createdAt": "2026-12-11T15:20:43.523379",
    "updatedAt": "2026-12-18T09:23:30.505355"
  },
  "sourceRequirement": "REQ-EQU-PERSONAL",
  "readbackVerified": true
}
```
