# HTTP Response

```text
HTTP/1.1 200 OK
Cache-Control=no-cache, no-store, max-age=0, must-revalidate
Content-Encoding=gzip
Content-Type=application/json
Date=Mon, 07 Dec 2026 10:24:26 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=origin,access-control-request-method,access-control-request-headers,accept-encoding
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0
Transfer-Encoding=chunked

{"id":61,"type":"UPDATE","status":"NEW","techMapId":6040,"groupId":"4e42a97b-f8e2-4acc-a787-df9bcacc1576","techMapName":"ecr-832ead6b-source","techMapVersion":1,"storage":{"id":15266,"name":"ecr-832ead6b-production-loc_1796639062590_T1"},"reason":"ecr-832ead6b reason","structural":false,"authorName":"Max dfdsfdsfs","createdBy":"vector","createdAt":"2026-12-07T10:24:26.239511Z","decisionComment":null,"decidedByName":null,"decidedAt":null,"proposed":{"name":"ecr-832ead6b-proposed","type":"PRODUCTION","input":[{"resource":{"id":17483,"name":"ecr-832ead6b-r0_1796639063529_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":10.0,"weightSpec":null,"adjustableAmount":false},{"resource":{"id":17484,"name":"ecr-832ead6b-r1_1796639063861_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":5.0,"weightSpec":null,"adjustableAmount":false}],"output":[{"resource":{"id":17485,"name":"ecr-832ead6b-r2_1796639064179_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":1.0,"weightSpec":null,"adjustableAmount":false}],"groups":[]},"base":{"name":"ecr-832ead6b-source","type":"PRODUCTION","input":[{"resource":{"id":17483,"name":"ecr-832ead6b-r0_1796639063529_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":10.00000,"weightSpec":null,"adjustableAmount":false},{"resource":{"id":17484,"name":"ecr-832ead6b-r1_1796639063861_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":5.00000,"weightSpec":null,"adjustableAmount":false}],"output":[{"resource":{"id":17485,"name":"ecr-832ead6b-r2_1796639064179_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":1.00000,"weightSpec":null,"adjustableAmount":false}],"groups":[]},"current":{"name":"ecr-832ead6b-source","type":"PRODUCTION","input":[{"resource":{"id":17483,"name":"ecr-832ead6b-r0_1796639063529_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":10.00000,"weightSpec":null,"adjustableAmount":false},{"resource":{"id":17484,"name":"ecr-832ead6b-r1_1796639063861_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":5.00000,"weightSpec":null,"adjustableAmount":false}],"output":[{"resource":{"id":17485,"name":"ecr-832ead6b-r2_1796639064179_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":1.00000,"weightSpec":null,"adjustableAmount":false}],"groups":[]},"applied":null,"currentTechMapId":6040,"currentVersion":1,"linkedStorages":[{"id":15266,"name":"ecr-832ead6b-production-loc_1796639062590_T1"}],"changedSections":["name"],"conflicts":[],"stale":false,"canDecide":true,"liveGlobalPlans":null,"hints":{"similarTechMaps":[],"openRequests":[]}}
```
