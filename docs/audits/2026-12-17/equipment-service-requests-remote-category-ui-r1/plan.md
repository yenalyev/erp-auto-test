# План UI-перевірки віддаленої категоризації

ERP dev; scope AC-10 → UI-016 → remoteServiceCategoryCanBeAssignedThroughUiWithoutPhysicalUpdate. Динамічні A/B/target/control, remote+own+control, scoped A з read/update A і read target, effective update target/control=false. Реальні UI створення категорії, перегляд remote/own у службі, картка remote, перехід з довідника категорій до 2 одиниць без категорії, bulk select remote → category → save. GET змінених і контрольних полів, ізоляція B. API assign у тесті заборонений. Якщо дія недоступна, зберегти URL/DOM/screenshot і FAIL очікуваної поведінки.

Підтримуваний suite equipment-service-requests, group equipment-service-remote-category-ui; framework та RegressionSuiteCompletenessTest після Java змін. Окремий новий UI-кейс не дублює UI-015 (там UI лише own, remote через API). 36 активних кейсів, API-002 лишається DEPRECATED. Обидва TCM — read/merge/readback визначень і нових фактичних результатів.

Нового конкурентного запису залишків/резервування/спільного snapshot цей UI-сценарій не додає: один актор і власна нова категорія. Перегони позначок уже перевірені API-007/013; тут ризик доступності UI, прав та фізичної ізоляції. Cleanup фікстури видаляє тільки owned категорії, receipts і майно, деактивує акторів та архівує owned локації з readback; sweep=false.
