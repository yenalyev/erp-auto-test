# Local TCM: ретест кнопки графа

Endpoint: http://localhost:18100, project 1; feature 183.

Вимогу й кейс прочитано до зміни та перевірено після. AC та сторонні кейси збережено.

- [Вимога](http://localhost:18100/projects/1?feature=183)
- [Кейс UI-001](http://localhost:18100/test-cases/by-test-id/TC-TM-GRAPH-UI-001)

- [Прогін 321](http://localhost:18100/test-runs/321): 3 PASS; environment=dev, усі статуси звірені GET.
- AI import повернув 405; після явного дозволу користувача використано лише TCM_AUTOTEST_TOKEN з погодженого tcm/.env та підтримуваний /api/autotest/runs. Токен не виводився.
