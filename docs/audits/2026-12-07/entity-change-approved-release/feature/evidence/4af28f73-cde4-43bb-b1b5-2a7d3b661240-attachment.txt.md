# HTTP Response

```text
HTTP/1.1 200 OK
Cache-Control=no-cache, no-store, max-age=0, must-revalidate
Content-Encoding=gzip
Content-Type=application/json
Date=Mon, 07 Dec 2026 10:26:04 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=origin,access-control-request-method,access-control-request-headers,accept-encoding
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0
Transfer-Encoding=chunked

{"id":68,"type":"UPDATE","status":"NEW","techMapId":6054,"groupId":"63304593-422c-47e6-8791-a5535fab37db","techMapName":"ecr-e46f1372-source","techMapVersion":1,"storage":{"id":15280,"name":"ecr-e46f1372-production-loc_1796639160934_T1"},"reason":"ecr-e46f1372 reason","structural":false,"authorName":"Max dfdsfdsfs","createdBy":"vector","createdAt":"2026-12-07T10:26:04.747821252Z","decisionComment":null,"decidedByName":null,"decidedAt":null,"proposed":{"name":"ecr-e46f1372-proposed","type":"PRODUCTION","input":[{"resource":{"id":17504,"name":"ecr-e46f1372-r0_1796639161822_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":10.0,"weightSpec":null,"adjustableAmount":false},{"resource":{"id":17505,"name":"ecr-e46f1372-r1_1796639162137_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":5.0,"weightSpec":null,"adjustableAmount":false}],"output":[{"resource":{"id":17506,"name":"ecr-e46f1372-r2_1796639162471_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":1.0,"weightSpec":null,"adjustableAmount":false}],"groups":[]},"base":{"name":"ecr-e46f1372-source","type":"PRODUCTION","input":[{"resource":{"id":17504,"name":"ecr-e46f1372-r0_1796639161822_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":10.00000,"weightSpec":null,"adjustableAmount":false},{"resource":{"id":17505,"name":"ecr-e46f1372-r1_1796639162137_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":5.00000,"weightSpec":null,"adjustableAmount":false}],"output":[{"resource":{"id":17506,"name":"ecr-e46f1372-r2_1796639162471_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":1.00000,"weightSpec":null,"adjustableAmount":false}],"groups":[]},"current":{"name":"ecr-e46f1372-source","type":"PRODUCTION","input":[{"resource":{"id":17504,"name":"ecr-e46f1372-r0_1796639161822_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":10.00000,"weightSpec":null,"adjustableAmount":false},{"resource":{"id":17505,"name":"ecr-e46f1372-r1_1796639162137_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":5.00000,"weightSpec":null,"adjustableAmount":false}],"output":[{"resource":{"id":17506,"name":"ecr-e46f1372-r2_1796639162471_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":1.00000,"weightSpec":null,"adjustableAmount":false}],"groups":[]},"applied":null,"currentTechMapId":6054,"currentVersion":1,"linkedStorages":[{"id":15280,"name":"ecr-e46f1372-production-loc_1796639160934_T1"}],"changedSections":["name"],"conflicts":[],"stale":false,"canDecide":true,"liveGlobalPlans":null,"hints":{"similarTechMaps":[],"openRequests":[]}}
```
