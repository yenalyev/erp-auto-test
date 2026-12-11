# Експорт переміщень — ретест фіксу, dev, 27.10.2026

ERP: https://dev.cukerochka.sbs/server; frontend: https://dev.cukerochka.sbs.
Виконання: Java 21, TestNG, RestAssured, Chrome/Playwright, read-only JDBC для незалежного очікування груп.
Підготовка і перевірки виконуються як ADMIN на власних динамічних локаціях; анонімний доступ перевіряється окремо. Production ERP не тестувався.

## Актуальний контракт

Останній опис користувача має пріоритет: Категорія перед Назва, далі Кількість та Од. виміру.
У Видано/Отримано деталізація обирається через Попартійно. Попередня вимога модального вікна замінена поточним сценарієм; історичні результати збережені.
[Спільна вимога й кейси](../../REQ-REL-EXPORT-REFACTOR.md), [глобальний експорт](../../REQ-REL-COL.md).

## Виконання

Початковий запуск `rel-export-fix-retest-dev-20261027-01`: **18 PASS / 0 FAIL / 0 SKIP**, але **4 configuration failures** у cleanup.
Причина в тестовій fixture: батьківська локація архівувалася перед дочірньою, ERP повертав 400.
Виправлено використання наявного порядку registry: дочірні створені локації очищуються першими.
Додано локальну регресійну перевірку цього обмеження; SUT не змінювався.
[Результати початкового запуску](rel-export-fix-retest-dev-20261027-01-results.json), [TestNG](rel-export-fix-retest-dev-20261027-01-testng.xml).

Контрольний запуск `rel-export-fix-retest-dev-20261027-02`: **18 PASS / 0 FAIL / 0 SKIP**, **0 configuration failures**. Усі вихідні кроки дефекту й описана нижче суміжна регресія пройшли. **Фікс підтверджений на dev в межах погодженого контракту.**
[Контрольні результати](rel-export-fix-retest-dev-20261027-02-results.json), [TestNG](rel-export-fix-retest-dev-20261027-02-testng.xml).

Фінальний `framework`: **130 PASS / 0 FAIL / 0 SKIP**, включно з `RegressionSuiteCompletenessTest` та `trackedCleanupArchivesChildBeforeItsParent`.
[Framework TestNG](rel-export-fix-framework-final-20261027-testng.xml).
Попередні 129 PASS до зміни cleanup збережено [окремо](rel-export-fix-framework-20261027-testng.xml); перший sandbox-запуск framework був зупинений без підсумку, завершені перевірки виконано поза мережевим обмеженням sandbox.

## Покриття

- Точні 16 базових колонок у Видано/Отримано й Логістиці; 18 при деталізації.
- Точні 20/22 колонки глобального експорту та додаткові Тип БЧ, Тип Носія, Завод, Вага лише наприкінці глобального файлу.
- Реальні UI-завантаження обох журналів, Попартійно, Логістики та глобального експорту.
- Точний підпис Включити партії та техкарти, початковий false та false → true → false.
- Партії 5/2/8 із сумою 15 та двома техкартами; інший ресурс не отримує чужих партій, зовнішня партія не отримує чужої техкарти.
- Паритет двох API, відсутній include_batches/false/true, незмінність записів після повторного експорту, анонімний доступ.
- Три типи отримувачів, незалежність груп відправника/отримувача, повна пагінація, легітимні однакові передачі, сьогодні та сусідній день.

Експорт читає дані, тому ризик перегонів для зміни формату відсутній; незмінність записів перевірено повторним GET.
Повну ERP-регресію, повну RBAC-матрицю й навантажувальні перевірки цей ретест не охоплює.

## Cleanup

Початковий запуск відновлено за manifest лише з успішних POST-відповідей: **40/40 власних локацій active=false, без залишків; 11/11 ресурсів архівовані**.
[Manifest](relocation-export-fix-retest-initial-cleanup-manifest.json), [перевірене відновлення](relocation-export-fix-retest-initial-cleanup-verified.json).
Контрольний запуск завершив cleanup без конфігураційних помилок. Додатковий контроль за точними ID підтвердив **40/40 локацій active=false, без залишків; 11/11 ресурсів архівовані**. Цей контроль не виконав жодного DELETE: fixture вже очистила дані.
[Фінальний manifest](relocation-export-fix-retest-final-cleanup-manifest.json), [фінальна перевірка](relocation-export-fix-retest-final-cleanup-verified.json).
Разом для двох запусків перевірено очищення 80 власних локацій і 22 ресурсів.
Завершена/повернена історія лишається відповідно до правил ERP; сторонні сутності не очищувалися.

## Тести й докази

- [API журналу](../../../src/test/java/com/erp/tests/functional/relocation/RelocationBatchTechMapExportTest.java).
- [UI Видано/Отримано та Логістики](../../../src/test/java/com/erp/tests/ui/RelocationBatchTechMapExportUiTest.java).
- [API глобального експорту](../../../src/test/java/com/erp/tests/functional/analytics/RelocationExportColumnsApiTest.java), [UI глобального експорту](../../../src/test/java/com/erp/tests/ui/RelocationExportColumnsUiTest.java).
- Початкові XLSX і скриншоти: `rel-export-fix-retest-dev-20261027-01-evidence/`; конкретні файли перелічені в JSON результатів.
- Контрольні XLSX і скриншоти: `rel-export-fix-retest-dev-20261027-02-evidence/`; конкретні файли перелічені в контрольному JSON результатів.

Приклади доказів контрольного запуску:

- [Чекбокс глобального експорту](rel-export-fix-retest-dev-20261027-02-evidence/TC-REL-COL-UI-003-b44a988e-6623-461e-a21e-1847b7fc1b0c-attachment.png).
- [Отримано — базовий XLSX](rel-export-fix-retest-dev-20261027-02-evidence/TC-REL-XLS-005-ff17f0b0-2ccd-4a84-9d3c-650df5c1962b-attachment.xlsx).
- [Видано — попартійний XLSX](rel-export-fix-retest-dev-20261027-02-evidence/TC-REL-XLS-006-4c37b90b-e81d-4f43-b5d9-78363d48d842-attachment.xlsx).
- [Логістика — XLSX](rel-export-fix-retest-dev-20261027-02-evidence/TC-REL-XLS-009-8a018e81-75e5-49d5-b90b-495f1266ea8b-attachment.xlsx).

## TCM

Перед виконанням оновлено й повторно прочитано 2 вимоги, 12 AC і 18 кейсів зі стабільними ID та API/UI automation links.
Фактичний endpoint production MCP перевірено: http://tcm.lab. Local MCP вказує на 8100, тому використано погоджений local AI API http://localhost:18100.
Середовище результатів в обох системах — dev.

- Production: [REQ-EDIT_REL-011 і кейси](http://tcm.lab/projects/1?feature=136), [REQ-REL-COL і кейси](http://tcm.lab/projects/1?feature=176). Початкові прогони [217](http://tcm.lab/test-runs/217), [218](http://tcm.lab/test-runs/218); [повторне читання](relocation-export-fix-retest-initial-tcm-prod-runs.json).
- Local: [REQ-EDIT_REL-011 і кейси](http://localhost:18100/projects/1?feature=136), [REQ-REL-COL і кейси](http://localhost:18100/projects/1?feature=171). Початкові прогони [278](http://localhost:18100/test-runs/278), [279](http://localhost:18100/test-runs/279); [повторне читання](relocation-export-fix-retest-initial-tcm-local.json).

Контрольні прогони: production [219 — журнал, Логістика й партії](http://tcm.lab/test-runs/219), [220 — глобальний експорт](http://tcm.lab/test-runs/220); local [280 — журнал, Логістика й партії](http://localhost:18100/test-runs/280), [281 — глобальний експорт](http://localhost:18100/test-runs/281).
[Production readback](relocation-export-fix-retest-final-tcm-prod-runs.json), [local readback](relocation-export-fix-retest-final-tcm-local.json), [local статуси та зв'язки кейсів](relocation-export-fix-retest-final-tcm-local-case-readback.json).
Кожний контрольний прогін містить 9 фактичних PASS; разом 18. Збережено окрему історію першого виконання з його 4 конфігураційними помилками cleanup. Невиконаних AC і блокувань у погодженому обсязі немає.
