# Доступність джерела Файта — 09.12.2026

Read-only TCP probe dev PostgreSQL, timeout 5 s: TCP reachable.

Окрема JDBC перевірка через DatabaseHelper із конфігурації dev, Connection.setReadOnly(true) і SELECT 1: READ_ONLY_JDBC_OK=1.

Основний suite має use.database=false, ssh.enabled=false; власна FLIGHT fixture відкриває JDBC лише в одному відповідному сценарії. Guard обмежує її dev ERP і dev PostgreSQL. Облікові дані не виводились.

Після seed власного PENDING запису проведення і повторне проведення виконано через ERP API. Результат: [TC-FP-HIST-API-010 — PASS](flight-r2/TC-FP-HIST-API-010.md). Зовнішній імпорт подій і глобальна синхронізація Файти не запускались.
