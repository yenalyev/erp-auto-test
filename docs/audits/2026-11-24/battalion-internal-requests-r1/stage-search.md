# stage-search

```json
{
  "location-request": [
    {
      "id": 2421,
      "testId": "TC-BIR-API-001",
      "title": "scoped create/read, відмова без create та на чужому складі.",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "SKIPPED",
      "acId": "AC-01",
      "featureId": "REQ-BAT-INTERNAL-REQUESTS"
    },
    {
      "id": 2422,
      "testId": "TC-BIR-API-002",
      "title": "список, джерела, зворотний вибір батальйону, заборона міжбатальйонного batch.",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "SKIPPED",
      "acId": "AC-02",
      "featureId": "REQ-BAT-INTERNAL-REQUESTS"
    },
    {
      "id": 2423,
      "testId": "TC-BIR-API-003",
      "title": "власні 3, постачальник 10, сторонні 99; прямий inventory постачальника заборонений.",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "SKIPPED",
      "acId": "AC-04",
      "featureId": "REQ-BAT-INTERNAL-REQUESTS"
    },
    {
      "id": 2424,
      "testId": "TC-BIR-API-004",
      "title": "реальний batch, note як коментар, наступний коментар, обидва списки й ізоляція стороннього користувача.",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-06",
      "featureId": "REQ-BAT-INTERNAL-REQUESTS"
    },
    {
      "id": 2425,
      "testId": "TC-BIR-API-005",
      "title": "-1/0/11 та snapshot 7 після зменшення 10→2; жодного нового запиту.",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "SKIPPED",
      "acId": "AC-05",
      "featureId": "REQ-BAT-INTERNAL-REQUESTS"
    },
    {
      "id": 2426,
      "testId": "TC-BIR-API-006",
      "title": "порожня причина, чужий/неповноважний actor, валідне відхилення і GET.",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "SKIPPED",
      "acId": "AC-07",
      "featureId": "REQ-BAT-INTERNAL-REQUESTS"
    },
    {
      "id": 2427,
      "testId": "TC-BIR-API-007",
      "title": "відправлення з locationRequestId, підтвердження отримання, точні дельти та контроль.",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "SKIPPED",
      "acId": "AC-07",
      "featureId": "REQ-BAT-INTERNAL-REQUESTS"
    },
    {
      "id": 2428,
      "testId": "TC-BIR-API-008",
      "title": "barrier, перекриття, GET обох запитів, Δstock=0.",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "SKIPPED",
      "acId": "AC-08",
      "featureId": "REQ-BAT-INTERNAL-REQUESTS"
    },
    {
      "id": 2429,
      "testId": "TC-BIR-API-009",
      "title": "два запити по 7 зі спільних 10, barrier, рівно одне успішне відправлення і залишок 3.",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "SKIPPED",
      "acId": "AC-08",
      "featureId": "REQ-BAT-INTERNAL-REQUESTS"
    },
    {
      "id": 2430,
      "testId": "TC-BIR-UI-001",
      "title": "реальна форма, категорія, вибір ресурсу, залишки, постачальник, коментар, submit і повторний GET.",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "FAIL",
      "acId": "AC-01",
      "featureId": "REQ-BAT-INTERNAL-REQUESTS"
    },
    {
      "id": 2431,
      "testId": "TC-BIR-UI-002",
      "title": "UI submit 11 із 10 не створює запиту.",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "FAIL",
      "acId": "AC-05",
      "featureId": "REQ-BAT-INTERNAL-REQUESTS"
    },
    {
      "id": 2432,
      "testId": "TC-BIR-UI-003",
      "title": "список, деталі, порожня причина блокує submit, відхилення з причиною й GET.",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "PASS",
      "acId": "AC-07",
      "featureId": "REQ-BAT-INTERNAL-REQUESTS"
    },
    {
      "id": 2433,
      "testId": "TC-BIR-UI-004",
      "title": "реальний перехід «Відправити», прив'язка ID та збережені рядки у формі переміщення.",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "SKIPPED",
      "acId": "AC-07",
      "featureId": "REQ-BAT-INTERNAL-REQUESTS"
    },
    {
      "id": 2434,
      "testId": "TC-BIR-UI-005",
      "title": "право location-request.read/create на власний склад без relocation.read повинно дозволяти побачити свої запити; окрема перевірка доступу до об'єднаного маршруту.",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "NOT_RUN",
      "acId": "AC-01",
      "featureId": "REQ-BAT-INTERNAL-REQUESTS"
    }
  ],
  "внутрішні запити": []
}
```
