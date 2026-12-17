```xml
<?xml version="1.0" encoding="UTF-8"?>
<testng-results ignored="0" total="14" passed="7" failed="7" skipped="0">
  <reporter-output>
  </reporter-output>
  <suite started-at="2026-12-15T14:59:55 EET" name="Surefire suite" finished-at="2026-12-15T15:03:32 EET" duration-ms="217263">
    <groups>
    </groups>
    <test started-at="2026-12-15T14:59:55 EET" name="Surefire test" finished-at="2026-12-15T15:03:32 EET" duration-ms="217263">
      <class name="com.erp.tests.functional.defect.DefectAttachmentsApiTest">
        <test-method is-config="true" signature="globalSetup()[pri:0, instance:com.erp.tests.functional.defect.DefectAttachmentsApiTest@329bad59]" started-at="2026-12-15T14:59:46 EET" name="globalSetup" finished-at="2026-12-15T14:59:55 EET" duration-ms="8687" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- globalSetup -->
        <test-method is-config="true" signature="baseTestClassSetup()[pri:0, instance:com.erp.tests.functional.defect.DefectAttachmentsApiTest@329bad59]" started-at="2026-12-15T14:59:55 EET" name="baseTestClassSetup" finished-at="2026-12-15T14:59:55 EET" duration-ms="2" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- baseTestClassSetup -->
        <test-method is-config="true" signature="prepareAttachments()[pri:0, instance:com.erp.tests.functional.defect.DefectAttachmentsApiTest@329bad59]" started-at="2026-12-15T14:59:55 EET" name="prepareAttachments" finished-at="2026-12-15T15:00:15 EET" duration-ms="19797" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- prepareAttachments -->
        <test-method is-config="true" signature="testSetup()[pri:0, instance:com.erp.tests.functional.defect.DefectAttachmentsApiTest@329bad59]" started-at="2026-12-15T15:00:15 EET" name="testSetup" finished-at="2026-12-15T15:00:15 EET" duration-ms="0" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testSetup -->
        <test-method signature="concurrentAppendCannotExceedFiftyMiB()[pri:0, instance:com.erp.tests.functional.defect.DefectAttachmentsApiTest@329bad59]" started-at="2026-12-15T15:00:15 EET" name="concurrentAppendCannotExceedFiftyMiB" finished-at="2026-12-15T15:01:26 EET" duration-ms="70584" status="FAIL">
          <exception class="org.assertj.core.error.AssertJMultipleFailuresError">
            <message>
              <![CDATA[
Multiple Failures (1 failure)
-- failure 1 --
[Stored + concurrently added file bytes <= 50 MiB] 
Expecting actual:
  54525952L
to be less than or equal to:
  52428800L 
at DefectAttachmentsApiTest.lambda$concurrentAppendCannotExceedFiftyMiB$1(DefectAttachmentsApiTest.java:143)]]>
            </message>
            <full-stacktrace>
              <![CDATA[org.assertj.core.error.AssertJMultipleFailuresError: 
Multiple Failures (1 failure)
-- failure 1 --
[Stored + concurrently added file bytes <= 50 MiB] 
Expecting actual:
  54525952L
to be less than or equal to:
  52428800L 
at DefectAttachmentsApiTest.lambda$concurrentAppendCannotExceedFiftyMiB$1(DefectAttachmentsApiTest.java:143)
at com.erp.tests.functional.defect.DefectAttachmentsApiTest.concurrentAppendCannotExceedFiftyMiB(DefectAttachmentsApiTest.java:142)
at java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:104)
at java.base/java.lang.reflect.Method.invoke(Method.java:565)
at org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)
at org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:686)
at org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)
at org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)
at org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)
at org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)
at org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)
at org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)
at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
at org.testng.TestRunner.privateRun(TestRunner.java:739)
at org.testng.TestRunner.run(TestRunner.java:614)
at org.testng.SuiteRunner.runTest(SuiteRunner.java:421)
at org.testng.SuiteRunner.runSequentially(SuiteRunner.java:413)
at org.testng.SuiteRunner.privateRun(SuiteRunner.java:373)
at org.testng.SuiteRunner.run(SuiteRunner.java:312)
at org.testng.SuiteRunnerWorker.runSuite(SuiteRunnerWorker.java:52)
at org.testng.SuiteRunnerWorker.run(SuiteRunnerWorker.java:95)
at org.testng.TestNG.runSuitesSequentially(TestNG.java:1274)
at org.testng.TestNG.runSuitesLocally(TestNG.java:1208)
at org.testng.TestNG.runSuites(TestNG.java:1112)
at org.testng.TestNG.run(TestNG.java:1079)
at org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:155)
at org.apache.maven.surefire.testng.TestNGDirectoryTestSuite.executeMulti(TestNGDirectoryTestSuite.java:169)
at org.apache.maven.surefire.testng.TestNGDirectoryTestSuite.execute(TestNGDirectoryTestSuite.java:88)
at org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:137)
at org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)
at org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)
at org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)
at org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)
]]>
            </full-stacktrace>
          </exception> <!-- org.assertj.core.error.AssertJMultipleFailuresError -->
          <reporter-output>
          </reporter-output>
        </test-method> <!-- concurrentAppendCannotExceedFiftyMiB -->
        <test-method is-config="true" signature="testTeardown()[pri:0, instance:com.erp.tests.functional.defect.DefectAttachmentsApiTest@329bad59]" started-at="2026-12-15T15:01:26 EET" name="testTeardown" finished-at="2026-12-15T15:01:26 EET" duration-ms="2" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testTeardown -->
        <test-method is-config="true" signature="testSetup()[pri:0, instance:com.erp.tests.functional.defect.DefectAttachmentsApiTest@329bad59]" started-at="2026-12-15T15:01:26 EET" name="testSetup" finished-at="2026-12-15T15:01:26 EET" duration-ms="1" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testSetup -->
        <test-method signature="editCanAppendBeyondFiveFiles()[pri:0, instance:com.erp.tests.functional.defect.DefectAttachmentsApiTest@329bad59]" started-at="2026-12-15T15:01:26 EET" name="editCanAppendBeyondFiveFiles" finished-at="2026-12-15T15:01:30 EET" duration-ms="4184" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- editCanAppendBeyondFiveFiles -->
        <test-method is-config="true" signature="testTeardown()[pri:0, instance:com.erp.tests.functional.defect.DefectAttachmentsApiTest@329bad59]" started-at="2026-12-15T15:01:30 EET" name="testTeardown" finished-at="2026-12-15T15:01:30 EET" duration-ms="1" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testTeardown -->
        <test-method is-config="true" signature="testSetup()[pri:0, instance:com.erp.tests.functional.defect.DefectAttachmentsApiTest@329bad59]" started-at="2026-12-15T15:01:30 EET" name="testSetup" finished-at="2026-12-15T15:01:30 EET" duration-ms="0" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testSetup -->
        <test-method signature="editIncludesExistingBytes()[pri:0, instance:com.erp.tests.functional.defect.DefectAttachmentsApiTest@329bad59]" started-at="2026-12-15T15:01:30 EET" name="editIncludesExistingBytes" finished-at="2026-12-15T15:02:25 EET" duration-ms="55403" status="FAIL">
          <exception class="org.assertj.core.error.AssertJMultipleFailuresError">
            <message>
              <![CDATA[
Multiple Failures (3 failures)
-- failure 1 --
[{"id":836,"date":"2026-12-15","storage":{"id":16722,"name":"def-att-63444165-loc_1797339607492_T3"},"resource":{"id":18131,"name":"def-att-63444165_1797339609241_T3"},"resourceNonSeries":false,"description":"def-att-63444165","amount":1.0,"type":"STORAGE","relocationId":null,"productionProcessId":null,"sender":null,"isProduced":false,"defectBatches":[{"batchUuid":"50b375a2-769c-4ddb-8080-86dad81edce9","batchNumber":"Партія невідомого походження","isProduced":false,"amount":1.0}],"writeOffAmount":0,"writeOffs":[],"attachments":[{"url":"/defects/836/attachments/836-5f1df515-fd62-4080-a830-26472814722f.pdf","name":"stored.pdf"},{"url":"/defects/836/attachments/836-25b28a8f-41b4-4cdc-8abd-cd60948d0511.pdf","name":"new.pdf"}]}] 
Expecting actual:
  200
to be in:
  [400, 413, 422]
at DefectAttachmentsApiTest.lambda$rejectUpdate$1(DefectAttachmentsApiTest.java:226)
-- failure 2 --
expected: "{"id":836,"date":"2026-12-15","storage":{"id":16722,"name":"def-att-63444165-loc_1797339607492_T3"},"resource":{"id":18131,"name":"def-att-63444165_1797339609241_T3"},"resourceNonSeries":false,"description":"def-att-63444165","amount":1.00000,"type":"STORAGE","relocationId":null,"productionProcessId":null,"sender":null,"isProduced":false,"defectBatches":[{"batchUuid":"50b375a2-769c-4ddb-8080-86dad81edce9","batchNumber":"Партія невідомого походження","isProduced":false,"amount":1.00000}],"writeOffAmount":0,"writeOffs":[],"attachments":[{"url":"/defects/836/attachments/836-5f1df515-fd62-4080-a830-26472814722f.pdf","name":"stored.pdf"}]}"
 but was: "{"id":836,"date":"2026-12-15","storage":{"id":16722,"name":"def-att-63444165-loc_1797339607492_T3"},"resource":{"id":18131,"name":"def-att-63444165_1797339609241_T3"},"resourceNonSeries":false,"description":"def-att-63444165","amount":1.00000,"type":"STORAGE","relocationId":null,"productionProcessId":null,"sender":null,"isProduced":false,"defectBatches":[{"batchUuid":"50b375a2-769c-4ddb-8080-86dad81edce9","batchNumber":"Партія невідомого походження","isProduced":false,"amount":1.00000}],"writeOffAmount":0,"writeOffs":[],"attachments":[{"url":"/defects/836/attachments/836-5f1df515-fd62-4080-a830-26472814722f.pdf","name":"stored.pdf"},{"url":"/defects/836/attachments/836-25b28a8f-41b4-4cdc-8abd-cd60948d0511.pdf","name":"new.pdf"}]}"
at DefectAttachmentsApiTest.lambda$rejectUpdate$1(DefectAttachmentsApiTest.java:227)
-- failure 3 --
expected: "{"content":[{"id":23268,"resource":{"accountingReconciliations":null,"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":18131,"imagePath":null,"name":"def-att-63444165_1797339609241_T3","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"responsibleUnit":"NONE","unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-12-15T13:00:09.277798Z"},"amount":97.00000,"bookedAmount":0,"weight":0,"alertLimit":null,"version":10}],"page":{"size":500,"number":0,"totalElements":1,"totalPages":1}}"
 but was: "{"content":[{"id":23268,"resource":{"accountingReconciliations":null,"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":18131,"imagePath":null,"name":"def-att-63444165_1797339609241_T3","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"responsibleUnit":"NONE","unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-12-15T13:00:09.277798Z"},"amount":97.00000,"bookedAmount":0,"weight":0,"alertLimit":null,"version":12}],"page":{"size":500,"number":0,"totalElements":1,"totalPages":1}}"
at DefectAttachmentsApiTest.lambda$rejectUpdate$1(DefectAttachmentsApiTest.java:228)]]>
            </message>
            <full-stacktrace>
              <![CDATA[org.assertj.core.error.AssertJMultipleFailuresError: 
Multiple Failures (3 failures)
-- failure 1 --
[{"id":836,"date":"2026-12-15","storage":{"id":16722,"name":"def-att-63444165-loc_1797339607492_T3"},"resource":{"id":18131,"name":"def-att-63444165_1797339609241_T3"},"resourceNonSeries":false,"description":"def-att-63444165","amount":1.0,"type":"STORAGE","relocationId":null,"productionProcessId":null,"sender":null,"isProduced":false,"defectBatches":[{"batchUuid":"50b375a2-769c-4ddb-8080-86dad81edce9","batchNumber":"Партія невідомого походження","isProduced":false,"amount":1.0}],"writeOffAmount":0,"writeOffs":[],"attachments":[{"url":"/defects/836/attachments/836-5f1df515-fd62-4080-a830-26472814722f.pdf","name":"stored.pdf"},{"url":"/defects/836/attachments/836-25b28a8f-41b4-4cdc-8abd-cd60948d0511.pdf","name":"new.pdf"}]}] 
Expecting actual:
  200
to be in:
  [400, 413, 422]
at DefectAttachmentsApiTest.lambda$rejectUpdate$1(DefectAttachmentsApiTest.java:226)
-- failure 2 --
expected: "{"id":836,"date":"2026-12-15","storage":{"id":16722,"name":"def-att-63444165-loc_1797339607492_T3"},"resource":{"id":18131,"name":"def-att-63444165_1797339609241_T3"},"resourceNonSeries":false,"description":"def-att-63444165","amount":1.00000,"type":"STORAGE","relocationId":null,"productionProcessId":null,"sender":null,"isProduced":false,"defectBatches":[{"batchUuid":"50b375a2-769c-4ddb-8080-86dad81edce9","batchNumber":"Партія невідомого походження","isProduced":false,"amount":1.00000}],"writeOffAmount":0,"writeOffs":[],"attachments":[{"url":"/defects/836/attachments/836-5f1df515-fd62-4080-a830-26472814722f.pdf","name":"stored.pdf"}]}"
 but was: "{"id":836,"date":"2026-12-15","storage":{"id":16722,"name":"def-att-63444165-loc_1797339607492_T3"},"resource":{"id":18131,"name":"def-att-63444165_1797339609241_T3"},"resourceNonSeries":false,"description":"def-att-63444165","amount":1.00000,"type":"STORAGE","relocationId":null,"productionProcessId":null,"sender":null,"isProduced":false,"defectBatches":[{"batchUuid":"50b375a2-769c-4ddb-8080-86dad81edce9","batchNumber":"Партія невідомого походження","isProduced":false,"amount":1.00000}],"writeOffAmount":0,"writeOffs":[],"attachments":[{"url":"/defects/836/attachments/836-5f1df515-fd62-4080-a830-26472814722f.pdf","name":"stored.pdf"},{"url":"/defects/836/attachments/836-25b28a8f-41b4-4cdc-8abd-cd60948d0511.pdf","name":"new.pdf"}]}"
at DefectAttachmentsApiTest.lambda$rejectUpdate$1(DefectAttachmentsApiTest.java:227)
-- failure 3 --
expected: "{"content":[{"id":23268,"resource":{"accountingReconciliations":null,"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":18131,"imagePath":null,"name":"def-att-63444165_1797339609241_T3","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"responsibleUnit":"NONE","unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-12-15T13:00:09.277798Z"},"amount":97.00000,"bookedAmount":0,"weight":0,"alertLimit":null,"version":10}],"page":{"size":500,"number":0,"totalElements":1,"totalPages":1}}"
 but was: "{"content":[{"id":23268,"resource":{"accountingReconciliations":null,"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":18131,"imagePath":null,"name":"def-att-63444165_1797339609241_T3","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"responsibleUnit":"NONE","unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-12-15T13:00:09.277798Z"},"amount":97.00000,"bookedAmount":0,"weight":0,"alertLimit":null,"version":12}],"page":{"size":500,"number":0,"totalElements":1,"totalPages":1}}"
at DefectAttachmentsApiTest.lambda$rejectUpdate$1(DefectAttachmentsApiTest.java:228)
at com.erp.tests.functional.defect.DefectAttachmentsApiTest.lambda$rejectUpdate$0(DefectAttachmentsApiTest.java:225)
at io.qameta.allure.Allure.lambda$step$0(Allure.java:113)
at io.qameta.allure.Allure.lambda$step$1(Allure.java:127)
at io.qameta.allure.Allure.step(Allure.java:181)
at io.qameta.allure.Allure.step(Allure.java:125)
at io.qameta.allure.Allure.step(Allure.java:112)
at com.erp.tests.functional.defect.DefectAttachmentsApiTest.rejectUpdate(DefectAttachmentsApiTest.java:221)
at com.erp.tests.functional.defect.DefectAttachmentsApiTest.editIncludesExistingBytes(DefectAttachmentsApiTest.java:97)
at java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:104)
at java.base/java.lang.reflect.Method.invoke(Method.java:565)
at org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)
at org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:686)
at org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)
at org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)
at org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)
at org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)
at org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)
at org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)
at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
at org.testng.TestRunner.privateRun(TestRunner.java:739)
at org.testng.TestRunner.run(TestRunner.java:614)
at org.testng.SuiteRunner.runTest(SuiteRunner.java:421)
at org.testng.SuiteRunner.runSequentially(SuiteRunner.java:413)
at org.testng.SuiteRunner.privateRun(SuiteRunner.java:373)
at org.testng.SuiteRunner.run(SuiteRunner.java:312)
at org.testng.SuiteRunnerWorker.runSuite(SuiteRunnerWorker.java:52)
at org.testng.SuiteRunnerWorker.run(SuiteRunnerWorker.java:95)
at org.testng.TestNG.runSuitesSequentially(TestNG.java:1274)
at org.testng.TestNG.runSuitesLocally(TestNG.java:1208)
at org.testng.TestNG.runSuites(TestNG.java:1112)
at org.testng.TestNG.run(TestNG.java:1079)
at org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:155)
at org.apache.maven.surefire.testng.TestNGDirectoryTestSuite.executeMulti(TestNGDirectoryTestSuite.java:169)
at org.apache.maven.surefire.testng.TestNGDirectoryTestSuite.execute(TestNGDirectoryTestSuite.java:88)
at org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:137)
at org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)
at org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)
at org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)
at org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)
]]>
            </full-stacktrace>
          </exception> <!-- org.assertj.core.error.AssertJMultipleFailuresError -->
          <reporter-output>
          </reporter-output>
        </test-method> <!-- editIncludesExistingBytes -->
        <test-method signature="sixFilesPersistWithoutCountLimit()[pri:0, instance:com.erp.tests.functional.defect.DefectAttachmentsApiTest@329bad59]" started-at="2026-12-15T15:02:25 EET" name="sixFilesPersistWithoutCountLimit" finished-at="2026-12-15T15:02:28 EET" duration-ms="3077" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- sixFilesPersistWithoutCountLimit -->
        <test-method is-config="true" signature="testTeardown()[pri:0, instance:com.erp.tests.functional.defect.DefectAttachmentsApiTest@329bad59]" started-at="2026-12-15T15:02:25 EET" name="testTeardown" finished-at="2026-12-15T15:02:25 EET" duration-ms="0" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testTeardown -->
        <test-method is-config="true" signature="testSetup()[pri:0, instance:com.erp.tests.functional.defect.DefectAttachmentsApiTest@329bad59]" started-at="2026-12-15T15:02:25 EET" name="testSetup" finished-at="2026-12-15T15:02:25 EET" duration-ms="0" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testSetup -->
        <test-method signature="unsupportedTextIsRejectedAtomically()[pri:0, instance:com.erp.tests.functional.defect.DefectAttachmentsApiTest@329bad59]" started-at="2026-12-15T15:02:28 EET" name="unsupportedTextIsRejectedAtomically" finished-at="2026-12-15T15:02:31 EET" duration-ms="2731" status="FAIL">
          <exception class="org.assertj.core.error.AssertJMultipleFailuresError">
            <message>
              <![CDATA[
Multiple Failures (2 failures)
-- failure 1 --
expected: [837L, 836L, 835L, 834L]
 but was: [838L, 837L, 836L, 835L, 834L]
at DefectAttachmentsApiTest.lambda$rejectCreate$1(DefectAttachmentsApiTest.java:213)
-- failure 2 --
expected: "{"content":[{"id":23268,"resource":{"accountingReconciliations":null,"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":18131,"imagePath":null,"name":"def-att-63444165_1797339609241_T3","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"responsibleUnit":"NONE","unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-12-15T13:00:09.277798Z"},"amount":96.00000,"bookedAmount":0,"weight":0,"alertLimit":null,"version":13}],"page":{"size":500,"number":0,"totalElements":1,"totalPages":1}}"
 but was: "{"content":[{"id":23268,"resource":{"accountingReconciliations":null,"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":18131,"imagePath":null,"name":"def-att-63444165_1797339609241_T3","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"responsibleUnit":"NONE","unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-12-15T13:00:09.277798Z"},"amount":95.00000,"bookedAmount":0,"weight":0,"alertLimit":null,"version":14}],"page":{"size":500,"number":0,"totalElements":1,"totalPages":1}}"
at DefectAttachmentsApiTest.lambda$rejectCreate$1(DefectAttachmentsApiTest.java:214)]]>
            </message>
            <full-stacktrace>
              <![CDATA[org.assertj.core.error.AssertJMultipleFailuresError: 
Multiple Failures (2 failures)
-- failure 1 --
expected: [837L, 836L, 835L, 834L]
 but was: [838L, 837L, 836L, 835L, 834L]
at DefectAttachmentsApiTest.lambda$rejectCreate$1(DefectAttachmentsApiTest.java:213)
-- failure 2 --
expected: "{"content":[{"id":23268,"resource":{"accountingReconciliations":null,"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":18131,"imagePath":null,"name":"def-att-63444165_1797339609241_T3","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"responsibleUnit":"NONE","unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-12-15T13:00:09.277798Z"},"amount":96.00000,"bookedAmount":0,"weight":0,"alertLimit":null,"version":13}],"page":{"size":500,"number":0,"totalElements":1,"totalPages":1}}"
 but was: "{"content":[{"id":23268,"resource":{"accountingReconciliations":null,"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":18131,"imagePath":null,"name":"def-att-63444165_1797339609241_T3","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"responsibleUnit":"NONE","unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-12-15T13:00:09.277798Z"},"amount":95.00000,"bookedAmount":0,"weight":0,"alertLimit":null,"version":14}],"page":{"size":500,"number":0,"totalElements":1,"totalPages":1}}"
at DefectAttachmentsApiTest.lambda$rejectCreate$1(DefectAttachmentsApiTest.java:214)
at com.erp.tests.functional.defect.DefectAttachmentsApiTest.lambda$rejectCreate$0(DefectAttachmentsApiTest.java:211)
at io.qameta.allure.Allure.lambda$step$0(Allure.java:113)
at io.qameta.allure.Allure.lambda$step$1(Allure.java:127)
at io.qameta.allure.Allure.step(Allure.java:181)
at io.qameta.allure.Allure.step(Allure.java:125)
at io.qameta.allure.Allure.step(Allure.java:112)
at com.erp.tests.functional.defect.DefectAttachmentsApiTest.rejectCreate(DefectAttachmentsApiTest.java:205)
at com.erp.tests.functional.defect.DefectAttachmentsApiTest.unsupportedTextIsRejectedAtomically(DefectAttachmentsApiTest.java:190)
at java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:104)
at java.base/java.lang.reflect.Method.invoke(Method.java:565)
at org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)
at org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:686)
at org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)
at org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)
at org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)
at org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)
at org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)
at org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)
at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
at org.testng.TestRunner.privateRun(TestRunner.java:739)
at org.testng.TestRunner.run(TestRunner.java:614)
at org.testng.SuiteRunner.runTest(SuiteRunner.java:421)
at org.testng.SuiteRunner.runSequentially(SuiteRunner.java:413)
at org.testng.SuiteRunner.privateRun(SuiteRunner.java:373)
at org.testng.SuiteRunner.run(SuiteRunner.java:312)
at org.testng.SuiteRunnerWorker.runSuite(SuiteRunnerWorker.java:52)
at org.testng.SuiteRunnerWorker.run(SuiteRunnerWorker.java:95)
at org.testng.TestNG.runSuitesSequentially(TestNG.java:1274)
at org.testng.TestNG.runSuitesLocally(TestNG.java:1208)
at org.testng.TestNG.runSuites(TestNG.java:1112)
at org.testng.TestNG.run(TestNG.java:1079)
at org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:155)
at org.apache.maven.surefire.testng.TestNGDirectoryTestSuite.executeMulti(TestNGDirectoryTestSuite.java:169)
at org.apache.maven.surefire.testng.TestNGDirectoryTestSuite.execute(TestNGDirectoryTestSuite.java:88)
at org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:137)
at org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)
at org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)
at org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)
at org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)
]]>
            </full-stacktrace>
          </exception> <!-- org.assertj.core.error.AssertJMultipleFailuresError -->
          <reporter-output>
          </reporter-output>
        </test-method> <!-- unsupportedTextIsRejectedAtomically -->
        <test-method is-config="true" signature="testSetup()[pri:0, instance:com.erp.tests.functional.defect.DefectAttachmentsApiTest@329bad59]" started-at="2026-12-15T15:02:28 EET" name="testSetup" finished-at="2026-12-15T15:02:28 EET" duration-ms="0" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testSetup -->
        <test-method is-config="true" signature="testTeardown()[pri:0, instance:com.erp.tests.functional.defect.DefectAttachmentsApiTest@329bad59]" started-at="2026-12-15T15:02:28 EET" name="testTeardown" finished-at="2026-12-15T15:02:28 EET" duration-ms="0" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testTeardown -->
        <test-method is-config="true" signature="testTeardown()[pri:0, instance:com.erp.tests.functional.defect.DefectAttachmentsApiTest@329bad59]" started-at="2026-12-15T15:02:31 EET" name="testTeardown" finished-at="2026-12-15T15:02:31 EET" duration-ms="0" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testTeardown -->
        <test-method is-config="true" signature="testSetup()[pri:0, instance:com.erp.tests.functional.defect.DefectAttachmentsApiTest@329bad59]" started-at="2026-12-15T15:02:31 EET" name="testSetup" finished-at="2026-12-15T15:02:31 EET" duration-ms="0" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testSetup -->
        <test-method signature="xlsxPersistsAndDownloadsUnchanged()[pri:0, instance:com.erp.tests.functional.defect.DefectAttachmentsApiTest@329bad59]" started-at="2026-12-15T15:02:31 EET" name="xlsxPersistsAndDownloadsUnchanged" finished-at="2026-12-15T15:02:34 EET" duration-ms="2627" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- xlsxPersistsAndDownloadsUnchanged -->
        <test-method is-config="true" signature="testTeardown()[pri:0, instance:com.erp.tests.functional.defect.DefectAttachmentsApiTest@329bad59]" started-at="2026-12-15T15:02:34 EET" name="testTeardown" finished-at="2026-12-15T15:02:34 EET" duration-ms="1" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testTeardown -->
        <test-method is-config="true" signature="cleanupAttachments()[pri:0, instance:com.erp.tests.functional.defect.DefectAttachmentsApiTest@329bad59]" started-at="2026-12-15T15:02:34 EET" name="cleanupAttachments" finished-at="2026-12-15T15:02:47 EET" duration-ms="13548" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- cleanupAttachments -->
        <test-method is-config="true" signature="classTeardown()[pri:0, instance:com.erp.tests.functional.defect.DefectAttachmentsApiTest@329bad59]" started-at="2026-12-15T15:02:47 EET" name="classTeardown" finished-at="2026-12-15T15:02:47 EET" duration-ms="1" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- classTeardown -->
        <test-method is-config="true" signature="globalTeardown()[pri:0, instance:com.erp.tests.functional.defect.DefectAttachmentsApiTest@329bad59]" started-at="2026-12-15T15:03:32 EET" name="globalTeardown" finished-at="2026-12-15T15:03:33 EET" duration-ms="176" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- globalTeardown -->
      </class> <!-- com.erp.tests.functional.defect.DefectAttachmentsApiTest -->
      <class name="com.erp.tests.ui.DefectAttachmentsUiTest">
        <test-method is-config="true" signature="baseTestClassSetup()[pri:0, instance:com.erp.tests.ui.DefectAttachmentsUiTest@7bab5898]" started-at="2026-12-15T15:02:47 EET" name="baseTestClassSetup" finished-at="2026-12-15T15:02:47 EET" duration-ms="8" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- baseTestClassSetup -->
        <test-method is-config="true" signature="prepareAttachments()[pri:0, instance:com.erp.tests.ui.DefectAttachmentsUiTest@7bab5898]" started-at="2026-12-15T15:02:47 EET" name="prepareAttachments" finished-at="2026-12-15T15:02:56 EET" duration-ms="8816" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- prepareAttachments -->
        <test-method is-config="true" signature="testSetup()[pri:0, instance:com.erp.tests.ui.DefectAttachmentsUiTest@7bab5898]" started-at="2026-12-15T15:02:56 EET" name="testSetup" finished-at="2026-12-15T15:02:56 EET" duration-ms="99" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testSetup -->
        <test-method is-config="true" signature="prepareSession(java.lang.reflect.Method)[pri:0, instance:com.erp.tests.ui.DefectAttachmentsUiTest@7bab5898]" started-at="2026-12-15T15:02:56 EET" name="prepareSession" finished-at="2026-12-15T15:02:56 EET" duration-ms="30" status="PASS">
          <params>
            <param index="0">
              <value>
                <![CDATA[public void com.erp.tests.ui.DefectAttachmentsUiTest.badgesShowFullNameWithoutTypeOrProgress()]]>
              </value>
            </param>
          </params>
          <reporter-output>
          </reporter-output>
        </test-method> <!-- prepareSession -->
        <test-method signature="badgesShowFullNameWithoutTypeOrProgress()[pri:0, instance:com.erp.tests.ui.DefectAttachmentsUiTest@7bab5898]" started-at="2026-12-15T15:02:56 EET" name="badgesShowFullNameWithoutTypeOrProgress" finished-at="2026-12-15T15:02:58 EET" duration-ms="2258" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- badgesShowFullNameWithoutTypeOrProgress -->
        <test-method is-config="true" signature="uiTestTeardown()[pri:0, instance:com.erp.tests.ui.DefectAttachmentsUiTest@7bab5898]" started-at="2026-12-15T15:02:59 EET" name="uiTestTeardown" finished-at="2026-12-15T15:02:59 EET" duration-ms="4" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- uiTestTeardown -->
        <test-method is-config="true" signature="testSetup()[pri:0, instance:com.erp.tests.ui.DefectAttachmentsUiTest@7bab5898]" started-at="2026-12-15T15:02:59 EET" name="testSetup" finished-at="2026-12-15T15:02:59 EET" duration-ms="84" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testSetup -->
        <test-method is-config="true" signature="testTeardown()[pri:0, instance:com.erp.tests.ui.DefectAttachmentsUiTest@7bab5898]" started-at="2026-12-15T15:02:59 EET" name="testTeardown" finished-at="2026-12-15T15:02:59 EET" duration-ms="0" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testTeardown -->
        <test-method is-config="true" signature="prepareSession(java.lang.reflect.Method)[pri:0, instance:com.erp.tests.ui.DefectAttachmentsUiTest@7bab5898]" started-at="2026-12-15T15:02:59 EET" name="prepareSession" finished-at="2026-12-15T15:02:59 EET" duration-ms="11" status="PASS">
          <params>
            <param index="0">
              <value>
                <![CDATA[public void com.erp.tests.ui.DefectAttachmentsUiTest.createThroughUiPersistsAllSupportedTypes() throws java.lang.Exception]]>
              </value>
            </param>
          </params>
          <reporter-output>
          </reporter-output>
        </test-method> <!-- prepareSession -->
        <test-method signature="createThroughUiPersistsAllSupportedTypes()[pri:0, instance:com.erp.tests.ui.DefectAttachmentsUiTest@7bab5898]" started-at="2026-12-15T15:02:59 EET" name="createThroughUiPersistsAllSupportedTypes" finished-at="2026-12-15T15:03:04 EET" duration-ms="4896" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- createThroughUiPersistsAllSupportedTypes -->
        <test-method is-config="true" signature="testSetup()[pri:0, instance:com.erp.tests.ui.DefectAttachmentsUiTest@7bab5898]" started-at="2026-12-15T15:03:04 EET" name="testSetup" finished-at="2026-12-15T15:03:04 EET" duration-ms="89" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testSetup -->
        <test-method is-config="true" signature="uiTestTeardown()[pri:0, instance:com.erp.tests.ui.DefectAttachmentsUiTest@7bab5898]" started-at="2026-12-15T15:03:04 EET" name="uiTestTeardown" finished-at="2026-12-15T15:03:04 EET" duration-ms="0" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- uiTestTeardown -->
        <test-method is-config="true" signature="testTeardown()[pri:0, instance:com.erp.tests.ui.DefectAttachmentsUiTest@7bab5898]" started-at="2026-12-15T15:03:04 EET" name="testTeardown" finished-at="2026-12-15T15:03:04 EET" duration-ms="0" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testTeardown -->
        <test-method is-config="true" signature="prepareSession(java.lang.reflect.Method)[pri:0, instance:com.erp.tests.ui.DefectAttachmentsUiTest@7bab5898]" started-at="2026-12-15T15:03:04 EET" name="prepareSession" finished-at="2026-12-15T15:03:04 EET" duration-ms="0" status="PASS">
          <params>
            <param index="0">
              <value>
                <![CDATA[public void com.erp.tests.ui.DefectAttachmentsUiTest.dragDropAllowsSixSmallFiles()]]>
              </value>
            </param>
          </params>
          <reporter-output>
          </reporter-output>
        </test-method> <!-- prepareSession -->
        <test-method signature="dragDropAllowsSixSmallFiles()[pri:0, instance:com.erp.tests.ui.DefectAttachmentsUiTest@7bab5898]" started-at="2026-12-15T15:03:04 EET" name="dragDropAllowsSixSmallFiles" finished-at="2026-12-15T15:03:05 EET" duration-ms="1550" status="FAIL">
          <exception class="org.assertj.core.error.AssertJMultipleFailuresError">
            <message>
              <![CDATA[
Multiple Failures (4 failures)
-- failure 1 --
expected: 6
 but was: 5
at DefectAttachmentsUiTest.lambda$dragDropAllowsSixSmallFiles$0(DefectAttachmentsUiTest.java:79)
-- failure 2 --
Expecting actual:
  "Цукерочка
Toggle Sidebar
DEV
Робочий простір
Завантаження…
Виробництво
Проєктне виробництво
Видати/Отримати
Генерація накладних
Логістика
Мої заявки на транспорт
Заявки на транспорт
Відстеження ресурсів
Замовлення
118
!
Завдання
Залишки
Майно
Персонал
Інвентаризація
Брак
Списання
Історія операцій
Мої посилки
Посилки до отримання
Виробничі плани
Точки вильоту
Експорт даних
Аналітика
Планування
Облік МО
Арсенал
Документарний облік
Словники
Техкарти
Локації/Організми
Ресурси
Словники Файти
3148
Доступ
def-att-d4a6e40f-loc_1797339768956_T3
Max dfdsfdsfs
Новий запис браку
РЕСУРС
Оберіть ресурс...
ТИП БРАКУ
Виробництво
Виробництво
Переміщення
Переміщення з підрозділів
Склад
ДАТА БРАКУ
КІЛЬКІСТЬ
ОПИС
Документи
акт-0.pdf
акт-1.pdf
акт-2.pdf
акт-3.pdf
акт-4.pdf
Додати файли
Разом: 0 МБ з 50 МБ
Можна додати не більше 5 файлів
Виробництво за 15.12.2026

Оберіть ресурс, щоб побачити виробничі записи

Скасувати
Зберегти"
to contain:
  "excess.pdf" 
at DefectAttachmentsUiTest.lambda$dragDropAllowsSixSmallFiles$0(DefectAttachmentsUiTest.java:80)
-- failure 3 --
Expecting actual:
  "Цукерочка
Toggle Sidebar
DEV
Робочий простір
Завантаження…
Виробництво
Проєктне виробництво
Видати/Отримати
Генерація накладних
Логістика
Мої заявки на транспорт
Заявки на транспорт
Відстеження ресурсів
Замовлення
118
!
Завдання
Залишки
Майно
Персонал
Інвентаризація
Брак
Списання
Історія операцій
Мої посилки
Посилки до отримання
Виробничі плани
Точки вильоту
Експорт даних
Аналітика
Планування
Облік МО
Арсенал
Документарний облік
Словники
Техкарти
Локації/Організми
Ресурси
Словники Файти
3148
Доступ
def-att-d4a6e40f-loc_1797339768956_T3
Max dfdsfdsfs
Новий запис браку
РЕСУРС
Оберіть ресурс...
ТИП БРАКУ
Виробництво
Виробництво
Переміщення
Переміщення з підрозділів
Склад
ДАТА БРАКУ
КІЛЬКІСТЬ
ОПИС
Документи
акт-0.pdf
акт-1.pdf
акт-2.pdf
акт-3.pdf
акт-4.pdf
Додати файли
Разом: 0 МБ з 50 МБ
Можна додати не більше 5 файлів
Виробництво за 15.12.2026

Оберіть ресурс, щоб побачити виробничі записи

Скасувати
Зберегти"
not to contain:
  "Можна додати не більше 5 файлів"
at DefectAttachmentsUiTest.lambda$dragDropAllowsSixSmallFiles$0(DefectAttachmentsUiTest.java:80)
-- failure 4 --
Expecting value to be true but was false
at DefectAttachmentsUiTest.lambda$dragDropAllowsSixSmallFiles$0(DefectAttachmentsUiTest.java:81)]]>
            </message>
            <full-stacktrace>
              <![CDATA[org.assertj.core.error.AssertJMultipleFailuresError: 
Multiple Failures (4 failures)
-- failure 1 --
expected: 6
 but was: 5
at DefectAttachmentsUiTest.lambda$dragDropAllowsSixSmallFiles$0(DefectAttachmentsUiTest.java:79)
-- failure 2 --
Expecting actual:
  "Цукерочка
Toggle Sidebar
DEV
Робочий простір
Завантаження…
Виробництво
Проєктне виробництво
Видати/Отримати
Генерація накладних
Логістика
Мої заявки на транспорт
Заявки на транспорт
Відстеження ресурсів
Замовлення
118
!
Завдання
Залишки
Майно
Персонал
Інвентаризація
Брак
Списання
Історія операцій
Мої посилки
Посилки до отримання
Виробничі плани
Точки вильоту
Експорт даних
Аналітика
Планування
Облік МО
Арсенал
Документарний облік
Словники
Техкарти
Локації/Організми
Ресурси
Словники Файти
3148
Доступ
def-att-d4a6e40f-loc_1797339768956_T3
Max dfdsfdsfs
Новий запис браку
РЕСУРС
Оберіть ресурс...
ТИП БРАКУ
Виробництво
Виробництво
Переміщення
Переміщення з підрозділів
Склад
ДАТА БРАКУ
КІЛЬКІСТЬ
ОПИС
Документи
акт-0.pdf
акт-1.pdf
акт-2.pdf
акт-3.pdf
акт-4.pdf
Додати файли
Разом: 0 МБ з 50 МБ
Можна додати не більше 5 файлів
Виробництво за 15.12.2026

Оберіть ресурс, щоб побачити виробничі записи

Скасувати
Зберегти"
to contain:
  "excess.pdf" 
at DefectAttachmentsUiTest.lambda$dragDropAllowsSixSmallFiles$0(DefectAttachmentsUiTest.java:80)
-- failure 3 --
Expecting actual:
  "Цукерочка
Toggle Sidebar
DEV
Робочий простір
Завантаження…
Виробництво
Проєктне виробництво
Видати/Отримати
Генерація накладних
Логістика
Мої заявки на транспорт
Заявки на транспорт
Відстеження ресурсів
Замовлення
118
!
Завдання
Залишки
Майно
Персонал
Інвентаризація
Брак
Списання
Історія операцій
Мої посилки
Посилки до отримання
Виробничі плани
Точки вильоту
Експорт даних
Аналітика
Планування
Облік МО
Арсенал
Документарний облік
Словники
Техкарти
Локації/Організми
Ресурси
Словники Файти
3148
Доступ
def-att-d4a6e40f-loc_1797339768956_T3
Max dfdsfdsfs
Новий запис браку
РЕСУРС
Оберіть ресурс...
ТИП БРАКУ
Виробництво
Виробництво
Переміщення
Переміщення з підрозділів
Склад
ДАТА БРАКУ
КІЛЬКІСТЬ
ОПИС
Документи
акт-0.pdf
акт-1.pdf
акт-2.pdf
акт-3.pdf
акт-4.pdf
Додати файли
Разом: 0 МБ з 50 МБ
Можна додати не більше 5 файлів
Виробництво за 15.12.2026

Оберіть ресурс, щоб побачити виробничі записи

Скасувати
Зберегти"
not to contain:
  "Можна додати не більше 5 файлів"
at DefectAttachmentsUiTest.lambda$dragDropAllowsSixSmallFiles$0(DefectAttachmentsUiTest.java:80)
-- failure 4 --
Expecting value to be true but was false
at DefectAttachmentsUiTest.lambda$dragDropAllowsSixSmallFiles$0(DefectAttachmentsUiTest.java:81)
at com.erp.tests.ui.DefectAttachmentsUiTest.dragDropAllowsSixSmallFiles(DefectAttachmentsUiTest.java:78)
at java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:104)
at java.base/java.lang.reflect.Method.invoke(Method.java:565)
at org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)
at org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:686)
at org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)
at org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)
at org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)
at org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)
at org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)
at org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)
at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
at org.testng.TestRunner.privateRun(TestRunner.java:739)
at org.testng.TestRunner.run(TestRunner.java:614)
at org.testng.SuiteRunner.runTest(SuiteRunner.java:421)
at org.testng.SuiteRunner.runSequentially(SuiteRunner.java:413)
at org.testng.SuiteRunner.privateRun(SuiteRunner.java:373)
at org.testng.SuiteRunner.run(SuiteRunner.java:312)
at org.testng.SuiteRunnerWorker.runSuite(SuiteRunnerWorker.java:52)
at org.testng.SuiteRunnerWorker.run(SuiteRunnerWorker.java:95)
at org.testng.TestNG.runSuitesSequentially(TestNG.java:1274)
at org.testng.TestNG.runSuitesLocally(TestNG.java:1208)
at org.testng.TestNG.runSuites(TestNG.java:1112)
at org.testng.TestNG.run(TestNG.java:1079)
at org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:155)
at org.apache.maven.surefire.testng.TestNGDirectoryTestSuite.executeMulti(TestNGDirectoryTestSuite.java:169)
at org.apache.maven.surefire.testng.TestNGDirectoryTestSuite.execute(TestNGDirectoryTestSuite.java:88)
at org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:137)
at org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)
at org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)
at org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)
at org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)
]]>
            </full-stacktrace>
          </exception> <!-- org.assertj.core.error.AssertJMultipleFailuresError -->
          <reporter-output>
          </reporter-output>
        </test-method> <!-- dragDropAllowsSixSmallFiles -->
        <test-method is-config="true" signature="uiTestTeardown()[pri:0, instance:com.erp.tests.ui.DefectAttachmentsUiTest@7bab5898]" started-at="2026-12-15T15:03:05 EET" name="uiTestTeardown" finished-at="2026-12-15T15:03:06 EET" duration-ms="4" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- uiTestTeardown -->
        <test-method is-config="true" signature="testTeardown()[pri:0, instance:com.erp.tests.ui.DefectAttachmentsUiTest@7bab5898]" started-at="2026-12-15T15:03:06 EET" name="testTeardown" finished-at="2026-12-15T15:03:06 EET" duration-ms="1" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testTeardown -->
        <test-method is-config="true" signature="testSetup()[pri:0, instance:com.erp.tests.ui.DefectAttachmentsUiTest@7bab5898]" started-at="2026-12-15T15:03:06 EET" name="testSetup" finished-at="2026-12-15T15:03:06 EET" duration-ms="80" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testSetup -->
        <test-method is-config="true" signature="prepareSession(java.lang.reflect.Method)[pri:0, instance:com.erp.tests.ui.DefectAttachmentsUiTest@7bab5898]" started-at="2026-12-15T15:03:06 EET" name="prepareSession" finished-at="2026-12-15T15:03:06 EET" duration-ms="12" status="PASS">
          <params>
            <param index="0">
              <value>
                <![CDATA[public void com.erp.tests.ui.DefectAttachmentsUiTest.editCanAddSixthStoredFile()]]>
              </value>
            </param>
          </params>
          <reporter-output>
          </reporter-output>
        </test-method> <!-- prepareSession -->
        <test-method signature="editCanAddSixthStoredFile()[pri:0, instance:com.erp.tests.ui.DefectAttachmentsUiTest@7bab5898]" started-at="2026-12-15T15:03:06 EET" name="editCanAddSixthStoredFile" finished-at="2026-12-15T15:03:13 EET" duration-ms="7067" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- editCanAddSixthStoredFile -->
        <test-method is-config="true" signature="uiTestTeardown()[pri:0, instance:com.erp.tests.ui.DefectAttachmentsUiTest@7bab5898]" started-at="2026-12-15T15:03:13 EET" name="uiTestTeardown" finished-at="2026-12-15T15:03:13 EET" duration-ms="1" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- uiTestTeardown -->
        <test-method is-config="true" signature="testTeardown()[pri:0, instance:com.erp.tests.ui.DefectAttachmentsUiTest@7bab5898]" started-at="2026-12-15T15:03:13 EET" name="testTeardown" finished-at="2026-12-15T15:03:13 EET" duration-ms="0" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testTeardown -->
        <test-method is-config="true" signature="testSetup()[pri:0, instance:com.erp.tests.ui.DefectAttachmentsUiTest@7bab5898]" started-at="2026-12-15T15:03:13 EET" name="testSetup" finished-at="2026-12-15T15:03:13 EET" duration-ms="82" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testSetup -->
        <test-method is-config="true" signature="prepareSession(java.lang.reflect.Method)[pri:0, instance:com.erp.tests.ui.DefectAttachmentsUiTest@7bab5898]" started-at="2026-12-15T15:03:13 EET" name="prepareSession" finished-at="2026-12-15T15:03:13 EET" duration-ms="10" status="PASS">
          <params>
            <param index="0">
              <value>
                <![CDATA[public void com.erp.tests.ui.DefectAttachmentsUiTest.emptyCounterAndLimitHintAreAlwaysVisible()]]>
              </value>
            </param>
          </params>
          <reporter-output>
          </reporter-output>
        </test-method> <!-- prepareSession -->
        <test-method signature="emptyCounterAndLimitHintAreAlwaysVisible()[pri:0, instance:com.erp.tests.ui.DefectAttachmentsUiTest@7bab5898]" started-at="2026-12-15T15:03:13 EET" name="emptyCounterAndLimitHintAreAlwaysVisible" finished-at="2026-12-15T15:03:14 EET" duration-ms="1519" status="FAIL">
          <exception class="org.assertj.core.error.AssertJMultipleFailuresError">
            <message>
              <![CDATA[
Multiple Failures (1 failure)
-- failure 1 --
Expecting actual:
  "[]"
to contain:
  ["50", "PDF", "JPG", "PNG", "XLSX"]
but could not find:
  ["50", "PDF", "JPG", "PNG", "XLSX"]
 
at DefectAttachmentsUiTest.lambda$emptyCounterAndLimitHintAreAlwaysVisible$0(DefectAttachmentsUiTest.java:50)]]>
            </message>
            <full-stacktrace>
              <![CDATA[org.assertj.core.error.AssertJMultipleFailuresError: 
Multiple Failures (1 failure)
-- failure 1 --
Expecting actual:
  "[]"
to contain:
  ["50", "PDF", "JPG", "PNG", "XLSX"]
but could not find:
  ["50", "PDF", "JPG", "PNG", "XLSX"]
 
at DefectAttachmentsUiTest.lambda$emptyCounterAndLimitHintAreAlwaysVisible$0(DefectAttachmentsUiTest.java:50)
at com.erp.tests.ui.DefectAttachmentsUiTest.lambda$emptyCounterAndLimitHintAreAlwaysVisible$0(DefectAttachmentsUiTest.java:51)
at io.qameta.allure.Allure.lambda$step$0(Allure.java:113)
at io.qameta.allure.Allure.lambda$step$1(Allure.java:127)
at io.qameta.allure.Allure.step(Allure.java:181)
at io.qameta.allure.Allure.step(Allure.java:125)
at io.qameta.allure.Allure.step(Allure.java:112)
at com.erp.tests.ui.DefectAttachmentsUiTest.emptyCounterAndLimitHintAreAlwaysVisible(DefectAttachmentsUiTest.java:42)
at java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:104)
at java.base/java.lang.reflect.Method.invoke(Method.java:565)
at org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)
at org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:686)
at org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)
at org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)
at org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)
at org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)
at org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)
at org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)
at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
at org.testng.TestRunner.privateRun(TestRunner.java:739)
at org.testng.TestRunner.run(TestRunner.java:614)
at org.testng.SuiteRunner.runTest(SuiteRunner.java:421)
at org.testng.SuiteRunner.runSequentially(SuiteRunner.java:413)
at org.testng.SuiteRunner.privateRun(SuiteRunner.java:373)
at org.testng.SuiteRunner.run(SuiteRunner.java:312)
at org.testng.SuiteRunnerWorker.runSuite(SuiteRunnerWorker.java:52)
at org.testng.SuiteRunnerWorker.run(SuiteRunnerWorker.java:95)
at org.testng.TestNG.runSuitesSequentially(TestNG.java:1274)
at org.testng.TestNG.runSuitesLocally(TestNG.java:1208)
at org.testng.TestNG.runSuites(TestNG.java:1112)
at org.testng.TestNG.run(TestNG.java:1079)
at org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:155)
at org.apache.maven.surefire.testng.TestNGDirectoryTestSuite.executeMulti(TestNGDirectoryTestSuite.java:169)
at org.apache.maven.surefire.testng.TestNGDirectoryTestSuite.execute(TestNGDirectoryTestSuite.java:88)
at org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:137)
at org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)
at org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)
at org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)
at org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)
]]>
            </full-stacktrace>
          </exception> <!-- org.assertj.core.error.AssertJMultipleFailuresError -->
          <reporter-output>
          </reporter-output>
        </test-method> <!-- emptyCounterAndLimitHintAreAlwaysVisible -->
        <test-method is-config="true" signature="uiTestTeardown()[pri:0, instance:com.erp.tests.ui.DefectAttachmentsUiTest@7bab5898]" started-at="2026-12-15T15:03:15 EET" name="uiTestTeardown" finished-at="2026-12-15T15:03:15 EET" duration-ms="4" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- uiTestTeardown -->
        <test-method is-config="true" signature="testTeardown()[pri:0, instance:com.erp.tests.ui.DefectAttachmentsUiTest@7bab5898]" started-at="2026-12-15T15:03:15 EET" name="testTeardown" finished-at="2026-12-15T15:03:15 EET" duration-ms="2" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testTeardown -->
        <test-method is-config="true" signature="testSetup()[pri:0, instance:com.erp.tests.ui.DefectAttachmentsUiTest@7bab5898]" started-at="2026-12-15T15:03:15 EET" name="testSetup" finished-at="2026-12-15T15:03:15 EET" duration-ms="79" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testSetup -->
        <test-method is-config="true" signature="prepareSession(java.lang.reflect.Method)[pri:0, instance:com.erp.tests.ui.DefectAttachmentsUiTest@7bab5898]" started-at="2026-12-15T15:03:15 EET" name="prepareSession" finished-at="2026-12-15T15:03:15 EET" duration-ms="10" status="PASS">
          <params>
            <param index="0">
              <value>
                <![CDATA[public void com.erp.tests.ui.DefectAttachmentsUiTest.multipleSelectionsAllowMoreThanFiveAndRemoval()]]>
              </value>
            </param>
          </params>
          <reporter-output>
          </reporter-output>
        </test-method> <!-- prepareSession -->
        <test-method signature="multipleSelectionsAllowMoreThanFiveAndRemoval()[pri:0, instance:com.erp.tests.ui.DefectAttachmentsUiTest@7bab5898]" started-at="2026-12-15T15:03:15 EET" name="multipleSelectionsAllowMoreThanFiveAndRemoval" finished-at="2026-12-15T15:03:17 EET" duration-ms="1963" status="FAIL">
          <exception class="org.assertj.core.error.AssertJMultipleFailuresError">
            <message>
              <![CDATA[
Multiple Failures (3 failures)
-- failure 1 --
expected: 6
 but was: 5
at DefectAttachmentsUiTest.multipleSelectionsAllowMoreThanFiveAndRemoval(DefectAttachmentsUiTest.java:62)
-- failure 2 --
Expecting value to be true but was false
at DefectAttachmentsUiTest.multipleSelectionsAllowMoreThanFiveAndRemoval(DefectAttachmentsUiTest.java:63)
-- failure 3 --
Expecting actual:
  "Цукерочка
Toggle Sidebar
DEV
Робочий простір
def-att-d4a6e40f-loc_1797339768956_T3
Виробництво
Проєктне виробництво
Видати/Отримати
Логістика
Мої заявки на транспорт
Заявки на транспорт
Відстеження ресурсів
Замовлення
118
Залишки
Майно
Персонал
Інвентаризація
Брак
Списання
Історія операцій
Мої посилки
Посилки до отримання
Виробничі плани
Експорт даних
Аналітика
Планування
Облік МО
Арсенал
Документарний облік
Словники
Техкарти
Локації/Організми
Ресурси
Словники Файти
3148
Доступ
def-att-d4a6e40f-loc_1797339768956_T3
Max dfdsfdsfs
Новий запис браку
РЕСУРС
Оберіть ресурс...
ТИП БРАКУ
Виробництво
Виробництво
Переміщення
Переміщення з підрозділів
Склад
ДАТА БРАКУ
КІЛЬКІСТЬ
ОПИС
Документи
акт-0.pdf
акт-1.pdf
third.pdf
fourth.pdf
fifth.pdf
Додати файли
Разом: 0 МБ з 50 МБ
Можна додати не більше 5 файлів
Виробництво за 15.12.2026

Оберіть ресурс, щоб побачити виробничі записи

Скасувати
Зберегти"
not to contain:
  "Можна додати не більше 5 файлів"
at DefectAttachmentsUiTest.multipleSelectionsAllowMoreThanFiveAndRemoval(DefectAttachmentsUiTest.java:64)]]>
            </message>
            <full-stacktrace>
              <![CDATA[org.assertj.core.error.AssertJMultipleFailuresError: 
Multiple Failures (3 failures)
-- failure 1 --
expected: 6
 but was: 5
at DefectAttachmentsUiTest.multipleSelectionsAllowMoreThanFiveAndRemoval(DefectAttachmentsUiTest.java:62)
-- failure 2 --
Expecting value to be true but was false
at DefectAttachmentsUiTest.multipleSelectionsAllowMoreThanFiveAndRemoval(DefectAttachmentsUiTest.java:63)
-- failure 3 --
Expecting actual:
  "Цукерочка
Toggle Sidebar
DEV
Робочий простір
def-att-d4a6e40f-loc_1797339768956_T3
Виробництво
Проєктне виробництво
Видати/Отримати
Логістика
Мої заявки на транспорт
Заявки на транспорт
Відстеження ресурсів
Замовлення
118
Залишки
Майно
Персонал
Інвентаризація
Брак
Списання
Історія операцій
Мої посилки
Посилки до отримання
Виробничі плани
Експорт даних
Аналітика
Планування
Облік МО
Арсенал
Документарний облік
Словники
Техкарти
Локації/Організми
Ресурси
Словники Файти
3148
Доступ
def-att-d4a6e40f-loc_1797339768956_T3
Max dfdsfdsfs
Новий запис браку
РЕСУРС
Оберіть ресурс...
ТИП БРАКУ
Виробництво
Виробництво
Переміщення
Переміщення з підрозділів
Склад
ДАТА БРАКУ
КІЛЬКІСТЬ
ОПИС
Документи
акт-0.pdf
акт-1.pdf
third.pdf
fourth.pdf
fifth.pdf
Додати файли
Разом: 0 МБ з 50 МБ
Можна додати не більше 5 файлів
Виробництво за 15.12.2026

Оберіть ресурс, щоб побачити виробничі записи

Скасувати
Зберегти"
not to contain:
  "Можна додати не більше 5 файлів"
at DefectAttachmentsUiTest.multipleSelectionsAllowMoreThanFiveAndRemoval(DefectAttachmentsUiTest.java:64)
at com.erp.tests.ui.DefectAttachmentsUiTest.multipleSelectionsAllowMoreThanFiveAndRemoval(DefectAttachmentsUiTest.java:69)
at java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:104)
at java.base/java.lang.reflect.Method.invoke(Method.java:565)
at org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)
at org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:686)
at org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)
at org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)
at org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)
at org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)
at org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)
at org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)
at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
at org.testng.TestRunner.privateRun(TestRunner.java:739)
at org.testng.TestRunner.run(TestRunner.java:614)
at org.testng.SuiteRunner.runTest(SuiteRunner.java:421)
at org.testng.SuiteRunner.runSequentially(SuiteRunner.java:413)
at org.testng.SuiteRunner.privateRun(SuiteRunner.java:373)
at org.testng.SuiteRunner.run(SuiteRunner.java:312)
at org.testng.SuiteRunnerWorker.runSuite(SuiteRunnerWorker.java:52)
at org.testng.SuiteRunnerWorker.run(SuiteRunnerWorker.java:95)
at org.testng.TestNG.runSuitesSequentially(TestNG.java:1274)
at org.testng.TestNG.runSuitesLocally(TestNG.java:1208)
at org.testng.TestNG.runSuites(TestNG.java:1112)
at org.testng.TestNG.run(TestNG.java:1079)
at org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:155)
at org.apache.maven.surefire.testng.TestNGDirectoryTestSuite.executeMulti(TestNGDirectoryTestSuite.java:169)
at org.apache.maven.surefire.testng.TestNGDirectoryTestSuite.execute(TestNGDirectoryTestSuite.java:88)
at org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:137)
at org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)
at org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)
at org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)
at org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)
]]>
            </full-stacktrace>
          </exception> <!-- org.assertj.core.error.AssertJMultipleFailuresError -->
          <reporter-output>
          </reporter-output>
        </test-method> <!-- multipleSelectionsAllowMoreThanFiveAndRemoval -->
        <test-method is-config="true" signature="uiTestTeardown()[pri:0, instance:com.erp.tests.ui.DefectAttachmentsUiTest@7bab5898]" started-at="2026-12-15T15:03:17 EET" name="uiTestTeardown" finished-at="2026-12-15T15:03:17 EET" duration-ms="4" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- uiTestTeardown -->
        <test-method is-config="true" signature="testTeardown()[pri:0, instance:com.erp.tests.ui.DefectAttachmentsUiTest@7bab5898]" started-at="2026-12-15T15:03:17 EET" name="testTeardown" finished-at="2026-12-15T15:03:17 EET" duration-ms="1" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testTeardown -->
        <test-method is-config="true" signature="testSetup()[pri:0, instance:com.erp.tests.ui.DefectAttachmentsUiTest@7bab5898]" started-at="2026-12-15T15:03:17 EET" name="testSetup" finished-at="2026-12-15T15:03:17 EET" duration-ms="75" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testSetup -->
        <test-method is-config="true" signature="prepareSession(java.lang.reflect.Method)[pri:0, instance:com.erp.tests.ui.DefectAttachmentsUiTest@7bab5898]" started-at="2026-12-15T15:03:17 EET" name="prepareSession" finished-at="2026-12-15T15:03:17 EET" duration-ms="10" status="PASS">
          <params>
            <param index="0">
              <value>
                <![CDATA[public void com.erp.tests.ui.DefectAttachmentsUiTest.overflowIsRedAndBlocksSaveUntilRemoved()]]>
              </value>
            </param>
          </params>
          <reporter-output>
          </reporter-output>
        </test-method> <!-- prepareSession -->
        <test-method signature="overflowIsRedAndBlocksSaveUntilRemoved()[pri:0, instance:com.erp.tests.ui.DefectAttachmentsUiTest@7bab5898]" started-at="2026-12-15T15:03:17 EET" name="overflowIsRedAndBlocksSaveUntilRemoved" finished-at="2026-12-15T15:03:19 EET" duration-ms="2421" status="FAIL">
          <exception class="org.assertj.core.error.AssertJMultipleFailuresError">
            <message>
              <![CDATA[
Multiple Failures (1 failure)
-- failure 1 --
Expecting actual:
  "Цукерочка
Toggle Sidebar
DEV
Робочий простір
def-att-d4a6e40f-loc_1797339768956_T3
Виробництво
Проєктне виробництво
Видати/Отримати
Логістика
Мої заявки на транспорт
Заявки на транспорт
Відстеження ресурсів
Замовлення
Залишки
Майно
Персонал
Інвентаризація
Брак
Списання
Історія операцій
Мої посилки
Посилки до отримання
Виробничі плани
Експорт даних
Аналітика
Планування
Облік МО
Арсенал
Документарний облік
Словники
Техкарти
Локації/Організми
Ресурси
Словники Файти
3148
Доступ
def-att-d4a6e40f-loc_1797339768956_T3
Max dfdsfdsfs
Редагування запису браку
РЕСУРС
ТИП БРАКУ
Склад
Виробництво
Переміщення
Переміщення з підрозділів
Склад
ДАТА БРАКУ
КІЛЬКІСТЬ

Залишок на складі: 97 шт

ОПИС
Документи
within.pdf
overflow.pdf
Додати файли
або перетягніть
Разом: 51 МБ з 50 МБ
Перевищено загальний розмір на 1 МБ.
Скасувати
Зберегти зміни"
to contain:
  ["Перевищено загальний розмір на 1 МБ. Приберіть частину файлів.",
    "Загальний розмір файлів більший за 50 МБ"]
but could not find:
  ["Перевищено загальний розмір на 1 МБ. Приберіть частину файлів.",
    "Загальний розмір файлів більший за 50 МБ"]
 
at DefectAttachmentsUiTest.overflowIsRedAndBlocksSaveUntilRemoved(DefectAttachmentsUiTest.java:104)]]>
            </message>
            <full-stacktrace>
              <![CDATA[org.assertj.core.error.AssertJMultipleFailuresError: 
Multiple Failures (1 failure)
-- failure 1 --
Expecting actual:
  "Цукерочка
Toggle Sidebar
DEV
Робочий простір
def-att-d4a6e40f-loc_1797339768956_T3
Виробництво
Проєктне виробництво
Видати/Отримати
Логістика
Мої заявки на транспорт
Заявки на транспорт
Відстеження ресурсів
Замовлення
Залишки
Майно
Персонал
Інвентаризація
Брак
Списання
Історія операцій
Мої посилки
Посилки до отримання
Виробничі плани
Експорт даних
Аналітика
Планування
Облік МО
Арсенал
Документарний облік
Словники
Техкарти
Локації/Організми
Ресурси
Словники Файти
3148
Доступ
def-att-d4a6e40f-loc_1797339768956_T3
Max dfdsfdsfs
Редагування запису браку
РЕСУРС
ТИП БРАКУ
Склад
Виробництво
Переміщення
Переміщення з підрозділів
Склад
ДАТА БРАКУ
КІЛЬКІСТЬ

Залишок на складі: 97 шт

ОПИС
Документи
within.pdf
overflow.pdf
Додати файли
або перетягніть
Разом: 51 МБ з 50 МБ
Перевищено загальний розмір на 1 МБ.
Скасувати
Зберегти зміни"
to contain:
  ["Перевищено загальний розмір на 1 МБ. Приберіть частину файлів.",
    "Загальний розмір файлів більший за 50 МБ"]
but could not find:
  ["Перевищено загальний розмір на 1 МБ. Приберіть частину файлів.",
    "Загальний розмір файлів більший за 50 МБ"]
 
at DefectAttachmentsUiTest.overflowIsRedAndBlocksSaveUntilRemoved(DefectAttachmentsUiTest.java:104)
at com.erp.tests.ui.DefectAttachmentsUiTest.overflowIsRedAndBlocksSaveUntilRemoved(DefectAttachmentsUiTest.java:113)
at java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:104)
at java.base/java.lang.reflect.Method.invoke(Method.java:565)
at org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)
at org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:686)
at org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)
at org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)
at org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)
at org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)
at org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)
at org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)
at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
at org.testng.TestRunner.privateRun(TestRunner.java:739)
at org.testng.TestRunner.run(TestRunner.java:614)
at org.testng.SuiteRunner.runTest(SuiteRunner.java:421)
at org.testng.SuiteRunner.runSequentially(SuiteRunner.java:413)
at org.testng.SuiteRunner.privateRun(SuiteRunner.java:373)
at org.testng.SuiteRunner.run(SuiteRunner.java:312)
at org.testng.SuiteRunnerWorker.runSuite(SuiteRunnerWorker.java:52)
at org.testng.SuiteRunnerWorker.run(SuiteRunnerWorker.java:95)
at org.testng.TestNG.runSuitesSequentially(TestNG.java:1274)
at org.testng.TestNG.runSuitesLocally(TestNG.java:1208)
at org.testng.TestNG.runSuites(TestNG.java:1112)
at org.testng.TestNG.run(TestNG.java:1079)
at org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:155)
at org.apache.maven.surefire.testng.TestNGDirectoryTestSuite.executeMulti(TestNGDirectoryTestSuite.java:169)
at org.apache.maven.surefire.testng.TestNGDirectoryTestSuite.execute(TestNGDirectoryTestSuite.java:88)
at org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:137)
at org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)
at org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)
at org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)
at org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)
]]>
            </full-stacktrace>
          </exception> <!-- org.assertj.core.error.AssertJMultipleFailuresError -->
          <reporter-output>
          </reporter-output>
        </test-method> <!-- overflowIsRedAndBlocksSaveUntilRemoved -->
        <test-method is-config="true" signature="uiTestTeardown()[pri:0, instance:com.erp.tests.ui.DefectAttachmentsUiTest@7bab5898]" started-at="2026-12-15T15:03:19 EET" name="uiTestTeardown" finished-at="2026-12-15T15:03:19 EET" duration-ms="4" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- uiTestTeardown -->
        <test-method is-config="true" signature="testTeardown()[pri:0, instance:com.erp.tests.ui.DefectAttachmentsUiTest@7bab5898]" started-at="2026-12-15T15:03:19 EET" name="testTeardown" finished-at="2026-12-15T15:03:19 EET" duration-ms="0" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testTeardown -->
        <test-method is-config="true" signature="testSetup()[pri:0, instance:com.erp.tests.ui.DefectAttachmentsUiTest@7bab5898]" started-at="2026-12-15T15:03:19 EET" name="testSetup" finished-at="2026-12-15T15:03:20 EET" duration-ms="116" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testSetup -->
        <test-method is-config="true" signature="prepareSession(java.lang.reflect.Method)[pri:0, instance:com.erp.tests.ui.DefectAttachmentsUiTest@7bab5898]" started-at="2026-12-15T15:03:20 EET" name="prepareSession" finished-at="2026-12-15T15:03:20 EET" duration-ms="19" status="PASS">
          <params>
            <param index="0">
              <value>
                <![CDATA[public void com.erp.tests.ui.DefectAttachmentsUiTest.unsupportedFilesAreNotAdded()]]>
              </value>
            </param>
          </params>
          <reporter-output>
          </reporter-output>
        </test-method> <!-- prepareSession -->
        <test-method signature="unsupportedFilesAreNotAdded()[pri:0, instance:com.erp.tests.ui.DefectAttachmentsUiTest@7bab5898]" started-at="2026-12-15T15:03:20 EET" name="unsupportedFilesAreNotAdded" finished-at="2026-12-15T15:03:21 EET" duration-ms="1619" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- unsupportedFilesAreNotAdded -->
        <test-method is-config="true" signature="uiTestTeardown()[pri:0, instance:com.erp.tests.ui.DefectAttachmentsUiTest@7bab5898]" started-at="2026-12-15T15:03:21 EET" name="uiTestTeardown" finished-at="2026-12-15T15:03:21 EET" duration-ms="4" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- uiTestTeardown -->
        <test-method is-config="true" signature="testTeardown()[pri:0, instance:com.erp.tests.ui.DefectAttachmentsUiTest@7bab5898]" started-at="2026-12-15T15:03:21 EET" name="testTeardown" finished-at="2026-12-15T15:03:21 EET" duration-ms="1" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testTeardown -->
        <test-method is-config="true" signature="cleanupAttachments()[pri:0, instance:com.erp.tests.ui.DefectAttachmentsUiTest@7bab5898]" started-at="2026-12-15T15:03:21 EET" name="cleanupAttachments" finished-at="2026-12-15T15:03:32 EET" duration-ms="10895" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- cleanupAttachments -->
        <test-method is-config="true" signature="classTeardown()[pri:0, instance:com.erp.tests.ui.DefectAttachmentsUiTest@7bab5898]" started-at="2026-12-15T15:03:32 EET" name="classTeardown" finished-at="2026-12-15T15:03:32 EET" duration-ms="4" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- classTeardown -->
      </class> <!-- com.erp.tests.ui.DefectAttachmentsUiTest -->
    </test> <!-- Surefire test -->
  </suite> <!-- Surefire suite -->
</testng-results>

```
