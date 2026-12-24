# Framework перевірки

Offline `mvn test -Dsuite=framework`: 193 PASS, 0 FAIL, 0 SKIP; BUILD SUCCESS. Доказ: framework-testng.xml. `RegressionSuiteCompletenessTest` входить у цей suite; новий метод міститься в уже зареєстрованому класі InvoiceImportUiTest.

Після цього додано відновлення admin cookies у спільному arrange для ізоляції наступних тестів після сценарію керівника служби. Остаточна версія повторно скомпільована й перевірена: **193 PASS, 0 FAIL, 0 SKIP**, BUILD SUCCESS (14:07:49 Europe/Kyiv). Доказ: framework-final-testng.xml. Перевірка синтаксису TCM script і git diff --check успішні.
