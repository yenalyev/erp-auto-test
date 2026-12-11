# Dev outage: докази перерваного прогону

Дата: 27.10.2026, Europe/Kyiv. Джерело: target/rel-export-refactor-dev-20261027.log.

API перевірено окремим анонімним GET /server/api/v1/users/me о 13:43:44: HTTP 503, body `no available server`. PostgreSQL до прогону відповів на SELECT 1.

```text
13:37:29.842 [main] INFO  com.erp.tests.BaseTest - Database pre-flight check passed
13:41:39.434 [main] ERROR com.erp.fixtures.BaseFixture - ERROR GET inventory process state failed! Status: 503. Body: no available server. Request: Request method: GET Request URI: https://dev.cukerochka.sbs/server/api/v1/storages/5301/inventory/state Proxy: <none> Request params: <none> Query params: <none> Form params: <none> Path params: <none> Headers: Accept=application/json, application/javascript, text/javascript, text/json Content-Type=application/json Cookies: <redacted> Multiparts: <none> Body: <none>
13:41:40.316 [main] ERROR com.erp.fixtures.BaseFixture - ERROR GET storage inventory failed! Status: 503. Body: no available server. Request: Request method: GET Request URI: https://dev.cukerochka.sbs/server/api/v1/storages/5298/inventory?size=1000&page=0 Proxy: <none> Request params: <none> Query params: page=0 size=1000 Form params: <none> Path params: <none> Headers: Accept=application/json, application/javascript, text/javascript, text/json Content-Type=application/json Cookies: <redacted> Multiparts: <none> Body: <none>
13:41:40.701 [main] ERROR com.erp.fixtures.BaseFixture - ERROR GET storage inventory failed! Status: 503. Body: no available server. Request: Request method: GET Request URI: https://dev.cukerochka.sbs/server/api/v1/storages/5299/inventory?size=1000&page=0 Proxy: <none> Request params: <none> Query params: page=0 size=1000 Form params: <none> Path params: <none> Headers: Accept=application/json, application/javascript, text/javascript, text/json Content-Type=application/json Cookies: <redacted> Multiparts: <none> Body: <none>
13:41:40.960 [main] ERROR com.erp.fixtures.BaseFixture - ERROR GET storage inventory failed! Status: 503. Body: no available server. Request: Request method: GET Request URI: https://dev.cukerochka.sbs/server/api/v1/storages/5300/inventory?size=1000&page=0 Proxy: <none> Request params: <none> Query params: page=0 size=1000 Form params: <none> Path params: <none> Headers: Accept=application/json, application/javascript, text/javascript, text/json Content-Type=application/json Cookies: <redacted> Multiparts: <none> Body: <none>
13:41:41.362 [main] ERROR com.erp.fixtures.BaseFixture - ERROR GET storage inventory failed! Status: 503. Body: no available server. Request: Request method: GET Request URI: https://dev.cukerochka.sbs/server/api/v1/storages/5301/inventory?size=1000&page=0 Proxy: <none> Request params: <none> Query params: page=0 size=1000 Form params: <none> Path params: <none> Headers: Accept=application/json, application/javascript, text/javascript, text/json Content-Type=application/json Cookies: <redacted> Multiparts: <none> Body: <none>
13:42:42.554 [main] WARN  c.e.u.auth.PlaywrightSessionProvider - Transient OAuth login failure for user vector (attempt 1/3); retrying in 1000 ms: Error {
13:43:44.398 [main] WARN  c.e.u.auth.PlaywrightSessionProvider - Transient OAuth login failure for user vector (attempt 2/3); retrying in 2000 ms: Error {
```

Прогін зупинений після підтвердження 503, щоб не повторювати незмінний збій. XML TestNG не сформовано через зупинку; шість завершених результатів Allure збережено окремо. Решта сценаріїв не виконувалась.
