# HTTP Response

```text
HTTP/1.1 200 OK
Cache-Control=no-cache, no-store, max-age=0, must-revalidate
Content-Encoding=gzip
Content-Type=application/json
Date=Mon, 07 Dec 2026 09:20:31 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=origin,access-control-request-method,access-control-request-headers,accept-encoding
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0
Transfer-Encoding=chunked

{"id":54,"type":"UPDATE","status":"NEW","techMapId":6025,"groupId":"99dba89e-9c7d-430b-a655-249205cb76ce","techMapName":"ecr-527ed20a-source","techMapVersion":1,"storage":{"id":15214,"name":"ecr-527ed20a-production-loc_1796635206841_T1"},"reason":"ecr-527ed20a reason","structural":false,"authorName":"Max dfdsfdsfs","createdBy":"vector","createdAt":"2026-12-07T09:20:11.215060Z","decisionComment":null,"decidedByName":null,"decidedAt":null,"proposed":{"name":"ecr-527ed20a-proposed","type":"PRODUCTION","input":[{"resource":{"id":17423,"name":"ecr-527ed20a-r0_1796635208343_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":10.0,"weightSpec":null,"adjustableAmount":false},{"resource":{"id":17424,"name":"ecr-527ed20a-r1_1796635208606_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":5.0,"weightSpec":null,"adjustableAmount":false}],"output":[{"resource":{"id":17425,"name":"ecr-527ed20a-r2_1796635209091_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":1.0,"weightSpec":null,"adjustableAmount":false}],"groups":[]},"base":{"name":"ecr-527ed20a-source","type":"PRODUCTION","input":[{"resource":{"id":17423,"name":"ecr-527ed20a-r0_1796635208343_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":10.00000,"weightSpec":null,"adjustableAmount":false},{"resource":{"id":17424,"name":"ecr-527ed20a-r1_1796635208606_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":5.00000,"weightSpec":null,"adjustableAmount":false}],"output":[{"resource":{"id":17425,"name":"ecr-527ed20a-r2_1796635209091_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":1.00000,"weightSpec":null,"adjustableAmount":false}],"groups":[]},"current":{"name":"ecr-527ed20a-source","type":"PRODUCTION","input":[{"resource":{"id":17423,"name":"ecr-527ed20a-r0_1796635208343_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":10.00000,"weightSpec":null,"adjustableAmount":false},{"resource":{"id":17424,"name":"ecr-527ed20a-r1_1796635208606_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":5.00000,"weightSpec":null,"adjustableAmount":false}],"output":[{"resource":{"id":17425,"name":"ecr-527ed20a-r2_1796635209091_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":1.00000,"weightSpec":null,"adjustableAmount":false}],"groups":[]},"applied":null,"currentTechMapId":6025,"currentVersion":1,"linkedStorages":[{"id":15214,"name":"ecr-527ed20a-production-loc_1796635206841_T1"}],"changedSections":["name"],"conflicts":[],"stale":false,"canDecide":true,"liveGlobalPlans":null,"hints":{"similarTechMaps":[],"openRequests":[]}}
```
