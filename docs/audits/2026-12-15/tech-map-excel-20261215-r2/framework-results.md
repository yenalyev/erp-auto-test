# Framework suite — 15.12.2026

Результати: {'PASS': 191}.

[TestNG XML](framework/surefire-reports/testng-results.xml) · [Maven log](framework.log)

## Реєстрація регресії

com.erp.tests.framework.RegressionSuiteCompletenessTest#allRunnableErpTestsAreRegisteredInRegressionSuite: PASS

Configuration failures: 0

Запуск: mvn -o surefire:test -Denv=dev -Dsuite=framework -Dtcm.enabled=false. Поточні класи вже скомпільовані feature-прогоном; ERP/БД не використовуються.
