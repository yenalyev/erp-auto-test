# Actual execution

```json
{
  "environment": "dev",
  "endpoint": "https://dev.cukerochka.sbs",
  "invocationCounts": {
    "PASS": 6
  },
  "caseCounts": {
    "PASS": 3
  },
  "cleanup": "PASS",
  "configurationFailures": [],
  "actual": [
    {
      "name": "countsMovementsAcrossTabs",
      "status": "PASS",
      "parameters": [
        "\n                sent\n              "
      ],
      "error": null
    },
    {
      "name": "countsMovementsAcrossTabs",
      "status": "PASS",
      "parameters": [
        "\n                received\n              "
      ],
      "error": null
    },
    {
      "name": "countsMovementsAcrossTabs",
      "status": "PASS",
      "parameters": [
        "\n                active\n              "
      ],
      "error": null
    },
    {
      "name": "countsMovementsAcrossTabs",
      "status": "PASS",
      "parameters": [
        "\n                lost\n              "
      ],
      "error": null
    },
    {
      "name": "filtersUpdateCountAndEmptySelectionShowsZero",
      "status": "PASS",
      "parameters": [],
      "error": null
    },
    {
      "name": "countCoversAllPagesAndSurvivesReload",
      "status": "PASS",
      "parameters": [],
      "error": null
    }
  ],
  "screenshots": [
    {
      "name": "TC-REL-COUNT-UI-001-lost",
      "path": "relocation-count-dev-20261215-r3-allure-screenshots\\2f0df034-c22a-4641-a83d-57f3bf9b6364-attachment.png"
    },
    {
      "name": "TC-REL-COUNT-UI-001-lost-mobile",
      "path": "relocation-count-dev-20261215-r3-allure-screenshots\\667bc99b-a0e1-4563-8885-23e6f483cf58-attachment.png"
    },
    {
      "name": "TC-REL-COUNT-UI-001 - final state",
      "path": "relocation-count-dev-20261215-r3-allure-screenshots\\41f5ca17-d6d1-4d34-8e75-28e26fb55c14-attachment.png"
    },
    {
      "name": "TC-REL-COUNT-UI-001-sent",
      "path": "relocation-count-dev-20261215-r3-allure-screenshots\\a55186cd-f632-440a-b8da-87cb63477ab7-attachment.png"
    },
    {
      "name": "TC-REL-COUNT-UI-001-sent-mobile",
      "path": "relocation-count-dev-20261215-r3-allure-screenshots\\28895410-2676-449a-bca3-2d098747e199-attachment.png"
    },
    {
      "name": "TC-REL-COUNT-UI-001 - final state",
      "path": "relocation-count-dev-20261215-r3-allure-screenshots\\76260a35-d9d4-4df6-a9b9-ba9c4d063378-attachment.png"
    },
    {
      "name": "TC-REL-COUNT-UI-003-second-page",
      "path": "relocation-count-dev-20261215-r3-allure-screenshots\\45a6f02d-4aab-4114-88cc-62e925147d66-attachment.png"
    },
    {
      "name": "TC-REL-COUNT-UI-003-reload",
      "path": "relocation-count-dev-20261215-r3-allure-screenshots\\5a97ce42-4c00-477c-8574-2891b296fe27-attachment.png"
    },
    {
      "name": "TC-REL-COUNT-UI-003 - final state",
      "path": "relocation-count-dev-20261215-r3-allure-screenshots\\c88d1915-b8d0-4df5-8097-7f126d3a74e1-attachment.png"
    },
    {
      "name": "TC-REL-COUNT-UI-001-received",
      "path": "relocation-count-dev-20261215-r3-allure-screenshots\\51c9ee13-3f97-4bbc-99ee-b758d8a83ce8-attachment.png"
    },
    {
      "name": "TC-REL-COUNT-UI-001-received-mobile",
      "path": "relocation-count-dev-20261215-r3-allure-screenshots\\300bce74-4422-48ec-9e42-9f7383a44dc0-attachment.png"
    },
    {
      "name": "TC-REL-COUNT-UI-001 - final state",
      "path": "relocation-count-dev-20261215-r3-allure-screenshots\\6a8a6841-9294-4337-bc58-8cf0b6b5e226-attachment.png"
    },
    {
      "name": "TC-REL-COUNT-UI-001-active",
      "path": "relocation-count-dev-20261215-r3-allure-screenshots\\f36d39b5-bb8a-4d68-8957-9d3aede16365-attachment.png"
    },
    {
      "name": "TC-REL-COUNT-UI-001-active-mobile",
      "path": "relocation-count-dev-20261215-r3-allure-screenshots\\9c783ffa-7710-4d0e-9e9d-0dacd7fe7fb0-attachment.png"
    },
    {
      "name": "TC-REL-COUNT-UI-001 - final state",
      "path": "relocation-count-dev-20261215-r3-allure-screenshots\\a458c5bc-8a59-4423-88ad-17edd8b29c73-attachment.png"
    },
    {
      "name": "TC-REL-COUNT-UI-002-empty",
      "path": "relocation-count-dev-20261215-r3-allure-screenshots\\3982aad7-ea40-46bb-87c7-5294c22158a6-attachment.png"
    },
    {
      "name": "TC-REL-COUNT-UI-002-restored",
      "path": "relocation-count-dev-20261215-r3-allure-screenshots\\811106d2-d791-4520-80a0-1a6918b5f99e-attachment.png"
    },
    {
      "name": "TC-REL-COUNT-UI-002 - final state",
      "path": "relocation-count-dev-20261215-r3-allure-screenshots\\86ad4d40-25d3-4690-b5ac-3650fb427c12-attachment.png"
    }
  ],
  "textEvidence": [
    {
      "name": "Owned count fixture",
      "content": "source=16688; recipient=16689; sibling=16690; history=[32974, 32975, 32979, 32980, 32981, 32982, 32983, 32984, 32985, 32986, 32987, 32988, 32989, 32990, 32991, 32992, 32993, 32994, 32995, 32996, 32997, 32998, 32999, 33000, 33001, 33002]"
    },
    {
      "name": "Retained immutable filter-test history",
      "content": "Internal FINISHED/RETURNED history cannot be deleted through the API. IDs: [32972, 32973, 32974, 32975, 32976, 32977, 32978, 32979, 32980, 32981, 32982, 32983, 32984, 32985, 32986, 32987, 32988, 32989, 32990, 32991, 32992, 32993, 32994, 32995, 32996, 32997, 32998, 32999, 33000, 33001, 33002]; equipment receipt anchors: []; owned locations archived; equipment retired; resources archived."
    }
  ],
  "results": [
    {
      "testCaseId": "TC-REL-COUNT-UI-001",
      "status": "PASS",
      "durationMs": 140012,
      "executedAt": "2026-12-15T14:04:43",
      "errorMessage": null,
      "comment": "Actual dev invocations: {'PASS': 4}; cleanup=PASS; evidence docs/audits/2026-12-15/relocation-record-count-r1"
    },
    {
      "testCaseId": "TC-REL-COUNT-UI-002",
      "status": "PASS",
      "durationMs": 46909,
      "executedAt": "2026-12-15T14:07:07",
      "errorMessage": null,
      "comment": "Actual dev invocations: {'PASS': 1}; cleanup=PASS; evidence docs/audits/2026-12-15/relocation-record-count-r1"
    },
    {
      "testCaseId": "TC-REL-COUNT-UI-003",
      "status": "PASS",
      "durationMs": 64167,
      "executedAt": "2026-12-15T14:03:37",
      "errorMessage": null,
      "comment": "Actual dev invocations: {'PASS': 1}; cleanup=PASS; evidence docs/audits/2026-12-15/relocation-record-count-r1"
    }
  ]
}
```
