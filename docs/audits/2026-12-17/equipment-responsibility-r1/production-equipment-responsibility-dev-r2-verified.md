# TCM evidence

```json
{
  "id": 716,
  "name": "AUTO equipment-responsibility-dev-r2",
  "status": "COMPLETED",
  "environment": "dev",
  "version": null,
  "assignee": "autotest",
  "testPlanId": 132,
  "testPlanName": "AUTO TP REQ-EQU-RESP",
  "startedAt": "2026-12-17T11:26:20.512911",
  "completedAt": "2026-12-17T11:45:12.244675",
  "createdAt": "2026-12-17T11:26:20.513033",
  "items": [
    {
      "id": 22454,
      "testId": "TC-EQU-RESP-API-001",
      "title": "Відфільтрований bulk payload змінює лише позначене службою майно",
      "status": "SKIPPED",
      "actualResult": null,
      "comment": null,
      "defectId": null,
      "automationTestId": "TC-EQU-RESP-API-001",
      "executedAt": "2026-12-17T13:19:49"
    },
    {
      "id": 22455,
      "testId": "TC-EQU-RESP-API-002",
      "title": "Поставити, замінити та зняти відповідального без зміни тимчасового використання",
      "status": "SKIPPED",
      "actualResult": null,
      "comment": null,
      "defectId": null,
      "automationTestId": "TC-EQU-RESP-API-002",
      "executedAt": "2026-12-17T13:21:35"
    },
    {
      "id": 22456,
      "testId": "TC-EQU-RESP-API-003",
      "title": "Служба отримує 403 на видачу й повернення тимчасового використання",
      "status": "SKIPPED",
      "actualResult": null,
      "comment": null,
      "defectId": null,
      "automationTestId": "TC-EQU-RESP-API-003",
      "executedAt": "2026-12-17T13:22:51"
    },
    {
      "id": 22457,
      "testId": "TC-EQU-RESP-API-004",
      "title": "Керівник видає непозначене майно тільки своєї локації і не змінює відповідального",
      "status": "SKIPPED",
      "actualResult": null,
      "comment": null,
      "defectId": null,
      "automationTestId": "TC-EQU-RESP-API-004",
      "executedAt": "2026-12-17T13:19:17"
    },
    {
      "id": 22458,
      "testId": "TC-EQU-RESP-API-005",
      "title": "Зняття позначки служби очищає лише відповідального",
      "status": "SKIPPED",
      "actualResult": null,
      "comment": null,
      "defectId": null,
      "automationTestId": "TC-EQU-RESP-API-005",
      "executedAt": "2026-12-17T13:20:22"
    },
    {
      "id": 22459,
      "testId": "TC-EQU-RESP-API-006",
      "title": "Повернення дозволяє переміщення зі збереженням відповідального",
      "status": "SKIPPED",
      "actualResult": null,
      "comment": null,
      "defectId": null,
      "automationTestId": "TC-EQU-RESP-API-006",
      "executedAt": "2026-12-17T13:22:38"
    },
    {
      "id": 22460,
      "testId": "TC-EQU-RESP-API-007",
      "title": "Усі локації у довіднику та незалежні фільтри двох полів",
      "status": "SKIPPED",
      "actualResult": null,
      "comment": null,
      "defectId": null,
      "automationTestId": "TC-EQU-RESP-API-007",
      "executedAt": "2026-12-17T13:17:41"
    },
    {
      "id": 22461,
      "testId": "TC-EQU-RESP-API-008",
      "title": "Конкурентні зміни двох полів не втрачають дані",
      "status": "SKIPPED",
      "actualResult": null,
      "comment": null,
      "defectId": null,
      "automationTestId": "TC-EQU-RESP-API-008",
      "executedAt": "2026-12-17T13:18:33"
    },
    {
      "id": 22462,
      "testId": "TC-EQU-RESP-UI-001",
      "title": "Bulk служби має відповідального і приховує тимчасове використання",
      "status": "FAIL",
      "actualResult": "Unknown canonical permission keys: [equipment-responsible.manage]\n            \n            \n              java.lang.IllegalArgumentException: Unknown canonical permission keys: [equipment-responsible.manage]\nat com.erp.fixtures.AccessFixture.ensureGrants(AccessFixture.java:172)\nat com.erp.fixtures.AccessFixture.ensureGrants(AccessFixture.java:133)\nat com.erp.fixtures.EquipmentServiceRequestFixture.grantLastActor(EquipmentServiceRequestFixture.java:171)\nat com.erp.fixtures.EquipmentResponsibilityFixture.serviceActor(EquipmentResponsibilityFixture.java:55)\nat com.erp.tests.ui.EquipmentResponsibilityUiTest.serviceBulkHasResponsibleAndMixedWarning(EquipmentResponsibilityUiTest.java:42)\nat java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)\nat java.base/java.lang.reflect.Method.invoke(Method.java:580)\nat org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)\nat org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:686)\nat org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)\nat org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)\nat org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)\nat org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)\nat org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)\nat org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)\nat java.base/java.util.ArrayList.forEach(ArrayList.java:1596)\nat org.testng.TestRunner.privateRun(TestRunner.java:739)\nat org.testng.TestRunner.run(TestRunner.java:614)\nat org.testng.SuiteRunner.runTest(SuiteRunner.java:421)\nat org.testng.SuiteRunner.runSequentially(SuiteRunner.java:413)\nat org.testng.SuiteRunner.privateRun(SuiteRunner.java:373)\nat org.testng.SuiteRunner.run(SuiteRunner.java:312)\nat org.testng.SuiteRunnerWorker.runSuite(SuiteRunnerWorker.java:52)\nat org.testng.SuiteRunnerWorker.run(SuiteRunnerWorker.java:95)\nat org.testng.TestNG.runSuitesSequentially(TestNG.java:1274)\nat org.testng.TestNG.runSuitesLocally(TestNG.java:1208)\nat org.testng.TestNG.runSuites(TestNG.java:1112)\nat org.testng.TestNG.run(TestNG.java:1079)\nat org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:308)\nat org.apache.maven.surefire.testng.TestNGXmlTestSuite.execute(TestNGXmlTestSuite.java:71)\nat org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:113)\nat org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)\nat org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)\nat org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)\nat org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)",
      "comment": null,
      "defectId": null,
      "automationTestId": "TC-EQU-RESP-UI-001",
      "executedAt": "2026-12-17T13:24:32"
    },
    {
      "id": 22463,
      "testId": "TC-EQU-RESP-UI-002",
      "title": "Керівник у bulk читає відповідального та видає непозначене майно",
      "status": "FAIL",
      "actualResult": "Unknown canonical permission keys: [equipment-assignment.update, employee.create]\n            \n            \n              java.lang.IllegalArgumentException: Unknown canonical permission keys: [equipment-assignment.update, employee.create]\nat com.erp.fixtures.AccessFixture.ensureGrants(AccessFixture.java:172)\nat com.erp.fixtures.AccessFixture.ensureGrants(AccessFixture.java:133)\nat com.erp.fixtures.EquipmentServiceRequestFixture.grantLastActor(EquipmentServiceRequestFixture.java:171)\nat com.erp.fixtures.EquipmentResponsibilityFixture.ownerActor(EquipmentResponsibilityFixture.java:59)\nat com.erp.tests.ui.EquipmentResponsibilityUiTest.ownerBulkShowsReadOnlyResponsibleAndTemporaryUse(EquipmentResponsibilityUiTest.java:57)\nat java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)\nat java.base/java.lang.reflect.Method.invoke(Method.java:580)\nat org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)\nat org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:686)\nat org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)\nat org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)\nat org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)\nat org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)\nat org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)\nat org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)\nat java.base/java.util.ArrayList.forEach(ArrayList.java:1596)\nat org.testng.TestRunner.privateRun(TestRunner.java:739)\nat org.testng.TestRunner.run(TestRunner.java:614)\nat org.testng.SuiteRunner.runTest(SuiteRunner.java:421)\nat org.testng.SuiteRunner.runSequentially(SuiteRunner.java:413)\nat org.testng.SuiteRunner.privateRun(SuiteRunner.java:373)\nat org.testng.SuiteRunner.run(SuiteRunner.java:312)\nat org.testng.SuiteRunnerWorker.runSuite(SuiteRunnerWorker.java:52)\nat org.testng.SuiteRunnerWorker.run(SuiteRunnerWorker.java:95)\nat org.testng.TestNG.runSuitesSequentially(TestNG.java:1274)\nat org.testng.TestNG.runSuitesLocally(TestNG.java:1208)\nat org.testng.TestNG.runSuites(TestNG.java:1112)\nat org.testng.TestNG.run(TestNG.java:1079)\nat org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:308)\nat org.apache.maven.surefire.testng.TestNGXmlTestSuite.execute(TestNGXmlTestSuite.java:71)\nat org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:113)\nat org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)\nat org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)\nat org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)\nat org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)",
      "comment": null,
      "defectId": null,
      "automationTestId": "TC-EQU-RESP-UI-002",
      "executedAt": "2026-12-17T13:23:59"
    },
    {
      "id": 22464,
      "testId": "TC-EQU-RESP-UI-003",
      "title": "Окремі колонки та незалежні UI-фільтри включно з Не призначено",
      "status": "FAIL",
      "actualResult": "Locator expected to be visible\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for getByRole(AriaRole.COLUMNHEADER, new Page.GetByRoleOptions().setName(\"Відповідальний\").setExact(true))\n            \n            \n              org.opentest4j.AssertionFailedError: Locator expected to be visible\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for getByRole(AriaRole.COLUMNHEADER, new Page.GetByRoleOptions().setName(\"Відповідальний\").setExact(true))\nat com.microsoft.playwright.impl.AssertionsBase.expectImpl(AssertionsBase.java:69)\nat com.microsoft.playwright.impl.AssertionsBase.expectImpl(AssertionsBase.java:50)\nat com.microsoft.playwright.impl.LocatorAssertionsImpl.expectTrue(LocatorAssertionsImpl.java:445)\nat com.microsoft.playwright.impl.LocatorAssertionsImpl.isVisible(LocatorAssertionsImpl.java:440)\nat com.microsoft.playwright.assertions.LocatorAssertions.isVisible(LocatorAssertions.java:830)\nat com.erp.tests.ui.EquipmentResponsibilityUiTest.columnsAndIndependentUiFilters(EquipmentResponsibilityUiTest.java:76)\nat java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)\nat java.base/java.lang.reflect.Method.invoke(Method.java:580)\nat org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)\nat org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:686)\nat org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)\nat org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)\nat org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)\nat org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)\nat org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)\nat org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)\nat java.base/java.util.ArrayList.forEach(ArrayList.java:1596)\nat org.testng.TestRunner.privateRun(TestRunner.java:739)\nat org.testng.TestRunner.run(TestRunner.java:614)\nat org.testng.SuiteRunner.runTest(SuiteRunner.java:421)\nat org.testng.SuiteRunner.runSequentially(SuiteRunner.java:413)\nat org.testng.SuiteRunner.privateRun(SuiteRunner.java:373)\nat org.testng.SuiteRunner.run(SuiteRunner.java:312)\nat org.testng.SuiteRunnerWorker.runSuite(SuiteRunnerWorker.java:52)\nat org.testng.SuiteRunnerWorker.run(SuiteRunnerWorker.java:95)\nat org.testng.TestNG.runSuitesSequentially(TestNG.java:1274)\nat org.testng.TestNG.runSuitesLocally(TestNG.java:1208)\nat org.testng.TestNG.runSuites(TestNG.java:1112)\nat org.testng.TestNG.run(TestNG.java:1079)\nat org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:308)\nat org.apache.maven.surefire.testng.TestNGXmlTestSuite.execute(TestNGXmlTestSuite.java:71)\nat org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:113)\nat org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)\nat org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)\nat org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)\nat org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)",
      "comment": null,
      "defectId": null,
      "automationTestId": "TC-EQU-RESP-UI-003",
      "executedAt": "2026-12-17T13:23:05"
    },
    {
      "id": 22465,
      "testId": "TC-EQU-RESP-UI-004",
      "title": "Завантажений Excel містить дві колонки з правильними людьми",
      "status": "FAIL",
      "actualResult": "Expecting actual:\n  {\"Інв. номер\"=0, \"Інв. номер комплекту\"=10, \"Відповідальна особа служби\"=12, \"Відповідальний\"=6, \"Категорія\"=3, \"Комплект\"=9, \"Локація\"=5, \"Найменування\"=1, \"Роль у комплекті\"=11, \"Серійний номер\"=4, \"Стан\"=8, \"Статус\"=7, \"Тип\"=2}\nto contain key:\n  \"У тимчасовому використанні\"\n            \n            \n              java.lang.AssertionError: \nExpecting actual:\n  {\"Інв. номер\"=0, \"Інв. номер комплекту\"=10, \"Відповідальна особа служби\"=12, \"Відповідальний\"=6, \"Категорія\"=3, \"Комплект\"=9, \"Локація\"=5, \"Найменування\"=1, \"Роль у комплекті\"=11, \"Серійний номер\"=4, \"Стан\"=8, \"Статус\"=7, \"Тип\"=2}\nto contain key:\n  \"У тимчасовому використанні\"\nat com.erp.tests.ui.EquipmentResponsibilityUiTest.downloadedExcelContainsBothPeopleInTheirColumns(EquipmentResponsibilityUiTest.java:99)\nat java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)\nat java.base/java.lang.reflect.Method.invoke(Method.java:580)\nat org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)\nat org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:686)\nat org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)\nat org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)\nat org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)\nat org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)\nat org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)\nat org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)\nat java.base/java.util.ArrayList.forEach(ArrayList.java:1596)\nat org.testng.TestRunner.privateRun(TestRunner.java:739)\nat org.testng.TestRunner.run(TestRunner.java:614)\nat org.testng.SuiteRunner.runTest(SuiteRunner.java:421)\nat org.testng.SuiteRunner.runSequentially(SuiteRunner.java:413)\nat org.testng.SuiteRunner.privateRun(SuiteRunner.java:373)\nat org.testng.SuiteRunner.run(SuiteRunner.java:312)\nat org.testng.SuiteRunnerWorker.runSuite(SuiteRunnerWorker.java:52)\nat org.testng.SuiteRunnerWorker.run(SuiteRunnerWorker.java:95)\nat org.testng.TestNG.runSuitesSequentially(TestNG.java:1274)\nat org.testng.TestNG.runSuitesLocally(TestNG.java:1208)\nat org.testng.TestNG.runSuites(TestNG.java:1112)\nat org.testng.TestNG.run(TestNG.java:1079)\nat org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:308)\nat org.apache.maven.surefire.testng.TestNGXmlTestSuite.execute(TestNGXmlTestSuite.java:71)\nat org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:113)\nat org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)\nat org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)\nat org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)\nat org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)",
      "comment": null,
      "defectId": null,
      "automationTestId": "TC-EQU-RESP-UI-004",
      "executedAt": "2026-12-17T13:23:34"
    },
    {
      "id": 22466,
      "testId": "TC-EQU-RESP-UI-005",
      "title": "Служба відкриває форму запиту особи з трьома полями",
      "status": "FAIL",
      "actualResult": "Unknown canonical permission keys: [equipment-responsible.manage]\n            \n            \n              java.lang.IllegalArgumentException: Unknown canonical permission keys: [equipment-responsible.manage]\nat com.erp.fixtures.AccessFixture.ensureGrants(AccessFixture.java:172)\nat com.erp.fixtures.AccessFixture.ensureGrants(AccessFixture.java:133)\nat com.erp.fixtures.EquipmentServiceRequestFixture.grantLastActor(EquipmentServiceRequestFixture.java:171)\nat com.erp.fixtures.EquipmentResponsibilityFixture.serviceActor(EquipmentResponsibilityFixture.java:55)\nat com.erp.tests.ui.EquipmentResponsibilityUiTest.serviceCanOpenNewPersonRequestForm(EquipmentResponsibilityUiTest.java:111)\nat java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)\nat java.base/java.lang.reflect.Method.invoke(Method.java:580)\nat org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)\nat org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:686)\nat org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)\nat org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)\nat org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)\nat org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)\nat org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)\nat org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)\nat java.base/java.util.ArrayList.forEach(ArrayList.java:1596)\nat org.testng.TestRunner.privateRun(TestRunner.java:739)\nat org.testng.TestRunner.run(TestRunner.java:614)\nat org.testng.SuiteRunner.runTest(SuiteRunner.java:421)\nat org.testng.SuiteRunner.runSequentially(SuiteRunner.java:413)\nat org.testng.SuiteRunner.privateRun(SuiteRunner.java:373)\nat org.testng.SuiteRunner.run(SuiteRunner.java:312)\nat org.testng.SuiteRunnerWorker.runSuite(SuiteRunnerWorker.java:52)\nat org.testng.SuiteRunnerWorker.run(SuiteRunnerWorker.java:95)\nat org.testng.TestNG.runSuitesSequentially(TestNG.java:1274)\nat org.testng.TestNG.runSuitesLocally(TestNG.java:1208)\nat org.testng.TestNG.runSuites(TestNG.java:1112)\nat org.testng.TestNG.run(TestNG.java:1079)\nat org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:308)\nat org.apache.maven.surefire.testng.TestNGXmlTestSuite.execute(TestNGXmlTestSuite.java:71)\nat org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:113)\nat org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)\nat org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)\nat org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)\nat org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)",
      "comment": null,
      "defectId": null,
      "automationTestId": "TC-EQU-RESP-UI-005",
      "executedAt": "2026-12-17T13:25:05"
    }
  ]
}
```
