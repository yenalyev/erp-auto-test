# alternative-batches-dev-20261027-race

ERP dev: https://dev.cukerochka.sbs; API /server. Europe/Kyiv.

## TC-PROD-ALT-DAY-API-005 — PASS

`concurrentSameRecipeDoesNotLoseStock`

- [Concurrent production responses and overlap](alternative-batches-dev-20261027-race-evidence/91774279-351b-455c-a934-1c269c8d3403-attachment.txt)
- [Concurrent production responses and overlap](alternative-batches-dev-20261027-race-evidence/61b19e7f-0bd5-4283-9fae-166914a5d221-attachment.txt)
- [Concurrent production responses and overlap](alternative-batches-dev-20261027-race-evidence/2a1d3092-f22c-4693-bdd0-1c807d070b83-attachment.txt)

## TC-PROD-ALT-DAY-API-004 — PASS

`concurrentDifferentRecipesCannotShareBatch`

- [Concurrent production responses and overlap](alternative-batches-dev-20261027-race-evidence/d068e763-0744-4c95-8333-5cb3684353e7-attachment.txt)
- [Concurrent production responses and overlap](alternative-batches-dev-20261027-race-evidence/5619e59b-43b5-4150-8970-7b9a8861322c-attachment.txt)
- [Concurrent production responses and overlap](alternative-batches-dev-20261027-race-evidence/09299a0e-c15a-43ae-bfd9-c808e321702c-attachment.txt)

## Підсумок

{'PASS': 2}

Configuration failures: 0.

- [Alternative batch cleanup](alternative-batches-dev-20261027-race-evidence/26ebce54-c213-42b2-ac72-e4da02eb0146-attachment.txt)
## TCM import

```json
{
  "projectId": 1,
  "featureId": 118,
  "environment": "dev",
  "remoteRunId": "alternative-batches-dev-20261027-race",
  "runName": "Виготовлення за день: альтернативні групи та автоматична партія",
  "suite": "ProductionAlternativeBatchApiTest targeted concurrency -Dtest",
  "buildName": "Maven / erp-auto-test",
  "results": [
    {
      "testCaseId": "TC-PROD-ALT-DAY-API-005",
      "status": "PASS",
      "durationMs": 37623,
      "executedAt": "2026-10-27T15:57:17",
      "errorMessage": null
    },
    {
      "testCaseId": "TC-PROD-ALT-DAY-API-004",
      "status": "PASS",
      "durationMs": 37288,
      "executedAt": "2026-10-27T15:56:36",
      "errorMessage": null
    }
  ]
}
```
