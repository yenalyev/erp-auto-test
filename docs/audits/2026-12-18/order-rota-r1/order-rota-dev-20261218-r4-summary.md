# order-rota-dev-20261218-r4

```json
{
  "run": "order-rota-dev-20261218-r4",
  "counts": {
    "ignored": "0",
    "total": "6",
    "passed": "1",
    "failed": "5",
    "skipped": "0"
  },
  "testng": "C:\\Users\\gigam\\IdeaProjects\\erp-auto-test\\target\\order-rota-dev-20261218-r4\\surefire-reports\\testng-results.xml",
  "entries": [
    {
      "className": "com.erp.tests.ui.OrderRotaTest",
      "method": "globalSetup",
      "status": "PASS",
      "configuration": true,
      "durationMs": "12997",
      "error": null
    },
    {
      "className": "com.erp.tests.ui.OrderRotaTest",
      "method": "baseTestClassSetup",
      "status": "PASS",
      "configuration": true,
      "durationMs": "398",
      "error": null
    },
    {
      "className": "com.erp.tests.ui.OrderRotaTest",
      "method": "prepareRota",
      "status": "PASS",
      "configuration": true,
      "durationMs": "38715",
      "error": null
    },
    {
      "className": "com.erp.tests.ui.OrderRotaTest",
      "method": "testSetup",
      "status": "PASS",
      "configuration": true,
      "durationMs": "284",
      "error": null
    },
    {
      "className": "com.erp.tests.ui.OrderRotaTest",
      "method": "allFourRotasPersistForBothBattalions",
      "status": "FAIL",
      "configuration": false,
      "durationMs": "1909",
      "error": "Expecting actual:\n  OrderResponse(id=828, rota=Рота 2, state=NEW, storage=SimpleEntityResponse(id=19337, name=order-rota-0afecc16-e184-4f0b-9401-ad58db670db8-b--loc_1797580600250_T1, notes=null), gatheringStorage=null, destination=null, activeBookings=null, preparedBookings=null, hasLinkedProductionOrder=null, unreadCommentsCount=0, createdBy=vector, createdAt=2026-12-18T07:57:02.007668Z, lines=[OrderLineResponse(id=1236, resource=SimpleEntityResponse(id=18877, name=order-rota-0afecc16-e184-4f0b-9401-ad58db670db8_1797580603024_T1, notes=null), quantity=2.00000)], comments=[])\nto be equal to:\n  OrderResponse(id=828, rota=Рота 2, state=NEW, storage=SimpleEntityResponse(id=19337, name=order-rota-0afecc16-e184-4f0b-9401-ad58db670db8-b--loc_1797580600250_T1, notes=null), gatheringStorage=null, destination=null, activeBookings=null, preparedBookings=null, hasLinkedProductionOrder=null, unreadCommentsCount=null, createdBy=vector, createdAt=2026-12-18T07:57:02.007668Z, lines=[OrderLineResponse(id=1236, resource=SimpleEntityResponse(id=18877, name=order-rota-0afecc16-e184-4f0b-9401-ad58db670db8_1797580603024_T1, notes=null), quantity=2.00000)], comments=[])\nwhen recursively comparing field by field, but found the following difference:\n\nfield/property 'unreadCommentsCount' differ:\n- actual value  : 0\n- expected value: null\n\nThe recursive comparison was performed with this configuration:\n- no equals methods were used in the comparison EXCEPT for java JDK types since introspecting JDK types is forbidden in java 17+ (use withEqualsForType to register a specific way to compare a JDK type if you need it)\n- these types were compared with the following comparators:\n  - java.lang.Double -> DoubleComparator[precision=1.0E-15]\n  - java.lang.Float -> FloatComparator[precision=1.0E-6]\n  - java.nio.file.Path -> lexicographic comparator (Path natural order)\n- actual and expected objects and their fields were compared field by field recursively even if they were not of the same type, this allows for example to compare a Person to a PersonDto (call strictTypeChecking(true) to change that behavior).\n- the introspection strategy used was: DefaultRecursiveComparisonIntrospectionStrategy"
    },
    {
      "className": "com.erp.tests.ui.OrderRotaTest",
      "method": "uiTestTeardown",
      "status": "PASS",
      "configuration": true,
      "durationMs": "24",
      "error": null
    },
    {
      "className": "com.erp.tests.ui.OrderRotaTest",
      "method": "testTeardown",
      "status": "PASS",
      "configuration": true,
      "durationMs": "3",
      "error": null
    },
    {
      "className": "com.erp.tests.ui.OrderRotaTest",
      "method": "testSetup",
      "status": "PASS",
      "configuration": true,
      "durationMs": "196",
      "error": null
    },
    {
      "className": "com.erp.tests.ui.OrderRotaTest",
      "method": "editPersistsAndRejectsInvalidRota",
      "status": "FAIL",
      "configuration": false,
      "durationMs": "10132",
      "error": "Multiple Failures (1 failure)\n-- failure 1 --\nExpecting actual:\n  OrderResponse(id=831, rota=Рота 2, state=NEW, storage=SimpleEntityResponse(id=19336, name=order-rota-0afecc16-e184-4f0b-9401-ad58db670db8-a--loc_1797580599811_T1, notes=null), gatheringStorage=null, destination=null, activeBookings=null, preparedBookings=null, hasLinkedProductionOrder=null, unreadCommentsCount=0, createdBy=vector, createdAt=2026-12-18T07:57:04.767037Z, lines=[OrderLineResponse(id=1239, resource=SimpleEntityResponse(id=18877, name=order-rota-0afecc16-e184-4f0b-9401-ad58db670db8_1797580603024_T1, notes=null), quantity=2.00000)], comments=[])\nto be equal to:\n  OrderResponse(id=831, rota=Рота 2, state=NEW, storage=SimpleEntityResponse(id=19336, name=order-rota-0afecc16-e184-4f0b-9401-ad58db670db8-a--loc_1797580599811_T1, notes=null), gatheringStorage=null, destination=null, activeBookings=null, preparedBookings=null, hasLinkedProductionOrder=null, unreadCommentsCount=null, createdBy=vector, createdAt=2026-12-18T07:57:04.767037Z, lines=[OrderLineResponse(id=1239, resource=SimpleEntityResponse(id=18877, name=order-rota-0afecc16-e184-4f0b-9401-ad58db670db8_1797580603024_T1, notes=null), quantity=2.00000)], comments=[])\nwhen recursively comparing field by field, but found the following difference:\n\nfield/property 'unreadCommentsCount' differ:\n- actual value  : 0\n- expected value: null\n\nThe recursive comparison was performed with this configuration:\n- no equals methods were used in the comparison EXCEPT for java JDK types since introspecting JDK types is forbidden in java 17+ (use withEqualsForType to register a specific way to compare a JDK type if you need it)\n- these types were compared with the following comparators:\n  - java.lang.Double -> DoubleComparator[precision=1.0E-15]\n  - java.lang.Float -> FloatComparator[precision=1.0E-6]\n  - java.nio.file.Path -> lexicographic comparator (Path natural order)\n- actual and expected objects and their fields were compared field by field recursively even if they were not of the same type, this allows for example to compare a Person to a PersonDto (call strictTypeChecking(true) to change that behavior).\n- the introspection strategy used was: DefaultRecursiveComparisonIntrospectionStrategy\nat OrderRotaTest.editPersistsAndRejectsInvalidRota(OrderRotaTest.java:80)"
    },
    {
      "className": "com.erp.tests.ui.OrderRotaTest",
      "method": "uiTestTeardown",
      "status": "PASS",
      "configuration": true,
      "durationMs": "20",
      "error": null
    },
    {
      "className": "com.erp.tests.ui.OrderRotaTest",
      "method": "testTeardown",
      "status": "PASS",
      "configuration": true,
      "durationMs": "5",
      "error": null
    },
    {
      "className": "com.erp.tests.ui.OrderRotaTest",
      "method": "testSetup",
      "status": "PASS",
      "configuration": true,
      "durationMs": "196",
      "error": null
    },
    {
      "className": "com.erp.tests.ui.OrderRotaTest",
      "method": "invalidCreateDoesNotCreateOrders",
      "status": "PASS",
      "configuration": false,
      "durationMs": "4321",
      "error": null
    },
    {
      "className": "com.erp.tests.ui.OrderRotaTest",
      "method": "uiTestTeardown",
      "status": "PASS",
      "configuration": true,
      "durationMs": "46",
      "error": null
    },
    {
      "className": "com.erp.tests.ui.OrderRotaTest",
      "method": "testTeardown",
      "status": "PASS",
      "configuration": true,
      "durationMs": "1",
      "error": null
    },
    {
      "className": "com.erp.tests.ui.OrderRotaTest",
      "method": "testSetup",
      "status": "PASS",
      "configuration": true,
      "durationMs": "218",
      "error": null
    },
    {
      "className": "com.erp.tests.ui.OrderRotaTest",
      "method": "rotaDoesNotBypassBattalionPermissions",
      "status": "FAIL",
      "configuration": false,
      "durationMs": "3151",
      "error": "Multiple Failures (1 failure)\n-- failure 1 --\nExpecting actual:\n  OrderResponse(id=839, rota=Рота 2, state=NEW, storage=SimpleEntityResponse(id=19337, name=order-rota-0afecc16-e184-4f0b-9401-ad58db670db8-b--loc_1797580600250_T1, notes=null), gatheringStorage=null, destination=null, activeBookings=null, preparedBookings=null, hasLinkedProductionOrder=null, unreadCommentsCount=0, createdBy=vector, createdAt=2026-12-18T07:57:23.730897Z, lines=[OrderLineResponse(id=1248, resource=SimpleEntityResponse(id=18877, name=order-rota-0afecc16-e184-4f0b-9401-ad58db670db8_1797580603024_T1, notes=null), quantity=2.00000)], comments=[])\nto be equal to:\n  OrderResponse(id=839, rota=Рота 2, state=NEW, storage=SimpleEntityResponse(id=19337, name=order-rota-0afecc16-e184-4f0b-9401-ad58db670db8-b--loc_1797580600250_T1, notes=null), gatheringStorage=null, destination=null, activeBookings=null, preparedBookings=null, hasLinkedProductionOrder=null, unreadCommentsCount=null, createdBy=vector, createdAt=2026-12-18T07:57:23.730897Z, lines=[OrderLineResponse(id=1248, resource=SimpleEntityResponse(id=18877, name=order-rota-0afecc16-e184-4f0b-9401-ad58db670db8_1797580603024_T1, notes=null), quantity=2.00000)], comments=[])\nwhen recursively comparing field by field, but found the following difference:\n\nfield/property 'unreadCommentsCount' differ:\n- actual value  : 0\n- expected value: null\n\nThe recursive comparison was performed with this configuration:\n- no equals methods were used in the comparison EXCEPT for java JDK types since introspecting JDK types is forbidden in java 17+ (use withEqualsForType to register a specific way to compare a JDK type if you need it)\n- these types were compared with the following comparators:\n  - java.lang.Double -> DoubleComparator[precision=1.0E-15]\n  - java.lang.Float -> FloatComparator[precision=1.0E-6]\n  - java.nio.file.Path -> lexicographic comparator (Path natural order)\n- actual and expected objects and their fields were compared field by field recursively even if they were not of the same type, this allows for example to compare a Person to a PersonDto (call strictTypeChecking(true) to change that behavior).\n- the introspection strategy used was: DefaultRecursiveComparisonIntrospectionStrategy\nat OrderRotaTest.rotaDoesNotBypassBattalionPermissions(OrderRotaTest.java:98)"
    },
    {
      "className": "com.erp.tests.ui.OrderRotaTest",
      "method": "uiTestTeardown",
      "status": "PASS",
      "configuration": true,
      "durationMs": "18",
      "error": null
    },
    {
      "className": "com.erp.tests.ui.OrderRotaTest",
      "method": "testTeardown",
      "status": "PASS",
      "configuration": true,
      "durationMs": "3",
      "error": null
    },
    {
      "className": "com.erp.tests.ui.OrderRotaTest",
      "method": "testSetup",
      "status": "PASS",
      "configuration": true,
      "durationMs": "196",
      "error": null
    },
    {
      "className": "com.erp.tests.ui.OrderRotaTest",
      "method": "sameRequiredOptionsForBothBattalions",
      "status": "FAIL",
      "configuration": false,
      "durationMs": "39498",
      "error": "Error {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceeded.\n    at ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-15488501649864276573\\package\\lib\\server\\progress.js:75:26)\n    at Frame.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-15488501649864276573\\package\\lib\\server\\frames.js:1021:23)\n    at FrameDispatcher.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-15488501649864276573\\package\\lib\\server\\dispatchers\\frameDispatcher.js:159:30)\n    at FrameDispatcher._handleCommand (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-15488501649864276573\\package\\lib\\server\\dispatchers\\dispatcher.js:94:40)\n    at DispatcherConnection.dispatch (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-15488501649864276573\\package\\lib\\server\\dispatchers\\dispatcher.js:361:39)\n}\nCall log:\n-   - waiting for locator(\"internal:attr=[data-testid=\\\"order-create-need-by\\\"]\")"
    },
    {
      "className": "com.erp.tests.ui.OrderRotaTest",
      "method": "uiTestTeardown",
      "status": "PASS",
      "configuration": true,
      "durationMs": "12",
      "error": null
    },
    {
      "className": "com.erp.tests.ui.OrderRotaTest",
      "method": "testTeardown",
      "status": "PASS",
      "configuration": true,
      "durationMs": "2",
      "error": null
    },
    {
      "className": "com.erp.tests.ui.OrderRotaTest",
      "method": "testSetup",
      "status": "PASS",
      "configuration": true,
      "durationMs": "180",
      "error": null
    },
    {
      "className": "com.erp.tests.ui.OrderRotaTest",
      "method": "uiCreateEditAndReopen",
      "status": "FAIL",
      "configuration": false,
      "durationMs": "45973",
      "error": "Error {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceeded.\n    at ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-15488501649864276573\\package\\lib\\server\\progress.js:75:26)\n    at Frame.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-15488501649864276573\\package\\lib\\server\\frames.js:1021:23)\n    at FrameDispatcher.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-15488501649864276573\\package\\lib\\server\\dispatchers\\frameDispatcher.js:159:30)\n    at FrameDispatcher._handleCommand (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-15488501649864276573\\package\\lib\\server\\dispatchers\\dispatcher.js:94:40)\n    at DispatcherConnection.dispatch (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-15488501649864276573\\package\\lib\\server\\dispatchers\\dispatcher.js:361:39)\n}\nCall log:\n-   - waiting for locator(\"internal:attr=[data-testid=\\\"order-detail-edit-rota\\\"]\")"
    },
    {
      "className": "com.erp.tests.ui.OrderRotaTest",
      "method": "uiTestTeardown",
      "status": "PASS",
      "configuration": true,
      "durationMs": "23",
      "error": null
    },
    {
      "className": "com.erp.tests.ui.OrderRotaTest",
      "method": "testTeardown",
      "status": "PASS",
      "configuration": true,
      "durationMs": "2",
      "error": null
    },
    {
      "className": "com.erp.tests.ui.OrderRotaTest",
      "method": "cleanupRota",
      "status": "PASS",
      "configuration": true,
      "durationMs": "13110",
      "error": null
    },
    {
      "className": "com.erp.tests.ui.OrderRotaTest",
      "method": "classTeardown",
      "status": "PASS",
      "configuration": true,
      "durationMs": "21",
      "error": null
    },
    {
      "className": "com.erp.tests.ui.OrderRotaTest",
      "method": "globalTeardown",
      "status": "PASS",
      "configuration": true,
      "durationMs": "935",
      "error": null
    }
  ]
}
```
