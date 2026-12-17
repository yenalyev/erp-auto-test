# Джерела та endpoints

17.12.2026 Forgejo fetch успішний для обох репозиторіїв. Frontend URL https://forgejo.faita.army/CandyShop/candyshop-frontend.git, fetched/прочитаний forgejo/develop **5a59a6f972e75f7e4e5c1710197644422079fe25**; backend URL https://forgejo.faita.army/CandyShop/candyshop-backend.git, fetched/прочитаний forgejo/develop **ce3be478a26e9ed2bab044d93a2235bd7d3aa00c**. Робочі дерева dirty, тому checkout/merge не виконували; читання git show/grep, SUT код не змінюється.

Frontend codex/planerka HEAD 06a511c0d797c26fc0a7dc6f9188ea3a9f1a00e9, 78 змінених записів; локальна develop ahead=0/behind=581. Backend codex/planerka HEAD 6a68b563ff5365ac38b79e34ad2c56f1e898ae7b, 102 змінені записи; локальна develop ahead=0/behind=478. Факт fetch не доводить ревізію deployed dev.

Прочитано ServiceAssetsPage/AssetCardPanel, EquipmentDetailDialog, EquipmentListPage, EquipmentForm/useEquipmentForm, BulkEditDialog/ServiceCategoryField, ServiceCategoriesPanel/serviceCategoryApi; backend ServiceCategoryController. Два frontend callers API assign — BulkEditDialog і useEquipmentForm. Assets detail не передає onEdit; general list передає storageIds=selectedStorageIds разом із serviceId. Довідник service-category-without-equipment веде /equipment?serviceCategory=none. Категорійна авторизація backend потребує equipment.update саме на serviceId.

Фактичні конфігураційні endpoints: ERP UI https://dev.cukerochka.sbs, API https://dev.cukerochka.sbs/server; TCM production http://tcm.local/project 1, stage http://localhost:18100/project 1. Токени приватно з чинної конфігурації; MCP зі старим endpoint не використовується. Production ERP не тестується.
