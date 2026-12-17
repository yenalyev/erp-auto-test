# HTTP Response

```text
HTTP/1.1 200 OK
Cache-Control=no-cache, no-store, max-age=0, must-revalidate
Content-Encoding=gzip
Content-Type=application/json
Date=Mon, 07 Dec 2026 09:18:47 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=origin,access-control-request-method,access-control-request-headers,accept-encoding
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0
Transfer-Encoding=chunked

{"id":48,"type":"UPDATE","status":"NEW","techMapId":6013,"groupId":"c251ecad-7e51-4be8-9325-3f78148a5e91","techMapName":"ecr-4520d0d4-source","techMapVersion":1,"storage":{"id":15196,"name":"ecr-4520d0d4-production-loc_1796635123664_T1"},"reason":"ecr-4520d0d4 reason","structural":false,"authorName":"Max dfdsfdsfs","createdBy":"vector","createdAt":"2026-12-07T09:18:47.329386377Z","decisionComment":null,"decidedByName":null,"decidedAt":null,"proposed":{"name":"ecr-4520d0d4-proposed","type":"PRODUCTION","input":[{"resource":{"id":17399,"name":"ecr-4520d0d4-r0_1796635124672_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":10.0,"weightSpec":null,"adjustableAmount":false},{"resource":{"id":17400,"name":"ecr-4520d0d4-r1_1796635124963_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":5.0,"weightSpec":null,"adjustableAmount":false}],"output":[{"resource":{"id":17401,"name":"ecr-4520d0d4-r2_1796635125413_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":1.0,"weightSpec":null,"adjustableAmount":false}],"groups":[]},"base":{"name":"ecr-4520d0d4-source","type":"PRODUCTION","input":[{"resource":{"id":17399,"name":"ecr-4520d0d4-r0_1796635124672_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":10.00000,"weightSpec":null,"adjustableAmount":false},{"resource":{"id":17400,"name":"ecr-4520d0d4-r1_1796635124963_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":5.00000,"weightSpec":null,"adjustableAmount":false}],"output":[{"resource":{"id":17401,"name":"ecr-4520d0d4-r2_1796635125413_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":1.00000,"weightSpec":null,"adjustableAmount":false}],"groups":[]},"current":{"name":"ecr-4520d0d4-source","type":"PRODUCTION","input":[{"resource":{"id":17399,"name":"ecr-4520d0d4-r0_1796635124672_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":10.00000,"weightSpec":null,"adjustableAmount":false},{"resource":{"id":17400,"name":"ecr-4520d0d4-r1_1796635124963_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":5.00000,"weightSpec":null,"adjustableAmount":false}],"output":[{"resource":{"id":17401,"name":"ecr-4520d0d4-r2_1796635125413_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":1.00000,"weightSpec":null,"adjustableAmount":false}],"groups":[]},"applied":null,"currentTechMapId":6013,"currentVersion":1,"linkedStorages":[{"id":15196,"name":"ecr-4520d0d4-production-loc_1796635123664_T1"}],"changedSections":["name"],"conflicts":[],"stale":false,"canDecide":true,"liveGlobalPlans":null,"hints":{"similarTechMaps":[],"openRequests":[]}}
```
