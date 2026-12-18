# TCM run readback — http://tcm.local

```json
{
  "id": 803,
  "name": "AUTO Resource Viewer disassembly ext-r1",
  "status": "COMPLETED",
  "environment": "dev",
  "version": null,
  "assignee": "autotest",
  "testPlanId": 139,
  "testPlanName": "AUTO TP REQ-RVW-DIS",
  "startedAt": "2026-12-18T10:19:27.835616",
  "completedAt": "2026-12-18T10:19:28.535583",
  "createdAt": "2026-12-18T10:19:27.835712",
  "items": [
    {
      "id": 22977,
      "testId": "TC-RVW-DIS-API-001",
      "title": "Складова після розбору та ізоляція звичайної партії",
      "status": "PASS",
      "actualResult": null,
      "comment": null,
      "defectId": null,
      "automationTestId": "TC-RVW-DIS-API-001",
      "executedAt": "2026-12-18T12:15:36"
    },
    {
      "id": 22978,
      "testId": "TC-RVW-DIS-API-002",
      "title": "Сторонній ресурс не повертає складову після розбору",
      "status": "PASS",
      "actualResult": null,
      "comment": null,
      "defectId": null,
      "automationTestId": "TC-RVW-DIS-API-002",
      "executedAt": "2026-12-18T12:15:42"
    },
    {
      "id": 22979,
      "testId": "TC-RVW-DIS-API-003",
      "title": "Excel складової після розбору має точну накладну й кількість",
      "status": "PASS",
      "actualResult": null,
      "comment": null,
      "defectId": null,
      "automationTestId": "TC-RVW-DIS-API-003",
      "executedAt": "2026-12-18T12:15:09"
    },
    {
      "id": 22980,
      "testId": "TC-RVW-DIS-API-004",
      "title": "Анонімний пошук та експорт складової після розбору заборонені",
      "status": "PASS",
      "actualResult": null,
      "comment": null,
      "defectId": null,
      "automationTestId": "TC-RVW-DIS-API-004",
      "executedAt": "2026-12-18T12:15:06"
    },
    {
      "id": 22981,
      "testId": "TC-RVW-DIS-API-005",
      "title": "Сировина зберігає походження через розбір і повторне використання",
      "status": "PASS",
      "actualResult": null,
      "comment": null,
      "defectId": null,
      "automationTestId": "TC-RVW-DIS-API-005",
      "executedAt": "2026-12-18T12:15:31"
    },
    {
      "id": 22982,
      "testId": "TC-RVW-DIS-API-006",
      "title": "Початковий виріб знайдено через відновлену складову й новий виріб",
      "status": "PASS",
      "actualResult": null,
      "comment": null,
      "defectId": null,
      "automationTestId": "TC-RVW-DIS-API-006",
      "executedAt": "2026-12-18T12:15:27"
    },
    {
      "id": 22983,
      "testId": "TC-RVW-DIS-API-007",
      "title": "Пагінація й сумування двох шляхів походження без подвоєння",
      "status": "PASS",
      "actualResult": null,
      "comment": null,
      "defectId": null,
      "automationTestId": "TC-RVW-DIS-API-007",
      "executedAt": "2026-12-18T12:15:01"
    },
    {
      "id": 22984,
      "testId": "TC-RVW-DIS-API-008",
      "title": "Два розбори з вкладеними частинами та первинною сировиною",
      "status": "FAIL",
      "actualResult": "Expected size: 1 but was: 0 in:\n[]",
      "comment": null,
      "defectId": null,
      "automationTestId": "TC-RVW-DIS-API-008",
      "executedAt": "2026-12-18T12:15:40"
    },
    {
      "id": 22985,
      "testId": "TC-RVW-DIS-API-009",
      "title": "Ізоляція походження змішаної передачі та змішаного виробництва",
      "status": "PASS",
      "actualResult": null,
      "comment": null,
      "defectId": null,
      "automationTestId": "TC-RVW-DIS-API-009",
      "executedAt": "2026-12-18T12:15:21"
    },
    {
      "id": 22986,
      "testId": "TC-RVW-DIS-API-010",
      "title": "Точні дробові частки та сумування після двох розборів",
      "status": "PASS",
      "actualResult": null,
      "comment": null,
      "defectId": null,
      "automationTestId": "TC-RVW-DIS-API-010",
      "executedAt": "2026-12-18T12:15:16"
    },
    {
      "id": 22987,
      "testId": "TC-RVW-DIS-API-011",
      "title": "Excel зберігає дробові кількості й вкладені частини",
      "status": "FAIL",
      "actualResult": "Expecting actual:\n  0.06667\nto be close to:\n  0.06666666666666667\nby less than 1E-12 but difference was 0.00000333333333333.\n(a difference of exactly 1E-12 being considered valid)",
      "comment": null,
      "defectId": null,
      "automationTestId": "TC-RVW-DIS-API-011",
      "executedAt": "2026-12-18T12:15:15"
    },
    {
      "id": 22988,
      "testId": "TC-RVW-DIS-UI-001",
      "title": "UI пошук та завантаження Excel складової після розбору",
      "status": "PASS",
      "actualResult": null,
      "comment": null,
      "defectId": null,
      "automationTestId": "TC-RVW-DIS-UI-001",
      "executedAt": "2026-12-18T12:17:35"
    },
    {
      "id": 22989,
      "testId": "TC-RVW-DIS-UI-002",
      "title": "UI та Excel показують початковий виріб і сировину після повторного використання",
      "status": "PASS",
      "actualResult": null,
      "comment": null,
      "defectId": null,
      "automationTestId": "TC-RVW-DIS-UI-002",
      "executedAt": "2026-12-18T12:17:45"
    },
    {
      "id": 22990,
      "testId": "TC-RVW-DIS-UI-003",
      "title": "UI показує дробові кількості без округлення до цілого",
      "status": "FAIL",
      "actualResult": "Locator expected to contain text: ≈ 1,5\nReceived: ДатаВідправникОтримувачГотова продукціяСкладові (Сировина)НакладнаСтатус18.12.2026rvw-dis-fba82d41-production-loc_1797588972034_T1rvw-dis-fba82d41-recipient-loc_1797588972530_T1rvw-dis-fba82d41-nested-leaf_1797588993373_T122,5 штrvw-dis-fba82d41-nested-whole_1797588992438_T1≈ 2 штЗ розбору↳ rvw-dis-fba82d41-nested-middle_1797588992878_T1≈ 5 шт↳ rvw-dis-fba82d41-nested-leaf_1797588993373_T122,5 шт№200146В дорозі\n\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for locator(\"table\")\n    9 × locator resolved to <table class=\"w-full text-sm\">…</table>\n      - unexpected value \"ДатаВідправникОтримувачГотова продукціяСкладові (Сировина)НакладнаСтатус18.12.2026rvw-dis-fba82d41-production-loc_1797588972034_T1rvw-dis-fba82d41-recipient-loc_1797588972530_T1rvw-dis-fba82d41-nested-leaf_1797588993373_T122,5 штrvw-dis-fba82d41-nested-whole_1797588992438_T1≈ 2 штЗ розбору↳ rvw-dis-fba82d41-nested-middle_1797588992878_T1≈ 5 шт↳ rvw-dis-fba82d41-nested-leaf_1797588993373_T122,5 шт№200146В дорозі\"",
      "comment": null,
      "defectId": null,
      "automationTestId": "TC-RVW-DIS-UI-003",
      "executedAt": "2026-12-18T12:17:02"
    },
    {
      "id": 22991,
      "testId": "TC-RVW-DIS-UI-004",
      "title": "UI показує вкладене й змішане походження",
      "status": "PASS",
      "actualResult": null,
      "comment": null,
      "defectId": null,
      "automationTestId": "TC-RVW-DIS-UI-004",
      "executedAt": "2026-12-18T12:17:22"
    }
  ]
}
```
