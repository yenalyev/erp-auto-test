# Read-only cleanup confirmation

Exact successful POST IDs; no mutations.

```json
[ {
  "readAt" : 1797328734428,
  "active" : false,
  "name" : "loc-provider-omitted-loc_1797327852573_T3",
  "id" : 16565
}, {
  "readAt" : 1797328734740,
  "active" : false,
  "name" : "loc-provider-omitted-loc_1797328113799_T3",
  "id" : 16593
} ]
```

## Test users — GET readback

```json
[ {
  "enabled" : false,
  "activeGrants" : 0,
  "run" : "r1",
  "id" : "ac8f851a-53c2-4846-add4-2d0dc3616bda"
}, {
  "enabled" : false,
  "activeGrants" : 0,
  "run" : "r2",
  "id" : "188c0376-4c8c-4aaa-93a2-d97770bcfb99"
}, {
  "enabled" : false,
  "activeGrants" : 0,
  "run" : "r3",
  "id" : "f4257486-e882-42f9-b508-93067fe1cd53"
} ]
```
