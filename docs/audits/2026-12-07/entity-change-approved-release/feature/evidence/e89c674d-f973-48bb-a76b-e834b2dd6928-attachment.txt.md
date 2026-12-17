# HTTP Response

```text
HTTP/1.1 200 OK
Cache-Control=no-cache, no-store, max-age=0, must-revalidate
Content-Length=1985
Content-Type=application/json
Date=Mon, 07 Dec 2026 10:24:40 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":62,"type":"UPDATE","status":"REJECTED","techMapId":6042,"groupId":"82e228bf-816c-4de6-ab9b-d79af7652877","techMapName":"ecr-3491a981-source","techMapVersion":1,"storage":{"id":15268,"name":"ecr-3491a981-production-loc_1796639076636_T1"},"reason":"ecr-3491a981 reason","structural":false,"authorName":"Max dfdsfdsfs","createdBy":"vector","createdAt":"2026-12-07T10:24:40.296214Z","decisionComment":"concurrent false","decidedByName":"Max dfdsfdsfs","decidedAt":"2026-12-07T10:24:40.956674453Z","proposed":{"name":"ecr-3491a981-proposed","type":"PRODUCTION","input":[{"resource":{"id":17486,"name":"ecr-3491a981-r0_1796639077583_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":10.0,"weightSpec":null,"adjustableAmount":false},{"resource":{"id":17487,"name":"ecr-3491a981-r1_1796639077920_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":5.0,"weightSpec":null,"adjustableAmount":false}],"output":[{"resource":{"id":17488,"name":"ecr-3491a981-r2_1796639078319_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":1.0,"weightSpec":null,"adjustableAmount":false}],"groups":[]},"base":{"name":"ecr-3491a981-source","type":"PRODUCTION","input":[{"resource":{"id":17486,"name":"ecr-3491a981-r0_1796639077583_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":10.00000,"weightSpec":null,"adjustableAmount":false},{"resource":{"id":17487,"name":"ecr-3491a981-r1_1796639077920_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":5.00000,"weightSpec":null,"adjustableAmount":false}],"output":[{"resource":{"id":17488,"name":"ecr-3491a981-r2_1796639078319_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":1.00000,"weightSpec":null,"adjustableAmount":false}],"groups":[]},"current":null,"applied":null,"currentTechMapId":null,"currentVersion":null,"linkedStorages":null,"changedSections":["name"],"conflicts":null,"stale":false,"canDecide":false,"liveGlobalPlans":null,"hints":null}
```
