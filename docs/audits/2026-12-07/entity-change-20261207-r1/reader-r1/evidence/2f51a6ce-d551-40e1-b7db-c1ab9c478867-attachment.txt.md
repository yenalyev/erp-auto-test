# HTTP Response

```text
HTTP/1.1 200 OK
Cache-Control=no-cache, no-store, max-age=0, must-revalidate
Content-Encoding=gzip
Content-Type=application/json
Date=Mon, 07 Dec 2026 09:20:23 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=origin,access-control-request-method,access-control-request-headers,accept-encoding
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0
Transfer-Encoding=chunked

{"id":53,"type":"UPDATE","status":"NEW","techMapId":6023,"groupId":"79597e40-2695-4dfd-a3d4-d714d2dff322","techMapName":"ecr-61dfa7dd-source","techMapVersion":1,"storage":{"id":15212,"name":"ecr-61dfa7dd-production-loc_1796635202637_T1"},"reason":"ecr-61dfa7dd reason","structural":false,"authorName":"Max dfdsfdsfs","createdBy":"vector","createdAt":"2026-12-07T09:20:06.178195Z","decisionComment":null,"decidedByName":null,"decidedAt":null,"proposed":{"name":"ecr-61dfa7dd-proposed","type":"PRODUCTION","input":[{"resource":{"id":17420,"name":"ecr-61dfa7dd-r0_1796635203521_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":10.0,"weightSpec":null,"adjustableAmount":false},{"resource":{"id":17421,"name":"ecr-61dfa7dd-r1_1796635203790_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":5.0,"weightSpec":null,"adjustableAmount":false}],"output":[{"resource":{"id":17422,"name":"ecr-61dfa7dd-r2_1796635204056_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":1.0,"weightSpec":null,"adjustableAmount":false}],"groups":[]},"base":{"name":"ecr-61dfa7dd-source","type":"PRODUCTION","input":[{"resource":{"id":17420,"name":"ecr-61dfa7dd-r0_1796635203521_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":10.00000,"weightSpec":null,"adjustableAmount":false},{"resource":{"id":17421,"name":"ecr-61dfa7dd-r1_1796635203790_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":5.00000,"weightSpec":null,"adjustableAmount":false}],"output":[{"resource":{"id":17422,"name":"ecr-61dfa7dd-r2_1796635204056_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":1.00000,"weightSpec":null,"adjustableAmount":false}],"groups":[]},"current":{"name":"ecr-61dfa7dd-source","type":"PRODUCTION","input":[{"resource":{"id":17420,"name":"ecr-61dfa7dd-r0_1796635203521_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":10.00000,"weightSpec":null,"adjustableAmount":false},{"resource":{"id":17421,"name":"ecr-61dfa7dd-r1_1796635203790_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":5.00000,"weightSpec":null,"adjustableAmount":false}],"output":[{"resource":{"id":17422,"name":"ecr-61dfa7dd-r2_1796635204056_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":1.00000,"weightSpec":null,"adjustableAmount":false}],"groups":[]},"applied":null,"currentTechMapId":6023,"currentVersion":1,"linkedStorages":[{"id":15212,"name":"ecr-61dfa7dd-production-loc_1796635202637_T1"}],"changedSections":["name"],"conflicts":[],"stale":false,"canDecide":true,"liveGlobalPlans":null,"hints":{"similarTechMaps":[],"openRequests":[]}}
```
