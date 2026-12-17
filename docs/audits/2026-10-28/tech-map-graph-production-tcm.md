# Синхронізація production TCM графа техкарт

Endpoint: http://tcm.lab; project 1. MCP tcm-ai-prod перевірено за налаштуванням endpoint.

[Відкрити вимогу REQ-MFG-GRAPH і її кейси](http://tcm.lab/projects/1?feature=188).

Вимога REQ-MFG-GRAPH: DB id 188, батько REQ-MFG-001-03; AC-01 DB id 933, AC-02 DB id 934. Документація, тексти AC, зв’язки та поля восьми кейсів перевірені повторними GET. Усі кейси ACTIVE, automation=true; API/UI automation IDs відповідають @TestCaseId.

- [API-001](http://tcm.lab/test-cases/by-test-id/TC-TM-GRAPH-API-001), [API-002](http://tcm.lab/test-cases/by-test-id/TC-TM-GRAPH-API-002), [API-003](http://tcm.lab/test-cases/by-test-id/TC-TM-GRAPH-API-003), [API-004](http://tcm.lab/test-cases/by-test-id/TC-TM-GRAPH-API-004).
- [UI-001](http://tcm.lab/test-cases/by-test-id/TC-TM-GRAPH-UI-001), [UI-002](http://tcm.lab/test-cases/by-test-id/TC-TM-GRAPH-UI-002), [UI-003](http://tcm.lab/test-cases/by-test-id/TC-TM-GRAPH-UI-003), [UI-004](http://tcm.lab/test-cases/by-test-id/TC-TM-GRAPH-UI-004).

Перший прогін: [245](http://tcm.lab/test-runs/245), remoteRunId tech-map-graph-dev-20261028-01, ERP dev. 8 matched, 0 unmatched/outOfScope. Повторний GET підтвердив environment=dev та всі 8 фактичних статусів: 5 PASS, 3 FAIL. FAIL UI-001 цього виконання є помилкою regex автотесту; її причину збережено без підміни продуктового результату. Повтор цього сценарію публікується окремо.

Повтор: [247](http://tcm.lab/test-runs/247), remoteRunId tech-map-graph-dev-20261028-02, ERP dev. 1 matched, 0 unmatched/outOfScope. GET підтвердив TC-TM-GRAPH-UI-001=FAIL із причиною «Locator expected to be visible» для кнопки графа в рядку. Синхронізацію обох виконань завершено.
