# Повторний прогін через Chrome

24.12.2026, ERP dev; TC-REL-IP-UI-006.

Встановлений Chrome успішно запущено через framework.browser.channel=chrome, з PLAYWRIGHT_SKIP_BROWSER_DOWNLOAD=1.

До виконання сценарію керівника служби не дійшли: початковий login повернув net::ERR_NAME_NOT_RESOLVED для https://dev.cukerochka.sbs/server/login. Результат: 1 SKIP, один configuration failure у baseTestClassSetup. Функціональний PASS/FAIL не визначено.

Fixture не запускався, тестових даних не створено. TCM не синхронізовано через раніше встановлену недоступність endpoint. Доказ запуску: .tmp/invoice-xlsx-service-chrome.log; TestNG: target/surefire-reports/testng-results.xml (до наступного запуску).

Для продовження потрібен DNS-доступ до dev.cukerochka.sbs у середовищі виконання тестів. Блокер браузера усунено; продуктовий код не змінювався.
