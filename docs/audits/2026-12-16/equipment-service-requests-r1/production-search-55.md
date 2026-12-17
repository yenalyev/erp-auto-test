# TCM evidence

```json
{
  "query": "SREQ",
  "cases": [
    {
      "id": 1805,
      "testId": "TC-EQD-UI-002",
      "title": "Точні назви колонок",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MINOR",
      "testType": "UI",
      "executionStatus": "NOT_RUN",
      "acId": "AC-02",
      "featureId": "REQ-EQU-DICT"
    },
    {
      "id": 2664,
      "testId": "TC-FP-HIST-UI-002",
      "title": "Денні колонки, поля відбору та розгорнута операція",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "PASS",
      "acId": "AC-02",
      "featureId": "REQ-FLY-POINT-HISTORY"
    },
    {
      "id": 2213,
      "testId": "TC-INV-HELP-UI-002",
      "title": "Чотири надані приклади та перемикання причин",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "PASS",
      "acId": "AC-02",
      "featureId": "REQ-INV-HELP"
    },
    {
      "id": 2856,
      "testId": "TC-KIT-RCV-API-009",
      "title": "Нормалізація назв, обов’язкові складові та ролі",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "FAIL",
      "acId": "AC-08",
      "featureId": "REQ-EQU-KIT-RECEIPT"
    },
    {
      "id": 952,
      "testId": "TC-ORD-065",
      "title": "sameAsRequester / inactive / non-capable / outOfScope / not IN_PROGRESS → 400",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-06",
      "featureId": "REQ-ORD-PREPARE"
    },
    {
      "id": 956,
      "testId": "TC-ORD-073",
      "title": "Book > line qty → 400 (exceedsRequested)",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-07",
      "featureId": "REQ-ORD-PREPARE"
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
      "id": 1214,
      "testId": "TC-PG-007",
      "title": "Надсилання плану створює запит із правильною позицією та призначенням",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-04",
      "featureId": "REQ-PO-GROUPS"
    },
    {
      "id": 1215,
      "testId": "TC-PG-008",
      "title": "Повторне надсилання незміненого плану не дублює запит",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-04",
      "featureId": "REQ-PO-GROUPS"
    },
    {
      "id": 1227,
      "testId": "TC-PG-020",
      "title": "Зміна кількості виробу відкликає надісланий запит",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-09",
      "featureId": "REQ-PO-GROUPS"
    },
    {
      "id": 1228,
      "testId": "TC-PG-021",
      "title": "Зміна місця отримання відкликає надіслані запити",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-09",
      "featureId": "REQ-PO-GROUPS"
    },
    {
      "id": 1237,
      "testId": "TC-PG-030",
      "title": "Заміна одного виробу іншим відкликає старий запит",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-09",
      "featureId": "REQ-PO-GROUPS"
    },
    {
      "id": 2275,
      "testId": "TC-PLN-SELECT-API-002",
      "title": "Невиріб не додає потреби; немає доступу до локації — 403",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-02",
      "featureId": "REQ-PLN-002"
    },
    {
      "id": 1994,
      "testId": "TC-PRB-API-002",
      "title": "B в окремому запиті до F з A",
      "status": "ACTIVE",
      "priority": "CRITICAL",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-02",
      "featureId": "REQ-PROD-RAW-BATCH"
    },
    {
      "id": 1157,
      "testId": "TC-TM-CALC-010",
      "title": "Трирівневий вибух техкарти зі масштабом amount=10",
      "status": "ACTIVE",
      "priority": "CRITICAL",
      "severity": "CRITICAL",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-02",
      "featureId": "REQ-MFG-001-CALC"
    },
    {
      "id": 1165,
      "testId": "TC-TM-CALC-020",
      "title": "Кілька виробників компонента → isRequiresChoice, гілка не розкладена",
      "status": "ACTIVE",
      "priority": "CRITICAL",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-03",
      "featureId": "REQ-MFG-001-CALC"
    },
    {
      "id": 1166,
      "testId": "TC-TM-CALC-021",
      "title": "chosenTmIds розкладає гілку обраного виробника",
      "status": "ACTIVE",
      "priority": "CRITICAL",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "PASS",
      "acId": "AC-03",
      "featureId": "REQ-MFG-001-CALC"
    },
    {
      "id": 1168,
      "testId": "TC-TM-CALC-030",
      "title": "Вкладки «Дерево» / «Зведення»; зведення — кінцеві позиції і бейдж «не розкладено»",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "PASS",
      "acId": "AC-04",
      "featureId": "REQ-MFG-001-CALC"
    },
    {
      "id": 2695,
      "testId": "TC-UI-USR-2FA-001",
      "title": "Точний напис кнопки Скинути 2FA у профілі",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "PASS",
      "acId": "AC-01",
      "featureId": "REQ-ADM-USERS-2FA"
    }
  ]
}
```
