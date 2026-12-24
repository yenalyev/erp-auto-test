# Повторна перевірка 24.12.2026, 14:51 Europe/Kyiv

TC-REL-IP-UI-006 запущено через встановлений Chrome (framework.browser.channel=chrome), ERP dev.

Результат: сценарій SKIP; один configuration failure у baseTestClassSetup. Chrome запускається, але початковий login до https://dev.cukerochka.sbs/server/login повертає net::ERR_NAME_NOT_RESOLVED. До рольового сценарію та створення fixture не дійшли; даних цього прогону не створено. Збереження XLSX не перевірено, продуктового дефекту не підтверджено.

Лог: .tmp/invoice-xlsx-service-chrome-r3.log. TCM не синхронізовано; поточний прогін заблокований DNS. Потрібен доступ до DNS dev.cukerochka.sbs із середовища запуску тестів.
