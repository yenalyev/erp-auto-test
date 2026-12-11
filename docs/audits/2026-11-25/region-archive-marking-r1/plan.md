# Регіони: архівні локації й ресурси — план ретесту

25.11.2026, Europe/Kyiv. ERP dev: https://dev.cukerochka.sbs; API: https://dev.cukerochka.sbs/server. Production ERP не використовується.

Джерело очікувань: поточний запит користувача, [REQ](../../../REQ-REGION-ARCHIVE-MARKING.md), погоджене 24.11 правило локацій. Для ресурсів очікуються перекреслення й «Архів»; для локацій — приглушена назва без перекреслення й «Неактивна».

## Заплановане покриття AC

- AC-01 → TC-RAM-UI-001/002 → `StorageRegionArchiveMarkingUiTest#archivedLocationsAreMarked` / `archivedMembersAreMarked`: вкладки локацій/учасників, active/archived, пошук/reset/reload. Заплановано.
- AC-02 → TC-RAM-UI-003 → `archivedResourcesAreMarked`: дві активні сутності, архівація target, GET active=false, перекреслення та «Архів». Заплановано.
- AC-03 → TC-001/002/003 та TC-RAM-UI-004 → `restorationKeepsMembershipAndActiveAppearance`: активний контроль; відновлення трьох типів, точний склад без змін. Заплановано.
- AC-04 → TC-001/002/003: реальні UI фільтр/reset/reload, правильне оформлення в усіх фазах. Заплановано.
- AC-05 → TC-RAM-UI-005 → `archivedRowsRemainRemovable`: три типи; UI вилучення тільки target, GET control без змін. Заплановано.

Підтримуваний suite `region-archive-marking`, 9 виконань 5 TC; після змін тестового коду — `framework`, включно з RegressionSuiteCompletenessTest. Клас також зареєстрований у regression/ui/storage-regions. Нові дублікати кейсів не створюються.

## Дані, ізоляція, cleanup

ADMIN створює динамічні root/recipient локації, регіони та ресурси через існуючі fixtures. Фіксовані локації й OWNER_1 не використовуються. API arrange/mutate/GET; UI вкладки, оформлення, фільтри й вилучення. AlwaysRun cleanup видаляє тільки власні регіони та архівує власні ресурси/локації; GET=404 / active=false. Масовий sweep і автоматична публікація вимкнені.

Окремий race-сценарій не потрібен: фіча відображає стан, не змінює спільні залишки, резервування чи унікальну нумерацію. Політика доступу не змінюється; нові рольові сценарії, діалоги додавання, історія, мобільний viewport і пагінація понад 25 записів поза погодженим scope. Повна ERP-регресія не потрібна.

## TCM

Stage: http://localhost:18100, project 1; production: http://tcm.local, project 1. MCP налаштовано на застарілі localhost:8100 / tcm.lab, тому використовуються явні AI API endpoint. Конкретний payload — [tcm-pending-contract.md](tcm-pending-contract.md): 1 існуюча вимога, 5 AC, 5 існуючих автоматизованих кейсів; без видалень.

Запис TCM відхилений автоматичною перевіркою дозволів, яка вимагає підтвердження цього payload та адрес. Публікація не обходиться. Доступні read-only перевірки, результати й payload будуть збережені окремо для завершення синхронізації.
