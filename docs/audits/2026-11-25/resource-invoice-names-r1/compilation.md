# Перевірка компіляції

Початковий повний test-compile успішний. Після доповнення cleanup основний код повторно скомпільовано; повний testCompile зупинився на сторонньому OperationHistoryTabsAccessUiTest: відсутній OperationHistoryTabsPage.summaryCard(String). Нові тести й суміжні тести сортування потім успішно скомпільовано цільовим javac з classpath Maven. Виконання — підтримувані suite XML через surefire:test; сторонній код не змінено.

## Початковий повний compile

```text
Picked up JAVA_TOOL_OPTIONS: -Dfile.encoding=UTF-8
WARNING: A terminally deprecated method in sun.misc.Unsafe has been called
WARNING: sun.misc.Unsafe::staticFieldBase has been called by com.google.inject.internal.aop.HiddenClassDefiner (file:/C:/Program%20Files/JetBrains/IntelliJ%20IDEA%202025.3/plugins/maven/lib/maven3/lib/guice-5.1.0-classes.jar)
WARNING: Please consider reporting this to the maintainers of class com.google.inject.internal.aop.HiddenClassDefiner
WARNING: sun.misc.Unsafe::staticFieldBase will be removed in a future release
[INFO] Scanning for projects...
[INFO] 
[INFO] --------------------------< com.erp:erp-test >--------------------------
[INFO] Building ERP Test 1.0.0
[INFO]   from pom.xml
[INFO] --------------------------------[ jar ]---------------------------------
[INFO] 
[INFO] --- resources:3.3.1:resources (default-resources) @ erp-test ---
[INFO] Copying 3 resources from src\main\resources to target-resource-invoice-names\classes
[INFO] 
[INFO] --- compiler:3.13.0:compile (default-compile) @ erp-test ---
[INFO] Recompiling the module because of changed source code.
[INFO] Compiling 654 source files with javac [debug parameters target 21] to target-resource-invoice-names\classes
[WARNING] location of system modules is not set in conjunction with -source 21
  not setting the location of system modules may lead to class files that cannot run on JDK 21
    --release 21 is recommended instead of -source 21 -target 21 because it sets the location of system modules automatically
[WARNING] /C:/Users/gigam/IdeaProjects/erp-auto-test/src/main/java/com/erp/models/response/DailyPlanExecutionResponse.java:[22,58] @Builder will ignore the initializing expression entirely. If you want the initializing expression to serve as default, add @Builder.Default. If it is not supposed to be settable during building, make the field final.
[WARNING] /C:/Users/gigam/IdeaProjects/erp-auto-test/src/main/java/com/erp/models/response/PlanResourceSummaryResponse.java:[11,1] Generating equals/hashCode implementation but without a call to superclass, even though this class does not extend java.lang.Object. If this is intentional, add '@EqualsAndHashCode(callSuper=false)' to your type.
[WARNING] /C:/Users/gigam/IdeaProjects/erp-auto-test/src/main/java/com/erp/pages/ProductionPage.java:[188,20] deprecated item is not annotated with @Deprecated
[WARNING] /C:/Users/gigam/IdeaProjects/erp-auto-test/src/main/java/com/erp/pages/ProductionPage.java:[193,20] deprecated item is not annotated with @Deprecated
[WARNING] /C:/Users/gigam/IdeaProjects/erp-auto-test/src/main/java/com/erp/validators/SchemaRegistry.java:[39,8] deprecated item is not annotated with @Deprecated
[INFO] /C:/Users/gigam/IdeaProjects/erp-auto-test/src/main/java/com/erp/utils/auth/PlaywrightSessionProvider.java: Some input files use or override a deprecated API.
[INFO] /C:/Users/gigam/IdeaProjects/erp-auto-test/src/main/java/com/erp/utils/auth/PlaywrightSessionProvider.java: Recompile with -Xlint:deprecation for details.
[INFO] /C:/Users/gigam/IdeaProjects/erp-auto-test/src/main/java/com/erp/fixtures/BaseFixture.java: C:\Users\gigam\IdeaProjects\erp-auto-test\src\main\java\com\erp\fixtures\BaseFixture.java uses unchecked or unsafe operations.
[INFO] /C:/Users/gigam/IdeaProjects/erp-auto-test/src/main/java/com/erp/fixtures/BaseFixture.java: Recompile with -Xlint:unchecked for details.
[INFO] 
[INFO] --- resources:3.3.1:testResources (default-testResources) @ erp-test ---
[INFO] Copying 275 resources from src\test\resources to target-resource-invoice-names\test-classes
[INFO] 
[INFO] --- compiler:3.13.0:testCompile (default-testCompile) @ erp-test ---
[INFO] Recompiling the module because of changed dependency.
[INFO] Compiling 457 source files with javac [debug parameters target 21] to target-resource-invoice-names\test-classes
[WARNING] location of system modules is not set in conjunction with -source 21
  not setting the location of system modules may lead to class files that cannot run on JDK 21
    --release 21 is recommended instead of -source 21 -target 21 because it sets the location of system modules automatically
[INFO] /C:/Users/gigam/IdeaProjects/erp-auto-test/src/test/java/com/erp/tests/framework/ProductionRunContractTest.java: Some input files use or override a deprecated API.
[INFO] /C:/Users/gigam/IdeaProjects/erp-auto-test/src/test/java/com/erp/tests/framework/ProductionRunContractTest.java: Recompile with -Xlint:deprecation for details.
[INFO] /C:/Users/gigam/IdeaProjects/erp-auto-test/src/test/java/com/erp/tests/functional/analytics/PlanAnalyticsExcelExportApiTest.java: Some input files use unchecked or unsafe operations.
[INFO] /C:/Users/gigam/IdeaProjects/erp-auto-test/src/test/java/com/erp/tests/functional/analytics/PlanAnalyticsExcelExportApiTest.java: Recompile with -Xlint:unchecked for details.
[INFO] ------------------------------------------------------------------------
[INFO] BUILD SUCCESS
[INFO] ------------------------------------------------------------------------
[INFO] Total time:  04:08 min
[INFO] Finished at: 2026-11-25T15:58:49+02:00
[INFO] ------------------------------------------------------------------------

```

## Стороннє блокування повторного testCompile

```text
Picked up JAVA_TOOL_OPTIONS: -Dfile.encoding=UTF-8
WARNING: A terminally deprecated method in sun.misc.Unsafe has been called
WARNING: sun.misc.Unsafe::staticFieldBase has been called by com.google.inject.internal.aop.HiddenClassDefiner (file:/C:/Program%20Files/JetBrains/IntelliJ%20IDEA%202025.3/plugins/maven/lib/maven3/lib/guice-5.1.0-classes.jar)
WARNING: Please consider reporting this to the maintainers of class com.google.inject.internal.aop.HiddenClassDefiner
WARNING: sun.misc.Unsafe::staticFieldBase will be removed in a future release
[INFO] Scanning for projects...
[INFO] 
[INFO] --------------------------< com.erp:erp-test >--------------------------
[INFO] Building ERP Test 1.0.0
[INFO]   from pom.xml
[INFO] --------------------------------[ jar ]---------------------------------
[INFO] 
[INFO] --- resources:3.3.1:resources (default-resources) @ erp-test ---
[INFO] Copying 3 resources from src\main\resources to target-resource-invoice-names\classes
[INFO] 
[INFO] --- compiler:3.13.0:compile (default-compile) @ erp-test ---
[INFO] Recompiling the module because of changed source code.
[INFO] Compiling 654 source files with javac [debug parameters target 21] to target-resource-invoice-names\classes
[WARNING] location of system modules is not set in conjunction with -source 21
  not setting the location of system modules may lead to class files that cannot run on JDK 21
    --release 21 is recommended instead of -source 21 -target 21 because it sets the location of system modules automatically
[WARNING] /C:/Users/gigam/IdeaProjects/erp-auto-test/src/main/java/com/erp/models/response/DailyPlanExecutionResponse.java:[22,58] @Builder will ignore the initializing expression entirely. If you want the initializing expression to serve as default, add @Builder.Default. If it is not supposed to be settable during building, make the field final.
[WARNING] /C:/Users/gigam/IdeaProjects/erp-auto-test/src/main/java/com/erp/models/response/PlanResourceSummaryResponse.java:[11,1] Generating equals/hashCode implementation but without a call to superclass, even though this class does not extend java.lang.Object. If this is intentional, add '@EqualsAndHashCode(callSuper=false)' to your type.
[WARNING] /C:/Users/gigam/IdeaProjects/erp-auto-test/src/main/java/com/erp/pages/ProductionPage.java:[188,20] deprecated item is not annotated with @Deprecated
[WARNING] /C:/Users/gigam/IdeaProjects/erp-auto-test/src/main/java/com/erp/pages/ProductionPage.java:[193,20] deprecated item is not annotated with @Deprecated
[WARNING] /C:/Users/gigam/IdeaProjects/erp-auto-test/src/main/java/com/erp/validators/SchemaRegistry.java:[39,8] deprecated item is not annotated with @Deprecated
[INFO] /C:/Users/gigam/IdeaProjects/erp-auto-test/src/main/java/com/erp/utils/auth/PlaywrightSessionProvider.java: Some input files use or override a deprecated API.
[INFO] /C:/Users/gigam/IdeaProjects/erp-auto-test/src/main/java/com/erp/utils/auth/PlaywrightSessionProvider.java: Recompile with -Xlint:deprecation for details.
[INFO] /C:/Users/gigam/IdeaProjects/erp-auto-test/src/main/java/com/erp/fixtures/BaseFixture.java: C:\Users\gigam\IdeaProjects\erp-auto-test\src\main\java\com\erp\fixtures\BaseFixture.java uses unchecked or unsafe operations.
[INFO] /C:/Users/gigam/IdeaProjects/erp-auto-test/src/main/java/com/erp/fixtures/BaseFixture.java: Recompile with -Xlint:unchecked for details.
[INFO] 
[INFO] --- resources:3.3.1:testResources (default-testResources) @ erp-test ---
[INFO] Copying 275 resources from src\test\resources to target-resource-invoice-names\test-classes
[INFO] 
[INFO] --- compiler:3.13.0:testCompile (default-testCompile) @ erp-test ---
[INFO] Recompiling the module because of changed dependency.
[INFO] Compiling 457 source files with javac [debug parameters target 21] to target-resource-invoice-names\test-classes
[INFO] /C:/Users/gigam/IdeaProjects/erp-auto-test/src/test/java/com/erp/tests/framework/ProductionRunContractTest.java: Some input files use or override a deprecated API.
[INFO] /C:/Users/gigam/IdeaProjects/erp-auto-test/src/test/java/com/erp/tests/framework/ProductionRunContractTest.java: Recompile with -Xlint:deprecation for details.
[INFO] /C:/Users/gigam/IdeaProjects/erp-auto-test/src/test/java/com/erp/tests/functional/analytics/PlanAnalyticsExcelExportApiTest.java: Some input files use unchecked or unsafe operations.
[INFO] /C:/Users/gigam/IdeaProjects/erp-auto-test/src/test/java/com/erp/tests/functional/analytics/PlanAnalyticsExcelExportApiTest.java: Recompile with -Xlint:unchecked for details.
[INFO] -------------------------------------------------------------
[WARNING] COMPILATION WARNING : 
[INFO] -------------------------------------------------------------
[WARNING] location of system modules is not set in conjunction with -source 21
  not setting the location of system modules may lead to class files that cannot run on JDK 21
    --release 21 is recommended instead of -source 21 -target 21 because it sets the location of system modules automatically
[INFO] 1 warning
[INFO] -------------------------------------------------------------
[INFO] -------------------------------------------------------------
[ERROR] COMPILATION ERROR : 
[INFO] -------------------------------------------------------------
[ERROR] /C:/Users/gigam/IdeaProjects/erp-auto-test/src/test/java/com/erp/tests/ui/OperationHistoryTabsAccessUiTest.java:[359,36] cannot find symbol
  symbol:   method summaryCard(java.lang.String)
  location: variable history of type com.erp.pages.OperationHistoryTabsPage
[ERROR] /C:/Users/gigam/IdeaProjects/erp-auto-test/src/test/java/com/erp/tests/ui/OperationHistoryTabsAccessUiTest.java:[360,36] cannot find symbol
  symbol:   method summaryCard(java.lang.String)
  location: variable history of type com.erp.pages.OperationHistoryTabsPage
[ERROR] /C:/Users/gigam/IdeaProjects/erp-auto-test/src/test/java/com/erp/tests/ui/OperationHistoryTabsAccessUiTest.java:[366,40] cannot find symbol
  symbol:   method summaryCard(java.lang.String)
  location: variable history of type com.erp.pages.OperationHistoryTabsPage
[ERROR] /C:/Users/gigam/IdeaProjects/erp-auto-test/src/test/java/com/erp/tests/ui/OperationHistoryTabsAccessUiTest.java:[391,31] cannot find symbol
  symbol:   method summaryCard(java.lang.String)
  location: variable history of type com.erp.pages.OperationHistoryTabsPage
[ERROR] /C:/Users/gigam/IdeaProjects/erp-auto-test/src/test/java/com/erp/tests/ui/OperationHistoryTabsAccessUiTest.java:[392,36] cannot find symbol
  symbol:   method summaryCard(java.lang.String)
  location: variable history of type com.erp.pages.OperationHistoryTabsPage
[ERROR] /C:/Users/gigam/IdeaProjects/erp-auto-test/src/test/java/com/erp/tests/ui/OperationHistoryTabsAccessUiTest.java:[393,36] cannot find symbol
  symbol:   method summaryCard(java.lang.String)
  location: variable history of type com.erp.pages.OperationHistoryTabsPage
[ERROR] /C:/Users/gigam/IdeaProjects/erp-auto-test/src/test/java/com/erp/tests/ui/OperationHistoryTabsAccessUiTest.java:[397,40] cannot find symbol
  symbol:   method summaryCard(java.lang.String)
  location: variable history of type com.erp.pages.OperationHistoryTabsPage
[ERROR] /C:/Users/gigam/IdeaProjects/erp-auto-test/src/test/java/com/erp/tests/ui/OperationHistoryTabsAccessUiTest.java:[399,121] cannot find symbol
  symbol:   method summaryCard(java.lang.String)
  location: variable history of type com.erp.pages.OperationHistoryTabsPage
[ERROR] /C:/Users/gigam/IdeaProjects/erp-auto-test/src/test/java/com/erp/tests/ui/OperationHistoryTabsAccessUiTest.java:[1037,31] cannot find symbol
  symbol:   method summaryCard(java.lang.String)
  location: variable history of type com.erp.pages.OperationHistoryTabsPage
[ERROR] /C:/Users/gigam/IdeaProjects/erp-auto-test/src/test/java/com/erp/tests/ui/OperationHistoryTabsAccessUiTest.java:[1047,31] cannot find symbol
  symbol:   method summaryCard(java.lang.String)
  location: variable history of type com.erp.pages.OperationHistoryTabsPage
[INFO] 10 errors 
[INFO] -------------------------------------------------------------
[INFO] ------------------------------------------------------------------------
[INFO] BUILD FAILURE
[INFO] ------------------------------------------------------------------------
[INFO] Total time:  03:06 min
[INFO] Finished at: 2026-11-25T16:02:20+02:00
[INFO] ------------------------------------------------------------------------
[ERROR] Failed to execute goal org.apache.maven.plugins:maven-compiler-plugin:3.13.0:testCompile (default-testCompile) on project erp-test: Compilation failure: Compilation failure: 
[ERROR] /C:/Users/gigam/IdeaProjects/erp-auto-test/src/test/java/com/erp/tests/ui/OperationHistoryTabsAccessUiTest.java:[359,36] cannot find symbol
[ERROR]   symbol:   method summaryCard(java.lang.String)
[ERROR]   location: variable history of type com.erp.pages.OperationHistoryTabsPage
[ERROR] /C:/Users/gigam/IdeaProjects/erp-auto-test/src/test/java/com/erp/tests/ui/OperationHistoryTabsAccessUiTest.java:[360,36] cannot find symbol
[ERROR]   symbol:   method summaryCard(java.lang.String)
[ERROR]   location: variable history of type com.erp.pages.OperationHistoryTabsPage
[ERROR] /C:/Users/gigam/IdeaProjects/erp-auto-test/src/test/java/com/erp/tests/ui/OperationHistoryTabsAccessUiTest.java:[366,40] cannot find symbol
[ERROR]   symbol:   method summaryCard(java.lang.String)
[ERROR]   location: variable history of type com.erp.pages.OperationHistoryTabsPage
[ERROR] /C:/Users/gigam/IdeaProjects/erp-auto-test/src/test/java/com/erp/tests/ui/OperationHistoryTabsAccessUiTest.java:[391,31] cannot find symbol
[ERROR]   symbol:   method summaryCard(java.lang.String)
[ERROR]   location: variable history of type com.erp.pages.OperationHistoryTabsPage
[ERROR] /C:/Users/gigam/IdeaProjects/erp-auto-test/src/test/java/com/erp/tests/ui/OperationHistoryTabsAccessUiTest.java:[392,36] cannot find symbol
[ERROR]   symbol:   method summaryCard(java.lang.String)
[ERROR]   location: variable history of type com.erp.pages.OperationHistoryTabsPage
[ERROR] /C:/Users/gigam/IdeaProjects/erp-auto-test/src/test/java/com/erp/tests/ui/OperationHistoryTabsAccessUiTest.java:[393,36] cannot find symbol
[ERROR]   symbol:   method summaryCard(java.lang.String)
[ERROR]   location: variable history of type com.erp.pages.OperationHistoryTabsPage
[ERROR] /C:/Users/gigam/IdeaProjects/erp-auto-test/src/test/java/com/erp/tests/ui/OperationHistoryTabsAccessUiTest.java:[397,40] cannot find symbol
[ERROR]   symbol:   method summaryCard(java.lang.String)
[ERROR]   location: variable history of type com.erp.pages.OperationHistoryTabsPage
[ERROR] /C:/Users/gigam/IdeaProjects/erp-auto-test/src/test/java/com/erp/tests/ui/OperationHistoryTabsAccessUiTest.java:[399,121] cannot find symbol
[ERROR]   symbol:   method summaryCard(java.lang.String)
[ERROR]   location: variable history of type com.erp.pages.OperationHistoryTabsPage
[ERROR] /C:/Users/gigam/IdeaProjects/erp-auto-test/src/test/java/com/erp/tests/ui/OperationHistoryTabsAccessUiTest.java:[1037,31] cannot find symbol
[ERROR]   symbol:   method summaryCard(java.lang.String)
[ERROR]   location: variable history of type com.erp.pages.OperationHistoryTabsPage
[ERROR] /C:/Users/gigam/IdeaProjects/erp-auto-test/src/test/java/com/erp/tests/ui/OperationHistoryTabsAccessUiTest.java:[1047,31] cannot find symbol
[ERROR]   symbol:   method summaryCard(java.lang.String)
[ERROR]   location: variable history of type com.erp.pages.OperationHistoryTabsPage
[ERROR] -> [Help 1]
[ERROR] 
[ERROR] To see the full stack trace of the errors, re-run Maven with the -e switch.
[ERROR] Re-run Maven using the -X switch to enable full debug logging.
[ERROR] 
[ERROR] For more information about the errors and possible solutions, please read the following articles:
[ERROR] [Help 1] http://cwiki.apache.org/confluence/display/MAVEN/MojoFailureException

```

## Цільовий javac (exit 0)

```text
Picked up JAVA_TOOL_OPTIONS: -Dfile.encoding=UTF-8
warning: [options] location of system modules is not set in conjunction with -source 21
  not setting the location of system modules may lead to class files that cannot run on JDK 21
    --release 21 is recommended instead of -source 21 -target 21 because it sets the location of system modules automatically
1 warning

```
