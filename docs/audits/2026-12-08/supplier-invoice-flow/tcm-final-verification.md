# TCM final verification

Для кожного середовища повторно прочитано обидві вимоги та 38 кейсів. Документація, automation IDs, зв’язки й останні статуси збігаються з фактичними виконаннями. Кожен прогін перевірений GET після імпорту; environment=dev.

## production

- [Фіча REQ/AC/23 TC](http://tcm.local/features/219/detail).
- [Суміжний імпорт REQ/AC/15 TC](http://tcm.local/features/197/detail).

- [Прогін 525](http://tcm.local/test-runs/525): `{'PASS': 10, 'SKIPPED': 5}`; ERP `dev`.
- [Прогін 526](http://tcm.local/test-runs/526): `{'PASS': 11, 'SKIPPED': 3, 'FAIL': 1}`; ERP `dev`.
- [Прогін 527](http://tcm.local/test-runs/527): `{'PASS': 4, 'FAIL': 1}`; ERP `dev`.
- [Прогін 521](http://tcm.local/test-runs/521): `{'PASS': 7, 'FAIL': 11}`; ERP `dev`.
- [Прогін 522](http://tcm.local/test-runs/522): `{'PASS': 11, 'FAIL': 10}`; ERP `dev`.
- [Прогін 523](http://tcm.local/test-runs/523): `{'PASS': 8, 'FAIL': 2}`; ERP `dev`.
- [Прогін 524](http://tcm.local/test-runs/524): `{'PASS': 3}`; ERP `dev`.
- [Прогін 528](http://tcm.local/test-runs/528): `{'FAIL': 2}`; ERP `dev`.
- [Прогін 529](http://tcm.local/test-runs/529): `{'PASS': 1}`; ERP `dev`.
## stage

- [Фіча REQ/AC/23 TC](http://localhost:18100/features/149/detail).
- [Суміжний імпорт REQ/AC/15 TC](http://localhost:18100/features/150/detail).

- [Прогін 229](http://localhost:18100/test-runs/229): `{'PASS': 10, 'SKIPPED': 5}`; ERP `dev`.
- [Прогін 230](http://localhost:18100/test-runs/230): `{'PASS': 11, 'SKIPPED': 3, 'FAIL': 1}`; ERP `dev`.
- [Прогін 231](http://localhost:18100/test-runs/231): `{'PASS': 4, 'FAIL': 1}`; ERP `dev`.
- [Прогін 223](http://localhost:18100/test-runs/223): `{'PASS': 7, 'FAIL': 11}`; ERP `dev`.
- [Прогін 224](http://localhost:18100/test-runs/224): `{'PASS': 11, 'FAIL': 10}`; ERP `dev`.
- [Прогін 225](http://localhost:18100/test-runs/225): `{'PASS': 8, 'FAIL': 2}`; ERP `dev`.
- [Прогін 226](http://localhost:18100/test-runs/226): `{'PASS': 3}`; ERP `dev`.
- [Прогін 227](http://localhost:18100/test-runs/227): `{'FAIL': 2}`; ERP `dev`.
- [Прогін 228](http://localhost:18100/test-runs/228): `{'PASS': 1}`; ERP `dev`.

## GET readback

```json
{
  "production": {
    "endpoint": "http://tcm.local",
    "featureId": 219,
    "adjacentFeatureId": 197,
    "cases": [
      {
        "testId": "TC-SIF-UI-006",
        "status": "PASS",
        "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
        "automation": true
      },
      {
        "testId": "TC-SIF-API-009",
        "status": "PASS",
        "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
        "automation": true
      },
      {
        "testId": "TC-SIF-API-011",
        "status": "PASS",
        "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
        "automation": true
      },
      {
        "testId": "TC-SIF-UI-007",
        "status": "PASS",
        "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
        "automation": true
      },
      {
        "testId": "TC-SIF-UI-002",
        "status": "PASS",
        "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
        "automation": true
      },
      {
        "testId": "TC-SIF-API-004",
        "status": "PASS",
        "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
        "automation": true
      },
      {
        "testId": "TC-SIF-UI-005",
        "status": "PASS",
        "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
        "automation": true
      },
      {
        "testId": "TC-SIF-API-001",
        "status": "PASS",
        "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
        "automation": true
      },
      {
        "testId": "TC-SIF-UI-003",
        "status": "PASS",
        "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
        "automation": true
      },
      {
        "testId": "TC-SIF-UI-001",
        "status": "PASS",
        "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
        "automation": true
      },
      {
        "testId": "TC-SIF-UI-004",
        "status": "PASS",
        "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
        "automation": true
      },
      {
        "testId": "TC-SIF-API-002",
        "status": "PASS",
        "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
        "automation": true
      },
      {
        "testId": "TC-SIF-API-012",
        "status": "FAIL",
        "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
        "automation": true
      },
      {
        "testId": "TC-SIF-API-010",
        "status": "PASS",
        "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
        "automation": true
      },
      {
        "testId": "TC-SIF-API-014",
        "status": "PASS",
        "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
        "automation": true
      },
      {
        "testId": "TC-SIF-API-006",
        "status": "PASS",
        "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
        "automation": true
      },
      {
        "testId": "TC-SIF-API-005",
        "status": "PASS",
        "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
        "automation": true
      },
      {
        "testId": "TC-SIF-API-007",
        "status": "PASS",
        "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
        "automation": true
      },
      {
        "testId": "TC-SIF-API-003",
        "status": "PASS",
        "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
        "automation": true
      },
      {
        "testId": "TC-SIF-API-008",
        "status": "PASS",
        "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
        "automation": true
      },
      {
        "testId": "TC-SIF-API-013",
        "status": "PASS",
        "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
        "automation": true
      },
      {
        "testId": "TC-SIF-API-015",
        "status": "FAIL",
        "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
        "automation": true
      },
      {
        "testId": "TC-SIF-UI-008",
        "status": "PASS",
        "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
        "automation": true
      },
      {
        "testId": "TC-REL-IP-API-008",
        "status": "PASS",
        "featureId": "REQ-REL-INVOICE-IMPORT",
        "automation": true
      },
      {
        "testId": "TC-REL-IP-API-002",
        "status": "PASS",
        "featureId": "REQ-REL-INVOICE-IMPORT",
        "automation": true
      },
      {
        "testId": "TC-REL-IP-API-007",
        "status": "PASS",
        "featureId": "REQ-REL-INVOICE-IMPORT",
        "automation": true
      },
      {
        "testId": "TC-REL-IP-UI-004",
        "status": "FAIL",
        "featureId": "REQ-REL-INVOICE-IMPORT",
        "automation": true
      },
      {
        "testId": "TC-REL-IP-API-001",
        "status": "PASS",
        "featureId": "REQ-REL-INVOICE-IMPORT",
        "automation": true
      },
      {
        "testId": "TC-REL-IP-API-006",
        "status": "PASS",
        "featureId": "REQ-REL-INVOICE-IMPORT",
        "automation": true
      },
      {
        "testId": "TC-REL-IP-API-010",
        "status": "PASS",
        "featureId": "REQ-REL-INVOICE-IMPORT",
        "automation": true
      },
      {
        "testId": "TC-REL-IP-UI-001",
        "status": "PASS",
        "featureId": "REQ-REL-INVOICE-IMPORT",
        "automation": true
      },
      {
        "testId": "TC-REL-IP-UI-002",
        "status": "PASS",
        "featureId": "REQ-REL-INVOICE-IMPORT",
        "automation": true
      },
      {
        "testId": "TC-REL-IP-API-009",
        "status": "PASS",
        "featureId": "REQ-REL-INVOICE-IMPORT",
        "automation": true
      },
      {
        "testId": "TC-REL-IP-API-005",
        "status": "PASS",
        "featureId": "REQ-REL-INVOICE-IMPORT",
        "automation": true
      },
      {
        "testId": "TC-REL-IP-UI-003",
        "status": "PASS",
        "featureId": "REQ-REL-INVOICE-IMPORT",
        "automation": true
      },
      {
        "testId": "TC-REL-IP-UI-005",
        "status": "PASS",
        "featureId": "REQ-REL-INVOICE-IMPORT",
        "automation": true
      },
      {
        "testId": "TC-REL-IP-API-003",
        "status": "PASS",
        "featureId": "REQ-REL-INVOICE-IMPORT",
        "automation": true
      },
      {
        "testId": "TC-REL-IP-API-004",
        "status": "PASS",
        "featureId": "REQ-REL-INVOICE-IMPORT",
        "automation": true
      }
    ],
    "runs": [
      {
        "runId": 525,
        "name": "AUTO supplier-invoice-flow-adjacent-dev-20261208-r1",
        "remoteRunId": null,
        "counts": {
          "PASS": 10,
          "SKIPPED": 5
        },
        "environment": "dev"
      },
      {
        "runId": 526,
        "name": "AUTO supplier-invoice-flow-adjacent-dev-20261208-r2",
        "remoteRunId": null,
        "counts": {
          "PASS": 11,
          "SKIPPED": 3,
          "FAIL": 1
        },
        "environment": "dev"
      },
      {
        "runId": 527,
        "name": "AUTO supplier-invoice-flow-adjacent-ui-dev-20261208-r3",
        "remoteRunId": null,
        "counts": {
          "PASS": 4,
          "FAIL": 1
        },
        "environment": "dev"
      },
      {
        "runId": 521,
        "name": "AUTO supplier-invoice-flow-dev-20261208-r1",
        "remoteRunId": null,
        "counts": {
          "PASS": 7,
          "FAIL": 11
        },
        "environment": "dev"
      },
      {
        "runId": 522,
        "name": "AUTO supplier-invoice-flow-dev-20261208-r2",
        "remoteRunId": null,
        "counts": {
          "PASS": 11,
          "FAIL": 10
        },
        "environment": "dev"
      },
      {
        "runId": 523,
        "name": "AUTO supplier-invoice-flow-dev-20261208-r3",
        "remoteRunId": null,
        "counts": {
          "PASS": 8,
          "FAIL": 2
        },
        "environment": "dev"
      },
      {
        "runId": 524,
        "name": "AUTO supplier-invoice-flow-dev-20261208-r4",
        "remoteRunId": null,
        "counts": {
          "PASS": 3
        },
        "environment": "dev"
      },
      {
        "runId": 528,
        "name": "AUTO supplier-invoice-flow-dev-20261208-r5",
        "remoteRunId": null,
        "counts": {
          "FAIL": 2
        },
        "environment": "dev"
      },
      {
        "runId": 529,
        "name": "AUTO supplier-invoice-flow-dev-20261208-r6",
        "remoteRunId": null,
        "counts": {
          "PASS": 1
        },
        "environment": "dev"
      }
    ],
    "verified": true
  },
  "stage": {
    "endpoint": "http://localhost:18100",
    "featureId": 149,
    "adjacentFeatureId": 150,
    "cases": [
      {
        "testId": "TC-SIF-UI-006",
        "status": "PASS",
        "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
        "automation": true
      },
      {
        "testId": "TC-SIF-API-009",
        "status": "PASS",
        "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
        "automation": true
      },
      {
        "testId": "TC-SIF-API-011",
        "status": "PASS",
        "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
        "automation": true
      },
      {
        "testId": "TC-SIF-UI-007",
        "status": "PASS",
        "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
        "automation": true
      },
      {
        "testId": "TC-SIF-UI-002",
        "status": "PASS",
        "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
        "automation": true
      },
      {
        "testId": "TC-SIF-API-004",
        "status": "PASS",
        "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
        "automation": true
      },
      {
        "testId": "TC-SIF-UI-005",
        "status": "PASS",
        "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
        "automation": true
      },
      {
        "testId": "TC-SIF-API-001",
        "status": "PASS",
        "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
        "automation": true
      },
      {
        "testId": "TC-SIF-UI-003",
        "status": "PASS",
        "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
        "automation": true
      },
      {
        "testId": "TC-SIF-UI-001",
        "status": "PASS",
        "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
        "automation": true
      },
      {
        "testId": "TC-SIF-UI-004",
        "status": "PASS",
        "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
        "automation": true
      },
      {
        "testId": "TC-SIF-API-002",
        "status": "PASS",
        "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
        "automation": true
      },
      {
        "testId": "TC-SIF-API-012",
        "status": "FAIL",
        "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
        "automation": true
      },
      {
        "testId": "TC-SIF-API-010",
        "status": "PASS",
        "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
        "automation": true
      },
      {
        "testId": "TC-SIF-API-014",
        "status": "PASS",
        "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
        "automation": true
      },
      {
        "testId": "TC-SIF-API-006",
        "status": "PASS",
        "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
        "automation": true
      },
      {
        "testId": "TC-SIF-API-005",
        "status": "PASS",
        "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
        "automation": true
      },
      {
        "testId": "TC-SIF-API-007",
        "status": "PASS",
        "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
        "automation": true
      },
      {
        "testId": "TC-SIF-API-003",
        "status": "PASS",
        "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
        "automation": true
      },
      {
        "testId": "TC-SIF-API-008",
        "status": "PASS",
        "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
        "automation": true
      },
      {
        "testId": "TC-SIF-API-013",
        "status": "PASS",
        "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
        "automation": true
      },
      {
        "testId": "TC-SIF-API-015",
        "status": "FAIL",
        "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
        "automation": true
      },
      {
        "testId": "TC-SIF-UI-008",
        "status": "PASS",
        "featureId": "REQ-SUPPLIER-INVOICE-FLOW",
        "automation": true
      },
      {
        "testId": "TC-REL-IP-API-008",
        "status": "PASS",
        "featureId": "REQ-REL-INVOICE-IMPORT",
        "automation": true
      },
      {
        "testId": "TC-REL-IP-API-002",
        "status": "PASS",
        "featureId": "REQ-REL-INVOICE-IMPORT",
        "automation": true
      },
      {
        "testId": "TC-REL-IP-API-007",
        "status": "PASS",
        "featureId": "REQ-REL-INVOICE-IMPORT",
        "automation": true
      },
      {
        "testId": "TC-REL-IP-UI-004",
        "status": "FAIL",
        "featureId": "REQ-REL-INVOICE-IMPORT",
        "automation": true
      },
      {
        "testId": "TC-REL-IP-API-001",
        "status": "PASS",
        "featureId": "REQ-REL-INVOICE-IMPORT",
        "automation": true
      },
      {
        "testId": "TC-REL-IP-API-006",
        "status": "PASS",
        "featureId": "REQ-REL-INVOICE-IMPORT",
        "automation": true
      },
      {
        "testId": "TC-REL-IP-API-010",
        "status": "PASS",
        "featureId": "REQ-REL-INVOICE-IMPORT",
        "automation": true
      },
      {
        "testId": "TC-REL-IP-UI-001",
        "status": "PASS",
        "featureId": "REQ-REL-INVOICE-IMPORT",
        "automation": true
      },
      {
        "testId": "TC-REL-IP-UI-002",
        "status": "PASS",
        "featureId": "REQ-REL-INVOICE-IMPORT",
        "automation": true
      },
      {
        "testId": "TC-REL-IP-API-009",
        "status": "PASS",
        "featureId": "REQ-REL-INVOICE-IMPORT",
        "automation": true
      },
      {
        "testId": "TC-REL-IP-API-005",
        "status": "PASS",
        "featureId": "REQ-REL-INVOICE-IMPORT",
        "automation": true
      },
      {
        "testId": "TC-REL-IP-UI-003",
        "status": "PASS",
        "featureId": "REQ-REL-INVOICE-IMPORT",
        "automation": true
      },
      {
        "testId": "TC-REL-IP-UI-005",
        "status": "PASS",
        "featureId": "REQ-REL-INVOICE-IMPORT",
        "automation": true
      },
      {
        "testId": "TC-REL-IP-API-003",
        "status": "PASS",
        "featureId": "REQ-REL-INVOICE-IMPORT",
        "automation": true
      },
      {
        "testId": "TC-REL-IP-API-004",
        "status": "PASS",
        "featureId": "REQ-REL-INVOICE-IMPORT",
        "automation": true
      }
    ],
    "runs": [
      {
        "runId": 229,
        "name": "AUTO supplier-invoice-flow-adjacent-dev-20261208-r1",
        "remoteRunId": null,
        "counts": {
          "PASS": 10,
          "SKIPPED": 5
        },
        "environment": "dev"
      },
      {
        "runId": 230,
        "name": "AUTO supplier-invoice-flow-adjacent-dev-20261208-r2",
        "remoteRunId": null,
        "counts": {
          "PASS": 11,
          "SKIPPED": 3,
          "FAIL": 1
        },
        "environment": "dev"
      },
      {
        "runId": 231,
        "name": "AUTO supplier-invoice-flow-adjacent-ui-dev-20261208-r3",
        "remoteRunId": null,
        "counts": {
          "PASS": 4,
          "FAIL": 1
        },
        "environment": "dev"
      },
      {
        "runId": 223,
        "name": "AUTO supplier-invoice-flow-dev-20261208-r1",
        "remoteRunId": null,
        "counts": {
          "PASS": 7,
          "FAIL": 11
        },
        "environment": "dev"
      },
      {
        "runId": 224,
        "name": "AUTO supplier-invoice-flow-dev-20261208-r2",
        "remoteRunId": null,
        "counts": {
          "PASS": 11,
          "FAIL": 10
        },
        "environment": "dev"
      },
      {
        "runId": 225,
        "name": "AUTO supplier-invoice-flow-dev-20261208-r3",
        "remoteRunId": null,
        "counts": {
          "PASS": 8,
          "FAIL": 2
        },
        "environment": "dev"
      },
      {
        "runId": 226,
        "name": "AUTO supplier-invoice-flow-dev-20261208-r4",
        "remoteRunId": null,
        "counts": {
          "PASS": 3
        },
        "environment": "dev"
      },
      {
        "runId": 227,
        "name": "AUTO supplier-invoice-flow-dev-20261208-r5",
        "remoteRunId": null,
        "counts": {
          "FAIL": 2
        },
        "environment": "dev"
      },
      {
        "runId": 228,
        "name": "AUTO supplier-invoice-flow-dev-20261208-r6",
        "remoteRunId": null,
        "counts": {
          "PASS": 1
        },
        "environment": "dev"
      }
    ],
    "verified": true
  }
}
```
