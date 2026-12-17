# Останні результати кожного сценарію

> Результати виконання за попереднім контрактом. Погодження користувача
> 07.12.2026 змінило очікування AC-01/02 і зняло кваліфікацію двох розбіжностей
> як дефектів. Статуси нижче не переписані; нового прогону немає.
> [Чинне рішення](../entity-change-contract-accepted/decision.md).

```json
{
  "note": "Latest execution per method and data-provider parameters across three preserved runs; not a new imported run.",
  "instanceTotals": {
    "PASS": 24,
    "FAIL": 6
  },
  "instances": [
    {
      "testId": "TC-ECR-RES-009",
      "method": "resourceAnonymousAccess",
      "parameters": [],
      "status": "PASS",
      "sourceRun": "entity-change-dev-20261207-r2",
      "evidence": "main/evidence-index.md",
      "testng": "main/testng-results.xml"
    },
    {
      "testId": "TC-ECR-RES-003",
      "method": "resourceApplyCreate",
      "parameters": [],
      "status": "PASS",
      "sourceRun": "entity-change-dev-20261207-r2",
      "evidence": "main/evidence-index.md",
      "testng": "main/testng-results.xml"
    },
    {
      "testId": "TC-ECR-RES-006",
      "method": "resourceApplyUpdate",
      "parameters": [],
      "status": "PASS",
      "sourceRun": "entity-change-dev-20261207-r2",
      "evidence": "main/evidence-index.md",
      "testng": "main/testng-results.xml"
    },
    {
      "testId": "TC-ECR-RES-008",
      "method": "resourceConcurrentDecision",
      "parameters": [],
      "status": "PASS",
      "sourceRun": "entity-change-dev-20261207-r2",
      "evidence": "main/evidence-index.md",
      "testng": "main/testng-results.xml"
    },
    {
      "testId": "TC-ECR-RES-001",
      "method": "resourcePendingCreate",
      "parameters": [],
      "status": "FAIL",
      "sourceRun": "entity-change-dev-20261207-r2",
      "evidence": "main/evidence-index.md",
      "testng": "main/testng-results.xml"
    },
    {
      "testId": "TC-ECR-RES-004",
      "method": "resourcePendingUpdate",
      "parameters": [],
      "status": "FAIL",
      "sourceRun": "entity-change-dev-20261207-r2",
      "evidence": "main/evidence-index.md",
      "testng": "main/testng-results.xml"
    },
    {
      "testId": "TC-ECR-RES-002",
      "method": "resourceRejectCreate",
      "parameters": [],
      "status": "FAIL",
      "sourceRun": "entity-change-dev-20261207-r2",
      "evidence": "main/evidence-index.md",
      "testng": "main/testng-results.xml"
    },
    {
      "testId": "TC-ECR-RES-005",
      "method": "resourceRejectUpdate",
      "parameters": [],
      "status": "PASS",
      "sourceRun": "entity-change-dev-20261207-r2",
      "evidence": "main/evidence-index.md",
      "testng": "main/testng-results.xml"
    },
    {
      "testId": "TC-ECR-RES-007",
      "method": "resourceRequiredReasons",
      "parameters": [],
      "status": "PASS",
      "sourceRun": "entity-change-dev-20261207-r2",
      "evidence": "main/evidence-index.md",
      "testng": "main/testng-results.xml"
    },
    {
      "testId": "TC-ECR-RES-010",
      "method": "resourceScopedReaderCannotDecide",
      "parameters": [
        "LOCATION"
      ],
      "status": "PASS",
      "sourceRun": "entity-change-reader-dev-20261207-r1",
      "evidence": "reader-r1/evidence-index.md",
      "testng": "reader-r1/testng-results.xml"
    },
    {
      "testId": "TC-ECR-RES-010",
      "method": "resourceScopedReaderCannotDecide",
      "parameters": [
        "SUBTREE"
      ],
      "status": "PASS",
      "sourceRun": "entity-change-reader-dev-20261207-r1",
      "evidence": "reader-r1/evidence-index.md",
      "testng": "reader-r1/testng-results.xml"
    },
    {
      "testId": "TC-ECR-TM-009",
      "method": "techMapAnonymousAccess",
      "parameters": [],
      "status": "PASS",
      "sourceRun": "entity-change-dev-20261207-r2",
      "evidence": "main/evidence-index.md",
      "testng": "main/testng-results.xml"
    },
    {
      "testId": "TC-ECR-TM-003",
      "method": "techMapApplyCreate",
      "parameters": [],
      "status": "PASS",
      "sourceRun": "entity-change-dev-20261207-r2",
      "evidence": "main/evidence-index.md",
      "testng": "main/testng-results.xml"
    },
    {
      "testId": "TC-ECR-TM-006",
      "method": "techMapApplyUpdate",
      "parameters": [],
      "status": "PASS",
      "sourceRun": "entity-change-dev-20261207-r2",
      "evidence": "main/evidence-index.md",
      "testng": "main/testng-results.xml"
    },
    {
      "testId": "TC-ECR-TM-008",
      "method": "techMapConcurrentDecision",
      "parameters": [],
      "status": "PASS",
      "sourceRun": "entity-change-dev-20261207-r2",
      "evidence": "main/evidence-index.md",
      "testng": "main/testng-results.xml"
    },
    {
      "testId": "TC-ECR-TM-001",
      "method": "techMapPendingCreate",
      "parameters": [],
      "status": "FAIL",
      "sourceRun": "entity-change-dev-20261207-r2",
      "evidence": "main/evidence-index.md",
      "testng": "main/testng-results.xml"
    },
    {
      "testId": "TC-ECR-TM-004",
      "method": "techMapPendingUpdate",
      "parameters": [],
      "status": "FAIL",
      "sourceRun": "entity-change-dev-20261207-r2",
      "evidence": "main/evidence-index.md",
      "testng": "main/testng-results.xml"
    },
    {
      "testId": "TC-ECR-TM-002",
      "method": "techMapRejectCreate",
      "parameters": [],
      "status": "FAIL",
      "sourceRun": "entity-change-dev-20261207-r2",
      "evidence": "main/evidence-index.md",
      "testng": "main/testng-results.xml"
    },
    {
      "testId": "TC-ECR-TM-005",
      "method": "techMapRejectUpdate",
      "parameters": [],
      "status": "PASS",
      "sourceRun": "entity-change-dev-20261207-r2",
      "evidence": "main/evidence-index.md",
      "testng": "main/testng-results.xml"
    },
    {
      "testId": "TC-ECR-TM-007",
      "method": "techMapRequiredReasons",
      "parameters": [],
      "status": "PASS",
      "sourceRun": "entity-change-dev-20261207-r2",
      "evidence": "main/evidence-index.md",
      "testng": "main/testng-results.xml"
    },
    {
      "testId": "TC-ECR-TM-010",
      "method": "techMapScopedReaderCannotDecide",
      "parameters": [
        "LOCATION"
      ],
      "status": "PASS",
      "sourceRun": "entity-change-tech-map-reader-dev-20261207-r1",
      "evidence": "tech-map-reader-r1/evidence-index.md",
      "testng": "tech-map-reader-r1/testng-results.xml"
    },
    {
      "testId": "TC-ECR-TM-010",
      "method": "techMapScopedReaderCannotDecide",
      "parameters": [
        "SUBTREE"
      ],
      "status": "PASS",
      "sourceRun": "entity-change-tech-map-reader-dev-20261207-r1",
      "evidence": "tech-map-reader-r1/evidence-index.md",
      "testng": "tech-map-reader-r1/testng-results.xml"
    },
    {
      "testId": "TC-ECR-RES-UI-003",
      "method": "resourceClosedRequestWholeRowOpensDetails",
      "parameters": [
        "CANCELLED"
      ],
      "status": "PASS",
      "sourceRun": "entity-change-dev-20261207-r2",
      "evidence": "main/evidence-index.md",
      "testng": "main/testng-results.xml"
    },
    {
      "testId": "TC-ECR-RES-UI-003",
      "method": "resourceClosedRequestWholeRowOpensDetails",
      "parameters": [
        "REJECTED"
      ],
      "status": "PASS",
      "sourceRun": "entity-change-dev-20261207-r2",
      "evidence": "main/evidence-index.md",
      "testng": "main/testng-results.xml"
    },
    {
      "testId": "TC-ECR-RES-UI-003",
      "method": "resourceClosedRequestWholeRowOpensDetails",
      "parameters": [
        "APPLIED"
      ],
      "status": "PASS",
      "sourceRun": "entity-change-dev-20261207-r2",
      "evidence": "main/evidence-index.md",
      "testng": "main/testng-results.xml"
    },
    {
      "testId": "TC-ECR-RES-UI-002",
      "method": "resourceOpenRequestWholeRowOpensDetails",
      "parameters": [
        "false"
      ],
      "status": "PASS",
      "sourceRun": "entity-change-dev-20261207-r2",
      "evidence": "main/evidence-index.md",
      "testng": "main/testng-results.xml"
    },
    {
      "testId": "TC-ECR-RES-UI-002",
      "method": "resourceOpenRequestWholeRowOpensDetails",
      "parameters": [
        "true"
      ],
      "status": "PASS",
      "sourceRun": "entity-change-dev-20261207-r2",
      "evidence": "main/evidence-index.md",
      "testng": "main/testng-results.xml"
    },
    {
      "testId": "TC-ECR-RES-UI-004",
      "method": "resourceRowSelectsCorrectRequestAndLinkStillWorks",
      "parameters": [],
      "status": "PASS",
      "sourceRun": "entity-change-dev-20261207-r2",
      "evidence": "main/evidence-index.md",
      "testng": "main/testng-results.xml"
    },
    {
      "testId": "TC-ECR-RES-UI-001",
      "method": "resourceComparisonAndRejection",
      "parameters": [],
      "status": "PASS",
      "sourceRun": "entity-change-dev-20261207-r2",
      "evidence": "main/evidence-index.md",
      "testng": "main/testng-results.xml"
    },
    {
      "testId": "TC-ECR-TM-UI-001",
      "method": "techMapComparisonAndRejection",
      "parameters": [],
      "status": "PASS",
      "sourceRun": "entity-change-dev-20261207-r2",
      "evidence": "main/evidence-index.md",
      "testng": "main/testng-results.xml"
    }
  ]
}
```
