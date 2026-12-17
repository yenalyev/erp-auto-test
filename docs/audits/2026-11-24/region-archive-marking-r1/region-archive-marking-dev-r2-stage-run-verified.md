# region-archive-marking-dev-r2-stage-run-verified

```json
{
  "endpoint": "http://localhost:18100",
  "run": {
    "id": 456,
    "name": "AUTO Архівні записи регіонів — dev — region-archive-marking-dev-r2",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 104,
    "testPlanName": "AUTO TP REQ-REGION-ARCHIVE-MARKING",
    "startedAt": "2026-11-24T15:00:57.317892",
    "completedAt": "2026-11-24T15:00:57.646206",
    "createdAt": "2026-11-24T15:00:57.318087",
    "items": [
      {
        "id": 22417,
        "testId": "TC-RAM-UI-001",
        "title": "власний FULL_ACCESS регіон, архівна та активна локації",
        "status": "FAIL",
        "actualResult": "\n              \nMultiple Failures (8 failures)\n-- failure 1 --\n[initial / ra-mark-target--loc_1795532279981_T1 / перекреслення] \nexpected: true\n but was: false\nat RegionArchiveMarkingPage.checkAppearance(RegionArchiveMarkingPage.java:56)\n-- failure 2 --\n[initial / ra-mark-target--loc_1795532279981_T1 / бейдж Архів] \nexpected: 1\n but was: 0\nat RegionArchiveMarkingPage.checkAppearance(RegionArchiveMarkingPage.java:57)\n-- failure 3 --\n[filtered / ra-mark-target--loc_1795532279981_T1 / перекреслення] \nexpected: true\n but was: false\nat RegionArchiveMarkingPage.checkAppearance(RegionArchiveMarkingPage.java:56)\n-- failure 4 --\n[filtered / ra-mark-target--loc_1795532279981_T1 / бейдж Архів] \nexpected: 1\n but was: 0\nat RegionArchiveMarkingPage.checkAppearance(RegionArchiveMarkingPage.java:57)\n-- failure 5 --\n[reset / ra-mark-target--loc_1795532279981_T1 / перекреслення] \nexpected: true\n but was: false\nat RegionArchiveMarkingPage.checkAppearance(RegionArchiveMarkingPage.java:56)\n-- failure 6 --\n[reset / ra-mark-target--loc_1795532279981_T1 / бейдж Архів] \nexpected: 1\n but was: 0\nat RegionArchiveMarkingPage.checkAppearance(RegionArchiveMarkingPage.java:57)\n-- failure 7 --\n[reload / ra-mark-target--loc_1795532279981_T1 / перекреслення] \nexpected: true\n but was: false\nat RegionArchiveMarkingPage.checkAppearance(RegionArchiveMarkingPage.java:56)\n-- failure 8 --\n[reload / ra-mark-target--loc_1795532279981_T1 / бейдж Архів] \nexpected: 1\n but was: 0\nat RegionArchiveMarkingPage.checkAppearance(RegionArchiveMarkingPage.java:57)\n            ",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-RAM-UI-001",
        "executedAt": "2026-11-24T16:57:51"
      },
      {
        "id": 22418,
        "testId": "TC-RAM-UI-002",
        "title": "той самий контракт на вкладці учасників",
        "status": "FAIL",
        "actualResult": "\n              \nMultiple Failures (8 failures)\n-- failure 1 --\n[initial / ra-mark-target--loc_1795532303146_T1 / перекреслення] \nexpected: true\n but was: false\nat RegionArchiveMarkingPage.checkAppearance(RegionArchiveMarkingPage.java:56)\n-- failure 2 --\n[initial / ra-mark-target--loc_1795532303146_T1 / бейдж Архів] \nexpected: 1\n but was: 0\nat RegionArchiveMarkingPage.checkAppearance(RegionArchiveMarkingPage.java:57)\n-- failure 3 --\n[filtered / ra-mark-target--loc_1795532303146_T1 / перекреслення] \nexpected: true\n but was: false\nat RegionArchiveMarkingPage.checkAppearance(RegionArchiveMarkingPage.java:56)\n-- failure 4 --\n[filtered / ra-mark-target--loc_1795532303146_T1 / бейдж Архів] \nexpected: 1\n but was: 0\nat RegionArchiveMarkingPage.checkAppearance(RegionArchiveMarkingPage.java:57)\n-- failure 5 --\n[reset / ra-mark-target--loc_1795532303146_T1 / перекреслення] \nexpected: true\n but was: false\nat RegionArchiveMarkingPage.checkAppearance(RegionArchiveMarkingPage.java:56)\n-- failure 6 --\n[reset / ra-mark-target--loc_1795532303146_T1 / бейдж Архів] \nexpected: 1\n but was: 0\nat RegionArchiveMarkingPage.checkAppearance(RegionArchiveMarkingPage.java:57)\n-- failure 7 --\n[reload / ra-mark-target--loc_1795532303146_T1 / перекреслення] \nexpected: true\n but was: false\nat RegionArchiveMarkingPage.checkAppearance(RegionArchiveMarkingPage.java:56)\n-- failure 8 --\n[reload / ra-mark-target--loc_1795532303146_T1 / бейдж Архів] \nexpected: 1\n but was: 0\nat RegionArchiveMarkingPage.checkAppearance(RegionArchiveMarkingPage.java:57)\n            ",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-RAM-UI-002",
        "executedAt": "2026-11-24T16:58:22"
      },
      {
        "id": 22419,
        "testId": "TC-RAM-UI-003",
        "title": "власний RESOURCES регіон, архівний і активний ресурси",
        "status": "FAIL",
        "actualResult": "\n              \nMultiple Failures (8 failures)\n-- failure 1 --\n[initial / ram-target-_1795532320836_T1 / перекреслення] \nexpected: true\n but was: false\nat RegionArchiveMarkingPage.checkAppearance(RegionArchiveMarkingPage.java:56)\n-- failure 2 --\n[initial / ram-target-_1795532320836_T1 / бейдж Архів] \nexpected: 1\n but was: 0\nat RegionArchiveMarkingPage.checkAppearance(RegionArchiveMarkingPage.java:57)\n-- failure 3 --\n[filtered / ram-target-_1795532320836_T1 / перекреслення] \nexpected: true\n but was: false\nat RegionArchiveMarkingPage.checkAppearance(RegionArchiveMarkingPage.java:56)\n-- failure 4 --\n[filtered / ram-target-_1795532320836_T1 / бейдж Архів] \nexpected: 1\n but was: 0\nat RegionArchiveMarkingPage.checkAppearance(RegionArchiveMarkingPage.java:57)\n-- failure 5 --\n[reset / ram-target-_1795532320836_T1 / перекреслення] \nexpected: true\n but was: false\nat RegionArchiveMarkingPage.checkAppearance(RegionArchiveMarkingPage.java:56)\n-- failure 6 --\n[reset / ram-target-_1795532320836_T1 / бейдж Архів] \nexpected: 1\n but was: 0\nat RegionArchiveMarkingPage.checkAppearance(RegionArchiveMarkingPage.java:57)\n-- failure 7 --\n[reload / ram-target-_1795532320836_T1 / перекреслення] \nexpected: true\n but was: false\nat RegionArchiveMarkingPage.checkAppearance(RegionArchiveMarkingPage.java:56)\n-- failure 8 --\n[reload / ram-target-_1795532320836_T1 / бейдж Архів] \nexpected: 1\n but was: 0\nat RegionArchiveMarkingPage.checkAppearance(RegionArchiveMarkingPage.java:57)\n            ",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-RAM-UI-003",
        "executedAt": "2026-11-24T16:58:39"
      },
      {
        "id": 22420,
        "testId": "TC-RAM-UI-004",
        "title": "три варіанти locations/members/resources",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-RAM-UI-004",
        "executedAt": "2026-11-24T16:59:36"
      },
      {
        "id": 22421,
        "testId": "TC-RAM-UI-005",
        "title": "три варіанти",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-RAM-UI-005",
        "executedAt": "2026-11-24T16:58:55"
      }
    ]
  },
  "importResponse": {
    "runId": 456,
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
      "executionStatus": "FAIL"
    },
    {
      "testId": "TC-RAM-UI-002",
      "executionStatus": "FAIL"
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
