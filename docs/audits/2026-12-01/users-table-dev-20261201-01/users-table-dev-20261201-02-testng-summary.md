# Дані TCM

~~~json
{
  "summary": {
    "ignored": "0",
    "total": "17",
    "passed": "12",
    "failed": "5",
    "skipped": "0"
  },
  "methods": {
    "concurrentResetsLeaveOneUsableCredential": {
      "testId": "TC-USR-RESET-006",
      "status": "FAIL",
      "durationMs": 21665,
      "reason": "Один із двох одночасних запитів скидання пароля повернув HTTP 500. Тест очікує 200 або контрольований 409."
    },
    "generatedAlphabetAndIsolation": {
      "testId": "TC-USR-RESET-001",
      "status": "PASS",
      "durationMs": 36227,
      "reason": null
    },
    "mandatoryChangeAndSingleUse": {
      "testId": "TC-USR-RESET-002",
      "status": "PASS",
      "durationMs": 16256,
      "reason": null
    },
    "readOnlyAndAnonymousCannotReset": {
      "testId": "TC-USR-RESET-004",
      "status": "PASS",
      "durationMs": 19500,
      "reason": null
    },
    "secondResetInvalidatesFirstTemporaryPassword": {
      "testId": "TC-USR-RESET-003",
      "status": "PASS",
      "durationMs": 9293,
      "reason": null
    },
    "unknownUserDoesNotChangeExistingUser": {
      "testId": "TC-USR-RESET-005",
      "status": "PASS",
      "durationMs": 8954,
      "reason": null
    },
    "cancelDoesNotSendResetOrChangePassword": {
      "testId": "TC-UI-USR-RESET-002",
      "status": "PASS",
      "durationMs": 13780,
      "reason": null
    },
    "readOnlyUserHasNoResetButton": {
      "testId": "TC-UI-USR-RESET-003",
      "status": "PASS",
      "durationMs": 14783,
      "reason": null
    },
    "resetFromUserFormAndCompleteFirstLogin": {
      "testId": "TC-UI-USR-RESET-001",
      "status": "PASS",
      "durationMs": 18478,
      "reason": null
    },
    "longLoginAndNameWrap": {
      "testId": "TC-UI-USR-TABLE-001",
      "status": "FAIL",
      "durationMs": 13237,
      "reason": {
        "status": "BLOCKED",
        "reason": "API повернув rank=null після створення профілю з непорожнім rank, тому перевірка повного значення не відбулася."
      }
    },
    "sortsFilteredUsersByAllFiveColumns": {
      "testId": "TC-UI-USR-TABLE-002",
      "status": "FAIL",
      "durationMs": 50807,
      "reason": {
        "status": "BLOCKED",
        "reason": "Playwright-селектор за роллю columnheader не знайшов заголовки; кліки не виконувалися."
      }
    },
    "adaptsUsersTableAcrossViewports": {
      "testId": "TC-UI-USR-TABLE-003",
      "status": "FAIL",
      "durationMs": 14246,
      "reason": {
        "status": "BLOCKED",
        "reason": "Playwright-селектор за роллю columnheader не знайшов заголовки; заміри адаптивності не виконувалися."
      }
    },
    "usersListLanding": {
      "testId": "TC-UI-USR-001",
      "status": "FAIL",
      "durationMs": 5355,
      "reason": {
        "status": "BLOCKED",
        "reason": "Селектор заголовків не врахував нове об’єднання колонок у вузькому режимі."
      }
    },
    "searchFilterByUsername": {
      "testId": "TC-UI-USR-002",
      "status": "PASS",
      "durationMs": 7353,
      "reason": null
    },
    "viewUserDetail": {
      "testId": "TC-UI-USR-005",
      "status": "PASS",
      "durationMs": 8603,
      "reason": null
    },
    "editUserFirstName": {
      "testId": "TC-UI-USR-006",
      "status": "PASS",
      "durationMs": 9800,
      "reason": null
    },
    "sidebarNavigationToUsers": {
      "testId": "TC-UI-USR-008",
      "status": "PASS",
      "durationMs": 7672,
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
    "TC-UI-USR-TABLE-003": 2,
    "TC-UI-USR-TABLE-001": 1,
    "TC-UI-USR-TABLE-002": 2
  }
}
~~~
