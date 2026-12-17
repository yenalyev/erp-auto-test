# HTTP Response

```text
HTTP/1.1 200 OK
Cache-Control=no-cache, no-store, max-age=0, must-revalidate
Content-Encoding=gzip
Content-Type=application/json
Date=Mon, 07 Dec 2026 10:26:33 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=origin,access-control-request-method,access-control-request-headers,accept-encoding
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0
Transfer-Encoding=chunked

{"id":69,"type":"UPDATE","status":"NEW","techMapId":6056,"groupId":"c30bda89-3732-4117-80e6-b11f73032343","techMapName":"ecr-7b993410-source","techMapVersion":1,"storage":{"id":15282,"name":"ecr-7b993410-production-loc_1796639165515_T1"},"reason":"ecr-7b993410 reason","structural":false,"authorName":"Max dfdsfdsfs","createdBy":"vector","createdAt":"2026-12-07T10:26:09.248507Z","decisionComment":null,"decidedByName":null,"decidedAt":null,"proposed":{"name":"ecr-7b993410-proposed","type":"PRODUCTION","input":[{"resource":{"id":17507,"name":"ecr-7b993410-r0_1796639166744_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":10.0,"weightSpec":null,"adjustableAmount":false},{"resource":{"id":17508,"name":"ecr-7b993410-r1_1796639167079_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":5.0,"weightSpec":null,"adjustableAmount":false}],"output":[{"resource":{"id":17509,"name":"ecr-7b993410-r2_1796639167404_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":1.0,"weightSpec":null,"adjustableAmount":false}],"groups":[]},"base":{"name":"ecr-7b993410-source","type":"PRODUCTION","input":[{"resource":{"id":17507,"name":"ecr-7b993410-r0_1796639166744_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":10.00000,"weightSpec":null,"adjustableAmount":false},{"resource":{"id":17508,"name":"ecr-7b993410-r1_1796639167079_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":5.00000,"weightSpec":null,"adjustableAmount":false}],"output":[{"resource":{"id":17509,"name":"ecr-7b993410-r2_1796639167404_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":1.00000,"weightSpec":null,"adjustableAmount":false}],"groups":[]},"current":{"name":"ecr-7b993410-source","type":"PRODUCTION","input":[{"resource":{"id":17507,"name":"ecr-7b993410-r0_1796639166744_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":10.00000,"weightSpec":null,"adjustableAmount":false},{"resource":{"id":17508,"name":"ecr-7b993410-r1_1796639167079_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":5.00000,"weightSpec":null,"adjustableAmount":false}],"output":[{"resource":{"id":17509,"name":"ecr-7b993410-r2_1796639167404_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":1.00000,"weightSpec":null,"adjustableAmount":false}],"groups":[]},"applied":null,"currentTechMapId":6056,"currentVersion":1,"linkedStorages":[{"id":15282,"name":"ecr-7b993410-production-loc_1796639165515_T1"}],"changedSections":["name"],"conflicts":[],"stale":false,"canDecide":true,"liveGlobalPlans":null,"hints":{"similarTechMaps":[],"openRequests":[]}}
```
