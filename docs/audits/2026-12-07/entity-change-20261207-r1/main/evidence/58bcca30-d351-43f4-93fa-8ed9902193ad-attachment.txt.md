# HTTP Response

```text
HTTP/1.1 200 OK
Cache-Control=no-cache, no-store, max-age=0, must-revalidate
Content-Encoding=gzip
Content-Type=application/json
Date=Mon, 07 Dec 2026 09:18:36 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=origin,access-control-request-method,access-control-request-headers,accept-encoding
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0
Transfer-Encoding=chunked

{"id":47,"type":"UPDATE","status":"NEW","techMapId":6011,"groupId":"4ee74488-8437-4b14-8eec-b4d3a56f3744","techMapName":"ecr-5ba61cc9-source","techMapVersion":1,"storage":{"id":15190,"name":"ecr-5ba61cc9-production-loc_1796635091180_T1"},"reason":"ecr-5ba61cc9 reason","structural":false,"authorName":"Max dfdsfdsfs","createdBy":"vector","createdAt":"2026-12-07T09:18:16.056900Z","decisionComment":null,"decidedByName":null,"decidedAt":null,"proposed":{"name":"ecr-5ba61cc9-proposed","type":"PRODUCTION","input":[{"resource":{"id":17392,"name":"ecr-5ba61cc9-r0_1796635092520_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":10.0,"weightSpec":null,"adjustableAmount":false},{"resource":{"id":17393,"name":"ecr-5ba61cc9-r1_1796635092912_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":5.0,"weightSpec":null,"adjustableAmount":false}],"output":[{"resource":{"id":17394,"name":"ecr-5ba61cc9-r2_1796635093399_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":1.0,"weightSpec":null,"adjustableAmount":false}],"groups":[]},"base":{"name":"ecr-5ba61cc9-source","type":"PRODUCTION","input":[{"resource":{"id":17392,"name":"ecr-5ba61cc9-r0_1796635092520_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":10.00000,"weightSpec":null,"adjustableAmount":false},{"resource":{"id":17393,"name":"ecr-5ba61cc9-r1_1796635092912_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":5.00000,"weightSpec":null,"adjustableAmount":false}],"output":[{"resource":{"id":17394,"name":"ecr-5ba61cc9-r2_1796635093399_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":1.00000,"weightSpec":null,"adjustableAmount":false}],"groups":[]},"current":{"name":"ecr-5ba61cc9-source","type":"PRODUCTION","input":[{"resource":{"id":17392,"name":"ecr-5ba61cc9-r0_1796635092520_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":10.00000,"weightSpec":null,"adjustableAmount":false},{"resource":{"id":17393,"name":"ecr-5ba61cc9-r1_1796635092912_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":5.00000,"weightSpec":null,"adjustableAmount":false}],"output":[{"resource":{"id":17394,"name":"ecr-5ba61cc9-r2_1796635093399_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":1.00000,"weightSpec":null,"adjustableAmount":false}],"groups":[]},"applied":null,"currentTechMapId":6011,"currentVersion":1,"linkedStorages":[{"id":15190,"name":"ecr-5ba61cc9-production-loc_1796635091180_T1"}],"changedSections":["name"],"conflicts":[],"stale":false,"canDecide":true,"liveGlobalPlans":null,"hints":{"similarTechMaps":[],"openRequests":[]}}
```
