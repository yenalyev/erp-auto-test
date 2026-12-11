# stage-order-filters-dev-20261126-r4

```json
{
  "payload": {
    "remoteRunId": "order-filters-dev-20261126-r4",
    "runName": "order-filters-dev-20261126-r4",
    "environment": "dev",
    "suite": "order-filters",
    "results": [
      {
        "testCaseId": "TC-ORD-FLT-API-001",
        "status": "PASS",
        "durationMs": 2153,
        "executedAt": "2026-11-26T09:05:02",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-ORD-032",
        "status": "PASS",
        "durationMs": 1331,
        "executedAt": "2026-11-26T09:05:05",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-ORD-FLT-UI-002",
        "status": "PASS",
        "durationMs": 6879,
        "executedAt": "2026-11-26T09:05:08",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-ORD-FLT-UI-003",
        "status": "PASS",
        "durationMs": 6327,
        "executedAt": "2026-11-26T09:05:16",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-ORD-FLT-UI-004",
        "status": "FAIL",
        "durationMs": 3145,
        "executedAt": "2026-11-26T09:05:24",
        "errorMessage": "\n            \n              [Фільтр має бути позначено «Замовник»] \nExpecting value to be true but was false\n            \n            \n              org.opentest4j.AssertionFailedError: [Фільтр має бути позначено «Замовник»] \nExpecting value to be true but was false\nat com.erp.tests.ui.OrderFiltersTest.customerFilterHasRequestedName(OrderFiltersTest.java:103)\nat java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)\nat java.base/java.lang.reflect.Method.invoke(Method.java:580)\nat org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)\nat org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:686)\nat org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)\nat org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)\nat org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)\nat org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)\nat org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)\nat org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)\nat java.base/java.util.ArrayList.forEach(ArrayList.java:1596)\nat org.testng.TestRunner.privateRun(TestRunner.java:739)\nat org.testng.TestRunner.run(TestRunner.java:614)\nat org.testng.SuiteRunner.runTest(SuiteRunner.java:421)\nat org.testng.SuiteRunner.runSequentially(SuiteRunner.java:413)\nat org.testng.SuiteRunner.privateRun(SuiteRunner.java:373)\nat org.testng.SuiteRunner.run(SuiteRunner.java:312)\nat org.testng.SuiteRunnerWorker.runSuite(SuiteRunnerWorker.java:52)\nat org.testng.SuiteRunnerWorker.run(SuiteRunnerWorker.java:95)\nat org.testng.TestNG.runSuitesSequentially(TestNG.java:1274)\nat org.testng.TestNG.runSuitesLocally(TestNG.java:1208)\nat org.testng.TestNG.runSuites(TestNG.java:1112)\nat org.testng.TestNG.run(TestNG.java:1079)\nat org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:308)\nat org.apache.maven.surefire.testng.TestNGXmlTestSuite.execute(TestNGXmlTestSuite.java:71)\nat org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:113)\nat org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)\nat org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)\nat org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)\nat org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)\n\n            \n          "
      },
      {
        "testCaseId": "TC-ORD-FLT-UI-001",
        "status": "PASS",
        "durationMs": 3718,
        "executedAt": "2026-11-26T09:05:28",
        "errorMessage": null
      },
      {
        "testCaseId": "TC-ORD-UI-002",
        "status": "PASS",
        "durationMs": 8660,
        "executedAt": "2026-11-26T09:05:32",
        "errorMessage": null
      }
    ]
  },
  "verified": {
    "endpoint": "http://localhost:18100",
    "run": {
      "id": 482,
      "name": "AUTO order-filters-dev-20261126-r4",
      "status": "COMPLETED",
      "environment": "dev",
      "version": null,
      "assignee": "autotest",
      "testPlanId": 111,
      "testPlanName": "AUTO TP REQ-ORD-FILTERS",
      "startedAt": "2026-11-26T07:07:20.112909",
      "completedAt": "2026-11-26T07:07:20.581623",
      "createdAt": "2026-11-26T07:07:20.113168",
      "items": [
        {
          "id": 22600,
          "testId": "TC-ORD-032",
          "title": "API resourceSearch: точна вибірка і контрольний ресурс",
          "status": "PASS",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-ORD-032",
          "executedAt": "2026-11-26T09:05:05"
        },
        {
          "id": 22601,
          "testId": "TC-ORD-FLT-API-001",
          "title": "Фільтри не розкривають чужий батальйон",
          "status": "PASS",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-ORD-FLT-API-001",
          "executedAt": "2026-11-26T09:05:02"
        },
        {
          "id": 22602,
          "testId": "TC-ORD-FLT-UI-001",
          "title": "Колонка ID відповідає збереженим замовленням",
          "status": "PASS",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-ORD-FLT-UI-001",
          "executedAt": "2026-11-26T09:05:28"
        },
        {
          "id": 22603,
          "testId": "TC-ORD-FLT-UI-002",
          "title": "Вибір батальйону одразу включає дочірні локації",
          "status": "PASS",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-ORD-FLT-UI-002",
          "executedAt": "2026-11-26T09:05:08"
        },
        {
          "id": 22604,
          "testId": "TC-ORD-FLT-UI-003",
          "title": "Замовник і текст назви ресурсу працюють разом",
          "status": "PASS",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-ORD-FLT-UI-003",
          "executedAt": "2026-11-26T09:05:16"
        },
        {
          "id": 22605,
          "testId": "TC-ORD-FLT-UI-004",
          "title": "Фільтр позначено назвою Замовник",
          "status": "FAIL",
          "actualResult": "\n            \n              [Фільтр має бути позначено «Замовник»] \nExpecting value to be true but was false\n            \n            \n              org.opentest4j.AssertionFailedError: [Фільтр має бути позначено «Замовник»] \nExpecting value to be true but was false\nat com.erp.tests.ui.OrderFiltersTest.customerFilterHasRequestedName(OrderFiltersTest.java:103)\nat java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)\nat java.base/java.lang.reflect.Method.invoke(Method.java:580)\nat org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)\nat org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:686)\nat org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)\nat org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)\nat org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)\nat org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)\nat org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)\nat org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)\nat java.base/java.util.ArrayList.forEach(ArrayList.java:1596)\nat org.testng.TestRunner.privateRun(TestRunner.java:739)\nat org.testng.TestRunner.run(TestRunner.java:614)\nat org.testng.SuiteRunner.runTest(SuiteRunner.java:421)\nat org.testng.SuiteRunner.runSequentially(SuiteRunner.java:413)\nat org.testng.SuiteRunner.privateRun(SuiteRunner.java:373)\nat org.testng.SuiteRunner.run(SuiteRunner.java:312)\nat org.testng.SuiteRunnerWorker.runSuite(SuiteRunnerWorker.java:52)\nat org.testng.SuiteRunnerWorker.run(SuiteRunnerWorker.java:95)\nat org.testng.TestNG.runSuitesSequentially(TestNG.java:1274)\nat org.testng.TestNG.runSuitesLocally(TestNG.java:1208)\nat org.testng.TestNG.runSuites(TestNG.java:1112)\nat org.testng.TestNG.run(TestNG.java:1079)\nat org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:308)\nat org.apache.maven.surefire.testng.TestNGXmlTestSuite.execute(TestNGXmlTestSuite.java:71)\nat org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:113)\nat org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)\nat org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)\nat org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)\nat org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)\n\n            \n          ",
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-ORD-FLT-UI-004",
          "executedAt": "2026-11-26T09:05:24"
        },
        {
          "id": 22606,
          "testId": "TC-ORD-UI-002",
          "title": "Текстовий пошук назви ресурсу, відсутній збіг та reset",
          "status": "PASS",
          "actualResult": null,
          "comment": null,
          "defectId": null,
          "automationTestId": "TC-ORD-UI-002",
          "executedAt": "2026-11-26T09:05:32"
        }
      ]
    },
    "importResponse": {
      "runId": 482,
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
