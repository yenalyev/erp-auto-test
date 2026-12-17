# receipt-documents-counter-05 — фактичне виконання

TestNG: `{'ignored': '0', 'total': '1', 'passed': '1', 'failed': '0', 'skipped': '0'}`. Cases: `{'PASS': 1}`. Configuration failures: 0.

## TC-REL-DOCS-UI-001 — PASS

[TC-REL-DOCS-UI-001] formLayoutAndLongName

- [TC-REL-DOCS-UI-001 — initial form](receipt-documents-counter-05/95966d88-76b7-43b2-9696-79b1d46d6c8d-attachment.png)
- [TC-REL-DOCS-UI-001 — long filename and cash checkbox](receipt-documents-counter-05/cc6977f0-4eba-435a-90bb-1d672591c70a-attachment.png)
- [TC-REL-DOCS-UI-001 - final state](receipt-documents-counter-05/c67b9b31-b785-4fb7-a6e8-c2cdeb60de27-attachment.png)

## Cleanup та конфігурації

befores / baseTestClassSetup: **passed**

- [Owned receipt IDs](receipt-documents-counter-05/1d30c45c-4359-4ba8-8be1-37433195cdb7-attachment.md)

afters / cleanupDocuments: **passed**

- [Receipt cleanup verified](receipt-documents-counter-05/3f3f292c-9b6a-472d-bbce-08afa3bf310f-attachment.md)

```json
{
  "testng": {
    "ignored": "0",
    "total": "1",
    "passed": "1",
    "failed": "0",
    "skipped": "0"
  },
  "counts": {
    "PASS": 1
  },
  "configurationFailures": [],
  "tests": [
    {
      "testCaseId": "TC-REL-DOCS-UI-001",
      "name": "[TC-REL-DOCS-UI-001] formLayoutAndLongName",
      "status": "PASS",
      "error": "",
      "trace": "",
      "evidence": [
        "[TC-REL-DOCS-UI-001 — initial form](receipt-documents-counter-05/95966d88-76b7-43b2-9696-79b1d46d6c8d-attachment.png)",
        "[TC-REL-DOCS-UI-001 — long filename and cash checkbox](receipt-documents-counter-05/cc6977f0-4eba-435a-90bb-1d672591c70a-attachment.png)",
        "[TC-REL-DOCS-UI-001 - final state](receipt-documents-counter-05/c67b9b31-b785-4fb7-a6e8-c2cdeb60de27-attachment.png)"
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
        "[Owned receipt IDs](receipt-documents-counter-05/1d30c45c-4359-4ba8-8be1-37433195cdb7-attachment.md)"
      ]
    },
    {
      "phase": "afters",
      "name": "cleanupDocuments",
      "status": "passed",
      "error": null,
      "evidence": [
        "[Receipt cleanup verified](receipt-documents-counter-05/3f3f292c-9b6a-472d-bbce-08afa3bf310f-attachment.md)"
      ]
    }
  ]
}
```
