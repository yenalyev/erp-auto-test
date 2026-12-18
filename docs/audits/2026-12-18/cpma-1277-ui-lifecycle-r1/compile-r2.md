# Build r2 — ERP tests not executed

18.12.2026. Maven testCompile failed: concurrently added TransportRequestRoleTest referenced TransportRequestRoleFixture before that fixture was included in the main compilation. File exists now (LastWriteTime 10:10:10); source was not modified by this task. Error is unrelated to CPMA-1277 or ERP.

No TestNG/Allure execution, no synthetic TCM run created. r3 rebuilds with the now available dependency. Original log: target/cpma-1277-ui-lifecycle-dev-r2/maven.log.
