"""Build reproducible TCM payload and Markdown cases from implemented PDF tests."""
import json
import re
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent
FEATURE_ID = "REQ-MFG-PDF"
AC = [
    ("AC-01", "Окреме глобальне право завантаження PDF надано Адміністратору."),
    ("AC-02", "Відділ якості має аналітику переміщень/плану, підрозділів, звіт Шефу та право завантаження PDF; користувач ролі може виконати upload через UI."),
    ("AC-03", "У спільній секції вкладень над усіма версіями доступні upload, негайний download оригіналу, збереження після reload та скасування без створення файла."),
    ("AC-04", "Download/list перевіряють tech-map-list::read (канонічне призначення tech-map.read); читач без manage скачує, upload без manage відхилено. Manage без read не дає download."),
    ("AC-05", "PDF належить groupId техкарти, зберігається після нової версії; upload не змінює інші карти та не створює версію."),
    ("AC-06", "Кнопка Вкладення в колонці Назва відкриває попап з активними документами вибраної карти без переходу зі списку. Кожен документ можна скачати. Без активних вкладень кнопка відсутня."),
    ("AC-07", "Повторний upload зберігає обидва документи, навіть з однаковою назвою; ID та байти незалежні."),
    ("AC-08", "Погоджений контракт: PDF, JPG/JPEG та PNG до 10 MiB включно зберігаються. Порожні/підроблені PDF, недозволені файли та PDF понад 10 MiB відхиляються без часткових записів."),
]
# Each tuple maps exactly one runnable method to one independently reportable TCM case.
SPECS = {
    "API-001": ("AC-01", "Окремий permission для вкладень техкарт", "Отримати каталог прав та знайти tech-map-attachment.manage.", "Право існує, має GLOBAL scope і відрізняється від tech-map-list.read."),
    "API-002": ("AC-01", "Новий permission у системного Адміністратора", "Отримати системну роль Адміністратор системи.", "Склад permissionKeys містить tech-map-attachment.manage без додавання його тестом."),
    "API-003": ("AC-02", "Чотири права ролі Відділ якості", "Отримати системну роль Відділ якості.", "GLOBAL роль містить manage вкладень, analytics.read, unit-analytics.read та dashboard_for_boss.read."),
    "API-004": ("AC-03", "Admin upload і download оригінального PDF", "Створити дві карти. Завантажити PDF multipart у першу. Отримати list, file, версії та стан другої карти.", "Метадані збережено; download=200/application/pdf з attachment disposition та оригінальними байтами; версія одна, друга карта та її вкладення не змінені."),
    "API-005": ("AC-05", "PDF зберігається після нової версії карти", "Завантажити PDF, виконати повний PUT зі збільшеною нормою input, отримати вкладення тієї самої групи.", "Створено нову версію з тим самим groupId; PDF має попередній ID та незмінні байти."),
    "API-006": ("AC-02", "Відділ якості завантажує PDF через API", "Створити користувача лише з роллю Відділ якості. Перевірити ефективні права та виконати upload для створеної карти.", "Усі чотири права ефективні; upload=200; Admin отримує оригінальні байти документа."),
    "API-007": ("AC-04", "Read дозволяє download без upload", "Створити PDF та актора лише з канонічним tech-map.read, що надає tech-map-list::read. Скачати файл; спробувати upload іншого PDF.", "Download=200 з оригіналом; upload=403; склад вкладень і байти попереднього файла не змінені."),
    "API-008": ("AC-04", "Manage без read не дозволяє download", "Актор лише з tech-map-attachment.manage викликає GET list та GET file існуючого PDF.", "Обидва GET=403; Admin усе ще отримує оригінальний PDF."),
    "API-009": ("AC-04", "Користувач без обох прав не має доступу до PDF", "Актор без призначених прав виконує upload і download існуючого PDF.", "Обидві операції=403; список і наявний документ не змінені."),
    "API-010": ("AC-08", "Порожній PDF відхилено без часткового запису", "Після валідного PDF завантажити empty.pdf із нульовими байтами.", "HTTP 400; список дорівнює попередньому, валідний PDF не змінено."),
    "API-011": ("AC-08", "Текст під виглядом PDF відхилено", "Після валідного PDF завантажити текст як fake.pdf з application/pdf.", "HTTP 400; немає нового вкладення, попередні байти збережено."),
    "API-012": ("AC-08", "Недозволений формат відхилено", "Після валідного PDF надіслати bad.txt з text/plain.", "HTTP 400; немає нового вкладення, попередній PDF не змінено."),
    "API-013": ("AC-08", "PDF понад погоджений ліміт відхилено", "Після валідного PDF надіслати PDF розміром 10 MiB + 1 байт.", "HTTP 400 або транспортний 413; немає часткового запису, попередній PDF збережено."),
    "API-015": ("AC-08", "PNG зберігається поруч із PDF", "Додати валідний PNG до карти з PDF, скачати обидва документи.", "Upload=200; скачаний PNG має image/png і точні байти; наявний PDF не змінено."),
    "API-016": ("AC-08", "JPG зберігається поруч із PDF", "Додати валідний JPG до карти з PDF, скачати обидва документи.", "Upload=200; скачаний JPG має image/jpeg і точні байти; наявний PDF не змінено."),
    "API-017": ("AC-08", "Розширення JPEG підтримується", "Додати валідний JPEG до карти з PDF, скачати обидва документи.", "Upload=200; скачаний JPEG має image/jpeg і точні байти; наявний PDF не змінено."),
    "API-018": ("AC-08", "PDF рівно 10 MiB приймається", "Додати PDF рівно 10 MiB до карти з іншим PDF; скачати обидва документи.", "Upload=200; обидва незалежні ID присутні у списку; байти великого та попереднього PDF точні."),
    "API-014": ("AC-07", "Два upload з однаковою назвою зберігають обидва PDF", "Завантажити два різних PDF як tech-map.pdf до тієї самої групи; скачати кожен за ID.", "Два різні ID; список містить обидва; кожний download повертає власні байти."),
    "UI-001": ("AC-03", "Завантаження та негайне скачування PDF через форму", "Admin відкриває історію версій, вибирає quality.pdf, зберігає та одразу скачує; перезавантажує сторінку.", "Upload=200; посилання видиме одразу й після reload; браузер зберігає quality.pdf з точними байтами; нова версія не створена."),
    "UI-002": ("AC-04", "Читач бачить download і не бачить керування PDF", "Створити користувача з tech-map.read і location.read для навігації, без manage вкладень, та карту з PDF. Відкрити історію версій і скачати файл.", "Download видимий та зберігає оригінальні байти; додавання, редагування й видалення приховані."),
    "UI-003": ("AC-06", "Попап вкладень із колонки Назва та скачування PDF", "Створити карту з двома PDF і сусідню карту з іншим PDF. У списку натиснути Вкладення в колонці Назва, скачати обидва документи, закрити попап. Відкрити вкладення сусідньої карти.", "Попап має назву вибраної карти та тільки її активні документи. Обидва PDF скачуються з точними байтами; URL списку не змінений. Після перемикання на іншу карту в попапі лише її документ."),
    "UI-004": ("AC-06", "Без вкладень немає кнопки відкриття попапа", "Відкрити список з новою картою без вкладень і перевірити її рядок у колонці Назва.", "Рядок видимий, кнопка Вкладення відсутня, попап закритий, кнопка перегляду версій доступна."),
    "UI-005": ("AC-03", "Скасування додавання не створює вкладення", "Відкрити додавання, вибрати cancel.pdf, скасувати та перезавантажити сторінку.", "Діалог закритий; POST attachment не відправлено; API list порожній."),
    "UI-006": ("AC-07", "Історія версій показує обидва PDF", "Додати два різні PDF до карти, відкрити історію та скачати кожний через його посилання.", "Одночасно видимі два посилання; обидва download зберігають відповідні оригінальні байти."),
    "UI-007": ("AC-02", "Відділ якості завантажує PDF через інтерфейс", "Створити користувача лише з роллю Відділ якості. Відкрити історію та завантажити PDF без додаткових ролей.", "Сторінка та додавання доступні; upload=200; новий download-лінк видимий."),
}


def build():
    cases = []
    for layer, source in [("API", "src/test/java/com/erp/tests/functional/tech_map/TechMapPdfApiTest.java"),
                          ("UI", "src/test/java/com/erp/tests/ui/TechMapPdfUiTest.java")]:
        text = (ROOT / source).read_text(encoding="utf-8")
        ids = re.findall(r'@TestCaseId\("(TC-TM-PDF-[A-Z]+-\d+)"\)', text)
        assert len(ids) == len(set(ids))
        for test_id in ids:
            ac, title, action, expected = SPECS[test_id.removeprefix("TC-TM-PDF-")]
            cases.append(dict(testId=test_id, acKey=ac, title=title, description=title,
                              preconditions="Dev ERP; браузерна сесія; власні тестові карти й користувачі. Системні ролі та постійні користувачі тест не змінює.",
                              testData="Валідний односторінковий PDF; унікальні карти; для RBAC свіжий користувач лише з заданими grants.",
                              expectedResult=expected, priority="HIGH", severity="MAJOR", status="ACTIVE",
                              testType="UI" if layer == "UI" else "FUNCTIONAL",
                              tags="tech-map,pdf,dev,automated" + (",rbac" if ac in ("AC-01", "AC-02", "AC-04") else ""),
                              apiAutomationIds=[test_id] if layer == "API" else [],
                              uiAutomationIds=[test_id] if layer == "UI" else [],
                              steps=[dict(stepOrder=1, actionText=action, expectedText=expected),
                                     dict(stepOrder=2, actionText="Прибрати тільки створені тестом вкладення, карти й призначення користувачів.", expectedText="Інші карти, документи та постійні користувачі не змінені.")]))
    assert len(cases) == len(SPECS)
    documentation = (ROOT / "docs/REQ-MFG-PDF.md").read_text(encoding="utf-8")
    payload = dict(feature=dict(featureId=FEATURE_ID, parentFeatureId="REQ-MFG-001", module="MFG",
                               title="Завантаження PDF у техкарти", description="PDF-вкладення техкарти, окремий permission, роль Відділ якості, скачування за read і спільність між версіями.",
                               priority="HIGH", documentation=documentation),
                   acceptanceCriteria=[dict(acKey=key, text=value) for key, value in AC], cases=cases)
    output = ROOT / "docs/audits/2026-10-16/tech-map-pdf-tcm-payload.json"
    output.parent.mkdir(parents=True, exist_ok=True)
    output.write_text(json.dumps(payload, ensure_ascii=False, indent=2) + "\n", encoding="utf-8")
    lines = ["# Тест кейси PDF у техкартах", "", "25 автоматизованих сценаріїв: 18 API та 7 UI. Кожний ID збігається з @TestCaseId і посиланням автоматизації TCM.", ""]
    for case in cases:
        lines.extend([f"## {case['testId']} {case['title']}", "", f"Критерій: {case['acKey']}.", "", f"Передумови: {case['preconditions']}", "",
                      f"1. {case['steps'][0]['actionText']}", "2. Прибрати створені тестом дані.", "", f"Очікувано: {case['expectedResult']}", ""])
    (ROOT / "docs/TECH_MAP_PDF_TEST_CASES.md").write_text("\n".join(lines), encoding="utf-8")
    print(json.dumps(payload, ensure_ascii=False))


if __name__ == "__main__":
    build()
