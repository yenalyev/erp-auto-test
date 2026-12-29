# Перший прогін на dev · run2

[TCM №836](http://tcm.local/test-runs/836) · TestNG та Allure підтвердили 1 PASS, 3 FAIL, 0 SKIP. Помилок конфігурації немає.

В API-001 і API-002 назва змінилася в name та modelName, але перша версія тесту очікувала старе значення modelName. В API-003 перевірка containsOnly помилково вимагала присутності 409 попри два успішні PUT. Виправлено очікуваний знімок і перевірку множини статусів. Перший прогін не встановлює дефект ERP.

## concurrentEditsPreserveOneSpelling · failed

- Concurrent PUT intervals (ns) · [Attempt[suffix=Philips, start=1506042447570600, end=1506042825408300, status=200], Attempt[suffix=Philips, start=1506042447539800, end=1506042850643200, status=200]]
- Model GET · 1082 eqqty-5e209176-PHILIPS × 1

## preservesSpellingAndModel · failed

- Model GET · 1084 eqqty-0d9bc644-DELTA × 1
- Equipment PUT · 3751 eqqty-0d9bc644-Delta HTTP 200
- Equipment GET · 3751 eqqty-0d9bc644-DELTA → eqqty-0d9bc644-Delta

## reloadShowsEnteredNames · passed

[Список після перезавантаження](run2-reload.png)

## respectsLocationPermissions · failed

- Equipment PUT · 3754 eqqty-4a950888-Philips HTTP 403
- Equipment PUT · 3753 eqqty-4a950888-Маяк HTTP 200
- Equipment GET · 3753 eqqty-4a950888-МАЯК → eqqty-4a950888-Маяк

## Очищення

- Equipment quantity cleanup · marker=eqqty-4a950888, locations=[4108, 4109, 4110, 4111], deleted equipment=[3753, 3754], retained retired history=[], errors=0
- Equipment quantity cleanup · marker=eqqty-5e209176, locations=[4100, 4101, 4102, 4103], deleted equipment=[3750, 3749], retained retired history=[], errors=0
- Equipment quantity cleanup · marker=eqqty-cae55083, locations=[4112, 4113, 4114, 4115], deleted equipment=[3757, 3756, 3755], retained retired history=[], errors=0
- Equipment quantity cleanup · marker=eqqty-0d9bc644, locations=[4104, 4105, 4106, 4107], deleted equipment=[3752, 3751], retained retired history=[], errors=0
