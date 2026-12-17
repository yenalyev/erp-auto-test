# Cleanup створених профілів

Фіча: 13 POST create; 13 унікальних ID мають повторний GET enabled=false, grants=[]. Усі 8 cleanup hooks PASS; активні grants також перевірено окремим access API у fixture.

| ID власного профілю | Доказ повторного GET |
| --- | --- |
| 03947a46-3acb-40a2-81e3-8a58718461a0 | [enabled=false, grants=[]](feature/evidence/7832d3f7-db96-4784-b340-d7c0e0ae52e2-attachment.txt.md) |
| 173ce5f8-2fdd-40ef-811b-696cda2b31d9 | [enabled=false, grants=[]](feature/evidence/9a46d21c-14c1-46c2-8f41-e86c9bfc01ae-attachment.txt.md) |
| 252ef94e-a444-45e0-a6fb-7cf8dd12f82b | [enabled=false, grants=[]](feature/evidence/63265065-23b4-4ed7-96ac-9fa4896aa21c-attachment.txt.md) |
| 3dfa17cd-013c-41d1-8140-8f7d7a30375b | [enabled=false, grants=[]](feature/evidence/c909e5ee-466d-4cfc-b37f-8f30cbd2cf10-attachment.txt.md) |
| 766173f5-befc-4992-9c7c-324baf60beda | [enabled=false, grants=[]](feature/evidence/7e1574a4-84ba-499c-aceb-2a57d3cb0fef-attachment.txt.md) |
| a0546d40-36a2-4742-8111-0df278394c7a | [enabled=false, grants=[]](feature/evidence/335a301a-9300-49cc-8ef6-1cc84b1ce154-attachment.txt.md) |
| a79b9f02-521b-454e-8552-1b75c73d5f8b | [enabled=false, grants=[]](feature/evidence/cd0bd43c-710f-4167-af57-4c3f4b967ea7-attachment.txt.md) |
| b402f128-463d-4f42-b76a-aa71fbec76a0 | [enabled=false, grants=[]](feature/evidence/3aa91bf6-2b65-49db-8d60-9ab0e60c00af-attachment.txt.md) |
| bc295b4e-0963-4f26-ab96-2945ebcc8bac | [enabled=false, grants=[]](feature/evidence/1c055697-4b8f-4cf2-8e0d-108c96014f6d-attachment.txt.md) |
| bc999ac8-1fb1-4817-8991-0b9334077ac5 | [enabled=false, grants=[]](feature/evidence/631564d1-c545-4e9f-88bf-c53e8f62f249-attachment.txt.md) |
| e470acc2-d71f-4648-9154-a1a8e3185911 | [enabled=false, grants=[]](feature/evidence/42d7ecd0-c0d6-4e24-a9b1-c4b73fe111f7-attachment.txt.md) |
| f43d3754-d4e9-4507-8f26-c1e7d9fdcf6c | [enabled=false, grants=[]](feature/evidence/adcb0140-c26e-480f-abb8-65ff0ba55181-attachment.txt.md) |
| fa5b8627-4b06-489a-ab0c-4bc0db91c699 | [enabled=false, grants=[]](feature/evidence/e0359848-95c2-4eef-9138-12a3af625774-attachment.txt.md) |

Суміжна регресія: 2 створені профілі, cleanupUsers PASS. Початкові записи містили успішні PUT деактивації; фінальний стан обох профілів та відсутність активних grants підтверджено окремим [повторним GET](cleanup-regression-readback.md) через ApiExecutor/UserRole.ADMIN.
