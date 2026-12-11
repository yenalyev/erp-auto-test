# stage-final-verification

```json
{
  "endpoint": "http://localhost:18100",
  "featureId": "REQ-LOC-REGION-ARCHIVE",
  "featureDbId": 197,
  "acCount": 10,
  "documentationMatches": true,
  "caseStatuses": [
    {
      "id": 2400,
      "testId": "TC-LRA-API-001",
      "title": "динамічні регіони, три ролі в одному рядку, режими FULL_ACCESS/REGIONS, три сторінки size=1, сторонній регіон виключено.",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-01",
      "featureId": "REQ-LOC-REGION-ARCHIVE"
    },
    {
      "id": 2401,
      "testId": "TC-LRA-API-002",
      "title": "реальний DELETE UNENROLL_ALL, GET локації та ролей, історія обох регіонів, unarchive і повторне читання. Контрольні зв'язки збережено.",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-04",
      "featureId": "REQ-LOC-REGION-ARCHIVE"
    },
    {
      "id": 2402,
      "testId": "TC-LRA-API-003",
      "title": "KEEP_ALL і legacy без query",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-05",
      "featureId": "REQ-LOC-REGION-ARCHIVE"
    },
    {
      "id": 2403,
      "testId": "TC-LRA-API-004",
      "title": "власна активна дитина, відмова 400, точне повідомлення, незмінність регіонів та активності.",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-06",
      "featureId": "REQ-LOC-REGION-ARCHIVE"
    },
    {
      "id": 2404,
      "testId": "TC-LRA-API-005",
      "title": "власний ресурс із залишком 3, відмова 400, точне повідомлення, snapshot залишків і регіонів незмінний.",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-06",
      "featureId": "REQ-LOC-REGION-ARCHIVE"
    },
    {
      "id": 2405,
      "testId": "TC-LRA-API-006",
      "title": "окремий actor locations.view + LOCATION location.read на target без locations.manage, GET дозволений, обидва DELETE і пряме прибирання MEMBER заборонені, стан незмінний.",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-09",
      "featureId": "REQ-LOC-REGION-ARCHIVE"
    },
    {
      "id": 2406,
      "testId": "TC-LRA-API-007",
      "title": "порожня динамічна локація архівується без нового query-параметра.",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-05",
      "featureId": "REQ-LOC-REGION-ARCHIVE"
    },
    {
      "id": 2407,
      "testId": "TC-LRA-API-008",
      "title": "дві локації спільного регіону архівуються конкурентно",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-04",
      "featureId": "REQ-LOC-REGION-ARCHIVE"
    },
    {
      "id": 2414,
      "testId": "TC-LRA-API-009",
      "title": "локація тільки RECIPIENT у FULL_ACCESS/REGIONS без MEMBER/LOCATION",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "FAIL",
      "acId": "AC-01",
      "featureId": "REQ-LOC-REGION-ARCHIVE"
    },
    {
      "id": 2408,
      "testId": "TC-LRA-UI-001",
      "title": "реальна картка, три ролі, режим у title, один рядок на регіон, клік на назву й URL регіону.",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "PASS",
      "acId": "AC-01",
      "featureId": "REQ-LOC-REGION-ARCHIVE"
    },
    {
      "id": 2409,
      "testId": "TC-LRA-UI-002",
      "title": "точний порожній стан",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "PASS",
      "acId": "AC-02",
      "featureId": "REQ-LOC-REGION-ARCHIVE"
    },
    {
      "id": 2410,
      "testId": "TC-LRA-UI-003",
      "title": "п'ять входів: картка, список, ієрархія, закриття точки, архівування екіпажу на закритті точки",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "PASS",
      "acId": "AC-03",
      "featureId": "REQ-LOC-REGION-ARCHIVE"
    },
    {
      "id": 2411,
      "testId": "TC-LRA-UI-004",
      "title": "обидва реальні UI-вибори, перевірка query і GET, UI unarchive та повторний GET.",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "PASS",
      "acId": "AC-04",
      "featureId": "REQ-LOC-REGION-ARCHIVE"
    },
    {
      "id": 2412,
      "testId": "TC-LRA-UI-005",
      "title": "точні погоджені тексти, screenshot фактичного діалогу перед assert",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "FAIL",
      "acId": "AC-10",
      "featureId": "REQ-LOC-REGION-ARCHIVE"
    },
    {
      "id": 2413,
      "testId": "TC-LRA-UI-006",
      "title": "новий читач locations.view + LOCATION location.read на target без locations.manage бачить регіони",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "PASS",
      "acId": "AC-09",
      "featureId": "REQ-LOC-REGION-ARCHIVE"
    },
    {
      "id": 2415,
      "testId": "TC-LRA-UI-007",
      "title": "реальна картка одержувача без інших ролей показує посилання, режим і RECIPIENT.",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "FAIL",
      "acId": "AC-01",
      "featureId": "REQ-LOC-REGION-ARCHIVE"
    }
  ],
  "counts": {
    "PASS": 13,
    "FAIL": 3
  },
  "runIds": [
    451,
    452,
    453
  ]
}
```
