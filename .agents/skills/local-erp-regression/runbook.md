# Запуск і діагностика

Використовуй PowerShell 7, Python і Docker Desktop. Прочитай `docs/LOCAL_PARALLEL_PILOT.md` з checkout, з якого запускаєш runner. Повну регресію задає режим `regression`. Docker-стеки готує runner, тож Testcontainers для цієї процедури не потрібен.

## Завантаження свіжих версій AUT

Перед запуском і повтором виконай `git fetch` з Forgejo для обох репозиторіїв. Перевір URL remote `forgejo` у `../tk` і `../tk-ui`. Команди нижче завантажують `develop` і фіксують SHA. Виконай їх із каталогу `erp-auto-test`.

```powershell
git -C ../tk fetch forgejo refs/heads/develop
if ($LASTEXITCODE -ne 0) { throw 'Could not fetch backend develop from Forgejo.' }
$backendCommit = git -C ../tk rev-parse --verify FETCH_HEAD
if ($LASTEXITCODE -ne 0) { throw 'Could not resolve fetched backend revision.' }

git -C ../tk-ui fetch forgejo refs/heads/develop
if ($LASTEXITCODE -ne 0) { throw 'Could not fetch frontend develop from Forgejo.' }
$frontendCommit = git -C ../tk-ui rev-parse --verify FETCH_HEAD
if ($LASTEXITCODE -ne 0) { throw 'Could not resolve fetched frontend revision.' }
```

Якщо ім’я remote відрізняється, використовуй налаштований Forgejo remote або URL репозиторію. Готуй образи з точних SHA в окремому checkout, щоб зберегти локальні зміни. Використовуй наявний образ лише після звірки його ревізії із завантаженим SHA. Якщо ревізія змінилася, підготуй актуальний образ і онови маніфест. Для використання збережених стеків пара AUT і дамп мають збігатися з їхніми маніфестами. Якщо пара змінилася, підготуй окремі стеки з сумісного дампа dev, а попередні стеки залиш доступними.

## Маніфест та образ

Звір `aut.backend`, `aut.frontend`, `images`, `framework`, `schemaVersion` і `seedSha256`. Після успішного завантаження обох гілок можна скопіювати попередній маніфест для повтору, якщо SHA бекенду й фронтенду, дамп та їхні образи збігаються. Запис фреймворку онови для нового прогону.

З каталогу обраного checkout задай `$manifest` і `$dump` та виконай команди нижче.

```powershell
Get-FileHash -LiteralPath $dump -Algorithm SHA256
pwsh -NoProfile -File scripts/prepare-local-parallel-framework.ps1 -ManifestPath $manifest
python scripts/run_local_parallel.py --framework-fingerprint
```

Для нового AUT використовуй `scripts/prepare-local-parallel.ps1` з явними `-SnapshotDirectory`, `-BackendImage` і `-OutputDirectory`. Звір знімок, образи й схему перед використанням типового маніфесту. Якщо runner використовує копію джерел, звір SHA-256 у його контейнері. Відбиток залежить від байтів файлів, включно з кінцями рядків.

## Локальний TCM

Консоль зазвичай доступна на `http://localhost:18100/autotest`. Compose overlay знаходиться в `scripts/local-parallel/compose.tcm-local.yml`. Підстав `ERP_LOCAL_PARALLEL_SOURCE`, `ERP_LOCAL_PARALLEL_INPUTS`, `ERP_LOCAL_PARALLEL_DUMP` і `ERP_LOCAL_PARALLEL_REALM`. Звір змонтовані шляхи чинного контейнера. Конфігурацію оновлюй, коли локальний runner вільний.

Для запуску з консолі вибери проєкт і режим регресії. Для програмного запуску використовуй локальний `POST /api/v1/runs` із заголовком `X-Runner-Api-Token` із налаштованого середовища. Передай `env=local`, `suite=local-parallel-regression`, `workerCount=5`, `projectId` і `testPlanId` чинного плану **AUTO TP CONSOLE**. Для повторного використання додай `reuseRunId` із перевіреного реєстру. Прямий API-запит створює запис у runner та дозволяє імпорт у TCM. Запис для стеження в консолі TCM створюється запуском із консолі. Токени й паролі залишай у конфігурації середовища.

Читай `GET /api/v1/runs/{runId}` та артефакти. Типовий шлях у контейнері runner — `/var/runner/logs/{runId}`. Після завершення перевір імпорт і відкрий Test Run у локальному TCM за його номером.

## Прямий запуск без TCM

З checkout, який збігається з маніфестом, підстав шляхи до `$manifest`, `$dump` і `$realm`. Шаблон Keycloak має відповідати локальному ERP.

```powershell
$runId = [guid]::NewGuid().ToString()
$output = "target/local-parallel/$runId"
python scripts/run_local_parallel.py --suite regression --workers 5 `
  --run-id $runId --manifest $manifest --dump $dump --realm $realm `
  --output $output --keep-workers-on-cancel
```

Прапорець `--keep-workers-on-cancel` зберігає ресурси після штатного скасування. Нові одноразові стеки видаляються в кінці звичайного прогону. Запозичені стеки зупиняються зі збереженням даних. Для повтору на збережених CLI-стеках додай `--reuse-workers-from $sourceRunId` і використай той самий батьківський каталог артефактів, у якому лежать реєстр і маніфести попередніх прогонів.

У каталозі прогону шукай `regression-plan.json`, `progress.json`, фінальний `summary.json`, логи кожного воркера й об’єднані Allure-результати в `target/allure-results`.

## Типові збої

- **Нестача RAM або Docker HTTP 500.** Перевір Docker, виконання простої команди в WSL, останнє оновлення прогресу та стан процесів. Використовуй обмеження JVM, які задає runner. У попередньому прогоні на цьому ПК Docker мав ліміт 18 ГіБ RAM і 6 ГіБ swap. Оціни фактичні ресурси хоста. Перед перезапуском Docker з’ясуй вплив на інші контейнери. Перед повторною подачею запиту перевір, чи runner уже видав UUID.
- **Keycloak падає на setup.** Перевір готовність realm, issuer, callback та авторизацію конкретного воркера. Використовуй фреймворк зі штатним повтором OAuth після тимчасового тайм-ауту та обробкою `VERIFY_PROFILE` після зміни пароля. Якщо повтор вичерпано, збережи журнали Keycloak, бекенду й тестів та зафіксуй первинний збій.
- **HTTP 401 і багато SKIP.** Знайди першу помилку підготовки користувача та зістав її з залежними пропусками. Окремо порахуй очікувані пропуски вимкнених інтеграцій і помилки очищення. Кількість збоїв конфігурації звіряй з остаточним звітом TestNG.
