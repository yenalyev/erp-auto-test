# План перевірки отримання комплектів — 2026-12-15

ERP dev: https://dev.cukerochka.sbs; backend /server. Production ERP не тестується.

Сценарії: 8 API + 5 UI у підтримуваному suite kit-receipt. Усі результати поки заплановані.

| AC | TC | Перевірка | Статус |
|---|---|---|---|
| 1 | API-001 | Звичайна одиниця й незмінність після kit receipt | Заплановано |
| 2 | API-001, API-007 | Kit, окремі складові, inventory та kitId, scoped RBAC | Заплановано |
| 3 | API-001, UI-001, UI-003 | Два незалежні блоки; реальний UI submit | Заплановано |
| 4 | UI-002 | Default save-template; після доступності — persistence наступного отримання | Заплановано |
| 5 | API-002 | v1 → UPDATE → v2 receipt; старий kit незмінний | Заплановано |
| 6 | API-003, UI-001 | Різний склад KEEP; choice відсутній; зміна лише моделі | Заплановано |
| 7 | API-004, UI-004 | Create/edit/archive без отримання | Заплановано |
| 8 | API-005/006/008, UI-005 | Serial/manual inventory/name/role; concurrent uniqueness | Заплановано |
| 9 | API-001 | Assignee й опис kit та кожної складової | Заплановано |

Префікс усіх TC: TC-KIT-RCV-. Методи та точні сценарії — scripts/sync_tcm_kit_receipt.py.

Конкурентність обов'язкова через генерацію номерів зі спільного стану: два прогріті клієнти, barrier, збережені інтервали, сумісні auto й конфліктні manual. Клієнтське перекриття не доводить перекриття транзакцій БД.

Докази джерела: source-revisions.json. Макет Claude недоступний через web; очікування взято з повного наданого опису в docs/REQ-EQU-KIT-RECEIPT.md. Checkout SUT залишено без змін; git show/grep forgejo/develop.
