# HTTP Response

```text
HTTP/1.1 200 OK
Cache-Control=no-cache, no-store, max-age=0, must-revalidate
Content-Length=1996
Content-Type=application/json
Date=Mon, 07 Dec 2026 09:19:57 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":52,"type":"UPDATE","status":"REJECTED","techMapId":6021,"groupId":"26f5d86f-123d-49ce-8d33-e21b3ec1d875","techMapName":"ecr-900673cc-source","techMapVersion":1,"storage":{"id":15210,"name":"ecr-900673cc-production-loc_1796635176945_T1"},"reason":"ecr-900673cc reason","structural":false,"authorName":"Max dfdsfdsfs","createdBy":"vector","createdAt":"2026-12-07T09:19:40.541997Z","decisionComment":"ecr-900673cc UI відмова","decidedByName":"Max dfdsfdsfs","decidedAt":"2026-12-07T09:19:53.277355Z","proposed":{"name":"ecr-900673cc-proposed","type":"PRODUCTION","input":[{"resource":{"id":17417,"name":"ecr-900673cc-r0_1796635177924_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":10.0,"weightSpec":null,"adjustableAmount":false},{"resource":{"id":17418,"name":"ecr-900673cc-r1_1796635178187_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":5.0,"weightSpec":null,"adjustableAmount":false}],"output":[{"resource":{"id":17419,"name":"ecr-900673cc-r2_1796635178521_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":1.0,"weightSpec":null,"adjustableAmount":false}],"groups":[]},"base":{"name":"ecr-900673cc-source","type":"PRODUCTION","input":[{"resource":{"id":17417,"name":"ecr-900673cc-r0_1796635177924_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":10.00000,"weightSpec":null,"adjustableAmount":false},{"resource":{"id":17418,"name":"ecr-900673cc-r1_1796635178187_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":5.00000,"weightSpec":null,"adjustableAmount":false}],"output":[{"resource":{"id":17419,"name":"ecr-900673cc-r2_1796635178521_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":1.00000,"weightSpec":null,"adjustableAmount":false}],"groups":[]},"current":null,"applied":null,"currentTechMapId":null,"currentVersion":null,"linkedStorages":null,"changedSections":["name"],"conflicts":null,"stale":false,"canDecide":false,"liveGlobalPlans":null,"hints":null}
```
