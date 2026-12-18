# TCM run readback — http://localhost:18100

```json
{
  "id": 477,
  "name": "AUTO Resource Viewer disassembly reassembly-r1",
  "status": "COMPLETED",
  "environment": "dev",
  "version": null,
  "assignee": "autotest",
  "testPlanId": 82,
  "testPlanName": "AUTO TP REQ-RVW-DIS",
  "startedAt": "2026-12-18T10:44:29.713369",
  "completedAt": "2026-12-18T10:49:14.056887",
  "createdAt": "2026-12-18T10:44:29.713473",
  "items": [
    {
      "id": 19006,
      "testId": "TC-RVW-DIS-API-012",
      "title": "Другий виріб зберігає відновлені складові та їхню сировину",
      "status": "PASS",
      "actualResult": null,
      "comment": null,
      "defectId": null,
      "automationTestId": "TC-RVW-DIS-API-012",
      "executedAt": "2026-12-18T12:41:34"
    },
    {
      "id": 19007,
      "testId": "TC-RVW-DIS-API-013",
      "title": "Інші кількості відокремлюють точне походження від відображення",
      "status": "PASS",
      "actualResult": null,
      "comment": null,
      "defectId": null,
      "automationTestId": "TC-RVW-DIS-API-013",
      "executedAt": "2026-12-18T12:41:29"
    },
    {
      "id": 19008,
      "testId": "TC-RVW-DIS-API-014",
      "title": "Excel зберігає дроби на іншому виробі й інших числах",
      "status": "FAIL",
      "actualResult": "Multiple Failures (2 failures)\n-- failure 1 --\n[B=2 invoice=200224] \nexpected: 1.33333\n but was: 1\nat ResourceViewerDisassemblyApiTest.alternativeNumbersExportKeepsFractions(ResourceViewerDisassemblyApiTest.java:288)\n-- failure 2 --\n[B=4 invoice=200225] \nexpected: 2.66667\n but was: 3\nat ResourceViewerDisassemblyApiTest.alternativeNumbersExportKeepsFractions(ResourceViewerDisassemblyApiTest.java:288)",
      "comment": null,
      "defectId": null,
      "automationTestId": "TC-RVW-DIS-API-014",
      "executedAt": "2026-12-18T12:41:21"
    },
    {
      "id": 19009,
      "testId": "TC-RVW-DIS-UI-005",
      "title": "UI декомпозиція іншого виробу показує відновлені P та Q",
      "status": "PASS",
      "actualResult": null,
      "comment": null,
      "defectId": null,
      "automationTestId": "TC-RVW-DIS-UI-005",
      "executedAt": "2026-12-18T12:43:01"
    },
    {
      "id": 19010,
      "testId": "TC-RVW-DIS-UI-006",
      "title": "UI показує дробові предки на трьох інших кількостях",
      "status": "FAIL",
      "actualResult": "Multiple Failures (2 failures)\n-- failure 1 --\n[B=2] \nExpecting actual:\n  \"ДатаВідправникОтримувачГотова продукціяСкладові (Сировина)НакладнаСтатус\n18.12.2026rvw-dis-54b4dd2a-production-loc_1797590525676_T1rvw-dis-54b4dd2a-recipient-loc_1797590526049_T1\nrvw-dis-54b4dd2a-assembled-B_1797590542196_T1\n2 ШТ\n\nrvw-dis-54b4dd2a-original-A_1797590541851_T1\n≈ 1 шт\nЗ РОЗБОРУ\n↳ rvw-dis-54b4dd2a-P_1797590541148_T1\n4 шт\n↳ rvw-dis-54b4dd2a-Q_1797590541511_T1\n2 шт\n\n№200264\nВ ДОРОЗІ\"\nto contain:\n  \"≈ 1,33333\" \nat ResourceViewerDisassemblyUiTest.alternativeNumbersUiKeepsFractions(ResourceViewerDisassemblyUiTest.java:86)\n-- failure 2 --\n[B=4] \nExpecting actual:\n  \"ДатаВідправникОтримувачГотова продукціяСкладові (Сировина)НакладнаСтатус\n18.12.2026rvw-dis-54b4dd2a-production-loc_1797590525676_T1rvw-dis-54b4dd2a-recipient-loc_1797590526049_T1\nrvw-dis-54b4dd2a-assembled-B_1797590542196_T1\n4 ШТ\n\nrvw-dis-54b4dd2a-original-A_1797590541851_T1\n≈ 3 шт\nЗ РОЗБОРУ\n↳ rvw-dis-54b4dd2a-P_1797590541148_T1\n8 шт\n↳ rvw-dis-54b4dd2a-Q_1797590541511_T1\n4 шт\n\n№200265\nВ ДОРОЗІ\"\nto contain:\n  \"≈ 2,66667\" \nat ResourceViewerDisassemblyUiTest.alternativeNumbersUiKeepsFractions(ResourceViewerDisassemblyUiTest.java:86)",
      "comment": null,
      "defectId": null,
      "automationTestId": "TC-RVW-DIS-UI-006",
      "executedAt": "2026-12-18T12:42:46"
    }
  ]
}
```
