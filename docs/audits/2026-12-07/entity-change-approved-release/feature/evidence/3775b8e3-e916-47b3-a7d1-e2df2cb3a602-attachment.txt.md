# HTTP Response

```text
HTTP/1.1 200 OK
Cache-Control=no-cache, no-store, max-age=0, must-revalidate
Content-Length=1972
Content-Type=application/json
Date=Mon, 07 Dec 2026 10:27:06 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":70,"type":"UPDATE","status":"CANCELLED","techMapId":6058,"groupId":"a738c9fa-6f5f-422e-bf54-369909a9e74a","techMapName":"ecr-d70b1d3b-source","techMapVersion":1,"storage":{"id":15284,"name":"ecr-d70b1d3b-production-loc_1796639201382_T1"},"reason":"ecr-d70b1d3b reason","structural":false,"authorName":"Max dfdsfdsfs","createdBy":"vector","createdAt":"2026-12-07T10:26:45.520090Z","decisionComment":null,"decidedByName":"Max dfdsfdsfs","decidedAt":"2026-12-07T10:27:06.626656446Z","proposed":{"name":"ecr-d70b1d3b-proposed","type":"PRODUCTION","input":[{"resource":{"id":17510,"name":"ecr-d70b1d3b-r0_1796639202524_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":10.0,"weightSpec":null,"adjustableAmount":false},{"resource":{"id":17511,"name":"ecr-d70b1d3b-r1_1796639202948_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":5.0,"weightSpec":null,"adjustableAmount":false}],"output":[{"resource":{"id":17512,"name":"ecr-d70b1d3b-r2_1796639203285_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":1.0,"weightSpec":null,"adjustableAmount":false}],"groups":[]},"base":{"name":"ecr-d70b1d3b-source","type":"PRODUCTION","input":[{"resource":{"id":17510,"name":"ecr-d70b1d3b-r0_1796639202524_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":10.00000,"weightSpec":null,"adjustableAmount":false},{"resource":{"id":17511,"name":"ecr-d70b1d3b-r1_1796639202948_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":5.00000,"weightSpec":null,"adjustableAmount":false}],"output":[{"resource":{"id":17512,"name":"ecr-d70b1d3b-r2_1796639203285_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":1.00000,"weightSpec":null,"adjustableAmount":false}],"groups":[]},"current":null,"applied":null,"currentTechMapId":null,"currentVersion":null,"linkedStorages":null,"changedSections":["name"],"conflicts":null,"stale":false,"canDecide":false,"liveGlobalPlans":null,"hints":null}
```
