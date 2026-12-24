# Контракт і план: видимість + кастомне введення

ERP dev: https://dev.cukerochka.sbs/server; UI /logistics/my-requests/create. Джерело очікувань — 8 AC користувача від 19.12.2026; AC-04/19/20/24 REQ-LOG-TR. До прогону всі рядки заплановані; підсумки будуть у report.md.

| AC користувача | REQ AC → TC / метод | Заплановане покриття |
|---|---|---|
| 1, два способи | AC-04 → API-009, UI-005/006 | три поля: dictionary/custom/mixed; UI дії й submit |
| 2, локації та аліаси | AC-19 → API-001/002/012, UI-001/002 | дерево, пошук точних назв/аліасів, keyset q/after/size=1 |
| 3, ресурси й контекст | AC-20 → API-003/004/005, UI-003/007 | stock+dictionary, pagination, поточна локація до from, вибраний from після |
| 4, незалежний текст | AC-24 → API-009/011, UI-005/008 | збіг із прихованими/відкликаними назвами не блокує текст |
| 5, без прихованої прив’язки | AC-24 → API-009, UI-005 | IDs=null, адреси тільки введені, unit/weight не підставлені, каталог без нових рядків |
| 6, збереження й валідація | AC-01/04/07 → API-009/010, UI-005/006; TC-TR-UI-001 | repeated GET/edit reload; mandatory/date/time/cargo; вага/довжина; неочікувані успіхи tracked |
| 7, API та відкликання | AC-19/20/24 → API-006/011/012, UI-004/008 | точний replay після revoke resource/location, UI reload, текст лишається |
| 8, регресія доступу/ізоляція | AC-14/19/20 → API-007/008/009, UI-005/006; TC-TR-API-009 | FULL_ACCESS/ADMIN позитивні контролі; stock/relocation/catalog snapshots; concurrent create regression |

TC prefixes у таблиці: TC-TR-VIS-API/UI. Повні стабільні ID → методи наведені в docs/REQ-LOG-TR.md.

Concurrency: read-only фільтрація не має власного лічильника/спільного залишку. Подання заявки генерує номер, тому підключена чинна перевірка concurrentCreatesHaveUniqueNumbersAndNoStockEffects (CyclicBarrier, реальні HTTP інтервали, repeated GET, точні запаси). Вона також перевіряє дедуплікацію адреси зовнішньої локації; це суміжний контракт. Клієнтське перекриття не доводить overlap транзакцій БД.

Усі робочі, батьківські й контрольні локації, області, ресурси й користувачі створюються через fixtures. ADMIN arrange, ролі користувачів прив’язані лише до створених локацій; додана системна роль створення транспорту не має location.read/resource.read/inventory.read, що перевіряє setup. Cleanup alwaysRun: власні заявки → CANCELLED з GET; власні користувачі disabled; запаси обнулено, ресурси/локації inactive, області 404. Чужі ID не прибираються.
