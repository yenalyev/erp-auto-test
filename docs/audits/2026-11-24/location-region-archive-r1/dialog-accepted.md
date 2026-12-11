# Поточний діалог архівування погоджено

24.11.2026, Europe/Kyiv. Користувач явно вирішив залишити поточні тексти та дії діалогу як є. Розбіжність №2 з попереднього опису дефектів **знято; у Jira не переносити**.

Чинний контракт: «Архівувати локацію?», поточний опис, радіовибір «Залишити в регіонах» / «Виключити з усіх регіонів», одна кнопка «Архівувати» та «Скасувати». KEEP_ALL вибраний за замовчуванням. Зміна вибору без підтвердження не змінює даних.

- Оновлено [REQ і AC-04/05/10](../../../REQ-LOC-REGION-ARCHIVE.md) та стабільний TC-LRA-UI-005. Питання А–Д цим рішенням не закриваються.
- [UI-тест](../../../../src/test/java/com/erp/tests/ui/StorageRegionArchiveUiTest.java) зберіг TC ID і метод archiveDialogUsesAgreedQuestionAndActionLabels; перевіряє поточні тексти, default KEEP_ALL, перемикання обох радіоопцій і єдину кнопку, Cancel та незмінність active/memberships/control через GET.
- На ERP dev `https://dev.cukerochka.sbs` виконано окремий адресний ретест: **1 PASS / 0 FAIL / 0 SKIP**, configuration failures=0. [Докази та screenshots](dialog-accepted-evidence.md). Власні локації/регіони прибрано, GET readback та всі cleanup hooks PASS.
- Після зміни тесту запущено framework suite: **157 PASS / 0 FAIL / 0 SKIP**, RegressionSuiteCompletenessTest PASS. [TestNG XML](location-region-archive-dialog-framework-r1/testng-results.xml).
- Stage TCM: [вимога](http://localhost:18100/projects/1?feature=197), [TC-LRA-UI-005](http://localhost:18100/test-cases/by-test-id/TC-LRA-UI-005), [новий прогін 454 — PASS](http://localhost:18100/test-runs/454). [Readback контракту](dialog-accepted-stage-contract-readback.md), [readback прогону](location-region-archive-dialog-accepted-r1-stage-run-verified.md), [заключна перевірка](dialog-accepted-stage-final-verification.md).
- Історичний прогін 451 та його FAIL за старим контрактом не переписано. Зміна очікування ґрунтується на явному рішенні користувача.
- Production TCM `http://tcm.local` знову недоступний через DNS `getaddrinfo failed`; нові AC/TC/результат там не синхронізовані. [Збережений payload і причина](dialog-accepted-prod-sync-blocked.md).

Актуальні останні результати 16 кейсів фічі: **14 PASS / 2 FAIL / 0 SKIP**. Два FAIL (TC-LRA-API-009, TC-LRA-UI-007) доводять **один чинний дефект**: регіон не показується, коли локація є лише одержувачем без MEMBER/LOCATION. Цей дефект залишається для Jira.

Продуктові файли не змінювалися. Частина синхронізації з production TCM лишається заблокованою до відновлення DNS; stage й доступні перевірки завершені.
