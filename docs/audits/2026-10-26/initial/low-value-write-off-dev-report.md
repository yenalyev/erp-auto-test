# Списання ресурсів МШП — dev, 26.10.2026

Виконання: 10 PASS / 22 FAIL / 0 BLOCKED / 0 SKIP.
Кейси TCM: 9 PASS / 10 FAIL / 0 BLOCKED. Configuration/cleanup failures: 1.

Команда: `powershell -ExecutionPolicy Bypass -File scripts/run_low_value_write_off_dev.ps1`.
Каталог виконання: `target/low-value-write-off-dev-20261026`. Час Europe/Kyiv (UTC+02:00).

## Фактичні результати

- TC-MSHP-API-001: **PASS**, виконань 1.
- TC-MSHP-API-002: **PASS**, виконань 1.
- TC-MSHP-API-003: **PASS**, виконань 1.
- TC-MSHP-API-004: **FAIL**, виконань 13.

```text
parameters=[{"name": "variant", "value": "negative"}]
1 expectation failed.
Response body doesn't match expectation.
Expected: The content to match the given JSON schema.
error: object has missing required properties (["origin"])
    level: "error"
    schema: {"loadingURI":"file:/C:/Users/gigam/IdeaProjects/erp-auto-test/target/low-value-write-off-dev-20261026/test-classes/schemas/inventory/storage-item-batch-list-schema.json#","pointer":"/items"}
    instance: {"pointer":"/0"}
    domain: "validation"
    keyword: "required"
    required: ["batchUuid","origin"]
    missing: ["origin"]
error: object has missing required properties (["origin"])
    level: "error"
    schema: {"loadingURI":"file:/C:/Users/gigam/IdeaProjects/erp-auto-test/target/low-value-write-off-dev-20261026/test-classes/schemas/inventory/storage-item-batch-list-schema.json#","pointer":"/items"}
    instance: {"pointer":"/1"}
    domain: "validation"
    keyword: "required"
    required: ["batchUuid","origin"]
    missing: ["origin"]

  Actual: [{"id":53213,"amount":10.00000,"date":"2026-10-26T00:00:00Z","batchUuid":"a58401c7-50d5-4ca8-8c09-37424a5d14d1","batchNumber":"mshp-1571aaab-batch-B","isProduced":false,"techmap":null,"storage":{"id":5030,"name":"mshp-1571aaab-a-loc_1793008751261_T1"},"accResourceId":null,"accResourceName":null},{"id":53212,"amount":19.00000,"date":"2026-10-26T00:00:00Z","batchUuid":"8d2a5ced-9ae7-4eb3-b170-4b6c057ff10c","batchNumber":"mshp-1571aaab-batch-A","isProduced":false,"techmap":null,"storage":{"id":5030,"name":"mshp-1571aaab-a-loc_1793008751261_T1"},"accResourceId":null,"accResourceName":null}]


parameters=[{"name": "variant", "value": "zero"}]
1 expectation failed.
Response body doesn't match expectation.
Expected: The content to match the given JSON schema.
error: object has missing required properties (["origin"])
    level: "error"
    schema: {"loadingURI":"file:/C:/Users/gigam/IdeaProjects/erp-auto-test/target/low-value-write-off-dev-20261026/test-classes/schemas/inventory/storage-item-batch-list-schema.json#","pointer":"/items"}
    instance: {"pointer":"/0"}
    domain: "validation"
    keyword: "required"
    required: ["batchUuid","origin"]
    missing: ["origin"]
error: object has missing required properties (["origin"])
    level: "error"
    schema: {"loadingURI":"file:/C:/Users/gigam/IdeaProjects/erp-auto-test/target/low-value-write-off-dev-20261026/test-classes/schemas/inventory/storage-item-batch-list-schema.json#","pointer":"/items"}
    instance: {"pointer":"/1"}
    domain: "validation"
    keyword: "required"
    required: ["batchUuid","origin"]
    missing: ["origin"]

  Actual: [{"id":53213,"amount":10.00000,"date":"2026-10-26T00:00:00Z","batchUuid":"a58401c7-50d5-4ca8-8c09-37424a5d14d1","batchNumber":"mshp-1571aaab-batch-B","isProduced":false,"techmap":null,"storage":{"id":5030,"name":"mshp-1571aaab-a-loc_1793008751261_T1"},"accResourceId":null,"accResourceName":null},{"id":53212,"amount":19.00000,"date":"2026-10-26T00:00:00Z","batchUuid":"8d2a5ced-9ae7-4eb3-b170-4b6c057ff10c","batchNumber":"mshp-1571aaab-batch-A","isProduced":false,"techmap":null,"storage":{"id":5030,"name":"mshp-1571aaab-a-loc_1793008751261_T1"},"accResourceId":null,"accResourceName":null}]


parameters=[{"name": "variant", "value": "longComment"}]
1 expectation failed.
Response body doesn't match expectation.
Expected: The content to match the given JSON schema.
error: object has missing required properties (["origin"])
    level: "error"
    schema: {"loadingURI":"file:/C:/Users/gigam/IdeaProjects/erp-auto-test/target/low-value-write-off-dev-20261026/test-classes/schemas/inventory/storage-item-batch-list-schema.json#","pointer":"/items"}
    instance: {"pointer":"/0"}
    domain: "validation"
    keyword: "required"
    required: ["batchUuid","origin"]
    missing: ["origin"]
error: object has missing required properties (["origin"])
    level: "error"
    schema: {"loadingURI":"file:/C:/Users/gigam/IdeaProjects/erp-auto-test/target/low-value-write-off-dev-20261026/test-classes/schemas/inventory/storage-item-batch-list-schema.json#","pointer":"/items"}
    instance: {"pointer":"/1"}
    domain: "validation"
    keyword: "required"
    required: ["batchUuid","origin"]
    missing: ["origin"]

  Actual: [{"id":53213,"amount":10.00000,"date":"2026-10-26T00:00:00Z","batchUuid":"a58401c7-50d5-4ca8-8c09-37424a5d14d1","batchNumber":"mshp-1571aaab-batch-B","isProduced":false,"techmap":null,"storage":{"id":5030,"name":"mshp-1571aaab-a-loc_1793008751261_T1"},"accResourceId":null,"accResourceName":null},{"id":53212,"amount":19.00000,"date":"2026-10-26T00:00:00Z","batchUuid":"8d2a5ced-9ae7-4eb3-b170-4b6c057ff10c","batchNumber":"mshp-1571aaab-batch-A","isProduced":false,"techmap":null,"storage":{"id":5030,"name":"mshp-1571aaab-a-loc_1793008751261_T1"},"accResourceId":null,"accResourceName":null}]


parameters=[{"name": "variant", "value": "tomorrow"}]
1 expectation failed.
Response body doesn't match expectation.
Expected: The content to match the given JSON schema.
error: object has missing required properties (["origin"])
    level: "error"
    schema: {"loadingURI":"file:/C:/Users/gigam/IdeaProjects/erp-auto-test/target/low-value-write-off-dev-20261026/test-classes/schemas/inventory/storage-item-batch-list-schema.json#","pointer":"/items"}
    instance: {"pointer":"/0"}
    domain: "validation"
    keyword: "required"
    required: ["batchUuid","origin"]
    missing: ["origin"]
error: object has missing required properties (["origin"])
    level: "error"
    schema: {"loadingURI":"file:/C:/Users/gigam/IdeaProjects/erp-auto-test/target/low-value-write-off-dev-20261026/test-classes/schemas/inventory/storage-item-batch-list-schema.json#","pointer":"/items"}
    instance: {"pointer":"/1"}
    domain: "validation"
    keyword: "required"
    required: ["batchUuid","origin"]
    missing: ["origin"]

  Actual: [{"id":53213,"amount":10.00000,"date":"2026-10-26T00:00:00Z","batchUuid":"a58401c7-50d5-4ca8-8c09-37424a5d14d1","batchNumber":"mshp-1571aaab-batch-B","isProduced":false,"techmap":null,"storage":{"id":5030,"name":"mshp-1571aaab-a-loc_1793008751261_T1"},"accResourceId":null,"accResourceName":null},{"id":53212,"amount":19.00000,"date":"2026-10-26T00:00:00Z","batchUuid":"8d2a5ced-9ae7-4eb3-b170-4b6c057ff10c","batchNumber":"mshp-1571aaab-batch-A","isProduced":false,"techmap":null,"storage":{"id":5030,"name":"mshp-1571aaab-a-loc_1793008751261_T1"},"accResourceId":null,"accResourceName":null}]


parameters=[{"name": "variant", "value": "absent"}]
1 expectation failed.
Response body doesn't match expectation.
Expected: The content to match the given JSON schema.
error: object has missing required properties (["origin"])
    level: "error"
    schema: {"loadingURI":"file:/C:/Users/gigam/IdeaProjects/erp-auto-test/target/low-value-write-off-dev-20261026/test-classes/schemas/inventory/storage-item-batch-list-schema.json#","pointer":"/items"}
    instance: {"pointer":"/0"}
    domain: "validation"
    keyword: "required"
    required: ["batchUuid","origin"]
    missing: ["origin"]
error: object has missing required properties (["origin"])
    level: "error"
    schema: {"loadingURI":"file:/C:/Users/gigam/IdeaProjects/erp-auto-test/target/low-value-write-off-dev-20261026/test-classes/schemas/inventory/storage-item-batch-list-schema.json#","pointer":"/items"}
    instance: {"pointer":"/1"}
    domain: "validation"
    keyword: "required"
    required: ["batchUuid","origin"]
    missing: ["origin"]

  Actual: [{"id":53213,"amount":10.00000,"date":"2026-10-26T00:00:00Z","batchUuid":"a58401c7-50d5-4ca8-8c09-37424a5d14d1","batchNumber":"mshp-1571aaab-batch-B","isProduced":false,"techmap":null,"storage":{"id":5030,"name":"mshp-1571aaab-a-loc_1793008751261_T1"},"accResourceId":null,"accResourceName":null},{"id":53212,"amount":19.00000,"date":"2026-10-26T00:00:00Z","batchUuid":"8d2a5ced-9ae7-4eb3-b170-4b6c057ff10c","batchNumber":"mshp-1571aaab-batch-A","isProduced":false,"techmap":null,"storage":{"id":5030,"name":"mshp-1571aaab-a-loc_1793008751261_T1"},"accResourceId":null,"accResourceName":null}]


parameters=[{"name": "variant", "value": "missingAmount"}]
1 expectation failed.
Response body doesn't match expectation.
Expected: The content to match the given JSON schema.
error: object has missing required properties (["origin"])
    level: "error"
    schema: {"loadingURI":"file:/C:/Users/gigam/IdeaProjects/erp-auto-test/target/low-value-write-off-dev-20261026/test-classes/schemas/inventory/storage-item-batch-list-schema.json#","pointer":"/items"}
    instance: {"pointer":"/0"}
    domain: "validation"
    keyword: "required"
    required: ["batchUuid","origin"]
    missing: ["origin"]
error: object has missing required properties (["origin"])
    level: "error"
    schema: {"loadingURI":"file:/C:/Users/gigam/IdeaProjects/erp-auto-test/target/low-value-write-off-dev-20261026/test-classes/schemas/inventory/storage-item-batch-list-schema.json#","pointer":"/items"}
    instance: {"pointer":"/1"}
    domain: "validation"
    keyword: "required"
    required: ["batchUuid","origin"]
    missing: ["origin"]

  Actual: [{"id":53213,"amount":10.00000,"date":"2026-10-26T00:00:00Z","batchUuid":"a58401c7-50d5-4ca8-8c09-37424a5d14d1","batchNumber":"mshp-1571aaab-batch-B","isProduced":false,"techmap":null,"storage":{"id":5030,"name":"mshp-1571aaab-a-loc_1793008751261_T1"},"accResourceId":null,"accResourceName":null},{"id":53212,"amount":19.00000,"date":"2026-10-26T00:00:00Z","batchUuid":"8d2a5ced-9ae7-4eb3-b170-4b6c057ff10c","batchNumber":"mshp-1571aaab-batch-A","isProduced":false,"techmap":null,"storage":{"id":5030,"name":"mshp-1571aaab-a-loc_1793008751261_T1"},"accResourceId":null,"accResourceName":null}]


parameters=[{"name": "variant", "value": "external"}]
1 expectation failed.
Response body doesn't match expectation.
Expected: The content to match the given JSON schema.
error: object has missing required properties (["origin"])
    level: "error"
    schema: {"loadingURI":"file:/C:/Users/gigam/IdeaProjects/erp-auto-test/target/low-value-write-off-dev-20261026/test-classes/schemas/inventory/storage-item-batch-list-schema.json#","pointer":"/items"}
    instance: {"pointer":"/0"}
    domain: "validation"
    keyword: "required"
    required: ["batchUuid","origin"]
    missing: ["origin"]
error: object has missing required properties (["origin"])
    level: "error"
    schema: {"loadingURI":"file:/C:/Users/gigam/IdeaProjects/erp-auto-test/target/low-value-write-off-dev-20261026/test-classes/schemas/inventory/storage-item-batch-list-schema.json#","pointer":"/items"}
    instance: {"pointer":"/1"}
    domain: "validation"
    keyword: "required"
    required: ["batchUuid","origin"]
    missing: ["origin"]

  Actual: [{"id":53213,"amount":10.00000,"date":"2026-10-26T00:00:00Z","batchUuid":"a58401c7-50d5-4ca8-8c09-37424a5d14d1","batchNumber":"mshp-1571aaab-batch-B","isProduced":false,"techmap":null,"storage":{"id":5030,"name":"mshp-1571aaab-a-loc_1793008751261_T1"},"accResourceId":null,"accResourceName":null},{"id":53212,"amount":19.00000,"date":"2026-10-26T00:00:00Z","batchUuid":"8d2a5ced-9ae7-4eb3-b170-4b6c057ff10c","batchNumber":"mshp-1571aaab-batch-A","isProduced":false,"techmap":null,"storage":{"id":5030,"name":"mshp-1571aaab-a-loc_1793008751261_T1"},"accResourceId":null,"accResourceName":null}]


parameters=[{"name": "variant", "value": "regular"}]
1 expectation failed.
Response body doesn't match expectation.
Expected: The content to match the given JSON schema.
error: object has missing required properties (["origin"])
    level: "error"
    schema: {"loadingURI":"file:/C:/Users/gigam/IdeaProjects/erp-auto-test/target/low-value-write-off-dev-20261026/test-classes/schemas/inventory/storage-item-batch-list-schema.json#","pointer":"/items"}
    instance: {"pointer":"/0"}
    domain: "validation"
    keyword: "required"
    required: ["batchUuid","origin"]
    missing: ["origin"]
error: object has missing required properties (["origin"])
    level: "error"
    schema: {"loadingURI":"file:/C:/Users/gigam/IdeaProjects/erp-auto-test/target/low-value-write-off-dev-20261026/test-classes/schemas/inventory/storage-item-batch-list-schema.json#","pointer":"/items"}
    instance: {"pointer":"/1"}
    domain: "validation"
    keyword: "required"
    required: ["batchUuid","origin"]
    missing: ["origin"]

  Actual: [{"id":53213,"amount":10.00000,"date":"2026-10-26T00:00:00Z","batchUuid":"a58401c7-50d5-4ca8-8c09-37424a5d14d1","batchNumber":"mshp-1571aaab-batch-B","isProduced":false,"techmap":null,"storage":{"id":5030,"name":"mshp-1571aaab-a-loc_1793008751261_T1"},"accResourceId":null,"accResourceName":null},{"id":53212,"amount":19.00000,"date":"2026-10-26T00:00:00Z","batchUuid":"8d2a5ced-9ae7-4eb3-b170-4b6c057ff10c","batchNumber":"mshp-1571aaab-batch-A","isProduced":false,"techmap":null,"storage":{"id":5030,"name":"mshp-1571aaab-a-loc_1793008751261_T1"},"accResourceId":null,"accResourceName":null}]


parameters=[{"name": "variant", "value": "overStock"}]
1 expectation failed.
Response body doesn't match expectation.
Expected: The content to match the given JSON schema.
error: object has missing required properties (["origin"])
    level: "error"
    schema: {"loadingURI":"file:/C:/Users/gigam/IdeaProjects/erp-auto-test/target/low-value-write-off-dev-20261026/test-classes/schemas/inventory/storage-item-batch-list-schema.json#","pointer":"/items"}
    instance: {"pointer":"/0"}
    domain: "validation"
    keyword: "required"
    required: ["batchUuid","origin"]
    missing: ["origin"]
error: object has missing required properties (["origin"])
    level: "error"
    schema: {"loadingURI":"file:/C:/Users/gigam/IdeaProjects/erp-auto-test/target/low-value-write-off-dev-20261026/test-classes/schemas/inventory/storage-item-batch-list-schema.json#","pointer":"/items"}
    instance: {"pointer":"/1"}
    domain: "validation"
    keyword: "required"
    required: ["batchUuid","origin"]
    missing: ["origin"]

  Actual: [{"id":53213,"amount":10.00000,"date":"2026-10-26T00:00:00Z","batchUuid":"a58401c7-50d5-4ca8-8c09-37424a5d14d1","batchNumber":"mshp-1571aaab-batch-B","isProduced":false,"techmap":null,"storage":{"id":5030,"name":"mshp-1571aaab-a-loc_1793008751261_T1"},"accResourceId":null,"accResourceName":null},{"id":53212,"amount":19.00000,"date":"2026-10-26T00:00:00Z","batchUuid":"8d2a5ced-9ae7-4eb3-b170-4b6c057ff10c","batchNumber":"mshp-1571aaab-batch-A","isProduced":false,"techmap":null,"storage":{"id":5030,"name":"mshp-1571aaab-a-loc_1793008751261_T1"},"accResourceId":null,"accResourceName":null}]


parameters=[{"name": "variant", "value": "unknownBatch"}]
1 expectation failed.
Response body doesn't match expectation.
Expected: The content to match the given JSON schema.
error: object has missing required properties (["origin"])
    level: "error"
    schema: {"loadingURI":"file:/C:/Users/gigam/IdeaProjects/erp-auto-test/target/low-value-write-off-dev-20261026/test-classes/schemas/inventory/storage-item-batch-list-schema.json#","pointer":"/items"}
    instance: {"pointer":"/0"}
    domain: "validation"
    keyword: "required"
    required: ["batchUuid","origin"]
    missing: ["origin"]
error: object has missing required properties (["origin"])
    level: "error"
    schema: {"loadingURI":"file:/C:/Users/gigam/IdeaProjects/erp-auto-test/target/low-value-write-off-dev-20261026/test-classes/schemas/inventory/storage-item-batch-list-schema.json#","pointer":"/items"}
    instance: {"pointer":"/1"}
    domain: "validation"
    keyword: "required"
    required: ["batchUuid","origin"]
    missing: ["origin"]

  Actual: [{"id":53213,"amount":10.00000,"date":"2026-10-26T00:00:00Z","batchUuid":"a58401c7-50d5-4ca8-8c09-37424a5d14d1","batchNumber":"mshp-1571aaab-batch-B","isProduced":false,"techmap":null,"storage":{"id":5030,"name":"mshp-1571aaab-a-loc_1793008751261_T1"},"accResourceId":null,"accResourceName":null},{"id":53212,"amount":19.00000,"date":"2026-10-26T00:00:00Z","batchUuid":"8d2a5ced-9ae7-4eb3-b170-4b6c057ff10c","batchNumber":"mshp-1571aaab-batch-A","isProduced":false,"techmap":null,"storage":{"id":5030,"name":"mshp-1571aaab-a-loc_1793008751261_T1"},"accResourceId":null,"accResourceName":null}]


parameters=[{"name": "variant", "value": "empty"}]
1 expectation failed.
Response body doesn't match expectation.
Expected: The content to match the given JSON schema.
error: object has missing required properties (["origin"])
    level: "error"
    schema: {"loadingURI":"file:/C:/Users/gigam/IdeaProjects/erp-auto-test/target/low-value-write-off-dev-20261026/test-classes/schemas/inventory/storage-item-batch-list-schema.json#","pointer":"/items"}
    instance: {"pointer":"/0"}
    domain: "validation"
    keyword: "required"
    required: ["batchUuid","origin"]
    missing: ["origin"]
error: object has missing required properties (["origin"])
    level: "error"
    schema: {"loadingURI":"file:/C:/Users/gigam/IdeaProjects/erp-auto-test/target/low-value-write-off-dev-20261026/test-classes/schemas/inventory/storage-item-batch-list-schema.json#","pointer":"/items"}
    instance: {"pointer":"/1"}
    domain: "validation"
    keyword: "required"
    required: ["batchUuid","origin"]
    missing: ["origin"]

  Actual: [{"id":53213,"amount":10.00000,"date":"2026-10-26T00:00:00Z","batchUuid":"a58401c7-50d5-4ca8-8c09-37424a5d14d1","batchNumber":"mshp-1571aaab-batch-B","isProduced":false,"techmap":null,"storage":{"id":5030,"name":"mshp-1571aaab-a-loc_1793008751261_T1"},"accResourceId":null,"accResourceName":null},{"id":53212,"amount":19.00000,"date":"2026-10-26T00:00:00Z","batchUuid":"8d2a5ced-9ae7-4eb3-b170-4b6c057ff10c","batchNumber":"mshp-1571aaab-batch-A","isProduced":false,"techmap":null,"storage":{"id":5030,"name":"mshp-1571aaab-a-loc_1793008751261_T1"},"accResourceId":null,"accResourceName":null}]


parameters=[{"name": "variant", "value": "duplicate"}]
1 expectation failed.
Response body doesn't match expectation.
Expected: The content to match the given JSON schema.
error: object has missing required properties (["origin"])
    level: "error"
    schema: {"loadingURI":"file:/C:/Users/gigam/IdeaProjects/erp-auto-test/target/low-value-write-off-dev-20261026/test-classes/schemas/inventory/storage-item-batch-list-schema.json#","pointer":"/items"}
    instance: {"pointer":"/0"}
    domain: "validation"
    keyword: "required"
    required: ["batchUuid","origin"]
    missing: ["origin"]
error: object has missing required properties (["origin"])
    level: "error"
    schema: {"loadingURI":"file:/C:/Users/gigam/IdeaProjects/erp-auto-test/target/low-value-write-off-dev-20261026/test-classes/schemas/inventory/storage-item-batch-list-schema.json#","pointer":"/items"}
    instance: {"pointer":"/1"}
    domain: "validation"
    keyword: "required"
    required: ["batchUuid","origin"]
    missing: ["origin"]

  Actual: [{"id":53213,"amount":10.00000,"date":"2026-10-26T00:00:00Z","batchUuid":"a58401c7-50d5-4ca8-8c09-37424a5d14d1","batchNumber":"mshp-1571aaab-batch-B","isProduced":false,"techmap":null,"storage":{"id":5030,"name":"mshp-1571aaab-a-loc_1793008751261_T1"},"accResourceId":null,"accResourceName":null},{"id":53212,"amount":19.00000,"date":"2026-10-26T00:00:00Z","batchUuid":"8d2a5ced-9ae7-4eb3-b170-4b6c057ff10c","batchNumber":"mshp-1571aaab-batch-A","isProduced":false,"techmap":null,"storage":{"id":5030,"name":"mshp-1571aaab-a-loc_1793008751261_T1"},"accResourceId":null,"accResourceName":null}]


parameters=[{"name": "variant", "value": "yesterday"}]
1 expectation failed.
Response body doesn't match expectation.
Expected: The content to match the given JSON schema.
error: object has missing required properties (["origin"])
    level: "error"
    schema: {"loadingURI":"file:/C:/Users/gigam/IdeaProjects/erp-auto-test/target/low-value-write-off-dev-20261026/test-classes/schemas/inventory/storage-item-batch-list-schema.json#","pointer":"/items"}
    instance: {"pointer":"/0"}
    domain: "validation"
    keyword: "required"
    required: ["batchUuid","origin"]
    missing: ["origin"]
error: object has missing required properties (["origin"])
    level: "error"
    schema: {"loadingURI":"file:/C:/Users/gigam/IdeaProjects/erp-auto-test/target/low-value-write-off-dev-20261026/test-classes/schemas/inventory/storage-item-batch-list-schema.json#","pointer":"/items"}
    instance: {"pointer":"/1"}
    domain: "validation"
    keyword: "required"
    required: ["batchUuid","origin"]
    missing: ["origin"]

  Actual: [{"id":53213,"amount":10.00000,"date":"2026-10-26T00:00:00Z","batchUuid":"a58401c7-50d5-4ca8-8c09-37424a5d14d1","batchNumber":"mshp-1571aaab-batch-B","isProduced":false,"techmap":null,"storage":{"id":5030,"name":"mshp-1571aaab-a-loc_1793008751261_T1"},"accResourceId":null,"accResourceName":null},{"id":53212,"amount":19.00000,"date":"2026-10-26T00:00:00Z","batchUuid":"8d2a5ced-9ae7-4eb3-b170-4b6c057ff10c","batchNumber":"mshp-1571aaab-batch-A","isProduced":false,"techmap":null,"storage":{"id":5030,"name":"mshp-1571aaab-a-loc_1793008751261_T1"},"accResourceId":null,"accResourceName":null}]

```

- TC-MSHP-API-005: **FAIL**, виконань 1.

```text
parameters=[]
1 expectation failed.
Response body doesn't match expectation.
Expected: The content to match the given JSON schema.
error: object has missing required properties (["origin"])
    level: "error"
    schema: {"loadingURI":"file:/C:/Users/gigam/IdeaProjects/erp-auto-test/target/low-value-write-off-dev-20261026/test-classes/schemas/inventory/storage-item-batch-list-schema.json#","pointer":"/items"}
    instance: {"pointer":"/0"}
    domain: "validation"
    keyword: "required"
    required: ["batchUuid","origin"]
    missing: ["origin"]
error: object has missing required properties (["origin"])
    level: "error"
    schema: {"loadingURI":"file:/C:/Users/gigam/IdeaProjects/erp-auto-test/target/low-value-write-off-dev-20261026/test-classes/schemas/inventory/storage-item-batch-list-schema.json#","pointer":"/items"}
    instance: {"pointer":"/1"}
    domain: "validation"
    keyword: "required"
    required: ["batchUuid","origin"]
    missing: ["origin"]

  Actual: [{"id":53213,"amount":10.00000,"date":"2026-10-26T00:00:00Z","batchUuid":"a58401c7-50d5-4ca8-8c09-37424a5d14d1","batchNumber":"mshp-1571aaab-batch-B","isProduced":false,"techmap":null,"storage":{"id":5030,"name":"mshp-1571aaab-a-loc_1793008751261_T1"},"accResourceId":null,"accResourceName":null},{"id":53212,"amount":19.00000,"date":"2026-10-26T00:00:00Z","batchUuid":"8d2a5ced-9ae7-4eb3-b170-4b6c057ff10c","batchNumber":"mshp-1571aaab-batch-A","isProduced":false,"techmap":null,"storage":{"id":5030,"name":"mshp-1571aaab-a-loc_1793008751261_T1"},"accResourceId":null,"accResourceName":null}]

```

- TC-MSHP-API-006: **FAIL**, виконань 1.

```text
parameters=[]

expected: "mshp-1571aaab списання"
 but was: "Списання малоцінних ресурсів #6"
```

- TC-MSHP-API-007: **FAIL**, виконань 1.

```text
parameters=[]
[List: Something went wrong] 
expected: 200
 but was: 500
```

- TC-MSHP-API-008: **FAIL**, виконань 1.

```text
parameters=[]

expected: 200
 but was: 500
```

- TC-MSHP-API-009: **PASS**, виконань 1.
- TC-MSHP-UI-001: **PASS**, виконань 1.
- TC-MSHP-UI-002: **FAIL**, виконань 1.

```text
parameters=[{"name": "URL", "value": "https://dev.cukerochka.sbs/resources/update/5650"}]
Locator expected to be visible
Call log:
  - Locator.expect with timeout 5000ms
  - waiting for getByText("МШП (малоцінні та швидкозношувані предмети) - засоби, що використовують у процесі виробництва продукції і підпадають під списання", new Page.GetByTextOptions().setExact(true))
```

- TC-MSHP-UI-003: **PASS**, виконань 1.
- TC-MSHP-UI-004: **FAIL**, виконань 1.

```text
parameters=[]
Locator expected to be visible
Call log:
  - Locator.expect with timeout 5000ms
  - waiting for getByRole(AriaRole.CHECKBOX, new Page.GetByRoleOptions().setName("МШП").setExact(true))
```

- TC-MSHP-UI-005: **FAIL**, виконань 1.

```text
parameters=[]
Locator expected to have value matching regex: \Qmshp-1571aaab-cloth_1793008755533_T1\E.*
Received: mshp-1571aaab-cloth_1793008755533_T1 - доступно: 15шт

Call log:
  - Locator.expect with timeout 5000ms
  - waiting for getByPlaceholder("Оберіть ресурс...").last()
    9 × locator resolved to <input type="text" role="combobox" autocorrect="off" autocomplete="off" spellcheck="false" id="base-ui-_r_2a_" autocapitalize="none" aria-expanded="false" aria-haspopup="listbox" aria-autocomplete="list" data-slot="input-group-control" placeholder="Оберіть ресурс..." value="mshp-1571aaab-cloth_1793008755533_T1 - доступно: 15шт" class="w-full min-w-0 h-8 px-2.5 py-1 outline-none border-input text-base md:text-sm transition-colors focus-visible:border-ring focus-visible:ring-ring/50 aria-invalid:ring-d…/>
      - unexpected value "mshp-1571aaab-cloth_1793008755533_T1 - доступно: 15шт"
```

- TC-MSHP-UI-006: **FAIL**, виконань 1.

```text
parameters=[]
Locator expected to have value matching regex: \Qmshp-1571aaab-cloth_1793008755533_T1\E.*
Received: mshp-1571aaab-cloth_1793008755533_T1 - доступно: 15шт

Call log:
  - Locator.expect with timeout 5000ms
  - waiting for getByPlaceholder("Оберіть ресурс...").last()
    9 × locator resolved to <input type="text" role="combobox" autocorrect="off" autocomplete="off" spellcheck="false" id="base-ui-_r_19_" autocapitalize="none" aria-expanded="false" aria-haspopup="listbox" aria-autocomplete="list" data-slot="input-group-control" placeholder="Оберіть ресурс..." value="mshp-1571aaab-cloth_1793008755533_T1 - доступно: 15шт" class="w-full min-w-0 h-8 px-2.5 py-1 outline-none border-input text-base md:text-sm transition-colors focus-visible:border-ring focus-visible:ring-ring/50 aria-invalid:ring-d…/>
      - unexpected value "mshp-1571aaab-cloth_1793008755533_T1 - доступно: 15шт"
```

- TC-MSHP-UI-007: **FAIL**, виконань 1.

```text
parameters=[]
Locator expected to have value matching regex: \Qmshp-1571aaab-cloth_1793008755533_T1\E.*
Received: mshp-1571aaab-cloth_1793008755533_T1 - доступно: 15шт

Call log:
  - Locator.expect with timeout 5000ms
  - waiting for getByPlaceholder("Оберіть ресурс...").last()
    9 × locator resolved to <input type="text" role="combobox" autocorrect="off" autocomplete="off" spellcheck="false" id="base-ui-_r_19_" autocapitalize="none" aria-expanded="false" aria-haspopup="listbox" aria-autocomplete="list" data-slot="input-group-control" placeholder="Оберіть ресурс..." value="mshp-1571aaab-cloth_1793008755533_T1 - доступно: 15шт" class="w-full min-w-0 h-8 px-2.5 py-1 outline-none border-input text-base md:text-sm transition-colors focus-visible:border-ring focus-visible:ring-ring/50 aria-invalid:ring-d…/>
      - unexpected value "mshp-1571aaab-cloth_1793008755533_T1 - доступно: 15шт"
```

- TC-MSHP-UI-008: **PASS**, виконань 2.
- TC-MSHP-UI-009: **PASS**, виконань 1.
- TC-MSHP-UI-010: **PASS**, виконань 1.

## Помилка конфігурації/очищення

cleanup

```text
МШП cleanup failed; see owned manifest
```

## Артефакти

- [Вимоги та 19 кейсів](../../REQ-MSHP-resource-write-off.md).
- [Усі виконання та TCM payload](low-value-write-off-dev-results.json).
- [TestNG](low-value-write-off-evidence/testng-results.xml).
- Скріншоти — `low-value-write-off-evidence/`; HTTP attachments — Allure каталогу виконання.
- [TCM prod](http://tcm.lab/projects/1?feature=180), [TCM stage](http://localhost:18100/projects/1?feature=175).
