# HTTP Response

```text
HTTP/1.1 200 OK
Cache-Control=no-cache, no-store, max-age=0, must-revalidate
Content-Encoding=gzip
Content-Type=application/json
Date=Mon, 07 Dec 2026 10:26:50 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=origin,access-control-request-method,access-control-request-headers,accept-encoding
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0
Transfer-Encoding=chunked

{"id":71,"type":"UPDATE","status":"NEW","techMapId":6060,"groupId":"545d4036-ace0-4d5c-a0f0-009e33cca197","techMapName":"ecr-2d91b6ec-source","techMapVersion":1,"storage":{"id":15286,"name":"ecr-2d91b6ec-production-loc_1796639206331_T1"},"reason":"ecr-2d91b6ec reason","structural":false,"authorName":"Max dfdsfdsfs","createdBy":"vector","createdAt":"2026-12-07T10:26:50.346919001Z","decisionComment":null,"decidedByName":null,"decidedAt":null,"proposed":{"name":"ecr-2d91b6ec-proposed","type":"PRODUCTION","input":[{"resource":{"id":17513,"name":"ecr-2d91b6ec-r0_1796639207480_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":10.0,"weightSpec":null,"adjustableAmount":false},{"resource":{"id":17514,"name":"ecr-2d91b6ec-r1_1796639207931_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":5.0,"weightSpec":null,"adjustableAmount":false}],"output":[{"resource":{"id":17515,"name":"ecr-2d91b6ec-r2_1796639208358_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":1.0,"weightSpec":null,"adjustableAmount":false}],"groups":[]},"base":{"name":"ecr-2d91b6ec-source","type":"PRODUCTION","input":[{"resource":{"id":17513,"name":"ecr-2d91b6ec-r0_1796639207480_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":10.00000,"weightSpec":null,"adjustableAmount":false},{"resource":{"id":17514,"name":"ecr-2d91b6ec-r1_1796639207931_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":5.00000,"weightSpec":null,"adjustableAmount":false}],"output":[{"resource":{"id":17515,"name":"ecr-2d91b6ec-r2_1796639208358_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":1.00000,"weightSpec":null,"adjustableAmount":false}],"groups":[]},"current":{"name":"ecr-2d91b6ec-source","type":"PRODUCTION","input":[{"resource":{"id":17513,"name":"ecr-2d91b6ec-r0_1796639207480_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":10.00000,"weightSpec":null,"adjustableAmount":false},{"resource":{"id":17514,"name":"ecr-2d91b6ec-r1_1796639207931_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":5.00000,"weightSpec":null,"adjustableAmount":false}],"output":[{"resource":{"id":17515,"name":"ecr-2d91b6ec-r2_1796639208358_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":1.00000,"weightSpec":null,"adjustableAmount":false}],"groups":[]},"applied":null,"currentTechMapId":6060,"currentVersion":1,"linkedStorages":[{"id":15286,"name":"ecr-2d91b6ec-production-loc_1796639206331_T1"}],"changedSections":["name"],"conflicts":[],"stale":false,"canDecide":true,"liveGlobalPlans":null,"hints":{"similarTechMaps":[],"openRequests":[]}}
```
