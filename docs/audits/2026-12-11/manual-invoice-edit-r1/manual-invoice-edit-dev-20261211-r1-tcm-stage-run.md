# TCM evidence

```json
{
  "endpoint": "http://localhost:18100",
  "imported": {
    "runId": 253,
    "matched": 18,
    "created": 18,
    "updated": 0,
    "skippedManual": 0,
    "skippedOutOfScope": 0,
    "unmatched": [],
    "outOfScope": []
  },
  "run": {
    "id": 253,
    "name": "AUTO Редагування накладних — dev — r1",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 41,
    "testPlanName": "AUTO TP REQ-REL-MANUAL-INVOICE",
    "startedAt": "2026-12-11T14:00:30.894106",
    "completedAt": "2026-12-11T14:00:31.809819",
    "createdAt": "2026-12-11T14:00:30.894571",
    "items": [
      {
        "id": 17643,
        "testId": "TC-MAN-INV-API-001",
        "title": "Опційні поля приймають текст і очищаються",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-MAN-INV-API-001",
        "executedAt": "2026-12-11T15:52:45"
      },
      {
        "id": 17644,
        "testId": "TC-MAN-INV-API-002",
        "title": "Пошук чернетки за датою, ресурсом та видавцем",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-MAN-INV-API-002",
        "executedAt": "2026-12-11T15:53:45"
      },
      {
        "id": 17645,
        "testId": "TC-MAN-INV-API-003",
        "title": "Права й ізоляція накладних за локацією",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-MAN-INV-API-003",
        "executedAt": "2026-12-11T15:53:26"
      },
      {
        "id": 17646,
        "testId": "TC-MAN-INV-API-004",
        "title": "Генерація після виправлення перевищення запасу",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-MAN-INV-API-004",
        "executedAt": "2026-12-11T15:52:59"
      },
      {
        "id": 17647,
        "testId": "TC-MAN-INV-API-005",
        "title": "Догенерація і перевірка обох A4",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-MAN-INV-API-005",
        "executedAt": "2026-12-11T15:53:41"
      },
      {
        "id": 17648,
        "testId": "TC-MAN-INV-API-006",
        "title": "Унікальні номери при одночасних запитах",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-MAN-INV-API-006",
        "executedAt": "2026-12-11T15:52:37"
      },
      {
        "id": 17649,
        "testId": "TC-MAN-INV-API-007",
        "title": "Редагування згенерованої накладної оновлює обидва PDF",
        "status": "FAIL",
        "actualResult": "TEST DEFECT: Чисельно рівні BigDecimal порівнювалися з урахуванням scale; помилку тесту виправлено.\n\r\nexpected: ManualInvoiceResponse[id=7223, number=НК-0018, status=GENERATED, date=2026-12-10, storage=SimpleEntityResponse(id=15919, name=manual-invoice-enabled-loc_1796997138381_T3, notes=null), issuedBy=Новий видавець Ж-27, returnRequired=true, returnDate=2026-12-13, returnResponsible=Новий відповідальний Ф-38, returnNumber=НК-0018-П, items=[Item[resourceId=17848, name=manual-invoice-_1796997141401_T3, amount=3.625, unit=шт]]]\r\n but was: ManualInvoiceResponse[id=7223, number=НК-0018, status=GENERATED, date=2026-12-10, storage=SimpleEntityResponse(id=15919, name=manual-invoice-enabled-loc_1796997138381_T3, notes=null), issuedBy=Новий видавець Ж-27, returnRequired=true, returnDate=2026-12-13, returnResponsible=Новий відповідальний Ф-38, returnNumber=НК-0018-П, items=[Item[resourceId=17848, name=manual-invoice-_1796997141401_T3, amount=3.62500, unit=шт]]]",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-MAN-INV-API-007",
        "executedAt": "2026-12-11T15:52:52"
      },
      {
        "id": 17650,
        "testId": "TC-MAN-INV-API-008",
        "title": "Редагування вимикає та повторно додає зворотню накладну",
        "status": "FAIL",
        "actualResult": "TEST DEFECT: Чисельно рівні BigDecimal порівнювалися з урахуванням scale; помилку тесту виправлено.\n\r\nexpected: ManualInvoiceResponse[id=7225, number=НК-0019, status=GENERATED, date=2026-12-11, storage=SimpleEntityResponse(id=15919, name=manual-invoice-enabled-loc_1796997138381_T3, notes=null), issuedBy=Видавець Е-19, returnRequired=false, returnDate=null, returnResponsible=null, returnNumber=null, items=[Item[resourceId=17847, name=manual-invoice-_1796997140942_T3, amount=2.0, unit=шт]]]\r\n but was: ManualInvoiceResponse[id=7225, number=НК-0019, status=GENERATED, date=2026-12-11, storage=SimpleEntityResponse(id=15919, name=manual-invoice-enabled-loc_1796997138381_T3, notes=null), issuedBy=Видавець Е-19, returnRequired=false, returnDate=null, returnResponsible=null, returnNumber=null, items=[Item[resourceId=17847, name=manual-invoice-_1796997140942_T3, amount=2.00000, unit=шт]]]",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-MAN-INV-API-008",
        "executedAt": "2026-12-11T15:52:56"
      },
      {
        "id": 17651,
        "testId": "TC-MAN-INV-API-009",
        "title": "Невалідне редагування не змінює дані чи документи",
        "status": "FAIL",
        "actualResult": "TEST DEFECT: Чисельно рівні BigDecimal порівнювалися з урахуванням scale; помилку тесту виправлено.\n\r\nexpected: ManualInvoiceResponse[id=7227, number=НК-0021, status=GENERATED, date=2026-12-11, storage=SimpleEntityResponse(id=15919, name=manual-invoice-enabled-loc_1796997138381_T3, notes=null), issuedBy=Незмінний видавець, returnRequired=true, returnDate=2026-12-11, returnResponsible=Незмінне повернення, returnNumber=НК-0021-П, items=[Item[resourceId=17847, name=manual-invoice-_1796997140942_T3, amount=8.0, unit=шт]]]\r\n but was: ManualInvoiceResponse[id=7227, number=НК-0021, status=GENERATED, date=2026-12-11, storage=SimpleEntityResponse(id=15919, name=manual-invoice-enabled-loc_1796997138381_T3, notes=null), issuedBy=Незмінний видавець, returnRequired=true, returnDate=2026-12-11, returnResponsible=Незмінне повернення, returnNumber=НК-0021-П, items=[Item[resourceId=17847, name=manual-invoice-_1796997140942_T3, amount=8.00000, unit=шт]]]",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-MAN-INV-API-009",
        "executedAt": "2026-12-11T15:53:04"
      },
      {
        "id": 17652,
        "testId": "TC-MAN-INV-API-010",
        "title": "Редагування ізольовано правами локації",
        "status": "FAIL",
        "actualResult": "TEST DEFECT: Arrange на контрольній локації без feature отримав 403; fixture виправлено на власну enabled локацію.\n[Create invoice draft: Access Denied] \r\nExpecting actual:\r\n  403\r\nto be in:\r\n  [200, 201]\r\n",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-MAN-INV-API-010",
        "executedAt": "2026-12-11T15:52:51"
      },
      {
        "id": 17653,
        "testId": "TC-MAN-INV-API-011",
        "title": "Конкурентні редагування зберігають цілісний snapshot і PDF",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-MAN-INV-API-011",
        "executedAt": "2026-12-11T15:52:24"
      },
      {
        "id": 17654,
        "testId": "TC-MAN-INV-UI-001",
        "title": "Довільний текст і порожні поля у формі",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-MAN-INV-UI-001",
        "executedAt": "2026-12-11T15:54:33"
      },
      {
        "id": 17655,
        "testId": "TC-MAN-INV-UI-002",
        "title": "Перевищення блокує генерацію й дозволяє чернетку",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-MAN-INV-UI-002",
        "executedAt": "2026-12-11T15:55:15"
      },
      {
        "id": 17656,
        "testId": "TC-MAN-INV-UI-003",
        "title": "Копіювання відкриває форму і створює чернетку після збереження",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-MAN-INV-UI-003",
        "executedAt": "2026-12-11T15:54:09"
      },
      {
        "id": 17657,
        "testId": "TC-MAN-INV-UI-004",
        "title": "Догенерація із журналу з порожнім відповідальним",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-MAN-INV-UI-004",
        "executedAt": "2026-12-11T15:54:41"
      },
      {
        "id": 17658,
        "testId": "TC-MAN-INV-UI-005",
        "title": "Пошук, сортування і розгортання ресурсів у журналі",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-MAN-INV-UI-005",
        "executedAt": "2026-12-11T15:55:05"
      },
      {
        "id": 17659,
        "testId": "TC-MAN-INV-UI-006",
        "title": "Редагування GENERATED із журналу, скасування й повторне відкриття",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-MAN-INV-UI-006",
        "executedAt": "2026-12-11T15:54:52"
      },
      {
        "id": 17660,
        "testId": "TC-MAN-INV-UI-007",
        "title": "Редагування DRAFT замінює й додає рядки без дубля",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-MAN-INV-UI-007",
        "executedAt": "2026-12-11T15:54:23"
      }
    ]
  },
  "readbackVerified": true
}
```
