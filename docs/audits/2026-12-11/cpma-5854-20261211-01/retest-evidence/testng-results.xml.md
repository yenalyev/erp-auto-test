```xml
<?xml version="1.0" encoding="UTF-8"?>
<testng-results ignored="0" total="9" passed="8" failed="1" skipped="0">
  <reporter-output>
  </reporter-output>
  <suite started-at="2026-12-11T17:22:00 EET" name="Equipment bulk edit" finished-at="2026-12-11T17:26:52 EET" duration-ms="291399">
    <groups>
      <group name="equipment-bulk-edit">
        <method signature="EquipmentBulkEditApiTest.changesOnlyProviderForEverySelectedUnit()[pri:0, instance:com.erp.tests.functional.equipment.EquipmentBulkEditApiTest@15fb4566]" name="changesOnlyProviderForEverySelectedUnit" class="com.erp.tests.functional.equipment.EquipmentBulkEditApiTest"/>
        <method signature="EquipmentBulkEditApiTest.concurrentBatchesPreserveAtomicProvider()[pri:0, instance:com.erp.tests.functional.equipment.EquipmentBulkEditApiTest@15fb4566]" name="concurrentBatchesPreserveAtomicProvider" class="com.erp.tests.functional.equipment.EquipmentBulkEditApiTest"/>
        <method signature="EquipmentBulkEditApiTest.invalidRequestChangesNoUnits()[pri:0, instance:com.erp.tests.functional.equipment.EquipmentBulkEditApiTest@15fb4566]" name="invalidRequestChangesNoUnits" class="com.erp.tests.functional.equipment.EquipmentBulkEditApiTest"/>
        <method signature="EquipmentBulkEditApiTest.scopedPermissionsRejectEntireMixedSelection()[pri:0, instance:com.erp.tests.functional.equipment.EquipmentBulkEditApiTest@15fb4566]" name="scopedPermissionsRejectEntireMixedSelection" class="com.erp.tests.functional.equipment.EquipmentBulkEditApiTest"/>
        <method signature="EquipmentBulkEditUiTest.commonProviderPrefillAndDirtyState()[pri:0, instance:com.erp.tests.ui.EquipmentBulkEditUiTest@4a1a256d]" name="commonProviderPrefillAndDirtyState" class="com.erp.tests.ui.EquipmentBulkEditUiTest"/>
        <method signature="EquipmentBulkEditUiTest.groupedCountCollapsedListScrollAndReopen()[pri:0, instance:com.erp.tests.ui.EquipmentBulkEditUiTest@4a1a256d]" name="groupedCountCollapsedListScrollAndReopen" class="com.erp.tests.ui.EquipmentBulkEditUiTest"/>
        <method signature="EquipmentBulkEditUiTest.mixedProvidersSaveAndPreserveFiltersAndSort()[pri:0, instance:com.erp.tests.ui.EquipmentBulkEditUiTest@4a1a256d]" name="mixedProvidersSaveAndPreserveFiltersAndSort" class="com.erp.tests.ui.EquipmentBulkEditUiTest"/>
        <method signature="EquipmentBulkEditUiTest.readerCannotSeeBulkEditAction()[pri:0, instance:com.erp.tests.ui.EquipmentBulkEditUiTest@4a1a256d]" name="readerCannotSeeBulkEditAction" class="com.erp.tests.ui.EquipmentBulkEditUiTest"/>
        <method signature="EquipmentBulkEditUiTest.rejectedSaveKeepsDialogSelectionAndSupportsRetry()[pri:0, instance:com.erp.tests.ui.EquipmentBulkEditUiTest@4a1a256d]" name="rejectedSaveKeepsDialogSelectionAndSupportsRetry" class="com.erp.tests.ui.EquipmentBulkEditUiTest"/>
      </group> <!-- equipment-bulk-edit -->
    </groups>
    <test started-at="2026-12-11T17:22:00 EET" name="Bulk edit API and UI" finished-at="2026-12-11T17:26:52 EET" duration-ms="291399">
      <class name="com.erp.tests.functional.equipment.EquipmentBulkEditApiTest">
        <test-method is-config="true" signature="globalSetup()[pri:0, instance:com.erp.tests.functional.equipment.EquipmentBulkEditApiTest@15fb4566]" started-at="2026-12-11T17:21:52 EET" name="globalSetup" finished-at="2026-12-11T17:22:00 EET" duration-ms="7725" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- globalSetup -->
        <test-method is-config="true" signature="baseTestClassSetup()[pri:0, instance:com.erp.tests.functional.equipment.EquipmentBulkEditApiTest@15fb4566]" started-at="2026-12-11T17:22:00 EET" name="baseTestClassSetup" finished-at="2026-12-11T17:22:00 EET" duration-ms="3" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- baseTestClassSetup -->
        <test-method is-config="true" signature="setupFunctionalContext()[pri:0, instance:com.erp.tests.functional.equipment.EquipmentBulkEditApiTest@15fb4566]" started-at="2026-12-11T17:22:00 EET" name="setupFunctionalContext" finished-at="2026-12-11T17:22:00 EET" duration-ms="1" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- setupFunctionalContext -->
        <test-method is-config="true" signature="testSetup()[pri:0, instance:com.erp.tests.functional.equipment.EquipmentBulkEditApiTest@15fb4566]" started-at="2026-12-11T17:22:00 EET" name="testSetup" finished-at="2026-12-11T17:22:00 EET" duration-ms="1" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testSetup -->
        <test-method is-config="true" signature="arrange()[pri:0, instance:com.erp.tests.functional.equipment.EquipmentBulkEditApiTest@15fb4566]" started-at="2026-12-11T17:22:01 EET" name="arrange" finished-at="2026-12-11T17:22:11 EET" duration-ms="10136" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- arrange -->
        <test-method signature="changesOnlyProviderForEverySelectedUnit()[pri:0, instance:com.erp.tests.functional.equipment.EquipmentBulkEditApiTest@15fb4566]" started-at="2026-12-11T17:22:11 EET" name="changesOnlyProviderForEverySelectedUnit" finished-at="2026-12-11T17:22:24 EET" duration-ms="13280" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- changesOnlyProviderForEverySelectedUnit -->
        <test-method is-config="true" signature="cleanup()[pri:0, instance:com.erp.tests.functional.equipment.EquipmentBulkEditApiTest@15fb4566]" started-at="2026-12-11T17:22:24 EET" name="cleanup" finished-at="2026-12-11T17:22:36 EET" duration-ms="12039" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- cleanup -->
        <test-method is-config="true" signature="testTeardown()[pri:0, instance:com.erp.tests.functional.equipment.EquipmentBulkEditApiTest@15fb4566]" started-at="2026-12-11T17:22:36 EET" name="testTeardown" finished-at="2026-12-11T17:22:36 EET" duration-ms="1" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testTeardown -->
        <test-method is-config="true" signature="testSetup()[pri:0, instance:com.erp.tests.functional.equipment.EquipmentBulkEditApiTest@15fb4566]" started-at="2026-12-11T17:22:36 EET" name="testSetup" finished-at="2026-12-11T17:22:36 EET" duration-ms="0" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testSetup -->
        <test-method is-config="true" signature="arrange()[pri:0, instance:com.erp.tests.functional.equipment.EquipmentBulkEditApiTest@15fb4566]" started-at="2026-12-11T17:22:36 EET" name="arrange" finished-at="2026-12-11T17:22:38 EET" duration-ms="1834" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- arrange -->
        <test-method signature="concurrentBatchesPreserveAtomicProvider()[pri:0, instance:com.erp.tests.functional.equipment.EquipmentBulkEditApiTest@15fb4566]" started-at="2026-12-11T17:22:38 EET" name="concurrentBatchesPreserveAtomicProvider" finished-at="2026-12-11T17:22:46 EET" duration-ms="7917" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- concurrentBatchesPreserveAtomicProvider -->
        <test-method is-config="true" signature="cleanup()[pri:0, instance:com.erp.tests.functional.equipment.EquipmentBulkEditApiTest@15fb4566]" started-at="2026-12-11T17:22:46 EET" name="cleanup" finished-at="2026-12-11T17:22:56 EET" duration-ms="9764" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- cleanup -->
        <test-method is-config="true" signature="testTeardown()[pri:0, instance:com.erp.tests.functional.equipment.EquipmentBulkEditApiTest@15fb4566]" started-at="2026-12-11T17:22:56 EET" name="testTeardown" finished-at="2026-12-11T17:22:56 EET" duration-ms="2" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testTeardown -->
        <test-method is-config="true" signature="testSetup()[pri:0, instance:com.erp.tests.functional.equipment.EquipmentBulkEditApiTest@15fb4566]" started-at="2026-12-11T17:22:56 EET" name="testSetup" finished-at="2026-12-11T17:22:56 EET" duration-ms="1" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testSetup -->
        <test-method is-config="true" signature="arrange()[pri:0, instance:com.erp.tests.functional.equipment.EquipmentBulkEditApiTest@15fb4566]" started-at="2026-12-11T17:22:56 EET" name="arrange" finished-at="2026-12-11T17:22:57 EET" duration-ms="1629" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- arrange -->
        <test-method signature="invalidRequestChangesNoUnits()[pri:0, instance:com.erp.tests.functional.equipment.EquipmentBulkEditApiTest@15fb4566]" started-at="2026-12-11T17:22:57 EET" name="invalidRequestChangesNoUnits" finished-at="2026-12-11T17:23:05 EET" duration-ms="8000" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- invalidRequestChangesNoUnits -->
        <test-method is-config="true" signature="cleanup()[pri:0, instance:com.erp.tests.functional.equipment.EquipmentBulkEditApiTest@15fb4566]" started-at="2026-12-11T17:23:05 EET" name="cleanup" finished-at="2026-12-11T17:23:15 EET" duration-ms="9441" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- cleanup -->
        <test-method is-config="true" signature="testTeardown()[pri:0, instance:com.erp.tests.functional.equipment.EquipmentBulkEditApiTest@15fb4566]" started-at="2026-12-11T17:23:15 EET" name="testTeardown" finished-at="2026-12-11T17:23:15 EET" duration-ms="1" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testTeardown -->
        <test-method is-config="true" signature="testSetup()[pri:0, instance:com.erp.tests.functional.equipment.EquipmentBulkEditApiTest@15fb4566]" started-at="2026-12-11T17:23:15 EET" name="testSetup" finished-at="2026-12-11T17:23:15 EET" duration-ms="0" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testSetup -->
        <test-method is-config="true" signature="arrange()[pri:0, instance:com.erp.tests.functional.equipment.EquipmentBulkEditApiTest@15fb4566]" started-at="2026-12-11T17:23:15 EET" name="arrange" finished-at="2026-12-11T17:23:16 EET" duration-ms="1621" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- arrange -->
        <test-method signature="scopedPermissionsRejectEntireMixedSelection()[pri:0, instance:com.erp.tests.functional.equipment.EquipmentBulkEditApiTest@15fb4566]" started-at="2026-12-11T17:23:16 EET" name="scopedPermissionsRejectEntireMixedSelection" finished-at="2026-12-11T17:23:44 EET" duration-ms="27722" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- scopedPermissionsRejectEntireMixedSelection -->
        <test-method is-config="true" signature="cleanup()[pri:0, instance:com.erp.tests.functional.equipment.EquipmentBulkEditApiTest@15fb4566]" started-at="2026-12-11T17:23:44 EET" name="cleanup" finished-at="2026-12-11T17:23:58 EET" duration-ms="14196" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- cleanup -->
        <test-method is-config="true" signature="testTeardown()[pri:0, instance:com.erp.tests.functional.equipment.EquipmentBulkEditApiTest@15fb4566]" started-at="2026-12-11T17:23:58 EET" name="testTeardown" finished-at="2026-12-11T17:23:58 EET" duration-ms="1" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testTeardown -->
        <test-method is-config="true" signature="classTeardown()[pri:0, instance:com.erp.tests.functional.equipment.EquipmentBulkEditApiTest@15fb4566]" started-at="2026-12-11T17:23:58 EET" name="classTeardown" finished-at="2026-12-11T17:23:58 EET" duration-ms="1" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- classTeardown -->
        <test-method is-config="true" signature="globalTeardown()[pri:0, instance:com.erp.tests.functional.equipment.EquipmentBulkEditApiTest@15fb4566]" started-at="2026-12-11T17:26:52 EET" name="globalTeardown" finished-at="2026-12-11T17:26:52 EET" duration-ms="108" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- globalTeardown -->
      </class> <!-- com.erp.tests.functional.equipment.EquipmentBulkEditApiTest -->
      <class name="com.erp.tests.ui.EquipmentBulkEditUiTest">
        <test-method is-config="true" signature="baseTestClassSetup()[pri:0, instance:com.erp.tests.ui.EquipmentBulkEditUiTest@4a1a256d]" started-at="2026-12-11T17:23:58 EET" name="baseTestClassSetup" finished-at="2026-12-11T17:23:58 EET" duration-ms="6" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- baseTestClassSetup -->
        <test-method is-config="true" signature="testSetup()[pri:0, instance:com.erp.tests.ui.EquipmentBulkEditUiTest@4a1a256d]" started-at="2026-12-11T17:23:58 EET" name="testSetup" finished-at="2026-12-11T17:23:58 EET" duration-ms="85" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testSetup -->
        <test-method is-config="true" signature="arrange()[pri:0, instance:com.erp.tests.ui.EquipmentBulkEditUiTest@4a1a256d]" started-at="2026-12-11T17:23:58 EET" name="arrange" finished-at="2026-12-11T17:24:01 EET" duration-ms="2594" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- arrange -->
        <test-method signature="commonProviderPrefillAndDirtyState()[pri:0, instance:com.erp.tests.ui.EquipmentBulkEditUiTest@4a1a256d]" started-at="2026-12-11T17:24:01 EET" name="commonProviderPrefillAndDirtyState" finished-at="2026-12-11T17:24:19 EET" duration-ms="18223" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- commonProviderPrefillAndDirtyState -->
        <test-method is-config="true" signature="cleanup()[pri:0, instance:com.erp.tests.ui.EquipmentBulkEditUiTest@4a1a256d]" started-at="2026-12-11T17:24:19 EET" name="cleanup" finished-at="2026-12-11T17:24:29 EET" duration-ms="9852" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- cleanup -->
        <test-method is-config="true" signature="uiTestTeardown()[pri:0, instance:com.erp.tests.ui.EquipmentBulkEditUiTest@4a1a256d]" started-at="2026-12-11T17:24:29 EET" name="uiTestTeardown" finished-at="2026-12-11T17:24:29 EET" duration-ms="8" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- uiTestTeardown -->
        <test-method is-config="true" signature="testTeardown()[pri:0, instance:com.erp.tests.ui.EquipmentBulkEditUiTest@4a1a256d]" started-at="2026-12-11T17:24:29 EET" name="testTeardown" finished-at="2026-12-11T17:24:29 EET" duration-ms="0" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testTeardown -->
        <test-method is-config="true" signature="testSetup()[pri:0, instance:com.erp.tests.ui.EquipmentBulkEditUiTest@4a1a256d]" started-at="2026-12-11T17:24:29 EET" name="testSetup" finished-at="2026-12-11T17:24:29 EET" duration-ms="69" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testSetup -->
        <test-method is-config="true" signature="arrange()[pri:0, instance:com.erp.tests.ui.EquipmentBulkEditUiTest@4a1a256d]" started-at="2026-12-11T17:24:29 EET" name="arrange" finished-at="2026-12-11T17:24:31 EET" duration-ms="1814" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- arrange -->
        <test-method signature="groupedCountCollapsedListScrollAndReopen()[pri:0, instance:com.erp.tests.ui.EquipmentBulkEditUiTest@4a1a256d]" started-at="2026-12-11T17:24:31 EET" name="groupedCountCollapsedListScrollAndReopen" finished-at="2026-12-11T17:24:58 EET" duration-ms="27300" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- groupedCountCollapsedListScrollAndReopen -->
        <test-method is-config="true" signature="cleanup()[pri:0, instance:com.erp.tests.ui.EquipmentBulkEditUiTest@4a1a256d]" started-at="2026-12-11T17:24:58 EET" name="cleanup" finished-at="2026-12-11T17:25:16 EET" duration-ms="17974" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- cleanup -->
        <test-method is-config="true" signature="uiTestTeardown()[pri:0, instance:com.erp.tests.ui.EquipmentBulkEditUiTest@4a1a256d]" started-at="2026-12-11T17:25:16 EET" name="uiTestTeardown" finished-at="2026-12-11T17:25:16 EET" duration-ms="4" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- uiTestTeardown -->
        <test-method is-config="true" signature="testTeardown()[pri:0, instance:com.erp.tests.ui.EquipmentBulkEditUiTest@4a1a256d]" started-at="2026-12-11T17:25:16 EET" name="testTeardown" finished-at="2026-12-11T17:25:16 EET" duration-ms="1" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testTeardown -->
        <test-method is-config="true" signature="testSetup()[pri:0, instance:com.erp.tests.ui.EquipmentBulkEditUiTest@4a1a256d]" started-at="2026-12-11T17:25:16 EET" name="testSetup" finished-at="2026-12-11T17:25:17 EET" duration-ms="67" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testSetup -->
        <test-method is-config="true" signature="arrange()[pri:0, instance:com.erp.tests.ui.EquipmentBulkEditUiTest@4a1a256d]" started-at="2026-12-11T17:25:17 EET" name="arrange" finished-at="2026-12-11T17:25:18 EET" duration-ms="1825" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- arrange -->
        <test-method signature="mixedProvidersSaveAndPreserveFiltersAndSort()[pri:0, instance:com.erp.tests.ui.EquipmentBulkEditUiTest@4a1a256d]" started-at="2026-12-11T17:25:18 EET" name="mixedProvidersSaveAndPreserveFiltersAndSort" finished-at="2026-12-11T17:25:57 EET" duration-ms="39067" status="FAIL">
          <exception class="com.microsoft.playwright.TimeoutError">
            <message>
              <![CDATA[Error {
  message='Timeout 30000ms exceeded.
  name='TimeoutError
  stack='TimeoutError: Timeout 30000ms exceeded.
    at ProgressController.run (C:\Users\gigam\AppData\Local\Temp\playwright-java-12919727578101245327\package\lib\server\progress.js:75:26)
    at Frame.click (C:\Users\gigam\AppData\Local\Temp\playwright-java-12919727578101245327\package\lib\server\frames.js:1021:23)
    at FrameDispatcher.click (C:\Users\gigam\AppData\Local\Temp\playwright-java-12919727578101245327\package\lib\server\dispatchers\frameDispatcher.js:159:30)
    at FrameDispatcher._handleCommand (C:\Users\gigam\AppData\Local\Temp\playwright-java-12919727578101245327\package\lib\server\dispatchers\dispatcher.js:94:40)
    at DispatcherConnection.dispatch (C:\Users\gigam\AppData\Local\Temp\playwright-java-12919727578101245327\package\lib\server\dispatchers\dispatcher.js:361:39)
}
Call log:
-   - waiting for getByRole(AriaRole.COLUMNHEADER).filter(new Locator.FilterOptions().setHasText("Назва")).first()
]]>
            </message>
            <full-stacktrace>
              <![CDATA[com.microsoft.playwright.TimeoutError: Error {
  message='Timeout 30000ms exceeded.
  name='TimeoutError
  stack='TimeoutError: Timeout 30000ms exceeded.
    at ProgressController.run (C:\Users\gigam\AppData\Local\Temp\playwright-java-12919727578101245327\package\lib\server\progress.js:75:26)
    at Frame.click (C:\Users\gigam\AppData\Local\Temp\playwright-java-12919727578101245327\package\lib\server\frames.js:1021:23)
    at FrameDispatcher.click (C:\Users\gigam\AppData\Local\Temp\playwright-java-12919727578101245327\package\lib\server\dispatchers\frameDispatcher.js:159:30)
    at FrameDispatcher._handleCommand (C:\Users\gigam\AppData\Local\Temp\playwright-java-12919727578101245327\package\lib\server\dispatchers\dispatcher.js:94:40)
    at DispatcherConnection.dispatch (C:\Users\gigam\AppData\Local\Temp\playwright-java-12919727578101245327\package\lib\server\dispatchers\dispatcher.js:361:39)
}
Call log:
-   - waiting for getByRole(AriaRole.COLUMNHEADER).filter(new Locator.FilterOptions().setHasText("Назва")).first()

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
at com.erp.tests.ui.EquipmentBulkEditUiTest.lambda$mixedProvidersSaveAndPreserveFiltersAndSort$2(EquipmentBulkEditUiTest.java:114)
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
at com.erp.tests.ui.EquipmentBulkEditUiTest.mixedProvidersSaveAndPreserveFiltersAndSort(EquipmentBulkEditUiTest.java:114)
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
    at ProgressController.run (C:\Users\gigam\AppData\Local\Temp\playwright-java-12919727578101245327\package\lib\server\progress.js:75:26)
    at Frame.click (C:\Users\gigam\AppData\Local\Temp\playwright-java-12919727578101245327\package\lib\server\frames.js:1021:23)
    at FrameDispatcher.click (C:\Users\gigam\AppData\Local\Temp\playwright-java-12919727578101245327\package\lib\server\dispatchers\frameDispatcher.js:159:30)
    at FrameDispatcher._handleCommand (C:\Users\gigam\AppData\Local\Temp\playwright-java-12919727578101245327\package\lib\server\dispatchers\dispatcher.js:94:40)
    at DispatcherConnection.dispatch (C:\Users\gigam\AppData\Local\Temp\playwright-java-12919727578101245327\package\lib\server\dispatchers\dispatcher.js:361:39)
}
Call log:
-   - waiting for getByRole(AriaRole.COLUMNHEADER).filter(new Locator.FilterOptions().setHasText("Назва")).first()

at com.microsoft.playwright.impl.Connection.dispatch(Connection.java:254)
at com.microsoft.playwright.impl.Connection.processOneMessage(Connection.java:211)
at com.microsoft.playwright.impl.ChannelOwner.runUntil(ChannelOwner.java:130)
... 55 more
]]>
            </full-stacktrace>
          </exception> <!-- com.microsoft.playwright.TimeoutError -->
          <reporter-output>
          </reporter-output>
        </test-method> <!-- mixedProvidersSaveAndPreserveFiltersAndSort -->
        <test-method is-config="true" signature="cleanup()[pri:0, instance:com.erp.tests.ui.EquipmentBulkEditUiTest@4a1a256d]" started-at="2026-12-11T17:25:58 EET" name="cleanup" finished-at="2026-12-11T17:26:08 EET" duration-ms="9981" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- cleanup -->
        <test-method is-config="true" signature="uiTestTeardown()[pri:0, instance:com.erp.tests.ui.EquipmentBulkEditUiTest@4a1a256d]" started-at="2026-12-11T17:26:08 EET" name="uiTestTeardown" finished-at="2026-12-11T17:26:08 EET" duration-ms="5" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- uiTestTeardown -->
        <test-method is-config="true" signature="testTeardown()[pri:0, instance:com.erp.tests.ui.EquipmentBulkEditUiTest@4a1a256d]" started-at="2026-12-11T17:26:08 EET" name="testTeardown" finished-at="2026-12-11T17:26:08 EET" duration-ms="0" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testTeardown -->
        <test-method is-config="true" signature="testSetup()[pri:0, instance:com.erp.tests.ui.EquipmentBulkEditUiTest@4a1a256d]" started-at="2026-12-11T17:26:08 EET" name="testSetup" finished-at="2026-12-11T17:26:08 EET" duration-ms="66" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testSetup -->
        <test-method is-config="true" signature="arrange()[pri:0, instance:com.erp.tests.ui.EquipmentBulkEditUiTest@4a1a256d]" started-at="2026-12-11T17:26:08 EET" name="arrange" finished-at="2026-12-11T17:26:09 EET" duration-ms="1739" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- arrange -->
        <test-method signature="readerCannotSeeBulkEditAction()[pri:0, instance:com.erp.tests.ui.EquipmentBulkEditUiTest@4a1a256d]" started-at="2026-12-11T17:26:09 EET" name="readerCannotSeeBulkEditAction" finished-at="2026-12-11T17:26:24 EET" duration-ms="14704" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- readerCannotSeeBulkEditAction -->
        <test-method is-config="true" signature="cleanup()[pri:0, instance:com.erp.tests.ui.EquipmentBulkEditUiTest@4a1a256d]" started-at="2026-12-11T17:26:24 EET" name="cleanup" finished-at="2026-12-11T17:26:34 EET" duration-ms="10046" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- cleanup -->
        <test-method is-config="true" signature="uiTestTeardown()[pri:0, instance:com.erp.tests.ui.EquipmentBulkEditUiTest@4a1a256d]" started-at="2026-12-11T17:26:34 EET" name="uiTestTeardown" finished-at="2026-12-11T17:26:34 EET" duration-ms="2" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- uiTestTeardown -->
        <test-method is-config="true" signature="testTeardown()[pri:0, instance:com.erp.tests.ui.EquipmentBulkEditUiTest@4a1a256d]" started-at="2026-12-11T17:26:34 EET" name="testTeardown" finished-at="2026-12-11T17:26:34 EET" duration-ms="0" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testTeardown -->
        <test-method is-config="true" signature="testSetup()[pri:0, instance:com.erp.tests.ui.EquipmentBulkEditUiTest@4a1a256d]" started-at="2026-12-11T17:26:34 EET" name="testSetup" finished-at="2026-12-11T17:26:34 EET" duration-ms="55" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testSetup -->
        <test-method is-config="true" signature="arrange()[pri:0, instance:com.erp.tests.ui.EquipmentBulkEditUiTest@4a1a256d]" started-at="2026-12-11T17:26:34 EET" name="arrange" finished-at="2026-12-11T17:26:36 EET" duration-ms="1639" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- arrange -->
        <test-method signature="rejectedSaveKeepsDialogSelectionAndSupportsRetry()[pri:0, instance:com.erp.tests.ui.EquipmentBulkEditUiTest@4a1a256d]" started-at="2026-12-11T17:26:36 EET" name="rejectedSaveKeepsDialogSelectionAndSupportsRetry" finished-at="2026-12-11T17:26:42 EET" duration-ms="6584" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- rejectedSaveKeepsDialogSelectionAndSupportsRetry -->
        <test-method is-config="true" signature="cleanup()[pri:0, instance:com.erp.tests.ui.EquipmentBulkEditUiTest@4a1a256d]" started-at="2026-12-11T17:26:43 EET" name="cleanup" finished-at="2026-12-11T17:26:52 EET" duration-ms="9059" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- cleanup -->
        <test-method is-config="true" signature="uiTestTeardown()[pri:0, instance:com.erp.tests.ui.EquipmentBulkEditUiTest@4a1a256d]" started-at="2026-12-11T17:26:52 EET" name="uiTestTeardown" finished-at="2026-12-11T17:26:52 EET" duration-ms="5" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- uiTestTeardown -->
        <test-method is-config="true" signature="testTeardown()[pri:0, instance:com.erp.tests.ui.EquipmentBulkEditUiTest@4a1a256d]" started-at="2026-12-11T17:26:52 EET" name="testTeardown" finished-at="2026-12-11T17:26:52 EET" duration-ms="0" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- testTeardown -->
        <test-method is-config="true" signature="classTeardown()[pri:0, instance:com.erp.tests.ui.EquipmentBulkEditUiTest@4a1a256d]" started-at="2026-12-11T17:26:52 EET" name="classTeardown" finished-at="2026-12-11T17:26:52 EET" duration-ms="0" status="PASS">
          <reporter-output>
          </reporter-output>
        </test-method> <!-- classTeardown -->
      </class> <!-- com.erp.tests.ui.EquipmentBulkEditUiTest -->
    </test> <!-- Bulk edit API and UI -->
  </suite> <!-- Equipment bulk edit -->
</testng-results>

```
