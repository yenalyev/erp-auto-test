# HTTP Response

```text
HTTP/1.1 200 OK
Cache-Control=no-cache, no-store, max-age=0, must-revalidate
Content-Encoding=gzip
Content-Type=application/json
Date=Mon, 07 Dec 2026 10:27:44 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=origin,access-control-request-method,access-control-request-headers,accept-encoding
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0
Transfer-Encoding=chunked

{"id":72,"type":"UPDATE","status":"NEW","techMapId":6062,"groupId":"0d69dcdc-72e0-4c63-ae66-54bd0812c03b","techMapName":"ecr-6c6dec92-source","techMapVersion":1,"storage":{"id":15290,"name":"ecr-6c6dec92-production-loc_1796639261419_T1"},"reason":"ecr-6c6dec92 reason","structural":false,"authorName":"Max dfdsfdsfs","createdBy":"vector","createdAt":"2026-12-07T10:27:44.742811199Z","decisionComment":null,"decidedByName":null,"decidedAt":null,"proposed":{"name":"ecr-6c6dec92-proposed","type":"PRODUCTION","input":[{"resource":{"id":17518,"name":"ecr-6c6dec92-r0_1796639262323_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":10.0,"weightSpec":null,"adjustableAmount":false},{"resource":{"id":17519,"name":"ecr-6c6dec92-r1_1796639262645_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":5.0,"weightSpec":null,"adjustableAmount":false}],"output":[{"resource":{"id":17520,"name":"ecr-6c6dec92-r2_1796639262959_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":1.0,"weightSpec":null,"adjustableAmount":false}],"groups":[]},"base":{"name":"ecr-6c6dec92-source","type":"PRODUCTION","input":[{"resource":{"id":17518,"name":"ecr-6c6dec92-r0_1796639262323_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":10.00000,"weightSpec":null,"adjustableAmount":false},{"resource":{"id":17519,"name":"ecr-6c6dec92-r1_1796639262645_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":5.00000,"weightSpec":null,"adjustableAmount":false}],"output":[{"resource":{"id":17520,"name":"ecr-6c6dec92-r2_1796639262959_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":1.00000,"weightSpec":null,"adjustableAmount":false}],"groups":[]},"current":{"name":"ecr-6c6dec92-source","type":"PRODUCTION","input":[{"resource":{"id":17518,"name":"ecr-6c6dec92-r0_1796639262323_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":10.00000,"weightSpec":null,"adjustableAmount":false},{"resource":{"id":17519,"name":"ecr-6c6dec92-r1_1796639262645_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":5.00000,"weightSpec":null,"adjustableAmount":false}],"output":[{"resource":{"id":17520,"name":"ecr-6c6dec92-r2_1796639262959_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":1.00000,"weightSpec":null,"adjustableAmount":false}],"groups":[]},"applied":null,"currentTechMapId":6062,"currentVersion":1,"linkedStorages":[{"id":15290,"name":"ecr-6c6dec92-production-loc_1796639261419_T1"}],"changedSections":["name"],"conflicts":[],"stale":false,"canDecide":true,"liveGlobalPlans":null,"hints":{"similarTechMaps":[],"openRequests":[]}}
```
