# Пряме підтвердження відсутності нового об’єкта

4 FAIL, 0 SKIP, 0 configuration failures, 4 cleanup PASS. Обидва каталоги прочитані до рішення за точною унікальною назвою.

## [TC-ECR-TM-002] techMapRejectCreate

[AC-01: перед відмовою був саме новий об’єкт у каталозі] 
Expected size: 1 but was: 0 in:
[]

[Allure результат](allure-results/12a0278f-324c-4eed-b32c-a5c3c758e5c3-result.json)

- {"id": 22, "type": "CREATE", "status": "NEW", "techMapId": null, "proposedName": "ecr-7473707d-proposed"} — [HTTP відповідь](allure-results/e7de8eca-a083-46ea-a8aa-878d4ceb3991-attachment.txt).
- {"id": 22, "type": "CREATE", "status": "NEW", "techMapId": null, "proposedName": "ecr-7473707d-proposed"} — [HTTP відповідь](allure-results/46bd835f-c75e-44dd-9124-097e477a4091-attachment.txt).
- Повторний GET каталогу: `content=[]` — [HTTP відповідь](allure-results/9a3ee996-57f2-4eb0-afa1-a6976ee7b1c5-attachment.txt).
- {"id": 22, "type": "CREATE", "status": "REJECTED", "techMapId": null, "proposedName": "ecr-7473707d-proposed"} — [HTTP відповідь](allure-results/1ec15353-ab4a-4e73-9624-0bc88aa51443-attachment.txt).
- {"id": 22, "type": "CREATE", "status": "REJECTED", "techMapId": null, "proposedName": "ecr-7473707d-proposed"} — [HTTP відповідь](allure-results/fa3880f9-b1e4-4876-b646-7bed55d652e9-attachment.txt).

## [TC-ECR-RES-002] resourceRejectCreate

[AC-01: перед відмовою був саме новий об’єкт у каталозі] 
Expected size: 1 but was: 0 in:
[]

[Allure результат](allure-results/a9081754-2f13-4984-baeb-7dff88368bd0-result.json)

- {"id": 26, "type": "CREATE", "status": "NEW", "resourceId": null, "proposedName": "ecr-f22a0d4b-proposed_1795509262191_T1"} — [HTTP відповідь](allure-results/b841418d-6e66-4cd2-828a-f957ed6679ad-attachment.txt).
- {"id": 26, "type": "CREATE", "status": "NEW", "resourceId": null, "proposedName": "ecr-f22a0d4b-proposed_1795509262191_T1"} — [HTTP відповідь](allure-results/3d3c65c5-c97f-4268-8e23-48f7177905cb-attachment.txt).
- Повторний GET каталогу: `content=[]` — [HTTP відповідь](allure-results/1a502908-72c9-4f14-b5c5-bbd2e59d849b-attachment.txt).
- {"id": 26, "type": "CREATE", "status": "REJECTED", "resourceId": null, "proposedName": "ecr-f22a0d4b-proposed_1795509262191_T1"} — [HTTP відповідь](allure-results/c8b7ec1f-594b-4cdb-8262-8491723b9fe1-attachment.txt).
- {"id": 26, "type": "CREATE", "status": "REJECTED", "resourceId": null, "proposedName": "ecr-f22a0d4b-proposed_1795509262191_T1"} — [HTTP відповідь](allure-results/6750ebc6-ad91-4a8a-a2df-cf7e08599e4f-attachment.txt).

## [TC-ECR-RES-001] resourcePendingCreate

[AC-01: новий об’єкт знайдено повторним GET каталогу, а не лише у proposal] 
Expected size: 1 but was: 0 in:
[]

[Allure результат](allure-results/dd3cd812-3678-4f77-84e7-b133de701273-result.json)

- {"id": 25, "type": "CREATE", "status": "NEW", "resourceId": null, "proposedName": "ecr-ab139dd5-proposed_1795509249567_T1"} — [HTTP відповідь](allure-results/167a6b5d-b927-480e-a566-7cd129be8e54-attachment.txt).
- {"id": 25, "type": "CREATE", "status": "NEW", "resourceId": null, "proposedName": "ecr-ab139dd5-proposed_1795509249567_T1"} — [HTTP відповідь](allure-results/3fa883e3-b0c5-48ae-8a5a-651251a47d6c-attachment.txt).
- Повторний GET каталогу: `content=[]` — [HTTP відповідь](allure-results/7ea3f127-7522-4629-9742-2803871b1817-attachment.txt).

## [TC-ECR-TM-001] techMapPendingCreate

[AC-01: новий об’єкт знайдено повторним GET каталогу, а не лише у proposal] 
Expected size: 1 but was: 0 in:
[]

[Allure результат](allure-results/f2af3ff0-b12a-4b42-bdac-5f3ebc180c66-result.json)

- {"id": 21, "type": "CREATE", "status": "NEW", "techMapId": null, "proposedName": "ecr-0390a65e-proposed"} — [HTTP відповідь](allure-results/92a3ffe0-5478-4b11-93df-05f3382b949a-attachment.txt).
- {"id": 21, "type": "CREATE", "status": "NEW", "techMapId": null, "proposedName": "ecr-0390a65e-proposed"} — [HTTP відповідь](allure-results/68334b6b-63a3-40e4-9d98-dc07a5de7c58-attachment.txt).
- Повторний GET каталогу: `content=[]` — [HTTP відповідь](allure-results/0fe790f6-9a74-4b46-8928-ef7b7244d027-attachment.txt).

