# Cleanup повного dev прогону r1

Усі alwaysRun cleanup/teardown hooks мають PASS. Configuration failures і configuration skips відсутні.

`cleanUpHistoryFixtures` та `cleanupFlyPointsScenario` архівують створені цими fixtures локації й ресурси, потім для кожного виконують GET і перевіряють `active=false`; ці assertions виконані. Власний початковий знімок API-014 видалено з readback snapshots=0: [докази API-014](dev-r1/TC-FP-HIST-API-014.md).

Незавершений source seed FLIGHT прибирається, проведені документи зберігаються як audit history на архівованих тестових точках. Глобальний sweep вимкнено.

| Hook | Статус |
|---|---|
| cleanUpHistoryFixtures | PASS |
| cleanupFlyPointsScenario | PASS |
| globalTeardown | PASS |

Джерело: [TestNG XML](dev-r1-testng.xml).

## Повторний dev прогін r2

| Hook | Статус |
|---|---|
| cleanUpHistoryFixtures | PASS |
| globalTeardown | PASS |
| cleanupFlyPointsScenario | PASS |

Configuration failures/skips: 0. У cleanup знову виконані GET active=false для власних локацій і ресурсів. Джерело: [r2 TestNG XML](dev-r2-testng.xml).
