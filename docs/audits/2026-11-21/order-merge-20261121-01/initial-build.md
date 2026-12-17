# Історія початкової збірки

order-merge-dev-20261120-01 завершився на testCompile: Playwright containsText не має overload(String,String,String). Виправлено на окремі перевірки кожного рядка. Тести не виконувались, ERP-дані не створювались, TCM-прогін не вигадується.

order-merge-dev-20261121-02: 17 SKIP, 36 configuration failures. Fixture очікував застаріле поле orderHub замість features, не задавав ORDERS для requester; list helper помилково отримував Map як pathParams замість queryParams. Незалежний read-only verifier підтвердив cleanup: 5 локацій,2 ресурси,3 users, створених orders0. Чужі дані не змінювались.

order-merge-dev-20261121-03: 17 SKIP,17 configuration failures,18 cleanup hooks PASS. Новий dev create вимагає needBy; відповідь400 до створення будь-якого order. DTO/fixture доповнено датою Europe/Kyiv+7 днів. Бізнес-очікування merge не змінені.

framework02 не завершився у sandbox; зупинено лише власний JVM за точним run directory. Завершений framework03 з localhost-доступом:145 PASS. Після останньої зміни DTO потрібен новий фінальний framework.
