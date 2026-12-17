# TCM evidence

```json
{
  "query": "SREQ",
  "cases": [
    {
      "id": 1518,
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
      "id": 1511,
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
      "id": 1797,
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
      "id": 1578,
      "testId": "TC-MSHP-FORM-UI-002",
      "title": "Обов’язкова причина у створенні й редагуванні",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "UI",
      "executionStatus": "PASS",
      "acId": "AC-02",
      "featureId": "REQ-MSHP-FORM"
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
      "featureId": "REQ-ORD"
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
      "featureId": "REQ-ORD"
    },
    {
      "id": 1219,
      "testId": "TC-PG-007",
      "title": "Надсилання плану створює запит із правильною позицією та призначенням",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "NOT_RUN",
      "acId": "AC-04",
      "featureId": "REQ-PO-GROUPS"
    },
    {
      "id": 1220,
      "testId": "TC-PG-008",
      "title": "Повторне надсилання незміненого плану не дублює запит",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "NOT_RUN",
      "acId": "AC-04",
      "featureId": "REQ-PO-GROUPS"
    },
    {
      "id": 1232,
      "testId": "TC-PG-020",
      "title": "Зміна кількості виробу відкликає надісланий запит",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "NOT_RUN",
      "acId": "AC-09",
      "featureId": "REQ-PO-GROUPS"
    },
    {
      "id": 1233,
      "testId": "TC-PG-021",
      "title": "Зміна місця отримання відкликає надіслані запити",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "NOT_RUN",
      "acId": "AC-09",
      "featureId": "REQ-PO-GROUPS"
    },
    {
      "id": 1242,
      "testId": "TC-PG-030",
      "title": "Заміна одного виробу іншим відкликає старий запит",
      "status": "ACTIVE",
      "priority": "HIGH",
      "severity": "MAJOR",
      "testType": "FUNCTIONAL",
      "executionStatus": "NOT_RUN",
      "acId": "AC-09",
      "featureId": "REQ-PO-GROUPS"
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
      "id": 1623,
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
