# region-archive-marking-dev-accepted-location-rule-results

```json
{
  "payload": {
    "remoteRunId": "region-archive-marking-dev-accepted-location-rule",
    "environment": "dev",
    "suite": "region-archive-marking",
    "runName": "Архівні записи регіонів — dev — region-archive-marking-dev-accepted-location-rule",
    "results": [
      {
        "testCaseId": "TC-RAM-UI-001",
        "status": "PASS",
        "durationMs": 29569,
        "executedAt": "2026-11-24T17:10:29",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-RAM-UI-002",
        "status": "PASS",
        "durationMs": 11700,
        "executedAt": "2026-11-24T17:11:04",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-RAM-UI-003",
        "status": "FAIL",
        "durationMs": 12550,
        "executedAt": "2026-11-24T17:11:19",
        "errorMessage": "\n              \nMultiple Failures (8 failures)\n-- failure 1 --\n[initial / ram-target-_1795533081374_T1 / перекреслення] \nexpected: true\n but was: false\nat RegionArchiveMarkingPage.checkAppearance(RegionArchiveMarkingPage.java:64)\n-- failure 2 --\n[initial / ram-target-_1795533081374_T1 / бейдж Архів] \nexpected: 1\n but was: 0\nat RegionArchiveMarkingPage.checkAppearance(RegionArchiveMarkingPage.java:65)\n-- failure 3 --\n[filtered / ram-target-_1795533081374_T1 / перекреслення] \nexpected: true\n but was: false\nat RegionArchiveMarkingPage.checkAppearance(RegionArchiveMarkingPage.java:64)\n-- failure 4 --\n[filtered / ram-target-_1795533081374_T1 / бейдж Архів] \nexpected: 1\n but was: 0\nat RegionArchiveMarkingPage.checkAppearance(RegionArchiveMarkingPage.java:65)\n-- failure 5 --\n[reset / ram-target-_1795533081374_T1 / перекреслення] \nexpected: true\n but was: false\nat RegionArchiveMarkingPage.checkAppearance(RegionArchiveMarkingPage.java:64)\n-- failure 6 --\n[reset / ram-target-_1795533081374_T1 / бейдж Архів] \nexpected: 1\n but was: 0\nat RegionArchiveMarkingPage.checkAppearance(RegionArchiveMarkingPage.java:65)\n-- failure 7 --\n[reload / ram-target-_1795533081374_T1 / перекреслення] \nexpected: true\n but was: false\nat RegionArchiveMarkingPage.checkAppearance(RegionArchiveMarkingPage.java:64)\n-- failure 8 --\n[reload / ram-target-_1795533081374_T1 / бейдж Архів] \nexpected: 1\n but was: 0\nat RegionArchiveMarkingPage.checkAppearance(RegionArchiveMarkingPage.java:65)\n            "
      },
      {
        "testCaseId": "TC-RAM-UI-004",
        "status": "PASS",
        "durationMs": 39104,
        "executedAt": "2026-11-24T17:12:18",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-RAM-UI-005",
        "status": "PASS",
        "durationMs": 30245,
        "executedAt": "2026-11-24T17:11:36",
        "errorMessage": null
      }
    ]
  },
  "instances": [
    {
      "testId": "TC-RAM-UI-001",
      "method": "archivedLocationsAreMarked",
      "status": "PASS",
      "parameters": [],
      "error": null
    },
    {
      "testId": "TC-RAM-UI-002",
      "method": "archivedMembersAreMarked",
      "status": "PASS",
      "parameters": [],
      "error": null
    },
    {
      "testId": "TC-RAM-UI-003",
      "method": "archivedResourcesAreMarked",
      "status": "FAIL",
      "parameters": [],
      "error": "\n              \nMultiple Failures (8 failures)\n-- failure 1 --\n[initial / ram-target-_1795533081374_T1 / перекреслення] \nexpected: true\n but was: false\nat RegionArchiveMarkingPage.checkAppearance(RegionArchiveMarkingPage.java:64)\n-- failure 2 --\n[initial / ram-target-_1795533081374_T1 / бейдж Архів] \nexpected: 1\n but was: 0\nat RegionArchiveMarkingPage.checkAppearance(RegionArchiveMarkingPage.java:65)\n-- failure 3 --\n[filtered / ram-target-_1795533081374_T1 / перекреслення] \nexpected: true\n but was: false\nat RegionArchiveMarkingPage.checkAppearance(RegionArchiveMarkingPage.java:64)\n-- failure 4 --\n[filtered / ram-target-_1795533081374_T1 / бейдж Архів] \nexpected: 1\n but was: 0\nat RegionArchiveMarkingPage.checkAppearance(RegionArchiveMarkingPage.java:65)\n-- failure 5 --\n[reset / ram-target-_1795533081374_T1 / перекреслення] \nexpected: true\n but was: false\nat RegionArchiveMarkingPage.checkAppearance(RegionArchiveMarkingPage.java:64)\n-- failure 6 --\n[reset / ram-target-_1795533081374_T1 / бейдж Архів] \nexpected: 1\n but was: 0\nat RegionArchiveMarkingPage.checkAppearance(RegionArchiveMarkingPage.java:65)\n-- failure 7 --\n[reload / ram-target-_1795533081374_T1 / перекреслення] \nexpected: true\n but was: false\nat RegionArchiveMarkingPage.checkAppearance(RegionArchiveMarkingPage.java:64)\n-- failure 8 --\n[reload / ram-target-_1795533081374_T1 / бейдж Архів] \nexpected: 1\n but was: 0\nat RegionArchiveMarkingPage.checkAppearance(RegionArchiveMarkingPage.java:65)\n            "
    },
    {
      "testId": "TC-RAM-UI-004",
      "method": "restorationKeepsMembershipAndActiveAppearance",
      "status": "PASS",
      "parameters": [
        "\n                locations\n              "
      ],
      "error": null
    },
    {
      "testId": "TC-RAM-UI-004",
      "method": "restorationKeepsMembershipAndActiveAppearance",
      "status": "PASS",
      "parameters": [
        "\n                members\n              "
      ],
      "error": null
    },
    {
      "testId": "TC-RAM-UI-004",
      "method": "restorationKeepsMembershipAndActiveAppearance",
      "status": "PASS",
      "parameters": [
        "\n                resources\n              "
      ],
      "error": null
    },
    {
      "testId": "TC-RAM-UI-005",
      "method": "archivedRowsRemainRemovable",
      "status": "PASS",
      "parameters": [
        "\n                locations\n              "
      ],
      "error": null
    },
    {
      "testId": "TC-RAM-UI-005",
      "method": "archivedRowsRemainRemovable",
      "status": "PASS",
      "parameters": [
        "\n                members\n              "
      ],
      "error": null
    },
    {
      "testId": "TC-RAM-UI-005",
      "method": "archivedRowsRemainRemovable",
      "status": "PASS",
      "parameters": [
        "\n                resources\n              "
      ],
      "error": null
    }
  ],
  "configurationFailures": []
}
```
