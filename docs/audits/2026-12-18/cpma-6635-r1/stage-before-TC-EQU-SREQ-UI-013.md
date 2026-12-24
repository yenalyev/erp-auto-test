# CPMA-6635 evidence

```json
{
  "id": 1873,
  "testId": "TC-EQU-SREQ-UI-013",
  "title": "Агрегований блок нових запитів відкриває список служби",
  "description": "src/test/java/com/erp/tests/ui/EquipmentServiceRequestUiTest.java#dashboardAggregateNewRequestBlockOpensExactRequestList\n\n## CPMA-6635 — перевірка 18.12.2026\nВиконуваний тест: src/test/java/com/erp/tests/ui/EquipmentServiceRequestUiTest.java#dashboardAggregateNewRequestBlockOpensExactRequestList. Тест уже включений до equipment-service-requests і regression. Стан поточного виконання та докази публікуються окремим прогоном; історичний PASS не доводить виконання 18.12.2026.",
  "priority": "HIGH",
  "severity": "MAJOR",
  "status": "ACTIVE",
  "testType": "UI",
  "preconditions": "ERP dev; ADMIN створює власні parent/target/control, дві служби та майно; scoped актори на власних локаціях. Cleanup з повторними GET.",
  "testData": null,
  "expectedResult": "Єдиний блок Нові запити на майно: 2 і посилання Розглянути до /equipment/service/requests. Перехід відкриває правильний список служби з обома requests; count і snapshots незмінні. Відсутність індивідуальних карток не є дефектом.",
  "tags": "equipment,service-request,automated",
  "author": "ai-mcp",
  "jiraIssueKey": null,
  "dependencies": null,
  "automation": true,
  "apiAutomationIds": [],
  "uiAutomationIds": [
    "TC-EQU-SREQ-UI-013"
  ],
  "parameterized": false,
  "executionStatus": "PASS",
  "executionStatusSource": "AUTO",
  "executionStatusAt": "2026-12-17T10:12:58",
  "executionStatusComment": null,
  "acceptanceCriterionId": 801,
  "acId": "AC-12",
  "featureDbId": 160,
  "featureId": "REQ-EQU-SREQ",
  "featureTitle": "Запит до служби на закріплення майна",
  "steps": [
    {
      "stepOrder": 1,
      "actionText": "Уточнення користувача 17.12.2026: створити два власні NEW, зберегти GET snapshots. Dashboard: кнопка Запити має count=2 і відкриває точні ID. У Потребує уваги є агрегований блок Нові запити на майно: 2. Реально натиснути посилання Розглянути: відкривається список з обома ID. Screenshot після завантаження блоку та після переходу; повторні GET requests/equipment незмінні. Окремі картки не вимагаються.",
      "expectedText": "Єдиний блок Нові запити на майно: 2 і посилання Розглянути до /equipment/service/requests. Перехід відкриває правильний список служби з обома requests; count і snapshots незмінні. Відсутність індивідуальних карток не є дефектом."
    },
    {
      "stepOrder": 2,
      "actionText": "Повторно прочитати змінені й контрольні сутності; перевірити cleanup.",
      "expectedText": "Лише очікувані зміни; власні артефакти прибрано; чужі дані незмінні."
    }
  ],
  "createdAt": "2026-12-16T13:51:56.714038",
  "updatedAt": "2026-12-18T09:00:55.348142"
}
```
