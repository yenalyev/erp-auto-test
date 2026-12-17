# TCM evidence

```json
{
  "case": {
    "id": 1943,
    "testId": "TC-EQU-RESP-UI-006",
    "title": "Запит особи доставляється лише керівнику вибраної локації та з’являється у Потребує уваги",
    "description": "Виключено з обсягу рішенням користувача 17.12.2026: запит на нову особу вирішили не робити. Історичні кроки, очікування та результати збережені; попередній FAIL не є актуальним дефектом.",
    "priority": "HIGH",
    "severity": "MAJOR",
    "status": "DEPRECATED",
    "testType": "UI",
    "preconditions": "Ізольовані динамічні локації, служба, особи й майно; відомий контракт cleanup.",
    "testData": null,
    "expectedResult": "Керівник Y отримує запит, X не отримує; служба бачить точний текст очікування. Запит не прив’язаний до майна.",
    "tags": null,
    "author": "ai-mcp",
    "jiraIssueKey": null,
    "dependencies": "Заблоковано відсутнім entrypoint запиту особи; спочатку UI-005. Потрібні API контракт і cleanup запитів.",
    "automation": false,
    "apiAutomationIds": [],
    "uiAutomationIds": [],
    "parameterized": false,
    "executionStatus": "NOT_RUN",
    "executionStatusSource": "AUTO",
    "executionStatusAt": null,
    "executionStatusComment": null,
    "acceptanceCriterionId": 833,
    "acId": "AC-08",
    "featureDbId": 166,
    "featureId": "REQ-EQU-RESP",
    "featureTitle": "Відповідальний та тимчасове використання майна",
    "steps": [
      {
        "stepOrder": 1,
        "actionText": "Відкрити + Запит на нову особу; вибрати власну динамічну локацію Y, унікальне ПІБ і коментар; надіслати; перевірити дзвіночки керівника Y та контрольного X, блок Потребує уваги служби.",
        "expectedText": "Керівник Y отримує запит, X не отримує; служба бачить точний текст очікування. Запит не прив’язаний до майна."
      }
    ],
    "createdAt": "2026-12-17T11:37:31.765921",
    "updatedAt": "2026-12-17T12:36:25.040285"
  },
  "history": {
    "testId": "TC-EQU-RESP-UI-006",
    "currentExecutionStatus": "NOT_RUN",
    "executionStatusComment": null,
    "runResults": [],
    "manualResults": []
  },
  "historyUnchanged": true
}
```
