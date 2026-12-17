# Фактичні результати та докази

```json
{
  "run": "equipment-responsibility-role-r4",
  "environment": "ERP dev",
  "summary": {
    "ignored": "0",
    "total": "10",
    "passed": "4",
    "failed": "6",
    "skipped": "0"
  },
  "results": [
    {
      "name": "columnsAndIndependentUiFilters",
      "status": "FAIL",
      "duration-ms": "11024",
      "started-at": "2026-12-17T13:29:10 EET",
      "finished-at": "2026-12-17T13:29:21 EET",
      "message": "Locator expected to be visible\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for getByRole(AriaRole.COLUMNHEADER, new Page.GetByRoleOptions().setName(\"Відповідальний\").setExact(true))"
    },
    {
      "name": "downloadedExcelContainsBothPeopleInTheirColumns",
      "status": "FAIL",
      "duration-ms": "5751",
      "started-at": "2026-12-17T13:29:40 EET",
      "finished-at": "2026-12-17T13:29:46 EET",
      "message": "Expecting actual:\n  {\"Інв. номер\"=0, \"Інв. номер комплекту\"=10, \"Відповідальна особа служби\"=12, \"Відповідальний\"=6, \"Категорія\"=3, \"Комплект\"=9, \"Локація\"=5, \"Найменування\"=1, \"Роль у комплекті\"=11, \"Серійний номер\"=4, \"Стан\"=8, \"Статус\"=7, \"Тип\"=2}\nto contain key:\n  \"У тимчасовому використанні\""
    },
    {
      "name": "ownerBulkShowsReadOnlyResponsibleAndTemporaryUse",
      "status": "FAIL",
      "duration-ms": "19550",
      "started-at": "2026-12-17T13:30:02 EET",
      "finished-at": "2026-12-17T13:30:21 EET",
      "message": "Locator expected to be visible\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for locator(\"internal:attr=[data-testid=\\\"equipment-bulk-provider-dialog\\\"]\").getByText(\"Відповідальний\", new Locator.GetByTextOptions().setExact(true))"
    },
    {
      "name": "serviceBulkHasResponsibleAndMixedWarning",
      "status": "FAIL",
      "duration-ms": "48047",
      "started-at": "2026-12-17T13:30:41 EET",
      "finished-at": "2026-12-17T13:31:29 EET",
      "message": "Error {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceeded.\n    at ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-16320333824688920740\\package\\lib\\server\\progress.js:75:26)\n    at Frame.check (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-16320333824688920740\\package\\lib\\server\\frames.js:1218:23)\n    at FrameDispatcher.check (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-16320333824688920740\\package\\lib\\server\\dispatchers\\frameDispatcher.js:256:30)\n    at FrameDispatcher._handleCommand (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-16320333824688920740\\package\\lib\\server\\dispatchers\\dispatcher.js:94:40)\n    at DispatcherConnection.dispatch (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-16320333824688920740\\package\\lib\\server\\dispatchers\\dispatcher.js:361:39)\n}\nCall log:\n-   - waiting for getByRole(AriaRole.CHECKBOX, new Page.GetByRoleOptions().setName(\"Обрати EQ-2026-2552\").setExact(true))\n-     - locator resolved to <button disabled value=\"on\" type=\"button\" role=\"checkbox\" data-disabled=\"\" aria-checked=\"false\" data-slot=\"checkbox\" data-state=\"unchecked\" aria-label=\"Обрати EQ-2026-2552\" data-testid=\"service-assets-row-4254-check\" class=\"border-input dark:bg-input/30 data-checked:bg-primary data-checked:text-primary-foreground dark:data-checked:bg-primary data-checked:border-primary aria-invalid:aria-checked:border-primary aria-invalid:border-destructive dark:aria-invalid:border-destructive/50 focus-visible:border-…></button>\n-   - attempting click action\n-     2 × waiting for element to be visible, enabled and stable\n-       - element is not enabled\n-     - retrying click action\n-     - waiting 20ms\n-     2 × waiting for element to be visible, enabled and stable\n-       - element is not enabled\n-     - retrying click action\n-       - waiting 100ms\n-     57 × waiting for element to be visible, enabled and stable\n-        - element is not enabled\n-      - retrying click action\n-        - waiting 500ms"
    },
    {
      "name": "serviceCanOpenNewPersonRequestForm",
      "status": "FAIL",
      "duration-ms": "45214",
      "started-at": "2026-12-17T13:31:50 EET",
      "finished-at": "2026-12-17T13:32:36 EET",
      "message": "Error {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceeded.\n    at ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-16320333824688920740\\package\\lib\\server\\progress.js:75:26)\n    at Frame.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-16320333824688920740\\package\\lib\\server\\frames.js:1021:23)\n    at FrameDispatcher.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-16320333824688920740\\package\\lib\\server\\dispatchers\\frameDispatcher.js:159:30)\n    at FrameDispatcher._handleCommand (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-16320333824688920740\\package\\lib\\server\\dispatchers\\dispatcher.js:94:40)\n    at DispatcherConnection.dispatch (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-16320333824688920740\\package\\lib\\server\\dispatchers\\dispatcher.js:361:39)\n}\nCall log:\n-   - waiting for getByText(Pattern.compile(\"Запит на нову особу\"))"
    },
    {
      "name": "candidatesAndIndependentFilters",
      "status": "PASS",
      "duration-ms": "21665",
      "started-at": "2026-12-17T13:25:52 EET",
      "finished-at": "2026-12-17T13:26:14 EET"
    },
    {
      "name": "locationOwnerCanUseUnmarkedButCannotChangeResponsible",
      "status": "PASS",
      "duration-ms": "23769",
      "started-at": "2026-12-17T13:26:40 EET",
      "finished-at": "2026-12-17T13:27:03 EET"
    },
    {
      "name": "mixedSelectionUpdatesOnlyMarkedAsset",
      "status": "FAIL",
      "duration-ms": "15505",
      "started-at": "2026-12-17T13:27:24 EET",
      "finished-at": "2026-12-17T13:27:40 EET",
      "message": "[{\"field\":null,\"messages\":[\"Майно не належить службі\"]}] \nexpected: 200\n but was: 404"
    },
    {
      "name": "responsibleLifecyclePreservesTemporaryUse",
      "status": "PASS",
      "duration-ms": "17341",
      "started-at": "2026-12-17T13:28:00 EET",
      "finished-at": "2026-12-17T13:28:17 EET"
    },
    {
      "name": "serviceCannotAssignOrReturnTemporaryUse",
      "status": "PASS",
      "duration-ms": "13818",
      "started-at": "2026-12-17T13:28:37 EET",
      "finished-at": "2026-12-17T13:28:51 EET"
    }
  ],
  "configurationFailures": [],
  "cleanup": [
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "Cleanup test data",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "cleanup",
      "status": "passed"
    },
    {
      "name": "Cleanup: return temporary use, remove own people, then verified fixture cleanup",
      "status": "passed"
    },
    {
      "name": "Cleanup: власні request/equipment/actors/services/locations; повторні GET",
      "status": "passed"
    },
    {
      "name": "API: cleanup tracked test users",
      "status": "passed"
    },
    {
      "name": "Cleanup власних акторів, одиниць, моделей і локацій з GET",
      "status": "passed"
    },
    {
      "name": "API: cleanup tracked test users",
      "status": "passed"
    },
    {
      "name": "cleanup",
      "status": "passed"
    },
    {
      "name": "Cleanup: return temporary use, remove own people, then verified fixture cleanup",
      "status": "passed"
    },
    {
      "name": "Cleanup: власні request/equipment/actors/services/locations; повторні GET",
      "status": "passed"
    },
    {
      "name": "API: cleanup tracked test users",
      "status": "passed"
    },
    {
      "name": "Cleanup власних акторів, одиниць, моделей і локацій з GET",
      "status": "passed"
    },
    {
      "name": "API: cleanup tracked test users",
      "status": "passed"
    },
    {
      "name": "Cleanup test data",
      "status": "passed"
    },
    {
      "name": "cleanup",
      "status": "passed"
    },
    {
      "name": "Cleanup: return temporary use, remove own people, then verified fixture cleanup",
      "status": "passed"
    },
    {
      "name": "Cleanup: власні request/equipment/actors/services/locations; повторні GET",
      "status": "passed"
    },
    {
      "name": "API: cleanup tracked test users",
      "status": "passed"
    },
    {
      "name": "Cleanup власних акторів, одиниць, моделей і локацій з GET",
      "status": "passed"
    },
    {
      "name": "API: cleanup tracked test users",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "cleanup",
      "status": "passed"
    },
    {
      "name": "Cleanup: return temporary use, remove own people, then verified fixture cleanup",
      "status": "passed"
    },
    {
      "name": "Cleanup: власні request/equipment/actors/services/locations; повторні GET",
      "status": "passed"
    },
    {
      "name": "API: cleanup tracked test users",
      "status": "passed"
    },
    {
      "name": "Cleanup власних акторів, одиниць, моделей і локацій з GET",
      "status": "passed"
    },
    {
      "name": "API: cleanup tracked test users",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "Cleanup test data",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "Cleanup test data",
      "status": "passed"
    },
    {
      "name": "Cleanup test data",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "Cleanup test data",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "Cleanup test data",
      "status": "passed"
    },
    {
      "name": "cleanup",
      "status": "passed"
    },
    {
      "name": "Cleanup: return temporary use, remove own people, then verified fixture cleanup",
      "status": "passed"
    },
    {
      "name": "Cleanup: власні request/equipment/actors/services/locations; повторні GET",
      "status": "passed"
    },
    {
      "name": "API: cleanup tracked test users",
      "status": "passed"
    },
    {
      "name": "Cleanup власних акторів, одиниць, моделей і локацій з GET",
      "status": "passed"
    },
    {
      "name": "API: cleanup tracked test users",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "Cleanup test data",
      "status": "passed"
    },
    {
      "name": "API: cleanup tracked test users",
      "status": "passed"
    },
    {
      "name": "cleanup",
      "status": "passed"
    },
    {
      "name": "Cleanup: return temporary use, remove own people, then verified fixture cleanup",
      "status": "passed"
    },
    {
      "name": "Cleanup: власні request/equipment/actors/services/locations; повторні GET",
      "status": "passed"
    },
    {
      "name": "API: cleanup tracked test users",
      "status": "passed"
    },
    {
      "name": "Cleanup власних акторів, одиниць, моделей і локацій з GET",
      "status": "passed"
    },
    {
      "name": "API: cleanup tracked test users",
      "status": "passed"
    },
    {
      "name": "cleanup",
      "status": "passed"
    },
    {
      "name": "Cleanup: return temporary use, remove own people, then verified fixture cleanup",
      "status": "passed"
    },
    {
      "name": "Cleanup: власні request/equipment/actors/services/locations; повторні GET",
      "status": "passed"
    },
    {
      "name": "API: cleanup tracked test users",
      "status": "passed"
    },
    {
      "name": "Cleanup власних акторів, одиниць, моделей і локацій з GET",
      "status": "passed"
    },
    {
      "name": "API: cleanup tracked test users",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "API: POST створити локацію (автоматично в cleanup-чергу для архівації)",
      "status": "passed"
    },
    {
      "name": "cleanup",
      "status": "passed"
    },
    {
      "name": "Cleanup: return temporary use, remove own people, then verified fixture cleanup",
      "status": "passed"
    },
    {
      "name": "Cleanup: власні request/equipment/actors/services/locations; повторні GET",
      "status": "passed"
    },
    {
      "name": "API: cleanup tracked test users",
      "status": "passed"
    },
    {
      "name": "Cleanup власних акторів, одиниць, моделей і локацій з GET",
      "status": "passed"
    },
    {
      "name": "API: cleanup tracked test users",
      "status": "passed"
    },
    {
      "name": "Cleanup test data",
      "status": "passed"
    },
    {
      "name": "cleanup",
      "status": "passed"
    },
    {
      "name": "Cleanup: return temporary use, remove own people, then verified fixture cleanup",
      "status": "passed"
    },
    {
      "name": "Cleanup: власні request/equipment/actors/services/locations; повторні GET",
      "status": "passed"
    },
    {
      "name": "API: cleanup tracked test users",
      "status": "passed"
    },
    {
      "name": "Cleanup власних акторів, одиниць, моделей і локацій з GET",
      "status": "passed"
    },
    {
      "name": "API: cleanup tracked test users",
      "status": "passed"
    },
    {
      "name": "cleanup",
      "status": "passed"
    },
    {
      "name": "Cleanup: return temporary use, remove own people, then verified fixture cleanup",
      "status": "passed"
    },
    {
      "name": "Cleanup: власні request/equipment/actors/services/locations; повторні GET",
      "status": "passed"
    },
    {
      "name": "API: cleanup tracked test users",
      "status": "passed"
    },
    {
      "name": "Cleanup власних акторів, одиниць, моделей і локацій з GET",
      "status": "passed"
    },
    {
      "name": "API: cleanup tracked test users",
      "status": "passed"
    },
    {
      "name": "Cleanup test data",
      "status": "passed"
    }
  ],
  "evidence": [
    {
      "name": "Service request cleanup",
      "content": "requests=[], services=[18459, 18460], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-2de42054, locations=[18455, 18456, 18457, 18458], deleted equipment=[4237, 4236, 4238], retained retired history=[], errors=0"
    },
    {
      "name": "Service request cleanup",
      "content": "requests=[], services=[18547, 18548], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-77701b56, locations=[18543, 18544, 18545, 18546], deleted equipment=[4258], retained retired history=[], errors=0"
    },
    {
      "name": "TC-EQU-RESP-UI-005 — new person request entry",
      "file": "artifacts/71761fab-eb14-474c-a6ac-82a690dfc683-attachment.png"
    },
    {
      "name": "TC-EQU-RESP-UI-005 - failure",
      "file": "artifacts/f0cc2c04-eebf-4275-8d85-7fa94e621ec4-attachment.png"
    },
    {
      "name": "Return HTTP",
      "content": "{\"id\":4252,\"name\":\"eqqty-f2b8c02e-excel\",\"modelId\":2373,\"modelName\":\"eqqty-f2b8c02e-excel\",\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2550\",\"serialNumber\":null,\"imagePath\":null,\"category\":{\"id\":736,\"name\":\"eqqty-f2b8c02e\"},\"status\":\"AVAILABLE\",\"state\":\"ISSUED\",\"provider\":\"GOVERNMENT\",\"storage\":{\"id\":18514,\"name\":\"eqqty-f2b8c02e-target-loc_1797506977900_T1\"},\"route\":null,\"service\":{\"id\":18517,\"name\":\"eqqty-f2b8c02e-service-A-loc_1797506979198_T1\"},\"serviceCategory\":null,\"currentAssignee\":null,\"responsiblePerson\":{\"id\":523,\"name\":\"eqqty-f2b8c02e-remote-person\"},\"nonSeries\":false,\"kitId\":null,\"kit\":null,\"hasKitDebt\":false,\"kitDebtId\":null,\"parameters\":{},\"description\":\"eqqty-f2b8c02e description\",\"assignments\":[{\"id\":8231,\"assignee\":{\"id\":522,\"name\":\"eqqty-f2b8c02e-local-person\"},\"assignedAt\":\"2026-12-17T11:29:42.080Z\",\"returnedAt\":\"2026-12-17T11:29:47.908Z\",\"assignedBy\":{\"username\":\"vector\"},\"note\":\"eqqty-f2b8c02e\"}]}"
    },
    {
      "name": "Service request cleanup",
      "content": "requests=[], services=[18517, 18518], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-f2b8c02e, locations=[18513, 18514, 18515, 18516], deleted equipment=[4252], retained retired history=[], errors=0"
    },
    {
      "name": "Temporary use HTTP",
      "content": "{\"id\":4232,\"name\":\"eqqty-f55eed92-filter-assigned\",\"modelId\":2353,\"modelName\":\"eqqty-f55eed92-filter-assigned\",\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2530\",\"serialNumber\":null,\"imagePath\":null,\"category\":{\"id\":725,\"name\":\"eqqty-f55eed92\"},\"status\":\"ASSIGNED\",\"state\":\"ASSIGNED\",\"provider\":\"GOVERNMENT\",\"storage\":{\"id\":18440,\"name\":\"eqqty-f55eed92-target-loc_1797506748039_T1\"},\"route\":null,\"service\":{\"id\":18443,\"name\":\"eqqty-f55eed92-service-A-loc_1797506749646_T1\"},\"serviceCategory\":null,\"currentAssignee\":{\"id\":500,\"name\":\"eqqty-f55eed92-local-person\"},\"responsiblePerson\":{\"id\":501,\"name\":\"eqqty-f55eed92-remote-person\"},\"nonSeries\":false,\"kitId\":null,\"kit\":null,\"hasKitDebt\":false,\"kitDebtId\":null,\"parameters\":{},\"description\":\"eqqty-f55eed92 description\",\"assignments\":[{\"id\":8177,\"assignee\":{\"id\":500,\"name\":\"eqqty-f55eed92-local-person\"},\"assignedAt\":\"2026-12-17T11:25:57.038Z\",\"returnedAt\":null,\"assignedBy\":{\"username\":\"vector\"},\"note\":\"eqqty-f55eed92\"}]}"
    },
    {
      "name": "Candidates with locations",
      "content": "{\"content\":[{\"id\":500,\"callSign\":\"eqqty-f55eed92-local-person\",\"storages\":[{\"id\":18440,\"name\":\"eqqty-f55eed92-target-loc_1797506748039_T1\"}]},{\"id\":501,\"callSign\":\"eqqty-f55eed92-remote-person\",\"storages\":[{\"id\":18441,\"name\":\"eqqty-f55eed92-control-loc_1797506748480_T1\"}]}],\"page\":{\"size\":100,\"number\":0,\"totalElements\":2,\"totalPages\":1}}"
    },
    {
      "name": "Filtered assets {responsibleId=501}",
      "content": "{\"content\":[{\"id\":4232,\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2530\",\"serialNumber\":null,\"name\":\"eqqty-f55eed92-filter-assigned\",\"category\":{\"id\":725,\"name\":\"eqqty-f55eed92\"},\"storage\":{\"id\":18440,\"name\":\"eqqty-f55eed92-target-loc_1797506748039_T1\"},\"route\":null,\"assignee\":{\"id\":500,\"name\":\"eqqty-f55eed92-local-person\"},\"responsiblePerson\":{\"id\":501,\"name\":\"eqqty-f55eed92-remote-person\"},\"status\":\"ASSIGNED\",\"state\":\"ASSIGNED\",\"group\":\"ISSUED\",\"incomplete\":false,\"kit\":null,\"kitItemName\":null,\"parts\":[]}],\"page\":{\"size\":20,\"number\":0,\"totalElements\":1,\"totalPages\":1}}"
    },
    {
      "name": "Filtered assets {assigneeId=500}",
      "content": "{\"content\":[{\"id\":4232,\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2530\",\"serialNumber\":null,\"name\":\"eqqty-f55eed92-filter-assigned\",\"category\":{\"id\":725,\"name\":\"eqqty-f55eed92\"},\"storage\":{\"id\":18440,\"name\":\"eqqty-f55eed92-target-loc_1797506748039_T1\"},\"route\":null,\"assignee\":{\"id\":500,\"name\":\"eqqty-f55eed92-local-person\"},\"responsiblePerson\":{\"id\":501,\"name\":\"eqqty-f55eed92-remote-person\"},\"status\":\"ASSIGNED\",\"state\":\"ASSIGNED\",\"group\":\"ISSUED\",\"incomplete\":false,\"kit\":null,\"kitItemName\":null,\"parts\":[]}],\"page\":{\"size\":20,\"number\":0,\"totalElements\":1,\"totalPages\":1}}"
    },
    {
      "name": "Filtered assets {noResponsible=true}",
      "content": "{\"content\":[{\"id\":4233,\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2531\",\"serialNumber\":null,\"name\":\"eqqty-f55eed92-filter-empty\",\"category\":{\"id\":725,\"name\":\"eqqty-f55eed92\"},\"storage\":{\"id\":18440,\"name\":\"eqqty-f55eed92-target-loc_1797506748039_T1\"},\"route\":null,\"assignee\":null,\"responsiblePerson\":null,\"status\":\"AVAILABLE\",\"state\":\"ISSUED\",\"group\":\"ISSUED\",\"incomplete\":false,\"kit\":null,\"kitItemName\":null,\"parts\":[]}],\"page\":{\"size\":20,\"number\":0,\"totalElements\":1,\"totalPages\":1}}"
    },
    {
      "name": "Filtered assets {unassigned=true}",
      "content": "{\"content\":[{\"id\":4233,\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2531\",\"serialNumber\":null,\"name\":\"eqqty-f55eed92-filter-empty\",\"category\":{\"id\":725,\"name\":\"eqqty-f55eed92\"},\"storage\":{\"id\":18440,\"name\":\"eqqty-f55eed92-target-loc_1797506748039_T1\"},\"route\":null,\"assignee\":null,\"responsiblePerson\":null,\"status\":\"AVAILABLE\",\"state\":\"ISSUED\",\"group\":\"ISSUED\",\"incomplete\":false,\"kit\":null,\"kitItemName\":null,\"parts\":[]}],\"page\":{\"size\":20,\"number\":0,\"totalElements\":1,\"totalPages\":1}}"
    },
    {
      "name": "Responsible HTTP",
      "content": "{\"changed\":1}"
    },
    {
      "name": "Return HTTP",
      "content": "{\"id\":4249,\"name\":\"eqqty-92b7c6c9-service-denied\",\"modelId\":2370,\"modelName\":\"eqqty-92b7c6c9-service-denied\",\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2547\",\"serialNumber\":null,\"imagePath\":null,\"category\":{\"id\":734,\"name\":\"eqqty-92b7c6c9\"},\"status\":\"AVAILABLE\",\"state\":\"ISSUED\",\"provider\":\"GOVERNMENT\",\"storage\":{\"id\":18502,\"name\":\"eqqty-92b7c6c9-target-loc_1797506914895_T1\"},\"route\":null,\"service\":{\"id\":18505,\"name\":\"eqqty-92b7c6c9-service-A-loc_1797506916220_T1\"},\"serviceCategory\":null,\"currentAssignee\":null,\"responsiblePerson\":null,\"nonSeries\":false,\"kitId\":null,\"kit\":null,\"hasKitDebt\":false,\"kitDebtId\":null,\"parameters\":{},\"description\":\"eqqty-92b7c6c9 description\",\"assignments\":[{\"id\":8219,\"assignee\":{\"id\":518,\"name\":\"eqqty-92b7c6c9-local-person\"},\"assignedAt\":\"2026-12-17T11:28:50.282Z\",\"returnedAt\":\"2026-12-17T11:28:51.772Z\",\"assignedBy\":{\"username\":\"vector\"},\"note\":\"eqqty-92b7c6c9\"}]}"
    },
    {
      "name": "Service request cleanup",
      "content": "requests=[], services=[18505, 18506], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-92b7c6c9, locations=[18501, 18502, 18503, 18504], deleted equipment=[4249], retained retired history=[], errors=0"
    },
    {
      "name": "Temporary use HTTP",
      "content": "{\"id\":4252,\"name\":\"eqqty-f2b8c02e-excel\",\"modelId\":2373,\"modelName\":\"eqqty-f2b8c02e-excel\",\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2550\",\"serialNumber\":null,\"imagePath\":null,\"category\":{\"id\":736,\"name\":\"eqqty-f2b8c02e\"},\"status\":\"ASSIGNED\",\"state\":\"ASSIGNED\",\"provider\":\"GOVERNMENT\",\"storage\":{\"id\":18514,\"name\":\"eqqty-f2b8c02e-target-loc_1797506977900_T1\"},\"route\":null,\"service\":{\"id\":18517,\"name\":\"eqqty-f2b8c02e-service-A-loc_1797506979198_T1\"},\"serviceCategory\":null,\"currentAssignee\":{\"id\":522,\"name\":\"eqqty-f2b8c02e-local-person\"},\"responsiblePerson\":{\"id\":523,\"name\":\"eqqty-f2b8c02e-remote-person\"},\"nonSeries\":false,\"kitId\":null,\"kit\":null,\"hasKitDebt\":false,\"kitDebtId\":null,\"parameters\":{},\"description\":\"eqqty-f2b8c02e description\",\"assignments\":[{\"id\":8231,\"assignee\":{\"id\":522,\"name\":\"eqqty-f2b8c02e-local-person\"},\"assignedAt\":\"2026-12-17T11:29:42.080Z\",\"returnedAt\":null,\"assignedBy\":{\"username\":\"vector\"},\"note\":\"eqqty-f2b8c02e\"}]}"
    },
    {
      "name": "TC-EQU-RESP-UI-004 — export button",
      "file": "artifacts/bd74915a-363e-4a60-b722-7d04f1c5992b-attachment.png"
    },
    {
      "name": "Downloaded service assets",
      "file": "artifacts/2ed29c65-018f-4e7e-8a1a-cffd34439de8-attachment.xlsx"
    },
    {
      "name": "Workbook headers",
      "content": "{Інв. номер=0, Найменування=1, Тип=2, Категорія=3, Серійний номер=4, Локація=5, Відповідальний=6, Статус=7, Стан=8, Комплект=9, Інв. номер комплекту=10, Роль у комплекті=11, Відповідальна особа служби=12}"
    },
    {
      "name": "TC-EQU-RESP-UI-004 - failure",
      "file": "artifacts/3448f1ee-3b00-4dac-a6d6-a2fa265e4201-attachment.png"
    },
    {
      "name": "Responsible HTTP",
      "content": "{\"changed\":1}"
    },
    {
      "name": "Temporary use HTTP",
      "content": "{\"id\":4236,\"name\":\"eqqty-2de42054-owner-free\",\"modelId\":2357,\"modelName\":\"eqqty-2de42054-owner-free\",\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2534\",\"serialNumber\":null,\"imagePath\":null,\"category\":{\"id\":727,\"name\":\"eqqty-2de42054\"},\"status\":\"ASSIGNED\",\"state\":\"ASSIGNED\",\"provider\":\"GOVERNMENT\",\"storage\":{\"id\":18456,\"name\":\"eqqty-2de42054-target-loc_1797506796458_T1\"},\"route\":null,\"service\":null,\"serviceCategory\":null,\"currentAssignee\":{\"id\":504,\"name\":\"eqqty-2de42054-local-person\"},\"responsiblePerson\":null,\"nonSeries\":false,\"kitId\":null,\"kit\":null,\"hasKitDebt\":false,\"kitDebtId\":null,\"parameters\":{},\"description\":\"eqqty-2de42054 description\",\"assignments\":[{\"id\":8194,\"assignee\":{\"id\":504,\"name\":\"eqqty-2de42054-local-person\"},\"assignedAt\":\"2026-12-17T11:27:00.771Z\",\"returnedAt\":null,\"assignedBy\":{\"username\":\"autotest-permission-10c61e41afd9\"},\"note\":\"eqqty-2de42054\"}]}"
    },
    {
      "name": "Temporary use HTTP",
      "content": "Немає доступу до цього майна"
    },
    {
      "name": "Return HTTP",
      "content": "{\"id\":4236,\"name\":\"eqqty-2de42054-owner-free\",\"modelId\":2357,\"modelName\":\"eqqty-2de42054-owner-free\",\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2534\",\"serialNumber\":null,\"imagePath\":null,\"category\":{\"id\":727,\"name\":\"eqqty-2de42054\"},\"status\":\"AVAILABLE\",\"state\":\"ISSUED\",\"provider\":\"GOVERNMENT\",\"storage\":{\"id\":18456,\"name\":\"eqqty-2de42054-target-loc_1797506796458_T1\"},\"route\":null,\"service\":null,\"serviceCategory\":null,\"currentAssignee\":null,\"responsiblePerson\":null,\"nonSeries\":false,\"kitId\":null,\"kit\":null,\"hasKitDebt\":false,\"kitDebtId\":null,\"parameters\":{},\"description\":\"eqqty-2de42054 description\",\"assignments\":[{\"id\":8194,\"assignee\":{\"id\":504,\"name\":\"eqqty-2de42054-local-person\"},\"assignedAt\":\"2026-12-17T11:27:00.771Z\",\"returnedAt\":\"2026-12-17T11:27:02.907Z\",\"assignedBy\":{\"username\":\"autotest-permission-10c61e41afd9\"},\"note\":\"eqqty-2de42054\"}]}"
    },
    {
      "name": "Responsible HTTP",
      "content": "Access Denied"
    },
    {
      "name": "TC-EQU-RESP-UI-002 — owner bulk fields",
      "file": "artifacts/a18feb0d-496b-47a4-acf9-2a351b91223e-attachment.png"
    },
    {
      "name": "TC-EQU-RESP-UI-002 - failure",
      "file": "artifacts/030269b8-56db-4287-9a90-072dc124b19d-attachment.png"
    },
    {
      "name": "Temporary use HTTP",
      "content": "Немає доступу до цього майна"
    },
    {
      "name": "Temporary use HTTP",
      "content": "{\"id\":4249,\"name\":\"eqqty-92b7c6c9-service-denied\",\"modelId\":2370,\"modelName\":\"eqqty-92b7c6c9-service-denied\",\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2547\",\"serialNumber\":null,\"imagePath\":null,\"category\":{\"id\":734,\"name\":\"eqqty-92b7c6c9\"},\"status\":\"ASSIGNED\",\"state\":\"ASSIGNED\",\"provider\":\"GOVERNMENT\",\"storage\":{\"id\":18502,\"name\":\"eqqty-92b7c6c9-target-loc_1797506914895_T1\"},\"route\":null,\"service\":{\"id\":18505,\"name\":\"eqqty-92b7c6c9-service-A-loc_1797506916220_T1\"},\"serviceCategory\":null,\"currentAssignee\":{\"id\":518,\"name\":\"eqqty-92b7c6c9-local-person\"},\"responsiblePerson\":null,\"nonSeries\":false,\"kitId\":null,\"kit\":null,\"hasKitDebt\":false,\"kitDebtId\":null,\"parameters\":{},\"description\":\"eqqty-92b7c6c9 description\",\"assignments\":[{\"id\":8219,\"assignee\":{\"id\":518,\"name\":\"eqqty-92b7c6c9-local-person\"},\"assignedAt\":\"2026-12-17T11:28:50.282Z\",\"returnedAt\":null,\"assignedBy\":{\"username\":\"vector\"},\"note\":\"eqqty-92b7c6c9\"}]}"
    },
    {
      "name": "Return HTTP",
      "content": "Немає доступу до цього майна"
    },
    {
      "name": "Temporary use HTTP",
      "content": "{\"id\":4250,\"name\":\"eqqty-bb060bc2-assigned\",\"modelId\":2371,\"modelName\":\"eqqty-bb060bc2-assigned\",\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2548\",\"serialNumber\":null,\"imagePath\":null,\"category\":{\"id\":735,\"name\":\"eqqty-bb060bc2\"},\"status\":\"ASSIGNED\",\"state\":\"ASSIGNED\",\"provider\":\"GOVERNMENT\",\"storage\":{\"id\":18508,\"name\":\"eqqty-bb060bc2-target-loc_1797506946976_T1\"},\"route\":null,\"service\":{\"id\":18511,\"name\":\"eqqty-bb060bc2-service-A-loc_1797506948536_T1\"},\"serviceCategory\":null,\"currentAssignee\":{\"id\":520,\"name\":\"eqqty-bb060bc2-local-person\"},\"responsiblePerson\":{\"id\":521,\"name\":\"eqqty-bb060bc2-remote-person\"},\"nonSeries\":false,\"kitId\":null,\"kit\":null,\"hasKitDebt\":false,\"kitDebtId\":null,\"parameters\":{},\"description\":\"eqqty-bb060bc2 description\",\"assignments\":[{\"id\":8226,\"assignee\":{\"id\":520,\"name\":\"eqqty-bb060bc2-local-person\"},\"assignedAt\":\"2026-12-17T11:29:13.596Z\",\"returnedAt\":null,\"assignedBy\":{\"username\":\"vector\"},\"note\":\"eqqty-bb060bc2\"}]}"
    },
    {
      "name": "TC-EQU-RESP-UI-003 — assignment columns",
      "file": "artifacts/55661ca7-220b-4e56-816c-6c8f1c70d457-attachment.png"
    },
    {
      "name": "TC-EQU-RESP-UI-003 - failure",
      "file": "artifacts/7b74fd51-2627-42b0-a6b5-a394bf7fceb4-attachment.png"
    },
    {
      "name": "Responsible HTTP",
      "content": "{\"changed\":1}"
    },
    {
      "name": "Return HTTP",
      "content": "{\"id\":4232,\"name\":\"eqqty-f55eed92-filter-assigned\",\"modelId\":2353,\"modelName\":\"eqqty-f55eed92-filter-assigned\",\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2530\",\"serialNumber\":null,\"imagePath\":null,\"category\":{\"id\":725,\"name\":\"eqqty-f55eed92\"},\"status\":\"AVAILABLE\",\"state\":\"ISSUED\",\"provider\":\"GOVERNMENT\",\"storage\":{\"id\":18440,\"name\":\"eqqty-f55eed92-target-loc_1797506748039_T1\"},\"route\":null,\"service\":{\"id\":18443,\"name\":\"eqqty-f55eed92-service-A-loc_1797506749646_T1\"},\"serviceCategory\":null,\"currentAssignee\":null,\"responsiblePerson\":{\"id\":501,\"name\":\"eqqty-f55eed92-remote-person\"},\"nonSeries\":false,\"kitId\":null,\"kit\":null,\"hasKitDebt\":false,\"kitDebtId\":null,\"parameters\":{},\"description\":\"eqqty-f55eed92 description\",\"assignments\":[{\"id\":8177,\"assignee\":{\"id\":500,\"name\":\"eqqty-f55eed92-local-person\"},\"assignedAt\":\"2026-12-17T11:25:57.038Z\",\"returnedAt\":\"2026-12-17T11:26:14.677Z\",\"assignedBy\":{\"username\":\"vector\"},\"note\":\"eqqty-f55eed92\"}]}"
    },
    {
      "name": "Service request cleanup",
      "content": "requests=[], services=[18443, 18444], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-f55eed92, locations=[18433, 18440, 18441, 18442], deleted equipment=[4233, 4232], retained retired history=[], errors=0"
    },
    {
      "name": "Service assets — before selected bulk edit",
      "file": "artifacts/6a591b9e-981e-453c-87f6-a2f753c57669-attachment.png"
    },
    {
      "name": "TC-EQU-RESP-UI-001 - failure",
      "file": "artifacts/db35a386-f4df-4441-ac0f-d4664f48a261-attachment.png"
    },
    {
      "name": "Responsible HTTP",
      "content": "{\"field\":null,\"messages\":[\"Майно не належить службі\"]}"
    },
    {
      "name": "Return HTTP",
      "content": "{\"id\":4246,\"name\":\"eqqty-ff915f85-lifecycle\",\"modelId\":2367,\"modelName\":\"eqqty-ff915f85-lifecycle\",\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2544\",\"serialNumber\":null,\"imagePath\":null,\"category\":{\"id\":732,\"name\":\"eqqty-ff915f85\"},\"status\":\"AVAILABLE\",\"state\":\"ISSUED\",\"provider\":\"GOVERNMENT\",\"storage\":{\"id\":18486,\"name\":\"eqqty-ff915f85-target-loc_1797506878136_T1\"},\"route\":null,\"service\":{\"id\":18489,\"name\":\"eqqty-ff915f85-service-A-loc_1797506879204_T1\"},\"serviceCategory\":null,\"currentAssignee\":null,\"responsiblePerson\":null,\"nonSeries\":false,\"kitId\":null,\"kit\":null,\"hasKitDebt\":false,\"kitDebtId\":null,\"parameters\":{},\"description\":\"eqqty-ff915f85 description\",\"assignments\":[{\"id\":8210,\"assignee\":{\"id\":514,\"name\":\"eqqty-ff915f85-local-person\"},\"assignedAt\":\"2026-12-17T11:28:03.510Z\",\"returnedAt\":\"2026-12-17T11:28:17.856Z\",\"assignedBy\":{\"username\":\"vector\"},\"note\":\"eqqty-ff915f85\"}]}"
    },
    {
      "name": "Service request cleanup",
      "content": "requests=[], services=[18489, 18490], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-ff915f85, locations=[18485, 18486, 18487, 18488], deleted equipment=[4247, 4246], retained retired history=[], errors=0"
    },
    {
      "name": "Return HTTP",
      "content": "{\"id\":4250,\"name\":\"eqqty-bb060bc2-assigned\",\"modelId\":2371,\"modelName\":\"eqqty-bb060bc2-assigned\",\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2548\",\"serialNumber\":null,\"imagePath\":null,\"category\":{\"id\":735,\"name\":\"eqqty-bb060bc2\"},\"status\":\"AVAILABLE\",\"state\":\"ISSUED\",\"provider\":\"GOVERNMENT\",\"storage\":{\"id\":18508,\"name\":\"eqqty-bb060bc2-target-loc_1797506946976_T1\"},\"route\":null,\"service\":{\"id\":18511,\"name\":\"eqqty-bb060bc2-service-A-loc_1797506948536_T1\"},\"serviceCategory\":null,\"currentAssignee\":null,\"responsiblePerson\":{\"id\":521,\"name\":\"eqqty-bb060bc2-remote-person\"},\"nonSeries\":false,\"kitId\":null,\"kit\":null,\"hasKitDebt\":false,\"kitDebtId\":null,\"parameters\":{},\"description\":\"eqqty-bb060bc2 description\",\"assignments\":[{\"id\":8226,\"assignee\":{\"id\":520,\"name\":\"eqqty-bb060bc2-local-person\"},\"assignedAt\":\"2026-12-17T11:29:13.596Z\",\"returnedAt\":\"2026-12-17T11:29:22.951Z\",\"assignedBy\":{\"username\":\"vector\"},\"note\":\"eqqty-bb060bc2\"}]}"
    },
    {
      "name": "Service request cleanup",
      "content": "requests=[], services=[18511, 18512], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-bb060bc2, locations=[18507, 18508, 18509, 18510], deleted equipment=[4251, 4250], retained retired history=[], errors=0"
    },
    {
      "name": "Service request cleanup",
      "content": "requests=[], services=[18529, 18530], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-ca542010, locations=[18525, 18526, 18527, 18528], deleted equipment=[4255, 4254], retained retired history=[], errors=0"
    },
    {
      "name": "Service request cleanup",
      "content": "requests=[], services=[18523, 18524], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-8d76146c, locations=[18519, 18520, 18521, 18522], deleted equipment=[4253], retained retired history=[], errors=0"
    },
    {
      "name": "Service request cleanup",
      "content": "requests=[], services=[18477, 18478], errors=0"
    },
    {
      "name": "Equipment quantity cleanup",
      "content": "marker=eqqty-d34865ff, locations=[18473, 18474, 18475, 18476], deleted equipment=[4243, 4242, 4241], retained retired history=[], errors=0"
    },
    {
      "name": "Temporary use HTTP",
      "content": "{\"id\":4246,\"name\":\"eqqty-ff915f85-lifecycle\",\"modelId\":2367,\"modelName\":\"eqqty-ff915f85-lifecycle\",\"kind\":\"UNIT\",\"inventoryNumber\":\"EQ-2026-2544\",\"serialNumber\":null,\"imagePath\":null,\"category\":{\"id\":732,\"name\":\"eqqty-ff915f85\"},\"status\":\"ASSIGNED\",\"state\":\"ASSIGNED\",\"provider\":\"GOVERNMENT\",\"storage\":{\"id\":18486,\"name\":\"eqqty-ff915f85-target-loc_1797506878136_T1\"},\"route\":null,\"service\":{\"id\":18489,\"name\":\"eqqty-ff915f85-service-A-loc_1797506879204_T1\"},\"serviceCategory\":null,\"currentAssignee\":{\"id\":514,\"name\":\"eqqty-ff915f85-local-person\"},\"responsiblePerson\":null,\"nonSeries\":false,\"kitId\":null,\"kit\":null,\"hasKitDebt\":false,\"kitDebtId\":null,\"parameters\":{},\"description\":\"eqqty-ff915f85 description\",\"assignments\":[{\"id\":8210,\"assignee\":{\"id\":514,\"name\":\"eqqty-ff915f85-local-person\"},\"assignedAt\":\"2026-12-17T11:28:03.510Z\",\"returnedAt\":null,\"assignedBy\":{\"username\":\"vector\"},\"note\":\"eqqty-ff915f85\"}]}"
    },
    {
      "name": "Responsible HTTP",
      "content": "{\"changed\":1}"
    },
    {
      "name": "Responsible HTTP",
      "content": "{\"changed\":1}"
    },
    {
      "name": "Responsible HTTP",
      "content": "{\"changed\":1}"
    }
  ]
}
```
