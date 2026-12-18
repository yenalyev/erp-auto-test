# Спроби компіляції до live-прогону

Обидві спроби нижче завершилися до виконання TestNG; результатів ERP-тестів немає.

## tr-role-framework-20261218-r1

```text
[ERROR] COMPILATION ERROR : 
[ERROR] /C:/Users/gigam/IdeaProjects/erp-auto-test/src/main/java/com/erp/fixtures/TransportLocationRoleFixture.java:[31,5] method does not override or implement a method from a supertype
[ERROR] Failed to execute goal org.apache.maven.plugins:maven-compiler-plugin:3.13.0:compile (default-compile) on project erp-test: Compilation failure
[ERROR] /C:/Users/gigam/IdeaProjects/erp-auto-test/src/main/java/com/erp/fixtures/TransportLocationRoleFixture.java:[31,5] method does not override or implement a method from a supertype
[ERROR] 
[ERROR] -> [Help 1]
[ERROR] 
[ERROR] To see the full stack trace of the errors, re-run Maven with the -e switch.
[ERROR] Re-run Maven using the -X switch to enable full debug logging.
[ERROR] 
[ERROR] For more information about the errors and possible solutions, please read the following articles:
[ERROR] [Help 1] http://cwiki.apache.org/confluence/display/MAVEN/MojoFailureException
```

## tr-role-framework-20261218-r2

```text
[ERROR] COMPILATION ERROR : 
[ERROR] /C:/Users/gigam/IdeaProjects/erp-auto-test/src/test/java/com/erp/tests/ui/OrderRotaTest.java:[139,49] cannot find symbol
[ERROR] Failed to execute goal org.apache.maven.plugins:maven-compiler-plugin:3.13.0:testCompile (default-testCompile) on project erp-test: Compilation failure
[ERROR] /C:/Users/gigam/IdeaProjects/erp-auto-test/src/test/java/com/erp/tests/ui/OrderRotaTest.java:[139,49] cannot find symbol
[ERROR]   symbol:   method json()
[ERROR]   location: variable r of type com.microsoft.playwright.Response
[ERROR] 
[ERROR] -> [Help 1]
[ERROR] 
[ERROR] To see the full stack trace of the errors, re-run Maven with the -e switch.
[ERROR] Re-run Maven using the -X switch to enable full debug logging.
[ERROR] 
[ERROR] For more information about the errors and possible solutions, please read the following articles:
[ERROR] [Help 1] http://cwiki.apache.org/confluence/display/MAVEN/MojoFailureException
```

Перша помилка — зайвий `@Override` у новій фікстурі; виправлено у межах задачі.
Друга — сторонній untracked `OrderRotaTest.java` із `Playwright Response.json()`; під час роботи інший процес замінив цей виклик на `text()`. Агент цей файл не редагував. Наступний стандартний runner компілює поточне дерево без виключення тестів.
