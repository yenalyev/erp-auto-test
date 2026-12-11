# Погодження placeholder причини списання — 29.10.2026

Користувач явно прийняв чинний текст «Вкажіть причину» як вимогу замість «Причина списання».

- REQ-EQU-COMMENT / AC-01 та TC-EQC-UI-001: погоджений placeholder — «Вкажіть причину».
- Обов'язковість змістовної причини, блокування omitted/null/empty/whitespace та відсутність мутацій при скасуванні залишаються вимогами.
- Assert у EquipmentCommentUiTest#writeOffRequiresReasonAndCanBeCancelled оновлено за явною домовленістю, а не для обходу дефекту.
- EQC-01 більше не є дефектом і вилучається із Jira-чернетки. Актуальний заголовок задачі: «Обладнання — виправити збереження та відображення коментарів операцій».
- EQC-02 (історія надходження/закріплення/повернення), EQC-03 (зняття зі списання) та EQC-04 (приймання) залишаються чинними.
- Історичні прогони й докази 28.10.2026 не переписуються. Новий ERP-прогін цим уточненням не запитано; новий PASS не публікується.

Поточна вимога: [REQ-EQU-COMMENT](../../REQ-EQU-COMMENT.md).

## Виконано

- Вимогу, AC-01 і TC-EQC-UI-001 оновлено та повторно прочитано в [production TCM](http://tcm.lab/projects/1?feature=190) і [local TCM](http://localhost:18100/projects/1?feature=185). [Production readback](equipment-comments-placeholder-prod-readback.json), [local readback](equipment-comments-placeholder-local-readback.json).
- Останній executionStatus=FAIL від 28.10.2026 збережено як історію попереднього контракту. Новий ERP-результат не створювався.
- Канонічний payload синхронізації перенесено на 29.10.2026; запуск scripts/sync_tcm_equipment_comments.py більше не відновлює скасовану вимогу. Початковий payload 28.10.2026 збережено.
- UI-клас скомпільовано з новим assert. Framework: 142 PASS / 0 FAIL / 0 SKIP; RegressionSuiteCompletenessTest PASS. [TestNG](equipment-comments-placeholder-framework-testng.xml).
- Python-скрипт синхронізації пройшов py_compile; git diff --check без помилок. SUT не змінювався, ERP-дані не створювалися.
