# HTTP Response

```text
HTTP/1.1 200 OK
Cache-Control=no-cache, no-store, max-age=0, must-revalidate
Content-Encoding=gzip
Content-Type=application/json
Date=Mon, 07 Dec 2026 09:22:32 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=origin,access-control-request-method,access-control-request-headers,accept-encoding
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0
Transfer-Encoding=chunked

{"id":56,"type":"UPDATE","status":"NEW","techMapId":6029,"groupId":"d5733e5f-b376-4393-99ee-66397ecdb18f","techMapName":"ecr-547a71d4-source","techMapVersion":1,"storage":{"id":15226,"name":"ecr-547a71d4-production-loc_1796635348555_T1"},"reason":"ecr-547a71d4 reason","structural":false,"authorName":"Max dfdsfdsfs","createdBy":"vector","createdAt":"2026-12-07T09:22:32.297665142Z","decisionComment":null,"decidedByName":null,"decidedAt":null,"proposed":{"name":"ecr-547a71d4-proposed","type":"PRODUCTION","input":[{"resource":{"id":17437,"name":"ecr-547a71d4-r0_1796635349642_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":10.0,"weightSpec":null,"adjustableAmount":false},{"resource":{"id":17438,"name":"ecr-547a71d4-r1_1796635349990_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":5.0,"weightSpec":null,"adjustableAmount":false}],"output":[{"resource":{"id":17439,"name":"ecr-547a71d4-r2_1796635350308_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":1.0,"weightSpec":null,"adjustableAmount":false}],"groups":[]},"base":{"name":"ecr-547a71d4-source","type":"PRODUCTION","input":[{"resource":{"id":17437,"name":"ecr-547a71d4-r0_1796635349642_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":10.00000,"weightSpec":null,"adjustableAmount":false},{"resource":{"id":17438,"name":"ecr-547a71d4-r1_1796635349990_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":5.00000,"weightSpec":null,"adjustableAmount":false}],"output":[{"resource":{"id":17439,"name":"ecr-547a71d4-r2_1796635350308_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":1.00000,"weightSpec":null,"adjustableAmount":false}],"groups":[]},"current":{"name":"ecr-547a71d4-source","type":"PRODUCTION","input":[{"resource":{"id":17437,"name":"ecr-547a71d4-r0_1796635349642_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":10.00000,"weightSpec":null,"adjustableAmount":false},{"resource":{"id":17438,"name":"ecr-547a71d4-r1_1796635349990_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":5.00000,"weightSpec":null,"adjustableAmount":false}],"output":[{"resource":{"id":17439,"name":"ecr-547a71d4-r2_1796635350308_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":1.00000,"weightSpec":null,"adjustableAmount":false}],"groups":[]},"applied":null,"currentTechMapId":6029,"currentVersion":1,"linkedStorages":[{"id":15226,"name":"ecr-547a71d4-production-loc_1796635348555_T1"}],"changedSections":["name"],"conflicts":[],"stale":false,"canDecide":true,"liveGlobalPlans":null,"hints":{"similarTechMaps":[],"openRequests":[]}}
```
