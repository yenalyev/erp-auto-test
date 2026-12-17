# Cleanup — readback виконаних hooks

Власні локації та ресурси архівовано; hooks перевіряють active=false повторним GET. Глобальний sweep вимкнено.

## dev

| Hook | Статус |
|---|---|
| cleanUpHistoryFixtures | PASS |
| cleanupFlyPointsScenario | PASS |
| globalTeardown | PASS |

Джерело: [dev TestNG](dev-testng.xml).

## crew-r2

| Hook | Статус |
|---|---|
| cleanUpHistoryFixtures | PASS |
| globalTeardown | PASS |

Джерело: [crew-r2 TestNG](crew-r2-testng.xml).

## crew-r1

| Hook | Статус |
|---|---|
| cleanUpHistoryFixtures | PASS |
| globalTeardown | PASS |

Джерело: [crew-r1 TestNG](crew-r1-testng.xml).

Source seed екіпажу — COMPLETED, збережений лише як audit history власної архівованої точки; [readback](crew-r2/TC-FP-HIST-API-015-09.md). Власний початковий знімок API-014 видалено із перевіркою snapshots=0; [докази](dev/TC-FP-HIST-API-014.md).
