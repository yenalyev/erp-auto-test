# Framework перевірки

156 PASS / 0 FAIL / 0 SKIP; configuration failures 0.

- com.erp.tests.framework.RegressionSuiteCompletenessTest.allRunnableErpTestsAreRegisteredInRegressionSuite: PASS

Підтримуваний suite framework.xml виконано поза sandbox через mvn surefire:test. Через паралельні зміни InvoiceImportUiTest загальна testCompile завершувалася помилкою; два utility framework класи, яких не було після незавершеної компіляції, скомпільовано javac21 -proc:none з Maven dependency classpath. Джерела тестів не виключалися й не змінювалися для обходу дефектів.
