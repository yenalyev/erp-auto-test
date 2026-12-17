# HTTP Response

```text
HTTP/1.1 200 OK
Cache-Control=no-cache, no-store, max-age=0, must-revalidate
Content-Length=1972
Content-Type=application/json
Date=Mon, 07 Dec 2026 10:23:58 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":59,"type":"UPDATE","status":"CANCELLED","techMapId":6035,"groupId":"5e9e9132-346b-40fc-9341-289c56a671da","techMapName":"ecr-21900f41-source","techMapVersion":1,"storage":{"id":15262,"name":"ecr-21900f41-production-loc_1796639031075_T1"},"reason":"ecr-21900f41 reason","structural":false,"authorName":"Max dfdsfdsfs","createdBy":"vector","createdAt":"2026-12-07T10:23:54.953809Z","decisionComment":null,"decidedByName":"Max dfdsfdsfs","decidedAt":"2026-12-07T10:23:58.665820172Z","proposed":{"name":"ecr-21900f41-proposed","type":"PRODUCTION","input":[{"resource":{"id":17477,"name":"ecr-21900f41-r0_1796639032092_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":10.0,"weightSpec":null,"adjustableAmount":false},{"resource":{"id":17478,"name":"ecr-21900f41-r1_1796639032423_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":5.0,"weightSpec":null,"adjustableAmount":false}],"output":[{"resource":{"id":17479,"name":"ecr-21900f41-r2_1796639032743_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":1.0,"weightSpec":null,"adjustableAmount":false}],"groups":[]},"base":{"name":"ecr-21900f41-source","type":"PRODUCTION","input":[{"resource":{"id":17477,"name":"ecr-21900f41-r0_1796639032092_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":10.00000,"weightSpec":null,"adjustableAmount":false},{"resource":{"id":17478,"name":"ecr-21900f41-r1_1796639032423_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":5.00000,"weightSpec":null,"adjustableAmount":false}],"output":[{"resource":{"id":17479,"name":"ecr-21900f41-r2_1796639032743_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":1.00000,"weightSpec":null,"adjustableAmount":false}],"groups":[]},"current":null,"applied":null,"currentTechMapId":null,"currentVersion":null,"linkedStorages":null,"changedSections":["name"],"conflicts":null,"stale":false,"canDecide":false,"liveGlobalPlans":null,"hints":null}
```
