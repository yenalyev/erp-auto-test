```xml
<?xml version="1.0" encoding="UTF-8"?>
<testng-results ignored="0" total="23" passed="7" failed="16" skipped="0">
  <reporter-output>
  </reporter-output>
  <suite started-at="2026-12-15T14:04:52 EET" name="Defect attachments" finished-at="2026-12-15T14:12:15 EET" duration-ms="442413">
    <groups>
    </groups>
    <test started-at="2026-12-15T14:04:52 EET" name="Attachment API" finished-at="2026-12-15T14:11:14 EET" duration-ms="382088">
      <class name="com.erp.tests.functional.defect.DefectAttachmentsApiTest">
        <test-method is-config="true" signature="baseTestClassSetup()[pri:0, instance:com.erp.tests.functional.defect.DefectAttachmentsApiTest@629a9f26]" started-at="2026-12-15T14:04:52 EET" name="baseTestClassSetup" finished-at="2026-12-15T14:04:52 EET" duration-ms="8" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- baseTestClassSetup -->
        <test-method is-config="true" signature="prepareAttachments()[pri:0, instance:com.erp.tests.functional.defect.DefectAttachmentsApiTest@629a9f26]" started-at="2026-12-15T14:04:52 EET" name="prepareAttachments" finished-at="2026-12-15T14:05:12 EET" duration-ms="20166" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- prepareAttachments -->
        <test-method is-config="true" signature="testSetup()[pri:0, instance:com.erp.tests.functional.defect.DefectAttachmentsApiTest@629a9f26]" started-at="2026-12-15T14:05:13 EET" name="testSetup" finished-at="2026-12-15T14:05:13 EET" duration-ms="2" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testSetup -->
        <test-method signature="aggregateAboveFiftyIsRejectedAtomically()[pri:0, instance:com.erp.tests.functional.defect.DefectAttachmentsApiTest@629a9f26]" started-at="2026-12-15T14:05:13 EET" name="aggregateAboveFiftyIsRejectedAtomically" finished-at="2026-12-15T14:06:29 EET" duration-ms="75922" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- aggregateAboveFiftyIsRejectedAtomically -->
        <test-method is-config="true" signature="testTeardown()[pri:0, instance:com.erp.tests.functional.defect.DefectAttachmentsApiTest@629a9f26]" started-at="2026-12-15T14:06:29 EET" name="testTeardown" finished-at="2026-12-15T14:06:29 EET" duration-ms="2" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testTeardown -->
        <test-method is-config="true" signature="testSetup()[pri:0, instance:com.erp.tests.functional.defect.DefectAttachmentsApiTest@629a9f26]" started-at="2026-12-15T14:06:29 EET" name="testSetup" finished-at="2026-12-15T14:06:29 EET" duration-ms="0" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testSetup -->
        <test-method signature="concurrentAppendCannotExceedFive()[pri:0, instance:com.erp.tests.functional.defect.DefectAttachmentsApiTest@629a9f26]" started-at="2026-12-15T14:06:29 EET" name="concurrentAppendCannotExceedFive" finished-at="2026-12-15T14:06:30 EET" duration-ms="1665" status="FAIL">
          <exception class="java.lang.AssertionError">
            <message>
              <![CDATA[
Expected size: 5 but was: 6 in:
[{"name"="???-0.pdf", "url"="/defects/779/attachments/779-96389d03-72a2-4c63-b1bf-fae133d02b91.pdf"},
    {"name"="???-1.pdf", "url"="/defects/779/attachments/779-7e112f9b-c25c-4dcd-aa6f-845197059c1e.pdf"},
    {"name"="???-2.pdf", "url"="/defects/779/attachments/779-9f484ef6-1c1a-4e79-b1ef-edebbfc93a4b.pdf"},
    {"name"="???-3.pdf", "url"="/defects/779/attachments/779-efd566b5-3905-4786-8e9d-a1bae56def27.pdf"},
    {"name"="race-0.pdf", "url"="/defects/779/attachments/779-1ce29a22-62a0-435e-b04a-a3639dfc238e.pdf"},
    {"name"="race-1.pdf", "url"="/defects/779/attachments/779-25264a66-0653-4a8e-9951-1d70b86f5fd0.pdf"}]]]>
            </message>
            <full-stacktrace>
              <![CDATA[java.lang.AssertionError: 
Expected size: 5 but was: 6 in:
[{"name"="???-0.pdf", "url"="/defects/779/attachments/779-96389d03-72a2-4c63-b1bf-fae133d02b91.pdf"},
    {"name"="???-1.pdf", "url"="/defects/779/attachments/779-7e112f9b-c25c-4dcd-aa6f-845197059c1e.pdf"},
    {"name"="???-2.pdf", "url"="/defects/779/attachments/779-9f484ef6-1c1a-4e79-b1ef-edebbfc93a4b.pdf"},
    {"name"="???-3.pdf", "url"="/defects/779/attachments/779-efd566b5-3905-4786-8e9d-a1bae56def27.pdf"},
    {"name"="race-0.pdf", "url"="/defects/779/attachments/779-1ce29a22-62a0-435e-b04a-a3639dfc238e.pdf"},
    {"name"="race-1.pdf", "url"="/defects/779/attachments/779-25264a66-0653-4a8e-9951-1d70b86f5fd0.pdf"}]
at com.erp.tests.functional.defect.DefectAttachmentsApiTest.concurrentAppendCannotExceedFive(DefectAttachmentsApiTest.java:122)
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
at org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:308)
at org.apache.maven.surefire.testng.TestNGXmlTestSuite.execute(TestNGXmlTestSuite.java:71)
at org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:113)
at org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)
at org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)
at org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)
at org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)
]]>
            </full-stacktrace>
          </exception> <!-- java.lang.AssertionError -->
          <reporter-output>
          </reporter-output>
        </test-method> <!-- concurrentAppendCannotExceedFive -->
        <test-method is-config="true" signature="testTeardown()[pri:0, instance:com.erp.tests.functional.defect.DefectAttachmentsApiTest@629a9f26]" started-at="2026-12-15T14:06:30 EET" name="testTeardown" finished-at="2026-12-15T14:06:30 EET" duration-ms="2" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testTeardown -->
        <test-method is-config="true" signature="testSetup()[pri:0, instance:com.erp.tests.functional.defect.DefectAttachmentsApiTest@629a9f26]" started-at="2026-12-15T14:06:30 EET" name="testSetup" finished-at="2026-12-15T14:06:30 EET" duration-ms="1" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testSetup -->
        <test-method signature="editCanAppendWithoutChangingStockOrSibling()[pri:0, instance:com.erp.tests.functional.defect.DefectAttachmentsApiTest@629a9f26]" started-at="2026-12-15T14:06:30 EET" name="editCanAppendWithoutChangingStockOrSibling" finished-at="2026-12-15T14:06:32 EET" duration-ms="2091" status="FAIL">
          <exception class="org.opentest4j.AssertionFailedError">
            <message>
              <![CDATA[
Expecting actual:
  ["???-0.pdf", "added.pdf"]
to contain exactly (and in same order):
  ["акт-0.pdf", "added.pdf"]
but some elements were not found:
  ["акт-0.pdf"]
and others were not expected:
  ["???-0.pdf"]
]]>
            </message>
            <full-stacktrace>
              <![CDATA[org.opentest4j.AssertionFailedError: 
Expecting actual:
  ["???-0.pdf", "added.pdf"]
to contain exactly (and in same order):
  ["акт-0.pdf", "added.pdf"]
but some elements were not found:
  ["акт-0.pdf"]
and others were not expected:
  ["???-0.pdf"]

at com.erp.tests.functional.defect.DefectAttachmentsApiTest.editCanAppendWithoutChangingStockOrSibling(DefectAttachmentsApiTest.java:95)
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
at org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:308)
at org.apache.maven.surefire.testng.TestNGXmlTestSuite.execute(TestNGXmlTestSuite.java:71)
at org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:113)
at org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)
at org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)
at org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)
at org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)
]]>
            </full-stacktrace>
          </exception> <!-- org.opentest4j.AssertionFailedError -->
          <reporter-output>
          </reporter-output>
        </test-method> <!-- editCanAppendWithoutChangingStockOrSibling -->
        <test-method is-config="true" signature="testTeardown()[pri:0, instance:com.erp.tests.functional.defect.DefectAttachmentsApiTest@629a9f26]" started-at="2026-12-15T14:06:32 EET" name="testTeardown" finished-at="2026-12-15T14:06:32 EET" duration-ms="2" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testTeardown -->
        <test-method is-config="true" signature="testSetup()[pri:0, instance:com.erp.tests.functional.defect.DefectAttachmentsApiTest@629a9f26]" started-at="2026-12-15T14:06:32 EET" name="testSetup" finished-at="2026-12-15T14:06:32 EET" duration-ms="1" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testSetup -->
        <test-method signature="editIncludesExistingBytes()[pri:0, instance:com.erp.tests.functional.defect.DefectAttachmentsApiTest@629a9f26]" started-at="2026-12-15T14:06:32 EET" name="editIncludesExistingBytes" finished-at="2026-12-15T14:07:50 EET" duration-ms="77839" status="FAIL">
          <exception class="org.assertj.core.error.AssertJMultipleFailuresError">
            <message>
              <![CDATA[
Multiple Failures (3 failures)
-- failure 1 --
[{"id":782,"date":"2026-12-15","storage":{"id":16692,"name":"def-att-2f2f18dc-loc_1797336304649_T3"},"resource":{"id":18121,"name":"def-att-2f2f18dc_1797336306423_T3"},"resourceNonSeries":false,"description":"def-att-2f2f18dc","amount":1.0,"type":"STORAGE","relocationId":null,"productionProcessId":null,"sender":null,"isProduced":false,"defectBatches":[{"batchUuid":"450e4659-2886-43fb-8531-a525f886b579","batchNumber":"Партія невідомого походження","isProduced":false,"amount":1.0}],"writeOffAmount":0,"writeOffs":[],"attachments":[{"url":"/defects/782/attachments/782-2a514776-aa4f-44be-a6cd-d404e0c88d92.pdf","name":"stored.pdf"},{"url":"/defects/782/attachments/782-af959ff9-87d3-4c07-8690-035ed830fd97.pdf","name":"new.pdf"}]}] 
Expecting actual:
  200
to be in:
  [400, 413, 422]
at DefectAttachmentsApiTest.lambda$rejectUpdate$1(DefectAttachmentsApiTest.java:185)
-- failure 2 --
expected: "{"id":782,"date":"2026-12-15","storage":{"id":16692,"name":"def-att-2f2f18dc-loc_1797336304649_T3"},"resource":{"id":18121,"name":"def-att-2f2f18dc_1797336306423_T3"},"resourceNonSeries":false,"description":"def-att-2f2f18dc","amount":1.00000,"type":"STORAGE","relocationId":null,"productionProcessId":null,"sender":null,"isProduced":false,"defectBatches":[{"batchUuid":"450e4659-2886-43fb-8531-a525f886b579","batchNumber":"Партія невідомого походження","isProduced":false,"amount":1.00000}],"writeOffAmount":0,"writeOffs":[],"attachments":[{"url":"/defects/782/attachments/782-2a514776-aa4f-44be-a6cd-d404e0c88d92.pdf","name":"stored.pdf"}]}"
 but was: "{"id":782,"date":"2026-12-15","storage":{"id":16692,"name":"def-att-2f2f18dc-loc_1797336304649_T3"},"resource":{"id":18121,"name":"def-att-2f2f18dc_1797336306423_T3"},"resourceNonSeries":false,"description":"def-att-2f2f18dc","amount":1.00000,"type":"STORAGE","relocationId":null,"productionProcessId":null,"sender":null,"isProduced":false,"defectBatches":[{"batchUuid":"450e4659-2886-43fb-8531-a525f886b579","batchNumber":"Партія невідомого походження","isProduced":false,"amount":1.00000}],"writeOffAmount":0,"writeOffs":[],"attachments":[{"url":"/defects/782/attachments/782-2a514776-aa4f-44be-a6cd-d404e0c88d92.pdf","name":"stored.pdf"},{"url":"/defects/782/attachments/782-af959ff9-87d3-4c07-8690-035ed830fd97.pdf","name":"new.pdf"}]}"
at DefectAttachmentsApiTest.lambda$rejectUpdate$1(DefectAttachmentsApiTest.java:186)
-- failure 3 --
expected: "{"content":[{"id":23246,"resource":{"accountingReconciliations":null,"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":18121,"imagePath":null,"name":"def-att-2f2f18dc_1797336306423_T3","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"responsibleUnit":"NONE","unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-12-15T12:05:06.304034Z"},"amount":96.00000,"bookedAmount":0,"weight":0,"alertLimit":null,"version":11}],"page":{"size":500,"number":0,"totalElements":1,"totalPages":1}}"
 but was: "{"content":[{"id":23246,"resource":{"accountingReconciliations":null,"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":18121,"imagePath":null,"name":"def-att-2f2f18dc_1797336306423_T3","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"responsibleUnit":"NONE","unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-12-15T12:05:06.304034Z"},"amount":96.00000,"bookedAmount":0,"weight":0,"alertLimit":null,"version":13}],"page":{"size":500,"number":0,"totalElements":1,"totalPages":1}}"
at DefectAttachmentsApiTest.lambda$rejectUpdate$1(DefectAttachmentsApiTest.java:187)]]>
            </message>
            <full-stacktrace>
              <![CDATA[org.assertj.core.error.AssertJMultipleFailuresError: 
Multiple Failures (3 failures)
-- failure 1 --
[{"id":782,"date":"2026-12-15","storage":{"id":16692,"name":"def-att-2f2f18dc-loc_1797336304649_T3"},"resource":{"id":18121,"name":"def-att-2f2f18dc_1797336306423_T3"},"resourceNonSeries":false,"description":"def-att-2f2f18dc","amount":1.0,"type":"STORAGE","relocationId":null,"productionProcessId":null,"sender":null,"isProduced":false,"defectBatches":[{"batchUuid":"450e4659-2886-43fb-8531-a525f886b579","batchNumber":"Партія невідомого походження","isProduced":false,"amount":1.0}],"writeOffAmount":0,"writeOffs":[],"attachments":[{"url":"/defects/782/attachments/782-2a514776-aa4f-44be-a6cd-d404e0c88d92.pdf","name":"stored.pdf"},{"url":"/defects/782/attachments/782-af959ff9-87d3-4c07-8690-035ed830fd97.pdf","name":"new.pdf"}]}] 
Expecting actual:
  200
to be in:
  [400, 413, 422]
at DefectAttachmentsApiTest.lambda$rejectUpdate$1(DefectAttachmentsApiTest.java:185)
-- failure 2 --
expected: "{"id":782,"date":"2026-12-15","storage":{"id":16692,"name":"def-att-2f2f18dc-loc_1797336304649_T3"},"resource":{"id":18121,"name":"def-att-2f2f18dc_1797336306423_T3"},"resourceNonSeries":false,"description":"def-att-2f2f18dc","amount":1.00000,"type":"STORAGE","relocationId":null,"productionProcessId":null,"sender":null,"isProduced":false,"defectBatches":[{"batchUuid":"450e4659-2886-43fb-8531-a525f886b579","batchNumber":"Партія невідомого походження","isProduced":false,"amount":1.00000}],"writeOffAmount":0,"writeOffs":[],"attachments":[{"url":"/defects/782/attachments/782-2a514776-aa4f-44be-a6cd-d404e0c88d92.pdf","name":"stored.pdf"}]}"
 but was: "{"id":782,"date":"2026-12-15","storage":{"id":16692,"name":"def-att-2f2f18dc-loc_1797336304649_T3"},"resource":{"id":18121,"name":"def-att-2f2f18dc_1797336306423_T3"},"resourceNonSeries":false,"description":"def-att-2f2f18dc","amount":1.00000,"type":"STORAGE","relocationId":null,"productionProcessId":null,"sender":null,"isProduced":false,"defectBatches":[{"batchUuid":"450e4659-2886-43fb-8531-a525f886b579","batchNumber":"Партія невідомого походження","isProduced":false,"amount":1.00000}],"writeOffAmount":0,"writeOffs":[],"attachments":[{"url":"/defects/782/attachments/782-2a514776-aa4f-44be-a6cd-d404e0c88d92.pdf","name":"stored.pdf"},{"url":"/defects/782/attachments/782-af959ff9-87d3-4c07-8690-035ed830fd97.pdf","name":"new.pdf"}]}"
at DefectAttachmentsApiTest.lambda$rejectUpdate$1(DefectAttachmentsApiTest.java:186)
-- failure 3 --
expected: "{"content":[{"id":23246,"resource":{"accountingReconciliations":null,"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":18121,"imagePath":null,"name":"def-att-2f2f18dc_1797336306423_T3","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"responsibleUnit":"NONE","unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-12-15T12:05:06.304034Z"},"amount":96.00000,"bookedAmount":0,"weight":0,"alertLimit":null,"version":11}],"page":{"size":500,"number":0,"totalElements":1,"totalPages":1}}"
 but was: "{"content":[{"id":23246,"resource":{"accountingReconciliations":null,"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":18121,"imagePath":null,"name":"def-att-2f2f18dc_1797336306423_T3","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"responsibleUnit":"NONE","unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-12-15T12:05:06.304034Z"},"amount":96.00000,"bookedAmount":0,"weight":0,"alertLimit":null,"version":13}],"page":{"size":500,"number":0,"totalElements":1,"totalPages":1}}"
at DefectAttachmentsApiTest.lambda$rejectUpdate$1(DefectAttachmentsApiTest.java:187)
at com.erp.tests.functional.defect.DefectAttachmentsApiTest.lambda$rejectUpdate$0(DefectAttachmentsApiTest.java:184)
at io.qameta.allure.Allure.lambda$step$0(Allure.java:113)
at io.qameta.allure.Allure.lambda$step$1(Allure.java:127)
at io.qameta.allure.Allure.step(Allure.java:181)
at io.qameta.allure.Allure.step(Allure.java:125)
at io.qameta.allure.Allure.step(Allure.java:112)
at com.erp.tests.functional.defect.DefectAttachmentsApiTest.rejectUpdate(DefectAttachmentsApiTest.java:180)
at com.erp.tests.functional.defect.DefectAttachmentsApiTest.editIncludesExistingBytes(DefectAttachmentsApiTest.java:84)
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
at org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:308)
at org.apache.maven.surefire.testng.TestNGXmlTestSuite.execute(TestNGXmlTestSuite.java:71)
at org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:113)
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
        <test-method is-config="true" signature="testTeardown()[pri:0, instance:com.erp.tests.functional.defect.DefectAttachmentsApiTest@629a9f26]" started-at="2026-12-15T14:07:50 EET" name="testTeardown" finished-at="2026-12-15T14:07:50 EET" duration-ms="2" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testTeardown -->
        <test-method is-config="true" signature="testSetup()[pri:0, instance:com.erp.tests.functional.defect.DefectAttachmentsApiTest@629a9f26]" started-at="2026-12-15T14:07:50 EET" name="testSetup" finished-at="2026-12-15T14:07:50 EET" duration-ms="0" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testSetup -->
        <test-method signature="editIncludesExistingCount()[pri:0, instance:com.erp.tests.functional.defect.DefectAttachmentsApiTest@629a9f26]" started-at="2026-12-15T14:07:50 EET" name="editIncludesExistingCount" finished-at="2026-12-15T14:07:52 EET" duration-ms="2030" status="FAIL">
          <exception class="org.assertj.core.error.AssertJMultipleFailuresError">
            <message>
              <![CDATA[
Multiple Failures (3 failures)
-- failure 1 --
[{"id":783,"date":"2026-12-15","storage":{"id":16692,"name":"def-att-2f2f18dc-loc_1797336304649_T3"},"resource":{"id":18121,"name":"def-att-2f2f18dc_1797336306423_T3"},"resourceNonSeries":false,"description":"def-att-2f2f18dc","amount":1.0,"type":"STORAGE","relocationId":null,"productionProcessId":null,"sender":null,"isProduced":false,"defectBatches":[{"batchUuid":"450e4659-2886-43fb-8531-a525f886b579","batchNumber":"Партія невідомого походження","isProduced":false,"amount":1.0}],"writeOffAmount":0,"writeOffs":[],"attachments":[{"url":"/defects/783/attachments/783-83790864-ac35-4516-b39e-152f367eaf5f.pdf","name":"???-0.pdf"},{"url":"/defects/783/attachments/783-b2961539-ae1e-4a2d-b713-d6aaa5a4d210.pdf","name":"???-1.pdf"},{"url":"/defects/783/attachments/783-e3929d54-3c80-48cd-9b7d-8279ead54100.pdf","name":"???-2.pdf"},{"url":"/defects/783/attachments/783-6dfcf785-187c-44ef-9054-ade555b4374a.pdf","name":"???-3.pdf"},{"url":"/defects/783/attachments/783-cd04fcc9-ceff-4dc6-8b84-574ce2e3248b.pdf","name":"fifth.pdf"},{"url":"/defects/783/attachments/783-fdb0f8ee-5a20-4ec1-91c5-d06eca01aefe.pdf","name":"sixth.pdf"}]}] 
Expecting actual:
  200
to be in:
  [400, 413, 422]
at DefectAttachmentsApiTest.lambda$rejectUpdate$1(DefectAttachmentsApiTest.java:185)
-- failure 2 --
expected: "{"id":783,"date":"2026-12-15","storage":{"id":16692,"name":"def-att-2f2f18dc-loc_1797336304649_T3"},"resource":{"id":18121,"name":"def-att-2f2f18dc_1797336306423_T3"},"resourceNonSeries":false,"description":"def-att-2f2f18dc","amount":1.00000,"type":"STORAGE","relocationId":null,"productionProcessId":null,"sender":null,"isProduced":false,"defectBatches":[{"batchUuid":"450e4659-2886-43fb-8531-a525f886b579","batchNumber":"Партія невідомого походження","isProduced":false,"amount":1.00000}],"writeOffAmount":0,"writeOffs":[],"attachments":[{"url":"/defects/783/attachments/783-83790864-ac35-4516-b39e-152f367eaf5f.pdf","name":"???-0.pdf"},{"url":"/defects/783/attachments/783-b2961539-ae1e-4a2d-b713-d6aaa5a4d210.pdf","name":"???-1.pdf"},{"url":"/defects/783/attachments/783-e3929d54-3c80-48cd-9b7d-8279ead54100.pdf","name":"???-2.pdf"},{"url":"/defects/783/attachments/783-6dfcf785-187c-44ef-9054-ade555b4374a.pdf","name":"???-3.pdf"}]}"
 but was: "{"id":783,"date":"2026-12-15","storage":{"id":16692,"name":"def-att-2f2f18dc-loc_1797336304649_T3"},"resource":{"id":18121,"name":"def-att-2f2f18dc_1797336306423_T3"},"resourceNonSeries":false,"description":"def-att-2f2f18dc","amount":1.00000,"type":"STORAGE","relocationId":null,"productionProcessId":null,"sender":null,"isProduced":false,"defectBatches":[{"batchUuid":"450e4659-2886-43fb-8531-a525f886b579","batchNumber":"Партія невідомого походження","isProduced":false,"amount":1.00000}],"writeOffAmount":0,"writeOffs":[],"attachments":[{"url":"/defects/783/attachments/783-83790864-ac35-4516-b39e-152f367eaf5f.pdf","name":"???-0.pdf"},{"url":"/defects/783/attachments/783-b2961539-ae1e-4a2d-b713-d6aaa5a4d210.pdf","name":"???-1.pdf"},{"url":"/defects/783/attachments/783-e3929d54-3c80-48cd-9b7d-8279ead54100.pdf","name":"???-2.pdf"},{"url":"/defects/783/attachments/783-6dfcf785-187c-44ef-9054-ade555b4374a.pdf","name":"???-3.pdf"},{"url":"/defects/783/attachments/783-cd04fcc9-ceff-4dc6-8b84-574ce2e3248b.pdf","name":"fifth.pdf"},{"url":"/defects/783/attachments/783-fdb0f8ee-5a20-4ec1-91c5-d06eca01aefe.pdf","name":"sixth.pdf"}]}"
at DefectAttachmentsApiTest.lambda$rejectUpdate$1(DefectAttachmentsApiTest.java:186)
-- failure 3 --
expected: "{"content":[{"id":23246,"resource":{"accountingReconciliations":null,"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":18121,"imagePath":null,"name":"def-att-2f2f18dc_1797336306423_T3","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"responsibleUnit":"NONE","unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-12-15T12:05:06.304034Z"},"amount":95.00000,"bookedAmount":0,"weight":0,"alertLimit":null,"version":14}],"page":{"size":500,"number":0,"totalElements":1,"totalPages":1}}"
 but was: "{"content":[{"id":23246,"resource":{"accountingReconciliations":null,"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":18121,"imagePath":null,"name":"def-att-2f2f18dc_1797336306423_T3","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"responsibleUnit":"NONE","unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-12-15T12:05:06.304034Z"},"amount":95.00000,"bookedAmount":0,"weight":0,"alertLimit":null,"version":16}],"page":{"size":500,"number":0,"totalElements":1,"totalPages":1}}"
at DefectAttachmentsApiTest.lambda$rejectUpdate$1(DefectAttachmentsApiTest.java:187)]]>
            </message>
            <full-stacktrace>
              <![CDATA[org.assertj.core.error.AssertJMultipleFailuresError: 
Multiple Failures (3 failures)
-- failure 1 --
[{"id":783,"date":"2026-12-15","storage":{"id":16692,"name":"def-att-2f2f18dc-loc_1797336304649_T3"},"resource":{"id":18121,"name":"def-att-2f2f18dc_1797336306423_T3"},"resourceNonSeries":false,"description":"def-att-2f2f18dc","amount":1.0,"type":"STORAGE","relocationId":null,"productionProcessId":null,"sender":null,"isProduced":false,"defectBatches":[{"batchUuid":"450e4659-2886-43fb-8531-a525f886b579","batchNumber":"Партія невідомого походження","isProduced":false,"amount":1.0}],"writeOffAmount":0,"writeOffs":[],"attachments":[{"url":"/defects/783/attachments/783-83790864-ac35-4516-b39e-152f367eaf5f.pdf","name":"???-0.pdf"},{"url":"/defects/783/attachments/783-b2961539-ae1e-4a2d-b713-d6aaa5a4d210.pdf","name":"???-1.pdf"},{"url":"/defects/783/attachments/783-e3929d54-3c80-48cd-9b7d-8279ead54100.pdf","name":"???-2.pdf"},{"url":"/defects/783/attachments/783-6dfcf785-187c-44ef-9054-ade555b4374a.pdf","name":"???-3.pdf"},{"url":"/defects/783/attachments/783-cd04fcc9-ceff-4dc6-8b84-574ce2e3248b.pdf","name":"fifth.pdf"},{"url":"/defects/783/attachments/783-fdb0f8ee-5a20-4ec1-91c5-d06eca01aefe.pdf","name":"sixth.pdf"}]}] 
Expecting actual:
  200
to be in:
  [400, 413, 422]
at DefectAttachmentsApiTest.lambda$rejectUpdate$1(DefectAttachmentsApiTest.java:185)
-- failure 2 --
expected: "{"id":783,"date":"2026-12-15","storage":{"id":16692,"name":"def-att-2f2f18dc-loc_1797336304649_T3"},"resource":{"id":18121,"name":"def-att-2f2f18dc_1797336306423_T3"},"resourceNonSeries":false,"description":"def-att-2f2f18dc","amount":1.00000,"type":"STORAGE","relocationId":null,"productionProcessId":null,"sender":null,"isProduced":false,"defectBatches":[{"batchUuid":"450e4659-2886-43fb-8531-a525f886b579","batchNumber":"Партія невідомого походження","isProduced":false,"amount":1.00000}],"writeOffAmount":0,"writeOffs":[],"attachments":[{"url":"/defects/783/attachments/783-83790864-ac35-4516-b39e-152f367eaf5f.pdf","name":"???-0.pdf"},{"url":"/defects/783/attachments/783-b2961539-ae1e-4a2d-b713-d6aaa5a4d210.pdf","name":"???-1.pdf"},{"url":"/defects/783/attachments/783-e3929d54-3c80-48cd-9b7d-8279ead54100.pdf","name":"???-2.pdf"},{"url":"/defects/783/attachments/783-6dfcf785-187c-44ef-9054-ade555b4374a.pdf","name":"???-3.pdf"}]}"
 but was: "{"id":783,"date":"2026-12-15","storage":{"id":16692,"name":"def-att-2f2f18dc-loc_1797336304649_T3"},"resource":{"id":18121,"name":"def-att-2f2f18dc_1797336306423_T3"},"resourceNonSeries":false,"description":"def-att-2f2f18dc","amount":1.00000,"type":"STORAGE","relocationId":null,"productionProcessId":null,"sender":null,"isProduced":false,"defectBatches":[{"batchUuid":"450e4659-2886-43fb-8531-a525f886b579","batchNumber":"Партія невідомого походження","isProduced":false,"amount":1.00000}],"writeOffAmount":0,"writeOffs":[],"attachments":[{"url":"/defects/783/attachments/783-83790864-ac35-4516-b39e-152f367eaf5f.pdf","name":"???-0.pdf"},{"url":"/defects/783/attachments/783-b2961539-ae1e-4a2d-b713-d6aaa5a4d210.pdf","name":"???-1.pdf"},{"url":"/defects/783/attachments/783-e3929d54-3c80-48cd-9b7d-8279ead54100.pdf","name":"???-2.pdf"},{"url":"/defects/783/attachments/783-6dfcf785-187c-44ef-9054-ade555b4374a.pdf","name":"???-3.pdf"},{"url":"/defects/783/attachments/783-cd04fcc9-ceff-4dc6-8b84-574ce2e3248b.pdf","name":"fifth.pdf"},{"url":"/defects/783/attachments/783-fdb0f8ee-5a20-4ec1-91c5-d06eca01aefe.pdf","name":"sixth.pdf"}]}"
at DefectAttachmentsApiTest.lambda$rejectUpdate$1(DefectAttachmentsApiTest.java:186)
-- failure 3 --
expected: "{"content":[{"id":23246,"resource":{"accountingReconciliations":null,"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":18121,"imagePath":null,"name":"def-att-2f2f18dc_1797336306423_T3","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"responsibleUnit":"NONE","unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-12-15T12:05:06.304034Z"},"amount":95.00000,"bookedAmount":0,"weight":0,"alertLimit":null,"version":14}],"page":{"size":500,"number":0,"totalElements":1,"totalPages":1}}"
 but was: "{"content":[{"id":23246,"resource":{"accountingReconciliations":null,"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":18121,"imagePath":null,"name":"def-att-2f2f18dc_1797336306423_T3","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"responsibleUnit":"NONE","unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-12-15T12:05:06.304034Z"},"amount":95.00000,"bookedAmount":0,"weight":0,"alertLimit":null,"version":16}],"page":{"size":500,"number":0,"totalElements":1,"totalPages":1}}"
at DefectAttachmentsApiTest.lambda$rejectUpdate$1(DefectAttachmentsApiTest.java:187)
at com.erp.tests.functional.defect.DefectAttachmentsApiTest.lambda$rejectUpdate$0(DefectAttachmentsApiTest.java:184)
at io.qameta.allure.Allure.lambda$step$0(Allure.java:113)
at io.qameta.allure.Allure.lambda$step$1(Allure.java:127)
at io.qameta.allure.Allure.step(Allure.java:181)
at io.qameta.allure.Allure.step(Allure.java:125)
at io.qameta.allure.Allure.step(Allure.java:112)
at com.erp.tests.functional.defect.DefectAttachmentsApiTest.rejectUpdate(DefectAttachmentsApiTest.java:180)
at com.erp.tests.functional.defect.DefectAttachmentsApiTest.editIncludesExistingCount(DefectAttachmentsApiTest.java:77)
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
at org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:308)
at org.apache.maven.surefire.testng.TestNGXmlTestSuite.execute(TestNGXmlTestSuite.java:71)
at org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:113)
at org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)
at org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)
at org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)
at org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)
]]>
            </full-stacktrace>
          </exception> <!-- org.assertj.core.error.AssertJMultipleFailuresError -->
          <reporter-output>
          </reporter-output>
        </test-method> <!-- editIncludesExistingCount -->
        <test-method is-config="true" signature="testTeardown()[pri:0, instance:com.erp.tests.functional.defect.DefectAttachmentsApiTest@629a9f26]" started-at="2026-12-15T14:07:52 EET" name="testTeardown" finished-at="2026-12-15T14:07:52 EET" duration-ms="1" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testTeardown -->
        <test-method is-config="true" signature="testSetup()[pri:0, instance:com.erp.tests.functional.defect.DefectAttachmentsApiTest@629a9f26]" started-at="2026-12-15T14:07:52 EET" name="testSetup" finished-at="2026-12-15T14:07:52 EET" duration-ms="1" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testSetup -->
        <test-method signature="exactlyFiftyMiBOfFileContentIsAllowed()[pri:0, instance:com.erp.tests.functional.defect.DefectAttachmentsApiTest@629a9f26]" started-at="2026-12-15T14:07:52 EET" name="exactlyFiftyMiBOfFileContentIsAllowed" finished-at="2026-12-15T14:09:14 EET" duration-ms="81818" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- exactlyFiftyMiBOfFileContentIsAllowed -->
        <test-method is-config="true" signature="testTeardown()[pri:0, instance:com.erp.tests.functional.defect.DefectAttachmentsApiTest@629a9f26]" started-at="2026-12-15T14:09:14 EET" name="testTeardown" finished-at="2026-12-15T14:09:14 EET" duration-ms="1" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testTeardown -->
        <test-method is-config="true" signature="testSetup()[pri:0, instance:com.erp.tests.functional.defect.DefectAttachmentsApiTest@629a9f26]" started-at="2026-12-15T14:09:14 EET" name="testSetup" finished-at="2026-12-15T14:09:14 EET" duration-ms="1" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testSetup -->
        <test-method signature="fiveFilesPersistAndDownloadUnchanged()[pri:0, instance:com.erp.tests.functional.defect.DefectAttachmentsApiTest@629a9f26]" started-at="2026-12-15T14:09:14 EET" name="fiveFilesPersistAndDownloadUnchanged" finished-at="2026-12-15T14:09:15 EET" duration-ms="1131" status="FAIL">
          <exception class="org.opentest4j.AssertionFailedError">
            <message>
              <![CDATA[
Expecting actual:
  ["???-0.pdf", "???-1.pdf", "???-2.pdf", "???-3.pdf", "???-4.pdf"]
to contain exactly (and in same order):
  ["акт-0.pdf", "акт-1.pdf", "акт-2.pdf", "акт-3.pdf", "акт-4.pdf"]
but some elements were not found:
  ["акт-0.pdf", "акт-1.pdf", "акт-2.pdf", "акт-3.pdf", "акт-4.pdf"]
and others were not expected:
  ["???-0.pdf", "???-1.pdf", "???-2.pdf", "???-3.pdf", "???-4.pdf"]
]]>
            </message>
            <full-stacktrace>
              <![CDATA[org.opentest4j.AssertionFailedError: 
Expecting actual:
  ["???-0.pdf", "???-1.pdf", "???-2.pdf", "???-3.pdf", "???-4.pdf"]
to contain exactly (and in same order):
  ["акт-0.pdf", "акт-1.pdf", "акт-2.pdf", "акт-3.pdf", "акт-4.pdf"]
but some elements were not found:
  ["акт-0.pdf", "акт-1.pdf", "акт-2.pdf", "акт-3.pdf", "акт-4.pdf"]
and others were not expected:
  ["???-0.pdf", "???-1.pdf", "???-2.pdf", "???-3.pdf", "???-4.pdf"]

at com.erp.tests.functional.defect.DefectAttachmentsApiTest.lambda$fiveFilesPersistAndDownloadUnchanged$0(DefectAttachmentsApiTest.java:46)
at io.qameta.allure.Allure.lambda$step$0(Allure.java:113)
at io.qameta.allure.Allure.lambda$step$1(Allure.java:127)
at io.qameta.allure.Allure.step(Allure.java:181)
at io.qameta.allure.Allure.step(Allure.java:125)
at io.qameta.allure.Allure.step(Allure.java:112)
at com.erp.tests.functional.defect.DefectAttachmentsApiTest.fiveFilesPersistAndDownloadUnchanged(DefectAttachmentsApiTest.java:41)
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
at org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:308)
at org.apache.maven.surefire.testng.TestNGXmlTestSuite.execute(TestNGXmlTestSuite.java:71)
at org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:113)
at org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)
at org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)
at org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)
at org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)
]]>
            </full-stacktrace>
          </exception> <!-- org.opentest4j.AssertionFailedError -->
          <reporter-output>
          </reporter-output>
        </test-method> <!-- fiveFilesPersistAndDownloadUnchanged -->
        <test-method is-config="true" signature="testTeardown()[pri:0, instance:com.erp.tests.functional.defect.DefectAttachmentsApiTest@629a9f26]" started-at="2026-12-15T14:09:15 EET" name="testTeardown" finished-at="2026-12-15T14:09:15 EET" duration-ms="1" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testTeardown -->
        <test-method is-config="true" signature="testSetup()[pri:0, instance:com.erp.tests.functional.defect.DefectAttachmentsApiTest@629a9f26]" started-at="2026-12-15T14:09:15 EET" name="testSetup" finished-at="2026-12-15T14:09:15 EET" duration-ms="2" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testSetup -->
        <test-method signature="oneLargeFileHasNoSeparateLimit()[pri:0, instance:com.erp.tests.functional.defect.DefectAttachmentsApiTest@629a9f26]" started-at="2026-12-15T14:09:15 EET" name="oneLargeFileHasNoSeparateLimit" finished-at="2026-12-15T14:10:39 EET" duration-ms="84058" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- oneLargeFileHasNoSeparateLimit -->
        <test-method is-config="true" signature="testTeardown()[pri:0, instance:com.erp.tests.functional.defect.DefectAttachmentsApiTest@629a9f26]" started-at="2026-12-15T14:10:39 EET" name="testTeardown" finished-at="2026-12-15T14:10:39 EET" duration-ms="1" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testTeardown -->
        <test-method is-config="true" signature="testSetup()[pri:0, instance:com.erp.tests.functional.defect.DefectAttachmentsApiTest@629a9f26]" started-at="2026-12-15T14:10:39 EET" name="testSetup" finished-at="2026-12-15T14:10:39 EET" duration-ms="0" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testSetup -->
        <test-method signature="sixFilesAreRejectedAtomically()[pri:0, instance:com.erp.tests.functional.defect.DefectAttachmentsApiTest@629a9f26]" started-at="2026-12-15T14:10:39 EET" name="sixFilesAreRejectedAtomically" finished-at="2026-12-15T14:10:42 EET" duration-ms="2379" status="FAIL">
          <exception class="org.assertj.core.error.AssertJMultipleFailuresError">
            <message>
              <![CDATA[
Multiple Failures (3 failures)
-- failure 1 --
[{"id":787,"date":"2026-12-15","storage":{"id":16692,"name":null},"resource":{"id":18121,"name":null},"resourceNonSeries":false,"description":"def-att-2f2f18dc","amount":1.0,"type":"STORAGE","relocationId":null,"productionProcessId":null,"sender":null,"isProduced":false,"defectBatches":[{"batchUuid":"450e4659-2886-43fb-8531-a525f886b579","batchNumber":"Партія невідомого походження","isProduced":false,"amount":1.0}],"writeOffAmount":0,"writeOffs":[],"attachments":[{"url":"/defects/787/attachments/787-799ab00b-cb45-47ca-9917-db013525e54b.pdf","name":"???-0.pdf"},{"url":"/defects/787/attachments/787-111b53ab-ca6b-44ce-9fde-e1eb6c4117b8.pdf","name":"???-1.pdf"},{"url":"/defects/787/attachments/787-b752c1fa-8ebe-47b0-b395-9bf281836b25.pdf","name":"???-2.pdf"},{"url":"/defects/787/attachments/787-2ce17ca5-9ffd-439d-955c-7f51dde0f2c8.pdf","name":"???-3.pdf"},{"url":"/defects/787/attachments/787-46f30248-e983-4673-8d8a-86e773921942.pdf","name":"???-4.pdf"},{"url":"/defects/787/attachments/787-8ec18382-4d36-4ce9-859d-677eb9126902.pdf","name":"???-5.pdf"}]}] 
Expecting actual:
  200
to be in:
  [400, 413, 422]
at DefectAttachmentsApiTest.lambda$rejectCreate$1(DefectAttachmentsApiTest.java:171)
-- failure 2 --
expected: [786L, 785L, 784L, 783L, 782L, 781L, 780L, 779L]
 but was: [787L, 786L, 785L, 784L, 783L, 782L, 781L, 780L, 779L]
at DefectAttachmentsApiTest.lambda$rejectCreate$1(DefectAttachmentsApiTest.java:172)
-- failure 3 --
expected: "{"content":[{"id":23246,"resource":{"accountingReconciliations":null,"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":18121,"imagePath":null,"name":"def-att-2f2f18dc_1797336306423_T3","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"responsibleUnit":"NONE","unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-12-15T12:05:06.304034Z"},"amount":92.00000,"bookedAmount":0,"weight":0,"alertLimit":null,"version":19}],"page":{"size":500,"number":0,"totalElements":1,"totalPages":1}}"
 but was: "{"content":[{"id":23246,"resource":{"accountingReconciliations":null,"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":18121,"imagePath":null,"name":"def-att-2f2f18dc_1797336306423_T3","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"responsibleUnit":"NONE","unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-12-15T12:05:06.304034Z"},"amount":91.00000,"bookedAmount":0,"weight":0,"alertLimit":null,"version":20}],"page":{"size":500,"number":0,"totalElements":1,"totalPages":1}}"
at DefectAttachmentsApiTest.lambda$rejectCreate$1(DefectAttachmentsApiTest.java:173)]]>
            </message>
            <full-stacktrace>
              <![CDATA[org.assertj.core.error.AssertJMultipleFailuresError: 
Multiple Failures (3 failures)
-- failure 1 --
[{"id":787,"date":"2026-12-15","storage":{"id":16692,"name":null},"resource":{"id":18121,"name":null},"resourceNonSeries":false,"description":"def-att-2f2f18dc","amount":1.0,"type":"STORAGE","relocationId":null,"productionProcessId":null,"sender":null,"isProduced":false,"defectBatches":[{"batchUuid":"450e4659-2886-43fb-8531-a525f886b579","batchNumber":"Партія невідомого походження","isProduced":false,"amount":1.0}],"writeOffAmount":0,"writeOffs":[],"attachments":[{"url":"/defects/787/attachments/787-799ab00b-cb45-47ca-9917-db013525e54b.pdf","name":"???-0.pdf"},{"url":"/defects/787/attachments/787-111b53ab-ca6b-44ce-9fde-e1eb6c4117b8.pdf","name":"???-1.pdf"},{"url":"/defects/787/attachments/787-b752c1fa-8ebe-47b0-b395-9bf281836b25.pdf","name":"???-2.pdf"},{"url":"/defects/787/attachments/787-2ce17ca5-9ffd-439d-955c-7f51dde0f2c8.pdf","name":"???-3.pdf"},{"url":"/defects/787/attachments/787-46f30248-e983-4673-8d8a-86e773921942.pdf","name":"???-4.pdf"},{"url":"/defects/787/attachments/787-8ec18382-4d36-4ce9-859d-677eb9126902.pdf","name":"???-5.pdf"}]}] 
Expecting actual:
  200
to be in:
  [400, 413, 422]
at DefectAttachmentsApiTest.lambda$rejectCreate$1(DefectAttachmentsApiTest.java:171)
-- failure 2 --
expected: [786L, 785L, 784L, 783L, 782L, 781L, 780L, 779L]
 but was: [787L, 786L, 785L, 784L, 783L, 782L, 781L, 780L, 779L]
at DefectAttachmentsApiTest.lambda$rejectCreate$1(DefectAttachmentsApiTest.java:172)
-- failure 3 --
expected: "{"content":[{"id":23246,"resource":{"accountingReconciliations":null,"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":18121,"imagePath":null,"name":"def-att-2f2f18dc_1797336306423_T3","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"responsibleUnit":"NONE","unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-12-15T12:05:06.304034Z"},"amount":92.00000,"bookedAmount":0,"weight":0,"alertLimit":null,"version":19}],"page":{"size":500,"number":0,"totalElements":1,"totalPages":1}}"
 but was: "{"content":[{"id":23246,"resource":{"accountingReconciliations":null,"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":18121,"imagePath":null,"name":"def-att-2f2f18dc_1797336306423_T3","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"responsibleUnit":"NONE","unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-12-15T12:05:06.304034Z"},"amount":91.00000,"bookedAmount":0,"weight":0,"alertLimit":null,"version":20}],"page":{"size":500,"number":0,"totalElements":1,"totalPages":1}}"
at DefectAttachmentsApiTest.lambda$rejectCreate$1(DefectAttachmentsApiTest.java:173)
at com.erp.tests.functional.defect.DefectAttachmentsApiTest.lambda$rejectCreate$0(DefectAttachmentsApiTest.java:170)
at io.qameta.allure.Allure.lambda$step$0(Allure.java:113)
at io.qameta.allure.Allure.lambda$step$1(Allure.java:127)
at io.qameta.allure.Allure.step(Allure.java:181)
at io.qameta.allure.Allure.step(Allure.java:125)
at io.qameta.allure.Allure.step(Allure.java:112)
at com.erp.tests.functional.defect.DefectAttachmentsApiTest.rejectCreate(DefectAttachmentsApiTest.java:164)
at com.erp.tests.functional.defect.DefectAttachmentsApiTest.sixFilesAreRejectedAtomically(DefectAttachmentsApiTest.java:54)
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
at org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:308)
at org.apache.maven.surefire.testng.TestNGXmlTestSuite.execute(TestNGXmlTestSuite.java:71)
at org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:113)
at org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)
at org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)
at org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)
at org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)
]]>
            </full-stacktrace>
          </exception> <!-- org.assertj.core.error.AssertJMultipleFailuresError -->
          <reporter-output>
          </reporter-output>
        </test-method> <!-- sixFilesAreRejectedAtomically -->
        <test-method is-config="true" signature="testTeardown()[pri:0, instance:com.erp.tests.functional.defect.DefectAttachmentsApiTest@629a9f26]" started-at="2026-12-15T14:10:42 EET" name="testTeardown" finished-at="2026-12-15T14:10:42 EET" duration-ms="2" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testTeardown -->
        <test-method is-config="true" signature="testSetup()[pri:0, instance:com.erp.tests.functional.defect.DefectAttachmentsApiTest@629a9f26]" started-at="2026-12-15T14:10:42 EET" name="testSetup" finished-at="2026-12-15T14:10:42 EET" duration-ms="1" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testSetup -->
        <test-method signature="unrelatedLocationActorCannotReadOrAppendAttachments()[pri:0, instance:com.erp.tests.functional.defect.DefectAttachmentsApiTest@629a9f26]" started-at="2026-12-15T14:10:42 EET" name="unrelatedLocationActorCannotReadOrAppendAttachments" finished-at="2026-12-15T14:10:53 EET" duration-ms="11371" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- unrelatedLocationActorCannotReadOrAppendAttachments -->
        <test-method is-config="true" signature="testTeardown()[pri:0, instance:com.erp.tests.functional.defect.DefectAttachmentsApiTest@629a9f26]" started-at="2026-12-15T14:10:53 EET" name="testTeardown" finished-at="2026-12-15T14:10:53 EET" duration-ms="1" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testTeardown -->
        <test-method is-config="true" signature="testSetup()[pri:0, instance:com.erp.tests.functional.defect.DefectAttachmentsApiTest@629a9f26]" started-at="2026-12-15T14:10:53 EET" name="testSetup" finished-at="2026-12-15T14:10:53 EET" duration-ms="1" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testSetup -->
        <test-method signature="unsupportedFormatIsRejectedAtomically()[pri:0, instance:com.erp.tests.functional.defect.DefectAttachmentsApiTest@629a9f26]" started-at="2026-12-15T14:10:53 EET" name="unsupportedFormatIsRejectedAtomically" finished-at="2026-12-15T14:10:57 EET" duration-ms="3769" status="FAIL">
          <exception class="org.assertj.core.error.AssertJMultipleFailuresError">
            <message>
              <![CDATA[
Multiple Failures (3 failures)
-- failure 1 --
[{"id":789,"date":"2026-12-15","storage":{"id":16692,"name":null},"resource":{"id":18121,"name":null},"resourceNonSeries":false,"description":"def-att-2f2f18dc","amount":1.0,"type":"STORAGE","relocationId":null,"productionProcessId":null,"sender":null,"isProduced":false,"defectBatches":[{"batchUuid":"450e4659-2886-43fb-8531-a525f886b579","batchNumber":"Партія невідомого походження","isProduced":false,"amount":1.0}],"writeOffAmount":0,"writeOffs":[],"attachments":[{"url":"/defects/789/attachments/789-7002eddd-c792-4d40-8220-6a2263eb2652.xlsx","name":"unsupported.xlsx"}]}] 
Expecting actual:
  200
to be in:
  [400, 413, 422]
at DefectAttachmentsApiTest.lambda$rejectCreate$1(DefectAttachmentsApiTest.java:171)
-- failure 2 --
expected: [788L, 787L, 786L, 785L, 784L, 783L, 782L, 781L, 780L, 779L]
 but was: [789L, 788L, 787L, 786L, 785L, 784L, 783L, 782L, 781L, 780L, 779L]
at DefectAttachmentsApiTest.lambda$rejectCreate$1(DefectAttachmentsApiTest.java:172)
-- failure 3 --
expected: "{"content":[{"id":23246,"resource":{"accountingReconciliations":null,"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":18121,"imagePath":null,"name":"def-att-2f2f18dc_1797336306423_T3","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"responsibleUnit":"NONE","unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-12-15T12:05:06.304034Z"},"amount":90.00000,"bookedAmount":0,"weight":0,"alertLimit":null,"version":21}],"page":{"size":500,"number":0,"totalElements":1,"totalPages":1}}"
 but was: "{"content":[{"id":23246,"resource":{"accountingReconciliations":null,"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":18121,"imagePath":null,"name":"def-att-2f2f18dc_1797336306423_T3","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"responsibleUnit":"NONE","unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-12-15T12:05:06.304034Z"},"amount":89.00000,"bookedAmount":0,"weight":0,"alertLimit":null,"version":22}],"page":{"size":500,"number":0,"totalElements":1,"totalPages":1}}"
at DefectAttachmentsApiTest.lambda$rejectCreate$1(DefectAttachmentsApiTest.java:173)]]>
            </message>
            <full-stacktrace>
              <![CDATA[org.assertj.core.error.AssertJMultipleFailuresError: 
Multiple Failures (3 failures)
-- failure 1 --
[{"id":789,"date":"2026-12-15","storage":{"id":16692,"name":null},"resource":{"id":18121,"name":null},"resourceNonSeries":false,"description":"def-att-2f2f18dc","amount":1.0,"type":"STORAGE","relocationId":null,"productionProcessId":null,"sender":null,"isProduced":false,"defectBatches":[{"batchUuid":"450e4659-2886-43fb-8531-a525f886b579","batchNumber":"Партія невідомого походження","isProduced":false,"amount":1.0}],"writeOffAmount":0,"writeOffs":[],"attachments":[{"url":"/defects/789/attachments/789-7002eddd-c792-4d40-8220-6a2263eb2652.xlsx","name":"unsupported.xlsx"}]}] 
Expecting actual:
  200
to be in:
  [400, 413, 422]
at DefectAttachmentsApiTest.lambda$rejectCreate$1(DefectAttachmentsApiTest.java:171)
-- failure 2 --
expected: [788L, 787L, 786L, 785L, 784L, 783L, 782L, 781L, 780L, 779L]
 but was: [789L, 788L, 787L, 786L, 785L, 784L, 783L, 782L, 781L, 780L, 779L]
at DefectAttachmentsApiTest.lambda$rejectCreate$1(DefectAttachmentsApiTest.java:172)
-- failure 3 --
expected: "{"content":[{"id":23246,"resource":{"accountingReconciliations":null,"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":18121,"imagePath":null,"name":"def-att-2f2f18dc_1797336306423_T3","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"responsibleUnit":"NONE","unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-12-15T12:05:06.304034Z"},"amount":90.00000,"bookedAmount":0,"weight":0,"alertLimit":null,"version":21}],"page":{"size":500,"number":0,"totalElements":1,"totalPages":1}}"
 but was: "{"content":[{"id":23246,"resource":{"accountingReconciliations":null,"active":true,"assetCategory":"REGULAR","category":{"id":1,"name":"Ресурс"},"id":18121,"imagePath":null,"name":"def-att-2f2f18dc_1797336306423_T3","nonSeries":false,"notes":null,"properties":[],"resourceFaitaAlias":null,"responsibleUnit":"NONE","unit":{"id":1,"name":"штуки","shortName":"шт","active":true},"updatedAt":"2026-12-15T12:05:06.304034Z"},"amount":89.00000,"bookedAmount":0,"weight":0,"alertLimit":null,"version":22}],"page":{"size":500,"number":0,"totalElements":1,"totalPages":1}}"
at DefectAttachmentsApiTest.lambda$rejectCreate$1(DefectAttachmentsApiTest.java:173)
at com.erp.tests.functional.defect.DefectAttachmentsApiTest.lambda$rejectCreate$0(DefectAttachmentsApiTest.java:170)
at io.qameta.allure.Allure.lambda$step$0(Allure.java:113)
at io.qameta.allure.Allure.lambda$step$1(Allure.java:127)
at io.qameta.allure.Allure.step(Allure.java:181)
at io.qameta.allure.Allure.step(Allure.java:125)
at io.qameta.allure.Allure.step(Allure.java:112)
at com.erp.tests.functional.defect.DefectAttachmentsApiTest.rejectCreate(DefectAttachmentsApiTest.java:164)
at com.erp.tests.functional.defect.DefectAttachmentsApiTest.unsupportedFormatIsRejectedAtomically(DefectAttachmentsApiTest.java:68)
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
at org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:308)
at org.apache.maven.surefire.testng.TestNGXmlTestSuite.execute(TestNGXmlTestSuite.java:71)
at org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:113)
at org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)
at org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)
at org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)
at org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)
]]>
            </full-stacktrace>
          </exception> <!-- org.assertj.core.error.AssertJMultipleFailuresError -->
          <reporter-output>
          </reporter-output>
        </test-method> <!-- unsupportedFormatIsRejectedAtomically -->
        <test-method is-config="true" signature="testTeardown()[pri:0, instance:com.erp.tests.functional.defect.DefectAttachmentsApiTest@629a9f26]" started-at="2026-12-15T14:10:57 EET" name="testTeardown" finished-at="2026-12-15T14:10:57 EET" duration-ms="1" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testTeardown -->
        <test-method is-config="true" signature="cleanupAttachments()[pri:0, instance:com.erp.tests.functional.defect.DefectAttachmentsApiTest@629a9f26]" started-at="2026-12-15T14:10:57 EET" name="cleanupAttachments" finished-at="2026-12-15T14:11:14 EET" duration-ms="17427" status="FAIL">
          <exception class="java.lang.IllegalStateException">
            <message>
              <![CDATA[Attachment fixture cleanup incomplete]]>
            </message>
            <full-stacktrace>
              <![CDATA[java.lang.IllegalStateException: Attachment fixture cleanup incomplete
at com.erp.fixtures.DefectAttachmentFixture.cleanup(DefectAttachmentFixture.java:145)
at com.erp.tests.functional.defect.DefectAttachmentsApiTest.cleanupAttachments(DefectAttachmentsApiTest.java:34)
at java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:104)
at java.base/java.lang.reflect.Method.invoke(Method.java:565)
at org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)
at org.testng.internal.invokers.MethodInvocationHelper.invokeMethodConsideringTimeout(MethodInvocationHelper.java:71)
at org.testng.internal.invokers.ConfigInvoker.invokeConfigurationMethod(ConfigInvoker.java:400)
at org.testng.internal.invokers.ConfigInvoker.invokeConfigurations(ConfigInvoker.java:333)
at org.testng.internal.invokers.TestMethodWorker.invokeAfterClassConfigurations(TestMethodWorker.java:238)
at org.testng.internal.invokers.TestMethodWorker.invokeAfterClassMethods(TestMethodWorker.java:223)
at org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:137)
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
at org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:308)
at org.apache.maven.surefire.testng.TestNGXmlTestSuite.execute(TestNGXmlTestSuite.java:71)
at org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:113)
at org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)
at org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)
at org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)
at org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)
Suppressed: java.lang.AssertionError: 
Expecting actual:
  500
to be in:
  [400, 404]

at com.erp.fixtures.DefectAttachmentFixture.lambda$cleanup$1(DefectAttachmentFixture.java:132)
at com.erp.fixtures.DefectAttachmentFixture.attempt(DefectAttachmentFixture.java:151)
at com.erp.fixtures.DefectAttachmentFixture.cleanup(DefectAttachmentFixture.java:127)
... 30 more
Suppressed: java.lang.AssertionError: 
Expecting actual:
  500
to be in:
  [400, 404]

at com.erp.fixtures.DefectAttachmentFixture.lambda$cleanup$1(DefectAttachmentFixture.java:132)
at com.erp.fixtures.DefectAttachmentFixture.attempt(DefectAttachmentFixture.java:151)
at com.erp.fixtures.DefectAttachmentFixture.cleanup(DefectAttachmentFixture.java:127)
... 30 more
Suppressed: java.lang.AssertionError: 
Expecting actual:
  500
to be in:
  [400, 404]

at com.erp.fixtures.DefectAttachmentFixture.lambda$cleanup$1(DefectAttachmentFixture.java:132)
at com.erp.fixtures.DefectAttachmentFixture.attempt(DefectAttachmentFixture.java:151)
at com.erp.fixtures.DefectAttachmentFixture.cleanup(DefectAttachmentFixture.java:127)
... 30 more
Suppressed: java.lang.AssertionError: 
Expecting actual:
  500
to be in:
  [400, 404]

at com.erp.fixtures.DefectAttachmentFixture.lambda$cleanup$1(DefectAttachmentFixture.java:132)
at com.erp.fixtures.DefectAttachmentFixture.attempt(DefectAttachmentFixture.java:151)
at com.erp.fixtures.DefectAttachmentFixture.cleanup(DefectAttachmentFixture.java:127)
... 30 more
Suppressed: java.lang.AssertionError: 
Expecting actual:
  500
to be in:
  [400, 404]

at com.erp.fixtures.DefectAttachmentFixture.lambda$cleanup$1(DefectAttachmentFixture.java:132)
at com.erp.fixtures.DefectAttachmentFixture.attempt(DefectAttachmentFixture.java:151)
at com.erp.fixtures.DefectAttachmentFixture.cleanup(DefectAttachmentFixture.java:127)
... 30 more
Suppressed: java.lang.AssertionError: 
Expecting actual:
  500
to be in:
  [400, 404]

at com.erp.fixtures.DefectAttachmentFixture.lambda$cleanup$1(DefectAttachmentFixture.java:132)
at com.erp.fixtures.DefectAttachmentFixture.attempt(DefectAttachmentFixture.java:151)
at com.erp.fixtures.DefectAttachmentFixture.cleanup(DefectAttachmentFixture.java:127)
... 30 more
Suppressed: java.lang.AssertionError: 
Expecting actual:
  500
to be in:
  [400, 404]

at com.erp.fixtures.DefectAttachmentFixture.lambda$cleanup$1(DefectAttachmentFixture.java:132)
at com.erp.fixtures.DefectAttachmentFixture.attempt(DefectAttachmentFixture.java:151)
at com.erp.fixtures.DefectAttachmentFixture.cleanup(DefectAttachmentFixture.java:127)
... 30 more
Suppressed: java.lang.AssertionError: 
Expecting actual:
  500
to be in:
  [400, 404]

at com.erp.fixtures.DefectAttachmentFixture.lambda$cleanup$1(DefectAttachmentFixture.java:132)
at com.erp.fixtures.DefectAttachmentFixture.attempt(DefectAttachmentFixture.java:151)
at com.erp.fixtures.DefectAttachmentFixture.cleanup(DefectAttachmentFixture.java:127)
... 30 more
Suppressed: java.lang.AssertionError: 
Expecting actual:
  500
to be in:
  [400, 404]

at com.erp.fixtures.DefectAttachmentFixture.lambda$cleanup$1(DefectAttachmentFixture.java:132)
at com.erp.fixtures.DefectAttachmentFixture.attempt(DefectAttachmentFixture.java:151)
at com.erp.fixtures.DefectAttachmentFixture.cleanup(DefectAttachmentFixture.java:127)
... 30 more
Suppressed: java.lang.AssertionError: 
Expecting actual:
  500
to be in:
  [400, 404]

at com.erp.fixtures.DefectAttachmentFixture.lambda$cleanup$1(DefectAttachmentFixture.java:132)
at com.erp.fixtures.DefectAttachmentFixture.attempt(DefectAttachmentFixture.java:151)
at com.erp.fixtures.DefectAttachmentFixture.cleanup(DefectAttachmentFixture.java:127)
... 30 more
Suppressed: java.lang.AssertionError: 
Expecting actual:
  500
to be in:
  [400, 404]

at com.erp.fixtures.DefectAttachmentFixture.lambda$cleanup$1(DefectAttachmentFixture.java:132)
at com.erp.fixtures.DefectAttachmentFixture.attempt(DefectAttachmentFixture.java:151)
at com.erp.fixtures.DefectAttachmentFixture.cleanup(DefectAttachmentFixture.java:127)
... 30 more
]]>
            </full-stacktrace>
          </exception> <!-- java.lang.IllegalStateException -->
          <reporter-output>
          </reporter-output>
        </test-method> <!-- cleanupAttachments -->
        <test-method is-config="true" signature="classTeardown()[pri:0, instance:com.erp.tests.functional.defect.DefectAttachmentsApiTest@629a9f26]" started-at="2026-12-15T14:11:14 EET" name="classTeardown" finished-at="2026-12-15T14:11:14 EET" duration-ms="2" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- classTeardown -->
      </class> <!-- com.erp.tests.functional.defect.DefectAttachmentsApiTest -->
    </test> <!-- Attachment API -->
    <test started-at="2026-12-15T14:11:14 EET" name="Attachment UI" finished-at="2026-12-15T14:12:15 EET" duration-ms="60238">
      <class name="com.erp.tests.ui.DefectAttachmentsUiTest">
        <test-method is-config="true" signature="globalSetup()[pri:0, instance:com.erp.tests.ui.DefectAttachmentsUiTest@53747c4a]" started-at="2026-12-15T14:04:45 EET" name="globalSetup" finished-at="2026-12-15T14:04:52 EET" duration-ms="7653" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- globalSetup -->
        <test-method is-config="true" signature="baseTestClassSetup()[pri:0, instance:com.erp.tests.ui.DefectAttachmentsUiTest@53747c4a]" started-at="2026-12-15T14:11:14 EET" name="baseTestClassSetup" finished-at="2026-12-15T14:11:14 EET" duration-ms="6" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- baseTestClassSetup -->
        <test-method is-config="true" signature="prepareAttachments()[pri:0, instance:com.erp.tests.ui.DefectAttachmentsUiTest@53747c4a]" started-at="2026-12-15T14:11:14 EET" name="prepareAttachments" finished-at="2026-12-15T14:11:23 EET" duration-ms="8631" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- prepareAttachments -->
        <test-method is-config="true" signature="testSetup()[pri:0, instance:com.erp.tests.ui.DefectAttachmentsUiTest@53747c4a]" started-at="2026-12-15T14:11:23 EET" name="testSetup" finished-at="2026-12-15T14:11:23 EET" duration-ms="86" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testSetup -->
        <test-method is-config="true" signature="prepareSession()[pri:0, instance:com.erp.tests.ui.DefectAttachmentsUiTest@53747c4a]" started-at="2026-12-15T14:11:23 EET" name="prepareSession" finished-at="2026-12-15T14:11:23 EET" duration-ms="16" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- prepareSession -->
        <test-method signature="badgesShowTypeAndFullNameWithoutProgress()[pri:0, instance:com.erp.tests.ui.DefectAttachmentsUiTest@53747c4a]" started-at="2026-12-15T14:11:23 EET" name="badgesShowTypeAndFullNameWithoutProgress" finished-at="2026-12-15T14:11:26 EET" duration-ms="2611" status="FAIL">
          <exception class="org.assertj.core.error.AssertJMultipleFailuresError">
            <message>
              <![CDATA[
Multiple Failures (1 failure)
-- failure 1 --
Expecting actual:
  "дуже-довга-назва-документа-для-перевірки-обрізання-дуже-довга-назва-документа-для-перевірки-обрізання-.pdf"
to contain:
  "PDF" 
at DefectAttachmentsUiTest.lambda$badgesShowTypeAndFullNameWithoutProgress$0(DefectAttachmentsUiTest.java:187)]]>
            </message>
            <full-stacktrace>
              <![CDATA[org.assertj.core.error.AssertJMultipleFailuresError: 
Multiple Failures (1 failure)
-- failure 1 --
Expecting actual:
  "дуже-довга-назва-документа-для-перевірки-обрізання-дуже-довга-назва-документа-для-перевірки-обрізання-.pdf"
to contain:
  "PDF" 
at DefectAttachmentsUiTest.lambda$badgesShowTypeAndFullNameWithoutProgress$0(DefectAttachmentsUiTest.java:187)
at com.erp.tests.ui.DefectAttachmentsUiTest.badgesShowTypeAndFullNameWithoutProgress(DefectAttachmentsUiTest.java:185)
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
at org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:308)
at org.apache.maven.surefire.testng.TestNGXmlTestSuite.execute(TestNGXmlTestSuite.java:71)
at org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:113)
at org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)
at org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)
at org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)
at org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)
]]>
            </full-stacktrace>
          </exception> <!-- org.assertj.core.error.AssertJMultipleFailuresError -->
          <reporter-output>
          </reporter-output>
        </test-method> <!-- badgesShowTypeAndFullNameWithoutProgress -->
        <test-method is-config="true" signature="uiTestTeardown()[pri:0, instance:com.erp.tests.ui.DefectAttachmentsUiTest@53747c4a]" started-at="2026-12-15T14:11:26 EET" name="uiTestTeardown" finished-at="2026-12-15T14:11:26 EET" duration-ms="8" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- uiTestTeardown -->
        <test-method is-config="true" signature="testTeardown()[pri:0, instance:com.erp.tests.ui.DefectAttachmentsUiTest@53747c4a]" started-at="2026-12-15T14:11:26 EET" name="testTeardown" finished-at="2026-12-15T14:11:26 EET" duration-ms="2" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testTeardown -->
        <test-method is-config="true" signature="testSetup()[pri:0, instance:com.erp.tests.ui.DefectAttachmentsUiTest@53747c4a]" started-at="2026-12-15T14:11:26 EET" name="testSetup" finished-at="2026-12-15T14:11:26 EET" duration-ms="87" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testSetup -->
        <test-method is-config="true" signature="prepareSession()[pri:0, instance:com.erp.tests.ui.DefectAttachmentsUiTest@53747c4a]" started-at="2026-12-15T14:11:26 EET" name="prepareSession" finished-at="2026-12-15T14:11:26 EET" duration-ms="16" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- prepareSession -->
        <test-method signature="createThroughUiPersistsAllSupportedTypes()[pri:0, instance:com.erp.tests.ui.DefectAttachmentsUiTest@53747c4a]" started-at="2026-12-15T14:11:26 EET" name="createThroughUiPersistsAllSupportedTypes" finished-at="2026-12-15T14:11:31 EET" duration-ms="5352" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- createThroughUiPersistsAllSupportedTypes -->
        <test-method is-config="true" signature="uiTestTeardown()[pri:0, instance:com.erp.tests.ui.DefectAttachmentsUiTest@53747c4a]" started-at="2026-12-15T14:11:32 EET" name="uiTestTeardown" finished-at="2026-12-15T14:11:32 EET" duration-ms="10" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- uiTestTeardown -->
        <test-method is-config="true" signature="testTeardown()[pri:0, instance:com.erp.tests.ui.DefectAttachmentsUiTest@53747c4a]" started-at="2026-12-15T14:11:32 EET" name="testTeardown" finished-at="2026-12-15T14:11:32 EET" duration-ms="1" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testTeardown -->
        <test-method is-config="true" signature="testSetup()[pri:0, instance:com.erp.tests.ui.DefectAttachmentsUiTest@53747c4a]" started-at="2026-12-15T14:11:32 EET" name="testSetup" finished-at="2026-12-15T14:11:32 EET" duration-ms="144" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testSetup -->
        <test-method is-config="true" signature="prepareSession()[pri:0, instance:com.erp.tests.ui.DefectAttachmentsUiTest@53747c4a]" started-at="2026-12-15T14:11:32 EET" name="prepareSession" finished-at="2026-12-15T14:11:32 EET" duration-ms="20" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- prepareSession -->
        <test-method signature="dragDropHonorsCapacity()[pri:0, instance:com.erp.tests.ui.DefectAttachmentsUiTest@53747c4a]" started-at="2026-12-15T14:11:32 EET" name="dragDropHonorsCapacity" finished-at="2026-12-15T14:11:34 EET" duration-ms="1763" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- dragDropHonorsCapacity -->
        <test-method is-config="true" signature="uiTestTeardown()[pri:0, instance:com.erp.tests.ui.DefectAttachmentsUiTest@53747c4a]" started-at="2026-12-15T14:11:34 EET" name="uiTestTeardown" finished-at="2026-12-15T14:11:34 EET" duration-ms="5" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- uiTestTeardown -->
        <test-method is-config="true" signature="testTeardown()[pri:0, instance:com.erp.tests.ui.DefectAttachmentsUiTest@53747c4a]" started-at="2026-12-15T14:11:34 EET" name="testTeardown" finished-at="2026-12-15T14:11:34 EET" duration-ms="1" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testTeardown -->
        <test-method is-config="true" signature="testSetup()[pri:0, instance:com.erp.tests.ui.DefectAttachmentsUiTest@53747c4a]" started-at="2026-12-15T14:11:34 EET" name="testSetup" finished-at="2026-12-15T14:11:34 EET" duration-ms="108" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testSetup -->
        <test-method is-config="true" signature="prepareSession()[pri:0, instance:com.erp.tests.ui.DefectAttachmentsUiTest@53747c4a]" started-at="2026-12-15T14:11:34 EET" name="prepareSession" finished-at="2026-12-15T14:11:34 EET" duration-ms="15" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- prepareSession -->
        <test-method signature="editCanRemoveStoredAttachmentAndAddAnother()[pri:0, instance:com.erp.tests.ui.DefectAttachmentsUiTest@53747c4a]" started-at="2026-12-15T14:11:34 EET" name="editCanRemoveStoredAttachmentAndAddAnother" finished-at="2026-12-15T14:11:42 EET" duration-ms="7786" status="FAIL">
          <exception class="org.opentest4j.AssertionFailedError">
            <message>
              <![CDATA[Locator expected to be visible
Call log:
  - Locator.expect with timeout 5000ms
  - waiting for getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Прибрати акт-0.pdf").setExact(true))]]>
            </message>
            <full-stacktrace>
              <![CDATA[org.opentest4j.AssertionFailedError: Locator expected to be visible
Call log:
  - Locator.expect with timeout 5000ms
  - waiting for getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Прибрати акт-0.pdf").setExact(true))
at com.microsoft.playwright.impl.AssertionsBase.expectImpl(AssertionsBase.java:69)
at com.microsoft.playwright.impl.AssertionsBase.expectImpl(AssertionsBase.java:50)
at com.microsoft.playwright.impl.LocatorAssertionsImpl.expectTrue(LocatorAssertionsImpl.java:445)
at com.microsoft.playwright.impl.LocatorAssertionsImpl.isVisible(LocatorAssertionsImpl.java:440)
at com.microsoft.playwright.assertions.LocatorAssertions.isVisible(LocatorAssertions.java:830)
at com.erp.tests.ui.DefectAttachmentsUiTest.editCanRemoveStoredAttachmentAndAddAnother(DefectAttachmentsUiTest.java:222)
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
at org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:308)
at org.apache.maven.surefire.testng.TestNGXmlTestSuite.execute(TestNGXmlTestSuite.java:71)
at org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:113)
at org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)
at org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)
at org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)
at org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)
]]>
            </full-stacktrace>
          </exception> <!-- org.opentest4j.AssertionFailedError -->
          <reporter-output>
          </reporter-output>
        </test-method> <!-- editCanRemoveStoredAttachmentAndAddAnother -->
        <test-method is-config="true" signature="uiTestTeardown()[pri:0, instance:com.erp.tests.ui.DefectAttachmentsUiTest@53747c4a]" started-at="2026-12-15T14:11:42 EET" name="uiTestTeardown" finished-at="2026-12-15T14:11:42 EET" duration-ms="5" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- uiTestTeardown -->
        <test-method is-config="true" signature="testTeardown()[pri:0, instance:com.erp.tests.ui.DefectAttachmentsUiTest@53747c4a]" started-at="2026-12-15T14:11:42 EET" name="testTeardown" finished-at="2026-12-15T14:11:42 EET" duration-ms="1" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testTeardown -->
        <test-method is-config="true" signature="testSetup()[pri:0, instance:com.erp.tests.ui.DefectAttachmentsUiTest@53747c4a]" started-at="2026-12-15T14:11:42 EET" name="testSetup" finished-at="2026-12-15T14:11:42 EET" duration-ms="99" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testSetup -->
        <test-method is-config="true" signature="prepareSession()[pri:0, instance:com.erp.tests.ui.DefectAttachmentsUiTest@53747c4a]" started-at="2026-12-15T14:11:42 EET" name="prepareSession" finished-at="2026-12-15T14:11:42 EET" duration-ms="12" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- prepareSession -->
        <test-method signature="editCountsStoredFilesTowardCapacity()[pri:0, instance:com.erp.tests.ui.DefectAttachmentsUiTest@53747c4a]" started-at="2026-12-15T14:11:42 EET" name="editCountsStoredFilesTowardCapacity" finished-at="2026-12-15T14:11:45 EET" duration-ms="2759" status="FAIL">
          <exception class="org.assertj.core.error.AssertJMultipleFailuresError">
            <message>
              <![CDATA[
Multiple Failures (2 failures)
-- failure 1 --
Expecting value to be true but was false
at DefectAttachmentsUiTest.lambda$editCountsStoredFilesTowardCapacity$0(DefectAttachmentsUiTest.java:212)
-- failure 2 --
Expecting actual:
  "Цукерочка
Toggle Sidebar
DEV
Робочий простір
def-att-0dfdb670-loc_1797336676051_T3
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
def-att-0dfdb670-loc_1797336676051_T3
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
ЗБЕРЕЖЕНІ ВКЛАДЕННЯ
???-0.pdf
???-1.pdf
???-2.pdf
???-3.pdf
???-4.pdf
Документи
Додати файли
або перетягніть
Разом: 0 МБ з 50 МБ
Скасувати
Зберегти зміни"
to contain:
  "Файлів: 5 з 5" 
at DefectAttachmentsUiTest.lambda$editCountsStoredFilesTowardCapacity$0(DefectAttachmentsUiTest.java:213)]]>
            </message>
            <full-stacktrace>
              <![CDATA[org.assertj.core.error.AssertJMultipleFailuresError: 
Multiple Failures (2 failures)
-- failure 1 --
Expecting value to be true but was false
at DefectAttachmentsUiTest.lambda$editCountsStoredFilesTowardCapacity$0(DefectAttachmentsUiTest.java:212)
-- failure 2 --
Expecting actual:
  "Цукерочка
Toggle Sidebar
DEV
Робочий простір
def-att-0dfdb670-loc_1797336676051_T3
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
def-att-0dfdb670-loc_1797336676051_T3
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
ЗБЕРЕЖЕНІ ВКЛАДЕННЯ
???-0.pdf
???-1.pdf
???-2.pdf
???-3.pdf
???-4.pdf
Документи
Додати файли
або перетягніть
Разом: 0 МБ з 50 МБ
Скасувати
Зберегти зміни"
to contain:
  "Файлів: 5 з 5" 
at DefectAttachmentsUiTest.lambda$editCountsStoredFilesTowardCapacity$0(DefectAttachmentsUiTest.java:213)
at com.erp.tests.ui.DefectAttachmentsUiTest.editCountsStoredFilesTowardCapacity(DefectAttachmentsUiTest.java:211)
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
at org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:308)
at org.apache.maven.surefire.testng.TestNGXmlTestSuite.execute(TestNGXmlTestSuite.java:71)
at org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:113)
at org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)
at org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)
at org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)
at org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)
]]>
            </full-stacktrace>
          </exception> <!-- org.assertj.core.error.AssertJMultipleFailuresError -->
          <reporter-output>
          </reporter-output>
        </test-method> <!-- editCountsStoredFilesTowardCapacity -->
        <test-method is-config="true" signature="uiTestTeardown()[pri:0, instance:com.erp.tests.ui.DefectAttachmentsUiTest@53747c4a]" started-at="2026-12-15T14:11:45 EET" name="uiTestTeardown" finished-at="2026-12-15T14:11:45 EET" duration-ms="5" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- uiTestTeardown -->
        <test-method is-config="true" signature="testTeardown()[pri:0, instance:com.erp.tests.ui.DefectAttachmentsUiTest@53747c4a]" started-at="2026-12-15T14:11:45 EET" name="testTeardown" finished-at="2026-12-15T14:11:45 EET" duration-ms="1" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testTeardown -->
        <test-method is-config="true" signature="testSetup()[pri:0, instance:com.erp.tests.ui.DefectAttachmentsUiTest@53747c4a]" started-at="2026-12-15T14:11:45 EET" name="testSetup" finished-at="2026-12-15T14:11:45 EET" duration-ms="99" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testSetup -->
        <test-method is-config="true" signature="prepareSession()[pri:0, instance:com.erp.tests.ui.DefectAttachmentsUiTest@53747c4a]" started-at="2026-12-15T14:11:45 EET" name="prepareSession" finished-at="2026-12-15T14:11:45 EET" duration-ms="13" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- prepareSession -->
        <test-method signature="emptyCounterAndLimitHintAreAlwaysVisible()[pri:0, instance:com.erp.tests.ui.DefectAttachmentsUiTest@53747c4a]" started-at="2026-12-15T14:11:45 EET" name="emptyCounterAndLimitHintAreAlwaysVisible" finished-at="2026-12-15T14:11:47 EET" duration-ms="1759" status="FAIL">
          <exception class="org.assertj.core.error.AssertJMultipleFailuresError">
            <message>
              <![CDATA[
Multiple Failures (2 failures)
-- failure 1 --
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
Доступ
def-att-0dfdb670-loc_1797336676051_T3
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
Додати файли
або перетягніть
Разом: 0 МБ з 50 МБ
Виробництво за 15.12.2026

Оберіть ресурс, щоб побачити виробничі записи

Скасувати
Зберегти"
to contain:
  ["Файлів: 0 з 5", "Разом: 0 з 50 МБ"]
but could not find:
  ["Файлів: 0 з 5", "Разом: 0 з 50 МБ"]
 
at DefectAttachmentsUiTest.lambda$emptyCounterAndLimitHintAreAlwaysVisible$0(DefectAttachmentsUiTest.java:45)
-- failure 2 --
Expecting actual:
  "[]"
to contain:
  ["5", "50", "PDF", "JPG", "PNG"]
but could not find:
  ["5", "50", "PDF", "JPG", "PNG"]
 
at DefectAttachmentsUiTest.lambda$emptyCounterAndLimitHintAreAlwaysVisible$0(DefectAttachmentsUiTest.java:49)]]>
            </message>
            <full-stacktrace>
              <![CDATA[org.assertj.core.error.AssertJMultipleFailuresError: 
Multiple Failures (2 failures)
-- failure 1 --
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
Доступ
def-att-0dfdb670-loc_1797336676051_T3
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
Додати файли
або перетягніть
Разом: 0 МБ з 50 МБ
Виробництво за 15.12.2026

Оберіть ресурс, щоб побачити виробничі записи

Скасувати
Зберегти"
to contain:
  ["Файлів: 0 з 5", "Разом: 0 з 50 МБ"]
but could not find:
  ["Файлів: 0 з 5", "Разом: 0 з 50 МБ"]
 
at DefectAttachmentsUiTest.lambda$emptyCounterAndLimitHintAreAlwaysVisible$0(DefectAttachmentsUiTest.java:45)
-- failure 2 --
Expecting actual:
  "[]"
to contain:
  ["5", "50", "PDF", "JPG", "PNG"]
but could not find:
  ["5", "50", "PDF", "JPG", "PNG"]
 
at DefectAttachmentsUiTest.lambda$emptyCounterAndLimitHintAreAlwaysVisible$0(DefectAttachmentsUiTest.java:49)
at com.erp.tests.ui.DefectAttachmentsUiTest.lambda$emptyCounterAndLimitHintAreAlwaysVisible$0(DefectAttachmentsUiTest.java:50)
at io.qameta.allure.Allure.lambda$step$0(Allure.java:113)
at io.qameta.allure.Allure.lambda$step$1(Allure.java:127)
at io.qameta.allure.Allure.step(Allure.java:181)
at io.qameta.allure.Allure.step(Allure.java:125)
at io.qameta.allure.Allure.step(Allure.java:112)
at com.erp.tests.ui.DefectAttachmentsUiTest.emptyCounterAndLimitHintAreAlwaysVisible(DefectAttachmentsUiTest.java:41)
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
at org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:308)
at org.apache.maven.surefire.testng.TestNGXmlTestSuite.execute(TestNGXmlTestSuite.java:71)
at org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:113)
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
        <test-method is-config="true" signature="uiTestTeardown()[pri:0, instance:com.erp.tests.ui.DefectAttachmentsUiTest@53747c4a]" started-at="2026-12-15T14:11:47 EET" name="uiTestTeardown" finished-at="2026-12-15T14:11:47 EET" duration-ms="5" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- uiTestTeardown -->
        <test-method is-config="true" signature="testTeardown()[pri:0, instance:com.erp.tests.ui.DefectAttachmentsUiTest@53747c4a]" started-at="2026-12-15T14:11:47 EET" name="testTeardown" finished-at="2026-12-15T14:11:47 EET" duration-ms="1" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testTeardown -->
        <test-method is-config="true" signature="testSetup()[pri:0, instance:com.erp.tests.ui.DefectAttachmentsUiTest@53747c4a]" started-at="2026-12-15T14:11:47 EET" name="testSetup" finished-at="2026-12-15T14:11:47 EET" duration-ms="100" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testSetup -->
        <test-method is-config="true" signature="prepareSession()[pri:0, instance:com.erp.tests.ui.DefectAttachmentsUiTest@53747c4a]" started-at="2026-12-15T14:11:47 EET" name="prepareSession" finished-at="2026-12-15T14:11:47 EET" duration-ms="21" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- prepareSession -->
        <test-method signature="multipleFilesShowMetadataAndDownloadIndividualAndZip()[pri:0, instance:com.erp.tests.ui.DefectAttachmentsUiTest@53747c4a]" started-at="2026-12-15T14:11:47 EET" name="multipleFilesShowMetadataAndDownloadIndividualAndZip" finished-at="2026-12-15T14:11:48 EET" duration-ms="449" status="FAIL">
          <exception class="java.lang.NoClassDefFoundError">
            <message>
              <![CDATA[com/erp/pages/DefectsPage]]>
            </message>
            <full-stacktrace>
              <![CDATA[java.lang.NoClassDefFoundError: com/erp/pages/DefectsPage
at com.erp.tests.ui.DefectAttachmentsUiTest.multipleFilesShowMetadataAndDownloadIndividualAndZip(DefectAttachmentsUiTest.java:146)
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
at org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:308)
at org.apache.maven.surefire.testng.TestNGXmlTestSuite.execute(TestNGXmlTestSuite.java:71)
at org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:113)
at org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)
at org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)
at org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)
at org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)
Caused by: java.lang.ClassNotFoundException: com.erp.pages.DefectsPage
at java.base/jdk.internal.loader.BuiltinClassLoader.loadClass(BuiltinClassLoader.java:580)
at java.base/java.lang.ClassLoader.loadClass(ClassLoader.java:490)
... 31 more
]]>
            </full-stacktrace>
          </exception> <!-- java.lang.NoClassDefFoundError -->
          <reporter-output>
          </reporter-output>
        </test-method> <!-- multipleFilesShowMetadataAndDownloadIndividualAndZip -->
        <test-method is-config="true" signature="uiTestTeardown()[pri:0, instance:com.erp.tests.ui.DefectAttachmentsUiTest@53747c4a]" started-at="2026-12-15T14:11:48 EET" name="uiTestTeardown" finished-at="2026-12-15T14:11:48 EET" duration-ms="10" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- uiTestTeardown -->
        <test-method is-config="true" signature="testTeardown()[pri:0, instance:com.erp.tests.ui.DefectAttachmentsUiTest@53747c4a]" started-at="2026-12-15T14:11:48 EET" name="testTeardown" finished-at="2026-12-15T14:11:48 EET" duration-ms="1" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testTeardown -->
        <test-method is-config="true" signature="testSetup()[pri:0, instance:com.erp.tests.ui.DefectAttachmentsUiTest@53747c4a]" started-at="2026-12-15T14:11:48 EET" name="testSetup" finished-at="2026-12-15T14:11:48 EET" duration-ms="167" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testSetup -->
        <test-method is-config="true" signature="prepareSession()[pri:0, instance:com.erp.tests.ui.DefectAttachmentsUiTest@53747c4a]" started-at="2026-12-15T14:11:48 EET" name="prepareSession" finished-at="2026-12-15T14:11:48 EET" duration-ms="13" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- prepareSession -->
        <test-method signature="multipleSelectionsKeepFirstFiveAndAllowRemoval()[pri:0, instance:com.erp.tests.ui.DefectAttachmentsUiTest@53747c4a]" started-at="2026-12-15T14:11:48 EET" name="multipleSelectionsKeepFirstFiveAndAllowRemoval" finished-at="2026-12-15T14:11:50 EET" duration-ms="2471" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- multipleSelectionsKeepFirstFiveAndAllowRemoval -->
        <test-method is-config="true" signature="uiTestTeardown()[pri:0, instance:com.erp.tests.ui.DefectAttachmentsUiTest@53747c4a]" started-at="2026-12-15T14:11:51 EET" name="uiTestTeardown" finished-at="2026-12-15T14:11:51 EET" duration-ms="4" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- uiTestTeardown -->
        <test-method is-config="true" signature="testTeardown()[pri:0, instance:com.erp.tests.ui.DefectAttachmentsUiTest@53747c4a]" started-at="2026-12-15T14:11:51 EET" name="testTeardown" finished-at="2026-12-15T14:11:51 EET" duration-ms="1" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testTeardown -->
        <test-method is-config="true" signature="testSetup()[pri:0, instance:com.erp.tests.ui.DefectAttachmentsUiTest@53747c4a]" started-at="2026-12-15T14:11:51 EET" name="testSetup" finished-at="2026-12-15T14:11:51 EET" duration-ms="115" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testSetup -->
        <test-method is-config="true" signature="prepareSession()[pri:0, instance:com.erp.tests.ui.DefectAttachmentsUiTest@53747c4a]" started-at="2026-12-15T14:11:51 EET" name="prepareSession" finished-at="2026-12-15T14:11:51 EET" duration-ms="17" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- prepareSession -->
        <test-method signature="overflowIsRedAndBlocksSaveUntilRemoved()[pri:0, instance:com.erp.tests.ui.DefectAttachmentsUiTest@53747c4a]" started-at="2026-12-15T14:11:51 EET" name="overflowIsRedAndBlocksSaveUntilRemoved" finished-at="2026-12-15T14:11:58 EET" duration-ms="7510" status="FAIL">
          <exception class="org.opentest4j.AssertionFailedError">
            <message>
              <![CDATA[Locator expected to be enabled
Call log:
  - Locator.expect with timeout 5000ms
  - waiting for getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Зберегти").setExact(true))]]>
            </message>
            <full-stacktrace>
              <![CDATA[org.opentest4j.AssertionFailedError: Locator expected to be enabled
Call log:
  - Locator.expect with timeout 5000ms
  - waiting for getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Зберегти").setExact(true))
at com.microsoft.playwright.impl.AssertionsBase.expectImpl(AssertionsBase.java:69)
at com.microsoft.playwright.impl.AssertionsBase.expectImpl(AssertionsBase.java:50)
at com.microsoft.playwright.impl.LocatorAssertionsImpl.expectTrue(LocatorAssertionsImpl.java:445)
at com.microsoft.playwright.impl.LocatorAssertionsImpl.isEnabled(LocatorAssertionsImpl.java:413)
at com.microsoft.playwright.assertions.LocatorAssertions.isEnabled(LocatorAssertions.java:703)
at com.erp.tests.ui.DefectAttachmentsUiTest.overflowIsRedAndBlocksSaveUntilRemoved(DefectAttachmentsUiTest.java:96)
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
at org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:308)
at org.apache.maven.surefire.testng.TestNGXmlTestSuite.execute(TestNGXmlTestSuite.java:71)
at org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:113)
at org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)
at org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)
at org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)
at org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)
]]>
            </full-stacktrace>
          </exception> <!-- org.opentest4j.AssertionFailedError -->
          <reporter-output>
          </reporter-output>
        </test-method> <!-- overflowIsRedAndBlocksSaveUntilRemoved -->
        <test-method is-config="true" signature="uiTestTeardown()[pri:0, instance:com.erp.tests.ui.DefectAttachmentsUiTest@53747c4a]" started-at="2026-12-15T14:11:58 EET" name="uiTestTeardown" finished-at="2026-12-15T14:11:58 EET" duration-ms="5" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- uiTestTeardown -->
        <test-method is-config="true" signature="testTeardown()[pri:0, instance:com.erp.tests.ui.DefectAttachmentsUiTest@53747c4a]" started-at="2026-12-15T14:11:58 EET" name="testTeardown" finished-at="2026-12-15T14:11:58 EET" duration-ms="1" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testTeardown -->
        <test-method is-config="true" signature="testSetup()[pri:0, instance:com.erp.tests.ui.DefectAttachmentsUiTest@53747c4a]" started-at="2026-12-15T14:11:58 EET" name="testSetup" finished-at="2026-12-15T14:11:58 EET" duration-ms="116" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testSetup -->
        <test-method is-config="true" signature="prepareSession()[pri:0, instance:com.erp.tests.ui.DefectAttachmentsUiTest@53747c4a]" started-at="2026-12-15T14:11:59 EET" name="prepareSession" finished-at="2026-12-15T14:11:59 EET" duration-ms="18" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- prepareSession -->
        <test-method signature="rowWithoutFilesHasEmptyFirstCell()[pri:0, instance:com.erp.tests.ui.DefectAttachmentsUiTest@53747c4a]" started-at="2026-12-15T14:11:59 EET" name="rowWithoutFilesHasEmptyFirstCell" finished-at="2026-12-15T14:11:59 EET" duration-ms="402" status="FAIL">
          <exception class="java.lang.NoClassDefFoundError">
            <message>
              <![CDATA[com/erp/pages/DefectsPage]]>
            </message>
            <full-stacktrace>
              <![CDATA[java.lang.NoClassDefFoundError: com/erp/pages/DefectsPage
at com.erp.tests.ui.DefectAttachmentsUiTest.rowWithoutFilesHasEmptyFirstCell(DefectAttachmentsUiTest.java:197)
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
at org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:308)
at org.apache.maven.surefire.testng.TestNGXmlTestSuite.execute(TestNGXmlTestSuite.java:71)
at org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:113)
at org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)
at org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)
at org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)
at org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)
Caused by: java.lang.ClassNotFoundException: com.erp.pages.DefectsPage
... 31 more
]]>
            </full-stacktrace>
          </exception> <!-- java.lang.NoClassDefFoundError -->
          <reporter-output>
          </reporter-output>
        </test-method> <!-- rowWithoutFilesHasEmptyFirstCell -->
        <test-method is-config="true" signature="uiTestTeardown()[pri:0, instance:com.erp.tests.ui.DefectAttachmentsUiTest@53747c4a]" started-at="2026-12-15T14:11:59 EET" name="uiTestTeardown" finished-at="2026-12-15T14:11:59 EET" duration-ms="5" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- uiTestTeardown -->
        <test-method is-config="true" signature="testTeardown()[pri:0, instance:com.erp.tests.ui.DefectAttachmentsUiTest@53747c4a]" started-at="2026-12-15T14:11:59 EET" name="testTeardown" finished-at="2026-12-15T14:11:59 EET" duration-ms="1" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testTeardown -->
        <test-method is-config="true" signature="testSetup()[pri:0, instance:com.erp.tests.ui.DefectAttachmentsUiTest@53747c4a]" started-at="2026-12-15T14:11:59 EET" name="testSetup" finished-at="2026-12-15T14:11:59 EET" duration-ms="121" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testSetup -->
        <test-method is-config="true" signature="prepareSession()[pri:0, instance:com.erp.tests.ui.DefectAttachmentsUiTest@53747c4a]" started-at="2026-12-15T14:11:59 EET" name="prepareSession" finished-at="2026-12-15T14:11:59 EET" duration-ms="16" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- prepareSession -->
        <test-method signature="singleFileClickImmediatelyDownloads()[pri:0, instance:com.erp.tests.ui.DefectAttachmentsUiTest@53747c4a]" started-at="2026-12-15T14:11:59 EET" name="singleFileClickImmediatelyDownloads" finished-at="2026-12-15T14:12:00 EET" duration-ms="460" status="FAIL">
          <exception class="java.lang.NoClassDefFoundError">
            <message>
              <![CDATA[com/erp/pages/DefectsPage]]>
            </message>
            <full-stacktrace>
              <![CDATA[java.lang.NoClassDefFoundError: com/erp/pages/DefectsPage
at com.erp.tests.ui.DefectAttachmentsUiTest.singleFileClickImmediatelyDownloads(DefectAttachmentsUiTest.java:135)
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
at org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:308)
at org.apache.maven.surefire.testng.TestNGXmlTestSuite.execute(TestNGXmlTestSuite.java:71)
at org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:113)
at org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)
at org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)
at org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)
at org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)
Caused by: java.lang.ClassNotFoundException: com.erp.pages.DefectsPage
... 31 more
]]>
            </full-stacktrace>
          </exception> <!-- java.lang.NoClassDefFoundError -->
          <reporter-output>
          </reporter-output>
        </test-method> <!-- singleFileClickImmediatelyDownloads -->
        <test-method is-config="true" signature="uiTestTeardown()[pri:0, instance:com.erp.tests.ui.DefectAttachmentsUiTest@53747c4a]" started-at="2026-12-15T14:12:00 EET" name="uiTestTeardown" finished-at="2026-12-15T14:12:00 EET" duration-ms="4" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- uiTestTeardown -->
        <test-method is-config="true" signature="testTeardown()[pri:0, instance:com.erp.tests.ui.DefectAttachmentsUiTest@53747c4a]" started-at="2026-12-15T14:12:00 EET" name="testTeardown" finished-at="2026-12-15T14:12:00 EET" duration-ms="1" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testTeardown -->
        <test-method is-config="true" signature="testSetup()[pri:0, instance:com.erp.tests.ui.DefectAttachmentsUiTest@53747c4a]" started-at="2026-12-15T14:12:00 EET" name="testSetup" finished-at="2026-12-15T14:12:00 EET" duration-ms="144" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testSetup -->
        <test-method is-config="true" signature="prepareSession()[pri:0, instance:com.erp.tests.ui.DefectAttachmentsUiTest@53747c4a]" started-at="2026-12-15T14:12:00 EET" name="prepareSession" finished-at="2026-12-15T14:12:00 EET" duration-ms="17" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- prepareSession -->
        <test-method signature="unsupportedFilesAreNotAdded()[pri:0, instance:com.erp.tests.ui.DefectAttachmentsUiTest@53747c4a]" started-at="2026-12-15T14:12:00 EET" name="unsupportedFilesAreNotAdded" finished-at="2026-12-15T14:12:02 EET" duration-ms="2052" status="FAIL">
          <exception class="org.assertj.core.error.AssertJMultipleFailuresError">
            <message>
              <![CDATA[
Multiple Failures (2 failures)
-- failure 1 --
expected: 0
 but was: 1
at DefectAttachmentsUiTest.lambda$unsupportedFilesAreNotAdded$0(DefectAttachmentsUiTest.java:86)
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
def-att-0dfdb670-loc_1797336676051_T3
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
unsupported.xlsx
Додати файли
або перетягніть
Разом: 0 МБ з 50 МБ
Формат не підтримується: unsupported.txt
Виробництво за 15.12.2026

Оберіть ресурс, щоб побачити виробничі записи

Скасувати
Зберегти"
to contain:
  ["Формат не підтримується: unsupported.txt",
    "Формат не підтримується: unsupported.xlsx"]
but could not find:
  ["Формат не підтримується: unsupported.xlsx"]
 
at DefectAttachmentsUiTest.lambda$unsupportedFilesAreNotAdded$0(DefectAttachmentsUiTest.java:87)]]>
            </message>
            <full-stacktrace>
              <![CDATA[org.assertj.core.error.AssertJMultipleFailuresError: 
Multiple Failures (2 failures)
-- failure 1 --
expected: 0
 but was: 1
at DefectAttachmentsUiTest.lambda$unsupportedFilesAreNotAdded$0(DefectAttachmentsUiTest.java:86)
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
def-att-0dfdb670-loc_1797336676051_T3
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
unsupported.xlsx
Додати файли
або перетягніть
Разом: 0 МБ з 50 МБ
Формат не підтримується: unsupported.txt
Виробництво за 15.12.2026

Оберіть ресурс, щоб побачити виробничі записи

Скасувати
Зберегти"
to contain:
  ["Формат не підтримується: unsupported.txt",
    "Формат не підтримується: unsupported.xlsx"]
but could not find:
  ["Формат не підтримується: unsupported.xlsx"]
 
at DefectAttachmentsUiTest.lambda$unsupportedFilesAreNotAdded$0(DefectAttachmentsUiTest.java:87)
at com.erp.tests.ui.DefectAttachmentsUiTest.unsupportedFilesAreNotAdded(DefectAttachmentsUiTest.java:85)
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
at org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:308)
at org.apache.maven.surefire.testng.TestNGXmlTestSuite.execute(TestNGXmlTestSuite.java:71)
at org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:113)
at org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)
at org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)
at org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)
at org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)
]]>
            </full-stacktrace>
          </exception> <!-- org.assertj.core.error.AssertJMultipleFailuresError -->
          <reporter-output>
          </reporter-output>
        </test-method> <!-- unsupportedFilesAreNotAdded -->
        <test-method is-config="true" signature="uiTestTeardown()[pri:0, instance:com.erp.tests.ui.DefectAttachmentsUiTest@53747c4a]" started-at="2026-12-15T14:12:02 EET" name="uiTestTeardown" finished-at="2026-12-15T14:12:02 EET" duration-ms="18" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- uiTestTeardown -->
        <test-method is-config="true" signature="testTeardown()[pri:0, instance:com.erp.tests.ui.DefectAttachmentsUiTest@53747c4a]" started-at="2026-12-15T14:12:02 EET" name="testTeardown" finished-at="2026-12-15T14:12:02 EET" duration-ms="1" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testTeardown -->
        <test-method is-config="true" signature="cleanupAttachments()[pri:0, instance:com.erp.tests.ui.DefectAttachmentsUiTest@53747c4a]" started-at="2026-12-15T14:12:02 EET" name="cleanupAttachments" finished-at="2026-12-15T14:12:15 EET" duration-ms="12373" status="FAIL">
          <exception class="java.lang.IllegalStateException">
            <message>
              <![CDATA[Attachment fixture cleanup incomplete]]>
            </message>
            <full-stacktrace>
              <![CDATA[java.lang.IllegalStateException: Attachment fixture cleanup incomplete
at com.erp.fixtures.DefectAttachmentFixture.cleanup(DefectAttachmentFixture.java:145)
at com.erp.tests.ui.DefectAttachmentsUiTest.cleanupAttachments(DefectAttachmentsUiTest.java:37)
at java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:104)
at java.base/java.lang.reflect.Method.invoke(Method.java:565)
at org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)
at org.testng.internal.invokers.MethodInvocationHelper.invokeMethodConsideringTimeout(MethodInvocationHelper.java:71)
at org.testng.internal.invokers.ConfigInvoker.invokeConfigurationMethod(ConfigInvoker.java:400)
at org.testng.internal.invokers.ConfigInvoker.invokeConfigurations(ConfigInvoker.java:333)
at org.testng.internal.invokers.TestMethodWorker.invokeAfterClassConfigurations(TestMethodWorker.java:238)
at org.testng.internal.invokers.TestMethodWorker.invokeAfterClassMethods(TestMethodWorker.java:223)
at org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:137)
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
at org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:308)
at org.apache.maven.surefire.testng.TestNGXmlTestSuite.execute(TestNGXmlTestSuite.java:71)
at org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:113)
at org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)
at org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)
at org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)
at org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)
Suppressed: java.lang.AssertionError: 
Expecting actual:
  500
to be in:
  [400, 404]

at com.erp.fixtures.DefectAttachmentFixture.lambda$cleanup$1(DefectAttachmentFixture.java:132)
at com.erp.fixtures.DefectAttachmentFixture.attempt(DefectAttachmentFixture.java:151)
at com.erp.fixtures.DefectAttachmentFixture.cleanup(DefectAttachmentFixture.java:127)
... 30 more
Suppressed: java.lang.AssertionError: 
Expecting actual:
  500
to be in:
  [400, 404]

at com.erp.fixtures.DefectAttachmentFixture.lambda$cleanup$1(DefectAttachmentFixture.java:132)
at com.erp.fixtures.DefectAttachmentFixture.attempt(DefectAttachmentFixture.java:151)
at com.erp.fixtures.DefectAttachmentFixture.cleanup(DefectAttachmentFixture.java:127)
... 30 more
Suppressed: java.lang.AssertionError: 
Expecting actual:
  500
to be in:
  [400, 404]

at com.erp.fixtures.DefectAttachmentFixture.lambda$cleanup$1(DefectAttachmentFixture.java:132)
at com.erp.fixtures.DefectAttachmentFixture.attempt(DefectAttachmentFixture.java:151)
at com.erp.fixtures.DefectAttachmentFixture.cleanup(DefectAttachmentFixture.java:127)
... 30 more
Suppressed: java.lang.AssertionError: 
Expecting actual:
  500
to be in:
  [400, 404]

at com.erp.fixtures.DefectAttachmentFixture.lambda$cleanup$1(DefectAttachmentFixture.java:132)
at com.erp.fixtures.DefectAttachmentFixture.attempt(DefectAttachmentFixture.java:151)
at com.erp.fixtures.DefectAttachmentFixture.cleanup(DefectAttachmentFixture.java:127)
... 30 more
Suppressed: java.lang.AssertionError: 
Expecting actual:
  500
to be in:
  [400, 404]

at com.erp.fixtures.DefectAttachmentFixture.lambda$cleanup$1(DefectAttachmentFixture.java:132)
at com.erp.fixtures.DefectAttachmentFixture.attempt(DefectAttachmentFixture.java:151)
at com.erp.fixtures.DefectAttachmentFixture.cleanup(DefectAttachmentFixture.java:127)
... 30 more
Suppressed: java.lang.AssertionError: 
Expecting actual:
  500
to be in:
  [400, 404]

at com.erp.fixtures.DefectAttachmentFixture.lambda$cleanup$1(DefectAttachmentFixture.java:132)
at com.erp.fixtures.DefectAttachmentFixture.attempt(DefectAttachmentFixture.java:151)
at com.erp.fixtures.DefectAttachmentFixture.cleanup(DefectAttachmentFixture.java:127)
... 30 more
Suppressed: java.lang.AssertionError: 
Expecting actual:
  500
to be in:
  [400, 404]

at com.erp.fixtures.DefectAttachmentFixture.lambda$cleanup$1(DefectAttachmentFixture.java:132)
at com.erp.fixtures.DefectAttachmentFixture.attempt(DefectAttachmentFixture.java:151)
at com.erp.fixtures.DefectAttachmentFixture.cleanup(DefectAttachmentFixture.java:127)
... 30 more
]]>
            </full-stacktrace>
          </exception> <!-- java.lang.IllegalStateException -->
          <reporter-output>
          </reporter-output>
        </test-method> <!-- cleanupAttachments -->
        <test-method is-config="true" signature="classTeardown()[pri:0, instance:com.erp.tests.ui.DefectAttachmentsUiTest@53747c4a]" started-at="2026-12-15T14:12:15 EET" name="classTeardown" finished-at="2026-12-15T14:12:15 EET" duration-ms="5" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- classTeardown -->
        <test-method is-config="true" signature="globalTeardown()[pri:0, instance:com.erp.tests.ui.DefectAttachmentsUiTest@53747c4a]" started-at="2026-12-15T14:12:15 EET" name="globalTeardown" finished-at="2026-12-15T14:12:15 EET" duration-ms="311" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- globalTeardown -->
      </class> <!-- com.erp.tests.ui.DefectAttachmentsUiTest -->
    </test> <!-- Attachment UI -->
  </suite> <!-- Defect attachments -->
</testng-results>

```
