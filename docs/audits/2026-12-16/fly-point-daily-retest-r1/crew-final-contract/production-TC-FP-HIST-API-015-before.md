# production TC-FP-HIST-API-015-before

```json
{
  "id": 2898,
  "testId": "TC-FP-HIST-API-015",
  "title": "Видача прикріпленого екіпажу входить у повну денну історію точки",
  "description": "FlyPointOperationHistoryApiTest#attachedCrewIssueKeepsPointDailyFormulaAndHistoryComplete. docs/REQ-FLY-POINT-HISTORY.md",
  "priority": "HIGH",
  "severity": "MAJOR",
  "status": "ACTIVE",
  "testType": "FUNCTIONAL",
  "preconditions": null,
  "testData": null,
  "expectedResult": "Фізичний запас точки 28, отримувача 7, контрольний 9 без змін. Денна група точки 15/+20/−7/28, містить обидва документи сьогодні з деталями 35/28. Рух екіпажу, що змінив спільний запас точки, не пропущений. Cleanup архівує власні локації й ресурс із повторним GET. Також AC-02.",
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
  "executionStatus": "NOT_RUN",
  "executionStatusSource": "AUTO",
  "executionStatusAt": null,
  "executionStatusComment": null,
  "acceptanceCriterionId": 1195,
  "acId": "AC-07",
  "featureDbId": 214,
  "featureId": "REQ-FLY-POINT-HISTORY",
  "featureTitle": "Історія операцій точки вильоту",
  "steps": [
    {
      "stepOrder": 1,
      "actionText": "Створити власну точку з дочірнім екіпажем, контрольну точку та ресурс. Прийняти 15 учора й 20 сьогодні на точку; видати 7 від екіпажу на іншу власну точку та завершити відправником. Перечитати фізичні запаси й повну історію без відбору контрагента; очікувати точні залишки до 300 секунд.",
      "expectedText": "Фізичний запас точки 28, отримувача 7, контрольний 9 без змін. Денна група точки 15/+20/−7/28, містить обидва документи сьогодні з деталями 35/28. Рух екіпажу, що змінив спільний запас точки, не пропущений. Cleanup архівує власні локації й ресурс із повторним GET. Також AC-02."
    }
  ],
  "createdAt": "2026-12-16T10:32:12.744851",
  "updatedAt": "2026-12-16T10:32:12.831929"
}
```
