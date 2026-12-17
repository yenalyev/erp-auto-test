# Списання ресурсів МШП — редагування — dev, 26.10.2026

Фікс BUG-MSHP-EDIT-FIFO підтверджено на dev. Після очищення поля й введення 4, 6 або 10 форма показує доступно 10, рядок без червоної помилки, «Підтвердити» активна. Кожне значення збережено справжнім PUT (HTTP 200); GET повертає нову кількість, залишки відповідно 6, 4 і 0. Скріншоти всіх трьох значень переглянуто.

Виконання: 7 PASS / 0 FAIL / 0 BLOCKED / 0 SKIP.
Агреговано за ID кейсів: 3 PASS / 0 FAIL / 0 BLOCKED. Configuration/cleanup failures: 0. Результати цього прогону до TCM не імпортовано.

Команда: `powershell -ExecutionPolicy Bypass -File scripts/run_low_value_write_off_dev.ps1 -Suite low-value-write-off-edit -RunId low-value-write-off-edit-fix-check-20261026-network`.
Каталог виконання: `target/low-value-write-off-edit-fix-check-20261026-network`. Час Europe/Kyiv (UTC+02:00).

Перший запуск `low-value-write-off-edit-fix-check-20261026` заблокований DNS у sandbox до створення даних. Успішний повтор виконано поза sandbox; авторизація пройшла на третій автоматичній спробі після двох таймаутів очікування форми входу.

Cleanup пройшов: власні списання й отримання видалені, нульові рядки прибрані, локації/ресурси архівовані.

Регресія ручного дефекту [BUG-MSHP-EDIT-FIFO](../../../BUG-MSHP-EDIT-FIFO.md): початкові 10, списано 6, залишок 4; UI дозволяє 4/6/10. API та попартійний UI — незалежні позитивні контролі. Усі зміни виконано на власних даних; вихідні тексти тестів і продукту не змінювалися.

## Фактичні результати

- TC-MSHP-API-010: **PASS**, виконань 3.
- TC-MSHP-UI-011: **PASS**, виконань 3.
- TC-MSHP-UI-012: **PASS**, виконань 1.

## Артефакти

- [Вимоги та кейси](../../../REQ-MSHP-resource-write-off.md).
- [Усі виконання та TCM payload](low-value-write-off-edit-dev-results.json).
- [TestNG](low-value-write-off-edit-evidence/testng-results.xml).
- Скріншоти — `low-value-write-off-edit-evidence/`; HTTP attachments — Allure каталогу виконання.
- [TCM prod](http://tcm.lab/projects/1?feature=180), [TCM stage](http://localhost:18100/projects/1?feature=175).
