# production TC-FP-HIST-UI-004-before

```json
{
  "id": 2783,
  "testId": "TC-FP-HIST-UI-004",
  "title": "Денний підсумок у вкладці історії узгоджений з деталями операцій",
  "description": "FlyPointsUiTest#dailySummaryMatchesExpandedMovementsAndCurrentStock. docs/REQ-FLY-POINT-HISTORY.md",
  "priority": "HIGH",
  "severity": "MAJOR",
  "status": "ACTIVE",
  "testType": "UI",
  "preconditions": null,
  "testData": null,
  "expectedResult": "Початок 15, надходження +20, видача −7, кінець 28; деталі мають залишки 35 і 28. Поточний запас 28 та 7 в отримувача. Скриншоти ключових кроків збережені; власні локації архівовані з повторним GET.",
  "tags": null,
  "author": "ai-mcp",
  "jiraIssueKey": null,
  "dependencies": null,
  "automation": true,
  "apiAutomationIds": [],
  "uiAutomationIds": [
    "TC-FP-HIST-UI-004"
  ],
  "parameterized": false,
  "executionStatus": "PASS",
  "executionStatusSource": "AUTO",
  "executionStatusAt": "2026-12-15T10:40:08",
  "executionStatusComment": null,
  "acceptanceCriterionId": 1195,
  "acId": "AC-07",
  "featureDbId": 214,
  "featureId": "REQ-FLY-POINT-HISTORY",
  "featureTitle": "Історія операцій точки вильоту",
  "steps": [
    {
      "stepOrder": 1,
      "actionText": "На власній точці прийняти 15 учора, 20 сьогодні та видати 7. Відкрити картку через список точок, натиснути Історія операцій, перевірити денні колонки і розгорнути рядок сьогодні.",
      "expectedText": "Початок 15, надходження +20, видача −7, кінець 28; деталі мають залишки 35 і 28. Поточний запас 28 та 7 в отримувача. Скриншоти ключових кроків збережені; власні локації архівовані з повторним GET."
    }
  ],
  "createdAt": "2026-12-15T08:36:49.608499",
  "updatedAt": "2026-12-15T08:45:58.649494"
}
```
