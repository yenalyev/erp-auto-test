# Перевірка прийнятого агрегованого dashboard

ERP dev. AC-12 → TC-EQU-SREQ-UI-013 → dashboardAggregateNewRequestBlockOpensExactRequestList. До виконання: два власні NEW, count=2, реальні переходи кнопкою Запити й посиланням агрегованого блоку до точного списку служби, screenshot після завантаження, повторні GET requests/equipment без змін. Окремі картки не очікуються.

Підтримуваний suite equipment-service-requests, group equipment-service-dashboard-contract. Framework/RegressionSuiteCompletenessTest після Java зміни. 34 активні кейси збережені, решта 33 не ретестуються. Історичний UI-013/completion-r1 позначається попереднім контрактом зі збереженням FAIL/часу/первісної помилки. Новий прогін і визначення синхронізуються в обидва TCM.

Динамічні fixture-служби/локації/майно; cleanup скасовує NEW, видаляє власні requests/receipts/equipment, архівує моделі/локації з GET. Незворотних переміщень не створюється. Навігація не мутує бізнес-стан; нових race-інваріантів немає.
