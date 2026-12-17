# HTTP Response

```text
HTTP/1.1 200 OK
Cache-Control=no-cache, no-store, max-age=0, must-revalidate
Content-Length=1972
Content-Type=application/json
Date=Mon, 07 Dec 2026 09:18:26 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":46,"type":"UPDATE","status":"CANCELLED","techMapId":6009,"groupId":"9c1df323-abb6-4f1d-9e65-9d0c18f846a3","techMapName":"ecr-6d2db4ac-source","techMapVersion":1,"storage":{"id":15188,"name":"ecr-6d2db4ac-production-loc_1796635084623_T1"},"reason":"ecr-6d2db4ac reason","structural":false,"authorName":"Max dfdsfdsfs","createdBy":"vector","createdAt":"2026-12-07T09:18:09.675670Z","decisionComment":null,"decidedByName":"Max dfdsfdsfs","decidedAt":"2026-12-07T09:18:25.989264076Z","proposed":{"name":"ecr-6d2db4ac-proposed","type":"PRODUCTION","input":[{"resource":{"id":17389,"name":"ecr-6d2db4ac-r0_1796635086127_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":10.0,"weightSpec":null,"adjustableAmount":false},{"resource":{"id":17390,"name":"ecr-6d2db4ac-r1_1796635086542_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":5.0,"weightSpec":null,"adjustableAmount":false}],"output":[{"resource":{"id":17391,"name":"ecr-6d2db4ac-r2_1796635086998_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":1.0,"weightSpec":null,"adjustableAmount":false}],"groups":[]},"base":{"name":"ecr-6d2db4ac-source","type":"PRODUCTION","input":[{"resource":{"id":17389,"name":"ecr-6d2db4ac-r0_1796635086127_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":10.00000,"weightSpec":null,"adjustableAmount":false},{"resource":{"id":17390,"name":"ecr-6d2db4ac-r1_1796635086542_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":5.00000,"weightSpec":null,"adjustableAmount":false}],"output":[{"resource":{"id":17391,"name":"ecr-6d2db4ac-r2_1796635086998_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":1.00000,"weightSpec":null,"adjustableAmount":false}],"groups":[]},"current":null,"applied":null,"currentTechMapId":null,"currentVersion":null,"linkedStorages":null,"changedSections":["name"],"conflicts":null,"stale":false,"canDecide":false,"liveGlobalPlans":null,"hints":null}
```
