# REQ-FAITA-001 — Ресурси Файти — зіставлення та додаткові ресурси

Документація фічі для QA / продукту / автотестів.  
TCM feature: **REQ-FAITA-001** (модуль FAITA, parent `REQ-INTEGRATION`).  
Дзеркало в репо: `docs/REQ-FAITA-001-faita-resources.md`.  
SUT: backend `tk`, frontend `tk-ui`. Автотести: `erp-auto-test`.

Суміжні фічі (не дублювати тут повністю):

| Feature | Що дає цій фічі |
|---------|-----------------|
| `REQ-CREW-003` AC-15 | Списання implicit при використанні виробу екіпажем (`TC-FAITA-IMPL-001/002`) |
| `REQ-INTEGRATION` | Батьківська фіча інтеграцій |

---

## 1. Огляд

Вкладка **Ресурси Файти** (`/fly-points?view=faita-resources`) містить зіставлення виробу з польової системи (FAITA / Fight, `source=FLIGHT`) з номенклатурою ERP і налаштування **додаткових (implicit)** ресурсів, які списуються разом із виробом.

### 1.1. Терміни

| Термін | Значення |
|--------|----------|
| **FAITA / FLIGHT** | Зовнішній виріб: `externalId` + `externalName` |
| **Зіставлення (reconciliation)** | Прив’язка `FLIGHT` → один або кілька ERP `resourceId` |
| **Додаткові / implicit** | Інші FAITA-вироби, які списуються разом із основним; кожний має цілий множник `count ≥ 1` |
| **Список FAITA** | `GET /api/v1/integrations/faita/resources` — лише вироби, у яких уже є хоча б одне FLIGHT зіставлення |

### 1.2. Права

Для операцій діють права `resource-reconciliation::read|create|delete`. У матриці доступ підтверджує ADMIN. Динамічно створений керівник тестової локації без цих прав і анонімний запит отримують 403.

---

## 2. Бізнес-правила

1. Виріб з’являється в списку **лише після** першого `POST /resources/reconciliations` з `source=FLIGHT`.
2. **1 FAITA → N ERP**: один POST може передати кілька `resourceIds`; повторний POST додає нові пари. Існуючі пари ідемпотентні (`findByUniqueMapping`).
3. **POST не видаляє** невідмічені в діалозі ERP. Зняти прив’язку можна лише `DELETE /resources/reconciliations/{id}` (API) або `DELETE` з тілом (UI «−»).
4. **Implicit** зберігаються **повним списком** `PUT .../implicit-resources`. Додати / прибрати = новий повний набір.
5. У combobox implicit — лише інші позиції з того ж GET-списку (тобто вже зіставлені FAITA-вироби).
6. UI: кнопка «Додати ресурс» у блоці implicit **лише якщо** `reconciliations.length > 0`.
7. Для implicit зберігається `count`. Якщо Fight використав `N` одиниць основного виробу Б,
   amount додаткового ресурсу А дорівнює `N × count(A)`.
8. Редагування count виконується тим самим full-list PUT і не повинно змінювати інші implicit.
9. UI приймає лише цілий `count ≥ 1`, початкове значення — `1`; старі збережені записи без count
   відображаються та списуються як `×1`.

```mermaid
flowchart TD
  post["POST /resources/reconciliations FLIGHT"] --> list["GET /faita/resources"]
  list --> card["Картка /faita-resources/:id"]
  card --> addErp["Діалог: додати ERP"]
  card --> delErp["− : DELETE прив'язку"]
  card --> impl{"є зіставлення?"}
  impl -->|так| putImpl["PUT implicit-resources"]
  impl -->|ні| hint["Підказка: спочатку зіставлення"]
```

---

## 3. API

| Метод | Path | Enum | Примітка |
|-------|------|------|----------|
| GET | `/api/v1/integrations/faita/resources` | `FAITA_RESOURCES_GET` | Список виробів + reconciliations + implicit |
| PUT | `/api/v1/integrations/faita/resources/{externalId}/implicit-resources` | `FAITA_IMPLICIT_RESOURCES_PUT` | Повний набір implicit `{resourceId, resourceName, count}` |
| POST | `/api/v1/resources/reconciliations` | `RESOURCE_RECONCILIATION_CREATE` | `{ source, externalId, externalName, resourceIds }` |
| DELETE | `/api/v1/resources/reconciliations/{id}` | `RESOURCE_RECONCILIATION_DELETE_BY_ID` | Зняти одну прив’язку |
| DELETE | `/api/v1/resources/reconciliations` | — | Тіло як у POST; так працює UI «−» |

GET map reconciliations **без id** (лише `source` + `resource.id/name`). Для DELETE-by-id тести беруть id з відповіді CREATE.

SUT (read-only): `FaitaResourceController`, `FaitaResourceRepository`, `ResourceReconciliationFacade`.

---

## 4. UI (tk-ui)

| Екран | Route | Нотатки |
|-------|-------|---------|
| Список | `/fly-points?view=faita-resources` | Вкладка сторінки «Точки вильоту». Пошук «Пошук за назвою або ресурсами...». Тип: Боєприпаси / Ініціатори (`i-`) / Технічні засоби (`d-`). Колонки: ID, Назва, Зіставлення, Додаткові ресурси |
| Картка | `/faita-resources/:resourceId` | h1 = назва виробу. Implicit показано як `× count`; олівець редагує count |
| Діалог | — | «Знайдіть відповідний ресурс у системі» → «Призначити ресурс» |

У робочому просторі з підтримкою екіпажів відкрийте **Точки вильоту** в бічному меню, а потім вкладку **Ресурси Файти**. `TC-UI-FAITA-001` використовує створену тестову локацію з цією можливістю.

---

## 5. Acceptance criteria і кейси

| AC | Суть | Кейси |
|----|------|-------|
| AC-01 | Зіставлення 1→N: create, extend, delete | `TC-FAITA-REC-001/002/003` |
| AC-02 | Implicit: зберегти кілька, замінити/прибрати | `TC-FAITA-IMPL-003` (+ `TC-FAITA-IMPL-001` на REQ-CREW-003) |
| AC-03 | UI список + картка CRUD | `TC-UI-FAITA-001…004` |
| AC-04 | Довільний цілий count: persist, edit без втрати сусідніх зв'язків, `amount × count` | `TC-FAITA-IMPL-001/002/004`, `TC-UI-FAITA-001/004` |

Автотести: `FaitaResourcesApiTest`, `FaitaImplicitResourceTest`, `FaitaResourcesUiTest`, `FaitaResourceFixture`.
Suite: `functional.xml`, `storage-regions.xml`, `regression.xml`, `ui.xml`, `faita-resources.xml`.

Повний тестовий дизайн CPMA-832: [`FAITA_IMPLICIT_RESOURCE_COUNT_TEST_PLAN.md`](FAITA_IMPLICIT_RESOURCE_COUNT_TEST_PLAN.md).

Якщо `GET /integrations/faita/resources` ≠ 200 — SkipException (немає FaitaResourceController на env).
