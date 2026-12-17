# Перевірка виконання та cleanup

- Основний прогін: 7 PASS / 0 FAIL / 0 SKIP; TestNG і Allure узгоджені; configuration failures 0.
- Суміжна регресія: 4 PASS / 0 FAIL / 0 SKIP; configuration failures 0.
- Framework: 191 PASS / 0 FAIL / 0 SKIP; configuration failures 0.
- RegressionSuiteCompletenessTest: allRunnableErpTestsAreRegisteredInRegressionSuite = PASS
- Maven основного прогону: BUILD SUCCESS, фінальний код скомпільовано перед запуском. Python sync/collector: py_compile PASS.

## Cleanup основного прогону

- marker=iex-e6860d10; source=16141; control=16142; receipts=[32720, 32722, 32724]; units=[3538, 3539, 3540]
- marker=iex-e6860d10; errors=[]
- marker=eqcomment-86c8bd6f; locations=[16140, 16141, 16142, 16143]; items=[3538, 3539, 3540]; historical sends=[]; errors=0
- marker=iex-76a86b62; source=16145; control=16146; receipts=[32726, 32728, 32730]; units=[3541, 3542, 3543]
- marker=iex-76a86b62; errors=[]
- marker=eqcomment-1f6def58; locations=[16144, 16145, 16146, 16147]; items=[3541, 3542, 3543, 3544]; historical sends=[]; errors=0

Обидві cleanupInvoiceExport конфігурації PASS. Власні отримання видалено; GET equipment = 404, mappings видалено; ресурс і порожні моделі архівовано; для всіх 8 створених локацій повторний GET active=false. Додаткова UI-одиниця 3544 також відстежена й видалена.

## Cleanup суміжного прогону

Конфігурація cleanup = PASS. Запаси власних ресурсів видалено, попартійний вибір вимкнено, ресурси та власні локації архівовано; GET локацій active=false. Завершені переміщення збережені як історія ERP за чинним контрактом fixture.
