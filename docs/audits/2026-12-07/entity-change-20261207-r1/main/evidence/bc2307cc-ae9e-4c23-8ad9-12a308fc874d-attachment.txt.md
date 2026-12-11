# HTTP Response

```text
HTTP/1.1 200 OK
Cache-Control=no-cache, no-store, max-age=0, must-revalidate
Content-Encoding=gzip
Content-Type=application/json
Date=Mon, 07 Dec 2026 09:16:30 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=origin,access-control-request-method,access-control-request-headers,accept-encoding
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0
Transfer-Encoding=chunked

{"id":40,"type":"UPDATE","status":"NEW","techMapId":5997,"groupId":"fffe1168-268a-45c5-85cd-f69363fdef32","techMapName":"ecr-f31a0b7a-source","techMapVersion":1,"storage":{"id":15176,"name":"ecr-f31a0b7a-production-loc_1796634986990_T1"},"reason":"ecr-f31a0b7a reason","structural":false,"authorName":"Max dfdsfdsfs","createdBy":"vector","createdAt":"2026-12-07T09:16:30.902927829Z","decisionComment":null,"decidedByName":null,"decidedAt":null,"proposed":{"name":"ecr-f31a0b7a-proposed","type":"PRODUCTION","input":[{"resource":{"id":17371,"name":"ecr-f31a0b7a-r0_1796634988001_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":10.0,"weightSpec":null,"adjustableAmount":false},{"resource":{"id":17372,"name":"ecr-f31a0b7a-r1_1796634988323_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":5.0,"weightSpec":null,"adjustableAmount":false}],"output":[{"resource":{"id":17373,"name":"ecr-f31a0b7a-r2_1796634988657_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":1.0,"weightSpec":null,"adjustableAmount":false}],"groups":[]},"base":{"name":"ecr-f31a0b7a-source","type":"PRODUCTION","input":[{"resource":{"id":17371,"name":"ecr-f31a0b7a-r0_1796634988001_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":10.00000,"weightSpec":null,"adjustableAmount":false},{"resource":{"id":17372,"name":"ecr-f31a0b7a-r1_1796634988323_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":5.00000,"weightSpec":null,"adjustableAmount":false}],"output":[{"resource":{"id":17373,"name":"ecr-f31a0b7a-r2_1796634988657_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":1.00000,"weightSpec":null,"adjustableAmount":false}],"groups":[]},"current":{"name":"ecr-f31a0b7a-source","type":"PRODUCTION","input":[{"resource":{"id":17371,"name":"ecr-f31a0b7a-r0_1796634988001_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":10.00000,"weightSpec":null,"adjustableAmount":false},{"resource":{"id":17372,"name":"ecr-f31a0b7a-r1_1796634988323_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":5.00000,"weightSpec":null,"adjustableAmount":false}],"output":[{"resource":{"id":17373,"name":"ecr-f31a0b7a-r2_1796634988657_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":1.00000,"weightSpec":null,"adjustableAmount":false}],"groups":[]},"applied":null,"currentTechMapId":5997,"currentVersion":1,"linkedStorages":[{"id":15176,"name":"ecr-f31a0b7a-production-loc_1796634986990_T1"}],"changedSections":["name"],"conflicts":[],"stale":false,"canDecide":true,"liveGlobalPlans":null,"hints":{"similarTechMaps":[],"openRequests":[]}}
```
