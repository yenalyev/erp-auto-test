# Перша спроба — compilation failure

ERP не викликалася; TestNG не стартував. Паралельна зміна OperationHistoryTabsPage/OperationHistoryTabsAccessUiTest; метод receivedResourceCard уже присутній після компіляції.

```text
[ERROR] COMPILATION ERROR : 
[ERROR] /C:/Users/gigam/IdeaProjects/erp-auto-test/src/test/java/com/erp/tests/ui/OperationHistoryTabsAccessUiTest.java:[358,36] cannot find symbol
[ERROR] /C:/Users/gigam/IdeaProjects/erp-auto-test/src/test/java/com/erp/tests/ui/OperationHistoryTabsAccessUiTest.java:[359,36] cannot find symbol
[ERROR] /C:/Users/gigam/IdeaProjects/erp-auto-test/src/test/java/com/erp/tests/ui/OperationHistoryTabsAccessUiTest.java:[365,40] cannot find symbol
[ERROR] /C:/Users/gigam/IdeaProjects/erp-auto-test/src/test/java/com/erp/tests/ui/OperationHistoryTabsAccessUiTest.java:[387,35] cannot find symbol
[ERROR] /C:/Users/gigam/IdeaProjects/erp-auto-test/src/test/java/com/erp/tests/ui/OperationHistoryTabsAccessUiTest.java:[388,40] cannot find symbol
[ERROR] /C:/Users/gigam/IdeaProjects/erp-auto-test/src/test/java/com/erp/tests/ui/OperationHistoryTabsAccessUiTest.java:[391,44] cannot find symbol
[ERROR] /C:/Users/gigam/IdeaProjects/erp-auto-test/src/test/java/com/erp/tests/ui/OperationHistoryTabsAccessUiTest.java:[393,125] cannot find symbol
[ERROR] Failed to execute goal org.apache.maven.plugins:maven-compiler-plugin:3.13.0:testCompile (default-testCompile) on project erp-test: Compilation failure: Compilation failure: 
[ERROR] /C:/Users/gigam/IdeaProjects/erp-auto-test/src/test/java/com/erp/tests/ui/OperationHistoryTabsAccessUiTest.java:[358,36] cannot find symbol
[ERROR]   symbol:   method receivedResourceCard()
[ERROR]   location: variable history of type com.erp.pages.OperationHistoryTabsPage
[ERROR] /C:/Users/gigam/IdeaProjects/erp-auto-test/src/test/java/com/erp/tests/ui/OperationHistoryTabsAccessUiTest.java:[359,36] cannot find symbol
[ERROR]   symbol:   method receivedResourceCard()
[ERROR]   location: variable history of type com.erp.pages.OperationHistoryTabsPage
[ERROR] /C:/Users/gigam/IdeaProjects/erp-auto-test/src/test/java/com/erp/tests/ui/OperationHistoryTabsAccessUiTest.java:[365,40] cannot find symbol
[ERROR]   symbol:   method receivedResourceCard()
[ERROR]   location: variable history of type com.erp.pages.OperationHistoryTabsPage
[ERROR] /C:/Users/gigam/IdeaProjects/erp-auto-test/src/test/java/com/erp/tests/ui/OperationHistoryTabsAccessUiTest.java:[387,35] cannot find symbol
[ERROR]   symbol:   method receivedResourceCard()
[ERROR]   location: variable history of type com.erp.pages.OperationHistoryTabsPage
[ERROR] /C:/Users/gigam/IdeaProjects/erp-auto-test/src/test/java/com/erp/tests/ui/OperationHistoryTabsAccessUiTest.java:[388,40] cannot find symbol
[ERROR]   symbol:   method receivedResourceCard()
[ERROR]   location: variable history of type com.erp.pages.OperationHistoryTabsPage
[ERROR] /C:/Users/gigam/IdeaProjects/erp-auto-test/src/test/java/com/erp/tests/ui/OperationHistoryTabsAccessUiTest.java:[391,44] cannot find symbol
[ERROR]   symbol:   method receivedResourceCard()
[ERROR]   location: variable history of type com.erp.pages.OperationHistoryTabsPage
[ERROR] /C:/Users/gigam/IdeaProjects/erp-auto-test/src/test/java/com/erp/tests/ui/OperationHistoryTabsAccessUiTest.java:[393,125] cannot find symbol
[ERROR]   symbol:   method receivedResourceCard()
[ERROR]   location: variable history of type com.erp.pages.OperationHistoryTabsPage
[ERROR] -> [Help 1]
[ERROR] 
[ERROR] To see the full stack trace of the errors, re-run Maven with the -e switch.
[ERROR] Re-run Maven using the -X switch to enable full debug logging.
[ERROR] 
[ERROR] For more information about the errors and possible solutions, please read the following articles:
[ERROR] [Help 1] http://cwiki.apache.org/confluence/display/MAVEN/MojoFailureException
```
