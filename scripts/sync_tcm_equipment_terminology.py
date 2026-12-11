"""Idempotent property terminology documentation/case sync, using an explicit TCM endpoint.

Pass the matching environment token through --token-env; never prints credentials.
Results are imported separately from the actual TestNG execution.
"""
from pathlib import Path

import sync_tcm_relocation_batch_accounting as core

ROOT = Path(__file__).resolve().parent.parent
core.FEATURE_ID = "REQ-EQU-NAME"
core.FEATURE_PARENT_ID = "REQ-EQU-002"
core.FEATURE_TITLE = "Перейменувати Обладнання на Майно"
core.FEATURE_DESCRIPTION = "Користувацькі назви обліку майна, форм, довідників та історії; збереження маршрутів і даних."
core.FEATURE_MODULE = "EQU"
core.FEATURE_PRIORITY = "HIGH"
core.DOCUMENTATION_PATH = ROOT / "docs/REQ-EQU-NAME.md"
core.ACCEPTANCE_CRITERIA = [
    ("AC-01", "Меню і вкладка списку — Майно, дія — Додати майно; перехід відкриває /equipment."),
    ("AC-02", "Нове майно, Додати ще одне майно та класифікаційна підказка використовують нову назву; додавання позиції працює, скасування не зберігає дані."),
    ("AC-03", "У групі Майно вкладка Категорії майна відкриває /equipment-categories, а Моделі майна — /equipment-models. Наявність вкладки Майно в довідниках ресурсів не вимагається. Навігацію погоджено користувачем 08.12.2026."),
    ("AC-04", "Історія операцій показує вкладку Майно та власне отримання без старого терміна в системних назвах."),
    ("AC-05", "Закріпити майно, Передати майно та Повернути майно: відкриття і скасування не змінюють основні й контрольну одиниці."),
    ("AC-06", "UI-експорт історії зберігає власне отримання та містить системний заголовок Майно у XLSX."),
    ("AC-07", "Каталог прав використовує модуль Майно, equipment.read має назву Переглядати майно; name/description прав equipment.* та equipment-category.* не містять старого терміна. Технічні ключі збережені й унікальні."),
]

SCENARIOS = [
    ("001", "AC-01", "Меню і список Майно", "sidebarAndListUsePropertyNameAndKeepRoute",
     "З довідників ресурсів натиснути Майно в меню.", "Відкрито /equipment; вкладка Майно й кнопка Додати майно видимі."),
    ("002", "AC-02", "Форма нового майна, підказка і скасування", "createFormAdviceAndCancellationUsePropertyName",
     "Натиснути Додати майно; розгорнути підказку, додати другу позицію й скасувати.", "Нове майно, приклади з терміном Майно, дві позиції; повернення до списку без POST."),
    ("003", "AC-03", "Вкладка Категорії майна", "categoriesTabUsesPropertyName",
     "Зі списку перейти до Категорій майна штатною вкладкою.", "Маршрут /equipment-categories і нова назва; старий термін у видимій системній копії відсутній."),
    ("004", "AC-03", "Моделі майна в групі Майно", "propertyGroupModelsTabKeepsModelRoute",
     "З довідників ресурсів відкрити Майно в бічному меню, потім вкладку Моделі майна.", "Відкрито /equipment-models; вкладка Моделі майна та фільтр моделей видимі, системні назви оновлені. Вкладка Майно на /resources не вимагається; погоджено 08.12.2026."),
    ("005", "AC-04", "Майно в історії операцій", "operationHistoryUsesPropertyTabAndPreservesData",
     "Відкрити історію операцій, вкладку Майно та знайти власне отримання.", "Власне отримання видиме, старої системної назви немає."),
    ("006", "AC-05", "Назви діалогів закріплення, передавання й повернення", "assignmentSendAndReturnDialogsUsePropertyNameWithoutSaving",
     "Відкрити і скасувати закріплення вільної одиниці, передавання вибраного й повернення закріпленої одиниці.", "Заголовки Закріпити майно, Передати майно, Повернути майно. Бізнес-записів немає; GET трьох одиниць без змін."),
    ("007", "AC-06", "Назва майна у вмісті експорту історії", "historyExportUsesPropertyColumnAndPreservesOwnRecord",
     "В історії на вкладці Майно натиснути Експорт і прочитати отриманий XLSX.", "Файл містить власне отримання та заголовок Майно замість Обладнання."),
]

core.CASES = [dict(
    featureId=core.FEATURE_ID, acKey=ac, testId=f"TC-EQU-NAME-UI-{suffix}",
    title=title, description=f"Автотест src/test/java/com/erp/tests/ui/EquipmentTerminologyUiTest.java#{method}; suite equipment-terminology.",
    priority="HIGH", severity="MINOR", status="ACTIVE", testType="UI",
    preconditions="Dev ERP; ADMIN; EquipmentCommentFixture створює власні root/source/target/supplier, категорію, співробітника і три одиниці; одна закріплена. Cleanup з GET-підтвердженням.",
    expectedResult=expected, tags="equipment,property,terminology,automated",
    apiAutomationIds=[], uiAutomationIds=[f"TC-EQU-NAME-UI-{suffix}"],
    steps=[dict(stepOrder=1, actionText=action, expectedText=expected),
           dict(stepOrder=2, actionText="Перевірити відсутність UI-записів і повторно прочитати основні та контрольну одиниці.", expectedText="GET-поля всіх трьох одиниць незмінні; бізнес-запитів POST/PUT/PATCH/DELETE немає.")],
) for suffix, ac, title, method, action, expected in SCENARIOS]

core.CASES.append(dict(
    featureId=core.FEATURE_ID, acKey="AC-07", testId="TC-EQU-NAME-API-001",
    title="Назви майна у канонічному каталозі прав", status="ACTIVE", testType="FUNCTIONAL",
    description="src/test/java/com/erp/tests/functional/equipment/EquipmentTerminologyApiTest.java#accessCatalogUsesPropertyNameForEquipmentPermissions",
    priority="HIGH", severity="MINOR", preconditions="ADMIN; читання каталогу без зміни даних.",
    expectedResult="Права equipment.read/create/update/assign та equipment-category.read/manage присутні й унікальні; module=Майно, equipment.read.name=Переглядати майно; name/description без старого терміна.",
    tags="equipment,property,terminology,automated", apiAutomationIds=["TC-EQU-NAME-API-001"], uiAutomationIds=[],
    steps=[dict(stepOrder=1, actionText="GET канонічного каталогу прав і вибрати лише ключі equipment.* та equipment-category.*.", expectedText="HTTP 200; модуль Майно, новий термін у назвах і описах; технічні ключі збережені.")],
))

if __name__ == "__main__":
    raise SystemExit(core.main())
