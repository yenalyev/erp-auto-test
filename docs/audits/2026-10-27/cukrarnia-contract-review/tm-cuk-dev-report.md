# Техкарти — редагування під Цукрарнею: dev

Дата: 27.10.2026.

13 виконань, 11 кейсів: {'PASS': 13}.
Помилок setup/cleanup: 0. Framework: {'total': 112, 'passed': 112, 'failed': 0, 'skipped': 0}.

## Функціональний результат

Результати нижче отримані з TestNG XML. Імпорт у TCM зберігається окремим підтвердженням у `tm-cuk-tcm-runs.json`.

**Усі 13 виконань PASS, зокрема всі 5 UI-сценаріїв.** Попередні два FAIL були дефектом тестового контракту: GET-схема помилково застосовувалася до структурного PUT. PUT перевіряється як відповідь з посиланнями на ресурси за id; GET зберігає сувору перевірку назв і метаданих. Payload API-тестів відповідає фронтенду й не містить технічних id груп та варіантів.

### TC-TM-CUK-API-001 [] — PASS

Метод `parentContextLoadsDescendantMap`, 1798 мс, 2026-10-27T10:45:33.

### TC-TM-CUK-API-002 [] — PASS

Метод `renamePreservesVersionAndLocation`, 1722 мс, 2026-10-27T10:46:01.

### TC-TM-CUK-API-003 ['false'] — PASS

Метод `structuralEditPreservesAllBindings`, 2668 мс, 2026-10-27T10:46:13.

### TC-TM-CUK-API-003 ['true'] — PASS

Метод `structuralEditPreservesAllBindings`, 4112 мс, 2026-10-27T10:46:28.

### TC-TM-CUK-API-004 ['overlap'] — PASS

Метод `validationDoesNotCreateVersion`, 2018 мс, 2026-10-27T10:47:01.

### TC-TM-CUK-API-004 ['zero'] — PASS

Метод `validationDoesNotCreateVersion`, 2096 мс, 2026-10-27T10:46:49.

### TC-TM-CUK-API-005 [] — PASS

Метод `readOnlyActorCannotUpdate`, 4717 мс, 2026-10-27T10:45:46.

### TC-TM-CUK-API-006 [] — PASS

Метод `closedLocationModeRejectsStaleFormSave`, 18242 мс, 2026-10-27T10:45:04.

### TC-TM-CUK-UI-001 [] — PASS

Метод `renameWithoutLeavingCukrarnia`, 11571 мс, 2026-10-27T10:53:46.

### TC-TM-CUK-UI-002 [] — PASS

Метод `structuralEditWithoutLeavingCukrarnia`, 5581 мс, 2026-10-27T10:54:12.

### TC-TM-CUK-UI-003 [] — PASS

Метод `cancelHasNoSideEffects`, 14202 мс, 2026-10-27T10:52:32.

### TC-TM-CUK-UI-004 [] — PASS

Метод `invalidAmountKeepsFormAndOriginal`, 5878 мс, 2026-10-27T10:52:59.

### TC-TM-CUK-UI-005 [] — PASS

Метод `ownLocationEditingStillWorks`, 11260 мс, 2026-10-27T10:53:19.

## Докази та відтворення

- TestNG: `target/tm-cuk-contract-review-dev/surefire-reports/testng-results.xml`.
- TestNG: `target/tm-cuk-contract-review-ui/surefire-reports/testng-results.xml`.
- Документація й команда запуску: `docs/REQ-MFG-CUK-EDIT.md`.
- [JSON результатів](tm-cuk-dev-results.json).

Історичні прогони зберігаються окремо. Два FAIL на структурному PUT у попередньому звіті були помилковим застосуванням GET-схеми; це виправлено в тестовому фреймворку без змін SUT.

Фінальна матриця використовує останнє виконання кожного кейса з перелічених джерел. UI повторено після очікування запитів точної локації й productTerm, завершення попередніх завантажень і застосування налаштованого ui.timeout замість стандартних 5 секунд. Структурні сценарії повторено після нормалізації порівняння технічних id груп і варіантів нової версії; resourceId, норми й isDefault порівнюються. Локальна діагностична перевірка підтвердила, що змінений resourceId відхиляється.

![TC-TM-CUK-UI-005](tm-cuk-evidence/TC-TM-CUK-UI-005.png)

![TC-TM-CUK-UI-001](tm-cuk-evidence/TC-TM-CUK-UI-001.png)

![TC-TM-CUK-UI-002](tm-cuk-evidence/TC-TM-CUK-UI-002.png)

![TC-TM-CUK-UI-003](tm-cuk-evidence/TC-TM-CUK-UI-003.png)

![TC-TM-CUK-UI-004](tm-cuk-evidence/TC-TM-CUK-UI-004.png)

## Публікація результатів

Усі 11 кейсів PASS, обидва прогони COMPLETED; статус API-003 перевірено повторним читанням.

- [Prod TCM №174](http://tcm.lab/test-runs/174).
- [Stage TCM №235](http://localhost:18100/test-runs/235).
- [Підтвердження readback](tm-cuk-tcm-runs.json).
