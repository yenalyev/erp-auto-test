# Ретест після погодження оформлення ресурсів

25.11.2026, Europe/Kyiv. ERP dev: https://dev.cukerochka.sbs; API: https://dev.cukerochka.sbs/server. Погодження користувача: «так дозволяю. приглушена назва та “Неактивний”, без перекреслення — вважаємо правильним».

Чинний [контракт](../../../REQ-REGION-ARCHIVE-MARKING.md): архівний ресурс приглушений, без перекреслення, з «Неактивний»; локація — так само, з «Неактивна». Активні й розархівовані записи не приглушені, без статусних бейджів. Бейдж «Архів» відсутній.

## Заплановано AC → TC → метод

- AC-01 → TC-RAM-UI-001/002 → archivedLocationsAreMarked / archivedMembersAreMarked: локації, учасники, активні контролі, initial/filter/reset/reload.
- AC-02 → TC-RAM-UI-003 → archivedResourcesAreMarked: baseline двох активних ресурсів, архівація target, GET, точний бейдж «Неактивний», приглушення й відсутність перекреслення.
- AC-03 → TC-001/002/003 та TC-RAM-UI-004 → restorationKeepsMembershipAndActiveAppearance: активне оформлення, відновлення трьох типів, точний склад незмінний.
- AC-04 → TC-001/002/003: пошук/reset/reload зберігають погоджене оформлення.
- AC-05 → TC-RAM-UI-005 → archivedRowsRemainRemovable: UI вилучення трьох типів, GET та ізоляція control.

Підтримуваний suite region-archive-marking: 9 виконань 5 TC; framework suite з RegressionSuiteCompletenessTest після зміни тестів. Дані динамічні, ADMIN, тільки власні сутності; alwaysRun cleanup з GET. Масовий sweep та автоматична публікація вимкнені. Межі регресії та обґрунтування відсутності race-ризику з [попереднього плану](../region-archive-marking-r1/plan.md) збережені. Продуктовий код не змінюється.

Користувач явно дозволив публікацію в stage http://localhost:18100 та production http://tcm.local, project 1. Стабільні REQ/AC/TC ID зберігаються. Попередній прогін імпортується з фактичним FAIL за старим контрактом; новий ретест — окремим remoteRunId та фактичними статусами за новим контрактом. Після кожного запису перевіряється readback.
