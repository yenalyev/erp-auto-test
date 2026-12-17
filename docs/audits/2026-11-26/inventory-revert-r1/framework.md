# Framework — 26.11.2026

Підтримуваний suite: framework.

Фактичний TestNG: {"PASS": 160}; configuration failures/skips: 0. Maven exit 0, BUILD SUCCESS.

- com.erp.tests.framework.RegressionSuiteCompletenessTest#allRunnableErpTestsAreRegisteredInRegressionSuite → PASS

Джерело: target/inventory-revert-20261126-framework/surefire-reports/testng-results.xml; Maven log у тому самому каталозі прогону. Повна ERP-регресія не запускалася.

Після додавання описів відомих дефектів у @Description API-006/008 запущено повторний framework. Перша команда помилково передавала незаквочені dotted -D аргументи PowerShell: Unknown lifecycle phase .database=false; тести не починалися. Лог збережено в maven-final.log. Формат аргументів виправлено на масив рядків, запущено повторно; фінальний XML surefire-reports-final/testng-results.xml підтвердив 160 PASS / 0 FAIL / 0 SKIP, configuration failures/skips=0 та PASS RegressionSuiteCompletenessTest; Maven exit 0, BUILD SUCCESS (maven-final-corrected.log). Assertions продуктового контракту не змінювалися.
