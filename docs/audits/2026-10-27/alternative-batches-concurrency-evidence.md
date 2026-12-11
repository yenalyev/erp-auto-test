# Перегони: фактичні HTTP-інтервали

ERP dev; 27.10.2026, Europe/Kyiv. 2 потоки, старт через CountDownLatch; сесія прогріта до старту.

Перекриття клієнтських HTTP-запитів підтверджено. Перекриття транзакцій БД не вимірюється. Максимум 3 контрольовані раунди кожного сценарію.

## TC-PROD-ALT-DAY-API-005

- Раунд 1: HTTP 200/200, перекриття 378.160 мс. [Відповіді та час](alternative-batches-dev-20261027-race-evidence/91774279-351b-455c-a934-1c269c8d3403-attachment.txt).
- Раунд 2: HTTP 200/200, перекриття 400.053 мс. [Відповіді та час](alternative-batches-dev-20261027-race-evidence/61b19e7f-0bd5-4283-9fae-166914a5d221-attachment.txt).
- Раунд 3: HTTP 200/200, перекриття 343.156 мс. [Відповіді та час](alternative-batches-dev-20261027-race-evidence/2a1d3092-f22c-4693-bdd0-1c807d070b83-attachment.txt).

## TC-PROD-ALT-DAY-API-004

- Раунд 1: HTTP 200/400, перекриття 437.058 мс. [Відповіді та час](alternative-batches-dev-20261027-race-evidence/d068e763-0744-4c95-8333-5cb3684353e7-attachment.txt).
- Раунд 2: HTTP 200/400, перекриття 322.085 мс. [Відповіді та час](alternative-batches-dev-20261027-race-evidence/5619e59b-43b5-4150-8970-7b9a8861322c-attachment.txt).
- Раунд 3: HTTP 200/400, перекриття 455.875 мс. [Відповіді та час](alternative-batches-dev-20261027-race-evidence/09299a0e-c15a-43ae-bfd9-c808e321702c-attachment.txt).
