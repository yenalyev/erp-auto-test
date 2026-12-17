# TestNG і Allure · cpma-1237-dev-20261201-r1

Збіг статусів підтверджено для 12 тестів. Конфігураційних збоїв 0.

- `TC-TM-GRAPH-API-001` · **PASS** · 5241 мс.
- `TC-TM-GRAPH-API-002` · **PASS** · 3743 мс.
- `TC-TM-GRAPH-API-003` · **PASS** · 14634 мс.
- `TC-TM-GRAPH-API-004` · **PASS** · 15640 мс.
- `TC-TM-GRAPH-API-005` · **PASS** · 6059 мс.
- `TC-TM-GRAPH-UI-001` · **PASS** · 12751 мс.
- `TC-TM-GRAPH-UI-002` · **PASS** · 8641 мс.
- `TC-TM-GRAPH-UI-003` · **PASS** · 10468 мс.
- `TC-TM-GRAPH-UI-004` · **PASS** · 8364 мс.
- `TC-TM-GRAPH-UI-005` · **FAIL** · 13982 мс.
- `TC-TM-GRAPH-UI-006` · **PASS** · 13754 мс.
- `TC-TM-GRAPH-UI-007` · **PASS** · 12447 мс.

## Браузерні докази

### TC-TM-GRAPH-UI-005

```text
Locator expected to be visible
Call log:
  - Locator.expect with timeout 5000ms
  - waiting for locator("internal:attr=[data-testid=\"tech-map-graph-dialog\"]").locator(".react-flow__panel").getByText("tm-graph-4de86b4d-first", new Locator.GetByTextOptions().setExact(true))
```

- [TC-TM-GRAPH-UI-005 — дві групи й легенда](TC-TM-GRAPH-UI-005-01.png)

TC-TM-GRAPH-UI-005 — nodes

```json
[
  {
    "id": "16202",
    "text": "tm-graph-4de86b4d-palette-product_1796132162980_T1\n1 шт"
  },
  {
    "id": "root/16194",
    "text": "tm-graph-4de86b4d-raw_1796132156160_T1\n2 шт"
  },
  {
    "id": "root/g899",
    "text": "tm-graph-4de86b4d-first"
  },
  {
    "id": "root/g899/16196",
    "text": "tm-graph-4de86b4d-B_1796132156944_T1\n★\n1 шт"
  },
  {
    "id": "root/g899/16201",
    "text": "tm-graph-4de86b4d-non-default_1796132158907_T1\n1 шт"
  },
  {
    "id": "root/g899/16196/16195",
    "text": "tm-graph-4de86b4d-C_1796132156611_T1\n2 шт"
  },
  {
    "id": "root/g899/16196/16195/16194",
    "text": "tm-graph-4de86b4d-raw_1796132156160_T1\n2 шт"
  },
  {
    "id": "root/g900",
    "text": "tm-graph-4de86b4d-second"
  },
  {
    "id": "root/g900/16199",
    "text": "tm-graph-4de86b4d-other-product_1796132158240_T1\n★\n1 шт"
  },
  {
    "id": "root/g900/16198",
    "text": "tm-graph-4de86b4d-other-raw_1796132157776_T1\n1 шт"
  },
  {
    "id": "root/g900/16199/16198",
    "text": "tm-graph-4de86b4d-other-raw_1796132157776_T1\n2 шт"
  }
]
```


TC-TM-GRAPH-UI-005 — edges

```json
[
  "root/16194->16202",
  "root/g899->16202",
  "root/g899/16196/16195->root/g899/16196",
  "root/g899/16196/16195/16194->root/g899/16196/16195",
  "root/g900->16202",
  "root/g900/16199/16198->root/g900/16199"
]
```


### TC-TM-GRAPH-UI-006

- [TC-TM-GRAPH-UI-006 — граф техкарти](TC-TM-GRAPH-UI-006-01.png)
- [TC-TM-GRAPH-UI-006 — повторне відкриття — граф техкарти](TC-TM-GRAPH-UI-006-02.png)
- [TC-TM-GRAPH-UI-006 — незалежна одновихідна карта](TC-TM-GRAPH-UI-006-03.png)

TC-TM-GRAPH-UI-006 — nodes

```json
[
  {
    "id": "16203",
    "text": "tm-graph-4de86b4d-out-2-1_1796132199196_T1\n2 шт"
  },
  {
    "id": "16204",
    "text": "tm-graph-4de86b4d-out-2-2_1796132199529_T1\n3 шт"
  },
  {
    "id": "root/16194",
    "text": "tm-graph-4de86b4d-raw_1796132156160_T1\n2 шт"
  },
  {
    "id": "root/g901",
    "text": "tm-graph-4de86b4d-multi-2"
  },
  {
    "id": "root/g901/16196",
    "text": "tm-graph-4de86b4d-B_1796132156944_T1\n★\n1 шт"
  },
  {
    "id": "root/g901/16201",
    "text": "tm-graph-4de86b4d-non-default_1796132158907_T1\n1 шт"
  },
  {
    "id": "root/g901/16196/16195",
    "text": "tm-graph-4de86b4d-C_1796132156611_T1\n2 шт"
  },
  {
    "id": "root/g901/16196/16195/16194",
    "text": "tm-graph-4de86b4d-raw_1796132156160_T1\n2 шт"
  }
]
```


TC-TM-GRAPH-UI-006 — edges

```json
[
  "root/16194->16203",
  "root/16194->16204",
  "root/g901->16203",
  "root/g901->16204",
  "root/g901/16196/16195->root/g901/16196",
  "root/g901/16196/16195/16194->root/g901/16196/16195"
]
```


TC-TM-GRAPH-UI-006 — повторне відкриття — nodes

```json
[
  {
    "id": "16203",
    "text": "tm-graph-4de86b4d-out-2-1_1796132199196_T1\n2 шт"
  },
  {
    "id": "16204",
    "text": "tm-graph-4de86b4d-out-2-2_1796132199529_T1\n3 шт"
  },
  {
    "id": "root/16194",
    "text": "tm-graph-4de86b4d-raw_1796132156160_T1\n2 шт"
  },
  {
    "id": "root/g901",
    "text": "tm-graph-4de86b4d-multi-2"
  },
  {
    "id": "root/g901/16196",
    "text": "tm-graph-4de86b4d-B_1796132156944_T1\n★\n1 шт"
  },
  {
    "id": "root/g901/16201",
    "text": "tm-graph-4de86b4d-non-default_1796132158907_T1\n1 шт"
  },
  {
    "id": "root/g901/16196/16195",
    "text": "tm-graph-4de86b4d-C_1796132156611_T1\n2 шт"
  },
  {
    "id": "root/g901/16196/16195/16194",
    "text": "tm-graph-4de86b4d-raw_1796132156160_T1\n2 шт"
  }
]
```


TC-TM-GRAPH-UI-006 — повторне відкриття — edges

```json
[
  "root/16194->16203",
  "root/16194->16204",
  "root/g901->16203",
  "root/g901->16204",
  "root/g901/16196/16195->root/g901/16196",
  "root/g901/16196/16195/16194->root/g901/16196/16195"
]
```


### TC-TM-GRAPH-UI-007

- [TC-TM-GRAPH-UI-007 — граф техкарти](TC-TM-GRAPH-UI-007-01.png)

TC-TM-GRAPH-UI-007 — nodes

```json
[
  {
    "id": "16205",
    "text": "tm-graph-4de86b4d-out-10-1_1796132223982_T1\n2 шт"
  },
  {
    "id": "16206",
    "text": "tm-graph-4de86b4d-out-10-2_1796132224355_T1\n3 шт"
  },
  {
    "id": "16207",
    "text": "tm-graph-4de86b4d-out-10-3_1796132224696_T1\n4 шт"
  },
  {
    "id": "16208",
    "text": "tm-graph-4de86b4d-out-10-4_1796132225032_T1\n5 шт"
  },
  {
    "id": "16209",
    "text": "tm-graph-4de86b4d-out-10-5_1796132225365_T1\n6 шт"
  },
  {
    "id": "16210",
    "text": "tm-graph-4de86b4d-out-10-6_1796132225715_T1\n7 шт"
  },
  {
    "id": "16211",
    "text": "tm-graph-4de86b4d-out-10-7_1796132226071_T1\n8 шт"
  },
  {
    "id": "16212",
    "text": "tm-graph-4de86b4d-out-10-8_1796132226398_T1\n9 шт"
  },
  {
    "id": "16213",
    "text": "tm-graph-4de86b4d-out-10-9_1796132226743_T1\n10 шт"
  },
  {
    "id": "16214",
    "text": "tm-graph-4de86b4d-out-10-10_1796132227076_T1\n11 шт"
  },
  {
    "id": "root/16194",
    "text": "tm-graph-4de86b4d-raw_1796132156160_T1\n2 шт"
  },
  {
    "id": "root/g902",
    "text": "tm-graph-4de86b4d-multi-10"
  },
  {
    "id": "root/g902/16196",
    "text": "tm-graph-4de86b4d-B_1796132156944_T1\n★\n1 шт"
  },
  {
    "id": "root/g902/16201",
    "text": "tm-graph-4de86b4d-non-default_1796132158907_T1\n1 шт"
  },
  {
    "id": "root/g902/16196/16195",
    "text": "tm-graph-4de86b4d-C_1796132156611_T1\n2 шт"
  },
  {
    "id": "root/g902/16196/16195/16194",
    "text": "tm-graph-4de86b4d-raw_1796132156160_T1\n2 шт"
  }
]
```


TC-TM-GRAPH-UI-007 — edges

```json
[
  "root/16194->16205",
  "root/16194->16206",
  "root/16194->16207",
  "root/16194->16208",
  "root/16194->16209",
  "root/16194->16210",
  "root/16194->16211",
  "root/16194->16212",
  "root/16194->16213",
  "root/16194->16214",
  "root/g902->16205",
  "root/g902->16206",
  "root/g902->16207",
  "root/g902->16208",
  "root/g902->16209",
  "root/g902->16210",
  "root/g902->16211",
  "root/g902->16212",
  "root/g902->16213",
  "root/g902->16214",
  "root/g902/16196/16195->root/g902/16196",
  "root/g902/16196/16195/16194->root/g902/16196/16195"
]
```


## Очищення

Graph fixture cleanup — tm-graph-4de86b4d

```text
Map IDs: [5601, 5602, 5603, 5604, 5605, 5606, 5607, 5608]
Resource IDs: [16194, 16195, 16196, 16197, 16198, 16199, 16200, 16201, 16202, 16203, 16204, 16205, 16206, 16207, 16208, 16209, 16210, 16211, 16212, 16213, 16214]
Location IDs: [14362, 14361, 14360]
Actor IDs: []
Failures: []
```

Graph fixture cleanup — tm-graph-6d77ee4c

```text
Map IDs: [5595, 5596, 5597, 5598, 5599, 5600]
Resource IDs: [16184, 16185, 16186, 16187, 16188, 16189, 16190, 16191, 16192, 16193]
Location IDs: [14359, 14358, 14357]
Actor IDs: [09c5eeff-4fa0-4b7a-b735-80927790f4b1, 6f87f83c-aa75-4238-9c54-64d4c5ec0713]
Failures: []
```

## Framework

TestNG · 190 PASS, 0 FAIL, 0 SKIP.
`allRunnableErpTestsAreRegisteredInRegressionSuite` · PASS.
