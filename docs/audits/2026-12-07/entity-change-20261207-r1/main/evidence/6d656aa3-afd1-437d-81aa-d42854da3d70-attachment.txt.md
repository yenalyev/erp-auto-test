# HTTP Response

```text
HTTP/1.1 200 OK
Cache-Control=no-cache, no-store, max-age=0, must-revalidate
Content-Encoding=gzip
Content-Type=application/json
Date=Mon, 07 Dec 2026 09:16:16 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=origin,access-control-request-method,access-control-request-headers,accept-encoding
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0
Transfer-Encoding=chunked

{"id":39,"type":"UPDATE","status":"NEW","techMapId":5995,"groupId":"0adcb78c-2662-4159-b1d1-a1c191973791","techMapName":"ecr-4e78763f-source","techMapVersion":1,"storage":{"id":15174,"name":"ecr-4e78763f-production-loc_1796634972899_T1"},"reason":"ecr-4e78763f reason","structural":false,"authorName":"Max dfdsfdsfs","createdBy":"vector","createdAt":"2026-12-07T09:16:16.695356810Z","decisionComment":null,"decidedByName":null,"decidedAt":null,"proposed":{"name":"ecr-4e78763f-proposed","type":"PRODUCTION","input":[{"resource":{"id":17368,"name":"ecr-4e78763f-r0_1796634973945_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":10.0,"weightSpec":null,"adjustableAmount":false},{"resource":{"id":17369,"name":"ecr-4e78763f-r1_1796634974293_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":5.0,"weightSpec":null,"adjustableAmount":false}],"output":[{"resource":{"id":17370,"name":"ecr-4e78763f-r2_1796634974628_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":1.0,"weightSpec":null,"adjustableAmount":false}],"groups":[]},"base":{"name":"ecr-4e78763f-source","type":"PRODUCTION","input":[{"resource":{"id":17368,"name":"ecr-4e78763f-r0_1796634973945_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":10.00000,"weightSpec":null,"adjustableAmount":false},{"resource":{"id":17369,"name":"ecr-4e78763f-r1_1796634974293_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":5.00000,"weightSpec":null,"adjustableAmount":false}],"output":[{"resource":{"id":17370,"name":"ecr-4e78763f-r2_1796634974628_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":1.00000,"weightSpec":null,"adjustableAmount":false}],"groups":[]},"current":{"name":"ecr-4e78763f-source","type":"PRODUCTION","input":[{"resource":{"id":17368,"name":"ecr-4e78763f-r0_1796634973945_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":10.00000,"weightSpec":null,"adjustableAmount":false},{"resource":{"id":17369,"name":"ecr-4e78763f-r1_1796634974293_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":5.00000,"weightSpec":null,"adjustableAmount":false}],"output":[{"resource":{"id":17370,"name":"ecr-4e78763f-r2_1796634974628_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":1.00000,"weightSpec":null,"adjustableAmount":false}],"groups":[]},"applied":null,"currentTechMapId":5995,"currentVersion":1,"linkedStorages":[{"id":15174,"name":"ecr-4e78763f-production-loc_1796634972899_T1"}],"changedSections":["name"],"conflicts":[],"stale":false,"canDecide":true,"liveGlobalPlans":null,"hints":{"similarTechMaps":[],"openRequests":[]}}
```
