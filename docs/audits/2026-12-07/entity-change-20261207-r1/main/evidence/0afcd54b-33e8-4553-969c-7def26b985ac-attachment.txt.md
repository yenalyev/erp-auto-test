# HTTP Response

```text
HTTP/1.1 200 OK
Cache-Control=no-cache, no-store, max-age=0, must-revalidate
Content-Encoding=gzip
Content-Type=application/json
Date=Mon, 07 Dec 2026 09:15:45 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=origin,access-control-request-method,access-control-request-headers,accept-encoding
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0
Transfer-Encoding=chunked

{"id":37,"type":"UPDATE","status":"NEW","techMapId":5990,"groupId":"18da5965-7e25-411e-8448-fecf0936d837","techMapName":"ecr-33f466f1-source","techMapVersion":1,"storage":{"id":15170,"name":"ecr-33f466f1-production-loc_1796634941084_T1"},"reason":"ecr-33f466f1 reason","structural":false,"authorName":"Max dfdsfdsfs","createdBy":"vector","createdAt":"2026-12-07T09:15:45.016147574Z","decisionComment":null,"decidedByName":null,"decidedAt":null,"proposed":{"name":"ecr-33f466f1-proposed","type":"PRODUCTION","input":[{"resource":{"id":17362,"name":"ecr-33f466f1-r0_1796634942083_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":10.0,"weightSpec":null,"adjustableAmount":false},{"resource":{"id":17363,"name":"ecr-33f466f1-r1_1796634942367_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":5.0,"weightSpec":null,"adjustableAmount":false}],"output":[{"resource":{"id":17364,"name":"ecr-33f466f1-r2_1796634942692_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":1.0,"weightSpec":null,"adjustableAmount":false}],"groups":[]},"base":{"name":"ecr-33f466f1-source","type":"PRODUCTION","input":[{"resource":{"id":17362,"name":"ecr-33f466f1-r0_1796634942083_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":10.00000,"weightSpec":null,"adjustableAmount":false},{"resource":{"id":17363,"name":"ecr-33f466f1-r1_1796634942367_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":5.00000,"weightSpec":null,"adjustableAmount":false}],"output":[{"resource":{"id":17364,"name":"ecr-33f466f1-r2_1796634942692_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":1.00000,"weightSpec":null,"adjustableAmount":false}],"groups":[]},"current":{"name":"ecr-33f466f1-source","type":"PRODUCTION","input":[{"resource":{"id":17362,"name":"ecr-33f466f1-r0_1796634942083_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":10.00000,"weightSpec":null,"adjustableAmount":false},{"resource":{"id":17363,"name":"ecr-33f466f1-r1_1796634942367_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":5.00000,"weightSpec":null,"adjustableAmount":false}],"output":[{"resource":{"id":17364,"name":"ecr-33f466f1-r2_1796634942692_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":1.00000,"weightSpec":null,"adjustableAmount":false}],"groups":[]},"applied":null,"currentTechMapId":5990,"currentVersion":1,"linkedStorages":[{"id":15170,"name":"ecr-33f466f1-production-loc_1796634941084_T1"}],"changedSections":["name"],"conflicts":[],"stale":false,"canDecide":true,"liveGlobalPlans":null,"hints":{"similarTechMaps":[],"openRequests":[]}}
```
