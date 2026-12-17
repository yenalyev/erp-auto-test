# HTTP Response

```text
HTTP/1.1 200 OK
Cache-Control=no-cache, no-store, max-age=0, must-revalidate
Content-Length=1972
Content-Type=application/json
Date=Mon, 07 Dec 2026 10:25:53 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":67,"type":"UPDATE","status":"CANCELLED","techMapId":6052,"groupId":"6b763616-c32d-469e-82d0-a99b357c4285","techMapName":"ecr-8004b4c1-source","techMapVersion":1,"storage":{"id":15278,"name":"ecr-8004b4c1-production-loc_1796639143504_T1"},"reason":"ecr-8004b4c1 reason","structural":false,"authorName":"Max dfdsfdsfs","createdBy":"vector","createdAt":"2026-12-07T10:25:50.028861Z","decisionComment":null,"decidedByName":"Max dfdsfdsfs","decidedAt":"2026-12-07T10:25:53.765867723Z","proposed":{"name":"ecr-8004b4c1-proposed","type":"PRODUCTION","input":[{"resource":{"id":17501,"name":"ecr-8004b4c1-r0_1796639144456_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":10.0,"weightSpec":null,"adjustableAmount":false},{"resource":{"id":17502,"name":"ecr-8004b4c1-r1_1796639144726_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":5.0,"weightSpec":null,"adjustableAmount":false}],"output":[{"resource":{"id":17503,"name":"ecr-8004b4c1-r2_1796639145038_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":1.0,"weightSpec":null,"adjustableAmount":false}],"groups":[]},"base":{"name":"ecr-8004b4c1-source","type":"PRODUCTION","input":[{"resource":{"id":17501,"name":"ecr-8004b4c1-r0_1796639144456_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":10.00000,"weightSpec":null,"adjustableAmount":false},{"resource":{"id":17502,"name":"ecr-8004b4c1-r1_1796639144726_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":5.00000,"weightSpec":null,"adjustableAmount":false}],"output":[{"resource":{"id":17503,"name":"ecr-8004b4c1-r2_1796639145038_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":1.00000,"weightSpec":null,"adjustableAmount":false}],"groups":[]},"current":null,"applied":null,"currentTechMapId":null,"currentVersion":null,"linkedStorages":null,"changedSections":["name"],"conflicts":null,"stale":false,"canDecide":false,"liveGlobalPlans":null,"hints":null}
```
