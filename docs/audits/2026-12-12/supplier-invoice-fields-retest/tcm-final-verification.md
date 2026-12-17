# Остаточна звірка TCM — 2026-12-12

Production REQ/AC/8 TC definitions оновлені й прочитані повторно. Фактичні результати ERP dev зіставлено з обома TCM-прогонами та останніми статусами 13 кейсів; unmatched/outOfScope немає. Stage недоступний — [блокування та payload](tcm-stage-blocked.md). Історія попереднього ретесту збережена.

```json
[
  {
    "run": 573,
    "environment": "dev",
    "actualStatuses": {
      "TC-SIF-UI-010": "PASS",
      "TC-SIF-API-020": "PASS",
      "TC-SIF-API-017": "FAIL",
      "TC-SIF-UI-009": "FAIL",
      "TC-SIF-API-018": "PASS",
      "TC-SIF-API-016": "PASS",
      "TC-SIF-API-019": "PASS",
      "TC-SIF-UI-011": "PASS"
    },
    "verified": true
  },
  {
    "run": 574,
    "environment": "dev",
    "actualStatuses": {
      "TC-SIF-API-001": "PASS",
      "TC-SIF-API-008": "PASS",
      "TC-SIF-UI-001": "PASS",
      "TC-SIF-API-007": "PASS",
      "TC-SIF-API-003": "PASS"
    },
    "verified": true
  }
]
```
