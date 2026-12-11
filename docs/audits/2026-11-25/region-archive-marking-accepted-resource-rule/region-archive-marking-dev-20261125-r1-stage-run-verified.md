# region-archive-marking-dev-20261125-r1-stage-run-verified

```json
{
  "endpoint": "http://localhost:18100",
  "run": {
    "id": 476,
    "name": "AUTO Архівні записи регіонів — dev — region-archive-marking-dev-20261125-r1",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 104,
    "testPlanName": "AUTO TP REQ-REGION-ARCHIVE-MARKING",
    "startedAt": "2026-11-25T14:49:08.159193",
    "completedAt": "2026-11-25T14:49:08.931556",
    "createdAt": "2026-11-25T14:49:08.159432",
    "items": [
      {
        "id": 22565,
        "testId": "TC-RAM-UI-001",
        "title": "власний FULL_ACCESS регіон, архівна та активна локації",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-RAM-UI-001",
        "executedAt": "2026-11-25T16:33:34"
      },
      {
        "id": 22566,
        "testId": "TC-RAM-UI-002",
        "title": "вкладка учасників відкривається кліком",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-RAM-UI-002",
        "executedAt": "2026-11-25T16:34:29"
      },
      {
        "id": 22567,
        "testId": "TC-RAM-UI-003",
        "title": "власний RESOURCES регіон і два активні ресурси",
        "status": "FAIL",
        "actualResult": "\n              \nMultiple Failures (12 failures)\n-- failure 1 --\n[initial / ram-target-_1795617306077_T1 / перекреслення] \nexpected: true\n but was: false\nat RegionArchiveMarkingPage.checkAppearance(RegionArchiveMarkingPage.java:64)\n-- failure 2 --\n[initial / ram-target-_1795617306077_T1 / бейдж Архів] \nexpected: 1\n but was: 0\nat RegionArchiveMarkingPage.checkAppearance(RegionArchiveMarkingPage.java:65)\n-- failure 3 --\n[initial / ram-target-_1795617306077_T1 / бейдж Неактивна] \nexpected: 0\n but was: 1\nat RegionArchiveMarkingPage.checkAppearance(RegionArchiveMarkingPage.java:67)\n-- failure 4 --\n[filtered / ram-target-_1795617306077_T1 / перекреслення] \nexpected: true\n but was: false\nat RegionArchiveMarkingPage.checkAppearance(RegionArchiveMarkingPage.java:64)\n-- failure 5 --\n[filtered / ram-target-_1795617306077_T1 / бейдж Архів] \nexpected: 1\n but was: 0\nat RegionArchiveMarkingPage.checkAppearance(RegionArchiveMarkingPage.java:65)\n-- failure 6 --\n[filtered / ram-target-_1795617306077_T1 / бейдж Неактивна] \nexpected: 0\n but was: 1\nat RegionArchiveMarkingPage.checkAppearance(RegionArchiveMarkingPage.java:67)\n-- failure 7 --\n[reset / ram-target-_1795617306077_T1 / перекреслення] \nexpected: true\n but was: false\nat RegionArchiveMarkingPage.checkAppearance(RegionArchiveMarkingPage.java:64)\n-- failure 8 --\n[reset / ram-target-_1795617306077_T1 / бейдж Архів] \nexpected: 1\n but was: 0\nat RegionArchiveMarkingPage.checkAppearance(RegionArchiveMarkingPage.java:65)\n-- failure 9 --\n[reset / ram-target-_1795617306077_T1 / бейдж Неактивна] \nexpected: 0\n but was: 1\nat RegionArchiveMarkingPage.checkAppearance(RegionArchiveMarkingPage.java:67)\n-- failure 10 --\n[reload / ram-target-_1795617306077_T1 / перекреслення] \nexpected: true\n but was: false\nat RegionArchiveMarkingPage.checkAppearance(RegionArchiveMarkingPage.java:64)\n-- failure 11 --\n[reload / ram-target-_1795617306077_T1 / бейдж Архів] \nexpected: 1\n but was: 0\nat RegionArchiveMarkingPage.checkAppearance(RegionArchiveMarkingPage.java:65)\n-- failure 12 --\n[reload / ram-target-_1795617306077_T1 / бейдж Неактивна] \nexpected: 0\n but was: 1\nat RegionArchiveMarkingPage.checkAppearance(RegionArchiveMarkingPage.java:67)\n            ",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-RAM-UI-003",
        "executedAt": "2026-11-25T16:35:02"
      },
      {
        "id": 22568,
        "testId": "TC-RAM-UI-004",
        "title": "три варіанти locations/members/resources",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-RAM-UI-004",
        "executedAt": "2026-11-25T16:36:36"
      },
      {
        "id": 22569,
        "testId": "TC-RAM-UI-005",
        "title": "три варіанти",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-RAM-UI-005",
        "executedAt": "2026-11-25T16:35:35"
      }
    ]
  },
  "importResponse": {
    "runId": 476,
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
