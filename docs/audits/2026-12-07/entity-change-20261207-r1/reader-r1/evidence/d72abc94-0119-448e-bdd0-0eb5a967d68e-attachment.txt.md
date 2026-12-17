# HTTP Response

```text
HTTP/1.1 200 OK
Cache-Control=no-cache, no-store, max-age=0, must-revalidate
Content-Encoding=gzip
Content-Type=application/json
Date=Mon, 07 Dec 2026 09:19:29 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=origin,access-control-request-method,access-control-request-headers,accept-encoding
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0
Transfer-Encoding=chunked

{"id":50,"type":"UPDATE","status":"NEW","techMapId":6017,"groupId":"a7f251ca-86f9-4d77-9b25-3bfc93f6bca1","techMapName":"ecr-98792b4d-source","techMapVersion":1,"storage":{"id":15206,"name":"ecr-98792b4d-production-loc_1796635166311_T1"},"reason":"ecr-98792b4d reason","structural":false,"authorName":"Max dfdsfdsfs","createdBy":"vector","createdAt":"2026-12-07T09:19:29.933634564Z","decisionComment":null,"decidedByName":null,"decidedAt":null,"proposed":{"name":"ecr-98792b4d-proposed","type":"PRODUCTION","input":[{"resource":{"id":17411,"name":"ecr-98792b4d-r0_1796635167226_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":10.0,"weightSpec":null,"adjustableAmount":false},{"resource":{"id":17412,"name":"ecr-98792b4d-r1_1796635167562_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":5.0,"weightSpec":null,"adjustableAmount":false}],"output":[{"resource":{"id":17413,"name":"ecr-98792b4d-r2_1796635167891_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":1.0,"weightSpec":null,"adjustableAmount":false}],"groups":[]},"base":{"name":"ecr-98792b4d-source","type":"PRODUCTION","input":[{"resource":{"id":17411,"name":"ecr-98792b4d-r0_1796635167226_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":10.00000,"weightSpec":null,"adjustableAmount":false},{"resource":{"id":17412,"name":"ecr-98792b4d-r1_1796635167562_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":5.00000,"weightSpec":null,"adjustableAmount":false}],"output":[{"resource":{"id":17413,"name":"ecr-98792b4d-r2_1796635167891_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":1.00000,"weightSpec":null,"adjustableAmount":false}],"groups":[]},"current":{"name":"ecr-98792b4d-source","type":"PRODUCTION","input":[{"resource":{"id":17411,"name":"ecr-98792b4d-r0_1796635167226_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":10.00000,"weightSpec":null,"adjustableAmount":false},{"resource":{"id":17412,"name":"ecr-98792b4d-r1_1796635167562_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":5.00000,"weightSpec":null,"adjustableAmount":false}],"output":[{"resource":{"id":17413,"name":"ecr-98792b4d-r2_1796635167891_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":1.00000,"weightSpec":null,"adjustableAmount":false}],"groups":[]},"applied":null,"currentTechMapId":6017,"currentVersion":1,"linkedStorages":[{"id":15206,"name":"ecr-98792b4d-production-loc_1796635166311_T1"}],"changedSections":["name"],"conflicts":[],"stale":false,"canDecide":true,"liveGlobalPlans":null,"hints":{"similarTechMaps":[],"openRequests":[]}}
```
