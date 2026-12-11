# stage-final-verification

```json
{
  "endpoint": "http://localhost:18100",
  "featureId": "REQ-BAT-INTERNAL-REQUESTS",
  "featureDbId": 199,
  "criteria": [
    {
      "id": 1012,
      "acId": "AC-01",
      "text": "Користувач із наданим правом створює запити свого складу батальйону. Дозволене окреме право або спільне з цукрарнею. Без права створення API відмовляє; право на іншу локацію не дає доступу до запиту.",
      "featureDbId": 199,
      "featureId": "REQ-BAT-INTERNAL-REQUESTS",
      "featureTitle": "Запити на внутрішнє переміщення батальйонів",
      "testIds": [
        "TC-BIR-API-001",
        "TC-BIR-UI-005"
      ]
    },
    {
      "id": 1013,
      "acId": "AC-02",
      "text": "Для вибраного запитувача постачальники й джерела залишків належать тому самому батальйону. Зміна запитувача оновлює вибір. Прямий payload між батальйонами відхиляється атомарно.",
      "featureDbId": 199,
      "featureId": "REQ-BAT-INTERNAL-REQUESTS",
      "featureTitle": "Запити на внутрішнє переміщення батальйонів",
      "testIds": [
        "TC-BIR-API-002"
      ]
    },
    {
      "id": 1014,
      "acId": "AC-03",
      "text": "Відбір ресурсів за категорією працює в реальній формі; ресурс іншої категорії не потрапляє у відфільтровані результати.",
      "featureDbId": 199,
      "featureId": "REQ-BAT-INTERNAL-REQUESTS",
      "featureTitle": "Запити на внутрішнє переміщення батальйонів",
      "testIds": [
        "TC-BIR-UI-001"
      ]
    },
    {
      "id": 1015,
      "acId": "AC-04",
      "text": "Форма показує власний залишок, вільний залишок постачальника та кількість замовлення. Значення відповідають API і не включають інший батальйон.",
      "featureDbId": 199,
      "featureId": "REQ-BAT-INTERNAL-REQUESTS",
      "featureTitle": "Запити на внутрішнє переміщення батальйонів",
      "testIds": [
        "TC-BIR-API-003"
      ]
    },
    {
      "id": 1016,
      "acId": "AC-05",
      "text": "Не можна створити запит із кількістю понад доступний залишок постачальника, з нулем або від'ємною кількістю. Повторне надсилання старого payload після зменшення залишку теж відхиляється без часткового збереження.",
      "featureDbId": 199,
      "featureId": "REQ-BAT-INTERNAL-REQUESTS",
      "featureTitle": "Запити на внутрішнє переміщення батальйонів",
      "testIds": [
        "TC-BIR-API-005",
        "TC-BIR-UI-002"
      ]
    },
    {
      "id": 1017,
      "acId": "AC-06",
      "text": "Початковий коментар і подальші коментарі зберігаються та повторно читаються сторонами запиту.",
      "featureDbId": 199,
      "featureId": "REQ-BAT-INTERNAL-REQUESTS",
      "featureTitle": "Запити на внутрішнє переміщення батальйонів",
      "testIds": [
        "TC-BIR-API-004"
      ]
    },
    {
      "id": 1018,
      "acId": "AC-07",
      "text": "Користувач із правом бачить створені вхідні/вихідні запити та може відправити переміщення за запитом або відхилити його з непорожньою причиною. Стани й причина зберігаються; прийняте отримання змінює лише залишки сторін на точну кількість.",
      "featureDbId": 199,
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
      "id": 1019,
      "acId": "AC-08",
      "text": "Одночасні сумісні запити мають різні ID і не змінюють фізичний залишок. Конкурентні відправлення зі спільного залишку не спричиняють подвійного списання, від'ємного залишку чи часткового збереження. Контрольні ресурси й інший батальйон не змінюються.",
      "featureDbId": 199,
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
      "id": 2421,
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
      "id": 2422,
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
      "id": 2423,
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
      "id": 2424,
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
      "id": 2425,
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
      "id": 2426,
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
      "id": 2427,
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
      "id": 2428,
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
      "id": 2429,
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
      "id": 2430,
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
      "id": 2431,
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
      "id": 2432,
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
      "id": 2433,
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
      "id": 2434,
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
      "id": 460,
      "name": "AUTO battalion-internal-requests-dev-20261125-api-final",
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
      "id": 462,
      "name": "AUTO battalion-internal-requests-dev-20261125-ui-base",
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
      "id": 465,
      "name": "AUTO battalion-internal-requests-dev-20261125-ui-retest",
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
      "id": 466,
      "name": "AUTO battalion-internal-requests-dev-20261125-ui-create-final",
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
      "id": 464,
      "name": "AUTO battalion-internal-requests-regression-20261125-r2",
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
      "id": 467,
      "name": "AUTO battalion-internal-requests-regression-20261125-retest",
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
