# region-archive-marking-dev-accepted-location-rule-stage-run-verified

```json
{
  "endpoint": "http://localhost:18100",
  "run": {
    "id": 457,
    "name": "AUTO Архівні записи регіонів — dev — region-archive-marking-dev-accepted-location-rule",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 104,
    "testPlanName": "AUTO TP REQ-REGION-ARCHIVE-MARKING",
    "startedAt": "2026-11-24T15:13:51.058196",
    "completedAt": "2026-11-24T15:13:51.243125",
    "createdAt": "2026-11-24T15:13:51.058372",
    "items": [
      {
        "id": 22422,
        "testId": "TC-RAM-UI-001",
        "title": "власний FULL_ACCESS регіон, архівна та активна локації",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-RAM-UI-001",
        "executedAt": "2026-11-24T17:10:29"
      },
      {
        "id": 22423,
        "testId": "TC-RAM-UI-002",
        "title": "вкладка учасників відкривається кліком",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-RAM-UI-002",
        "executedAt": "2026-11-24T17:11:04"
      },
      {
        "id": 22424,
        "testId": "TC-RAM-UI-003",
        "title": "власний RESOURCES регіон, архівний і активний ресурси",
        "status": "FAIL",
        "actualResult": "\n              \nMultiple Failures (8 failures)\n-- failure 1 --\n[initial / ram-target-_1795533081374_T1 / перекреслення] \nexpected: true\n but was: false\nat RegionArchiveMarkingPage.checkAppearance(RegionArchiveMarkingPage.java:64)\n-- failure 2 --\n[initial / ram-target-_1795533081374_T1 / бейдж Архів] \nexpected: 1\n but was: 0\nat RegionArchiveMarkingPage.checkAppearance(RegionArchiveMarkingPage.java:65)\n-- failure 3 --\n[filtered / ram-target-_1795533081374_T1 / перекреслення] \nexpected: true\n but was: false\nat RegionArchiveMarkingPage.checkAppearance(RegionArchiveMarkingPage.java:64)\n-- failure 4 --\n[filtered / ram-target-_1795533081374_T1 / бейдж Архів] \nexpected: 1\n but was: 0\nat RegionArchiveMarkingPage.checkAppearance(RegionArchiveMarkingPage.java:65)\n-- failure 5 --\n[reset / ram-target-_1795533081374_T1 / перекреслення] \nexpected: true\n but was: false\nat RegionArchiveMarkingPage.checkAppearance(RegionArchiveMarkingPage.java:64)\n-- failure 6 --\n[reset / ram-target-_1795533081374_T1 / бейдж Архів] \nexpected: 1\n but was: 0\nat RegionArchiveMarkingPage.checkAppearance(RegionArchiveMarkingPage.java:65)\n-- failure 7 --\n[reload / ram-target-_1795533081374_T1 / перекреслення] \nexpected: true\n but was: false\nat RegionArchiveMarkingPage.checkAppearance(RegionArchiveMarkingPage.java:64)\n-- failure 8 --\n[reload / ram-target-_1795533081374_T1 / бейдж Архів] \nexpected: 1\n but was: 0\nat RegionArchiveMarkingPage.checkAppearance(RegionArchiveMarkingPage.java:65)\n            ",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-RAM-UI-003",
        "executedAt": "2026-11-24T17:11:19"
      },
      {
        "id": 22425,
        "testId": "TC-RAM-UI-004",
        "title": "три варіанти locations/members/resources",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-RAM-UI-004",
        "executedAt": "2026-11-24T17:12:18"
      },
      {
        "id": 22426,
        "testId": "TC-RAM-UI-005",
        "title": "три варіанти",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-RAM-UI-005",
        "executedAt": "2026-11-24T17:11:36"
      }
    ]
  },
  "importResponse": {
    "runId": 457,
    "matched": 5,
    "created": 5,
    "updated": 0,
    "skippedManual": 0,
    "skippedOutOfScope": 0,
    "unmatched": [],
    "outOfScope": []
  },
  "caseStatuses": [
    {
      "testId": "TC-RAM-UI-001",
      "executionStatus": "PASS"
    },
    {
      "testId": "TC-RAM-UI-002",
      "executionStatus": "PASS"
    },
    {
      "testId": "TC-RAM-UI-003",
      "executionStatus": "FAIL"
    },
    {
      "testId": "TC-RAM-UI-004",
      "executionStatus": "PASS"
    },
    {
      "testId": "TC-RAM-UI-005",
      "executionStatus": "PASS"
    }
  ]
}
```
