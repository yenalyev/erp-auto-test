# receipt-documents-dev-01 — фактичне виконання

Уточнення 2026-12-16 для `TC-REL-DOCS-UI-010`: користувач підтвердив копіювання dev-бази без файлів. Поточна класифікація — **BLOCKED середовищем**, не дефект продукту. Сирі результати нижче збережені без змін. [Перевірена корекція TCM](../../2026-12-16/receipt-documents-environment-classification-01/report.md).

TestNG: `{'ignored': '0', 'total': '19', 'passed': '12', 'failed': '7', 'skipped': '0'}`. Cases: `{'PASS': 12, 'FAIL': 7}`. Configuration failures: 0.

## TC-REL-DOCS-API-001 — PASS

[TC-REL-DOCS-API-001] fiveFilesRoundTrip

- [Receipt save result](receipt-documents-dev-01/6d5f72aa-21ab-477c-a4de-5b8c59905380-attachment.md)

## TC-REL-DOCS-API-002 — PASS

[TC-REL-DOCS-API-002] sixFilesRejectedAtomically

- [Receipt save result](receipt-documents-dev-01/60e3b495-c820-41b0-b9c0-f29f8ee5317c-attachment.md)

## TC-REL-DOCS-API-003 — PASS

[TC-REL-DOCS-API-003] sizeBoundaryAndNoPerFileLimit

- [Receipt save result](receipt-documents-dev-01/18000d8e-cd89-44c8-9c37-fb113659ff58-attachment.md)
- [Receipt save result](receipt-documents-dev-01/b030e969-786e-4a6f-b206-1bd33d797064-attachment.md)

## TC-REL-DOCS-API-004 — FAIL

[TC-REL-DOCS-API-004] editRespectsCountAndRemovals

```
TEST ERROR: очікувався неузгоджений контрактом порядок збережених файлів; виправлено порівняння за назвою/ID з точним вмістом.


Expecting actual:

  ["replacement.pdf", "акт-1.pdf", "акт-2.pdf", "акт-3.pdf", "акт-4.pdf"]

to contain exactly (and in same order):

  ["акт-1.pdf", "акт-2.pdf", "акт-3.pdf", "акт-4.pdf", "replacement.pdf"]

but there were differences at these indexes:

  - element at index 0: expected "акт-1.pdf" but was "replacement.pdf"

  - element at index 1: expected "акт-2.pdf" but was "акт-1.pdf"

  - element at index 2: expected "акт-3.pdf" but was "акт-2.pdf"

  - element at index 3: expected "акт-4.pdf" but was "акт-3.pdf"

  - element at index 4: expected "replacement.pdf" but was "акт-4.pdf"


```

- [Receipt save result](receipt-documents-dev-01/0edde0b9-e0d9-4b4b-82eb-6047642c86f4-attachment.md)
- [Receipt save result](receipt-documents-dev-01/dff4e555-6507-4ade-807f-9e46fc9f72d0-attachment.md)
- [Receipt save result](receipt-documents-dev-01/5c61c5df-857d-496b-ab32-183132d6ce6d-attachment.md)
- [Receipt save result](receipt-documents-dev-01/c2a438c8-7124-47f9-bc23-abc68f296ad3-attachment.md)

## TC-REL-DOCS-API-005 — PASS

[TC-REL-DOCS-API-005] editRespectsStoredBytes

- [Receipt save result](receipt-documents-dev-01/bae10b63-f57f-4b8c-989f-80a5145598dd-attachment.md)
- [Receipt save result](receipt-documents-dev-01/18681f22-8723-4c8d-8a7d-10e0dc53a0ca-attachment.md)
- [Receipt save result](receipt-documents-dev-01/16434215-1569-4651-98d7-278d53f4579f-attachment.md)

## TC-REL-DOCS-API-006 — PASS

[TC-REL-DOCS-API-006] fileIdsAndScopeAreIsolated

- [Receipt save result](receipt-documents-dev-01/3117c4e1-dc25-41cc-b829-df4b4b69de45-attachment.md)
- [Receipt save result](receipt-documents-dev-01/71a0a92f-07cc-4064-a955-7e14a5e94842-attachment.md)
- [Receipt save result](receipt-documents-dev-01/11b2f80f-3790-4ff1-9a84-38d60a83366d-attachment.md)

## TC-REL-DOCS-API-007 — FAIL

[TC-REL-DOCS-API-007] concurrentEditsPreserveLimit

```
TEST ERROR: очікувався неузгоджений контрактом порядок збережених файлів; виправлено порівняння за назвою/ID з точним вмістом.


Expecting actual:

  ["left.pdf", "акт-0.pdf"]

to contain exactly (and in same order):

  ["акт-0.pdf", "left.pdf"]

but there were differences at these indexes:

  - element at index 0: expected "акт-0.pdf" but was "left.pdf"

  - element at index 1: expected "left.pdf" but was "акт-0.pdf"


```

- [Receipt save result](receipt-documents-dev-01/f4a58b57-d84c-4539-8dba-4a9018aabeaa-attachment.md)
- [Receipt save result](receipt-documents-dev-01/953508fa-e8aa-4b39-86bc-59a69b4257bf-attachment.md)
- [Receipt document race](receipt-documents-dev-01/098d61a7-610b-451e-8758-a3fc13cd1f1d-attachment.md)
- [Receipt save result](receipt-documents-dev-01/f8466c84-8dec-4c68-b5db-66a71fb4b4d0-attachment.md)
- [Receipt save result](receipt-documents-dev-01/3f87b17c-a0e6-43d7-9e27-188fef5986cc-attachment.md)
- [Receipt document race](receipt-documents-dev-01/a6626436-e39d-4fee-98b4-cf0c8abd6852-attachment.md)
- [Receipt save result](receipt-documents-dev-01/a1ecb7a2-81a2-43fb-aba5-5a3dc7472ac3-attachment.md)
- [Receipt save result](receipt-documents-dev-01/1ec7eae9-38f2-4c9e-9d89-1cad6db6401f-attachment.md)
- [Receipt save result](receipt-documents-dev-01/2c3113d7-cb6d-4112-b720-c0b9a51d98d4-attachment.md)

## TC-REL-DOCS-API-008 — PASS

[TC-REL-DOCS-API-008] legacyMultipartStillDownloads

- [Receipt save result](receipt-documents-dev-01/c39912e3-7a54-421a-9f89-b27fb418dfb3-attachment.md)

## TC-REL-DOCS-API-009 — PASS

[TC-REL-DOCS-API-009] concurrentEditsPreserveTotalBytes

- [Receipt save result](receipt-documents-dev-01/dd6de3f2-219e-481d-86d8-34d96ee7cb33-attachment.md)
- [Receipt save result](receipt-documents-dev-01/ce75bc62-6638-440d-a286-f728e19e3edc-attachment.md)
- [Receipt document race](receipt-documents-dev-01/fa76ba29-be59-4e9b-bd06-09b86bfd79c6-attachment.md)
- [Persisted race files](receipt-documents-dev-01/63172c6d-b5ce-4ce8-974e-b5e50697eac4-attachment.md)
- [Receipt save result](receipt-documents-dev-01/5bd78fbd-24ab-41dc-a755-3b6f6a2c7d73-attachment.md)

## TC-REL-DOCS-UI-001 — FAIL

[TC-REL-DOCS-UI-001] formLayoutAndLongName

```


expected: "Разом: 0 з 50 МБ"

 but was: "Разом: 0 МБ з 50 МБ"
```

- [TC-REL-DOCS-UI-001 — initial form](receipt-documents-dev-01/61e33085-2bbb-4fe2-a4ac-4bf063e9fe29-attachment.png)
- [TC-REL-DOCS-UI-001 — long filename and cash checkbox](receipt-documents-dev-01/78839585-b37c-4503-adb0-3a5849ac038e-attachment.png)
- [TC-REL-DOCS-UI-001 - failure](receipt-documents-dev-01/79babdda-84cf-458d-bd98-586625a0e54d-attachment.png)

## TC-REL-DOCS-UI-002 — PASS

[TC-REL-DOCS-UI-002] sequentialSelectionsAndRemoval

- [TC-REL-DOCS-UI-002 — five selected from two choices](receipt-documents-dev-01/4b153b08-c68c-470c-a097-6f33ede35aba-attachment.png)
- [TC-REL-DOCS-UI-002 - final state](receipt-documents-dev-01/4529490f-2071-4307-8faf-9c309d4e84b9-attachment.png)

## TC-REL-DOCS-UI-003 — PASS

[TC-REL-DOCS-UI-003] dropStopsAtFive

- [TC-REL-DOCS-UI-003 — drop at limit](receipt-documents-dev-01/1452be7c-4e91-4585-b9d5-aa33d0f4a9a3-attachment.png)
- [TC-REL-DOCS-UI-003 - final state](receipt-documents-dev-01/eb391ae6-fa2e-4401-85e7-a90c56778c9f-attachment.png)

## TC-REL-DOCS-UI-004 — PASS

[TC-REL-DOCS-UI-004] unsupportedFormatIsRejected

- [TC-REL-DOCS-UI-004 — unsupported format](receipt-documents-dev-01/170d1029-2151-46ff-b937-0d8ef2350e6d-attachment.png)
- [TC-REL-DOCS-UI-004 - final state](receipt-documents-dev-01/2532ebbd-110d-4571-9578-a8bccd2170f8-attachment.png)

## TC-REL-DOCS-UI-005 — FAIL

[TC-REL-DOCS-UI-005] overflowBlocksUntilRemoved

```
TEST ERROR: прямий URL редактора не передавав React Router snapshot; виправлено на реальний клік Редагувати з журналу.
Locator expected to be enabled
Call log:
  - Locator.expect with timeout 5000ms
  - waiting for locator("internal:attr=[data-testid=\"relocation-input-submit\"]")
    9 × locator resolved to <button disabled type="submit" data-slot="button" data-size="default" data-variant="default" data-testid="relocation-input-submit" class="cursor-pointer focus-visible:border-ring focus-visible:ring-ring/50 aria-invalid:ring-destructive/20 dark:aria-invalid:ring-destructive/40 aria-invalid:border-destructive dark:aria-invalid:border-destructive/50 rounded-[5px] border border-transparent bg-clip-padding text-sm font-medium focus-visible:ring-[3px] aria-invalid:ring-[3px] [&_svg:not([class*='size-'])]:si…>Підтвердити</button>
      - unexpected value "disabled"
```

- [TC-REL-DOCS-UI-005 - failure](receipt-documents-dev-01/93baed99-04d8-4bb5-96a4-98d89bcbba8e-attachment.png)
- [Receipt save result](receipt-documents-dev-01/069ceb2f-8dd9-4606-b789-e3ba4cb542d7-attachment.md)

## TC-REL-DOCS-UI-006 — PASS

[TC-REL-DOCS-UI-006] uiCreatePersistsSupportedFormats

- [TC-REL-DOCS-UI-006 — four supported files ready](receipt-documents-dev-01/c9166ebf-59ec-4df3-aa5c-4ead6f9096bc-attachment.png)
- [TC-REL-DOCS-UI-006 - final state](receipt-documents-dev-01/ad12b464-48c5-4c45-ad37-fe78148b412a-attachment.png)

## TC-REL-DOCS-UI-007 — PASS

[TC-REL-DOCS-UI-007] singleDownloadAndEmptyState

- [TC-REL-DOCS-UI-007 — single attachment and empty row](receipt-documents-dev-01/915494f8-7bd0-46d4-a07f-880d6ca41509-attachment.png)
- [TC-REL-DOCS-UI-007 - final state](receipt-documents-dev-01/0027724d-230f-4b4b-a00c-833d19435afa-attachment.png)
- [Receipt save result](receipt-documents-dev-01/0429919b-ce5a-4bf2-aff5-91d50c325cf0-attachment.md)
- [Receipt save result](receipt-documents-dev-01/2b9f6d07-7bc7-42f1-a400-231b56e47362-attachment.md)

## TC-REL-DOCS-UI-008 — FAIL

[TC-REL-DOCS-UI-008] popupOpensAndDownloadsAll

```
TEST ERROR: вкладка спочатку about:blank до завершення async fetch; виправлено на очікування URL blob.


Expecting actual:

  "about:blank"

to start with:

  "blob:"


```

- [TC-REL-DOCS-UI-008 — documents popup](receipt-documents-dev-01/ce19b947-883a-4664-9273-dfbf56b53762-attachment.png)
- [TC-REL-DOCS-UI-008 - failure](receipt-documents-dev-01/98cc751f-4d7c-4fc9-bcf3-9c5d5e4017ef-attachment.png)
- [Receipt save result](receipt-documents-dev-01/e3dcc220-54a9-4429-aafe-99f22cab67cc-attachment.md)

## TC-REL-DOCS-UI-009 — FAIL

[TC-REL-DOCS-UI-009] uiEditAddsAndRemoves

```
TEST ERROR: прямий URL редактора не передавав React Router snapshot; виправлено на реальний клік Редагувати з журналу.
Error {
  message='Timeout 30000ms exceeded.
  name='TimeoutError
  stack='TimeoutError: Timeout 30000ms exceeded.
    at ProgressController.run (C:\Users\gigam\AppData\Local\Temp\playwright-java-4863436086774556547\package\lib\server\progress.js:75:26)
    at Frame.click (C:\Users\gigam\AppData\Local\Temp\playwright-java-4863436086774556547\package\lib\server\frames.js:1021:23)
    at FrameDispatcher.click (C:\Users\gigam\AppData\Local\Temp\playwright-java-4863436086774556547\package\lib\server\dispatchers\frameDispatcher.js:159:30)
    at FrameDispatcher._handleCommand (C:\Users\gigam\AppData\Local\Temp\playwright-java-4863436086774556547\package\lib\server\dispatchers\dispatcher.js:94:40)
    at DispatcherConnection.dispatch (C:\Users\gigam\AppData\Local\Temp\playwright-java-4863436086774556547\package\lib\server\dispatchers\dispatcher.js:361:39)
}
Call log:
-   - waiting for getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Прибрати акт-0.pdf").setExact(true))

```

- [TC-REL-DOCS-UI-009 - failure](receipt-documents-dev-01/2125dc42-09f5-4dcb-a07f-f67d70a1599f-attachment.png)
- [Receipt save result](receipt-documents-dev-01/4aa3332b-3161-4125-a391-f1eaec41af72-attachment.md)
- [Receipt save result](receipt-documents-dev-01/b2f97b78-f5a8-474c-864c-03f09167a5bb-attachment.md)

## TC-REL-DOCS-UI-010 — FAIL

[TC-REL-DOCS-UI-010] actualPreMigrationReceiptDownloads

```
DATA AVAILABILITY: справжній історичний запис 31993/file 1507 має мігровану назву в журналі, але storage download повертає 404. Наявність об’єкта до міграції невідома; причина не встановлена. Наступна перевірка обере незмінений історичний запис із доступним файлом і збереже всі probes.
[{"field":null,"messages":["Файл не знайдено"]}] 

Expecting actual:

  404

to be in:

  [200, 201]


```

- [TC-REL-DOCS-UI-010 — actual pre-V251 receipt](receipt-documents-dev-01/eba41b50-6b53-44de-b7e8-3414c8bd6c57-attachment.png)
- [TC-REL-DOCS-UI-010 - failure](receipt-documents-dev-01/16976454-7c27-4ba7-8e0c-3761408def66-attachment.png)
- [Historical receipt evidence](receipt-documents-dev-01/f432ba6c-9cfd-46ff-8e7e-1442d408cd44-attachment.md)

## Cleanup та конфігурації

befores / baseTestClassSetup: **passed**

- [Owned receipt IDs](receipt-documents-dev-01/8d9a71dd-ae30-4439-b5d0-8dbe6e68051f-attachment.md)

afters / cleanupDocuments: **passed**

- [Receipt cleanup verified](receipt-documents-dev-01/8e9bd5b9-bd98-45cd-aae6-62f9bb7bf3fe-attachment.md)

befores / prepareDocuments: **passed**

- [Owned receipt IDs](receipt-documents-dev-01/6ffe59a5-684b-4817-8311-1954e4ac54ef-attachment.md)

afters / cleanupDocuments: **passed**

- [Receipt cleanup verified](receipt-documents-dev-01/a81216f3-3f6d-47c8-a764-c54eaa9f8aad-attachment.md)

```json
{
  "testng": {
    "ignored": "0",
    "total": "19",
    "passed": "12",
    "failed": "7",
    "skipped": "0"
  },
  "counts": {
    "PASS": 12,
    "FAIL": 7
  },
  "configurationFailures": [],
  "tests": [
    {
      "testCaseId": "TC-REL-DOCS-UI-002",
      "name": "[TC-REL-DOCS-UI-002] sequentialSelectionsAndRemoval",
      "status": "PASS",
      "error": "",
      "trace": "",
      "evidence": [
        "[TC-REL-DOCS-UI-002 — five selected from two choices](receipt-documents-dev-01/4b153b08-c68c-470c-a097-6f33ede35aba-attachment.png)",
        "[TC-REL-DOCS-UI-002 - final state](receipt-documents-dev-01/4529490f-2071-4307-8faf-9c309d4e84b9-attachment.png)"
      ]
    },
    {
      "testCaseId": "TC-REL-DOCS-UI-007",
      "name": "[TC-REL-DOCS-UI-007] singleDownloadAndEmptyState",
      "status": "PASS",
      "error": "",
      "trace": "",
      "evidence": [
        "[TC-REL-DOCS-UI-007 — single attachment and empty row](receipt-documents-dev-01/915494f8-7bd0-46d4-a07f-880d6ca41509-attachment.png)",
        "[TC-REL-DOCS-UI-007 - final state](receipt-documents-dev-01/0027724d-230f-4b4b-a00c-833d19435afa-attachment.png)",
        "[Receipt save result](receipt-documents-dev-01/0429919b-ce5a-4bf2-aff5-91d50c325cf0-attachment.md)",
        "[Receipt save result](receipt-documents-dev-01/2b9f6d07-7bc7-42f1-a400-231b56e47362-attachment.md)"
      ]
    },
    {
      "testCaseId": "TC-REL-DOCS-UI-004",
      "name": "[TC-REL-DOCS-UI-004] unsupportedFormatIsRejected",
      "status": "PASS",
      "error": "",
      "trace": "",
      "evidence": [
        "[TC-REL-DOCS-UI-004 — unsupported format](receipt-documents-dev-01/170d1029-2151-46ff-b937-0d8ef2350e6d-attachment.png)",
        "[TC-REL-DOCS-UI-004 - final state](receipt-documents-dev-01/2532ebbd-110d-4571-9578-a8bccd2170f8-attachment.png)"
      ]
    },
    {
      "testCaseId": "TC-REL-DOCS-UI-006",
      "name": "[TC-REL-DOCS-UI-006] uiCreatePersistsSupportedFormats",
      "status": "PASS",
      "error": "",
      "trace": "",
      "evidence": [
        "[TC-REL-DOCS-UI-006 — four supported files ready](receipt-documents-dev-01/c9166ebf-59ec-4df3-aa5c-4ead6f9096bc-attachment.png)",
        "[TC-REL-DOCS-UI-006 - final state](receipt-documents-dev-01/ad12b464-48c5-4c45-ad37-fe78148b412a-attachment.png)"
      ]
    },
    {
      "testCaseId": "TC-REL-DOCS-API-004",
      "name": "[TC-REL-DOCS-API-004] editRespectsCountAndRemovals",
      "status": "FAIL",
      "error": "TEST ERROR: очікувався неузгоджений контрактом порядок збережених файлів; виправлено порівняння за назвою/ID з точним вмістом.\n\r\nExpecting actual:\r\n  [\"replacement.pdf\", \"акт-1.pdf\", \"акт-2.pdf\", \"акт-3.pdf\", \"акт-4.pdf\"]\r\nto contain exactly (and in same order):\r\n  [\"акт-1.pdf\", \"акт-2.pdf\", \"акт-3.pdf\", \"акт-4.pdf\", \"replacement.pdf\"]\r\nbut there were differences at these indexes:\r\n  - element at index 0: expected \"акт-1.pdf\" but was \"replacement.pdf\"\r\n  - element at index 1: expected \"акт-2.pdf\" but was \"акт-1.pdf\"\r\n  - element at index 2: expected \"акт-3.pdf\" but was \"акт-2.pdf\"\r\n  - element at index 3: expected \"акт-4.pdf\" but was \"акт-3.pdf\"\r\n  - element at index 4: expected \"replacement.pdf\" but was \"акт-4.pdf\"\r\n",
      "trace": "org.opentest4j.AssertionFailedError: \r\nExpecting actual:\r\n  [\"replacement.pdf\", \"акт-1.pdf\", \"акт-2.pdf\", \"акт-3.pdf\", \"акт-4.pdf\"]\r\nto contain exactly (and in same order):\r\n  [\"акт-1.pdf\", \"акт-2.pdf\", \"акт-3.pdf\", \"акт-4.pdf\", \"replacement.pdf\"]\r\nbut there were differences at these indexes:\r\n  - element at index 0: expected \"акт-1.pdf\" but was \"replacement.pdf\"\r\n  - element at index 1: expected \"акт-2.pdf\" but was \"акт-1.pdf\"\r\n  - element at index 2: expected \"акт-3.pdf\" but was \"акт-2.pdf\"\r\n  - element at index 3: expected \"акт-4.pdf\" but was \"акт-3.pdf\"\r\n  - element at index 4: expected \"replacement.pdf\" but was \"акт-4.pdf\"\r\n\r\n\tat com.erp.tests.functional.relocation.ReceiptDocumentsApiTest.verify(ReceiptDocumentsApiTest.java:47)\r\n\tat com.erp.tests.functional.relocation.ReceiptDocumentsApiTest.editRespectsCountAndRemovals(ReceiptDocumentsApiTest.java:80)\r\n\tat java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)\r\n\tat java.base/java.lang.reflect.Method.invoke(Method.java:580)\r\n\tat org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:686)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)\r\n\tat org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)\r\n\tat org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)\r\n\tat org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)\r\n\tat org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)\r\n\tat java.base/java.util.ArrayList.forEach(ArrayList.java:1596)\r\n\tat org.testng.TestRunner.privateRun(TestRunner.java:739)\r\n\tat org.testng.TestRunner.run(TestRunner.java:614)\r\n\tat org.testng.SuiteRunner.runTest(SuiteRunner.java:421)\r\n\tat org.testng.SuiteRunner.runSequentially(SuiteRunner.java:413)\r\n\tat org.testng.SuiteRunner.privateRun(SuiteRunner.java:373)\r\n\tat org.testng.SuiteRunner.run(SuiteRunner.java:312)\r\n\tat org.testng.SuiteRunnerWorker.runSuite(SuiteRunnerWorker.java:52)\r\n\tat org.testng.SuiteRunnerWorker.run(SuiteRunnerWorker.java:95)\r\n\tat org.testng.TestNG.runSuitesSequentially(TestNG.java:1274)\r\n\tat org.testng.TestNG.runSuitesLocally(TestNG.java:1208)\r\n\tat org.testng.TestNG.runSuites(TestNG.java:1112)\r\n\tat org.testng.TestNG.run(TestNG.java:1079)\r\n\tat org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:308)\r\n\tat org.apache.maven.surefire.testng.TestNGXmlTestSuite.execute(TestNGXmlTestSuite.java:71)\r\n\tat org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:113)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)\r\n",
      "evidence": [
        "[Receipt save result](receipt-documents-dev-01/0edde0b9-e0d9-4b4b-82eb-6047642c86f4-attachment.md)",
        "[Receipt save result](receipt-documents-dev-01/dff4e555-6507-4ade-807f-9e46fc9f72d0-attachment.md)",
        "[Receipt save result](receipt-documents-dev-01/5c61c5df-857d-496b-ab32-183132d6ce6d-attachment.md)",
        "[Receipt save result](receipt-documents-dev-01/c2a438c8-7124-47f9-bc23-abc68f296ad3-attachment.md)"
      ]
    },
    {
      "testCaseId": "TC-REL-DOCS-API-003",
      "name": "[TC-REL-DOCS-API-003] sizeBoundaryAndNoPerFileLimit",
      "status": "PASS",
      "error": "",
      "trace": "",
      "evidence": [
        "[Receipt save result](receipt-documents-dev-01/18000d8e-cd89-44c8-9c37-fb113659ff58-attachment.md)",
        "[Receipt save result](receipt-documents-dev-01/b030e969-786e-4a6f-b206-1bd33d797064-attachment.md)"
      ]
    },
    {
      "testCaseId": "TC-REL-DOCS-UI-008",
      "name": "[TC-REL-DOCS-UI-008] popupOpensAndDownloadsAll",
      "status": "FAIL",
      "error": "TEST ERROR: вкладка спочатку about:blank до завершення async fetch; виправлено на очікування URL blob.\n\r\nExpecting actual:\r\n  \"about:blank\"\r\nto start with:\r\n  \"blob:\"\r\n",
      "trace": "java.lang.AssertionError: \r\nExpecting actual:\r\n  \"about:blank\"\r\nto start with:\r\n  \"blob:\"\r\n\r\n\tat com.erp.tests.ui.ReceiptDocumentsUiTest.popupOpensAndDownloadsAll(ReceiptDocumentsUiTest.java:107)\r\n\tat java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)\r\n\tat java.base/java.lang.reflect.Method.invoke(Method.java:580)\r\n\tat org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:686)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)\r\n\tat org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)\r\n\tat org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)\r\n\tat org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)\r\n\tat org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)\r\n\tat java.base/java.util.ArrayList.forEach(ArrayList.java:1596)\r\n\tat org.testng.TestRunner.privateRun(TestRunner.java:739)\r\n\tat org.testng.TestRunner.run(TestRunner.java:614)\r\n\tat org.testng.SuiteRunner.runTest(SuiteRunner.java:421)\r\n\tat org.testng.SuiteRunner.runSequentially(SuiteRunner.java:413)\r\n\tat org.testng.SuiteRunner.privateRun(SuiteRunner.java:373)\r\n\tat org.testng.SuiteRunner.run(SuiteRunner.java:312)\r\n\tat org.testng.SuiteRunnerWorker.runSuite(SuiteRunnerWorker.java:52)\r\n\tat org.testng.SuiteRunnerWorker.run(SuiteRunnerWorker.java:95)\r\n\tat org.testng.TestNG.runSuitesSequentially(TestNG.java:1274)\r\n\tat org.testng.TestNG.runSuitesLocally(TestNG.java:1208)\r\n\tat org.testng.TestNG.runSuites(TestNG.java:1112)\r\n\tat org.testng.TestNG.run(TestNG.java:1079)\r\n\tat org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:308)\r\n\tat org.apache.maven.surefire.testng.TestNGXmlTestSuite.execute(TestNGXmlTestSuite.java:71)\r\n\tat org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:113)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)\r\n",
      "evidence": [
        "[TC-REL-DOCS-UI-008 — documents popup](receipt-documents-dev-01/ce19b947-883a-4664-9273-dfbf56b53762-attachment.png)",
        "[TC-REL-DOCS-UI-008 - failure](receipt-documents-dev-01/98cc751f-4d7c-4fc9-bcf3-9c5d5e4017ef-attachment.png)",
        "[Receipt save result](receipt-documents-dev-01/e3dcc220-54a9-4429-aafe-99f22cab67cc-attachment.md)"
      ]
    },
    {
      "testCaseId": "TC-REL-DOCS-API-006",
      "name": "[TC-REL-DOCS-API-006] fileIdsAndScopeAreIsolated",
      "status": "PASS",
      "error": "",
      "trace": "",
      "evidence": [
        "[Receipt save result](receipt-documents-dev-01/3117c4e1-dc25-41cc-b829-df4b4b69de45-attachment.md)",
        "[Receipt save result](receipt-documents-dev-01/71a0a92f-07cc-4064-a955-7e14a5e94842-attachment.md)",
        "[Receipt save result](receipt-documents-dev-01/11b2f80f-3790-4ff1-9a84-38d60a83366d-attachment.md)"
      ]
    },
    {
      "testCaseId": "TC-REL-DOCS-UI-010",
      "name": "[TC-REL-DOCS-UI-010] actualPreMigrationReceiptDownloads",
      "status": "FAIL",
      "error": "DATA AVAILABILITY: справжній історичний запис 31993/file 1507 має мігровану назву в журналі, але storage download повертає 404. Наявність об’єкта до міграції невідома; причина не встановлена. Наступна перевірка обере незмінений історичний запис із доступним файлом і збереже всі probes.\n[{\"field\":null,\"messages\":[\"Файл не знайдено\"]}] \r\nExpecting actual:\r\n  404\r\nto be in:\r\n  [200, 201]\r\n",
      "trace": "java.lang.AssertionError: [{\"field\":null,\"messages\":[\"Файл не знайдено\"]}] \r\nExpecting actual:\r\n  404\r\nto be in:\r\n  [200, 201]\r\n\r\n\tat com.erp.fixtures.ReceiptDocumentsFixture.ok(ReceiptDocumentsFixture.java:54)\r\n\tat com.erp.tests.ui.ReceiptDocumentsUiTest.actualPreMigrationReceiptDownloads(ReceiptDocumentsUiTest.java:135)\r\n\tat java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)\r\n\tat java.base/java.lang.reflect.Method.invoke(Method.java:580)\r\n\tat org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:686)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)\r\n\tat org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)\r\n\tat org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)\r\n\tat org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)\r\n\tat org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)\r\n\tat java.base/java.util.ArrayList.forEach(ArrayList.java:1596)\r\n\tat org.testng.TestRunner.privateRun(TestRunner.java:739)\r\n\tat org.testng.TestRunner.run(TestRunner.java:614)\r\n\tat org.testng.SuiteRunner.runTest(SuiteRunner.java:421)\r\n\tat org.testng.SuiteRunner.runSequentially(SuiteRunner.java:413)\r\n\tat org.testng.SuiteRunner.privateRun(SuiteRunner.java:373)\r\n\tat org.testng.SuiteRunner.run(SuiteRunner.java:312)\r\n\tat org.testng.SuiteRunnerWorker.runSuite(SuiteRunnerWorker.java:52)\r\n\tat org.testng.SuiteRunnerWorker.run(SuiteRunnerWorker.java:95)\r\n\tat org.testng.TestNG.runSuitesSequentially(TestNG.java:1274)\r\n\tat org.testng.TestNG.runSuitesLocally(TestNG.java:1208)\r\n\tat org.testng.TestNG.runSuites(TestNG.java:1112)\r\n\tat org.testng.TestNG.run(TestNG.java:1079)\r\n\tat org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:308)\r\n\tat org.apache.maven.surefire.testng.TestNGXmlTestSuite.execute(TestNGXmlTestSuite.java:71)\r\n\tat org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:113)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)\r\n",
      "evidence": [
        "[TC-REL-DOCS-UI-010 — actual pre-V251 receipt](receipt-documents-dev-01/eba41b50-6b53-44de-b7e8-3414c8bd6c57-attachment.png)",
        "[TC-REL-DOCS-UI-010 - failure](receipt-documents-dev-01/16976454-7c27-4ba7-8e0c-3761408def66-attachment.png)",
        "[Historical receipt evidence](receipt-documents-dev-01/f432ba6c-9cfd-46ff-8e7e-1442d408cd44-attachment.md)"
      ]
    },
    {
      "testCaseId": "TC-REL-DOCS-API-008",
      "name": "[TC-REL-DOCS-API-008] legacyMultipartStillDownloads",
      "status": "PASS",
      "error": "",
      "trace": "",
      "evidence": [
        "[Receipt save result](receipt-documents-dev-01/c39912e3-7a54-421a-9f89-b27fb418dfb3-attachment.md)"
      ]
    },
    {
      "testCaseId": "TC-REL-DOCS-UI-005",
      "name": "[TC-REL-DOCS-UI-005] overflowBlocksUntilRemoved",
      "status": "FAIL",
      "error": "TEST ERROR: прямий URL редактора не передавав React Router snapshot; виправлено на реальний клік Редагувати з журналу.\nLocator expected to be enabled\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for locator(\"internal:attr=[data-testid=\\\"relocation-input-submit\\\"]\")\n    9 × locator resolved to <button disabled type=\"submit\" data-slot=\"button\" data-size=\"default\" data-variant=\"default\" data-testid=\"relocation-input-submit\" class=\"cursor-pointer focus-visible:border-ring focus-visible:ring-ring/50 aria-invalid:ring-destructive/20 dark:aria-invalid:ring-destructive/40 aria-invalid:border-destructive dark:aria-invalid:border-destructive/50 rounded-[5px] border border-transparent bg-clip-padding text-sm font-medium focus-visible:ring-[3px] aria-invalid:ring-[3px] [&_svg:not([class*='size-'])]:si…>Підтвердити</button>\n      - unexpected value \"disabled\"",
      "trace": "org.opentest4j.AssertionFailedError: Locator expected to be enabled\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for locator(\"internal:attr=[data-testid=\\\"relocation-input-submit\\\"]\")\n    9 × locator resolved to <button disabled type=\"submit\" data-slot=\"button\" data-size=\"default\" data-variant=\"default\" data-testid=\"relocation-input-submit\" class=\"cursor-pointer focus-visible:border-ring focus-visible:ring-ring/50 aria-invalid:ring-destructive/20 dark:aria-invalid:ring-destructive/40 aria-invalid:border-destructive dark:aria-invalid:border-destructive/50 rounded-[5px] border border-transparent bg-clip-padding text-sm font-medium focus-visible:ring-[3px] aria-invalid:ring-[3px] [&_svg:not([class*='size-'])]:si…>Підтвердити</button>\n      - unexpected value \"disabled\"\r\n\tat com.microsoft.playwright.impl.AssertionsBase.expectImpl(AssertionsBase.java:69)\r\n\tat com.microsoft.playwright.impl.AssertionsBase.expectImpl(AssertionsBase.java:50)\r\n\tat com.microsoft.playwright.impl.LocatorAssertionsImpl.expectTrue(LocatorAssertionsImpl.java:445)\r\n\tat com.microsoft.playwright.impl.LocatorAssertionsImpl.isEnabled(LocatorAssertionsImpl.java:413)\r\n\tat com.microsoft.playwright.assertions.LocatorAssertions.isEnabled(LocatorAssertions.java:703)\r\n\tat com.erp.tests.ui.ReceiptDocumentsUiTest.overflowBlocksUntilRemoved(ReceiptDocumentsUiTest.java:72)\r\n\tat java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)\r\n\tat java.base/java.lang.reflect.Method.invoke(Method.java:580)\r\n\tat org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:686)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)\r\n\tat org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)\r\n\tat org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)\r\n\tat org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)\r\n\tat org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)\r\n\tat java.base/java.util.ArrayList.forEach(ArrayList.java:1596)\r\n\tat org.testng.TestRunner.privateRun(TestRunner.java:739)\r\n\tat org.testng.TestRunner.run(TestRunner.java:614)\r\n\tat org.testng.SuiteRunner.runTest(SuiteRunner.java:421)\r\n\tat org.testng.SuiteRunner.runSequentially(SuiteRunner.java:413)\r\n\tat org.testng.SuiteRunner.privateRun(SuiteRunner.java:373)\r\n\tat org.testng.SuiteRunner.run(SuiteRunner.java:312)\r\n\tat org.testng.SuiteRunnerWorker.runSuite(SuiteRunnerWorker.java:52)\r\n\tat org.testng.SuiteRunnerWorker.run(SuiteRunnerWorker.java:95)\r\n\tat org.testng.TestNG.runSuitesSequentially(TestNG.java:1274)\r\n\tat org.testng.TestNG.runSuitesLocally(TestNG.java:1208)\r\n\tat org.testng.TestNG.runSuites(TestNG.java:1112)\r\n\tat org.testng.TestNG.run(TestNG.java:1079)\r\n\tat org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:308)\r\n\tat org.apache.maven.surefire.testng.TestNGXmlTestSuite.execute(TestNGXmlTestSuite.java:71)\r\n\tat org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:113)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)\r\n",
      "evidence": [
        "[TC-REL-DOCS-UI-005 - failure](receipt-documents-dev-01/93baed99-04d8-4bb5-96a4-98d89bcbba8e-attachment.png)",
        "[Receipt save result](receipt-documents-dev-01/069ceb2f-8dd9-4606-b789-e3ba4cb542d7-attachment.md)"
      ]
    },
    {
      "testCaseId": "TC-REL-DOCS-API-009",
      "name": "[TC-REL-DOCS-API-009] concurrentEditsPreserveTotalBytes",
      "status": "PASS",
      "error": "",
      "trace": "",
      "evidence": [
        "[Receipt save result](receipt-documents-dev-01/dd6de3f2-219e-481d-86d8-34d96ee7cb33-attachment.md)",
        "[Receipt save result](receipt-documents-dev-01/ce75bc62-6638-440d-a286-f728e19e3edc-attachment.md)",
        "[Receipt document race](receipt-documents-dev-01/fa76ba29-be59-4e9b-bd06-09b86bfd79c6-attachment.md)",
        "[Persisted race files](receipt-documents-dev-01/63172c6d-b5ce-4ce8-974e-b5e50697eac4-attachment.md)",
        "[Receipt save result](receipt-documents-dev-01/5bd78fbd-24ab-41dc-a755-3b6f6a2c7d73-attachment.md)"
      ]
    },
    {
      "testCaseId": "TC-REL-DOCS-API-001",
      "name": "[TC-REL-DOCS-API-001] fiveFilesRoundTrip",
      "status": "PASS",
      "error": "",
      "trace": "",
      "evidence": [
        "[Receipt save result](receipt-documents-dev-01/6d5f72aa-21ab-477c-a4de-5b8c59905380-attachment.md)"
      ]
    },
    {
      "testCaseId": "TC-REL-DOCS-UI-009",
      "name": "[TC-REL-DOCS-UI-009] uiEditAddsAndRemoves",
      "status": "FAIL",
      "error": "TEST ERROR: прямий URL редактора не передавав React Router snapshot; виправлено на реальний клік Редагувати з журналу.\nError {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceeded.\n    at ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-4863436086774556547\\package\\lib\\server\\progress.js:75:26)\n    at Frame.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-4863436086774556547\\package\\lib\\server\\frames.js:1021:23)\n    at FrameDispatcher.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-4863436086774556547\\package\\lib\\server\\dispatchers\\frameDispatcher.js:159:30)\n    at FrameDispatcher._handleCommand (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-4863436086774556547\\package\\lib\\server\\dispatchers\\dispatcher.js:94:40)\n    at DispatcherConnection.dispatch (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-4863436086774556547\\package\\lib\\server\\dispatchers\\dispatcher.js:361:39)\n}\nCall log:\n-   - waiting for getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName(\"Прибрати акт-0.pdf\").setExact(true))\n",
      "trace": "com.microsoft.playwright.TimeoutError: Error {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceeded.\n    at ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-4863436086774556547\\package\\lib\\server\\progress.js:75:26)\n    at Frame.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-4863436086774556547\\package\\lib\\server\\frames.js:1021:23)\n    at FrameDispatcher.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-4863436086774556547\\package\\lib\\server\\dispatchers\\frameDispatcher.js:159:30)\n    at FrameDispatcher._handleCommand (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-4863436086774556547\\package\\lib\\server\\dispatchers\\dispatcher.js:94:40)\n    at DispatcherConnection.dispatch (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-4863436086774556547\\package\\lib\\server\\dispatchers\\dispatcher.js:361:39)\n}\nCall log:\n-   - waiting for getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName(\"Прибрати акт-0.pdf\").setExact(true))\n\r\n\tat com.microsoft.playwright.impl.WaitableResult.get(WaitableResult.java:52)\r\n\tat com.microsoft.playwright.impl.ChannelOwner.runUntil(ChannelOwner.java:132)\r\n\tat com.microsoft.playwright.impl.Connection.sendMessage(Connection.java:130)\r\n\tat com.microsoft.playwright.impl.ChannelOwner.sendMessage(ChannelOwner.java:118)\r\n\tat com.microsoft.playwright.impl.FrameImpl.clickImpl(FrameImpl.java:252)\r\n\tat com.microsoft.playwright.impl.FrameImpl.lambda$click$8(FrameImpl.java:243)\r\n\tat com.microsoft.playwright.impl.LoggingSupport.lambda$withLogging$0(LoggingSupport.java:36)\r\n\tat com.microsoft.playwright.impl.LoggingSupport.withLogging(LoggingSupport.java:47)\r\n\tat com.microsoft.playwright.impl.ChannelOwner.withLogging(ChannelOwner.java:97)\r\n\tat com.microsoft.playwright.impl.LoggingSupport.withLogging(LoggingSupport.java:35)\r\n\tat com.microsoft.playwright.impl.FrameImpl.click(FrameImpl.java:243)\r\n\tat com.microsoft.playwright.impl.LocatorImpl.click(LocatorImpl.java:175)\r\n\tat com.microsoft.playwright.Locator.click(Locator.java:2493)\r\n\tat com.erp.tests.ui.ReceiptDocumentsUiTest.uiEditAddsAndRemoves(ReceiptDocumentsUiTest.java:117)\r\n\tat java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)\r\n\tat java.base/java.lang.reflect.Method.invoke(Method.java:580)\r\n\tat org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:686)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)\r\n\tat org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)\r\n\tat org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)\r\n\tat org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)\r\n\tat org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)\r\n\tat java.base/java.util.ArrayList.forEach(ArrayList.java:1596)\r\n\tat org.testng.TestRunner.privateRun(TestRunner.java:739)\r\n\tat org.testng.TestRunner.run(TestRunner.java:614)\r\n\tat org.testng.SuiteRunner.runTest(SuiteRunner.java:421)\r\n\tat org.testng.SuiteRunner.runSequentially(SuiteRunner.java:413)\r\n\tat org.testng.SuiteRunner.privateRun(SuiteRunner.java:373)\r\n\tat org.testng.SuiteRunner.run(SuiteRunner.java:312)\r\n\tat org.testng.SuiteRunnerWorker.runSuite(SuiteRunnerWorker.java:52)\r\n\tat org.testng.SuiteRunnerWorker.run(SuiteRunnerWorker.java:95)\r\n\tat org.testng.TestNG.runSuitesSequentially(TestNG.java:1274)\r\n\tat org.testng.TestNG.runSuitesLocally(TestNG.java:1208)\r\n\tat org.testng.TestNG.runSuites(TestNG.java:1112)\r\n\tat org.testng.TestNG.run(TestNG.java:1079)\r\n\tat org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:308)\r\n\tat org.apache.maven.surefire.testng.TestNGXmlTestSuite.execute(TestNGXmlTestSuite.java:71)\r\n\tat org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:113)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)\r\nCaused by: com.microsoft.playwright.TimeoutError: Error {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n  stack='TimeoutError: Timeout 30000ms exceeded.\n    at ProgressController.run (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-4863436086774556547\\package\\lib\\server\\progress.js:75:26)\n    at Frame.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-4863436086774556547\\package\\lib\\server\\frames.js:1021:23)\n    at FrameDispatcher.click (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-4863436086774556547\\package\\lib\\server\\dispatchers\\frameDispatcher.js:159:30)\n    at FrameDispatcher._handleCommand (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-4863436086774556547\\package\\lib\\server\\dispatchers\\dispatcher.js:94:40)\n    at DispatcherConnection.dispatch (C:\\Users\\gigam\\AppData\\Local\\Temp\\playwright-java-4863436086774556547\\package\\lib\\server\\dispatchers\\dispatcher.js:361:39)\n}\nCall log:\n-   - waiting for getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName(\"Прибрати акт-0.pdf\").setExact(true))\n\r\n\tat com.microsoft.playwright.impl.Connection.dispatch(Connection.java:254)\r\n\tat com.microsoft.playwright.impl.Connection.processOneMessage(Connection.java:211)\r\n\tat com.microsoft.playwright.impl.ChannelOwner.runUntil(ChannelOwner.java:130)\r\n\t... 42 more\r\n",
      "evidence": [
        "[TC-REL-DOCS-UI-009 - failure](receipt-documents-dev-01/2125dc42-09f5-4dcb-a07f-f67d70a1599f-attachment.png)",
        "[Receipt save result](receipt-documents-dev-01/4aa3332b-3161-4125-a391-f1eaec41af72-attachment.md)",
        "[Receipt save result](receipt-documents-dev-01/b2f97b78-f5a8-474c-864c-03f09167a5bb-attachment.md)"
      ]
    },
    {
      "testCaseId": "TC-REL-DOCS-API-002",
      "name": "[TC-REL-DOCS-API-002] sixFilesRejectedAtomically",
      "status": "PASS",
      "error": "",
      "trace": "",
      "evidence": [
        "[Receipt save result](receipt-documents-dev-01/60e3b495-c820-41b0-b9c0-f29f8ee5317c-attachment.md)"
      ]
    },
    {
      "testCaseId": "TC-REL-DOCS-UI-003",
      "name": "[TC-REL-DOCS-UI-003] dropStopsAtFive",
      "status": "PASS",
      "error": "",
      "trace": "",
      "evidence": [
        "[TC-REL-DOCS-UI-003 — drop at limit](receipt-documents-dev-01/1452be7c-4e91-4585-b9d5-aa33d0f4a9a3-attachment.png)",
        "[TC-REL-DOCS-UI-003 - final state](receipt-documents-dev-01/eb391ae6-fa2e-4401-85e7-a90c56778c9f-attachment.png)"
      ]
    },
    {
      "testCaseId": "TC-REL-DOCS-API-005",
      "name": "[TC-REL-DOCS-API-005] editRespectsStoredBytes",
      "status": "PASS",
      "error": "",
      "trace": "",
      "evidence": [
        "[Receipt save result](receipt-documents-dev-01/bae10b63-f57f-4b8c-989f-80a5145598dd-attachment.md)",
        "[Receipt save result](receipt-documents-dev-01/18681f22-8723-4c8d-8a7d-10e0dc53a0ca-attachment.md)",
        "[Receipt save result](receipt-documents-dev-01/16434215-1569-4651-98d7-278d53f4579f-attachment.md)"
      ]
    },
    {
      "testCaseId": "TC-REL-DOCS-UI-001",
      "name": "[TC-REL-DOCS-UI-001] formLayoutAndLongName",
      "status": "FAIL",
      "error": "\r\nexpected: \"Разом: 0 з 50 МБ\"\r\n but was: \"Разом: 0 МБ з 50 МБ\"",
      "trace": "org.opentest4j.AssertionFailedError: \r\nexpected: \"Разом: 0 з 50 МБ\"\r\n but was: \"Разом: 0 МБ з 50 МБ\"\r\n\tat com.erp.tests.ui.ReceiptDocumentsUiTest.formLayoutAndLongName(ReceiptDocumentsUiTest.java:45)\r\n\tat java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)\r\n\tat java.base/java.lang.reflect.Method.invoke(Method.java:580)\r\n\tat org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:686)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)\r\n\tat org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)\r\n\tat org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)\r\n\tat org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)\r\n\tat org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)\r\n\tat java.base/java.util.ArrayList.forEach(ArrayList.java:1596)\r\n\tat org.testng.TestRunner.privateRun(TestRunner.java:739)\r\n\tat org.testng.TestRunner.run(TestRunner.java:614)\r\n\tat org.testng.SuiteRunner.runTest(SuiteRunner.java:421)\r\n\tat org.testng.SuiteRunner.runSequentially(SuiteRunner.java:413)\r\n\tat org.testng.SuiteRunner.privateRun(SuiteRunner.java:373)\r\n\tat org.testng.SuiteRunner.run(SuiteRunner.java:312)\r\n\tat org.testng.SuiteRunnerWorker.runSuite(SuiteRunnerWorker.java:52)\r\n\tat org.testng.SuiteRunnerWorker.run(SuiteRunnerWorker.java:95)\r\n\tat org.testng.TestNG.runSuitesSequentially(TestNG.java:1274)\r\n\tat org.testng.TestNG.runSuitesLocally(TestNG.java:1208)\r\n\tat org.testng.TestNG.runSuites(TestNG.java:1112)\r\n\tat org.testng.TestNG.run(TestNG.java:1079)\r\n\tat org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:308)\r\n\tat org.apache.maven.surefire.testng.TestNGXmlTestSuite.execute(TestNGXmlTestSuite.java:71)\r\n\tat org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:113)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)\r\n",
      "evidence": [
        "[TC-REL-DOCS-UI-001 — initial form](receipt-documents-dev-01/61e33085-2bbb-4fe2-a4ac-4bf063e9fe29-attachment.png)",
        "[TC-REL-DOCS-UI-001 — long filename and cash checkbox](receipt-documents-dev-01/78839585-b37c-4503-adb0-3a5849ac038e-attachment.png)",
        "[TC-REL-DOCS-UI-001 - failure](receipt-documents-dev-01/79babdda-84cf-458d-bd98-586625a0e54d-attachment.png)"
      ]
    },
    {
      "testCaseId": "TC-REL-DOCS-API-007",
      "name": "[TC-REL-DOCS-API-007] concurrentEditsPreserveLimit",
      "status": "FAIL",
      "error": "TEST ERROR: очікувався неузгоджений контрактом порядок збережених файлів; виправлено порівняння за назвою/ID з точним вмістом.\n\r\nExpecting actual:\r\n  [\"left.pdf\", \"акт-0.pdf\"]\r\nto contain exactly (and in same order):\r\n  [\"акт-0.pdf\", \"left.pdf\"]\r\nbut there were differences at these indexes:\r\n  - element at index 0: expected \"акт-0.pdf\" but was \"left.pdf\"\r\n  - element at index 1: expected \"left.pdf\" but was \"акт-0.pdf\"\r\n",
      "trace": "org.opentest4j.AssertionFailedError: \r\nExpecting actual:\r\n  [\"left.pdf\", \"акт-0.pdf\"]\r\nto contain exactly (and in same order):\r\n  [\"акт-0.pdf\", \"left.pdf\"]\r\nbut there were differences at these indexes:\r\n  - element at index 0: expected \"акт-0.pdf\" but was \"left.pdf\"\r\n  - element at index 1: expected \"left.pdf\" but was \"акт-0.pdf\"\r\n\r\n\tat com.erp.tests.functional.relocation.ReceiptDocumentsApiTest.concurrentEditsPreserveLimit(ReceiptDocumentsApiTest.java:119)\r\n\tat java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)\r\n\tat java.base/java.lang.reflect.Method.invoke(Method.java:580)\r\n\tat org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:686)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)\r\n\tat org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)\r\n\tat org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)\r\n\tat org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)\r\n\tat org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)\r\n\tat org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)\r\n\tat java.base/java.util.ArrayList.forEach(ArrayList.java:1596)\r\n\tat org.testng.TestRunner.privateRun(TestRunner.java:739)\r\n\tat org.testng.TestRunner.run(TestRunner.java:614)\r\n\tat org.testng.SuiteRunner.runTest(SuiteRunner.java:421)\r\n\tat org.testng.SuiteRunner.runSequentially(SuiteRunner.java:413)\r\n\tat org.testng.SuiteRunner.privateRun(SuiteRunner.java:373)\r\n\tat org.testng.SuiteRunner.run(SuiteRunner.java:312)\r\n\tat org.testng.SuiteRunnerWorker.runSuite(SuiteRunnerWorker.java:52)\r\n\tat org.testng.SuiteRunnerWorker.run(SuiteRunnerWorker.java:95)\r\n\tat org.testng.TestNG.runSuitesSequentially(TestNG.java:1274)\r\n\tat org.testng.TestNG.runSuitesLocally(TestNG.java:1208)\r\n\tat org.testng.TestNG.runSuites(TestNG.java:1112)\r\n\tat org.testng.TestNG.run(TestNG.java:1079)\r\n\tat org.apache.maven.surefire.testng.TestNGExecutor.run(TestNGExecutor.java:308)\r\n\tat org.apache.maven.surefire.testng.TestNGXmlTestSuite.execute(TestNGXmlTestSuite.java:71)\r\n\tat org.apache.maven.surefire.testng.TestNGProvider.invoke(TestNGProvider.java:113)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.runSuitesInProcess(ForkedBooter.java:385)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.execute(ForkedBooter.java:162)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.run(ForkedBooter.java:507)\r\n\tat org.apache.maven.surefire.booter.ForkedBooter.main(ForkedBooter.java:495)\r\n",
      "evidence": [
        "[Receipt save result](receipt-documents-dev-01/f4a58b57-d84c-4539-8dba-4a9018aabeaa-attachment.md)",
        "[Receipt save result](receipt-documents-dev-01/953508fa-e8aa-4b39-86bc-59a69b4257bf-attachment.md)",
        "[Receipt document race](receipt-documents-dev-01/098d61a7-610b-451e-8758-a3fc13cd1f1d-attachment.md)",
        "[Receipt save result](receipt-documents-dev-01/f8466c84-8dec-4c68-b5db-66a71fb4b4d0-attachment.md)",
        "[Receipt save result](receipt-documents-dev-01/3f87b17c-a0e6-43d7-9e27-188fef5986cc-attachment.md)",
        "[Receipt document race](receipt-documents-dev-01/a6626436-e39d-4fee-98b4-cf0c8abd6852-attachment.md)",
        "[Receipt save result](receipt-documents-dev-01/a1ecb7a2-81a2-43fb-aba5-5a3dc7472ac3-attachment.md)",
        "[Receipt save result](receipt-documents-dev-01/1ec7eae9-38f2-4c9e-9d89-1cad6db6401f-attachment.md)",
        "[Receipt save result](receipt-documents-dev-01/2c3113d7-cb6d-4112-b720-c0b9a51d98d4-attachment.md)"
      ]
    }
  ],
  "fixtures": [
    {
      "phase": "befores",
      "name": "baseTestClassSetup",
      "status": "passed",
      "error": null,
      "evidence": [
        "[Owned receipt IDs](receipt-documents-dev-01/8d9a71dd-ae30-4439-b5d0-8dbe6e68051f-attachment.md)"
      ]
    },
    {
      "phase": "afters",
      "name": "cleanupDocuments",
      "status": "passed",
      "error": null,
      "evidence": [
        "[Receipt cleanup verified](receipt-documents-dev-01/8e9bd5b9-bd98-45cd-aae6-62f9bb7bf3fe-attachment.md)"
      ]
    },
    {
      "phase": "befores",
      "name": "prepareDocuments",
      "status": "passed",
      "error": null,
      "evidence": [
        "[Owned receipt IDs](receipt-documents-dev-01/6ffe59a5-684b-4817-8311-1954e4ac54ef-attachment.md)"
      ]
    },
    {
      "phase": "afters",
      "name": "cleanupDocuments",
      "status": "passed",
      "error": null,
      "evidence": [
        "[Receipt cleanup verified](receipt-documents-dev-01/a81216f3-3f6d-47c8-a764-c54eaa9f8aad-attachment.md)"
      ]
    }
  ]
}
```
