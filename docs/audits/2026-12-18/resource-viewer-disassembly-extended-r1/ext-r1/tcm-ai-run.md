# TCM run readback — http://localhost:18100

```json
{
  "id": 475,
  "name": "AUTO Resource Viewer disassembly ext-r1",
  "status": "COMPLETED",
  "environment": "dev",
  "version": null,
  "assignee": "autotest",
  "testPlanId": 82,
  "testPlanName": "AUTO TP REQ-RVW-DIS",
  "startedAt": "2026-12-18T10:19:15.619269",
  "completedAt": "2026-12-18T10:19:16.141228",
  "createdAt": "2026-12-18T10:19:15.619448",
  "items": [
    {
      "id": 18990,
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
      "id": 18991,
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
      "id": 18992,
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
      "id": 18993,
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
      "id": 18994,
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
      "id": 18995,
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
      "id": 18996,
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
      "id": 18997,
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
      "id": 18998,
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
      "id": 18999,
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
      "id": 19000,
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
      "id": 19001,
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
      "id": 19002,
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
      "id": 19003,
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
      "id": 19004,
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
