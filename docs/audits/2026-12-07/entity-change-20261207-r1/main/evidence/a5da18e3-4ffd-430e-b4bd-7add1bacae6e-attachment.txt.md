# HTTP Response

```text
HTTP/1.1 200 OK
Cache-Control=no-cache, no-store, max-age=0, must-revalidate
Content-Encoding=gzip
Content-Type=application/json
Date=Mon, 07 Dec 2026 09:18:51 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=origin,access-control-request-method,access-control-request-headers,accept-encoding
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0
Transfer-Encoding=chunked

{"id":49,"type":"UPDATE","status":"NEW","techMapId":6015,"groupId":"0fa7f680-4dc0-4905-a612-17a1bb875202","techMapName":"ecr-39842269-source","techMapVersion":1,"storage":{"id":15198,"name":"ecr-39842269-production-loc_1796635127912_T1"},"reason":"ecr-39842269 reason","structural":false,"authorName":"Max dfdsfdsfs","createdBy":"vector","createdAt":"2026-12-07T09:18:51.210387022Z","decisionComment":null,"decidedByName":null,"decidedAt":null,"proposed":{"name":"ecr-39842269-proposed","type":"PRODUCTION","input":[{"resource":{"id":17402,"name":"ecr-39842269-r0_1796635129047_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":10.0,"weightSpec":null,"adjustableAmount":false},{"resource":{"id":17403,"name":"ecr-39842269-r1_1796635129324_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":5.0,"weightSpec":null,"adjustableAmount":false}],"output":[{"resource":{"id":17404,"name":"ecr-39842269-r2_1796635129620_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":1.0,"weightSpec":null,"adjustableAmount":false}],"groups":[]},"base":{"name":"ecr-39842269-source","type":"PRODUCTION","input":[{"resource":{"id":17402,"name":"ecr-39842269-r0_1796635129047_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":10.00000,"weightSpec":null,"adjustableAmount":false},{"resource":{"id":17403,"name":"ecr-39842269-r1_1796635129324_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":5.00000,"weightSpec":null,"adjustableAmount":false}],"output":[{"resource":{"id":17404,"name":"ecr-39842269-r2_1796635129620_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":1.00000,"weightSpec":null,"adjustableAmount":false}],"groups":[]},"current":{"name":"ecr-39842269-source","type":"PRODUCTION","input":[{"resource":{"id":17402,"name":"ecr-39842269-r0_1796635129047_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":10.00000,"weightSpec":null,"adjustableAmount":false},{"resource":{"id":17403,"name":"ecr-39842269-r1_1796635129324_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":5.00000,"weightSpec":null,"adjustableAmount":false}],"output":[{"resource":{"id":17404,"name":"ecr-39842269-r2_1796635129620_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":1.00000,"weightSpec":null,"adjustableAmount":false}],"groups":[]},"applied":null,"currentTechMapId":6015,"currentVersion":1,"linkedStorages":[{"id":15198,"name":"ecr-39842269-production-loc_1796635127912_T1"}],"changedSections":["name"],"conflicts":[],"stale":false,"canDecide":true,"liveGlobalPlans":null,"hints":{"similarTechMaps":[],"openRequests":[]}}
```
