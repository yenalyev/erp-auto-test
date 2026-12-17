# production-cpma-5854-dev-20261211-adjacent-01-results

```json
{
  "importResult": {
    "runId": 568,
    "matched": 7,
    "created": 7,
    "updated": 0,
    "skippedManual": 0,
    "skippedOutOfScope": 0,
    "unmatched": [],
    "outOfScope": []
  },
  "readback": {
    "id": 568,
    "name": "AUTO CPMA-5854 adjacent-initial dev 20261211",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 31,
    "testPlanName": "AUTO TP REQ-EQU-002",
    "startedAt": "2026-12-11T15:42:43.945042",
    "completedAt": "2026-12-11T15:42:44.313031",
    "createdAt": "2026-12-11T15:42:43.945149",
    "items": [
      {
        "id": 21591,
        "testId": "TC-EQU-QTY-API-001",
        "title": "Задані три одиниці з унікальними номерами",
        "status": "FAIL",
        "actualResult": "Fixture setup critical failure: Create equipment (status=400, body={\"errors\":[{\"field\":\"provider\",\"messages\":[\"Вкажіть джерело постачання\"]}]}, request=Request method: POST Request URI: https://dev.cukerochka.sbs/server/api/v1/equipment Proxy: <none> Request params: <none> Query params: <none> Form params: <none> Path params: <none> Headers: Accept=application/json, application/javascript, text/javascript, text/json Content-Type=multipart/form-data Cookies: <redacted> Multiparts: ------------ Content-Disposition: form-data; name = request; filename = file Content-Type: application/json { \"storageId\": 16093, \"senderStorageId\": 16095, \"invoiceNumber\": null, \"description\": null, \"isPaidByCash\": null, \"paidAmount\": null, \"items\": [ { \"name\": \"eqqty-d1df598d-batch\", \"inventoryNumber\": \"\", \"serialNumber\": \"\", \"description\": \"eqqty-d1df598d description\", \"categoryId\": 467, \"storageId\": null, \"senderStorageId\": null, \"invoiceNumber\": null, \"isPaidByCash\": null, \"paidAmount\": null, \"assigneeId\": null, \"count\": 3, \"parameters\": { } } ] } Body: <none>)",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-QTY-API-001",
        "executedAt": "2026-12-11T17:30:32"
      },
      {
        "id": 21592,
        "testId": "TC-EQU-QTY-API-002",
        "title": "Відхилення невалідної кількості без часткового запису",
        "status": "FAIL",
        "actualResult": "\r\nExpecting actual:\r\n  \"{\"errors\":[{\"field\":\"provider\",\"messages\":[\"Вкажіть джерело постачання\"]}]}\"\r\nto contain:\r\n  \"count\" ",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-QTY-API-002",
        "executedAt": "2026-12-11T17:30:35"
      },
      {
        "id": 21593,
        "testId": "TC-EQU-QTY-API-003",
        "title": "Унікальність інвентарних номерів при одночасному створенні",
        "status": "FAIL",
        "actualResult": "Fixture setup critical failure: Create equipment (status=400, body={\"errors\":[{\"field\":\"provider\",\"messages\":[\"Вкажіть джерело постачання\"]}]}, request=Request method: GET Request URI: https://dev.cukerochka.sbs/server/api/v1/equipment?storageIds=16094&size=100 Proxy: <none> Request params: <none> Query params: storageIds=16094 size=100 Form params: <none> Path params: <none> Headers: Accept=application/json, application/javascript, text/javascript, text/json Content-Type=application/json Cookies: <redacted> Multiparts: <none> Body: <none>)",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-QTY-API-003",
        "executedAt": "2026-12-11T17:30:34"
      },
      {
        "id": 21594,
        "testId": "TC-EQU-QTY-UI-001",
        "title": "Початковий стан і розміщення поля «Кількість»",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-QTY-UI-001",
        "executedAt": "2026-12-11T17:30:50"
      },
      {
        "id": 21595,
        "testId": "TC-EQU-QTY-UI-002",
        "title": "Тултіп інфозначка біля поля «Кількість»",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-QTY-UI-002",
        "executedAt": "2026-12-11T17:31:36"
      },
      {
        "id": 21596,
        "testId": "TC-EQU-QTY-UI-003",
        "title": "Доступність кількості та мінімум 1",
        "status": "FAIL",
        "actualResult": "Locator expected to be enabled\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName(\"Зберегти\").setExact(true))\n    9 × locator resolved to <button disabled type=\"submit\" data-testid=\"equipment-create-submit\" class=\"flex items-center rounded-xl px-5 py-3 font-semibold transition-all cursor-not-allowed bg-gray-300 text-gray-500\">Зберегти</button>\n      - unexpected value \"disabled\"",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-QTY-UI-003",
        "executedAt": "2026-12-11T17:30:53"
      },
      {
        "id": 21597,
        "testId": "TC-EQU-QTY-UI-004",
        "title": "Три одиниці та одна серійна позиція в одному отриманні",
        "status": "FAIL",
        "actualResult": "Error {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceeded.\n    at ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-16157229946395729955\\package\\lib\\server\\progress.js:75:26)\n    at Frame.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-16157229946395729955\\package\\lib\\server\\frames.js:1021:23)\n    at FrameDispatcher.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-16157229946395729955\\package\\lib\\server\\dispatchers\\frameDispatcher.js:159:30)\n    at FrameDispatcher._handleCommand (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-16157229946395729955\\package\\lib\\server\\dispatchers\\dispatcher.js:94:40)\n    at DispatcherConnection.dispatch (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-16157229946395729955\\package\\lib\\server\\dispatchers\\dispatcher.js:361:39)\n}\nCall log:\n-   - waiting for getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName(\"Зберегти всі 2\").setExact(true))\n-     - locator resolved to <button disabled type=\"submit\" data-testid=\"equipment-create-submit\" class=\"flex items-center rounded-xl px-5 py-3 font-semibold transition-all cursor-not-allowed bg-gray-300 text-gray-500\">Зберегти всі 2</button>\n-   - attempting click action\n-     2 × waiting for element to be visible, enabled and stable\n-       - element is not enabled\n-     - retrying click action\n-     - waiting 20ms\n-     2 × waiting for element to be visible, enabled and stable\n-       - element is not enabled\n-     - retrying click action\n-       - waiting 100ms\n-     58 × waiting for element to be visible, enabled and stable\n-        - element is not enabled\n-      - retrying click action\n-        - waiting 500ms\n",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-EQU-QTY-UI-004",
        "executedAt": "2026-12-11T17:31:01"
      }
    ]
  }
}
```
