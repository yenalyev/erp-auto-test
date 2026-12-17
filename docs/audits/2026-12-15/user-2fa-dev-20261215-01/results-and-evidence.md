# Фактичні результати й докази

## feature: user-2fa-dev-20261215-01

TestNG: {'PASS': 8}.

Configuration failures/SKIP: [].

[TestNG XML](feature/testng-results.xml)

- [[TC-USR-2FA-002] readOnlyAndAnonymousResetAreDenied](feature/evidence/48167701-1602-4f9b-83db-5c15501b0563-result.json): **passed**.
- [[TC-UI-USR-2FA-004] readOnlyUserCannotSeeResetButton](feature/evidence/53860221-5088-46c7-af87-70ee4b494dbe-result.json): **passed**.
- [[TC-USR-2FA-004] concurrentResetsKeepMandatoryEnrollment](feature/evidence/626b6fa4-754f-4a9b-b01d-3349cb7038e7-result.json): **passed**.

[HTTP intervals](feature/evidence/517fc8d0-6dc8-4c29-a543-42b1992f793e-attachment.txt.md)

# Allure evidence

```text
Attempt[startedAt=2026-12-15T14:08:19.385861Z, completedAt=2026-12-15T14:08:19.963157400Z, start=311879387929200, end=311879965040900, status=200]
Attempt[startedAt=2026-12-15T14:08:19.385861Z, completedAt=2026-12-15T14:08:19.939851900Z, start=311879387926300, end=311879941434700, status=200]
```


- [[TC-USR-2FA-003] unknownUserReturnsControlledError](feature/evidence/705e1b49-d0d8-4dc8-836a-0a877bc69a09-result.json): **passed**.
- [[TC-USR-2FA-001] repeatedResetWithoutOtpPreservesProfilesAndCredentials](feature/evidence/7bf46d02-b7ab-4b22-a3dd-22ec3b63fb22-result.json): **passed**.
- [[TC-UI-USR-2FA-001] profileShowsRequested2faButtonLabel](feature/evidence/8a8a3fbd-9df9-4b8b-879e-f3b47e1bd217-result.json): **passed**.

![Кнопка у профілі](feature/evidence/b00c99a9-f60e-4704-a000-0b5f0928d7a3-attachment.png)

- [[TC-UI-USR-2FA-002] resetRequiresNewAuthenticatorAndPreservesAccess](feature/evidence/b1ad9903-bb93-45f2-80d4-f16146265dc7-result.json): **passed**.
- [[TC-UI-USR-2FA-003] cancellationKeepsExistingAuthenticator](feature/evidence/b8cb8888-a20e-463d-b921-cd43326f17e1-result.json): **passed**.

Cleanup/configuration:

- `cleanupMfaUsers`: PASS, 2026-12-15T16:10:02 EET.
- `cleanupMfaUsers`: PASS, 2026-12-15T16:10:11 EET.
- `cleanupMfaUsers`: PASS, 2026-12-15T16:10:30 EET.
- `cleanupMfaUsers`: PASS, 2026-12-15T16:11:07 EET.
- `cleanupMfaUsers`: PASS, 2026-12-15T16:08:23 EET.
- `cleanupMfaUsers`: PASS, 2026-12-15T16:09:00 EET.
- `cleanupMfaUsers`: PASS, 2026-12-15T16:09:16 EET.
- `cleanupMfaUsers`: PASS, 2026-12-15T16:09:27 EET.
- `globalTeardown`: PASS, 2026-12-15T16:11:11 EET.

```text
16:07:45.332 [main] INFO  com.erp.tests.BaseTest - 🌐 Backend URL (API + login): https://dev.cukerochka.sbs/server
16:07:45.333 [main] INFO  com.erp.tests.BaseTest - 🖥️  Frontend URL (UI): https://dev.cukerochka.sbs
16:11:11.551 [main] INFO  com.erp.tests.BaseTest - ✅ Test suite cleanup completed
[INFO] Tests run: 8, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 211.1 s -- in TestSuite
[INFO] Tests run: 8, Failures: 0, Errors: 0, Skipped: 0
[INFO] BUILD SUCCESS
[INFO] Total time:  05:09 min
[INFO] Finished at: 2026-12-15T16:11:11+02:00
```

## regression: user-2fa-users-regression-20261215-01

TestNG: {'PASS': 3}.

Configuration failures/SKIP: [].

[TestNG XML](regression/testng-results.xml)

- [[TC-UI-USR-001] usersListLanding](regression/evidence/110a731c-0c81-4cca-a7b8-4ec43303f25d-result.json): **passed**.
- [[TC-UI-USR-005] viewUserDetail](regression/evidence/9b00db7e-443f-4d37-93f0-b0b6a3474923-result.json): **passed**.
- [[TC-UI-USR-006] editUserFirstName](regression/evidence/d13499f0-fc95-4ef6-a9d8-684c6068f2b8-result.json): **passed**.

Cleanup/configuration:

- `cleanupUsers`: PASS, 2026-12-15T16:09:03 EET.
- `cleanupUsers`: PASS, 2026-12-15T16:09:14 EET.
- `cleanupUsers`: PASS, 2026-12-15T16:09:23 EET.
- `globalTeardown`: PASS, 2026-12-15T16:09:25 EET.

```text
16:08:35.581 [main] INFO  com.erp.tests.BaseTest - 🌐 Backend URL (API + login): https://dev.cukerochka.sbs/server
16:08:35.583 [main] INFO  com.erp.tests.BaseTest - 🖥️  Frontend URL (UI): https://dev.cukerochka.sbs
16:09:25.718 [main] INFO  com.erp.tests.BaseTest - ✅ Test suite cleanup completed
[INFO] Tests run: 3, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 54.98 s -- in com.erp.tests.ui.UsersAdminUiTest
[INFO] Tests run: 3, Failures: 0, Errors: 0, Skipped: 0
[INFO] BUILD SUCCESS
[INFO] Total time:  01:05 min
[INFO] Finished at: 2026-12-15T16:09:26+02:00
```

## framework: user-2fa-framework-20261215-01

TestNG: {'PASS': 192}.

Configuration failures/SKIP: [].

[TestNG XML](framework/testng-results.xml)

RegressionSuiteCompletenessTest: [('allRunnableErpTestsAreRegisteredInRegressionSuite', 'PASS')]

```text
[INFO] Tests run: 192, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 67.38 s -- in TestSuite
[INFO] Tests run: 192, Failures: 0, Errors: 0, Skipped: 0
[INFO] BUILD SUCCESS
[INFO] Total time:  03:02 min
[INFO] Finished at: 2026-12-15T16:08:30+02:00
```
