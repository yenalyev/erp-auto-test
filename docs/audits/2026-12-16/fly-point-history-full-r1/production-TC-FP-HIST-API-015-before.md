# production TC-FP-HIST-API-015-before

```json
{
  "id": 2898,
  "testId": "TC-FP-HIST-API-015",
  "title": "Списання Файти від прикріпленого екіпажу входить у повну денну історію точки",
  "description": "FlyPointOperationHistoryApiTest#attachedCrewWriteOffKeepsPointDailyFormulaAndHistoryComplete. docs/REQ-FLY-POINT-HISTORY.md",
  "priority": "HIGH",
  "severity": "MAJOR",
  "status": "ACTIVE",
  "testType": "FUNCTIONAL",
  "preconditions": null,
  "testData": null,
  "expectedResult": "Фізичний запас точки 28, контрольний 9 без змін. Денна група точки 15/+20/−7/28, містить обидва документи сьогодні з деталями 35/28. Рух екіпажу, що змінив спільний запас точки, не пропущений. Власний source перевіряється close; проведений документ лишається аудитом. Cleanup архівує власні локації й ресурс із повторним GET. Також AC-02.",
  "tags": null,
  "author": "ai-mcp",
  "jiraIssueKey": null,
  "dependencies": null,
  "automation": true,
  "apiAutomationIds": [
    "TC-FP-HIST-API-015"
  ],
  "uiAutomationIds": [],
  "parameterized": false,
  "executionStatus": "PASS",
  "executionStatusSource": "AUTO",
  "executionStatusAt": "2026-12-16T12:34:49",
  "executionStatusComment": null,
  "acceptanceCriterionId": 1195,
  "acId": "AC-07",
  "featureDbId": 214,
  "featureId": "REQ-FLY-POINT-HISTORY",
  "featureTitle": "Історія операцій точки вильоту",
  "steps": [
    {
      "stepOrder": 1,
      "actionText": "Створити власну точку з дочірнім екіпажем, контрольну точку та ресурс. Прийняти 15 учора й 20 сьогодні на точку; підготувати власний PENDING FLIGHT запис на 7 зі storageId екіпажу та flyPointStorageId точки; провести через PUT complete (writeOffIdentifiers). Перечитати фізичні запаси й повну історію без відбору контрагента; очікувати точні залишки до 300 секунд.",
      "expectedText": "Фізичний запас точки 28, контрольний 9 без змін. Денна група точки 15/+20/−7/28, містить обидва документи сьогодні з деталями 35/28. Рух екіпажу, що змінив спільний запас точки, не пропущений. Власний source перевіряється close; проведений документ лишається аудитом. Cleanup архівує власні локації й ресурс із повторним GET. Також AC-02."
    }
  ],
  "createdAt": "2026-12-16T10:32:12.744851",
  "updatedAt": "2026-12-16T10:39:53.05027"
}
```
