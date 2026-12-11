# HTTP Response

```text
HTTP/1.1 200 OK
Cache-Control=no-cache, no-store, max-age=0, must-revalidate
Content-Encoding=gzip
Content-Type=application/json
Date=Mon, 07 Dec 2026 09:23:10 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=origin,access-control-request-method,access-control-request-headers,accept-encoding
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0
Transfer-Encoding=chunked

{"id":57,"type":"UPDATE","status":"NEW","techMapId":6031,"groupId":"21d730f1-3f3d-4135-9783-0ddcf75e0569","techMapName":"ecr-04cf4fbc-source","techMapVersion":1,"storage":{"id":15230,"name":"ecr-04cf4fbc-production-loc_1796635386955_T1"},"reason":"ecr-04cf4fbc reason","structural":false,"authorName":"Max dfdsfdsfs","createdBy":"vector","createdAt":"2026-12-07T09:23:10.503336619Z","decisionComment":null,"decidedByName":null,"decidedAt":null,"proposed":{"name":"ecr-04cf4fbc-proposed","type":"PRODUCTION","input":[{"resource":{"id":17442,"name":"ecr-04cf4fbc-r0_1796635387972_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":10.0,"weightSpec":null,"adjustableAmount":false},{"resource":{"id":17443,"name":"ecr-04cf4fbc-r1_1796635388242_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":5.0,"weightSpec":null,"adjustableAmount":false}],"output":[{"resource":{"id":17444,"name":"ecr-04cf4fbc-r2_1796635388537_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":1.0,"weightSpec":null,"adjustableAmount":false}],"groups":[]},"base":{"name":"ecr-04cf4fbc-source","type":"PRODUCTION","input":[{"resource":{"id":17442,"name":"ecr-04cf4fbc-r0_1796635387972_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":10.00000,"weightSpec":null,"adjustableAmount":false},{"resource":{"id":17443,"name":"ecr-04cf4fbc-r1_1796635388242_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":5.00000,"weightSpec":null,"adjustableAmount":false}],"output":[{"resource":{"id":17444,"name":"ecr-04cf4fbc-r2_1796635388537_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":1.00000,"weightSpec":null,"adjustableAmount":false}],"groups":[]},"current":{"name":"ecr-04cf4fbc-source","type":"PRODUCTION","input":[{"resource":{"id":17442,"name":"ecr-04cf4fbc-r0_1796635387972_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":10.00000,"weightSpec":null,"adjustableAmount":false},{"resource":{"id":17443,"name":"ecr-04cf4fbc-r1_1796635388242_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":5.00000,"weightSpec":null,"adjustableAmount":false}],"output":[{"resource":{"id":17444,"name":"ecr-04cf4fbc-r2_1796635388537_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":1.00000,"weightSpec":null,"adjustableAmount":false}],"groups":[]},"applied":null,"currentTechMapId":6031,"currentVersion":1,"linkedStorages":[{"id":15230,"name":"ecr-04cf4fbc-production-loc_1796635386955_T1"}],"changedSections":["name"],"conflicts":[],"stale":false,"canDecide":true,"liveGlobalPlans":null,"hints":{"similarTechMaps":[],"openRequests":[]}}
```
