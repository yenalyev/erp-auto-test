```xml
<?xml version="1.0" encoding="UTF-8"?>
<testng-results ignored="0" total="9" passed="2" failed="7" skipped="0">
  <reporter-output>
  </reporter-output>
  <suite started-at="2026-12-11T17:30:19 EET" name="Equipment quantity" finished-at="2026-12-11T17:31:46 EET" duration-ms="87083">
    <groups>
    </groups>
    <test started-at="2026-12-11T17:30:19 EET" name="Equipment quantity API and form" finished-at="2026-12-11T17:31:46 EET" duration-ms="87083">
      <class name="com.erp.tests.functional.equipment.EquipmentQuantityApiTest">
        <test-method is-config="true" signature="globalSetup()[pri:0, instance:com.erp.tests.functional.equipment.EquipmentQuantityApiTest@58324c9f]" started-at="2026-12-11T17:30:08 EET" name="globalSetup" finished-at="2026-12-11T17:30:19 EET" duration-ms="10489" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- globalSetup -->
        <test-method is-config="true" signature="baseTestClassSetup()[pri:0, instance:com.erp.tests.functional.equipment.EquipmentQuantityApiTest@58324c9f]" started-at="2026-12-11T17:30:19 EET" name="baseTestClassSetup" finished-at="2026-12-11T17:30:19 EET" duration-ms="12" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- baseTestClassSetup -->
        <test-method is-config="true" signature="setupFunctionalContext()[pri:0, instance:com.erp.tests.functional.equipment.EquipmentQuantityApiTest@58324c9f]" started-at="2026-12-11T17:30:19 EET" name="setupFunctionalContext" finished-at="2026-12-11T17:30:19 EET" duration-ms="2" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- setupFunctionalContext -->
        <test-method is-config="true" signature="prepareQuantityLocations()[pri:0, instance:com.erp.tests.functional.equipment.EquipmentQuantityApiTest@58324c9f]" started-at="2026-12-11T17:30:19 EET" name="prepareQuantityLocations" finished-at="2026-12-11T17:30:32 EET" duration-ms="13123" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- prepareQuantityLocations -->
        <test-method is-config="true" signature="testSetup()[pri:0, instance:com.erp.tests.functional.equipment.EquipmentQuantityApiTest@58324c9f]" started-at="2026-12-11T17:30:32 EET" name="testSetup" finished-at="2026-12-11T17:30:32 EET" duration-ms="1" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testSetup -->
        <test-method signature="createsExactlyTheRequestedUnits()[pri:0, instance:com.erp.tests.functional.equipment.EquipmentQuantityApiTest@58324c9f]" started-at="2026-12-11T17:30:32 EET" name="createsExactlyTheRequestedUnits" finished-at="2026-12-11T17:30:34 EET" duration-ms="1346" status="FAIL">
          <exception class="java.lang.RuntimeException">
            <message>
              <![CDATA[Fixture setup critical failure: Create equipment (status=400, body={"errors":[{"field":"provider","messages":["Вкажіть джерело постачання"]}]}, request=Request method: POST Request URI: https://dev.cukerochka.sbs/server/api/v1/equipment Proxy: <none> Request params: <none> Query params: <none> Form params: <none> Path params: <none> Headers: Accept=application/json, application/javascript, text/javascript, text/json Content-Type=multipart/form-data Cookies: <redacted> Multiparts: ------------ Content-Disposition: form-data; name = request; filename = file Content-Type: application/json { "storageId": 16093, "senderStorageId": 16095, "invoiceNumber": null, "description": null, "isPaidByCash": null, "paidAmount": null, "items": [ { "name": "eqqty-d1df598d-batch", "inventoryNumber": "", "serialNumber": "", "description": "eqqty-d1df598d description", "categoryId": 467, "storageId": null, "senderStorageId": null, "invoiceNumber": null, "isPaidByCash": null, "paidAmount": null, "assigneeId": null, "count": 3, "parameters": { } } ] } Body: <none>)]]>
            </message>
            <full-stacktrace>
              <![CDATA[java.lang.RuntimeException: Fixture setup critical failure: Create equipment (status=400, body={"errors":[{"field":"provider","messages":["Вкажіть джерело постачання"]}]}, request=Request method: POST Request URI: https://dev.cukerochka.sbs/server/api/v1/equipment Proxy: <none> Request params: <none> Query params: <none> Form params: <none> Path params: <none> Headers: Accept=application/json, application/javascript, text/javascript, text/json Content-Type=multipart/form-data Cookies: <redacted> Multiparts: ------------ Content-Disposition: form-data; name = request; filename = file Content-Type: application/json { "storageId": 16093, "senderStorageId": 16095, "invoiceNumber": null, "description": null, "isPaidByCash": null, "paidAmount": null, "items": [ { "name": "eqqty-d1df598d-batch", "inventoryNumber": "", "serialNumber": "", "description": "eqqty-d1df598d description", "categoryId": 467, "storageId": null, "senderStorageId": null, "invoiceNumber": null, "isPaidByCash": null, "paidAmount": null, "assigneeId": null, "count": 3, "parameters": { } } ] } Body: <none>)
at com.erp.fixtures.BaseFixture.validateSuccess(BaseFixture.java:353)
at com.erp.fixtures.EquipmentQuantityFixture.assertCreated(EquipmentQuantityFixture.java:100)
at com.erp.tests.functional.equipment.EquipmentQuantityApiTest.createsExactlyTheRequestedUnits(EquipmentQuantityApiTest.java:56)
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
          </exception> <!-- java.lang.RuntimeException -->
          <reporter-output>
          </reporter-output>
        </test-method> <!-- createsExactlyTheRequestedUnits -->
        <test-method is-config="true" signature="testTeardown()[pri:0, instance:com.erp.tests.functional.equipment.EquipmentQuantityApiTest@58324c9f]" started-at="2026-12-11T17:30:34 EET" name="testTeardown" finished-at="2026-12-11T17:30:34 EET" duration-ms="3" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testTeardown -->
        <test-method is-config="true" signature="testSetup()[pri:0, instance:com.erp.tests.functional.equipment.EquipmentQuantityApiTest@58324c9f]" started-at="2026-12-11T17:30:34 EET" name="testSetup" finished-at="2026-12-11T17:30:34 EET" duration-ms="1" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testSetup -->
        <test-method signature="generatesDistinctNumbersAcrossConcurrentBatches()[pri:0, instance:com.erp.tests.functional.equipment.EquipmentQuantityApiTest@58324c9f]" started-at="2026-12-11T17:30:34 EET" name="generatesDistinctNumbersAcrossConcurrentBatches" finished-at="2026-12-11T17:30:35 EET" duration-ms="1373" status="FAIL">
          <exception class="java.lang.RuntimeException">
            <message>
              <![CDATA[Fixture setup critical failure: Create equipment (status=400, body={"errors":[{"field":"provider","messages":["Вкажіть джерело постачання"]}]}, request=Request method: GET Request URI: https://dev.cukerochka.sbs/server/api/v1/equipment?storageIds=16094&size=100 Proxy: <none> Request params: <none> Query params: storageIds=16094 size=100 Form params: <none> Path params: <none> Headers: Accept=application/json, application/javascript, text/javascript, text/json Content-Type=application/json Cookies: <redacted> Multiparts: <none> Body: <none>)]]>
            </message>
            <full-stacktrace>
              <![CDATA[java.lang.RuntimeException: Fixture setup critical failure: Create equipment (status=400, body={"errors":[{"field":"provider","messages":["Вкажіть джерело постачання"]}]}, request=Request method: GET Request URI: https://dev.cukerochka.sbs/server/api/v1/equipment?storageIds=16094&size=100 Proxy: <none> Request params: <none> Query params: storageIds=16094 size=100 Form params: <none> Path params: <none> Headers: Accept=application/json, application/javascript, text/javascript, text/json Content-Type=application/json Cookies: <redacted> Multiparts: <none> Body: <none>)
at com.erp.fixtures.BaseFixture.validateSuccess(BaseFixture.java:353)
at com.erp.fixtures.EquipmentQuantityFixture.assertCreated(EquipmentQuantityFixture.java:100)
at com.erp.tests.functional.equipment.EquipmentQuantityApiTest.generatesDistinctNumbersAcrossConcurrentBatches(EquipmentQuantityApiTest.java:112)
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
          </exception> <!-- java.lang.RuntimeException -->
          <reporter-output>
          </reporter-output>
        </test-method> <!-- generatesDistinctNumbersAcrossConcurrentBatches -->
        <test-method is-config="true" signature="testTeardown()[pri:0, instance:com.erp.tests.functional.equipment.EquipmentQuantityApiTest@58324c9f]" started-at="2026-12-11T17:30:35 EET" name="testTeardown" finished-at="2026-12-11T17:30:35 EET" duration-ms="1" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testTeardown -->
        <test-method is-config="true" signature="testSetup()[pri:0, instance:com.erp.tests.functional.equipment.EquipmentQuantityApiTest@58324c9f]" started-at="2026-12-11T17:30:35 EET" name="testSetup" finished-at="2026-12-11T17:30:35 EET" duration-ms="0" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testSetup -->
        <test-method signature="rejectsInvalidCountWithoutCreatingEquipment(java.lang.String,int,java.lang.String)[pri:0, instance:com.erp.tests.functional.equipment.EquipmentQuantityApiTest@58324c9f]" started-at="2026-12-11T17:30:35 EET" name="rejectsInvalidCountWithoutCreatingEquipment" data-provider="invalidCounts" finished-at="2026-12-11T17:30:37 EET" duration-ms="2397" status="FAIL">
          <params>
            <param index="0">
              <value>
                <![CDATA[zero]]>
              </value>
            </param>
            <param index="1">
              <value>
                <![CDATA[0]]>
              </value>
            </param>
            <param index="2">
              <value>
                <![CDATA[]]>
              </value>
            </param>
          </params>
          <exception class="java.lang.AssertionError">
            <message>
              <![CDATA[
Expecting actual:
  "{"errors":[{"field":"provider","messages":["Вкажіть джерело постачання"]}]}"
to contain:
  "count" ]]>
            </message>
            <full-stacktrace>
              <![CDATA[java.lang.AssertionError: 
Expecting actual:
  "{"errors":[{"field":"provider","messages":["Вкажіть джерело постачання"]}]}"
to contain:
  "count" 
at com.erp.tests.functional.equipment.EquipmentQuantityApiTest.rejectsInvalidCountWithoutCreatingEquipment(EquipmentQuantityApiTest.java:87)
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
        </test-method> <!-- rejectsInvalidCountWithoutCreatingEquipment -->
        <test-method is-config="true" signature="testTeardown()[pri:0, instance:com.erp.tests.functional.equipment.EquipmentQuantityApiTest@58324c9f]" started-at="2026-12-11T17:30:37 EET" name="testTeardown" finished-at="2026-12-11T17:30:37 EET" duration-ms="1" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testTeardown -->
        <test-method is-config="true" signature="testSetup()[pri:0, instance:com.erp.tests.functional.equipment.EquipmentQuantityApiTest@58324c9f]" started-at="2026-12-11T17:30:37 EET" name="testSetup" finished-at="2026-12-11T17:30:37 EET" duration-ms="1" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testSetup -->
        <test-method signature="rejectsInvalidCountWithoutCreatingEquipment(java.lang.String,int,java.lang.String)[pri:0, instance:com.erp.tests.functional.equipment.EquipmentQuantityApiTest@58324c9f]" started-at="2026-12-11T17:30:37 EET" name="rejectsInvalidCountWithoutCreatingEquipment" data-provider="invalidCounts" finished-at="2026-12-11T17:30:39 EET" duration-ms="1992" status="FAIL">
          <params>
            <param index="0">
              <value>
                <![CDATA[negative]]>
              </value>
            </param>
            <param index="1">
              <value>
                <![CDATA[-1]]>
              </value>
            </param>
            <param index="2">
              <value>
                <![CDATA[]]>
              </value>
            </param>
          </params>
          <exception class="java.lang.AssertionError">
            <message>
              <![CDATA[
Expecting actual:
  "{"errors":[{"field":"provider","messages":["Вкажіть джерело постачання"]}]}"
to contain:
  "count" ]]>
            </message>
            <full-stacktrace>
              <![CDATA[java.lang.AssertionError: 
Expecting actual:
  "{"errors":[{"field":"provider","messages":["Вкажіть джерело постачання"]}]}"
to contain:
  "count" 
at com.erp.tests.functional.equipment.EquipmentQuantityApiTest.rejectsInvalidCountWithoutCreatingEquipment(EquipmentQuantityApiTest.java:87)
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
        </test-method> <!-- rejectsInvalidCountWithoutCreatingEquipment -->
        <test-method is-config="true" signature="testTeardown()[pri:0, instance:com.erp.tests.functional.equipment.EquipmentQuantityApiTest@58324c9f]" started-at="2026-12-11T17:30:39 EET" name="testTeardown" finished-at="2026-12-11T17:30:39 EET" duration-ms="1" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testTeardown -->
        <test-method is-config="true" signature="testSetup()[pri:0, instance:com.erp.tests.functional.equipment.EquipmentQuantityApiTest@58324c9f]" started-at="2026-12-11T17:30:39 EET" name="testSetup" finished-at="2026-12-11T17:30:39 EET" duration-ms="0" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testSetup -->
        <test-method signature="rejectsInvalidCountWithoutCreatingEquipment(java.lang.String,int,java.lang.String)[pri:0, instance:com.erp.tests.functional.equipment.EquipmentQuantityApiTest@58324c9f]" started-at="2026-12-11T17:30:39 EET" name="rejectsInvalidCountWithoutCreatingEquipment" data-provider="invalidCounts" finished-at="2026-12-11T17:30:42 EET" duration-ms="2278" status="FAIL">
          <params>
            <param index="0">
              <value>
                <![CDATA[serial]]>
              </value>
            </param>
            <param index="1">
              <value>
                <![CDATA[2]]>
              </value>
            </param>
            <param index="2">
              <value>
                <![CDATA[SN-]]>
              </value>
            </param>
          </params>
          <exception class="java.lang.AssertionError">
            <message>
              <![CDATA[
Expecting actual:
  "{"errors":[{"field":"provider","messages":["Вкажіть джерело постачання"]}]}"
to contain:
  "count" ]]>
            </message>
            <full-stacktrace>
              <![CDATA[java.lang.AssertionError: 
Expecting actual:
  "{"errors":[{"field":"provider","messages":["Вкажіть джерело постачання"]}]}"
to contain:
  "count" 
at com.erp.tests.functional.equipment.EquipmentQuantityApiTest.rejectsInvalidCountWithoutCreatingEquipment(EquipmentQuantityApiTest.java:87)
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
        </test-method> <!-- rejectsInvalidCountWithoutCreatingEquipment -->
        <test-method is-config="true" signature="testTeardown()[pri:0, instance:com.erp.tests.functional.equipment.EquipmentQuantityApiTest@58324c9f]" started-at="2026-12-11T17:30:42 EET" name="testTeardown" finished-at="2026-12-11T17:30:42 EET" duration-ms="1" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testTeardown -->
        <test-method is-config="true" signature="cleanQuantityLocations()[pri:0, instance:com.erp.tests.functional.equipment.EquipmentQuantityApiTest@58324c9f]" started-at="2026-12-11T17:30:42 EET" name="cleanQuantityLocations" finished-at="2026-12-11T17:30:49 EET" duration-ms="7055" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- cleanQuantityLocations -->
        <test-method is-config="true" signature="classTeardown()[pri:0, instance:com.erp.tests.functional.equipment.EquipmentQuantityApiTest@58324c9f]" started-at="2026-12-11T17:30:49 EET" name="classTeardown" finished-at="2026-12-11T17:30:49 EET" duration-ms="1" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- classTeardown -->
        <test-method is-config="true" signature="globalTeardown()[pri:0, instance:com.erp.tests.functional.equipment.EquipmentQuantityApiTest@58324c9f]" started-at="2026-12-11T17:31:46 EET" name="globalTeardown" finished-at="2026-12-11T17:31:46 EET" duration-ms="117" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- globalTeardown -->
      </class> <!-- com.erp.tests.functional.equipment.EquipmentQuantityApiTest -->
      <class name="com.erp.tests.ui.EquipmentQuantityUiTest">
        <test-method is-config="true" signature="baseTestClassSetup()[pri:0, instance:com.erp.tests.ui.EquipmentQuantityUiTest@42507640]" started-at="2026-12-11T17:30:49 EET" name="baseTestClassSetup" finished-at="2026-12-11T17:30:49 EET" duration-ms="9" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- baseTestClassSetup -->
        <test-method is-config="true" signature="prepareQuantityWorkspace()[pri:0, instance:com.erp.tests.ui.EquipmentQuantityUiTest@42507640]" started-at="2026-12-11T17:30:49 EET" name="prepareQuantityWorkspace" finished-at="2026-12-11T17:30:50 EET" duration-ms="1416" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- prepareQuantityWorkspace -->
        <test-method is-config="true" signature="testSetup()[pri:0, instance:com.erp.tests.ui.EquipmentQuantityUiTest@42507640]" started-at="2026-12-11T17:30:50 EET" name="testSetup" finished-at="2026-12-11T17:30:50 EET" duration-ms="66" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testSetup -->
        <test-method signature="defaultsToOneAndIsDisabledBesideSerialNumber()[pri:0, instance:com.erp.tests.ui.EquipmentQuantityUiTest@42507640]" started-at="2026-12-11T17:30:50 EET" name="defaultsToOneAndIsDisabledBesideSerialNumber" finished-at="2026-12-11T17:30:53 EET" duration-ms="2483" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- defaultsToOneAndIsDisabledBesideSerialNumber -->
        <test-method is-config="true" signature="uiTestTeardown()[pri:0, instance:com.erp.tests.ui.EquipmentQuantityUiTest@42507640]" started-at="2026-12-11T17:30:53 EET" name="uiTestTeardown" finished-at="2026-12-11T17:30:53 EET" duration-ms="8" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- uiTestTeardown -->
        <test-method is-config="true" signature="testTeardown()[pri:0, instance:com.erp.tests.ui.EquipmentQuantityUiTest@42507640]" started-at="2026-12-11T17:30:53 EET" name="testTeardown" finished-at="2026-12-11T17:30:53 EET" duration-ms="1" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testTeardown -->
        <test-method is-config="true" signature="testSetup()[pri:0, instance:com.erp.tests.ui.EquipmentQuantityUiTest@42507640]" started-at="2026-12-11T17:30:53 EET" name="testSetup" finished-at="2026-12-11T17:30:53 EET" duration-ms="75" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testSetup -->
        <test-method signature="enablesCountWithoutSerialAndEnforcesMinimum()[pri:0, instance:com.erp.tests.ui.EquipmentQuantityUiTest@42507640]" started-at="2026-12-11T17:30:53 EET" name="enablesCountWithoutSerialAndEnforcesMinimum" finished-at="2026-12-11T17:31:01 EET" duration-ms="7662" status="FAIL">
          <exception class="org.opentest4j.AssertionFailedError">
            <message>
              <![CDATA[Locator expected to be enabled
Call log:
  - Locator.expect with timeout 5000ms
  - waiting for getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Зберегти").setExact(true))
    9 × locator resolved to <button disabled type="submit" data-testid="equipment-create-submit" class="flex items-center rounded-xl px-5 py-3 font-semibold transition-all cursor-not-allowed bg-gray-300 text-gray-500">Зберегти</button>
      - unexpected value "disabled"]]>
            </message>
            <full-stacktrace>
              <![CDATA[org.opentest4j.AssertionFailedError: Locator expected to be enabled
Call log:
  - Locator.expect with timeout 5000ms
  - waiting for getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Зберегти").setExact(true))
    9 × locator resolved to <button disabled type="submit" data-testid="equipment-create-submit" class="flex items-center rounded-xl px-5 py-3 font-semibold transition-all cursor-not-allowed bg-gray-300 text-gray-500">Зберегти</button>
      - unexpected value "disabled"
at com.microsoft.playwright.impl.AssertionsBase.expectImpl(AssertionsBase.java:69)
at com.microsoft.playwright.impl.AssertionsBase.expectImpl(AssertionsBase.java:50)
at com.microsoft.playwright.impl.LocatorAssertionsImpl.expectTrue(LocatorAssertionsImpl.java:445)
at com.microsoft.playwright.impl.LocatorAssertionsImpl.isEnabled(LocatorAssertionsImpl.java:413)
at com.microsoft.playwright.assertions.LocatorAssertions.isEnabled(LocatorAssertions.java:703)
at com.erp.tests.ui.EquipmentQuantityUiTest.enablesCountWithoutSerialAndEnforcesMinimum(EquipmentQuantityUiTest.java:96)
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
        </test-method> <!-- enablesCountWithoutSerialAndEnforcesMinimum -->
        <test-method is-config="true" signature="uiTestTeardown()[pri:0, instance:com.erp.tests.ui.EquipmentQuantityUiTest@42507640]" started-at="2026-12-11T17:31:01 EET" name="uiTestTeardown" finished-at="2026-12-11T17:31:01 EET" duration-ms="4" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- uiTestTeardown -->
        <test-method is-config="true" signature="testTeardown()[pri:0, instance:com.erp.tests.ui.EquipmentQuantityUiTest@42507640]" started-at="2026-12-11T17:31:01 EET" name="testTeardown" finished-at="2026-12-11T17:31:01 EET" duration-ms="1" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testTeardown -->
        <test-method is-config="true" signature="testSetup()[pri:0, instance:com.erp.tests.ui.EquipmentQuantityUiTest@42507640]" started-at="2026-12-11T17:31:01 EET" name="testSetup" finished-at="2026-12-11T17:31:01 EET" duration-ms="77" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testSetup -->
        <test-method signature="savesQuantityAndSerialCardsInTheSameReceipt()[pri:0, instance:com.erp.tests.ui.EquipmentQuantityUiTest@42507640]" started-at="2026-12-11T17:31:01 EET" name="savesQuantityAndSerialCardsInTheSameReceipt" finished-at="2026-12-11T17:31:36 EET" duration-ms="34988" status="FAIL">
          <exception class="com.microsoft.playwright.TimeoutError">
            <message>
              <![CDATA[Error {
  message='Timeout 30000ms exceeded.
  name='TimeoutError
  stack='TimeoutError: Timeout 30000ms exceeded.
    at ProgressController.run (C:\Users\gigam\AppData\Local\Temp\playwright-java-16157229946395729955\package\lib\server\progress.js:75:26)
    at Frame.click (C:\Users\gigam\AppData\Local\Temp\playwright-java-16157229946395729955\package\lib\server\frames.js:1021:23)
    at FrameDispatcher.click (C:\Users\gigam\AppData\Local\Temp\playwright-java-16157229946395729955\package\lib\server\dispatchers\frameDispatcher.js:159:30)
    at FrameDispatcher._handleCommand (C:\Users\gigam\AppData\Local\Temp\playwright-java-16157229946395729955\package\lib\server\dispatchers\dispatcher.js:94:40)
    at DispatcherConnection.dispatch (C:\Users\gigam\AppData\Local\Temp\playwright-java-16157229946395729955\package\lib\server\dispatchers\dispatcher.js:361:39)
}
Call log:
-   - waiting for getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Зберегти всі 2").setExact(true))
-     - locator resolved to <button disabled type="submit" data-testid="equipment-create-submit" class="flex items-center rounded-xl px-5 py-3 font-semibold transition-all cursor-not-allowed bg-gray-300 text-gray-500">Зберегти всі 2</button>
-   - attempting click action
-     2 × waiting for element to be visible, enabled and stable
-       - element is not enabled
-     - retrying click action
-     - waiting 20ms
-     2 × waiting for element to be visible, enabled and stable
-       - element is not enabled
-     - retrying click action
-       - waiting 100ms
-     58 × waiting for element to be visible, enabled and stable
-        - element is not enabled
-      - retrying click action
-        - waiting 500ms
]]>
            </message>
            <full-stacktrace>
              <![CDATA[com.microsoft.playwright.TimeoutError: Error {
  message='Timeout 30000ms exceeded.
  name='TimeoutError
  stack='TimeoutError: Timeout 30000ms exceeded.
    at ProgressController.run (C:\Users\gigam\AppData\Local\Temp\playwright-java-16157229946395729955\package\lib\server\progress.js:75:26)
    at Frame.click (C:\Users\gigam\AppData\Local\Temp\playwright-java-16157229946395729955\package\lib\server\frames.js:1021:23)
    at FrameDispatcher.click (C:\Users\gigam\AppData\Local\Temp\playwright-java-16157229946395729955\package\lib\server\dispatchers\frameDispatcher.js:159:30)
    at FrameDispatcher._handleCommand (C:\Users\gigam\AppData\Local\Temp\playwright-java-16157229946395729955\package\lib\server\dispatchers\dispatcher.js:94:40)
    at DispatcherConnection.dispatch (C:\Users\gigam\AppData\Local\Temp\playwright-java-16157229946395729955\package\lib\server\dispatchers\dispatcher.js:361:39)
}
Call log:
-   - waiting for getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Зберегти всі 2").setExact(true))
-     - locator resolved to <button disabled type="submit" data-testid="equipment-create-submit" class="flex items-center rounded-xl px-5 py-3 font-semibold transition-all cursor-not-allowed bg-gray-300 text-gray-500">Зберегти всі 2</button>
-   - attempting click action
-     2 × waiting for element to be visible, enabled and stable
-       - element is not enabled
-     - retrying click action
-     - waiting 20ms
-     2 × waiting for element to be visible, enabled and stable
-       - element is not enabled
-     - retrying click action
-       - waiting 100ms
-     58 × waiting for element to be visible, enabled and stable
-        - element is not enabled
-      - retrying click action
-        - waiting 500ms

at com.microsoft.playwright.impl.WaitableResult.get(WaitableResult.java:52)
at com.microsoft.playwright.impl.ChannelOwner.runUntil(ChannelOwner.java:132)
at com.microsoft.playwright.impl.Connection.sendMessage(Connection.java:130)
at com.microsoft.playwright.impl.ChannelOwner.sendMessage(ChannelOwner.java:118)
at com.microsoft.playwright.impl.FrameImpl.clickImpl(FrameImpl.java:252)
at com.microsoft.playwright.impl.FrameImpl.lambda$click$8(FrameImpl.java:243)
at com.microsoft.playwright.impl.LoggingSupport.lambda$withLogging$0(LoggingSupport.java:36)
at com.microsoft.playwright.impl.LoggingSupport.withLogging(LoggingSupport.java:47)
at com.microsoft.playwright.impl.ChannelOwner.withLogging(ChannelOwner.java:97)
at com.microsoft.playwright.impl.LoggingSupport.withLogging(LoggingSupport.java:35)
at com.microsoft.playwright.impl.FrameImpl.click(FrameImpl.java:243)
at com.microsoft.playwright.impl.LocatorImpl.click(LocatorImpl.java:175)
at com.microsoft.playwright.Locator.click(Locator.java:2493)
at com.erp.tests.ui.EquipmentQuantityUiTest.lambda$savesQuantityAndSerialCardsInTheSameReceipt$2(EquipmentQuantityUiTest.java:150)
at com.microsoft.playwright.impl.ChannelOwner.runUntil(ChannelOwner.java:128)
at com.microsoft.playwright.impl.PageImpl.waitForEventWithTimeout(PageImpl.java:535)
at com.microsoft.playwright.impl.PageImpl.waitForResponseImpl(PageImpl.java:1584)
at com.microsoft.playwright.impl.PageImpl.lambda$waitForResponse$94(PageImpl.java:1576)
at com.microsoft.playwright.impl.WaitForEventLogger.lambda$get$0(WaitForEventLogger.java:50)
at com.microsoft.playwright.impl.LoggingSupport.withLogging(LoggingSupport.java:47)
at com.microsoft.playwright.impl.ChannelOwner.withLogging(ChannelOwner.java:97)
at com.microsoft.playwright.impl.WaitForEventLogger.get(WaitForEventLogger.java:41)
at com.microsoft.playwright.impl.ChannelOwner.withWaitLogging(ChannelOwner.java:87)
at com.microsoft.playwright.impl.PageImpl.waitForResponse(PageImpl.java:1570)
at com.microsoft.playwright.impl.PageImpl.waitForResponse(PageImpl.java:1566)
at com.microsoft.playwright.Page.waitForResponse(Page.java:8220)
at com.erp.tests.ui.EquipmentQuantityUiTest.lambda$savesQuantityAndSerialCardsInTheSameReceipt$0(EquipmentQuantityUiTest.java:148)
at io.qameta.allure.Allure.lambda$step$0(Allure.java:113)
at io.qameta.allure.Allure.lambda$step$1(Allure.java:127)
at io.qameta.allure.Allure.step(Allure.java:181)
at io.qameta.allure.Allure.step(Allure.java:125)
at io.qameta.allure.Allure.step(Allure.java:112)
at com.erp.tests.ui.EquipmentQuantityUiTest.savesQuantityAndSerialCardsInTheSameReceipt(EquipmentQuantityUiTest.java:146)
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
Caused by: com.microsoft.playwright.TimeoutError: Error {
  message='Timeout 30000ms exceeded.
  name='TimeoutError
  stack='TimeoutError: Timeout 30000ms exceeded.
    at ProgressController.run (C:\Users\gigam\AppData\Local\Temp\playwright-java-16157229946395729955\package\lib\server\progress.js:75:26)
    at Frame.click (C:\Users\gigam\AppData\Local\Temp\playwright-java-16157229946395729955\package\lib\server\frames.js:1021:23)
    at FrameDispatcher.click (C:\Users\gigam\AppData\Local\Temp\playwright-java-16157229946395729955\package\lib\server\dispatchers\frameDispatcher.js:159:30)
    at FrameDispatcher._handleCommand (C:\Users\gigam\AppData\Local\Temp\playwright-java-16157229946395729955\package\lib\server\dispatchers\dispatcher.js:94:40)
    at DispatcherConnection.dispatch (C:\Users\gigam\AppData\Local\Temp\playwright-java-16157229946395729955\package\lib\server\dispatchers\dispatcher.js:361:39)
}
Call log:
-   - waiting for getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Зберегти всі 2").setExact(true))
-     - locator resolved to <button disabled type="submit" data-testid="equipment-create-submit" class="flex items-center rounded-xl px-5 py-3 font-semibold transition-all cursor-not-allowed bg-gray-300 text-gray-500">Зберегти всі 2</button>
-   - attempting click action
-     2 × waiting for element to be visible, enabled and stable
-       - element is not enabled
-     - retrying click action
-     - waiting 20ms
-     2 × waiting for element to be visible, enabled and stable
-       - element is not enabled
-     - retrying click action
-       - waiting 100ms
-     58 × waiting for element to be visible, enabled and stable
-        - element is not enabled
-      - retrying click action
-        - waiting 500ms

at com.microsoft.playwright.impl.Connection.dispatch(Connection.java:254)
at com.microsoft.playwright.impl.Connection.processOneMessage(Connection.java:211)
at com.microsoft.playwright.impl.ChannelOwner.runUntil(ChannelOwner.java:130)
... 61 more
]]>
            </full-stacktrace>
          </exception> <!-- com.microsoft.playwright.TimeoutError -->
          <reporter-output>
          </reporter-output>
        </test-method> <!-- savesQuantityAndSerialCardsInTheSameReceipt -->
        <test-method is-config="true" signature="uiTestTeardown()[pri:0, instance:com.erp.tests.ui.EquipmentQuantityUiTest@42507640]" started-at="2026-12-11T17:31:36 EET" name="uiTestTeardown" finished-at="2026-12-11T17:31:36 EET" duration-ms="5" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- uiTestTeardown -->
        <test-method is-config="true" signature="testTeardown()[pri:0, instance:com.erp.tests.ui.EquipmentQuantityUiTest@42507640]" started-at="2026-12-11T17:31:36 EET" name="testTeardown" finished-at="2026-12-11T17:31:36 EET" duration-ms="1" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testTeardown -->
        <test-method is-config="true" signature="testSetup()[pri:0, instance:com.erp.tests.ui.EquipmentQuantityUiTest@42507640]" started-at="2026-12-11T17:31:36 EET" name="testSetup" finished-at="2026-12-11T17:31:36 EET" duration-ms="70" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testSetup -->
        <test-method signature="showsAvailabilityTooltipFromInfoIcon()[pri:0, instance:com.erp.tests.ui.EquipmentQuantityUiTest@42507640]" started-at="2026-12-11T17:31:36 EET" name="showsAvailabilityTooltipFromInfoIcon" finished-at="2026-12-11T17:31:39 EET" duration-ms="2682" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- showsAvailabilityTooltipFromInfoIcon -->
        <test-method is-config="true" signature="uiTestTeardown()[pri:0, instance:com.erp.tests.ui.EquipmentQuantityUiTest@42507640]" started-at="2026-12-11T17:31:39 EET" name="uiTestTeardown" finished-at="2026-12-11T17:31:39 EET" duration-ms="4" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- uiTestTeardown -->
        <test-method is-config="true" signature="testTeardown()[pri:0, instance:com.erp.tests.ui.EquipmentQuantityUiTest@42507640]" started-at="2026-12-11T17:31:39 EET" name="testTeardown" finished-at="2026-12-11T17:31:39 EET" duration-ms="1" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testTeardown -->
        <test-method is-config="true" signature="cleanQuantityWorkspace()[pri:0, instance:com.erp.tests.ui.EquipmentQuantityUiTest@42507640]" started-at="2026-12-11T17:31:39 EET" name="cleanQuantityWorkspace" finished-at="2026-12-11T17:31:46 EET" duration-ms="6499" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- cleanQuantityWorkspace -->
        <test-method is-config="true" signature="classTeardown()[pri:0, instance:com.erp.tests.ui.EquipmentQuantityUiTest@42507640]" started-at="2026-12-11T17:31:46 EET" name="classTeardown" finished-at="2026-12-11T17:31:46 EET" duration-ms="5" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- classTeardown -->
      </class> <!-- com.erp.tests.ui.EquipmentQuantityUiTest -->
    </test> <!-- Equipment quantity API and form -->
  </suite> <!-- Equipment quantity -->
</testng-results>

```
