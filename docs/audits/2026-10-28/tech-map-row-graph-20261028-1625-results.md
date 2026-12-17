# Фактичний UI-прогін

TestNG totals: {'ignored': '0', 'total': '3', 'passed': '3', 'failed': '0', 'skipped': '0'}

## TC-TM-GRAPH-UI-001: PASS

Method: `everyListedMapHasGraphAction`; duration: 20200 ms.

- [TC-TM-GRAPH-UI-001 — знайдена карта tm-graph-0a589854-A](tech-map-row-graph-20261028-1625-evidence/TC-TM-GRAPH-UI-001-1.png)
- [Доступні дії рядка](tech-map-row-graph-20261028-1625-evidence/TC-TM-GRAPH-UI-001-2-actions.md)
- [TC-TM-GRAPH-UI-001 — граф вибраної карти tm-graph-0a589854-A](tech-map-row-graph-20261028-1625-evidence/TC-TM-GRAPH-UI-001-3.png)
- [TC-TM-GRAPH-UI-001 — знайдена карта tm-graph-0a589854-B](tech-map-row-graph-20261028-1625-evidence/TC-TM-GRAPH-UI-001-4.png)
- [Доступні дії рядка](tech-map-row-graph-20261028-1625-evidence/TC-TM-GRAPH-UI-001-5-actions.md)
- [TC-TM-GRAPH-UI-001 — граф вибраної карти tm-graph-0a589854-B](tech-map-row-graph-20261028-1625-evidence/TC-TM-GRAPH-UI-001-6.png)
- [TC-TM-GRAPH-UI-001 — знайдена карта tm-graph-0a589854-sibling](tech-map-row-graph-20261028-1625-evidence/TC-TM-GRAPH-UI-001-7.png)
- [Доступні дії рядка](tech-map-row-graph-20261028-1625-evidence/TC-TM-GRAPH-UI-001-8-actions.md)
- [TC-TM-GRAPH-UI-001 — граф вибраної карти tm-graph-0a589854-sibling](tech-map-row-graph-20261028-1625-evidence/TC-TM-GRAPH-UI-001-9.png)
- [TC-TM-GRAPH-UI-001 — знайдена карта tm-graph-0a589854-grouped](tech-map-row-graph-20261028-1625-evidence/TC-TM-GRAPH-UI-001-10.png)
- [Доступні дії рядка](tech-map-row-graph-20261028-1625-evidence/TC-TM-GRAPH-UI-001-11-actions.md)
- [TC-TM-GRAPH-UI-001 — граф вибраної карти tm-graph-0a589854-grouped](tech-map-row-graph-20261028-1625-evidence/TC-TM-GRAPH-UI-001-12.png)
- [TC-TM-GRAPH-UI-001 - final state](tech-map-row-graph-20261028-1625-evidence/TC-TM-GRAPH-UI-001-13.png)
- Незмінність карт: `passed`.

## TC-TM-GRAPH-UI-002: PASS

Method: `versionsGraphShowsRecursiveNodesAndEdges`; duration: 9363 ms.

- [TC-TM-GRAPH-UI-002 — вкладений граф](tech-map-row-graph-20261028-1625-evidence/TC-TM-GRAPH-UI-002-1.png)
- [TC-TM-GRAPH-UI-002 - final state](tech-map-row-graph-20261028-1625-evidence/TC-TM-GRAPH-UI-002-2.png)
- Незмінність карт: `passed`.

## TC-TM-GRAPH-UI-003: PASS

Method: `terminalResourceAndDifferentRootStayIsolated`; duration: 10196 ms.

- [TC-TM-GRAPH-UI-003 — сировина без техкарти](tech-map-row-graph-20261028-1625-evidence/TC-TM-GRAPH-UI-003-1.png)
- [TC-TM-GRAPH-UI-003 — інша вибрана карта](tech-map-row-graph-20261028-1625-evidence/TC-TM-GRAPH-UI-003-2.png)
- [TC-TM-GRAPH-UI-003 - final state](tech-map-row-graph-20261028-1625-evidence/TC-TM-GRAPH-UI-003-3.png)
- Незмінність карт: `passed`.

## Configuration та cleanup

- `globalSetup`: PASS.
- `seedGraph`: PASS.
- `cleanupGraph`: PASS.
- `globalTeardown`: PASS.
- cleanupGraph: passed
  - Cleanup: архівувати власні карти, ресурси, локації та користувачів; перевірити GET: passed
    - ADMIN: DELETE deactivate tech map 2901 at storage 5719: passed
      - API Request: DELETE /api/v1/technological-maps/{id}?storageId={storageId} [default] → void as ADMIN: passed
    - GET active tech maps for storage 5719 by name: passed
      - API Request: GET /api/v1/technological-maps?storageIds={storageId}&name={name}&isActive=true&size=10 [default] → List<TechnologicalMapResponse> as ADMIN: passed
    - ADMIN: DELETE deactivate tech map 2902 at storage 5718: passed
      - API Request: DELETE /api/v1/technological-maps/{id}?storageId={storageId} [default] → void as ADMIN: passed
    - GET active tech maps for storage 5718 by name: passed
      - API Request: GET /api/v1/technological-maps?storageIds={storageId}&name={name}&isActive=true&size=10 [default] → List<TechnologicalMapResponse> as ADMIN: passed
    - ADMIN: DELETE deactivate tech map 2903 at storage 5718: passed
      - API Request: DELETE /api/v1/technological-maps/{id}?storageId={storageId} [default] → void as ADMIN: passed
    - GET active tech maps for storage 5718 by name: passed
      - API Request: GET /api/v1/technological-maps?storageIds={storageId}&name={name}&isActive=true&size=10 [default] → List<TechnologicalMapResponse> as ADMIN: passed
    - ADMIN: DELETE deactivate tech map 2904 at storage 5718: passed
      - API Request: DELETE /api/v1/technological-maps/{id}?storageId={storageId} [default] → void as ADMIN: passed
    - GET active tech maps for storage 5718 by name: passed
      - API Request: GET /api/v1/technological-maps?storageIds={storageId}&name={name}&isActive=true&size=10 [default] → List<TechnologicalMapResponse> as ADMIN: passed
    - ADMIN: DELETE deactivate tech map 2905 at storage 5718: passed
      - API Request: DELETE /api/v1/technological-maps/{id}?storageId={storageId} [default] → void as ADMIN: passed
    - GET active tech maps for storage 5718 by name: passed
      - API Request: GET /api/v1/technological-maps?storageIds={storageId}&name={name}&isActive=true&size=10 [default] → List<TechnologicalMapResponse> as ADMIN: passed
    - API: деактивувати ресурс id=6372: passed
      - API Request: DELETE /api/v1/resources/{id} [DEACTIVATE] → void as ADMIN: passed
    - API: деактивувати ресурс id=6373: passed
      - API Request: DELETE /api/v1/resources/{id} [DEACTIVATE] → void as ADMIN: passed
    - API: деактивувати ресурс id=6374: passed
      - API Request: DELETE /api/v1/resources/{id} [DEACTIVATE] → void as ADMIN: passed
    - API: деактивувати ресурс id=6375: passed
      - API Request: DELETE /api/v1/resources/{id} [DEACTIVATE] → void as ADMIN: passed
    - API: деактивувати ресурс id=6376: passed
      - API Request: DELETE /api/v1/resources/{id} [DEACTIVATE] → void as ADMIN: passed
    - API: деактивувати ресурс id=6377: passed
      - API Request: DELETE /api/v1/resources/{id} [DEACTIVATE] → void as ADMIN: passed
    - API: деактивувати ресурс id=6378: passed
      - API Request: DELETE /api/v1/resources/{id} [DEACTIVATE] → void as ADMIN: passed
    - API: деактивувати ресурс id=6379: passed
      - API Request: DELETE /api/v1/resources/{id} [DEACTIVATE] → void as ADMIN: passed
    - API: DELETE деактивувати локацію id=5719: passed
      - API Request: DELETE /api/v1/storages/{id} [DEACTIVATE] → void as ADMIN: passed
    - API: GET локація id=5719: passed
      - API Request: GET /api/v1/storages/{id} [default] → StorageResponse as ADMIN: passed
    - API: DELETE деактивувати локацію id=5718: passed
      - API Request: DELETE /api/v1/storages/{id} [DEACTIVATE] → void as ADMIN: passed
    - API: GET локація id=5718: passed
      - API Request: GET /api/v1/storages/{id} [default] → StorageResponse as ADMIN: passed
    - API: DELETE деактивувати локацію id=5717: passed
      - API Request: DELETE /api/v1/storages/{id} [DEACTIVATE] → void as ADMIN: passed
    - API: GET локація id=5717: passed
      - API Request: GET /api/v1/storages/{id} [default] → StorageResponse as ADMIN: passed
    - API: cleanup tracked test users: passed
