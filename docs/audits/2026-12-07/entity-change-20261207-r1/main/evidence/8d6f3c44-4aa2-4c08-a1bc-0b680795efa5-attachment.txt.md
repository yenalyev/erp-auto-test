# HTTP Response

```text
HTTP/1.1 200 OK
Cache-Control=no-cache, no-store, max-age=0, must-revalidate
Content-Length=2008
Content-Type=application/json
Date=Mon, 07 Dec 2026 09:17:27 GMT
Expires=0
Pragma=no-cache
Strict-Transport-Security=max-age=31536000 ; includeSubDomains
Vary=Origin
Vary=Access-Control-Request-Method
Vary=Access-Control-Request-Headers
X-Content-Type-Options=nosniff
X-Frame-Options=DENY
X-Xss-Protection=0

{"id":44,"type":"UPDATE","status":"REJECTED","techMapId":6005,"groupId":"76c4da43-01f2-4c4a-821e-c98e0cfd968e","techMapName":"ecr-ce6e1bcd-source","techMapVersion":1,"storage":{"id":15184,"name":"ecr-ce6e1bcd-production-loc_1796635042956_T1"},"reason":"ecr-ce6e1bcd reason","structural":false,"authorName":"Max dfdsfdsfs","createdBy":"vector","createdAt":"2026-12-07T09:17:26.693511Z","decisionComment":"Причина відмови ecr-ce6e1bcd","decidedByName":"Max dfdsfdsfs","decidedAt":"2026-12-07T09:17:27.100335Z","proposed":{"name":"ecr-ce6e1bcd-proposed","type":"PRODUCTION","input":[{"resource":{"id":17383,"name":"ecr-ce6e1bcd-r0_1796635044000_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":10.0,"weightSpec":null,"adjustableAmount":false},{"resource":{"id":17384,"name":"ecr-ce6e1bcd-r1_1796635044263_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":5.0,"weightSpec":null,"adjustableAmount":false}],"output":[{"resource":{"id":17385,"name":"ecr-ce6e1bcd-r2_1796635044589_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":1.0,"weightSpec":null,"adjustableAmount":false}],"groups":[]},"base":{"name":"ecr-ce6e1bcd-source","type":"PRODUCTION","input":[{"resource":{"id":17383,"name":"ecr-ce6e1bcd-r0_1796635044000_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":10.00000,"weightSpec":null,"adjustableAmount":false},{"resource":{"id":17384,"name":"ecr-ce6e1bcd-r1_1796635044263_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":5.00000,"weightSpec":null,"adjustableAmount":false}],"output":[{"resource":{"id":17385,"name":"ecr-ce6e1bcd-r2_1796635044589_T1","unit":{"id":1,"name":"штуки","shortName":"шт"}},"amount":1.00000,"weightSpec":null,"adjustableAmount":false}],"groups":[]},"current":null,"applied":null,"currentTechMapId":null,"currentVersion":null,"linkedStorages":null,"changedSections":["name"],"conflicts":null,"stale":false,"canDecide":false,"liveGlobalPlans":null,"hints":null}
```
