# stage-order-filters-dev-20261126-r5

```json
{
  "payload": {
    "remoteRunId": "order-filters-dev-20261126-r5",
    "runName": "order-filters-dev-20261126-r5",
    "environment": "dev",
    "suite": "order-filters",
    "results": [
      {
        "testCaseId": "TC-ORD-FLT-API-001",
        "status": "PASS",
        "durationMs": 1753,
        "executedAt": "2026-11-26T10:02:47",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-ORD-032",
        "status": "PASS",
        "durationMs": 964,
        "executedAt": "2026-11-26T10:02:50",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-ORD-FLT-UI-002",
        "status": "PASS",
        "durationMs": 5757,
        "executedAt": "2026-11-26T10:02:51",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-ORD-FLT-UI-003",
        "status": "PASS",
        "durationMs": 6909,
        "executedAt": "2026-11-26T10:02:58",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-ORD-FLT-UI-004",
        "status": "FAIL",
        "durationMs": 3905,
        "executedAt": "2026-11-26T10:03:06",
        "errorMessage": "\n            \n              [Фільтр має бути позначено «Отримувачі»] \nExpecting value to be true but was false\n            \n            \n              org.opentest4j.AssertionFailedError: [Фільтр має бути позначено «Отримувачі»] \nExpecting value to be true but was false\nat com.erp.tests.ui.OrderFiltersTest.customerFilterHasRequestedName(OrderFiltersTest.java:103)\nat java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)\nat java.base/java.lang.reflect.Method.invoke(Method.java:580)\nat org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)\nat org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:686)\nat org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)\nat org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)\nat org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)\nat org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)\nat org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)\nat org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)\nat java.base/java.util.ArrayList.forEach(ArrayList.java:1596)\nat org.testng.TestRunner.privateRun(TestRunner.java:739)\nat org.testng.TestRunner.run(TestRunner.java:614)\nat org.testng.SuiteRunner.runTest(SuiteRunner.java:421)\nat org.testng.SuiteRunner.runSequentially(SuiteRunner.java:413)\nat org.testng.SuiteRunner.privateRun(SuiteRunner.java:373)\nat org.testng.SuiteRunner.run(SuiteRunner.java:312)\nat org.testng.SuiteRunnerWorker.runSuite(SuiteRunnerWorker.java:52)\nat org.testng.SuiteRunnerWorker.run(SuiteRunnerWorker.java:95)\nat org.testng.TestNG.runSuitesSequentially(TestNG.java:1274)\nat org.testng.TestNG.runSuitesLocally(TestNG.java:1208)\nat org.testng.TestNG.runSuites(TestNG.java:1112)\nat org.testng.TestNG.run(TestNG.java:1079)\nat org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:308)\nat org.apache.maven.surefire.testng.TestNGXmlTestSuite.execute(TestNGXmlTestSuite.java:71)\nat org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:113)\nat org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)\nat org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)\nat org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)\nat org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)\n\n            \n          "
      },
      {
        "testCaseId": "TC-ORD-FLT-UI-001",
        "status": "PASS",
        "durationMs": 5191,
        "executedAt": "2026-11-26T10:03:11",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-ORD-UI-002",
        "status": "PASS",
        "durationMs": 8513,
        "executedAt": "2026-11-26T10:03:17",
        "errorMessage": null
      }
    ]
  },
  "verified": {
    "endpoint": "http://localhost:18100",
    "run": {
      "id": 486,
      "name": "AUTO order-filters-dev-20261126-r5",
      "status": "COMPLETED",
      "environment": "dev",
      "version": null,
      "assignee": "autotest",
      "testPlanId": 111,
      "testPlanName": "AUTO TP REQ-ORD-FILTERS",
      "startedAt": "2026-11-26T08:04:25.796432",
      "completedAt": "2026-11-26T08:04:26.107205",
      "createdAt": "2026-11-26T08:04:25.796612",
      "items": [
        {
          "id": 22615,
          "testId": "TC-ORD-032",
          "title": "API resourceSearch: точна вибірка і контрольний ресурс",
          "status": "PASS",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-ORD-032",
          "executedAt": "2026-11-26T10:02:50"
        },
        {
          "id": 22616,
          "testId": "TC-ORD-FLT-API-001",
          "title": "Фільтри не розкривають чужий батальйон",
          "status": "PASS",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-ORD-FLT-API-001",
          "executedAt": "2026-11-26T10:02:47"
        },
        {
          "id": 22617,
          "testId": "TC-ORD-FLT-UI-001",
          "title": "Колонка ID відповідає збереженим замовленням",
          "status": "PASS",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-ORD-FLT-UI-001",
          "executedAt": "2026-11-26T10:03:11"
        },
        {
          "id": 22618,
          "testId": "TC-ORD-FLT-UI-002",
          "title": "Вибір батальйону одразу включає дочірні локації",
          "status": "PASS",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-ORD-FLT-UI-002",
          "executedAt": "2026-11-26T10:02:51"
        },
        {
          "id": 22619,
          "testId": "TC-ORD-FLT-UI-003",
          "title": "Отримувачі і текст назви ресурсу працюють разом",
          "status": "PASS",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-ORD-FLT-UI-003",
          "executedAt": "2026-11-26T10:02:58"
        },
        {
          "id": 22620,
          "testId": "TC-ORD-FLT-UI-004",
          "title": "Фільтр позначено погодженою назвою Отримувачі",
          "status": "FAIL",
          "actualResult": "\n            \n              [Фільтр має бути позначено «Отримувачі»] \nExpecting value to be true but was false\n            \n            \n              org.opentest4j.AssertionFailedError: [Фільтр має бути позначено «Отримувачі»] \nExpecting value to be true but was false\nat com.erp.tests.ui.OrderFiltersTest.customerFilterHasRequestedName(OrderFiltersTest.java:103)\nat java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)\nat java.base/java.lang.reflect.Method.invoke(Method.java:580)\nat org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)\nat org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:686)\nat org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)\nat org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)\nat org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)\nat org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)\nat org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)\nat org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)\nat java.base/java.util.ArrayList.forEach(ArrayList.java:1596)\nat org.testng.TestRunner.privateRun(TestRunner.java:739)\nat org.testng.TestRunner.run(TestRunner.java:614)\nat org.testng.SuiteRunner.runTest(SuiteRunner.java:421)\nat org.testng.SuiteRunner.runSequentially(SuiteRunner.java:413)\nat org.testng.SuiteRunner.privateRun(SuiteRunner.java:373)\nat org.testng.SuiteRunner.run(SuiteRunner.java:312)\nat org.testng.SuiteRunnerWorker.runSuite(SuiteRunnerWorker.java:52)\nat org.testng.SuiteRunnerWorker.run(SuiteRunnerWorker.java:95)\nat org.testng.TestNG.runSuitesSequentially(TestNG.java:1274)\nat org.testng.TestNG.runSuitesLocally(TestNG.java:1208)\nat org.testng.TestNG.runSuites(TestNG.java:1112)\nat org.testng.TestNG.run(TestNG.java:1079)\nat org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:308)\nat org.apache.maven.surefire.testng.TestNGXmlTestSuite.execute(TestNGXmlTestSuite.java:71)\nat org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:113)\nat org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)\nat org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)\nat org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)\nat org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)\n\n            \n          ",
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-ORD-FLT-UI-004",
          "executedAt": "2026-11-26T10:03:06"
        },
        {
          "id": 22621,
          "testId": "TC-ORD-UI-002",
          "title": "Текстовий пошук назви ресурсу, відсутній збіг та reset",
          "status": "PASS",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-ORD-UI-002",
          "executedAt": "2026-11-26T10:03:17"
        }
      ]
    },
    "importResponse": {
      "runId": 486,
      "matched": 7,
      "created": 7,
      "updated": 0,
      "skippedManual": 0,
      "skippedOutOfScope": 0,
      "unmatched": [],
      "outOfScope": []
    },
    "caseStatuses": [
      {
        "testId": "TC-ORD-FLT-API-001",
        "executionStatus": "PASS"
      },
      {
        "testId": "TC-ORD-032",
        "executionStatus": "PASS"
      },
      {
        "testId": "TC-ORD-FLT-UI-002",
        "executionStatus": "PASS"
      },
      {
        "testId": "TC-ORD-FLT-UI-003",
        "executionStatus": "PASS"
      },
      {
        "testId": "TC-ORD-FLT-UI-004",
        "executionStatus": "FAIL"
      },
      {
        "testId": "TC-ORD-FLT-UI-001",
        "executionStatus": "PASS"
      },
      {
        "testId": "TC-ORD-UI-002",
        "executionStatus": "PASS"
      }
    ]
  },
  "configurationFailures": []
}
```
