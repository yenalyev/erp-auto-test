# production-discovery

```json
{
  "endpoint": "http://tcm.local",
  "data": {
    "5879": [],
    "батальйону": [
      {
        "id": 2218,
        "testId": "TC-BAT-REL-001",
        "title": "Комірник LOCATION лише на батальйоні не бачить переміщення дочірнього складу",
        "status": "ACTIVE",
        "priority": "HIGH",
        "severity": "MAJOR",
        "testType": "UI",
        "executionStatus": "PASS",
        "acId": "AC-17",
        "featureId": "REQ-WMS-006"
      },
      {
        "id": 2219,
        "testId": "TC-BAT-REL-002",
        "title": "Комірник SUBTREE LOCATION відкриває журнал батальйону з екіпажем і точкою",
        "status": "ACTIVE",
        "priority": "HIGH",
        "severity": "MAJOR",
        "testType": "UI",
        "executionStatus": "PASS",
        "acId": "AC-17",
        "featureId": "REQ-WMS-006"
      },
      {
        "id": 2220,
        "testId": "TC-BAT-REL-003",
        "title": "Комірник SUBTREE усіх типів відкриває журнал батальйону",
        "status": "ACTIVE",
        "priority": "HIGH",
        "severity": "MAJOR",
        "testType": "UI",
        "executionStatus": "PASS",
        "acId": "AC-17",
        "featureId": "REQ-WMS-006"
      },
      {
        "id": 2476,
        "testId": "TC-BIR-API-002",
        "title": "список, джерела, зворотний вибір батальйону, заборона міжбатальйонного batch.",
        "status": "ACTIVE",
        "priority": "HIGH",
        "severity": "MAJOR",
        "testType": "FUNCTIONAL",
        "executionStatus": "PASS",
        "acId": "AC-02",
        "featureId": "REQ-BAT-INTERNAL-REQUESTS"
      },
      {
        "id": 2580,
        "testId": "TC-FMAP-UI-029",
        "title": "Відкриття та структура попапа «Підрозділи, що використовували»",
        "status": "ACTIVE",
        "priority": "HIGH",
        "severity": "MAJOR",
        "testType": "UI",
        "executionStatus": "PASS",
        "acId": "AC-03",
        "featureId": "REQ-FAITA-MAP"
      },
      {
        "id": 1546,
        "testId": "TC-FPA-012",
        "title": "Права й ізоляція іншого батальйону",
        "status": "ACTIVE",
        "priority": "CRITICAL",
        "severity": "CRITICAL",
        "testType": "UI",
        "executionStatus": "NOT_RUN",
        "acId": "AC-01",
        "featureId": "REQ-CREW-004"
      },
      {
        "id": 2073,
        "testId": "TC-FPV-008",
        "title": "Завершені передачі для батальйону",
        "status": "ACTIVE",
        "priority": "HIGH",
        "severity": "MAJOR",
        "testType": "UI",
        "executionStatus": "PASS",
        "acId": "AC-02",
        "featureId": "REQ-FPV"
      },
      {
        "id": 2556,
        "testId": "TC-ORD-FLT-API-001",
        "title": "Фільтри не розкривають чужий батальйон",
        "status": "ACTIVE",
        "priority": "HIGH",
        "severity": "MAJOR",
        "testType": "FUNCTIONAL",
        "executionStatus": "PASS",
        "acId": "AC-04",
        "featureId": "REQ-ORD-FILTERS"
      },
      {
        "id": 2554,
        "testId": "TC-ORD-FLT-UI-002",
        "title": "Вибір батальйону одразу включає дочірні локації",
        "status": "ACTIVE",
        "priority": "HIGH",
        "severity": "MAJOR",
        "testType": "UI",
        "executionStatus": "PASS",
        "acId": "AC-03",
        "featureId": "REQ-ORD-FILTERS"
      },
      {
        "id": 2555,
        "testId": "TC-ORD-FLT-UI-003",
        "title": "Отримувачі і текст назви ресурсу працюють разом",
        "status": "ACTIVE",
        "priority": "HIGH",
        "severity": "MAJOR",
        "testType": "UI",
        "executionStatus": "PASS",
        "acId": "AC-03",
        "featureId": "REQ-ORD-FILTERS"
      },
      {
        "id": 2557,
        "testId": "TC-ORD-FLT-UI-004",
        "title": "Фільтр позначено погодженою назвою Отримувачі",
        "status": "ACTIVE",
        "priority": "HIGH",
        "severity": "MAJOR",
        "testType": "UI",
        "executionStatus": "PASS",
        "acId": "AC-03",
        "featureId": "REQ-ORD-FILTERS"
      },
      {
        "id": 1259,
        "testId": "TC-REL-EDIT-SCOPE-005",
        "title": "Спільна CREWS-область не дозволяє редагувати передачу чужих точок за ID",
        "status": "ACTIVE",
        "priority": "HIGH",
        "severity": "CRITICAL",
        "testType": "SECURITY",
        "executionStatus": "NOT_RUN",
        "acId": "AC-09",
        "featureId": "REQ-EDIT_REL-007"
      },
      {
        "id": 1248,
        "testId": "TC-UI-REL-EDIT-008",
        "title": "Склади А і Б бачать лише власні видачі на локацію у «В дорозі»",
        "status": "ACTIVE",
        "priority": "HIGH",
        "severity": "MAJOR",
        "testType": "UI",
        "executionStatus": "NOT_RUN",
        "acId": "AC-12",
        "featureId": "REQ-WMS-006"
      },
      {
        "id": 1249,
        "testId": "TC-UI-REL-EDIT-009",
        "title": "Склади А і Б бачать лише власні передачі між точками вильоту у «В дорозі»",
        "status": "ACTIVE",
        "priority": "HIGH",
        "severity": "MAJOR",
        "testType": "UI",
        "executionStatus": "NOT_RUN",
        "acId": "AC-12",
        "featureId": "REQ-WMS-006"
      },
      {
        "id": 1250,
        "testId": "TC-UI-REL-EDIT-010",
        "title": "Склади А і Б бачать лише власні видачі на екіпаж у «В дорозі»",
        "status": "ACTIVE",
        "priority": "HIGH",
        "severity": "MAJOR",
        "testType": "UI",
        "executionStatus": "NOT_RUN",
        "acId": "AC-12",
        "featureId": "REQ-WMS-006"
      },
      {
        "id": 1529,
        "testId": "TC-UI-RVW-008",
        "title": "Конкретний отримувач вимикає батальйон",
        "status": "ACTIVE",
        "priority": "CRITICAL",
        "severity": "CRITICAL",
        "testType": "UI",
        "executionStatus": "NOT_RUN",
        "acId": "AC-08",
        "featureId": "REQ-RVW-UI"
      },
      {
        "id": 1531,
        "testId": "TC-UI-RVW-010",
        "title": "Точність фільтрації за батальйоном",
        "status": "ACTIVE",
        "priority": "HIGH",
        "severity": "MAJOR",
        "testType": "UI",
        "executionStatus": "NOT_RUN",
        "acId": "AC-10",
        "featureId": "REQ-RVW-UI"
      },
      {
        "id": 1532,
        "testId": "TC-UI-RVW-011",
        "title": "Зміна батальйону оновлює результат",
        "status": "ACTIVE",
        "priority": "HIGH",
        "severity": "MAJOR",
        "testType": "UI",
        "executionStatus": "NOT_RUN",
        "acId": "AC-10",
        "featureId": "REQ-RVW-UI"
      },
      {
        "id": 1534,
        "testId": "TC-UI-RVW-013",
        "title": "Excel-експорт із фільтром батальйону",
        "status": "ACTIVE",
        "priority": "HIGH",
        "severity": "MAJOR",
        "testType": "UI",
        "executionStatus": "NOT_RUN",
        "acId": "AC-10",
        "featureId": "REQ-RVW-UI"
      }
    ],
    "точках вильоту": []
  }
}
```
