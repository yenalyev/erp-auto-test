# Дані TCM

~~~json
{
  "summary": {
    "ignored": "0",
    "total": "8",
    "passed": "7",
    "failed": "1",
    "skipped": "0"
  },
  "methods": {
    "longLoginAndNameWrap": {
      "testId": "TC-UI-USR-TABLE-001",
      "status": "FAIL",
      "durationMs": 28555,
      "reason": "Логін та ім’я переносяться на 2048 і 1280 px, посилання працює. POST і PUT прийняли непорожній rank, однак GET повернув rank=null, а таблиця показала ім’я без звання."
    },
    "sortsFilteredUsersByAllFiveColumns": {
      "testId": "TC-UI-USR-TABLE-002",
      "status": "PASS",
      "durationMs": 32057,
      "reason": null
    },
    "adaptsUsersTableAcrossViewports": {
      "testId": "TC-UI-USR-TABLE-003",
      "status": "PASS",
      "durationMs": 11491,
      "reason": null
    },
    "usersListLanding": {
      "testId": "TC-UI-USR-001",
      "status": "PASS",
      "durationMs": 6206,
      "reason": null
    },
    "searchFilterByUsername": {
      "testId": "TC-UI-USR-002",
      "status": "PASS",
      "durationMs": 7292,
      "reason": null
    },
    "viewUserDetail": {
      "testId": "TC-UI-USR-005",
      "status": "PASS",
      "durationMs": 8038,
      "reason": null
    },
    "editUserFirstName": {
      "testId": "TC-UI-USR-006",
      "status": "PASS",
      "durationMs": 11025,
      "reason": null
    },
    "sidebarNavigationToUsers": {
      "testId": "TC-UI-USR-008",
      "status": "PASS",
      "durationMs": 8032,
      "reason": null
    }
  },
  "configurationFailures": [],
  "cleanup": {
    "PASS": 8,
    "FAIL": 0,
    "SKIP": 0
  },
  "screenshots": {
    "TC-UI-USR-TABLE-002": 12,
    "TC-UI-USR-TABLE-003": 6,
    "TC-UI-USR-TABLE-001": 3
  }
}
~~~
