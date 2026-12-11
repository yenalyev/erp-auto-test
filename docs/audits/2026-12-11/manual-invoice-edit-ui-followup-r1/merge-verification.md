# Перевірка інтеграції накладних у master

Ізольований checkout гілки `codex/manual-invoice-edit-merge-20261211`, базова ревізія `6ef62fd63841d775d7540b7becfcc298e7d76d7d` (`origin/master`). Перенесено лише зміни цього чату: редагування накладних, UI-доповнення, відповідні helpers, REQ/AC, TCM-скрипти та докази. Спільні файли endpoints, базових fixtures і suites залишено з актуального master. Початковий робочий checkout з його сторонніми незакоміченими змінами не перемикався й не очищався.

## Фактична перевірка

- `mvn test -Dsuite=framework -Dtcm.enabled=false -Dgoogle.sheets.enabled=false`: **221 PASS / 0 FAIL / 0 SKIP**, configuration failures = 0.
- `RegressionSuiteCompletenessTest`: PASS.
- SHA-256 фактичного TestNG XML: `0fe14ee0c471a2c56dcfeb37e4e3522140e60f7b4ecc2b46d677269d60ce7017`.
- Попередній dev-scope: 21 останніх PASS, зокрема три UI-сценарії, [звіт і TCM](report.md). Цей інтеграційний framework-прогін не є новим ERP-прогоном.
- `git diff --cached --check`: PASS. Кількість тестів framework зросла від попереднього локального прогону, бо актуальний master містить інші раніше змерджені перевірки.
- Підсумки початкових TestNG прогонів додано до `testng-summary.md` у двох audit-каталогах; посилання на них не залежать від локального ignored target. Скриншоти й PDF збережено без змін.
