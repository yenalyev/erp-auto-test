# HTTP Response

```text
HTTP/1.1 200 OK
Cache-Control=no-cache, no-store, max-age=0, must-revalidate
Content-Encoding=gzip
Content-Type=application/json
Date=Mon, 07 Dec 2026 09:19:34 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=origin,access-control-request-method,access-control-request-headers,accept-encoding
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0
Transfer-Encoding=chunked

{"id":51,"type":"UPDATE","status":"NEW","techMapId":6019,"groupId":"c982324f-9758-4873-85e7-e75c96e163e1","techMapName":"ecr-6e57905d-source","techMapVersion":1,"storage":{"id":15208,"name":"ecr-6e57905d-production-loc_1796635170567_T1"},"reason":"ecr-6e57905d reason","structural":false,"authorName":"Max dfdsfdsfs","createdBy":"vector","createdAt":"2026-12-07T09:19:33.768291Z","decisionComment":null,"decidedByName":null,"decidedAt":null,"proposed":{"name":"ecr-6e57905d-proposed","type":"PRODUCTION","input":[{"resource":{"id":17414,"name":"ecr-6e57905d-r0_1796635171430_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":10.0,"weightSpec":null,"adjustableAmount":false},{"resource":{"id":17415,"name":"ecr-6e57905d-r1_1796635171698_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":5.0,"weightSpec":null,"adjustableAmount":false}],"output":[{"resource":{"id":17416,"name":"ecr-6e57905d-r2_1796635171992_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":1.0,"weightSpec":null,"adjustableAmount":false}],"groups":[]},"base":{"name":"ecr-6e57905d-source","type":"PRODUCTION","input":[{"resource":{"id":17414,"name":"ecr-6e57905d-r0_1796635171430_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":10.00000,"weightSpec":null,"adjustableAmount":false},{"resource":{"id":17415,"name":"ecr-6e57905d-r1_1796635171698_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":5.00000,"weightSpec":null,"adjustableAmount":false}],"output":[{"resource":{"id":17416,"name":"ecr-6e57905d-r2_1796635171992_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":1.00000,"weightSpec":null,"adjustableAmount":false}],"groups":[]},"current":{"name":"ecr-6e57905d-source","type":"PRODUCTION","input":[{"resource":{"id":17414,"name":"ecr-6e57905d-r0_1796635171430_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":10.00000,"weightSpec":null,"adjustableAmount":false},{"resource":{"id":17415,"name":"ecr-6e57905d-r1_1796635171698_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":5.00000,"weightSpec":null,"adjustableAmount":false}],"output":[{"resource":{"id":17416,"name":"ecr-6e57905d-r2_1796635171992_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":1.00000,"weightSpec":null,"adjustableAmount":false}],"groups":[]},"applied":null,"currentTechMapId":6019,"currentVersion":1,"linkedStorages":[{"id":15208,"name":"ecr-6e57905d-production-loc_1796635170567_T1"}],"changedSections":["name"],"conflicts":[],"stale":false,"canDecide":true,"liveGlobalPlans":null,"hints":{"similarTechMaps":[],"openRequests":[]}}
```
