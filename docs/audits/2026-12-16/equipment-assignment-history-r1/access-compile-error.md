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
[INFO] Copying 3 resources from src\main\resources to target\classes
[INFO] 
[INFO] --- compiler:3.13.0:compile (default-compile) @ erp-test ---
[INFO] Nothing to compile - all classes are up to date.
[INFO] 
[INFO] --- resources:3.3.1:testResources (default-testResources) @ erp-test ---
[INFO] Copying 310 resources from src\test\resources to target\test-classes
[INFO] 
[INFO] --- compiler:3.13.0:testCompile (default-testCompile) @ erp-test ---
[INFO] Recompiling the module because of changed source code.
[INFO] Compiling 519 source files with javac [debug parameters target 21] to target\test-classes
[INFO] /C:/Users/gigam/IdeaProjects/erp-auto-test/src/test/java/com/erp/tests/framework/ProductionRunContractTest.java: Some input files use or override a deprecated API.
[INFO] /C:/Users/gigam/IdeaProjects/erp-auto-test/src/test/java/com/erp/tests/framework/ProductionRunContractTest.java: Recompile with -Xlint:deprecation for details.
[INFO] /C:/Users/gigam/IdeaProjects/erp-auto-test/src/test/java/com/erp/tests/functional/analytics/PlanAnalyticsExcelExportApiTest.java: Some input files use unchecked or unsafe operations.
[INFO] /C:/Users/gigam/IdeaProjects/erp-auto-test/src/test/java/com/erp/tests/functional/analytics/PlanAnalyticsExcelExportApiTest.java: Recompile with -Xlint:unchecked for details.
[INFO] Some messages have been simplified; recompile with -Xdiags:verbose to get full output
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
[ERROR] /C:/Users/gigam/IdeaProjects/erp-auto-test/src/test/java/com/erp/tests/functional/equipment/EquipmentAssignmentHistoryApiTest.java:[58,80] incompatible types: java.lang.Long cannot be converted to java.lang.String
[ERROR] /C:/Users/gigam/IdeaProjects/erp-auto-test/src/test/java/com/erp/tests/functional/equipment/EquipmentAssignmentHistoryApiTest.java:[93,33] incompatible types: java.lang.String cannot be converted to java.lang.Long
[ERROR] /C:/Users/gigam/IdeaProjects/erp-auto-test/src/test/java/com/erp/tests/functional/equipment/EquipmentAssignmentHistoryApiTest.java:[95,29] incompatible types: java.lang.Long cannot be converted to java.lang.String
[ERROR] /C:/Users/gigam/IdeaProjects/erp-auto-test/src/test/java/com/erp/tests/functional/equipment/EquipmentAssignmentHistoryApiTest.java:[97,50] incompatible types: java.lang.Long cannot be converted to java.lang.String
[ERROR] /C:/Users/gigam/IdeaProjects/erp-auto-test/src/test/java/com/erp/tests/functional/equipment/EquipmentAssignmentHistoryApiTest.java:[98,50] incompatible types: java.lang.Long cannot be converted to java.lang.String
[ERROR] /C:/Users/gigam/IdeaProjects/erp-auto-test/src/test/java/com/erp/tests/functional/equipment/EquipmentAssignmentHistoryApiTest.java:[99,50] incompatible types: java.lang.Long cannot be converted to java.lang.String
[INFO] 6 errors 
[INFO] -------------------------------------------------------------
[INFO] ------------------------------------------------------------------------
[INFO] BUILD FAILURE
[INFO] ------------------------------------------------------------------------
[INFO] Total time:  38.652 s
[INFO] Finished at: 2026-12-16T10:57:45+02:00
[INFO] ------------------------------------------------------------------------
[ERROR] Failed to execute goal org.apache.maven.plugins:maven-compiler-plugin:3.13.0:testCompile (default-testCompile) on project erp-test: Compilation failure: Compilation failure: 
[ERROR] /C:/Users/gigam/IdeaProjects/erp-auto-test/src/test/java/com/erp/tests/functional/equipment/EquipmentAssignmentHistoryApiTest.java:[58,80] incompatible types: java.lang.Long cannot be converted to java.lang.String
[ERROR] /C:/Users/gigam/IdeaProjects/erp-auto-test/src/test/java/com/erp/tests/functional/equipment/EquipmentAssignmentHistoryApiTest.java:[93,33] incompatible types: java.lang.String cannot be converted to java.lang.Long
[ERROR] /C:/Users/gigam/IdeaProjects/erp-auto-test/src/test/java/com/erp/tests/functional/equipment/EquipmentAssignmentHistoryApiTest.java:[95,29] incompatible types: java.lang.Long cannot be converted to java.lang.String
[ERROR] /C:/Users/gigam/IdeaProjects/erp-auto-test/src/test/java/com/erp/tests/functional/equipment/EquipmentAssignmentHistoryApiTest.java:[97,50] incompatible types: java.lang.Long cannot be converted to java.lang.String
[ERROR] /C:/Users/gigam/IdeaProjects/erp-auto-test/src/test/java/com/erp/tests/functional/equipment/EquipmentAssignmentHistoryApiTest.java:[98,50] incompatible types: java.lang.Long cannot be converted to java.lang.String
[ERROR] /C:/Users/gigam/IdeaProjects/erp-auto-test/src/test/java/com/erp/tests/functional/equipment/EquipmentAssignmentHistoryApiTest.java:[99,50] incompatible types: java.lang.Long cannot be converted to java.lang.String
[ERROR] -> [Help 1]
[ERROR] 
[ERROR] To see the full stack trace of the errors, re-run Maven with the -e switch.
[ERROR] Re-run Maven using the -X switch to enable full debug logging.
[ERROR] 
[ERROR] For more information about the errors and possible solutions, please read the following articles:
[ERROR] [Help 1] http://cwiki.apache.org/confluence/display/MAVEN/MojoFailureException
