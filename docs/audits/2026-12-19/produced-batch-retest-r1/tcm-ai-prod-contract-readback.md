# Verified AC-02 and TC-RVW-BOM-002

```json
{
  "base": "http://tcm.local",
  "featureId": 111,
  "acceptanceCriterion": {
    "id": 483,
    "acId": "AC-02",
    "text": "Для продукту власного виробництва партія вказується під час переміщення обов'язково; витрата кожного компонента визначається за фактичними виробничими даними цієї партії та масштабується до переданої кількості. Контрольний приклад: B×2 → A×1; виготовлено 10 A; видача 4 A з тієї самої batchUuid (isProduced=true) дає B=8 та isProduct=true у журналі.",
    "featureDbId": 111,
    "featureId": "REQ-RVW-BOM",
    "featureTitle": "Розрахунок компонентів продукту",
    "testIds": [
      "TC-RVW-BOM-002",
      "TC-RVW-BOM-010"
    ]
  },
  "case": {
    "id": 623,
    "testId": "TC-RVW-BOM-002",
    "title": "Переміщення продукту власного виробництва",
    "description": "ResourceViewerBomApiTest#testSelfProducedProductWithTrackedComponent. Повторна перевірка 19.12.2026: перший GET Viewer після produce→send перед додатковими GET production/recipe; порівняння exact relocationId; підтвердження persisted input=20, batch UUID/isProduced, root=4 та незмінних залишків; alwaysRun cleanup із GET active=false.",
    "priority": "HIGH",
    "severity": "MAJOR",
    "status": "ACTIVE",
    "testType": "FUNCTIONAL",
    "preconditions": "Технологічна карта Продукту А передбачає 2 одиниці Компонента Б на 1 одиницю продукту. Вироблено 10 одиниць Продукту А з фактичним використанням 20 одиниць Компонента Б. Для продукту створено унікальну партію та збережено виробничі факти. У Resource Viewer відстежується Компонент Б.",
    "testData": "Продукт А: вироблено 10 од.; Компонент Б: фактично використано 20 од.; переміщення Продукту А: 4 од.; очікувана кількість Компонента Б: 8 од.",
    "expectedResult": "Вироблено 10 A із 20 B за картою B×2→A×1. Видача 4 A з тієї самої виробленої batchUuid: звичайний фільтр B+отримувач та exact relocationId повертають точне переміщення, B=8 і isProduct=true. Пошук A дає 4; сторонній target порожній/0; після читань залишки A=6, B=180, сторонній=0. Cleanup підтверджено GET.",
    "tags": "api,rvw,gap-import",
    "author": "ai-mcp",
    "jiraIssueKey": null,
    "dependencies": null,
    "automation": true,
    "apiAutomationIds": [
      "TC-RVW-BOM-002"
    ],
    "uiAutomationIds": [],
    "parameterized": false,
    "executionStatus": "PASS",
    "executionStatusSource": "AUTO",
    "executionStatusAt": "2026-12-19T12:09:46",
    "executionStatusComment": null,
    "acceptanceCriterionId": 483,
    "acId": "AC-02",
    "featureDbId": 111,
    "featureId": "REQ-RVW-BOM",
    "featureTitle": "Розрахунок компонентів продукту",
    "steps": [
      {
        "stepOrder": 1,
        "actionText": "Створити переміщення 4 одиниць Продукту А до підрозділу та обов'язково вибрати унікальну партію власного виробництва.",
        "expectedText": "Переміщення створено для вказаної виробничої партії."
      },
      {
        "stepOrder": 2,
        "actionText": "Виконати переміщення та відкрити журнал Resource Viewer з фільтром за Компонентом Б.",
        "expectedText": "Виконане переміщення доступне у результатах."
      },
      {
        "stepOrder": 3,
        "actionText": "Перевірити склад продукту та підсумкову кількість Компонента Б.",
        "expectedText": "Склад визначено за виробничими фактами партії; для 4 одиниць Продукту А враховано 8 одиниць Компонента Б."
      }
    ],
    "createdAt": "2026-07-22T11:41:29.306897",
    "updatedAt": "2026-12-19T10:13:43.394646"
  }
}
```
