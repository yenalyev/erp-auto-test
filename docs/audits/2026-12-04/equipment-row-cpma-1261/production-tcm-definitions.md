# production TCM — перевірка вимоги та кейсів

```json
{
  "endpoint": "http://tcm.local",
  "featureId": 209,
  "criteria": [
    "AC-01",
    "AC-02",
    "AC-03",
    "AC-04"
  ],
  "cases": [
    {
      "id": 2636,
      "testId": "TC-EQU-ROW-UI-001",
      "acId": "AC-01",
      "method": "singleRowsOpenTheirOwnDetailsFromInventoryCells",
      "automation": true
    },
    {
      "id": 2637,
      "testId": "TC-EQU-ROW-UI-002",
      "acId": "AC-02",
      "method": "groupRowTogglesAndChildStatusCellOpensSelectedUnit",
      "automation": true
    },
    {
      "id": 2638,
      "testId": "TC-EQU-ROW-UI-003",
      "acId": "AC-03",
      "method": "selectionAndExpandControlsKeepTheirOwnActions",
      "automation": true
    },
    {
      "id": 2639,
      "testId": "TC-EQU-ROW-UI-004",
      "acId": "AC-04",
      "method": "kitGroupRowExpandsAndChildStatusCellOpensKitDetails",
      "automation": true
    }
  ]
}
```
