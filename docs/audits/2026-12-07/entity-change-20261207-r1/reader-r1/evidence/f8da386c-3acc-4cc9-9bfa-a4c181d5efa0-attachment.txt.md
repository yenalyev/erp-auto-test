# HTTP Response

```text
HTTP/1.1 200 OK
Cache-Control=no-cache, no-store, max-age=0, must-revalidate
Content-Length=1972
Content-Type=application/json
Date=Mon, 07 Dec 2026 09:19:55 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":51,"type":"UPDATE","status":"CANCELLED","techMapId":6019,"groupId":"c982324f-9758-4873-85e7-e75c96e163e1","techMapName":"ecr-6e57905d-source","techMapVersion":1,"storage":{"id":15208,"name":"ecr-6e57905d-production-loc_1796635170567_T1"},"reason":"ecr-6e57905d reason","structural":false,"authorName":"Max dfdsfdsfs","createdBy":"vector","createdAt":"2026-12-07T09:19:33.768291Z","decisionComment":null,"decidedByName":"Max dfdsfdsfs","decidedAt":"2026-12-07T09:19:55.176052010Z","proposed":{"name":"ecr-6e57905d-proposed","type":"PRODUCTION","input":[{"resource":{"id":17414,"name":"ecr-6e57905d-r0_1796635171430_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":10.0,"weightSpec":null,"adjustableAmount":false},{"resource":{"id":17415,"name":"ecr-6e57905d-r1_1796635171698_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":5.0,"weightSpec":null,"adjustableAmount":false}],"output":[{"resource":{"id":17416,"name":"ecr-6e57905d-r2_1796635171992_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":1.0,"weightSpec":null,"adjustableAmount":false}],"groups":[]},"base":{"name":"ecr-6e57905d-source","type":"PRODUCTION","input":[{"resource":{"id":17414,"name":"ecr-6e57905d-r0_1796635171430_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":10.00000,"weightSpec":null,"adjustableAmount":false},{"resource":{"id":17415,"name":"ecr-6e57905d-r1_1796635171698_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":5.00000,"weightSpec":null,"adjustableAmount":false}],"output":[{"resource":{"id":17416,"name":"ecr-6e57905d-r2_1796635171992_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":1.00000,"weightSpec":null,"adjustableAmount":false}],"groups":[]},"current":null,"applied":null,"currentTechMapId":null,"currentVersion":null,"linkedStorages":null,"changedSections":["name"],"conflicts":null,"stale":false,"canDecide":false,"liveGlobalPlans":null,"hints":null}
```
