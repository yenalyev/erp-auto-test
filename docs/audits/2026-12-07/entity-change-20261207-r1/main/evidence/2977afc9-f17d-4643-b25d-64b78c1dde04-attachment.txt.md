# HTTP Response

```text
HTTP/1.1 200 OK
Cache-Control=no-cache, no-store, max-age=0, must-revalidate
Content-Encoding=gzip
Content-Type=application/json
Date=Mon, 07 Dec 2026 09:16:58 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=origin,access-control-request-method,access-control-request-headers,accept-encoding
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0
Transfer-Encoding=chunked

{"id":42,"type":"UPDATE","status":"NEW","techMapId":6001,"groupId":"36ee744d-433f-4a80-b439-f971e16c60df","techMapName":"ecr-d7cfdccc-source","techMapVersion":1,"storage":{"id":15180,"name":"ecr-d7cfdccc-production-loc_1796635014753_T1"},"reason":"ecr-d7cfdccc reason","structural":false,"authorName":"Max dfdsfdsfs","createdBy":"vector","createdAt":"2026-12-07T09:16:58.584272189Z","decisionComment":null,"decidedByName":null,"decidedAt":null,"proposed":{"name":"ecr-d7cfdccc-proposed","type":"PRODUCTION","input":[{"resource":{"id":17377,"name":"ecr-d7cfdccc-r0_1796635015911_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":10.0,"weightSpec":null,"adjustableAmount":false},{"resource":{"id":17378,"name":"ecr-d7cfdccc-r1_1796635016261_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":5.0,"weightSpec":null,"adjustableAmount":false}],"output":[{"resource":{"id":17379,"name":"ecr-d7cfdccc-r2_1796635016587_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":1.0,"weightSpec":null,"adjustableAmount":false}],"groups":[]},"base":{"name":"ecr-d7cfdccc-source","type":"PRODUCTION","input":[{"resource":{"id":17377,"name":"ecr-d7cfdccc-r0_1796635015911_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":10.00000,"weightSpec":null,"adjustableAmount":false},{"resource":{"id":17378,"name":"ecr-d7cfdccc-r1_1796635016261_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":5.00000,"weightSpec":null,"adjustableAmount":false}],"output":[{"resource":{"id":17379,"name":"ecr-d7cfdccc-r2_1796635016587_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":1.00000,"weightSpec":null,"adjustableAmount":false}],"groups":[]},"current":{"name":"ecr-d7cfdccc-source","type":"PRODUCTION","input":[{"resource":{"id":17377,"name":"ecr-d7cfdccc-r0_1796635015911_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":10.00000,"weightSpec":null,"adjustableAmount":false},{"resource":{"id":17378,"name":"ecr-d7cfdccc-r1_1796635016261_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":5.00000,"weightSpec":null,"adjustableAmount":false}],"output":[{"resource":{"id":17379,"name":"ecr-d7cfdccc-r2_1796635016587_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":1.00000,"weightSpec":null,"adjustableAmount":false}],"groups":[]},"applied":null,"currentTechMapId":6001,"currentVersion":1,"linkedStorages":[{"id":15180,"name":"ecr-d7cfdccc-production-loc_1796635014753_T1"}],"changedSections":["name"],"conflicts":[],"stale":false,"canDecide":true,"liveGlobalPlans":null,"hints":{"similarTechMaps":[],"openRequests":[]}}
```
