# Довідка для інвентаризації — прийнята реалізація / dev

Дата: 27.10.2026, Europe/Kyiv. Вимога: REQ-INV-HELP, батьківська REQ-WMS-003.

## Результат

- Оновлені UI-тести: **6 PASS / 0 FAIL / 0 SKIP**, configuration failures: **0**.
- Повторний framework suite: **129 PASS / 0 FAIL / 0 SKIP**; RegressionSuiteCompletenessTest — PASS.
- Cleanup усіх власних локацій підтверджено повторними GET active=false. Всі 6 перевірок ізоляції та cleanupOwnedLocations — PASS.
- Production і local TCM: документація, 5 AC, 6 ACTIVE автоматизованих кейсів та новий прогін з 6 PASS збережені й прочитані назад. Unmatched/outOfScope: порожні.

## Погодження обсягу

Після первісного прогону 2 PASS / 4 FAIL користувач явно погодив: «приймаємо це за реалізацію вимог - внеси зміни в документацію та тести». Зафіксовано поточну розгорнуту реалізацію: таблиця семи причин, коротка інструкція, контекстний приклад за вибором причини та безпечна заміна префікса коментаря.

Розгорнуті вступні абзаци, правила «Що / Чому / Хто», інструкція завершення та винятки виключені з обов’язкового вмісту цієї модалки за цим погодженням. Початковий контракт і результати залишилися в історії; нові очікування мають окремий прогін. Кейси 003 і 004 збережені під своїми ID та перевіряють додаткові приклади і ручне розпізнавання причини; тести не вимикалися.

## Покриття

- TC-INV-HELP-UI-001 — усі 7 пар причина/коли, порожній початковий коментар і запрошення вибрати причину.
- TC-INV-HELP-UI-002 — коротка інструкція, шаблон, попередження; усі 4 початкові приклади через реальні кліки, збереження чернетки, заміна префікса і повторний клік без дублювання.
- TC-INV-HELP-UI-003 — приклади часткового переобліку, первинної інвентаризації, виправлення помилки; перемикання зі збереженням решти чернетки.
- TC-INV-HELP-UI-004 — введена вручну причина зі змішаним регістром та початковими пробілами; виділення рядка, приклад, невідомий текст та очищення поля.
- TC-INV-HELP-UI-005 — перегляд довідки зберігає чернетку; скасування не створює процес.
- TC-INV-HELP-UI-006 — порожній/пробільний коментар блокує відправку; явний POST, trim, повторний GET та reload підтверджують єдиний REQUESTED.

Середовище: https://dev.cukerochka.sbs; backend https://dev.cukerochka.sbs/server. ADMIN, Chrome, ізольовані динамічні root та дві дочірні локації. Залишки й історія контрольної локації незмінні.

Власні локації прийнятого прогону: [5462 inv-help-root-loc_1793108720590_T1, 5463 inv-help-subject-loc_1793108731468_T1, 5464 inv-help-control-loc_1793108732087_T1]. Pending запит прибрано, всі 3 локації архівовано. Продуктовий код не змінювався.

## Артефакти

- Вимога: [REQ-INV-HELP](../../REQ-INV-HELP.md).
- Тести: [InventoryRequestHelpUiTest](../../../src/test/java/com/erp/tests/ui/InventoryRequestHelpUiTest.java).
- Page Object: [InventoryRequestHelpPage](../../../src/main/java/com/erp/pages/InventoryRequestHelpPage.java).
- Підтримуваний suite: inventory-request-help; також inventory, ui, regression.
- Фактичні результати: [accepted-results.json](inventory-request-help-accepted-results.json).
- Докази: [TestNG](inventory-request-help-accepted-evidence/testng-results.xml), 18 скриншотів та видимий текст модалки в inventory-request-help-accepted-evidence/.
- Framework: [TestNG](inventory-request-help-accepted-framework-testng.xml), [підсумок і SHA-256 джерел](inventory-request-help-accepted-framework-results.json).
- Первісний контракт: [original-contract.md](inventory-request-help-original-contract.md); попередні результати: final-results.json, intermediate-results.json, initial-results.json.

## TCM

Production: [вимога й кейси](http://tcm.lab/projects/1?feature=184), [прийнятий прогін 213](http://tcm.lab/test-runs/213). Local: [вимога й кейси](http://localhost:18100/projects/1?feature=179), [прийнятий прогін 275](http://localhost:18100/test-runs/275). В обох прогонах environment=dev, COMPLETED, 6 matched, 6 PASS; зв’язки REQ → AC → TC → UI automation збережені.

Попередні 2 PASS / 4 FAIL до зміни контракту: [production 207](http://tcm.lab/test-runs/207), [local 269](http://localhost:18100/test-runs/269). Початкову помилку regex у тесті виправлено до цих виконань; її окрема історія також збережена (production 205, local 267). DNS/loopback обмеження пісочниці обійдено повторними дозволеними запусками; вони не враховуються як продуктові дефекти.

Перевірка збереження: accepted-prod-sync.json, accepted-results-local-run.json, local-final-statuses.json, local-sync.json. Для local import попередній GET suite фіксує AUTO plan перед окремою транзакцією імпорту; це усунуло HTTP 500 без змін TCM сервісу. Повторний імпорт використовує той самий remoteRunId.

