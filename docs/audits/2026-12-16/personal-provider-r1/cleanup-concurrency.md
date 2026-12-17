# Cleanup and concurrency verification

Seven per-method cleanup fixtures: all passed. TestNG configuration failures/skips: 0.

Archived location GET evidence: 21 unique IDs, all active=false.

`17710, 17711, 17712, 17715, 17716, 17717, 17724, 17725, 17726, 17734, 17735, 17737, 17744, 17745, 17746, 17748, 17749, 17750, 17752, 17753, 17754`

Cleanup also verifies own equipment GET=404, archived models/templates, resources active=false, scoped actor enabled=false.

## HTTP overlap

`conflict=false; a=395636672933800..395637098602000; b=395636672960200..395637005794400; overlapMs=332.8342`

`conflict=true; a=395643276035400..395643757268800; b=395643276006300..395643771478300; overlapMs=481.2334`

HTTP overlap does not prove database transaction overlap.

## Service location readback

Service IDs tracked by the seven cleanup fixtures: `[17713, 17723, 17733, 17743, 17747, 17751, 17755]`.

Sanitized active=false response bodies extracted from cleanup HTTP response attachments:

```json
[
  {
    "id": 17723,
    "active": false,
    "source": "fda98cf1-26db-4e09-97e7-361e04d22bb0-attachment.txt"
  },
  {
    "id": 17713,
    "active": false,
    "source": "37e9302f-c8a4-43b7-a6d8-73f5663b7239-attachment.txt"
  },
  {
    "id": 17747,
    "active": false,
    "source": "7fe1b0ec-a895-4077-b262-394e065f77a1-attachment.txt"
  },
  {
    "id": 17733,
    "active": false,
    "source": "95689b54-d941-4d93-87ea-6d57eec543a8-attachment.txt"
  },
  {
    "id": 17755,
    "active": false,
    "source": "ad9b0048-c7f9-4cfb-956e-897580b9290c-attachment.txt"
  },
  {
    "id": 17743,
    "active": false,
    "source": "687fb563-98ed-4248-a51c-fcdbca35f45f-attachment.txt"
  },
  {
    "id": 17751,
    "active": false,
    "source": "aa88150e-958d-47c6-b805-11e9a966ebee-attachment.txt"
  }
]
```
