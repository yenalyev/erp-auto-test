# region-archive-marking-dev-20261125-r1-results

```json
{
  "payload": {
    "remoteRunId": "region-archive-marking-dev-20261125-r1",
    "environment": "dev",
    "suite": "region-archive-marking",
    "runName": "Архівні записи регіонів — dev — region-archive-marking-dev-20261125-r1",
    "results": [
      {
        "testCaseId": "TC-RAM-UI-001",
        "status": "PASS",
        "durationMs": 44364,
        "executedAt": "2026-11-25T16:33:34",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-RAM-UI-002",
        "status": "PASS",
        "durationMs": 27085,
        "executedAt": "2026-11-25T16:34:29",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-RAM-UI-003",
        "status": "FAIL",
        "durationMs": 26249,
        "executedAt": "2026-11-25T16:35:02",
        "errorMessage": "\n              \nMultiple Failures (12 failures)\n-- failure 1 --\n[initial / ram-target-_1795617306077_T1 / перекреслення] \nexpected: true\n but was: false\nat RegionArchiveMarkingPage.checkAppearance(RegionArchiveMarkingPage.java:64)\n-- failure 2 --\n[initial / ram-target-_1795617306077_T1 / бейдж Архів] \nexpected: 1\n but was: 0\nat RegionArchiveMarkingPage.checkAppearance(RegionArchiveMarkingPage.java:65)\n-- failure 3 --\n[initial / ram-target-_1795617306077_T1 / бейдж Неактивна] \nexpected: 0\n but was: 1\nat RegionArchiveMarkingPage.checkAppearance(RegionArchiveMarkingPage.java:67)\n-- failure 4 --\n[filtered / ram-target-_1795617306077_T1 / перекреслення] \nexpected: true\n but was: false\nat RegionArchiveMarkingPage.checkAppearance(RegionArchiveMarkingPage.java:64)\n-- failure 5 --\n[filtered / ram-target-_1795617306077_T1 / бейдж Архів] \nexpected: 1\n but was: 0\nat RegionArchiveMarkingPage.checkAppearance(RegionArchiveMarkingPage.java:65)\n-- failure 6 --\n[filtered / ram-target-_1795617306077_T1 / бейдж Неактивна] \nexpected: 0\n but was: 1\nat RegionArchiveMarkingPage.checkAppearance(RegionArchiveMarkingPage.java:67)\n-- failure 7 --\n[reset / ram-target-_1795617306077_T1 / перекреслення] \nexpected: true\n but was: false\nat RegionArchiveMarkingPage.checkAppearance(RegionArchiveMarkingPage.java:64)\n-- failure 8 --\n[reset / ram-target-_1795617306077_T1 / бейдж Архів] \nexpected: 1\n but was: 0\nat RegionArchiveMarkingPage.checkAppearance(RegionArchiveMarkingPage.java:65)\n-- failure 9 --\n[reset / ram-target-_1795617306077_T1 / бейдж Неактивна] \nexpected: 0\n but was: 1\nat RegionArchiveMarkingPage.checkAppearance(RegionArchiveMarkingPage.java:67)\n-- failure 10 --\n[reload / ram-target-_1795617306077_T1 / перекреслення] \nexpected: true\n but was: false\nat RegionArchiveMarkingPage.checkAppearance(RegionArchiveMarkingPage.java:64)\n-- failure 11 --\n[reload / ram-target-_1795617306077_T1 / бейдж Архів] \nexpected: 1\n but was: 0\nat RegionArchiveMarkingPage.checkAppearance(RegionArchiveMarkingPage.java:65)\n-- failure 12 --\n[reload / ram-target-_1795617306077_T1 / бейдж Неактивна] \nexpected: 0\n but was: 1\nat RegionArchiveMarkingPage.checkAppearance(RegionArchiveMarkingPage.java:67)\n            "
      },
      {
        "testCaseId": "TC-RAM-UI-004",
        "status": "PASS",
        "durationMs": 54570,
        "executedAt": "2026-11-25T16:36:36",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-RAM-UI-005",
        "status": "PASS",
        "durationMs": 44398,
        "executedAt": "2026-11-25T16:35:35",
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
      "error": "\n              \nMultiple Failures (12 failures)\n-- failure 1 --\n[initial / ram-target-_1795617306077_T1 / перекреслення] \nexpected: true\n but was: false\nat RegionArchiveMarkingPage.checkAppearance(RegionArchiveMarkingPage.java:64)\n-- failure 2 --\n[initial / ram-target-_1795617306077_T1 / бейдж Архів] \nexpected: 1\n but was: 0\nat RegionArchiveMarkingPage.checkAppearance(RegionArchiveMarkingPage.java:65)\n-- failure 3 --\n[initial / ram-target-_1795617306077_T1 / бейдж Неактивна] \nexpected: 0\n but was: 1\nat RegionArchiveMarkingPage.checkAppearance(RegionArchiveMarkingPage.java:67)\n-- failure 4 --\n[filtered / ram-target-_1795617306077_T1 / перекреслення] \nexpected: true\n but was: false\nat RegionArchiveMarkingPage.checkAppearance(RegionArchiveMarkingPage.java:64)\n-- failure 5 --\n[filtered / ram-target-_1795617306077_T1 / бейдж Архів] \nexpected: 1\n but was: 0\nat RegionArchiveMarkingPage.checkAppearance(RegionArchiveMarkingPage.java:65)\n-- failure 6 --\n[filtered / ram-target-_1795617306077_T1 / бейдж Неактивна] \nexpected: 0\n but was: 1\nat RegionArchiveMarkingPage.checkAppearance(RegionArchiveMarkingPage.java:67)\n-- failure 7 --\n[reset / ram-target-_1795617306077_T1 / перекреслення] \nexpected: true\n but was: false\nat RegionArchiveMarkingPage.checkAppearance(RegionArchiveMarkingPage.java:64)\n-- failure 8 --\n[reset / ram-target-_1795617306077_T1 / бейдж Архів] \nexpected: 1\n but was: 0\nat RegionArchiveMarkingPage.checkAppearance(RegionArchiveMarkingPage.java:65)\n-- failure 9 --\n[reset / ram-target-_1795617306077_T1 / бейдж Неактивна] \nexpected: 0\n but was: 1\nat RegionArchiveMarkingPage.checkAppearance(RegionArchiveMarkingPage.java:67)\n-- failure 10 --\n[reload / ram-target-_1795617306077_T1 / перекреслення] \nexpected: true\n but was: false\nat RegionArchiveMarkingPage.checkAppearance(RegionArchiveMarkingPage.java:64)\n-- failure 11 --\n[reload / ram-target-_1795617306077_T1 / бейдж Архів] \nexpected: 1\n but was: 0\nat RegionArchiveMarkingPage.checkAppearance(RegionArchiveMarkingPage.java:65)\n-- failure 12 --\n[reload / ram-target-_1795617306077_T1 / бейдж Неактивна] \nexpected: 0\n but was: 1\nat RegionArchiveMarkingPage.checkAppearance(RegionArchiveMarkingPage.java:67)\n            "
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
