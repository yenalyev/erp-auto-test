# stage-battalion-internal-requests-dev-20261125-api-final

```json
{
  "payload": {
    "remoteRunId": "battalion-internal-requests-dev-20261125-api-final",
    "runName": "battalion-internal-requests-dev-20261125-api-final",
    "environment": "dev",
    "suite": "battalion-internal-requests",
    "featureId": 199,
    "results": [
      {
        "testCaseId": "TC-BIR-API-001",
        "status": "PASS",
        "durationMs": 20104,
        "executedAt": "2026-11-25T09:36:21",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-BIR-API-002",
        "status": "PASS",
        "durationMs": 4375,
        "executedAt": "2026-11-25T09:38:19",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-BIR-API-003",
        "status": "PASS",
        "durationMs": 17213,
        "executedAt": "2026-11-25T09:38:02",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-BIR-API-004",
        "status": "PASS",
        "durationMs": 6122,
        "executedAt": "2026-11-25T09:35:24",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-BIR-API-005",
        "status": "FAIL",
        "durationMs": 32464,
        "executedAt": "2026-11-25T09:37:07",
        "errorMessage": "\n              \nMultiple Failures (4 failures)\n-- failure 1 --\n[Reject amount 11.0: [{\"id\":28,\"state\":\"NEW\",\"requesterStorage\":{\"id\":7769,\"name\":\"bir-5ab0ef5d-requester-loc_1795592061723_T3\"},\"supplierStorage\":{\"id\":7770,\"name\":\"bir-5ab0ef5d-supplier-loc_1795592062219_T3\"},\"declineReason\":null,\"relocationId\":null,\"relocationState\":null,\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-1cec7e30fe98\",\"createdAt\":\"2026-11-25T07:37:32.189032534Z\",\"updatedAt\":\"2026-11-25T07:37:32.189032534Z\",\"lines\":[{\"id\":29,\"resource\":{\"id\":7473,\"name\":\"bir-5ab0ef5d-resource_1795592067374_T3\"},\"unit\":\"шт\",\"requestedAmount\":11.0,\"sentAmount\":null}],\"comments\":[{\"id\":58,\"authorName\":\"Autotest PDF\",\"text\":\"bir-5ab0ef5d-initial-comment\",\"createdAt\":\"2026-11-25T07:37:32.191349888Z\",\"unread\":false}],\"commentsCount\":1,\"unreadCommentsCount\":0}]] \nexpected: 400\n but was: 200\nat BattalionInternalRequestApiTest.invalidAndStaleAmountsAreAtomic(BattalionInternalRequestApiTest.java:128)\n-- failure 2 --\n[No partial save for 11.0] \nexpected: [21L, 22L, 23L, 24L, 25L, 26L, 27L]\n but was: [21L, 22L, 23L, 24L, 25L, 26L, 27L, 28L]\nat BattalionInternalRequestApiTest.invalidAndStaleAmountsAreAtomic(BattalionInternalRequestApiTest.java:129)\n-- failure 3 --\n[Revalidate stale stock: [{\"id\":29,\"state\":\"NEW\",\"requesterStorage\":{\"id\":7769,\"name\":\"bir-5ab0ef5d-requester-loc_1795592061723_T3\"},\"supplierStorage\":{\"id\":7770,\"name\":\"bir-5ab0ef5d-supplier-loc_1795592062219_T3\"},\"declineReason\":null,\"relocationId\":null,\"relocationState\":null,\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-1cec7e30fe98\",\"createdAt\":\"2026-11-25T07:37:38.060467023Z\",\"updatedAt\":\"2026-11-25T07:37:38.060467023Z\",\"lines\":[{\"id\":30,\"resource\":{\"id\":7473,\"name\":\"bir-5ab0ef5d-resource_1795592067374_T3\"},\"unit\":\"шт\",\"requestedAmount\":7.0,\"sentAmount\":null}],\"comments\":[{\"id\":59,\"authorName\":\"Autotest PDF\",\"text\":\"bir-5ab0ef5d-initial-comment\",\"createdAt\":\"2026-11-25T07:37:38.062376598Z\",\"unread\":false}],\"commentsCount\":1,\"unreadCommentsCount\":0}]] \nexpected: 400\n but was: 200\nat BattalionInternalRequestApiTest.invalidAndStaleAmountsAreAtomic(BattalionInternalRequestApiTest.java:136)\n-- failure 4 --\nexpected: [21L, 22L, 23L, 24L, 25L, 26L, 27L]\n but was: [21L, 22L, 23L, 24L, 25L, 26L, 27L, 28L, 29L]\nat BattalionInternalRequestApiTest.invalidAndStaleAmountsAreAtomic(BattalionInternalRequestApiTest.java:137)\n            "
      },
      {
        "testCaseId": "TC-BIR-API-006",
        "status": "PASS",
        "durationMs": 23378,
        "executedAt": "2026-11-25T09:36:42",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-BIR-API-007",
        "status": "PASS",
        "durationMs": 19285,
        "executedAt": "2026-11-25T09:37:42",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-BIR-API-008",
        "status": "PASS",
        "durationMs": 19528,
        "executedAt": "2026-11-25T09:35:35",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-BIR-API-009",
        "status": "PASS",
        "durationMs": 19700,
        "executedAt": "2026-11-25T09:35:57",
        "errorMessage": null
      }
    ]
  },
  "verified": {
    "endpoint": "http://localhost:18100",
    "run": {
      "id": 460,
      "name": "AUTO battalion-internal-requests-dev-20261125-api-final",
      "status": "COMPLETED",
      "environment": "dev",
      "version": null,
      "assignee": "autotest",
      "testPlanId": 105,
      "testPlanName": "AUTO TP REQ-BAT-INTERNAL-REQUESTS",
      "startedAt": "2026-11-25T07:40:04.004557",
      "completedAt": "2026-11-25T07:40:04.734143",
      "createdAt": "2026-11-25T07:40:04.004942",
      "items": [
        {
          "id": 22454,
          "testId": "TC-BIR-API-001",
          "title": "scoped create/read, відмова без create та на чужому складі.",
          "status": "PASS",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-BIR-API-001",
          "executedAt": "2026-11-25T09:36:21"
        },
        {
          "id": 22455,
          "testId": "TC-BIR-API-002",
          "title": "список, джерела, зворотний вибір батальйону, заборона міжбатальйонного batch.",
          "status": "PASS",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-BIR-API-002",
          "executedAt": "2026-11-25T09:38:19"
        },
        {
          "id": 22456,
          "testId": "TC-BIR-API-003",
          "title": "власні 3, постачальник 10, сторонні 99; прямий inventory постачальника заборонений.",
          "status": "PASS",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-BIR-API-003",
          "executedAt": "2026-11-25T09:38:02"
        },
        {
          "id": 22457,
          "testId": "TC-BIR-API-004",
          "title": "реальний batch, note як коментар, наступний коментар, обидва списки й ізоляція стороннього користувача.",
          "status": "PASS",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-BIR-API-004",
          "executedAt": "2026-11-25T09:35:24"
        },
        {
          "id": 22458,
          "testId": "TC-BIR-API-005",
          "title": "-1/0/11 та snapshot 7 після зменшення 10→2; жодного нового запиту.",
          "status": "FAIL",
          "actualResult": "\n              \nMultiple Failures (4 failures)\n-- failure 1 --\n[Reject amount 11.0: [{\"id\":28,\"state\":\"NEW\",\"requesterStorage\":{\"id\":7769,\"name\":\"bir-5ab0ef5d-requester-loc_1795592061723_T3\"},\"supplierStorage\":{\"id\":7770,\"name\":\"bir-5ab0ef5d-supplier-loc_1795592062219_T3\"},\"declineReason\":null,\"relocationId\":null,\"relocationState\":null,\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-1cec7e30fe98\",\"createdAt\":\"2026-11-25T07:37:32.189032534Z\",\"updatedAt\":\"2026-11-25T07:37:32.189032534Z\",\"lines\":[{\"id\":29,\"resource\":{\"id\":7473,\"name\":\"bir-5ab0ef5d-resource_1795592067374_T3\"},\"unit\":\"шт\",\"requestedAmount\":11.0,\"sentAmount\":null}],\"comments\":[{\"id\":58,\"authorName\":\"Autotest PDF\",\"text\":\"bir-5ab0ef5d-initial-comment\",\"createdAt\":\"2026-11-25T07:37:32.191349888Z\",\"unread\":false}],\"commentsCount\":1,\"unreadCommentsCount\":0}]] \nexpected: 400\n but was: 200\nat BattalionInternalRequestApiTest.invalidAndStaleAmountsAreAtomic(BattalionInternalRequestApiTest.java:128)\n-- failure 2 --\n[No partial save for 11.0] \nexpected: [21L, 22L, 23L, 24L, 25L, 26L, 27L]\n but was: [21L, 22L, 23L, 24L, 25L, 26L, 27L, 28L]\nat BattalionInternalRequestApiTest.invalidAndStaleAmountsAreAtomic(BattalionInternalRequestApiTest.java:129)\n-- failure 3 --\n[Revalidate stale stock: [{\"id\":29,\"state\":\"NEW\",\"requesterStorage\":{\"id\":7769,\"name\":\"bir-5ab0ef5d-requester-loc_1795592061723_T3\"},\"supplierStorage\":{\"id\":7770,\"name\":\"bir-5ab0ef5d-supplier-loc_1795592062219_T3\"},\"declineReason\":null,\"relocationId\":null,\"relocationState\":null,\"rejectedByRecipient\":false,\"needsFollowUp\":false,\"followUpOfId\":null,\"createdBy\":\"autotest-permission-1cec7e30fe98\",\"createdAt\":\"2026-11-25T07:37:38.060467023Z\",\"updatedAt\":\"2026-11-25T07:37:38.060467023Z\",\"lines\":[{\"id\":30,\"resource\":{\"id\":7473,\"name\":\"bir-5ab0ef5d-resource_1795592067374_T3\"},\"unit\":\"шт\",\"requestedAmount\":7.0,\"sentAmount\":null}],\"comments\":[{\"id\":59,\"authorName\":\"Autotest PDF\",\"text\":\"bir-5ab0ef5d-initial-comment\",\"createdAt\":\"2026-11-25T07:37:38.062376598Z\",\"unread\":false}],\"commentsCount\":1,\"unreadCommentsCount\":0}]] \nexpected: 400\n but was: 200\nat BattalionInternalRequestApiTest.invalidAndStaleAmountsAreAtomic(BattalionInternalRequestApiTest.java:136)\n-- failure 4 --\nexpected: [21L, 22L, 23L, 24L, 25L, 26L, 27L]\n but was: [21L, 22L, 23L, 24L, 25L, 26L, 27L, 28L, 29L]\nat BattalionInternalRequestApiTest.invalidAndStaleAmountsAreAtomic(BattalionInternalRequestApiTest.java:137)\n            ",
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-BIR-API-005",
          "executedAt": "2026-11-25T09:37:07"
        },
        {
          "id": 22459,
          "testId": "TC-BIR-API-006",
          "title": "порожня причина, чужий/неповноважний actor, валідне відхилення і GET.",
          "status": "PASS",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-BIR-API-006",
          "executedAt": "2026-11-25T09:36:42"
        },
        {
          "id": 22460,
          "testId": "TC-BIR-API-007",
          "title": "відправлення з locationRequestId, підтвердження отримання, точні дельти та контроль.",
          "status": "PASS",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-BIR-API-007",
          "executedAt": "2026-11-25T09:37:42"
        },
        {
          "id": 22461,
          "testId": "TC-BIR-API-008",
          "title": "barrier, перекриття, GET обох запитів, Δstock=0.",
          "status": "PASS",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-BIR-API-008",
          "executedAt": "2026-11-25T09:35:35"
        },
        {
          "id": 22462,
          "testId": "TC-BIR-API-009",
          "title": "два запити по 7 зі спільних 10, barrier, рівно одне успішне відправлення і залишок 3.",
          "status": "PASS",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-BIR-API-009",
          "executedAt": "2026-11-25T09:35:57"
        }
      ]
    },
    "importResponse": {
      "runId": 460,
      "matched": 9,
      "created": 9,
      "updated": 0,
      "skippedManual": 0,
      "skippedOutOfScope": 0,
      "unmatched": [],
      "outOfScope": []
    },
    "caseStatuses": [
      {
        "testId": "TC-BIR-API-001",
        "executionStatus": "PASS"
      },
      {
        "testId": "TC-BIR-API-002",
        "executionStatus": "PASS"
      },
      {
        "testId": "TC-BIR-API-003",
        "executionStatus": "PASS"
      },
      {
        "testId": "TC-BIR-API-004",
        "executionStatus": "PASS"
      },
      {
        "testId": "TC-BIR-API-005",
        "executionStatus": "FAIL"
      },
      {
        "testId": "TC-BIR-API-006",
        "executionStatus": "PASS"
      },
      {
        "testId": "TC-BIR-API-007",
        "executionStatus": "PASS"
      },
      {
        "testId": "TC-BIR-API-008",
        "executionStatus": "PASS"
      },
      {
        "testId": "TC-BIR-API-009",
        "executionStatus": "PASS"
      }
    ]
  },
  "configurationFailures": []
}
```
