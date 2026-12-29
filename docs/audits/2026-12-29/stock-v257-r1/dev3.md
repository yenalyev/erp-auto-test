# dev3 · TestNG та Allure

{'PASS': 4, 'FAIL': 1} · конфігураційних помилок або пропусків 0 · Allure {'passed': 4, 'failed': 1}

| TC | Метод | Статус | мс |
|---|---|---|---|
| TC-REM-DATE-UI-007 | correctedHistoryIsVisible | PASS | 5225 |
| TC-REM-DATE-UI-008 | historicalWorkbookExcludesExternalLocations | PASS | 5150 |
| TC-REM-DATE-API-006 | affectedBalancesMatchMovements | FAIL | 23490 |
| TC-REM-DATE-API-007 | correctBackfillsArePreserved | PASS | 2852 |
| TC-REM-DATE-API-005 | referenceHistoryMatchesMovements | PASS | 1232 |

## Контрольний розрахунок

```text
15033.00000 - 3147.00000 = 11886.00000, V257 = -35148.00000
```

## V257 · звірка

```text
pairs=439 absentZeros=10 mismatches=13
10/320 current=1.00000 movement=0 expected=1.00000 XLSX=[1.0, 0.0] history=0.00000
10/450 current=0.00000 movement=-3624.00000 expected=3624.00000 XLSX=[0.0, 3624.0] history=0.00000
10/1659 current=30.00000 movement=-159.00000 expected=189.00000 XLSX=[184.0] history=184.00000
14/3472 current=431.82030 movement=-1332.94170 expected=1764.76200 XLSX=[471.262] history=471.26200
163/537 current=6087.74067 movement=-977.20875 expected=7064.94942 XLSX=[0.0, 7064.94942] history=0.00000
163/539 current=23833.67066 movement=11499.18822 expected=12334.48244 XLSX=[12319.27244] history=12319.27244
163/1216 current=9158.48999 movement=4591.98200 expected=4566.50799 XLSX=[4490.60799] history=4490.60799
2260/725 current=0.00000 movement=-10.00000 expected=10.00000 XLSX=[5.0] history=5.00000
2260/837 current=0.00000 movement=-10.00000 expected=10.00000 XLSX=[5.0] history=5.00000
2330/657 current=146.00000 movement=-35.00000 expected=181.00000 XLSX=[208.0] history=208.00000
2330/725 current=0.00000 movement=-86.00000 expected=86.00000 XLSX=[96.0] history=96.00000
2330/837 current=120.00000 movement=20.00000 expected=100.00000 XLSX=[115.0] history=115.00000
2330/1015 current=700.00000 movement=585.00000 expected=115.00000 XLSX=[165.0] history=165.00000
```

## V257 · звірка

```text
pairs=254 absentZeros=0 mismatches=0

```

[TC-REM-DATE-UI-008 — вибрано 01.11.2026](../../../../target/v257-1229/dev3-allure/ca1ed698-c5c6-41ed-96cc-cc55c7518b41-attachment.png)

## EXTERNAL

```text
names=783 rows=10871 externalRows=0
```

[TC-REM-DATE-UI-007 — історія 01.11.2026](../../../../target/v257-1229/dev3-allure/bcccecf7-50c4-4882-bf19-9c9e1c9984d5-attachment.png)

TC-REM-DATE-API-006 · Розбіжності кількостей або дублікати. docs\audits\2026-12-29\stock-v257-r1\dev3.md
