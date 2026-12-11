# Докази ретесту CPMA-1243

Прогін `users-table-retest-20261201-04` на ERP dev. TestNG — 8 PASS, 0 FAIL, 0 SKIP. Усі конфігураційні методи пройшли.

## Результати TestNG та Allure

- `TC-UI-USR-001` → `usersListLanding` → PASS (7.1 с).
- `TC-UI-USR-002` → `searchFilterByUsername` → PASS (7.8 с).
- `TC-UI-USR-005` → `viewUserDetail` → PASS (8.0 с).
- `TC-UI-USR-006` → `editUserFirstName` → PASS (11.8 с).
- `TC-UI-USR-008` → `sidebarNavigationToUsers` → PASS (8.5 с).
- `TC-UI-USR-TABLE-001` → `longLoginAndNameWrap` → PASS (9.5 с).
  - [TC-UI-USR-TABLE-001 — wrap at 2048 px](screenshots/TC-UI-USR-TABLE-001-01.png)
  - [TC-UI-USR-TABLE-001 — wrap at 1280 px](screenshots/TC-UI-USR-TABLE-001-02.png)
  - [TC-UI-USR-TABLE-001 - final state](screenshots/TC-UI-USR-TABLE-001-03.png)
- `TC-UI-USR-TABLE-002` → `sortsFilteredUsersByAllFiveColumns` → PASS (31.2 с).
  - [TC-UI-USR-TABLE-002 — five desktop sort controls](screenshots/TC-UI-USR-TABLE-002-01.png)
  - [TC-UI-USR-TABLE-002 — Логін desc](screenshots/TC-UI-USR-TABLE-002-02.png)
  - [TC-UI-USR-TABLE-002 — Логін asc](screenshots/TC-UI-USR-TABLE-002-03.png)
  - [TC-UI-USR-TABLE-002 — Ім'я · звання desc](screenshots/TC-UI-USR-TABLE-002-04.png)
  - [TC-UI-USR-TABLE-002 — Ім'я · звання asc](screenshots/TC-UI-USR-TABLE-002-05.png)
  - [TC-UI-USR-TABLE-002 — Статус desc](screenshots/TC-UI-USR-TABLE-002-06.png)
  - [TC-UI-USR-TABLE-002 — Статус asc](screenshots/TC-UI-USR-TABLE-002-07.png)
  - [TC-UI-USR-TABLE-002 — Створено desc](screenshots/TC-UI-USR-TABLE-002-08.png)
  - [TC-UI-USR-TABLE-002 — Створено asc](screenshots/TC-UI-USR-TABLE-002-09.png)
  - [TC-UI-USR-TABLE-002 — Остання активність desc](screenshots/TC-UI-USR-TABLE-002-10.png)
  - [TC-UI-USR-TABLE-002 — Остання активність asc](screenshots/TC-UI-USR-TABLE-002-11.png)
  - [TC-UI-USR-TABLE-002 - final state](screenshots/TC-UI-USR-TABLE-002-12.png)
- `TC-UI-USR-TABLE-003` → `adaptsUsersTableAcrossViewports` → PASS (21.6 с).
  - [TC-UI-USR-TABLE-003 — full at 2048 px](screenshots/TC-UI-USR-TABLE-003-01.png)
  - [TC-UI-USR-TABLE-003 — compact at 1536 px](screenshots/TC-UI-USR-TABLE-003-02.png)
  - [TC-UI-USR-TABLE-003 — narrow at 1280 px](screenshots/TC-UI-USR-TABLE-003-03.png)
  - [TC-UI-USR-TABLE-003 — cards at 768 px](screenshots/TC-UI-USR-TABLE-003-04.png)
  - [TC-UI-USR-TABLE-003 — cards at 375 px](screenshots/TC-UI-USR-TABLE-003-05.png)
  - [TC-UI-USR-TABLE-003 - final state](screenshots/TC-UI-USR-TABLE-003-06.png)

## Виміри таблиці та карток

- 2048 CSS px — `ListLayout[width=1774.0, insideViewport=true, horizontalOverflow=0]`.
- 1536 CSS px — `ListLayout[width=1262.0, insideViewport=true, horizontalOverflow=0]`.
- 1280 CSS px — `ListLayout[width=1006.0, insideViewport=true, horizontalOverflow=0]`.
- 768 CSS px — `ListLayout[width=496.0, insideViewport=true, horizontalOverflow=0]`.
- 375 CSS px — `ListLayout[width=351.0, insideViewport=true, horizontalOverflow=1]`.

## Повторне читання звання

Профіль `fa8d2f8e-c0d7-4891-a89f-c695a4698adb`. POST створив профіль, GET повернув звання, PUT деактивації передав його знову. У фінальному GET звання збережене при `enabled=false`. Нижче лише релевантні поля.

- POST 200 · rank у запиті `Головний сержант підрозділу` · rank у відповіді `None` · enabled `None`.
- GET 200 · rank у запиті `None` · rank у відповіді `Головний сержант підрозділу` · enabled `True`.
- GET 200 · rank у запиті `None` · rank у відповіді `Головний сержант підрозділу` · enabled `True`.
- GET 200 · rank у запиті `None` · rank у відповіді `Головний сержант підрозділу` · enabled `True`.
- PUT 200 · rank у запиті `Головний сержант підрозділу` · rank у відповіді `Головний сержант підрозділу` · enabled `False`.
- GET 200 · rank у запиті `None` · rank у відповіді `Головний сержант підрозділу` · enabled `False`.

## Cleanup

- `TC-UI-USR-001` → cleanup PASS. PUT підтвердив деактивацію 0, наступний GET підтвердив 0.
- `TC-UI-USR-002` → cleanup PASS. PUT підтвердив деактивацію 1, наступний GET підтвердив 0. ID: f234ee66-dcf6-4858-9fb5-00688c563063.
- `TC-UI-USR-005` → cleanup PASS. PUT підтвердив деактивацію 1, наступний GET підтвердив 0. ID: b9c88fa0-625d-4188-b703-d998e22c8f8d.
- `TC-UI-USR-006` → cleanup PASS. PUT підтвердив деактивацію 1, наступний GET підтвердив 0. ID: 8977a27a-7a92-4743-a313-a5987619d193.
- `TC-UI-USR-008` → cleanup PASS. PUT підтвердив деактивацію 0, наступний GET підтвердив 0.
- `TC-UI-USR-TABLE-001` → cleanup PASS. PUT підтвердив деактивацію 1, наступний GET підтвердив 1. ID: fa8d2f8e-c0d7-4891-a89f-c695a4698adb.
- `TC-UI-USR-TABLE-002` → cleanup PASS. PUT підтвердив деактивацію 3, наступний GET підтвердив 3. ID: 445ed0d0-8a4b-483d-b4b7-417312bfe718, 5b14b848-d4f6-4592-a380-853b26924fdc, bc2125e3-ac54-4bc6-9b0f-1fe59bbb9344.
- `TC-UI-USR-TABLE-003` → cleanup PASS. PUT підтвердив деактивацію 2, наступний GET підтвердив 2. ID: 2c805f43-f07a-433a-ad9b-a9f3bae7c648, cd97a6b9-621b-4675-828a-739ba50716d9.
