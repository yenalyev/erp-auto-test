# Framework після UI-перегонів та інспектора

`mvn -o surefire:test -Denv=dev -Dsuite=framework -Dtcm.enabled=false -Dgoogle.sheets.enabled=false`

130 PASS / 0 FAIL / 0 SKIP; configuration failures 0. RegressionSuiteCompletenessTest — PASS. Фактичний фінальний прогін завершено 27.10.2026 16:38 +02:00, BUILD SUCCESS.

[Фінальний TestNG XML](alternative-batches-ui-race-framework-testng-results.xml).

Першу спробу зупинено: sandbox заборонив loopback connect під час створення локальних HTTP mock-серверів (HttpClientInfrastructureTest.startLocalServer, TcmReportListenerTest.startLocalTcm). Неповний прогін не зараховано як успішний. Повторено з дозволеним мережевим доступом; продукт і assertions не змінювалися.
