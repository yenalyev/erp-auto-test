# HTTP Response

```text
HTTP/1.1 200 OK
Cache-Control=no-cache, no-store, max-age=0, must-revalidate
Content-Encoding=gzip
Content-Type=application/json
Date=Mon, 07 Dec 2026 09:17:47 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=origin,access-control-request-method,access-control-request-headers,accept-encoding
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0
Transfer-Encoding=chunked

{"id":45,"type":"UPDATE","status":"NEW","techMapId":6007,"groupId":"f197721c-b489-49e0-a1eb-59376dbe4a23","techMapName":"ecr-359781ee-source","techMapVersion":1,"storage":{"id":15186,"name":"ecr-359781ee-production-loc_1796635057412_T1"},"reason":"ecr-359781ee reason","structural":false,"authorName":"Max dfdsfdsfs","createdBy":"vector","createdAt":"2026-12-07T09:17:47.516413826Z","decisionComment":null,"decidedByName":null,"decidedAt":null,"proposed":{"name":"ecr-359781ee-proposed","type":"PRODUCTION","input":[{"resource":{"id":17386,"name":"ecr-359781ee-r0_1796635058873_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":10.0,"weightSpec":null,"adjustableAmount":false},{"resource":{"id":17387,"name":"ecr-359781ee-r1_1796635059352_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":5.0,"weightSpec":null,"adjustableAmount":false}],"output":[{"resource":{"id":17388,"name":"ecr-359781ee-r2_1796635059939_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":1.0,"weightSpec":null,"adjustableAmount":false}],"groups":[]},"base":{"name":"ecr-359781ee-source","type":"PRODUCTION","input":[{"resource":{"id":17386,"name":"ecr-359781ee-r0_1796635058873_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":10.00000,"weightSpec":null,"adjustableAmount":false},{"resource":{"id":17387,"name":"ecr-359781ee-r1_1796635059352_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":5.00000,"weightSpec":null,"adjustableAmount":false}],"output":[{"resource":{"id":17388,"name":"ecr-359781ee-r2_1796635059939_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":1.00000,"weightSpec":null,"adjustableAmount":false}],"groups":[]},"current":{"name":"ecr-359781ee-source","type":"PRODUCTION","input":[{"resource":{"id":17386,"name":"ecr-359781ee-r0_1796635058873_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":10.00000,"weightSpec":null,"adjustableAmount":false},{"resource":{"id":17387,"name":"ecr-359781ee-r1_1796635059352_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":5.00000,"weightSpec":null,"adjustableAmount":false}],"output":[{"resource":{"id":17388,"name":"ecr-359781ee-r2_1796635059939_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":1.00000,"weightSpec":null,"adjustableAmount":false}],"groups":[]},"applied":null,"currentTechMapId":6007,"currentVersion":1,"linkedStorages":[{"id":15186,"name":"ecr-359781ee-production-loc_1796635057412_T1"}],"changedSections":["name"],"conflicts":[],"stale":false,"canDecide":true,"liveGlobalPlans":null,"hints":{"similarTechMaps":[],"openRequests":[]}}
```
