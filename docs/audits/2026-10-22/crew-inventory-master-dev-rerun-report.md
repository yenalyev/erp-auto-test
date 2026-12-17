# Повторний dev-прогін інвентаризації після PR #4 — 22.10.2026

Локальний `master` оновлено до `d4a3a63`. Чистий master-прогін заблокував cleanup тестів: 1 BLOCKED, 18 SKIPPED; його окремо збережено в dev TCM, run 225, та prod TCM, run 164.

Повторний повний прогін ERP dev виконано на `master` + виправлення cleanup `f3a45b4` (https://github.com/yenalyev/erp-auto-test/pull/5): 2 FAIL, 17 PASS. Матриця 008–019: 12/12 PASS. Помилок setup/cleanup у повторному прогоні немає; framework 86/86 PASS.

TC-CREW-INV-ACCESS-001 та 002: API проведення повертає 200; UI з прямими призначеннями на CREW/FLY_POINT без звичайної робочої локації перенаправляє на `/analytics/production`. Відомий UI-дефект залишається FAIL.

Повні результати імпортовано й перечитано: dev TCM run 226, prod TCM run 165; environment `dev`, COMPLETED, 19/19 matched, unmatched/out-of-scope відсутні. Remote run ID: `crew-inventory-master-dev-20261022-1792658944435-cleanup-fix`.

## Результати сценаріїв

- **TC-CREW-INV-ACCESS-001 — FAIL**
- **TC-CREW-INV-ACCESS-002 — FAIL**
- **TC-CREW-INV-ACCESS-003 — PASS**
- **TC-CREW-INV-ACCESS-004 — PASS**
- **TC-CREW-INV-ACCESS-005 — PASS**
- **TC-CREW-INV-ACCESS-006 — PASS**
- **TC-CREW-INV-ACCESS-007 — PASS**
- **TC-CREW-INV-ACCESS-008 — PASS**
- **TC-CREW-INV-ACCESS-009 — PASS**
- **TC-CREW-INV-ACCESS-010 — PASS**
- **TC-CREW-INV-ACCESS-011 — PASS**
- **TC-CREW-INV-ACCESS-012 — PASS**
- **TC-CREW-INV-ACCESS-013 — PASS**
- **TC-CREW-INV-ACCESS-014 — PASS**
- **TC-CREW-INV-ACCESS-015 — PASS**
- **TC-CREW-INV-ACCESS-016 — PASS**
- **TC-CREW-INV-ACCESS-017 — PASS**
- **TC-CREW-INV-ACCESS-018 — PASS**
- **TC-CREW-INV-ACCESS-019 — PASS**

## Очищення й докази

Залишки початкового заблокованого запуску прибрано окремо після перевірки точних ID та імен: дві локації порожні, два власні ресурси деактивовані; початковий архівний стан відновлено.
Скріншоти та підтвердження API/UI збережено локально поруч зі звітом. Масове очищення вимкнене.

Виправлення тестового cleanup: [окремий PR](https://github.com/yenalyev/erp-auto-test/pull/5).
