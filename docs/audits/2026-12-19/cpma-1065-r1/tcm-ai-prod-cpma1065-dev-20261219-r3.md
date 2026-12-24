# TCM readback

```json
{
  "id": 827,
  "name": "AUTO CPMA-1065 r3",
  "status": "COMPLETED",
  "environment": "dev",
  "version": null,
  "assignee": "autotest",
  "testPlanId": 141,
  "testPlanName": "AUTO TP REQ-RVW-BOM",
  "startedAt": "2026-12-19T09:58:04.312207",
  "completedAt": "2026-12-19T09:58:04.575554",
  "createdAt": "2026-12-19T09:58:04.312309",
  "items": [
    {
      "id": 23056,
      "testId": "TC-RVW-BOM-001",
      "title": "Пряме переміщення відстежуваного ресурсу",
      "status": "PASS",
      "actualResult": null,
      "comment": null,
      "defectId": null,
      "automationTestId": "TC-RVW-BOM-001",
      "executedAt": "2026-12-19T11:51:41"
    },
    {
      "id": 23057,
      "testId": "TC-RVW-BOM-002",
      "title": "Переміщення продукту власного виробництва",
      "status": "FAIL",
      "actualResult": "[sum for resourceId=19075] \nExpecting actual:\n  0.0\nto be close to:\n  8.0\nby less than 0.001 but difference was 8.0.\n(a difference of exactly 0.001 being considered valid)",
      "comment": null,
      "defectId": null,
      "automationTestId": "TC-RVW-BOM-002",
      "executedAt": "2026-12-19T11:51:44"
    },
    {
      "id": 23058,
      "testId": "TC-RVW-BOM-031",
      "title": "Інвентаризаційна партія: техкарта раніше того самого дня",
      "status": "PASS",
      "actualResult": null,
      "comment": null,
      "defectId": null,
      "automationTestId": "TC-RVW-BOM-031",
      "executedAt": "2026-12-19T11:51:49"
    },
    {
      "id": 23059,
      "testId": "TC-RVW-BOM-038",
      "title": "Інвентаризаційна партія: контроль техкарти на три дні раніше",
      "status": "PASS",
      "actualResult": null,
      "comment": null,
      "defectId": null,
      "automationTestId": "TC-RVW-BOM-038",
      "executedAt": "2026-12-19T11:52:14"
    },
    {
      "id": 23060,
      "testId": "TC-UI-RVW-BOM-001",
      "title": "UI: пошук B у видачі інвентаризаційної A з картою того самого дня",
      "status": "PASS",
      "actualResult": null,
      "comment": null,
      "defectId": null,
      "automationTestId": "TC-UI-RVW-BOM-001",
      "executedAt": "2026-12-19T11:53:08"
    }
  ]
}
```
