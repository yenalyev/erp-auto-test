# HTTP Response

```text
HTTP/1.1 200 OK
Cache-Control=no-cache, no-store, max-age=0, must-revalidate
Content-Encoding=gzip
Content-Type=application/json
Date=Mon, 07 Dec 2026 09:22:44 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=origin,access-control-request-method,access-control-request-headers,accept-encoding
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0
Transfer-Encoding=chunked

{"id":55,"type":"UPDATE","status":"NEW","techMapId":6027,"groupId":"3986e0b8-4206-4fd6-b67d-5583a5cd0514","techMapName":"ecr-e19f9690-source","techMapVersion":1,"storage":{"id":15224,"name":"ecr-e19f9690-production-loc_1796635343108_T1"},"reason":"ecr-e19f9690 reason","structural":false,"authorName":"Max dfdsfdsfs","createdBy":"vector","createdAt":"2026-12-07T09:22:27.582563Z","decisionComment":null,"decidedByName":null,"decidedAt":null,"proposed":{"name":"ecr-e19f9690-proposed","type":"PRODUCTION","input":[{"resource":{"id":17434,"name":"ecr-e19f9690-r0_1796635344759_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":10.0,"weightSpec":null,"adjustableAmount":false},{"resource":{"id":17435,"name":"ecr-e19f9690-r1_1796635345122_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":5.0,"weightSpec":null,"adjustableAmount":false}],"output":[{"resource":{"id":17436,"name":"ecr-e19f9690-r2_1796635345467_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":1.0,"weightSpec":null,"adjustableAmount":false}],"groups":[]},"base":{"name":"ecr-e19f9690-source","type":"PRODUCTION","input":[{"resource":{"id":17434,"name":"ecr-e19f9690-r0_1796635344759_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":10.00000,"weightSpec":null,"adjustableAmount":false},{"resource":{"id":17435,"name":"ecr-e19f9690-r1_1796635345122_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":5.00000,"weightSpec":null,"adjustableAmount":false}],"output":[{"resource":{"id":17436,"name":"ecr-e19f9690-r2_1796635345467_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":1.00000,"weightSpec":null,"adjustableAmount":false}],"groups":[]},"current":{"name":"ecr-e19f9690-source","type":"PRODUCTION","input":[{"resource":{"id":17434,"name":"ecr-e19f9690-r0_1796635344759_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":10.00000,"weightSpec":null,"adjustableAmount":false},{"resource":{"id":17435,"name":"ecr-e19f9690-r1_1796635345122_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":5.00000,"weightSpec":null,"adjustableAmount":false}],"output":[{"resource":{"id":17436,"name":"ecr-e19f9690-r2_1796635345467_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":1.00000,"weightSpec":null,"adjustableAmount":false}],"groups":[]},"applied":null,"currentTechMapId":6027,"currentVersion":1,"linkedStorages":[{"id":15224,"name":"ecr-e19f9690-production-loc_1796635343108_T1"}],"changedSections":["name"],"conflicts":[],"stale":false,"canDecide":false,"liveGlobalPlans":null,"hints":{"similarTechMaps":[],"openRequests":[]}}
```
