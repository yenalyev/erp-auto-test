# Фактичні результати та докази

```json
{
  "runId": "invoice-name-export-dev-20261207-r3",
  "counts": {
    "PASS": 0,
    "FAIL": 0,
    "SKIPPED": 7
  },
  "results": [
    {
      "testCaseId": "TC-INVNAME-EXP-API-002",
      "status": "SKIPPED",
      "durationMs": 0,
      "errorMessage": "Cannot invoke \"java.lang.Integer.intValue()\" because the return value of \"io.restassured.internal.common.path.ObjectConverter.convertObjectTo(Object, java.lang.Class)\" is null"
    },
    {
      "testCaseId": "TC-INVNAME-EXP-API-001",
      "status": "SKIPPED",
      "durationMs": 0,
      "errorMessage": "Cannot invoke \"java.lang.Integer.intValue()\" because the return value of \"io.restassured.internal.common.path.ObjectConverter.convertObjectTo(Object, java.lang.Class)\" is null"
    },
    {
      "testCaseId": "TC-INVNAME-EXP-API-003",
      "status": "SKIPPED",
      "durationMs": 0,
      "errorMessage": "Cannot invoke \"java.lang.Integer.intValue()\" because the return value of \"io.restassured.internal.common.path.ObjectConverter.convertObjectTo(Object, java.lang.Class)\" is null"
    },
    {
      "testCaseId": "TC-INVNAME-EXP-UI-003",
      "status": "SKIPPED",
      "durationMs": 0,
      "errorMessage": "Cannot invoke \"java.lang.Integer.intValue()\" because the return value of \"io.restassured.internal.common.path.ObjectConverter.convertObjectTo(Object, java.lang.Class)\" is null"
    },
    {
      "testCaseId": "TC-INVNAME-EXP-UI-002",
      "status": "SKIPPED",
      "durationMs": 0,
      "errorMessage": "Cannot invoke \"java.lang.Integer.intValue()\" because the return value of \"io.restassured.internal.common.path.ObjectConverter.convertObjectTo(Object, java.lang.Class)\" is null"
    },
    {
      "testCaseId": "TC-INVNAME-EXP-UI-001",
      "status": "SKIPPED",
      "durationMs": 0,
      "errorMessage": "Cannot invoke \"java.lang.Integer.intValue()\" because the return value of \"io.restassured.internal.common.path.ObjectConverter.convertObjectTo(Object, java.lang.Class)\" is null"
    },
    {
      "testCaseId": "TC-INVNAME-EXP-UI-004",
      "status": "SKIPPED",
      "durationMs": 0,
      "errorMessage": "Cannot invoke \"java.lang.Integer.intValue()\" because the return value of \"io.restassured.internal.common.path.ObjectConverter.convertObjectTo(Object, java.lang.Class)\" is null"
    }
  ],
  "configurationFailures": [
    {
      "clazz": "com.erp.tests.functional.relocation.InvoiceNameExportApiTest",
      "method": "arrangeInvoiceExport",
      "status": "FAIL",
      "error": "\n              Cannot invoke \"java.lang.Integer.intValue()\" because the return value of \"io.restassured.internal.common.path.ObjectConverter.convertObjectTo(Object, java.lang.Class)\" is null\n            "
    },
    {
      "clazz": "com.erp.tests.ui.InvoiceNameExportUiTest",
      "method": "arrangeInvoiceExport",
      "status": "FAIL",
      "error": "\n              Cannot invoke \"java.lang.Integer.intValue()\" because the return value of \"io.restassured.internal.common.path.ObjectConverter.convertObjectTo(Object, java.lang.Class)\" is null\n            "
    }
  ],
  "allure": [
    {
      "name": "[TC-INVNAME-EXP-API-003] scopedAndAnonymousExportsDoNotLeakInvoiceNames",
      "status": "skipped"
    },
    {
      "name": "[TC-INVNAME-EXP-UI-001] receivedJournalDownloadsInvoiceNames",
      "status": "skipped"
    },
    {
      "name": "[TC-INVNAME-EXP-API-001] resourceExportsKeepReceiptNamesAndBlankValues",
      "status": "skipped"
    },
    {
      "name": "arrangeInvoiceExport",
      "status": "broken"
    },
    {
      "name": "[TC-INVNAME-EXP-API-002] equipmentExportKeepsNamesPerInventoryNumber",
      "status": "skipped"
    },
    {
      "name": "arrangeInvoiceExport",
      "status": "broken"
    },
    {
      "name": "[TC-INVNAME-EXP-UI-004] renamedReceiptFieldSavesEnteredInvoiceName",
      "status": "skipped"
    },
    {
      "name": "[TC-INVNAME-EXP-UI-002] globalExportDownloadsInvoiceNames",
      "status": "skipped"
    },
    {
      "name": "[TC-INVNAME-EXP-UI-003] equipmentListDownloadsInvoiceNames",
      "status": "skipped"
    }
  ],
  "evidence": [
    {
      "label": "Owned invoice export data",
      "file": "invoice-name-export-dev-20261207-r3/Owned invoice export data-6025f94d-c849-4cae-8c75-bb27ecd379f2-attachment.txt"
    },
    {
      "label": "Cleanup invoice export",
      "file": "invoice-name-export-dev-20261207-r3/Cleanup invoice export-8d5a80c6-dd09-4a85-9c24-7ab6fc405179-attachment.txt"
    },
    {
      "label": "Equipment comments cleanup",
      "file": "invoice-name-export-dev-20261207-r3/Equipment comments cleanup-ee35cb45-dcb8-4c03-96f2-231ac75d973d-attachment.txt"
    },
    {
      "label": "TC-INVNAME-EXP-UI-001 - failure",
      "file": "invoice-name-export-dev-20261207-r3/TC-INVNAME-EXP-UI-001 - failure-1d35bb23-dc71-43d9-8a7d-53a7c7b9378c-attachment.png"
    },
    {
      "label": "TC-INVNAME-EXP-UI-004 - failure",
      "file": "invoice-name-export-dev-20261207-r3/TC-INVNAME-EXP-UI-004 - failure-9961ce7d-23b6-49d8-ab21-f0c7e5530bf8-attachment.png"
    },
    {
      "label": "Owned invoice export data",
      "file": "invoice-name-export-dev-20261207-r3/Owned invoice export data-2c1f3033-cbf0-4646-bc02-5e68ad2415b7-attachment.txt"
    },
    {
      "label": "Cleanup invoice export",
      "file": "invoice-name-export-dev-20261207-r3/Cleanup invoice export-fe91d2d5-eff4-48ba-acb6-da59c82f2bbd-attachment.txt"
    },
    {
      "label": "Equipment comments cleanup",
      "file": "invoice-name-export-dev-20261207-r3/Equipment comments cleanup-6b24024d-7604-459a-8e59-75a6bb4946cd-attachment.txt"
    },
    {
      "label": "TC-INVNAME-EXP-UI-002 - failure",
      "file": "invoice-name-export-dev-20261207-r3/TC-INVNAME-EXP-UI-002 - failure-affeccba-014a-42e2-84eb-c4e2fcecc121-attachment.png"
    },
    {
      "label": "TC-INVNAME-EXP-UI-003 - failure",
      "file": "invoice-name-export-dev-20261207-r3/TC-INVNAME-EXP-UI-003 - failure-09d555b2-fef1-4897-af38-a0930b93a9cc-attachment.png"
    }
  ]
}
```
