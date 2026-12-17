# Фактичні результати та докази

```json
{
  "run": "equipment-responsibility-dev-r2",
  "environment": "ERP dev",
  "summary": {
    "ignored": "0",
    "total": "13",
    "passed": "0",
    "failed": "5",
    "skipped": "8"
  },
  "results": [
    {
      "name": "columnsAndIndependentUiFilters",
      "status": "FAIL",
      "duration-ms": "10897",
      "started-at": "2026-12-17T13:23:05 EET",
      "finished-at": "2026-12-17T13:23:16 EET",
      "message": "Locator expected to be visible\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for getByRole(AriaRole.COLUMNHEADER, new Page.GetByRoleOptions().setName(\"Відповідальний\").setExact(true))"
    },
    {
      "name": "downloadedExcelContainsBothPeopleInTheirColumns",
      "status": "FAIL",
      "duration-ms": "6935",
      "started-at": "2026-12-17T13:23:34 EET",
      "finished-at": "2026-12-17T13:23:41 EET",
      "message": "Expecting actual:\n  {\"Інв. номер\"=0, \"Інв. номер комплекту\"=10, \"Відповідальна особа служби\"=12, \"Відповідальний\"=6, \"Категорія\"=3, \"Комплект\"=9, \"Локація\"=5, \"Найменування\"=1, \"Роль у комплекті\"=11, \"Серійний номер\"=4, \"Стан\"=8, \"Статус\"=7, \"Тип\"=2}\nto contain key:\n  \"У тимчасовому використанні\""
    },
    {
      "name": "ownerBulkShowsReadOnlyResponsibleAndTemporaryUse",
      "status": "FAIL",
      "duration-ms": "14705",
      "started-at": "2026-12-17T13:23:59 EET",
      "finished-at": "2026-12-17T13:24:13 EET",
      "message": "Unknown canonical permission keys: [equipment-assignment.update, employee.create]"
    },
    {
      "name": "serviceBulkHasResponsibleAndMixedWarning",
      "status": "FAIL",
      "duration-ms": "12426",
      "started-at": "2026-12-17T13:24:32 EET",
      "finished-at": "2026-12-17T13:24:45 EET",
      "message": "Unknown canonical permission keys: [equipment-responsible.manage]"
    },
    {
      "name": "serviceCanOpenNewPersonRequestForm",
      "status": "FAIL",
      "duration-ms": "11582",
      "started-at": "2026-12-17T13:25:05 EET",
      "finished-at": "2026-12-17T13:25:17 EET",
      "message": "Unknown canonical permission keys: [equipment-responsible.manage]"
    },
    {
      "name": "candidatesAndIndependentFilters",
      "status": "SKIP",
      "duration-ms": "0",
      "started-at": "2026-12-17T13:17:41 EET",
      "finished-at": "2026-12-17T13:17:41 EET",
      "message": "Connection timed out: getsockopt"
    },
    {
      "name": "concurrentIndependentFieldsDoNotLoseUpdates",
      "status": "SKIP",
      "duration-ms": "0",
      "started-at": "2026-12-17T13:18:33 EET",
      "finished-at": "2026-12-17T13:18:33 EET",
      "message": "Connection timed out: getsockopt"
    },
    {
      "name": "locationOwnerCanUseUnmarkedButCannotChangeResponsible",
      "status": "SKIP",
      "duration-ms": "0",
      "started-at": "2026-12-17T13:19:17 EET",
      "finished-at": "2026-12-17T13:19:17 EET",
      "message": "Connection timed out: getsockopt"
    },
    {
      "name": "mixedSelectionUpdatesOnlyMarkedAsset",
      "status": "SKIP",
      "duration-ms": "0",
      "started-at": "2026-12-17T13:19:49 EET",
      "finished-at": "2026-12-17T13:19:49 EET",
      "message": "Connection timed out: getsockopt"
    },
    {
      "name": "removingServiceClearsOnlyResponsible",
      "status": "SKIP",
      "duration-ms": "0",
      "started-at": "2026-12-17T13:20:22 EET",
      "finished-at": "2026-12-17T13:20:22 EET",
      "message": "Connection timed out: getsockopt"
    },
    {
      "name": "responsibleLifecyclePreservesTemporaryUse",
      "status": "SKIP",
      "duration-ms": "0",
      "started-at": "2026-12-17T13:21:35 EET",
      "finished-at": "2026-12-17T13:21:35 EET",
      "message": "Connection timed out: getsockopt"
    },
    {
      "name": "returnAllowsRelocationAndKeepsResponsible",
      "status": "SKIP",
      "duration-ms": "0",
      "started-at": "2026-12-17T13:22:38 EET",
      "finished-at": "2026-12-17T13:22:38 EET",
      "message": "Connection timed out: getsockopt"
    },
    {
      "name": "serviceCannotAssignOrReturnTemporaryUse",
      "status": "SKIP",
      "duration-ms": "0",
      "started-at": "2026-12-17T13:22:51 EET",
      "finished-at": "2026-12-17T13:22:51 EET",
      "message": "Connection timed out: getsockopt"
    }
  ],
  "configurationFailures": [
    {
      "name": "arrange",
      "status": "FAIL",
      "duration-ms": "43765",
      "started-at": "2026-12-17T13:16:57 EET",
      "finished-at": "2026-12-17T13:17:41 EET",
      "message": "Connection timed out: getsockopt"
    }
  ],
  "cleanup": [
    {
      "name": "Cleanup test data",
      "status": "passed"
    },
    {
      "name": "Cleanup test data",
      "status": "passed"
    },
    {
      "name": "cleanup",
      "status": "passed"
    },
    {
      "name": "Cleanup: return temporary use, remove own people, then verified fixture cleanup",
      "status": "passed"
    },
    {
      "name": "Cleanup: власні request/equipment/actors/services/locations; повторні GET",
      "status": "passed"
    },
    {
      "name": "API: cleanup tracked test users",
      "status": "passed"
    },
    {
      "name": "Cleanup власних акторів, одиниць, моделей і локацій з GET",
      "status": "passed"
    },
    {
      "name": "API: cleanup tracked test users",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "broken",
      "statusDetails": {
        "known": false,
        "muted": false,
        "flaky": false,
        "message": "Connection timed out: getsockopt",
        "trace": "java.net.ConnectException: Connection timed out: getsockopt\r\n\tat java.base/sun.nio.ch.Net.pollConnect(Native Method)\r\n\tat java.base/sun.nio.ch.Net.pollConnectNow(Net.java:682)\r\n\tat java.base/sun.nio.ch.NioSocketImpl.timedFinishConnect(NioSocketImpl.java:549)\r\n\tat java.base/sun.nio.ch.NioSocketImpl.connect(NioSocketImpl.java:592)\r\n\tat java.base/java.net.SocksSocketImpl.connect(SocksSocketImpl.java:327)\r\n\tat java.base/java.net.Socket.connect(Socket.java:751)\r\n\tat org.apache.http.conn.ssl.SSLSocketFactory.connectSocket(SSLSocketFactory.java:543)\r\n\tat org.apache.http.conn.ssl.SSLSocketFactory.connectSocket(SSLSocketFactory.java:415)\r\n\tat org.apache.http.impl.conn.DefaultClientConnectionOperator.openConnection(DefaultClientConnectionOperator.java:180)\r\n\tat org.apache.http.impl.conn.ManagedClientConnectionImpl.open(ManagedClientConnectionImpl.java:326)\r\n\tat org.apache.http.impl.client.DefaultRequestDirector.tryConnect(DefaultRequestDirector.java:605)\r\n\tat org.apache.http.impl.client.DefaultRequestDirector.execute(DefaultRequestDirector.java:440)\r\n\tat org.apache.http.impl.client.AbstractHttpClient.doExecute(AbstractHttpClient.java:835)\r\n\tat org.apache.http.impl.client.CloseableHttpClient.execute(CloseableHttpClient.java:83)\r\n\tat io.restassured.internal.RestAssuredHttpBuilder.doRequest(RestAssuredHttpBuilder.java:141)\r\n\tat io.restassured.internal.http.HTTPBuilder.doRequest(HTTPBuilder.java:496)\r\n\tat io.restassured.internal.http.HTTPBuilder.request(HTTPBuilder.java:453)\r\n\tat io.restassured.internal.http.HTTPBuilder$request$2.call(Unknown Source)\r\n\tat org.codehaus.groovy.runtime.callsite.CallSiteArray.defaultCall(CallSiteArray.java:45)\r\n\tat org.codehaus.groovy.runtime.callsite.AbstractCallSite.call(AbstractCallSite.java:125)\r\n\tat org.codehaus.groovy.runtime.callsite.AbstractCallSite.call(AbstractCallSite.java:166)\r\n\tat io.restassured.internal.RequestSpecificationImpl.sendHttpRequest(RequestSpecificationImpl.groovy:1480)\r\n\tat io.restassured.internal.RequestSpecificationImpl.this$2$sendHttpRequest(RequestSpecificationImpl.groovy)\r\n\tat java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)\r\n\tat java.base/java.lang.reflect.Method.invoke(Method.java:580)\r\n\tat org.codehaus.groovy.reflection.CachedMethod.invoke(CachedMethod.java:343)\r\n\tat groovy.lang.MetaMethod.doMethodInvoke(MetaMethod.java:328)\r\n\tat groovy.lang.MetaClassImpl.doInvokeMethod(MetaClassImpl.java:1333)\r\n\tat groovy.lang.MetaClassImpl.invokeMethod(MetaClassImpl.java:1088)\r\n\tat groovy.lang.MetaClassImpl.invokeMethod(MetaClassImpl.java:1007)\r\n\tat groovy.lang.MetaClassImpl.invokeMethod(MetaClassImpl.java:790)\r\n\tat io.restassured.internal.RequestSpecificationImpl.invokeMethod(RequestSpecificationImpl.groovy)\r\n\tat org.codehaus.groovy.runtime.callsite.PogoInterceptableSite.call(PogoInterceptableSite.java:46)\r\n\tat org.codehaus.groovy.runtime.callsite.PogoInterceptableSite.callCurrent(PogoInterceptableSite.java:57)\r\n\tat org.codehaus.groovy.runtime.callsite.CallSiteArray.defaultCallCurrent(CallSiteArray.java:49)\r\n\tat org.codehaus.groovy.runtime.callsite.AbstractCallSite.callCurrent(AbstractCallSite.java:171)\r\n\tat io.restassured.internal.RequestSpecificationImpl.sendRequest(RequestSpecificationImpl.groovy:1229)\r\n\tat io.restassured.internal.RequestSpecificationImpl.this$2$sendRequest(RequestSpecificationImpl.groovy)\r\n\tat java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)\r\n\tat java.base/java.lang.reflect.Method.invoke(Method.java:580)\r\n\tat org.codehaus.groovy.reflection.CachedMethod.invoke(CachedMethod.java:343)\r\n\tat groovy.lang.MetaMethod.doMethodInvoke(MetaMethod.java:328)\r\n\tat groovy.lang.MetaClassImpl.doInvokeMethod(MetaClassImpl.java:1333)\r\n\tat groovy.lang.MetaClassImpl.invokeMethod(MetaClassImpl.java:1088)\r\n\tat groovy.lang.MetaClassImpl.invokeMethod(MetaClassImpl.java:1007)\r\n\tat groovy.lang.MetaClassImpl.invokeMethod(MetaClassImpl.java:790)\r\n\tat io.restassured.internal.RequestSpecificationImpl.invokeMethod(RequestSpecificationImpl.groovy)\r\n\tat org.codehaus.groovy.runtime.callsite.PogoInterceptableSite.call(PogoInterceptableSite.java:46)\r\n\tat org.codehaus.groovy.runtime.callsite.CallSiteArray.defaultCall(CallSiteArray.java:45)\r\n\tat org.codehaus.groovy.runtime.callsite.AbstractCallSite.call(AbstractCallSite.java:125)\r\n\tat org.codehaus.groovy.runtime.callsite.AbstractCallSite.call(AbstractCallSite.java:166)\r\n\tat io.restassured.internal.filter.SendRequestFilter.filter(SendRequestFilter.groovy:30)\r\n\tat io.restassured.filter.Filter$filter$0.call(Unknown Source)\r\n\tat org.codehaus.groovy.runtime.callsite.CallSiteArray.defaultCall(CallSiteArray.java:45)\r\n\tat io.restassured.filter.Filter$filter.call(Unknown Source)\r\n\tat io.restassured.internal.filter.FilterContextImpl.next(FilterContextImpl.groovy:72)\r\n\tat io.restassured.filter.time.TimingFilter.filter(TimingFilter.java:56)\r\n\tat io.restassured.filter.Filter$filter.call(Unknown Source)\r\n\tat org.codehaus.groovy.runtime.callsite.CallSiteArray.defaultCall(CallSiteArray.java:45)\r\n\tat io.restassured.filter.Filter$filter$0.call(Unknown Source)\r\n\tat io.restassured.internal.filter.FilterContextImpl.next(FilterContextImpl.groovy:72)\r\n\tat io.restassured.filter.FilterContext$next.call(Unknown Source)\r\n\tat org.codehaus.groovy.runtime.callsite.CallSiteArray.defaultCall(CallSiteArray.java:45)\r\n\tat org.codehaus.groovy.runtime.callsite.AbstractCallSite.call(AbstractCallSite.java:125)\r\n\tat org.codehaus.groovy.runtime.callsite.AbstractCallSite.call(AbstractCallSite.java:148)\r\n\tat io.restassured.internal.filter.CsrfFilter.filter(CsrfFilter.groovy:70)\r\n\tat io.restassured.filter.Filter$filter$0.call(Unknown Source)\r\n\tat org.codehaus.groovy.runtime.callsite.CallSiteArray.defaultCall(CallSiteArray.java:45)\r\n\tat io.restassured.filter.Filter$filter.call(Unknown Source)\r\n\tat io.restassured.internal.filter.FilterContextImpl.next(FilterContextImpl.groovy:72)\r\n\tat io.restassured.filter.log.RequestLoggingFilter.filter(RequestLoggingFilter.java:148)\r\n\tat com.erp.api.clients.SafeHttpDiagnosticsFilter.filter(SafeHttpDiagnosticsFilter.java:48)\r\n\tat io.restassured.filter.Filter$filter.call(Unknown Source)\r\n\tat org.codehaus.groovy.runtime.callsite.CallSiteArray.defaultCall(CallSiteArray.java:45)\r\n\tat org.codehaus.groovy.runtime.callsite.AbstractCallSite.call(AbstractCallSite.java:125)\r\n\tat org.codehaus.groovy.runtime.callsite.AbstractCallSite.call(AbstractCallSite.java:157)\r\n\tat io.restassured.internal.filter.FilterContextImpl.next(FilterContextImpl.groovy:72)\r\n\tat io.restassured.filter.FilterContext$next.call(Unknown Source)\r\n\tat org.codehaus.groovy.runtime.callsite.CallSiteArray.defaultCall(CallSiteArray.java:45)\r\n\tat org.codehaus.groovy.runtime.callsite.AbstractCallSite.call(AbstractCallSite.java:125)\r\n\tat org.codehaus.groovy.runtime.callsite.AbstractCallSite.call(AbstractCallSite.java:148)\r\n\tat io.restassured.internal.RequestSpecificationImpl.applyPathParamsAndSendRequest(RequestSpecificationImpl.groovy:1704)\r\n\tat io.restassured.internal.RequestSpecificationImpl.this$2$applyPathParamsAndSendRequest(RequestSpecificationImpl.groovy)\r\n\tat java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)\r\n\tat java.base/java.lang.reflect.Method.invoke(Method.java:580)\r\n\tat org.codehaus.groovy.reflection.CachedMethod.invoke(CachedMethod.java:343)\r\n\tat groovy.lang.MetaMethod.doMethodInvoke(MetaMethod.java:328)\r\n\tat groovy.lang.MetaClassImpl.doInvokeMethod(MetaClassImpl.java:1333)\r\n\tat groovy.lang.MetaClassImpl.invokeMethod(MetaClassImpl.java:1088)\r\n\tat groovy.lang.MetaClassImpl.invokeMethod(MetaClassImpl.java:1007)\r\n\tat groovy.lang.MetaClassImpl.invokeMethod(MetaClassImpl.java:790)\r\n\tat io.restassured.internal.RequestSpecificationImpl.invokeMethod(RequestSpecificationImpl.groovy)\r\n\tat org.codehaus.groovy.runtime.callsite.PogoInterceptableSite.call(PogoInterceptableSite.java:46)\r\n\tat org.codehaus.groovy.runtime.callsite.PogoInterceptableSite.callCurrent(PogoInterceptableSite.java:57)\r\n\tat org.codehaus.groovy.runtime.callsite.CallSiteArray.defaultCallCurrent(CallSiteArray.java:49)\r\n\tat org.codehaus.groovy.runtime.callsite.AbstractCallSite.callCurrent(AbstractCallSite.java:171)\r\n\tat org.codehaus.groovy.runtime.callsite.AbstractCallSite.callCurrent(AbstractCallSite.java:203)\r\n\tat io.restassured.internal.RequestSpecificationImpl.applyPathParamsAndSendRequest(RequestSpecificationImpl.groovy:1710)\r\n\tat io.restassured.internal.RequestSpecificationImpl.this$2$applyPathParamsAndSendRequest(RequestSpecificationImpl.groovy)\r\n\tat java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)\r\n\tat java.base/java.lang.reflect.Method.invoke(Method.java:580)\r\n\tat org.codehaus.groovy.reflection.CachedMethod.invoke(CachedMethod.java:343)\r\n\tat groovy.lang.MetaMethod.doMethodInvoke(MetaMethod.java:328)\r\n\tat groovy.lang.MetaClassImpl.doInvokeMethod(MetaClassImpl.java:1333)\r\n\tat groovy.lang.MetaClassImpl.invokeMethod(MetaClassImpl.java:1088)\r\n\tat groovy.lang.MetaClassImpl.invokeMethod(MetaClassImpl.java:1007)\r\n\tat groovy.lang.MetaClassImpl.invokeMethod(MetaClassImpl.java:790)\r\n\tat io.restassured.internal.RequestSpecificationImpl.invokeMethod(RequestSpecificationImpl.groovy)\r\n\tat org.codehaus.groovy.runtime.callsite.PogoInterceptableSite.call(PogoInterceptableSite.java:46)\r\n\tat org.codehaus.groovy.runtime.callsite.PogoInterceptableSite.callCurrent(PogoInterceptableSite.java:57)\r\n\tat org.codehaus.groovy.runtime.callsite.CallSiteArray.defaultCallCurrent(CallSiteArray.java:49)\r\n\tat org.codehaus.groovy.runtime.callsite.AbstractCallSite.callCurrent(AbstractCallSite.java:171)\r\n\tat org.codehaus.groovy.runtime.callsite.AbstractCallSite.callCurrent(AbstractCallSite.java:203)\r\n\tat io.restassured.internal.RequestSpecificationImpl.get(RequestSpecificationImpl.groovy:172)\r\n\tat io.restassured.internal.RequestSpecificationImpl.get(RequestSpecificationImpl.groovy)\r\n\tat com.erp.utils.auth.PlaywrightSessionProvider.verifyApiSession(PlaywrightSessionProvider.java:260)\r\n\tat com.erp.utils.auth.PlaywrightSessionProvider.waitForAuthenticatedSession(PlaywrightSessionProvider.java:175)\r\n\tat com.erp.utils.auth.PlaywrightSessionProvider.loginInternal(PlaywrightSessionProvider.java:113)\r\n\tat com.erp.utils.auth.PlaywrightSessionProvider.getSession(PlaywrightSessionProvider.java:62)\r\n\tat com.erp.utils.auth.AuthService.loginWithRedirectUri(AuthService.java:582)\r\n\tat com.erp.utils.auth.AuthService.getSessionForUser(AuthService.java:111)\r\n\tat com.erp.utils.auth.AuthService.getSessionForUser(AuthService.java:90)\r\n\tat com.erp.api.clients.ApiExecutor.lambda$getSessionForRole$2(ApiExecutor.java:130)\r\n\tat java.base/java.util.concurrent.ConcurrentHashMap.computeIfAbsent(ConcurrentHashMap.java:1708)\r\n\tat com.erp.api.clients.ApiExecutor.getSessionForRole(ApiExecutor.java:127)\r\n\tat com.erp.api.clients.ApiExecutor.executeWithSessionRetry(ApiExecutor.java:182)\r\n\tat com.erp.api.clients.ApiExecutor.execute(ApiExecutor.java:60)\r\n\tat com.erp.api.clients.ApiExecutor.execute(ApiExecutor.java:78)\r\n\tat com.erp.fixtures.StorageFixture.createStorage(StorageFixture.java:127)\r\n\tat com.erp.fixtures.StorageFixture.createRootStorage(StorageFixture.java:137)\r\n\tat com.erp.fixtures.EquipmentQuantityFixture.prepare(EquipmentQuantityFixture.java:53)\r\n\tat com.erp.fixtures.EquipmentBulkEditFixture.prepare(EquipmentBulkEditFixture.java:33)\r\n\tat com.erp.fixtures.EquipmentServiceRequestFixture.prepare(EquipmentServiceRequestFixture.java:39)\r\n\tat com.erp.fixtures.EquipmentResponsibilityFixture.prepare(EquipmentResponsibilityFixture.java:30)\r\n\tat com.erp.tests.functional.equipment.EquipmentResponsibilityApiTest.arrange(EquipmentResponsibilityApiTest.java:19)\r\n\tat java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)\r\n\tat java.base/java.lang.reflect.Method.invoke(Method.java:580)\r\n\tat org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)\r\n\tat org.testng.internal.invokers.MethodInvocationHelper.invokeMethodConsideringTimeout(MethodInvocationHelper.java:71)\r\n\tat org.testng.internal.invokers.ConfigInvoker.invokeConfigurationMethod(ConfigInvoker.java:400)\r\n\tat org.testng.internal.invokers.ConfigInvoker.invokeConfigurations(ConfigInvoker.java:333)\r\n\tat org.testng.internal.invokers.TestInvoker.runConfigMethods(TestInvoker.java:833)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:600)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)\r\n\tat org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)\r\n\tat org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)\r\n\tat org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)\r\n\tat org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)\r\n\tat java.base/java.util.ArrayList.forEach(ArrayList.java:1596)\r\n\tat org.testng.TestRunner.privateRun(TestRunner.java:739)\r\n\tat org.testng.TestRunner.run(TestRunner.java:614)\r\n\tat org.testng.SuiteRunner.runTest(SuiteRunner.java:421)\r\n\tat org.testng.SuiteRunner.runSequentially(SuiteRunner.java:413)\r\n\tat org.testng.SuiteRunner.privateRun(SuiteRunner.java:373)\r\n\tat org.testng.SuiteRunner.run(SuiteRunner.java:312)\r\n\tat org.testng.SuiteRunnerWorker.runSuite(SuiteRunnerWorker.java:52)\r\n\tat org.testng.SuiteRunnerWorker.run(SuiteRunnerWorker.java:95)\r\n\tat org.testng.TestNG.runSuitesSequentially(TestNG.java:1274)\r\n\tat org.testng.TestNG.runSuitesLocally(TestNG.java:1208)\r\n\tat org.testng.TestNG.runSuites(TestNG.java:1112)\r\n\tat org.testng.TestNG.run(TestNG.java:1079)\r\n\tat org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:308)\r\n\tat org.apache.maven.surefire.testng.TestNGXmlTestSuite.execute(TestNGXmlTestSuite.java:71)\r\n\tat org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:113)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)\r\n"
      }
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "Cleanup test data",
      "status": "passed"
    },
    {
      "name": "cleanup",
      "status": "passed"
    },
    {
      "name": "Cleanup: return temporary use, remove own people, then verified fixture cleanup",
      "status": "passed"
    },
    {
      "name": "Cleanup: власні request/equipment/actors/services/locations; повторні GET",
      "status": "passed"
    },
    {
      "name": "API: cleanup tracked test users",
      "status": "passed"
    },
    {
      "name": "Cleanup власних акторів, одиниць, моделей і локацій з GET",
      "status": "passed"
    },
    {
      "name": "API: cleanup tracked test users",
      "status": "passed"
    },
    {
      "name": "Cleanup test data",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "Cleanup test data",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "cleanup",
      "status": "passed"
    },
    {
      "name": "Cleanup: return temporary use, remove own people, then verified fixture cleanup",
      "status": "passed"
    },
    {
      "name": "Cleanup: власні request/equipment/actors/services/locations; повторні GET",
      "status": "passed"
    },
    {
      "name": "API: cleanup tracked test users",
      "status": "passed"
    },
    {
      "name": "Cleanup власних акторів, одиниць, моделей і локацій з GET",
      "status": "passed"
    },
    {
      "name": "API: cleanup tracked test users",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "Cleanup test data",
      "status": "passed"
    },
    {
      "name": "API: cleanup tracked test users",
      "status": "passed"
    },
    {
      "name": "cleanup",
      "status": "passed"
    },
    {
      "name": "Cleanup: return temporary use, remove own people, then verified fixture cleanup",
      "status": "passed"
    },
    {
      "name": "Cleanup: власні request/equipment/actors/services/locations; повторні GET",
      "status": "passed"
    },
    {
      "name": "API: cleanup tracked test users",
      "status": "passed"
    },
    {
      "name": "Cleanup власних акторів, одиниць, моделей і локацій з GET",
      "status": "passed"
    },
    {
      "name": "API: cleanup tracked test users",
      "status": "passed"
    },
    {
      "name": "Cleanup test data",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "Cleanup test data",
      "status": "passed"
    },
    {
      "name": "cleanup",
      "status": "passed"
    },
    {
      "name": "Cleanup: return temporary use, remove own people, then verified fixture cleanup",
      "status": "passed"
    },
    {
      "name": "Cleanup: власні request/equipment/actors/services/locations; повторні GET",
      "status": "passed"
    },
    {
      "name": "API: cleanup tracked test users",
      "status": "passed"
    },
    {
      "name": "Cleanup власних акторів, одиниць, моделей і локацій з GET",
      "status": "passed"
    },
    {
      "name": "API: cleanup tracked test users",
      "status": "passed"
    },
    {
      "name": "Cleanup test data",
      "status": "passed"
    },
    {
      "name": "cleanup",
      "status": "passed"
    },
    {
      "name": "Cleanup: return temporary use, remove own people, then verified fixture cleanup",
      "status": "passed"
    },
    {
      "name": "Cleanup: власні request/equipment/actors/services/locations; повторні GET",
      "status": "passed"
    },
    {
      "name": "API: cleanup tracked test users",
      "status": "passed"
    },
    {
      "name": "Cleanup власних акторів, одиниць, моделей і локацій з GET",
      "status": "passed"
    },
    {
      "name": "API: cleanup tracked test users",
      "status": "passed"
    },
    {
      "name": "cleanup",
      "status": "passed"
    },
    {
      "name": "Cleanup: return temporary use, remove own people, then verified fixture cleanup",
      "status": "passed"
    },
    {
      "name": "Cleanup: власні request/equipment/actors/services/locations; повторні GET",
      "status": "passed"
    },
    {
      "name": "API: cleanup tracked test users",
      "status": "passed"
    },
    {
      "name": "Cleanup власних акторів, одиниць, моделей і локацій з GET",
      "status": "passed"
    },
    {
      "name": "API: cleanup tracked test users",
      "status": "passed"
    },
    {
      "name": "Cleanup test data",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "cleanup",
      "status": "passed"
    },
    {
      "name": "Cleanup: return temporary use, remove own people, then verified fixture cleanup",
      "status": "passed"
    },
    {
      "name": "Cleanup: власні request/equipment/actors/services/locations; повторні GET",
      "status": "passed"
    },
    {
      "name": "API: cleanup tracked test users",
      "status": "passed"
    },
    {
      "name": "Cleanup власних акторів, одиниць, моделей і локацій з GET",
      "status": "passed"
    },
    {
      "name": "API: cleanup tracked test users",
      "status": "passed"
    },
    {
      "name": "cleanup",
      "status": "passed"
    },
    {
      "name": "Cleanup: return temporary use, remove own people, then verified fixture cleanup",
      "status": "passed"
    },
    {
      "name": "Cleanup: власні request/equipment/actors/services/locations; повторні GET",
      "status": "passed"
    },
    {
      "name": "API: cleanup tracked test users",
      "status": "passed"
    },
    {
      "name": "Cleanup власних акторів, одиниць, моделей і локацій з GET",
      "status": "passed"
    },
    {
      "name": "API: cleanup tracked test users",
      "status": "passed"
    },
    {
      "name": "Cleanup test data",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "cleanup",
      "status": "passed"
    },
    {
      "name": "Cleanup: return temporary use, remove own people, then verified fixture cleanup",
      "status": "passed"
    },
    {
      "name": "Cleanup: власні request/equipment/actors/services/locations; повторні GET",
      "status": "passed"
    },
    {
      "name": "API: cleanup tracked test users",
      "status": "passed"
    },
    {
      "name": "Cleanup власних акторів, одиниць, моделей і локацій з GET",
      "status": "passed"
    },
    {
      "name": "API: cleanup tracked test users",
      "status": "passed"
    },
    {
      "name": "cleanup",
      "status": "passed"
    },
    {
      "name": "Cleanup: return temporary use, remove own people, then verified fixture cleanup",
      "status": "passed"
    },
    {
      "name": "Cleanup: власні request/equipment/actors/services/locations; повторні GET",
      "status": "passed"
    },
    {
      "name": "API: cleanup tracked test users",
      "status": "passed"
    },
    {
      "name": "Cleanup власних акторів, одиниць, моделей і локацій з GET",
      "status": "passed"
    },
    {
      "name": "API: cleanup tracked test users",
      "status": "passed"
    },
    {
      "name": "Cleanup test data",
      "status": "passed"
    },
    {
      "name": "cleanup",
      "status": "passed"
    },
    {
      "name": "Cleanup: return temporary use, remove own people, then verified fixture cleanup",
      "status": "passed"
    },
    {
      "name": "Cleanup: власні request/equipment/actors/services/locations; повторні GET",
      "status": "passed"
    },
    {
      "name": "API: cleanup tracked test users",
      "status": "passed"
    },
    {
      "name": "Cleanup власних акторів, одиниць, моделей і локацій з GET",
      "status": "passed"
    },
    {
      "name": "API: cleanup tracked test users",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "cleanup",
      "status": "passed"
    },
    {
      "name": "Cleanup: return temporary use, remove own people, then verified fixture cleanup",
      "status": "passed"
    },
    {
      "name": "Cleanup: власні request/equipment/actors/services/locations; повторні GET",
      "status": "passed"
    },
    {
      "name": "API: cleanup tracked test users",
      "status": "passed"
    },
    {
      "name": "Cleanup власних акторів, одиниць, моделей і локацій з GET",
      "status": "passed"
    },
    {
      "name": "API: cleanup tracked test users",
      "status": "passed"
    },
    {
      "name": "Cleanup test data",
      "status": "passed"
    }
  ],
  "evidence": [
    {
      "name": "TC-EQU-RESP-UI-002 - failure",
      "file": "artifacts/9d118f1b-9b32-40e8-a358-32830359d65d-attachment.png"
    },
    {
      "name": "TC-EQU-RESP-UI-001 - failure",
      "file": "artifacts/09071dd5-b9e9-41bb-aadd-092517eb70ff-attachment.png"
    },
    {
      "name": "Service request cleanup",
      "content": "requests=[], services=[18425, 18426], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-fc1be33b, locations=[18421, 18422, 18423, 18424], deleted equipment=[4228], retained retired history=[], errors=0"
    },
    {
      "name": "Return HTTP",
      "content": "{\"id\":4212,\"name\":\"eqqty-41b0559b-assigned\",\"modelId\":2333,\"modelName\":\"eqqty-41b0559b-assigned\",\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2510\",\"serialNumber\":null,\"imagePath\":null,\"category\":{\"id\":714,\"name\":\"eqqty-41b0559b\"},\"status\":\"AVAILABLE\",\"state\":\"ISSUED\",\"provider\":\"GOVERNMENT\",\"storage\":{\"id\":18374,\"name\":\"eqqty-41b0559b-target-loc_1797506582301_T1\"},\"route\":null,\"service\":{\"id\":18377,\"name\":\"eqqty-41b0559b-service-A-loc_1797506583934_T1\"},\"serviceCategory\":null,\"currentAssignee\":null,\"responsiblePerson\":{\"id\":479,\"name\":\"eqqty-41b0559b-remote-person\"},\"nonSeries\":false,\"kitId\":null,\"kit\":null,\"hasKitDebt\":false,\"kitDebtId\":null,\"parameters\":{},\"description\":\"eqqty-41b0559b description\",\"assignments\":[{\"id\":8124,\"assignee\":{\"id\":478,\"name\":\"eqqty-41b0559b-local-person\"},\"assignedAt\":\"2026-12-17T11:23:08.715Z\",\"returnedAt\":\"2026-12-17T11:23:18.103Z\",\"assignedBy\":{\"username\":\"vector\"},\"note\":\"eqqty-41b0559b\"}]}"
    },
    {
      "name": "Service request cleanup",
      "content": "requests=[], services=[18377, 18378], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-41b0559b, locations=[18373, 18374, 18375, 18376], deleted equipment=[4213, 4212], retained retired history=[], errors=0"
    },
    {
      "name": "TC-EQU-RESP-UI-005 - failure",
      "file": "artifacts/60b62213-8d9d-4c2e-930d-a249a2e2690e-attachment.png"
    },
    {
      "name": "Service request cleanup",
      "content": "requests=[], services=[18315, 18316], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-6e61eea8, locations=[18311, 18312, 18313, 18314], deleted equipment=[], retained retired history=[], errors=0"
    },
    {
      "name": "Temporary use HTTP",
      "content": "{\"id\":4217,\"name\":\"eqqty-df2b8fea-excel\",\"modelId\":2338,\"modelName\":\"eqqty-df2b8fea-excel\",\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2515\",\"serialNumber\":null,\"imagePath\":null,\"category\":{\"id\":716,\"name\":\"eqqty-df2b8fea\"},\"status\":\"ASSIGNED\",\"state\":\"ASSIGNED\",\"provider\":\"GOVERNMENT\",\"storage\":{\"id\":18386,\"name\":\"eqqty-df2b8fea-target-loc_1797506612348_T1\"},\"route\":null,\"service\":{\"id\":18389,\"name\":\"eqqty-df2b8fea-service-A-loc_1797506613720_T1\"},\"serviceCategory\":null,\"currentAssignee\":{\"id\":482,\"name\":\"eqqty-df2b8fea-local-person\"},\"responsiblePerson\":{\"id\":483,\"name\":\"eqqty-df2b8fea-remote-person\"},\"nonSeries\":false,\"kitId\":null,\"kit\":null,\"hasKitDebt\":false,\"kitDebtId\":null,\"parameters\":{},\"description\":\"eqqty-df2b8fea description\",\"assignments\":[{\"id\":8133,\"assignee\":{\"id\":482,\"name\":\"eqqty-df2b8fea-local-person\"},\"assignedAt\":\"2026-12-17T11:23:36.506Z\",\"returnedAt\":null,\"assignedBy\":{\"username\":\"vector\"},\"note\":\"eqqty-df2b8fea\"}]}"
    },
    {
      "name": "TC-EQU-RESP-UI-004 — export button",
      "file": "artifacts/4e9f346c-489a-43c7-8742-8767117e76f1-attachment.png"
    },
    {
      "name": "Downloaded service assets",
      "file": "artifacts/f9c04a2c-2be6-4073-8868-da072a2f323d-attachment.xlsx"
    },
    {
      "name": "Workbook headers",
      "content": "{Інв. номер=0, Найменування=1, Тип=2, Категорія=3, Серійний номер=4, Локація=5, Відповідальний=6, Статус=7, Стан=8, Комплект=9, Інв. номер комплекту=10, Роль у комплекті=11, Відповідальна особа служби=12}"
    },
    {
      "name": "TC-EQU-RESP-UI-004 - failure",
      "file": "artifacts/aff820cf-0eac-452e-9655-98f213ef6fe3-attachment.png"
    },
    {
      "name": "Responsible HTTP",
      "content": "{\"changed\":1}"
    },
    {
      "name": "Service request cleanup",
      "content": "requests=[], services=[], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-2d1d93c0, locations=[], deleted equipment=[], retained retired history=[], errors=0"
    },
    {
      "name": "Temporary use HTTP",
      "content": "{\"id\":4212,\"name\":\"eqqty-41b0559b-assigned\",\"modelId\":2333,\"modelName\":\"eqqty-41b0559b-assigned\",\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2510\",\"serialNumber\":null,\"imagePath\":null,\"category\":{\"id\":714,\"name\":\"eqqty-41b0559b\"},\"status\":\"ASSIGNED\",\"state\":\"ASSIGNED\",\"provider\":\"GOVERNMENT\",\"storage\":{\"id\":18374,\"name\":\"eqqty-41b0559b-target-loc_1797506582301_T1\"},\"route\":null,\"service\":{\"id\":18377,\"name\":\"eqqty-41b0559b-service-A-loc_1797506583934_T1\"},\"serviceCategory\":null,\"currentAssignee\":{\"id\":478,\"name\":\"eqqty-41b0559b-local-person\"},\"responsiblePerson\":{\"id\":479,\"name\":\"eqqty-41b0559b-remote-person\"},\"nonSeries\":false,\"kitId\":null,\"kit\":null,\"hasKitDebt\":false,\"kitDebtId\":null,\"parameters\":{},\"description\":\"eqqty-41b0559b description\",\"assignments\":[{\"id\":8124,\"assignee\":{\"id\":478,\"name\":\"eqqty-41b0559b-local-person\"},\"assignedAt\":\"2026-12-17T11:23:08.715Z\",\"returnedAt\":null,\"assignedBy\":{\"username\":\"vector\"},\"note\":\"eqqty-41b0559b\"}]}"
    },
    {
      "name": "TC-EQU-RESP-UI-003 — assignment columns",
      "file": "artifacts/00084027-3962-43e5-a540-752d78ce8b69-attachment.png"
    },
    {
      "name": "TC-EQU-RESP-UI-003 - failure",
      "file": "artifacts/605871c7-47c7-488d-b977-dd3717598bfe-attachment.png"
    },
    {
      "name": "Responsible HTTP",
      "content": "{\"changed\":1}"
    },
    {
      "name": "Return HTTP",
      "content": "{\"id\":4217,\"name\":\"eqqty-df2b8fea-excel\",\"modelId\":2338,\"modelName\":\"eqqty-df2b8fea-excel\",\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2515\",\"serialNumber\":null,\"imagePath\":null,\"category\":{\"id\":716,\"name\":\"eqqty-df2b8fea\"},\"status\":\"AVAILABLE\",\"state\":\"ISSUED\",\"provider\":\"GOVERNMENT\",\"storage\":{\"id\":18386,\"name\":\"eqqty-df2b8fea-target-loc_1797506612348_T1\"},\"route\":null,\"service\":{\"id\":18389,\"name\":\"eqqty-df2b8fea-service-A-loc_1797506613720_T1\"},\"serviceCategory\":null,\"currentAssignee\":null,\"responsiblePerson\":{\"id\":483,\"name\":\"eqqty-df2b8fea-remote-person\"},\"nonSeries\":false,\"kitId\":null,\"kit\":null,\"hasKitDebt\":false,\"kitDebtId\":null,\"parameters\":{},\"description\":\"eqqty-df2b8fea description\",\"assignments\":[{\"id\":8133,\"assignee\":{\"id\":482,\"name\":\"eqqty-df2b8fea-local-person\"},\"assignedAt\":\"2026-12-17T11:23:36.506Z\",\"returnedAt\":\"2026-12-17T11:23:43.575Z\",\"assignedBy\":{\"username\":\"vector\"},\"note\":\"eqqty-df2b8fea\"}]}"
    },
    {
      "name": "Service request cleanup",
      "content": "requests=[], services=[18389, 18390], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-df2b8fea, locations=[18385, 18386, 18387, 18388], deleted equipment=[4217], retained retired history=[], errors=0"
    },
    {
      "name": "Service request cleanup",
      "content": "requests=[], services=[18365, 18366], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-4e3fd4bd, locations=[18361, 18362, 18363, 18364], deleted equipment=[], retained retired history=[], errors=0"
    },
    {
      "name": "Service request cleanup",
      "content": "requests=[], services=[18327, 18328], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-711750cf, locations=[18323, 18324, 18325, 18326], deleted equipment=[], retained retired history=[], errors=0"
    },
    {
      "name": "Service request cleanup",
      "content": "requests=[], services=[18353, 18355], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-587b56b3, locations=[18348, 18349, 18350, 18351], deleted equipment=[], retained retired history=[], errors=0"
    },
    {
      "name": "Service request cleanup",
      "content": "requests=[], services=[18413, 18414], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-1fa2fe07, locations=[18409, 18410, 18411, 18412], deleted equipment=[4225, 4224], retained retired history=[], errors=0"
    },
    {
      "name": "Service request cleanup",
      "content": "requests=[], services=[18401, 18402], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-2a382de5, locations=[18397, 18398, 18399, 18400], deleted equipment=[4221], retained retired history=[], errors=0"
    },
    {
      "name": "Service request cleanup",
      "content": "requests=[], services=[18321, 18322], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-f5621b4b, locations=[18317, 18318, 18319, 18320], deleted equipment=[], retained retired history=[], errors=0"
    },
    {
      "name": "Service request cleanup",
      "content": "requests=[], services=[18345, 18346], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-501dd4ee, locations=[18338, 18340, 18341, 18342], deleted equipment=[], retained retired history=[], errors=0"
    },
    {
      "name": "Service request cleanup",
      "content": "requests=[], services=[18333, 18334], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-7c69af0e, locations=[18329, 18330, 18331, 18332], deleted equipment=[], retained retired history=[], errors=0"
    }
  ]
}
```
