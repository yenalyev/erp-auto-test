# Призначення категорії віддаленому майну через UI

ERP: dev, UI https://dev.cukerochka.sbs, API https://dev.cukerochka.sbs/server. Дата Europe/Kyiv: 18.12.2026.

Контракт: [IMP](../../../IMP-EQU-SREQ-REMOTE-CATEGORY.md), [REQ](../../../REQ-EQU-SREQ.md), REQ-EQU-SREQ / AC-10. Повторно використовуємо стабільні кейси, без дублів. Продуктовий код не змінюється; попередні зміни робочого дерева збережені.

| AC / перевірка | TC / метод | План до завершення прогону |
|---|---|---|
| Власне та позначене віддалене майно A доступні з «без категорії» | UI-016 / remoteServiceCategoryCanBeAssignedThroughUiWithoutPhysicalUpdate | UI creation → assets → detail → count link; screenshot, права, GET before/after |
| Категорія A доступна без update фізичної локації | UI-016 | bulk select → category → save; повторний GET; блокер попереднього кроку не означає PASS |
| Лише категорія змінена, own/control/B незмінні | UI-016 | Порівняння snapshot та контрольних сутностей |
| Суміжна категоризація власного майна, API віддаленого; лічильники | UI-015 / acceptClaimAndOwnServiceCategoryHaveNoCategoryProfileBlocker | Суміжна регресія; не замінює UI-016 |
| Службові лічильники/видимість на фізичних локаціях | API-012 / markedEquipmentCountsInServiceDashboardAndLocationFilters | API регресія |
| UI refresh/reopen після remote save та фактичні помилки/пропуски | AC-10, UI-016 покриває не повністю | Якщо маршрут блокує save, позначити неперевіреним; не створювати фіктивний PASS |

Дані: динамічні parent/target/control, A/B, ADMIN arrange; актор має A read/update/service.update та target read, не target/control update. Cleanup fixture з GET архівації, видалення власних категорій, майна й деактивації акторів. Sweep вимкнений.

Перегони: категоризація не змінює залишки/бронювання/номери. Конкурентна зміна категорії та позначки може порушити інваріант serviceCategory.service=equipment.service; нове конкурентне покриття не вважати виконаним цим UI-ретестом. За блокера основного маршруту ця частина залишається неперевіреною. Процедуру concurrency.md прочитано.

Початкові sandbox-прогони r1 зберігаються окремо як DNS-блокування до створення даних, не як продуктовий FAIL. r2 — реальне виконання з мережевим доступом. TCM: оновлення погодженого контракту та кейсу, нові прогони з фактичних Allure/TestNG, readback production і stage.
