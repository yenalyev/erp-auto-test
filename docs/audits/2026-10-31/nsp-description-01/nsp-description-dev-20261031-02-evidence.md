# Докази nsp-description-dev-20261031-02

Час результатів — Europe/Kyiv; ERP dev.

## [TC-NSP-ADJ-API-021] descriptionEditReplayAndClearWithoutConsumption

Статус: skipped

```text
Connection refused: getsockopt
```

## [TC-NSP-ADJ-API-013] descriptionRemainsEditableAfterPartialTransfer

Статус: skipped

```text
Connection refused: getsockopt
```

## cleanupAdjacentData

Статус: broken

```text
Connection refused: getsockopt
```

## [TC-NSP-ADJ-API-023] concurrentDescriptionAndDefectPreserveBothChanges

Статус: skipped

```text
Connection refused: getsockopt
```

## [TC-NSP-MOVE-API-004] reductionAndDeletionCannotInvalidateMovedOutput

Статус: passed

### Stock snapshot

```text
{7012:6904=80.0, 7012:6905=3.0, 7013:6904=0.0, 7013:6905=7.0, 7014:6904=0.0, 7014:6905=0.0}
```

### Stock snapshot

```text
{7012:6904=80.0, 7012:6905=3.0, 7013:6904=0.0, 7013:6905=7.0, 7014:6904=0.0, 7014:6905=0.0}
```

### Stock snapshot

```text
{7012:6904=80.0, 7012:6905=3.0, 7013:6904=0.0, 7013:6905=7.0, 7014:6904=0.0, 7014:6905=0.0}
```

### Owned location

```text
id=7012; name=nsp-transfer-b6323ca7-6a75-451a-9bd4-e04e5dcee16d-a--loc_1793437236816_T1
```

### Owned location

```text
id=7013; name=nsp-transfer-b6323ca7-6a75-451a-9bd4-e04e5dcee16d-b--loc_1793437253372_T1
```

### Owned location

```text
id=7014; name=nsp-transfer-b6323ca7-6a75-451a-9bd4-e04e5dcee16d-control--loc_1793437254071_T1
```

## [TC-NSP-ADJ-API-022] concurrentDescriptionAndTransferPreserveBothChanges

Статус: skipped

```text
Connection refused: getsockopt
```

## [TC-NSP-ADJ-API-001] storageDefectEditAndCancelRestoreOriginalBatch

Статус: skipped

```text
Connection refused: getsockopt
```

## [TC-NSP-ADJ-API-014] descriptionRemainsEditableAfterDefect

Статус: skipped

```text
Connection refused: getsockopt
```

## [TC-NSP-ADJ-API-010] concurrentDefectAndSendCannotSpendSameOutputTwice

Статус: passed

### Adjacent concurrent intervals

```text
[1045530073484300..1045530544035500: HTTP 200, 1045530073401300..1045530615475900: HTTP 400]
```

### Stock snapshot

```text
{7016:6906=80.0, 7016:6907=3.0, 7017:6906=0.0, 7017:6907=0.0, 7018:6906=0.0, 7018:6907=0.0}
```

### Owned location

```text
id=7016; name=nsp-transfer-1b709e3f-e547-4afa-bbac-5ba9827abdd1-a--loc_1793437299161_T1
```

### Owned location

```text
id=7017; name=nsp-transfer-1b709e3f-e547-4afa-bbac-5ba9827abdd1-b--loc_1793437300310_T1
```

### Owned location

```text
id=7018; name=nsp-transfer-1b709e3f-e547-4afa-bbac-5ba9827abdd1-control--loc_1793437300839_T1
```

## NSP adjacent dependency cleanup

```text
marker=nsp-transfer-1b709e3f-e547-4afa-bbac-5ba9827abdd1; errors=[]
```

## NSP transfer cleanup

```text
PASS: productions/receipt removed; transfers settled/returned as immutable history; own stocks zero; resources/locations archived with GET
```
