# Cleanup — null-description dev 30.10.2026

Run: `nsp-null-description-dev-20261030`. Обидва `cleanupExportData` — PASS; усі configuration methods PASS.

Повторними GET підтверджено `active=false` для власних локацій: 6945, 6946, 6943, 6944, 6949, 6950, 6947, 6948.

Cleanup видалив власні виробництва й отримання, підтвердив нульові залишки, прибрав складські рядки через InventoryFixture, архівував готові вироби та сировину з повторним GET `active=false`. Для null-сценарію: запис 1331 видалено; продукт 6818 архівовано. Перевірки виконані штатною фікстурою без configuration failures.

Джерела: фінальний TestNG XML, Allure configuration containers та `target/nsp-null-description-dev-20261030/maven.log`. Глобальний orphan sweep вимкнений; сторонні дані не очищалися.
