# Докази фінального прогону

Фактичний прогін: entity-change-dev-20261124-04. HTTP transcripts санітизовані фреймворком; скріншоти — реальні Playwright кроки.

## [TC-ECR-RES-004] resourcePendingUpdate

[AC-02: чинна версія також недоступна до рішення] 
Expecting
  [7262L, 7263L]
not to contain
  [7262L]
but found
  [7262L]


[Allure результат](allure-results/10322ad5-82db-49ef-adbf-40cb0e31e2e8-result.json)

- {"id": 20, "type": "UPDATE", "status": "NEW", "resourceId": 7262, "reason": "ecr-9b94e782 reason", "proposedName": "ecr-9b94e782-proposed_1795508300623_T1"} — [HTTP відповідь](allure-results/fbf8d699-9be7-4084-9e44-17fd6a35b00c-attachment.txt).
- {"id": 20, "type": "UPDATE", "status": "NEW", "resourceId": 7262, "reason": "ecr-9b94e782 reason", "proposedName": "ecr-9b94e782-proposed_1795508300623_T1"} — [HTTP відповідь](allure-results/60928f9f-bdce-4782-804e-f8c9c9b021e9-attachment.txt).
- Доступний вибір, ID [7262, 7263] — [HTTP відповідь](allure-results/ed62dc39-80de-4df3-996a-de53cb19b891-attachment.txt).

## [TC-ECR-RES-002] resourceRejectCreate

[AC-01: перед відмовою був саме новий об’єкт] 
Expecting actual not to be null

[Allure результат](allure-results/1d85defe-818a-4398-b825-49bbacbd12f2-result.json)

- {"id": 21, "type": "CREATE", "status": "NEW", "resourceId": null, "reason": "ecr-9e7af562 reason", "proposedName": "ecr-9e7af562-proposed_1795508309832_T1"} — [HTTP відповідь](allure-results/97e0086b-c120-4d25-be26-fa94efb97772-attachment.txt).
- {"id": 21, "type": "CREATE", "status": "NEW", "resourceId": null, "reason": "ecr-9e7af562 reason", "proposedName": "ecr-9e7af562-proposed_1795508309832_T1"} — [HTTP відповідь](allure-results/90219f81-427d-459d-a757-e698223d2d7d-attachment.txt).
- {"id": 21, "type": "CREATE", "status": "REJECTED", "resourceId": null, "reason": "ecr-9e7af562 reason", "proposedName": "ecr-9e7af562-proposed_1795508309832_T1"} — [HTTP відповідь](allure-results/d8dfef58-cd35-4c79-b821-5200808a55aa-attachment.txt).
- {"id": 21, "type": "CREATE", "status": "REJECTED", "resourceId": null, "reason": "ecr-9e7af562 reason", "proposedName": "ecr-9e7af562-proposed_1795508309832_T1"} — [HTTP відповідь](allure-results/a5e13cd9-7851-484d-aad5-f5103d4f5dda-attachment.txt).

## [TC-ECR-TM-002] techMapRejectCreate

[AC-01: перед відмовою був саме новий об’єкт] 
Expecting actual not to be null

[Allure результат](allure-results/226ebd20-8058-40f9-9ca6-ddb3ddf4a549-result.json)

- {"id": 17, "type": "CREATE", "status": "NEW", "techMapId": null, "reason": "ecr-6ae36e34 reason", "proposedName": "ecr-6ae36e34-proposed"} — [HTTP відповідь](allure-results/8ec6a42d-a772-441f-a1be-d22b0508040a-attachment.txt).
- {"id": 17, "type": "CREATE", "status": "NEW", "techMapId": null, "reason": "ecr-6ae36e34 reason", "proposedName": "ecr-6ae36e34-proposed"} — [HTTP відповідь](allure-results/4403adf4-447c-4e54-a392-9f81a3490e56-attachment.txt).
- {"id": 17, "type": "CREATE", "status": "REJECTED", "techMapId": null, "reason": "ecr-6ae36e34 reason", "proposedName": "ecr-6ae36e34-proposed"} — [HTTP відповідь](allure-results/1f36e483-a829-433e-b29c-f566924680f3-attachment.txt).
- {"id": 17, "type": "CREATE", "status": "REJECTED", "techMapId": null, "reason": "ecr-6ae36e34 reason", "proposedName": "ecr-6ae36e34-proposed"} — [HTTP відповідь](allure-results/4bc12b3a-2960-4f48-a116-bb0d02c633cb-attachment.txt).

## [TC-ECR-TM-001] techMapPendingCreate

[AC-01: новий об’єкт уже існує до рішення; proposal не замінює об’єкт] 
Expecting actual not to be null

[Allure результат](allure-results/6ce6b60c-8b6d-4a77-be1e-7d6c17c29bc3-result.json)

- {"id": 15, "type": "CREATE", "status": "NEW", "techMapId": null, "reason": "ecr-f9f80815 reason", "proposedName": "ecr-f9f80815-proposed"} — [HTTP відповідь](allure-results/f269d170-8ad1-4720-bbf1-3b2f6ec618f7-attachment.txt).
- {"id": 15, "type": "CREATE", "status": "NEW", "techMapId": null, "reason": "ecr-f9f80815 reason", "proposedName": "ecr-f9f80815-proposed"} — [HTTP відповідь](allure-results/9410c6a3-266f-44d2-bcef-5b7c7bd1950f-attachment.txt).

## [TC-ECR-TM-004] techMapPendingUpdate

[AC-02: чинна версія також недоступна до рішення] 
Expecting
  [3127L, 3126L]
not to contain
  [3126L]
but found
  [3126L]


[Allure результат](allure-results/a03577e8-04eb-450c-8573-9b1cb9610dc6-result.json)

- {"id": 16, "type": "UPDATE", "status": "NEW", "techMapId": 3126, "reason": "ecr-4e5c20ae reason", "proposedName": "ecr-4e5c20ae-proposed"} — [HTTP відповідь](allure-results/6500fad6-0af8-4a18-81f5-c70608887007-attachment.txt).
- {"id": 16, "type": "UPDATE", "status": "NEW", "techMapId": 3126, "reason": "ecr-4e5c20ae reason", "proposedName": "ecr-4e5c20ae-proposed"} — [HTTP відповідь](allure-results/776f9d53-5d6c-45b6-8d1d-53b3a66d8d57-attachment.txt).
- Каталог, ID [3127, 3126] — [HTTP відповідь](allure-results/a92a29cb-680b-43aa-9d6c-e466f7553460-attachment.txt).

## [TC-ECR-RES-001] resourcePendingCreate

[AC-01: новий об’єкт уже існує до рішення; proposal не замінює об’єкт] 
Expecting actual not to be null

[Allure результат](allure-results/d90bd8c3-502f-46cd-ba9f-9587b2bd283c-result.json)

- {"id": 19, "type": "CREATE", "status": "NEW", "resourceId": null, "reason": "ecr-d11c94c5 reason", "proposedName": "ecr-d11c94c5-proposed_1795508291698_T1"} — [HTTP відповідь](allure-results/c789f948-9439-442e-ba36-4a4f79b71230-attachment.txt).
- {"id": 19, "type": "CREATE", "status": "NEW", "resourceId": null, "reason": "ecr-d11c94c5 reason", "proposedName": "ecr-d11c94c5-proposed_1795508291698_T1"} — [HTTP відповідь](allure-results/ef3e091c-14c8-406d-8414-a68fff454f87-attachment.txt).

## UI скріншоти

- [TC-ECR-TM-UI-001 — автор, причина та порівняння](allure-results/75af4b62-54e7-47fd-b516-dc1eea0c9db5-attachment.png)
- [TC-ECR-TM-UI-001 — порожня причина не завершує запит](allure-results/75a210f3-de13-49c6-bad7-d643596dceb8-attachment.png)
- [TC-ECR-TM-UI-001 — рішення після reload](allure-results/fa7a082a-a8a0-4df5-84f3-707f96986fcb-attachment.png)
- [TC-ECR-TM-UI-001 - final state](allure-results/d2702281-1641-45ae-9101-14e0b7327e33-attachment.png)
- [TC-ECR-RES-UI-001 — автор, причина та порівняння](allure-results/aa7655de-4136-473a-827f-04a637bbb505-attachment.png)
- [TC-ECR-RES-UI-001 — порожня причина не завершує запит](allure-results/695dcfb8-bdbf-4604-8883-f5945bcae6e7-attachment.png)
- [TC-ECR-RES-UI-001 — рішення після reload](allure-results/9d75d83c-7a97-42e3-9a8a-f03f2c3e5527-attachment.png)
- [TC-ECR-RES-UI-001 - final state](allure-results/e1a78781-c271-4517-ac65-d2b8a27938e7-attachment.png)
