# relocation-max-concurrency-dev-r1-allure

```json
{
  "results": [
    {
      "name": "[TC-REL-QF-API-003] batchPayloadHonorsCreatedLocationPermissions",
      "status": "passed",
      "details": {
        "known": false,
        "muted": false,
        "flaky": false
      }
    },
    {
      "name": "[TC-REL-QF-API-001] concurrentMaximumCannotDoubleSpendBatch",
      "status": "failed",
      "details": {
        "known": false,
        "muted": false,
        "flaky": false,
        "message": "\r\n[List check single element] (1 failure)\r\n-- failure 1 --\r\nExpecting actual:\r\n  \"{\"errors\":[{\"field\":null,\"messages\":[\"Операція не може бути виконана, залишок буде менше нуля для receipt-24b4701c-product_1797517763636_T1\"]}]}\"\r\nto contain pattern:\r\n  \"(?iu)(залишк|недостат|змін|конфлікт|insufficient|stock|batch|balance|changed|conflict|available|кільк|парті)\"\r\nat RelocationBatchQuickFillApiTest.lambda$concurrentMaximumCannotDoubleSpendBatch$3(RelocationBatchQuickFillApiTest.java:66)",
        "trace": "org.assertj.core.error.AssertJMultipleFailuresError: \r\n[List check single element] (1 failure)\r\n-- failure 1 --\r\nExpecting actual:\r\n  \"{\"errors\":[{\"field\":null,\"messages\":[\"Операція не може бути виконана, залишок буде менше нуля для receipt-24b4701c-product_1797517763636_T1\"]}]}\"\r\nto contain pattern:\r\n  \"(?iu)(залишк|недостат|змін|конфлікт|insufficient|stock|batch|balance|changed|conflict|available|кільк|парті)\"\r\nat RelocationBatchQuickFillApiTest.lambda$concurrentMaximumCannotDoubleSpendBatch$3(RelocationBatchQuickFillApiTest.java:66)\r\n\tat com.erp.tests.functional.relocation.RelocationBatchQuickFillApiTest.concurrentMaximumCannotDoubleSpendBatch(RelocationBatchQuickFillApiTest.java:63)\r\n\tat java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)\r\n\tat java.base/java.lang.reflect.Method.invoke(Method.java:580)\r\n\tat org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:686)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)\r\n\tat org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)\r\n\tat org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)\r\n\tat org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)\r\n\tat org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)\r\n\tat java.base/java.util.ArrayList.forEach(ArrayList.java:1596)\r\n\tat org.testng.TestRunner.privateRun(TestRunner.java:739)\r\n\tat org.testng.TestRunner.run(TestRunner.java:614)\r\n\tat org.testng.SuiteRunner.runTest(SuiteRunner.java:421)\r\n\tat org.testng.SuiteRunner.runSequentially(SuiteRunner.java:413)\r\n\tat org.testng.SuiteRunner.privateRun(SuiteRunner.java:373)\r\n\tat org.testng.SuiteRunner.run(SuiteRunner.java:312)\r\n\tat org.testng.SuiteRunnerWorker.runSuite(SuiteRunnerWorker.java:52)\r\n\tat org.testng.SuiteRunnerWorker.run(SuiteRunnerWorker.java:95)\r\n\tat org.testng.TestNG.runSuitesSequentially(TestNG.java:1274)\r\n\tat org.testng.TestNG.runSuitesLocally(TestNG.java:1208)\r\n\tat org.testng.TestNG.runSuites(TestNG.java:1112)\r\n\tat org.testng.TestNG.run(TestNG.java:1079)\r\n\tat org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:155)\r\n\tat org.apache.maven.surefire.testng.TestNGDirectoryTestSuite.executeSingleClass(TestNGDirectoryTestSuite.java:102)\r\n\tat org.apache.maven.surefire.testng.TestNGDirectoryTestSuite.execute(TestNGDirectoryTestSuite.java:91)\r\n\tat org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:137)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)\r\n"
      }
    },
    {
      "name": "[TC-REL-QF-API-002] compatibleConcurrentBatchIssuesBothPersist",
      "status": "passed",
      "details": {
        "known": false,
        "muted": false,
        "flaky": false
      }
    }
  ],
  "evidence": [
    {
      "name": "Concurrent client intervals",
      "path": "relocation-max-concurrency-dev-r1-2104ceb2-5e29-4401-9b72-c3dfc3b85925-attachment.txt.md"
    },
    {
      "name": "Concurrent batch GET verification",
      "path": "relocation-max-concurrency-dev-r1-a2758091-897c-4742-bed8-64f38c04bfde-attachment.txt.md"
    },
    {
      "name": "Concurrent client intervals",
      "path": "relocation-max-concurrency-dev-r1-97648e14-713c-4179-92db-f68c924b5dd7-attachment.txt.md"
    },
    {
      "name": "Concurrent batch GET verification",
      "path": "relocation-max-concurrency-dev-r1-2375067a-5f4f-4469-bedd-287d7428269a-attachment.txt.md"
    },
    {
      "name": "Owned receipt data",
      "path": "relocation-max-concurrency-dev-r1-42f95811-d4cd-4be4-bcda-ccef0bc1f0e6-attachment.txt.md"
    },
    {
      "name": "Owned quick-fill batches",
      "path": "relocation-max-concurrency-dev-r1-00d97a83-30ce-4a5f-86da-da2e480a7c25-attachment.txt.md"
    },
    {
      "name": "Concurrent actors",
      "path": "relocation-max-concurrency-dev-r1-3f8d02f0-63cd-4b3d-872b-d3b7610d7523-attachment.txt.md"
    },
    {
      "name": "Receipt cleanup verified",
      "path": "relocation-max-concurrency-dev-r1-cbacca11-bd5a-45ee-93ef-6c6ccfa7a362-attachment.txt.md"
    }
  ]
}
```
