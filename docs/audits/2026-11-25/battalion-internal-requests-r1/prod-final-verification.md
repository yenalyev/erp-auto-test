# prod-final-verification

```json
{
  "endpoint": "http://tcm.local",
  "featureId": "REQ-BAT-INTERNAL-REQUESTS",
  "featureDbId": 201,
  "criteria": [
    {
      "id": 1028,
      "acId": "AC-01",
      "text": "Користувач із наданим правом створює запити свого складу батальйону. Дозволене окреме право або спільне з цукрарнею. Без права створення API відмовляє; право на іншу локацію не дає доступу до запиту.",
      "featureDbId": 201,
      "featureId": "REQ-BAT-INTERNAL-REQUESTS",
      "featureTitle": "Запити на внутрішнє переміщення батальйонів",
      "testIds": [
        "TC-BIR-API-001",
        "TC-BIR-UI-005"
      ]
    },
    {
      "id": 1029,
      "acId": "AC-02",
      "text": "Для вибраного запитувача постачальники й джерела залишків належать тому самому батальйону. Зміна запитувача оновлює вибір. Прямий payload між батальйонами відхиляється атомарно.",
      "featureDbId": 201,
      "featureId": "REQ-BAT-INTERNAL-REQUESTS",
      "featureTitle": "Запити на внутрішнє переміщення батальйонів",
      "testIds": [
        "TC-BIR-API-002"
      ]
    },
    {
      "id": 1030,
      "acId": "AC-03",
      "text": "Відбір ресурсів за категорією працює в реальній формі; ресурс іншої категорії не потрапляє у відфільтровані результати.",
      "featureDbId": 201,
      "featureId": "REQ-BAT-INTERNAL-REQUESTS",
      "featureTitle": "Запити на внутрішнє переміщення батальйонів",
      "testIds": [
        "TC-BIR-UI-001"
      ]
    },
    {
      "id": 1031,
      "acId": "AC-04",
      "text": "Форма показує власний залишок, вільний залишок постачальника та кількість замовлення. Значення відповідають API і не включають інший батальйон.",
      "featureDbId": 201,
      "featureId": "REQ-BAT-INTERNAL-REQUESTS",
      "featureTitle": "Запити на внутрішнє переміщення батальйонів",
      "testIds": [
        "TC-BIR-API-003"
      ]
    },
    {
      "id": 1032,
      "acId": "AC-05",
      "text": "Не можна створити запит із кількістю понад доступний залишок постачальника, з нулем або від'ємною кількістю. Повторне надсилання старого payload після зменшення залишку теж відхиляється без часткового збереження.",
      "featureDbId": 201,
      "featureId": "REQ-BAT-INTERNAL-REQUESTS",
      "featureTitle": "Запити на внутрішнє переміщення батальйонів",
      "testIds": [
        "TC-BIR-API-005",
        "TC-BIR-UI-002"
      ]
    },
    {
      "id": 1033,
      "acId": "AC-06",
      "text": "Початковий коментар і подальші коментарі зберігаються та повторно читаються сторонами запиту.",
      "featureDbId": 201,
      "featureId": "REQ-BAT-INTERNAL-REQUESTS",
      "featureTitle": "Запити на внутрішнє переміщення батальйонів",
      "testIds": [
        "TC-BIR-API-004"
      ]
    },
    {
      "id": 1034,
      "acId": "AC-07",
      "text": "Користувач із правом бачить створені вхідні/вихідні запити та може відправити переміщення за запитом або відхилити його з непорожньою причиною. Стани й причина зберігаються; прийняте отримання змінює лише залишки сторін на точну кількість.",
      "featureDbId": 201,
      "featureId": "REQ-BAT-INTERNAL-REQUESTS",
      "featureTitle": "Запити на внутрішнє переміщення батальйонів",
      "testIds": [
        "TC-BIR-API-006",
        "TC-BIR-API-007",
        "TC-BIR-UI-003",
        "TC-BIR-UI-004"
      ]
    },
    {
      "id": 1035,
      "acId": "AC-08",
      "text": "Одночасні сумісні запити мають різні ID і не змінюють фізичний залишок. Конкурентні відправлення зі спільного залишку не спричиняють подвійного списання, від'ємного залишку чи часткового збереження. Контрольні ресурси й інший батальйон не змінюються.",
      "featureDbId": 201,
      "featureId": "REQ-BAT-INTERNAL-REQUESTS",
      "featureTitle": "Запити на внутрішнє переміщення батальйонів",
      "testIds": [
        "TC-BIR-API-008",
        "TC-BIR-API-009"
      ]
    }
  ],
  "cases": [
    {
      "id": 2475,
      "testId": "TC-BIR-API-001",
      "acId": "AC-01",
      "executionStatus": "PASS",
      "automation": true,
      "apiAutomationIds": [
        "TC-BIR-API-001"
      ],
      "uiAutomationIds": []
    },
    {
      "id": 2476,
      "testId": "TC-BIR-API-002",
      "acId": "AC-02",
      "executionStatus": "PASS",
      "automation": true,
      "apiAutomationIds": [
        "TC-BIR-API-002"
      ],
      "uiAutomationIds": []
    },
    {
      "id": 2477,
      "testId": "TC-BIR-API-003",
      "acId": "AC-04",
      "executionStatus": "PASS",
      "automation": true,
      "apiAutomationIds": [
        "TC-BIR-API-003"
      ],
      "uiAutomationIds": []
    },
    {
      "id": 2478,
      "testId": "TC-BIR-API-004",
      "acId": "AC-06",
      "executionStatus": "PASS",
      "automation": true,
      "apiAutomationIds": [
        "TC-BIR-API-004"
      ],
      "uiAutomationIds": []
    },
    {
      "id": 2479,
      "testId": "TC-BIR-API-005",
      "acId": "AC-05",
      "executionStatus": "FAIL",
      "automation": true,
      "apiAutomationIds": [
        "TC-BIR-API-005"
      ],
      "uiAutomationIds": []
    },
    {
      "id": 2480,
      "testId": "TC-BIR-API-006",
      "acId": "AC-07",
      "executionStatus": "PASS",
      "automation": true,
      "apiAutomationIds": [
        "TC-BIR-API-006"
      ],
      "uiAutomationIds": []
    },
    {
      "id": 2481,
      "testId": "TC-BIR-API-007",
      "acId": "AC-07",
      "executionStatus": "PASS",
      "automation": true,
      "apiAutomationIds": [
        "TC-BIR-API-007"
      ],
      "uiAutomationIds": []
    },
    {
      "id": 2482,
      "testId": "TC-BIR-API-008",
      "acId": "AC-08",
      "executionStatus": "PASS",
      "automation": true,
      "apiAutomationIds": [
        "TC-BIR-API-008"
      ],
      "uiAutomationIds": []
    },
    {
      "id": 2483,
      "testId": "TC-BIR-API-009",
      "acId": "AC-08",
      "executionStatus": "PASS",
      "automation": true,
      "apiAutomationIds": [
        "TC-BIR-API-009"
      ],
      "uiAutomationIds": []
    },
    {
      "id": 2484,
      "testId": "TC-BIR-UI-001",
      "acId": "AC-03",
      "executionStatus": "PASS",
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-BIR-UI-001"
      ]
    },
    {
      "id": 2485,
      "testId": "TC-BIR-UI-002",
      "acId": "AC-05",
      "executionStatus": "FAIL",
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-BIR-UI-002"
      ]
    },
    {
      "id": 2486,
      "testId": "TC-BIR-UI-003",
      "acId": "AC-07",
      "executionStatus": "PASS",
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-BIR-UI-003"
      ]
    },
    {
      "id": 2487,
      "testId": "TC-BIR-UI-004",
      "acId": "AC-07",
      "executionStatus": "PASS",
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-BIR-UI-004"
      ]
    },
    {
      "id": 2488,
      "testId": "TC-BIR-UI-005",
      "acId": "AC-01",
      "executionStatus": "FAIL",
      "automation": true,
      "apiAutomationIds": [],
      "uiAutomationIds": [
        "TC-BIR-UI-005"
      ]
    }
  ],
  "runs": [
    {
      "id": 368,
      "remoteRunId": null,
      "counts": {
        "PASS": 8,
        "FAIL": 1
      },
      "items": [
        {
          "testId": "TC-BIR-API-001",
          "status": "PASS"
        },
        {
          "testId": "TC-BIR-API-002",
          "status": "PASS"
        },
        {
          "testId": "TC-BIR-API-003",
          "status": "PASS"
        },
        {
          "testId": "TC-BIR-API-004",
          "status": "PASS"
        },
        {
          "testId": "TC-BIR-API-005",
          "status": "FAIL"
        },
        {
          "testId": "TC-BIR-API-006",
          "status": "PASS"
        },
        {
          "testId": "TC-BIR-API-007",
          "status": "PASS"
        },
        {
          "testId": "TC-BIR-API-008",
          "status": "PASS"
        },
        {
          "testId": "TC-BIR-API-009",
          "status": "PASS"
        }
      ]
    },
    {
      "id": 369,
      "remoteRunId": null,
      "counts": {
        "FAIL": 4,
        "PASS": 1
      },
      "items": [
        {
          "testId": "TC-BIR-UI-001",
          "status": "FAIL"
        },
        {
          "testId": "TC-BIR-UI-002",
          "status": "FAIL"
        },
        {
          "testId": "TC-BIR-UI-003",
          "status": "PASS"
        },
        {
          "testId": "TC-BIR-UI-004",
          "status": "FAIL"
        },
        {
          "testId": "TC-BIR-UI-005",
          "status": "FAIL"
        }
      ]
    },
    {
      "id": 372,
      "remoteRunId": null,
      "counts": {
        "FAIL": 1,
        "PASS": 1
      },
      "items": [
        {
          "testId": "TC-BIR-UI-001",
          "status": "FAIL"
        },
        {
          "testId": "TC-BIR-UI-004",
          "status": "PASS"
        }
      ]
    },
    {
      "id": 373,
      "remoteRunId": null,
      "counts": {
        "PASS": 1
      },
      "items": [
        {
          "testId": "TC-BIR-UI-001",
          "status": "PASS"
        }
      ]
    },
    {
      "id": 371,
      "remoteRunId": null,
      "counts": {
        "PASS": 1,
        "FAIL": 3
      },
      "items": [
        {
          "testId": "TC-BAT-REL-001",
          "status": "PASS"
        },
        {
          "testId": "TC-BAT-REL-002",
          "status": "FAIL"
        },
        {
          "testId": "TC-BAT-REL-003",
          "status": "FAIL"
        },
        {
          "testId": "TC-BAT-REL-004",
          "status": "FAIL"
        }
      ]
    },
    {
      "id": 374,
      "remoteRunId": null,
      "counts": {
        "PASS": 3
      },
      "items": [
        {
          "testId": "TC-BAT-REL-002",
          "status": "PASS"
        },
        {
          "testId": "TC-BAT-REL-003",
          "status": "PASS"
        },
        {
          "testId": "TC-BAT-REL-004",
          "status": "PASS"
        }
      ]
    }
  ],
  "uniqueCounts": {
    "PASS": 11,
    "FAIL": 3
  },
  "verified": true
}
```
