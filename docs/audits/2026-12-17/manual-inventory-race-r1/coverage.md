# Фактичні конкурентні результати та покриття AC

## AC-1 / AC-05 — TC-EQU-PERSONAL-API-004 — PASSED

`concurrentPersonalReceiptsKeepUniqueNumbers` — [повні докази](manual-inventory-race-dev-r2-evidence.md).

```text
conflict=true; companion=false; automatic=false; a=472023351877100..472023752249500; b=472023351813400..472023782113300; overlapMs=400.3724
statusA=201; statusB=409
{"errors": [{"field": null, "messages": ["Інвентарний номер вже використовується в іншому отриманні. Вкажіть інший номер і повторіть"]}]}
```

```text
equipmentBefore=1; equipmentAfter=2; receiptsBefore=1; receiptsAfter=2; expectedEquipmentIds=[4124]; receiptEquipmentIds=[4124]; control and resource stock unchanged
```

## AC-2 / AC-06 — TC-EQU-PERSONAL-API-005 — PASSED

`rejectedConcurrentReceiptRollsBackAllPositions` — [повні докази](manual-inventory-race-dev-r3-evidence.md).

```text
conflict=true; companion=true; automatic=false; a=472509495258400..472509870577200; b=472509495236700..472509815069100; overlapMs=319.8107
statusA=201; statusB=409
{"errors": [{"field": null, "messages": ["Інвентарний номер вже використовується в іншому отриманні. Вкажіть інший номер і повторіть"]}]}
```

```text
equipmentBefore=1; equipmentAfter=3; receiptsBefore=1; receiptsAfter=2; expectedEquipmentIds=[4147, 4148]; receiptEquipmentIds=[4147, 4148]; control and resource stock unchanged
```

## AC-3 / AC-07 — TC-EQU-PERSONAL-API-006 — PASSED

`concurrentDistinctManualNumbersPersistIndependently` — [повні докази](manual-inventory-race-dev-r2-evidence.md).

```text
conflict=false; companion=false; automatic=false; a=471969674347300..471970043569200; b=471969674376800..471970151302500; overlapMs=369.1924
statusA=201; statusB=201
```

```text
equipmentBefore=1; equipmentAfter=3; receiptsBefore=1; receiptsAfter=3; expectedEquipmentIds=[4121, 4122]; receiptEquipmentIds=[4122, 4121]; control and resource stock unchanged
```

## Регресія / AC-07 — TC-EQU-PERSONAL-API-007 — PASSED

`concurrentAutomaticNumbersRemainUnique` — [повні докази](manual-inventory-race-dev-r2-evidence.md).

```text
conflict=false; companion=false; automatic=true; a=471900135096400..471900604177200; b=471900135114800..471900588775200; overlapMs=453.6604
statusA=201; statusB=201
```

```text
equipmentBefore=1; equipmentAfter=3; receiptsBefore=1; receiptsAfter=3; expectedEquipmentIds=[4117, 4116]; receiptEquipmentIds=[4117, 4116]; control and resource stock unchanged
```

HTTP overlap є клієнтським доказом одночасності запитів; перекриття транзакцій БД не інструментувалося. Кожний сценарій використовував ADMIN і власного scoped owner з прогрітими сесіями.
