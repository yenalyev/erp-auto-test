# TCM final verification

ERP environment: dev. Both endpoints are explicit and verified by AI API readback.

## production

[REQ/AC/TC](http://tcm.local/features/219/detail). 10 AC, 8 new ACTIVE automated cases; existing cases preserved. Definitions readback verified.

- [supplier-invoice-fields-dev-20261211-r1](http://tcm.local/test-runs/561): `{'PASS': 5, 'FAIL': 3}`; matched=8; readbackVerified=true.
- [supplier-invoice-fields-dev-20261211-r2](http://tcm.local/test-runs/562): `{'PASS': 1}`; matched=1; readbackVerified=true.
- [supplier-invoice-fields-adjacent-dev-20261211-r2](http://tcm.local/test-runs/563): `{'PASS': 5}`; matched=5; readbackVerified=true.

Latest feature results: **6 PASS / 2 FAIL / 0 SKIP**. Adjacent regression: **5 PASS / 0 FAIL / 0 SKIP**.

```json
{
  "TC-SIF-API-016": "PASS",
  "TC-SIF-API-018": "PASS",
  "TC-SIF-API-019": "PASS",
  "TC-SIF-API-020": "PASS",
  "TC-SIF-API-017": "FAIL",
  "TC-SIF-UI-009": "FAIL",
  "TC-SIF-UI-010": "PASS",
  "TC-SIF-UI-011": "PASS"
}
```

## stage

[REQ/AC/TC](http://localhost:18100/features/149/detail). 10 AC, 8 new ACTIVE automated cases; existing cases preserved. Definitions readback verified.

- [supplier-invoice-fields-dev-20261211-r1](http://localhost:18100/test-runs/258): `{'PASS': 5, 'FAIL': 3}`; matched=8; readbackVerified=true.
- [supplier-invoice-fields-dev-20261211-r2](http://localhost:18100/test-runs/259): `{'PASS': 1}`; matched=1; readbackVerified=true.
- [supplier-invoice-fields-adjacent-dev-20261211-r2](http://localhost:18100/test-runs/260): `{'PASS': 5}`; matched=5; readbackVerified=true.

Latest feature results: **6 PASS / 2 FAIL / 0 SKIP**. Adjacent regression: **5 PASS / 0 FAIL / 0 SKIP**.

```json
{
  "TC-SIF-API-016": "PASS",
  "TC-SIF-API-018": "PASS",
  "TC-SIF-API-019": "PASS",
  "TC-SIF-API-020": "PASS",
  "TC-SIF-API-017": "FAIL",
  "TC-SIF-UI-009": "FAIL",
  "TC-SIF-UI-010": "PASS",
  "TC-SIF-UI-011": "PASS"
}
```

