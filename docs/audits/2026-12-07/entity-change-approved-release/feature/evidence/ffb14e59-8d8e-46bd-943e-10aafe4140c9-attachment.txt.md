# HTTP Response

```text
HTTP/1.1 200 OK
Cache-Control=no-cache, no-store, max-age=0, must-revalidate
Content-Length=1972
Content-Type=application/json
Date=Mon, 07 Dec 2026 10:25:09 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":64,"type":"UPDATE","status":"CANCELLED","techMapId":6046,"groupId":"b0924791-1fe0-4543-9600-bece17a21055","techMapName":"ecr-7dc86f50-source","techMapVersion":1,"storage":{"id":15272,"name":"ecr-7dc86f50-production-loc_1796639103374_T1"},"reason":"ecr-7dc86f50 reason","structural":false,"authorName":"Max dfdsfdsfs","createdBy":"vector","createdAt":"2026-12-07T10:25:07.036787Z","decisionComment":null,"decidedByName":"Max dfdsfdsfs","decidedAt":"2026-12-07T10:25:09.152505564Z","proposed":{"name":"ecr-7dc86f50-proposed","type":"PRODUCTION","input":[{"resource":{"id":17492,"name":"ecr-7dc86f50-r0_1796639104466_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":10.0,"weightSpec":null,"adjustableAmount":false},{"resource":{"id":17493,"name":"ecr-7dc86f50-r1_1796639104797_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":5.0,"weightSpec":null,"adjustableAmount":false}],"output":[{"resource":{"id":17494,"name":"ecr-7dc86f50-r2_1796639105126_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":1.0,"weightSpec":null,"adjustableAmount":false}],"groups":[]},"base":{"name":"ecr-7dc86f50-source","type":"PRODUCTION","input":[{"resource":{"id":17492,"name":"ecr-7dc86f50-r0_1796639104466_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":10.00000,"weightSpec":null,"adjustableAmount":false},{"resource":{"id":17493,"name":"ecr-7dc86f50-r1_1796639104797_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":5.00000,"weightSpec":null,"adjustableAmount":false}],"output":[{"resource":{"id":17494,"name":"ecr-7dc86f50-r2_1796639105126_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":1.00000,"weightSpec":null,"adjustableAmount":false}],"groups":[]},"current":null,"applied":null,"currentTechMapId":null,"currentVersion":null,"linkedStorages":null,"changedSections":["name"],"conflicts":null,"stale":false,"canDecide":false,"liveGlobalPlans":null,"hints":null}
```
