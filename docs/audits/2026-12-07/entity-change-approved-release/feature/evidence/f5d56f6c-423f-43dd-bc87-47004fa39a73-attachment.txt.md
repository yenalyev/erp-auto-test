# HTTP Response

```text
HTTP/1.1 200 OK
Cache-Control=no-cache, no-store, max-age=0, must-revalidate
Content-Length=2011
Content-Type=application/json
Date=Mon, 07 Dec 2026 10:25:34 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":66,"type":"UPDATE","status":"REJECTED","techMapId":6050,"groupId":"d463a346-ed0a-45a2-80f8-9110425f2298","techMapName":"ecr-eed9fc96-source","techMapVersion":1,"storage":{"id":15276,"name":"ecr-eed9fc96-production-loc_1796639130492_T1"},"reason":"ecr-eed9fc96 reason","structural":false,"authorName":"Max dfdsfdsfs","createdBy":"vector","createdAt":"2026-12-07T10:25:33.791887Z","decisionComment":"Причина відмови ecr-eed9fc96","decidedByName":"Max dfdsfdsfs","decidedAt":"2026-12-07T10:25:34.175011569Z","proposed":{"name":"ecr-eed9fc96-proposed","type":"PRODUCTION","input":[{"resource":{"id":17498,"name":"ecr-eed9fc96-r0_1796639131422_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":10.0,"weightSpec":null,"adjustableAmount":false},{"resource":{"id":17499,"name":"ecr-eed9fc96-r1_1796639131705_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":5.0,"weightSpec":null,"adjustableAmount":false}],"output":[{"resource":{"id":17500,"name":"ecr-eed9fc96-r2_1796639132039_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":1.0,"weightSpec":null,"adjustableAmount":false}],"groups":[]},"base":{"name":"ecr-eed9fc96-source","type":"PRODUCTION","input":[{"resource":{"id":17498,"name":"ecr-eed9fc96-r0_1796639131422_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":10.00000,"weightSpec":null,"adjustableAmount":false},{"resource":{"id":17499,"name":"ecr-eed9fc96-r1_1796639131705_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":5.00000,"weightSpec":null,"adjustableAmount":false}],"output":[{"resource":{"id":17500,"name":"ecr-eed9fc96-r2_1796639132039_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":1.00000,"weightSpec":null,"adjustableAmount":false}],"groups":[]},"current":null,"applied":null,"currentTechMapId":null,"currentVersion":null,"linkedStorages":null,"changedSections":["name"],"conflicts":null,"stale":false,"canDecide":false,"liveGlobalPlans":null,"hints":null}
```
