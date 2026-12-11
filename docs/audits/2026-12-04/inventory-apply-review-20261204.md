# Застосування відредагованого запиту на інвентаризацію

Перевірка від 04.12.2026 за київським часом. ERP dev `https://dev.cukerochka.sbs/server`. Авторизований GET `/actuator/info` повернув HTTP 200 і ревізію `e7da2cb`. Коміт виправлення `da1d4b42` входить до цієї ревізії. [Коміт Forgejo](https://forgejo.faita.army/CandyShop/candyshop-backend/commit/da1d4b42b1adce4d14968444ee1dd23d5f65fc02) · [Звірка dev](../../../target/inventory-apply-review-20261204/dev-readback-evidence.txt)

## Послідовне застосування на dev

- **REQ-INV-COMMENTS → AC-04 → TC-INV-COMMENTS-API-003 → PASS.** Наявний `InventoryEventApiTest#applyingEditedChangesAppendsEventAndChangesStockExactlyOnce` створив запит із дельтою +2, відредагував її до +4 і перевірив застосування. Застосування повернуло HTTP 200. Після повтору з іншим коментарем API повернув HTTP 409. Повторне читання підтвердило залишок 14, стан `CLOSED` і одну подію `APPLIED` із коментарем успішної дії. Сусідні ресурси, контрольна локація та її історія пройшли перевірки ізоляції. [Метод автотесту](../../../src/test/java/com/erp/tests/functional/inventory/InventoryEventApiTest.java#L90) · [TestNG](../../../target/inventory-apply-review-20261204/surefire-reports/testng-results.xml)
- TestNG і Allure підтвердили 1 PASS, 0 FAIL, 0 SKIP. Усі конфігураційні кроки TestNG пройшли. Метод виконувався 7209 мс. [Allure](../../../target/inventory-apply-review-20261204/allure-results/)

## Одночасне застосування

- **REQ-INV-COMMENTS → AC-04 → TC-INV-COMMENTS-API-004 → історичний FAIL від 02.12.2026.** Зафіксовано дві відповіді HTTP 200, залишок 18 і дві події `APPLIED` із різними коментарями. Наслідок для обліку — завищення залишку на 4 одиниці в цьому сценарії. Одночасний кейс на dev у поточному прогоні не виконувався. [Історичний результат](../2026-12-02/inventory-event-history/inventory-history-r2-results.json)
- У розгорнутій ревізії backend блокує переходи інвентаризації на рівні локації до кінця транзакції. Після отримання блокування код читає актуальний процес і перевіряє `REQUESTED` перед записом події та зміною залишку. Це перевірка реалізації в коді. Поведінка за одночасних запитів у поточному розгортанні залишається відкритою.

## Framework і склад регресії

- `framework` suite — 191 PASS, 0 FAIL, 0 SKIP. `RegressionSuiteCompletenessTest#allRunnableErpTestsAreRegisteredInRegressionSuite` пройшов. Клас `InventoryEventApiTest` зареєстровано в `inventory-expanded-comments`, `inventory-process`, `inventory` і `regression`. Використано наявний тест із робочої копії. Його файл ще не відстежується Git. [Результат framework](../../../target/inventory-apply-review-20261204/framework-surefire/testng-results.xml) · [Склад regression suite](../../../src/test/resources/suites/regression.xml#L288)
- Scope охопив застосування відредагованого запиту, відмову послідовного повтору, історію та ізоляцію. Сценарії UI, міграції й повну ERP-регресію цього разу не запускали.

## Свіжість коду Forgejo

- Backend. Робоча гілка `codex/planerka`, SHA `6a68b563ff5365ac38b79e34ad2c56f1e898ae7b`, із локальними змінами. `git fetch` зіткнувся з відмовою запису `.git/FETCH_HEAD`. `git ls-remote` підтвердив `develop` із SHA `e7da2cbeb174d76901af3f3d614be9ea6cc7aa08`. Локальна `develop` має 0 власних комітів і відстає на 354. Прочитано `forgejo/develop` із тим самим SHA. [Backend Forgejo](https://forgejo.faita.army/CandyShop/candyshop-backend.git)
- Frontend. Робоча гілка `codex/planerka`, SHA `06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9`, із локальними змінами. `git fetch` зіткнувся з відмовою запису `.git/FETCH_HEAD`. `git ls-remote` підтвердив `develop` із SHA `9390b9f4db05f3ad992803f8c26b8bc8c4973f87`. Локальна `develop` має 0 власних комітів і відстає на 452. Контракт клієнта прочитано з `forgejo/develop` із тим самим SHA. [Frontend Forgejo](https://forgejo.faita.army/CandyShop/candyshop-frontend.git)

## Очищення й TCM

- Повторний GET підтвердив архівацію та нульові залишки трьох локацій `14947`–`14949` і деактивацію чотирьох ресурсів `17141`–`17144`. Усі належать поточному прогону. [Доказ очищення](../../../target/inventory-apply-review-20261204/dev-readback-evidence.txt)
- **Stage TCM.** Уточнено `AC-04` і очікування в двох наявних кейсах. Повторним GET підтверджено зв’язки з AC і автотестами та новий `PASS` у прогоні 161 із середовищем `dev`. Історичний `FAIL` лишився у прогоні 151. [Вимога](http://localhost:18100/features/125) · [API-003](http://localhost:18100/test-cases/by-test-id/TC-INV-COMMENTS-API-003) · [API-004](http://localhost:18100/test-cases/by-test-id/TC-INV-COMMENTS-API-004) · [Прогін 161](http://localhost:18100/test-runs/161)
- **Production TCM.** GET підтвердив чинні вимогу, обидва кейси, історичний `FAIL` у прогоні 454 і попередній послідовний `PASS` у прогоні 461. Автоматична перевірка дозволів відхилила оновлення й публікацію, оскільки запит стосується ERP dev, а дія змінює дані production TCM. Для синхронізації потрібне окреме підтвердження запису в production TCM. [Вимога](http://tcm.local/features/178) · [API-003](http://tcm.local/test-cases/by-test-id/TC-INV-COMMENTS-API-003) · [API-004](http://tcm.local/test-cases/by-test-id/TC-INV-COMMENTS-API-004) · [Історичний прогін 454](http://tcm.local/test-runs/454)

Статус роботи — частково виконано. Послідовну поведінку після виправлення підтверджено на dev. Відкритими лишилися конкурентний ретест на dev і синхронізація production TCM.
