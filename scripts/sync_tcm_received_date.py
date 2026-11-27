#!/usr/bin/env python3
"""Synchronize received-date documentation and automated cases with TCM.

The sync upserts documentation, acceptance criteria, and cases by business ID.
It does not publish ERP test run results.
"""
from __future__ import annotations

from pathlib import Path
from typing import Any

import sync_tcm_relocation_batch_accounting as core


ROOT = Path(__file__).resolve().parent.parent
core.FEATURE_ID = "REQ-EDIT_REL-009"
core.FEATURE_PARENT_ID = "REQ-EDIT_REL"
core.FEATURE_TITLE = "Дата отримання у журналі переміщень"
core.FEATURE_DESCRIPTION = (
    "Обрана дата зовнішнього отримання або видачі та дата прийняття внутрішнього "
    "переміщення зберігаються в колонці «Отримано»."
)
core.FEATURE_MODULE = "EDIT_REL"
core.FEATURE_PRIORITY = "HIGH"
core.DOCUMENTATION_PATH = ROOT / "docs" / "RECEIVED_DATE_TEST_PLAN.md"
core.ACCEPTANCE_CRITERIA = [
    (
        "AC-01",
        "Під час зовнішнього отримання дата з поля «Дата» форми, включно з датою в минулому, "
        "записується в «Отримано» замість поточної дати.",
    ),
    (
        "AC-02",
        "Під час видачі зовнішньому отримувачу дата з форми видачі записується в «Отримано» "
        "для автоматично завершеного переміщення.",
    ),
    (
        "AC-03",
        "Кнопка «Прийняти» приймає внутрішнє переміщення одним кліком без модалки й вибору дати. "
        "Статус стає FINISHED («Прийнято»), receivedAt — поточний день Europe/Kyiv, незалежно від дати "
        "відправлення; date не змінюється. Повторне читання й журнал «Отримано» підтверджують результат. "
        "PUT FINISHED з актуальною version без receivedDate повертає HTTP 200: сервер автоматично встановлює "
        "поточний день Europe/Kyiv, зберігає FINISHED і receivedAt; date відправлення незмінна. "
        "Повторні та конкурентні запити не зараховують залишок двічі; стороння локація не змінюється. "
        "Два різні CREATED-переміщення одного ресурсу по 1 одиниці між тими самими складами "
        "при одночасному FINISHED з актуальною version кожного та сьогоднішньою receivedDate "
        "можуть повернути 200 + 409 або 200 + 200. При 409 відхилене переміщення залишається CREATED "
        "без receivedAt і без зарахування його одиниці; успішне FINISHED, отримувач +1. Користувач оновлює "
        "дані та повторює прийняття відхиленого ID з актуальною version; повтор повертає 200. "
        "Зрештою обидва FINISHED, отримувач сумарно +2, відправник без повторного списання, контрольні дані "
        "незмінні. ReceivedAt відповідає дню кожного успішного прийняття Europe/Kyiv. Автоматичний повтор "
        "системою не вимагається; при двох 200 повтор не потрібен. HTTP 500 залишається помилкою."
    ),
]


def case(
    test_id: str,
    ac_key: str,
    title: str,
    action: str,
    expected: str,
    *,
    ui: bool = False,
) -> dict[str, Any]:
    methods = {
        "TC-REL-RECEIVED-DATE-001": "externalReceiveUsesSelectedDate",
        "TC-REL-RECEIVED-DATE-002": "externalSendUsesSelectedDateAsReceivedDate",
        "TC-REL-RECEIVED-DATE-003": "internalAcceptanceUsesCurrentDateWithoutChangingSendDate",
        "TC-REL-RECEIVED-DATE-004": "replayDoesNotCreditTwice",
        "TC-REL-RECEIVED-DATE-005": "concurrentSameTransferCreditsOnce",
        "TC-REL-RECEIVED-DATE-006": "concurrentDifferentTransfersBothPersist",
        "TC-REL-RECEIVED-DATE-007": "onlyRecipientOwnerCanAccept",
        "TC-REL-RECEIVED-DATE-008": "acceptanceWithoutClientDateUsesToday",
        "TC-UI-REL-RECEIVED-DATE-001": "recipientAcceptsImmediatelyWithCurrentDate",
        "TC-UI-REL-RECEIVED-DATE-002": "receiveFormUsesChosenDateInReceivedJournal",
        "TC-UI-REL-RECEIVED-DATE-003": "externalSendFormUsesChosenDateInReceivedJournal",
        "TC-REL-DATE-017": "tsukRecipientCanAlwaysAcceptOldRelocation",
    }
    package = "ui" if ui else "functional/relocation"
    cls = "RelocationReceivedDateUiTest" if ui else "RelocationReceivedDateTest"
    if test_id == "TC-REL-DATE-017": cls = "RelocationOneDayLimitTest"
    code = f"src/test/java/com/erp/tests/{package}/{cls}.java#{methods[test_id]}"
    return {
        "featureId": core.FEATURE_ID,
        "acKey": ac_key,
        "testId": test_id,
        "title": title,
        "description": f"Дата в журналі «Отримано»: {title}. Автотест: {code}. Suites: received-date, relocations, regression.",
        "priority": "HIGH",
        "severity": "MAJOR",
        "status": "ACTIVE",
        "testType": "UI" if ui else "FUNCTIONAL",
        "preconditions": (
            "Є активні внутрішні локації, зовнішній постачальник/отримувач, "
            "доступний ресурс і користувач із правом на операцію."
        ),
        "expectedResult": expected,
        "tags": "relocation,received-date,automated",
        "apiAutomationIds": [] if ui else [test_id],
        "uiAutomationIds": [test_id] if ui else [],
        "steps": [
            {"stepOrder": 1, "actionText": action, "expectedText": expected},
            {
                "stepOrder": 2,
                "actionText": "Знайти створене переміщення у журналі «Отримано» та звірити дати.",
                "expectedText": expected,
            },
        ],
    }


core.CASES = [
    case(
        "TC-REL-RECEIVED-DATE-001", "AC-01",
        "Зовнішнє отримання з обраною датою в минулому",
        "Через API отримати ресурс від зовнішнього постачальника, задавши дату три дні тому.",
        "Відповідь і запис журналу містять обрану дату в receivedAt за календарем Києва.",
    ),
    case(
        "TC-REL-RECEIVED-DATE-002", "AC-02",
        "Видача зовнішньому отримувачу з обраною датою",
        "Через API видати ресурс зовнішньому отримувачу, задавши дату два дні тому.",
        "Переміщення має стан AUTO_FINISHED; відповідь і журнал отримувача містять обрану дату в receivedAt.",
    ),
    case(
        "TC-REL-RECEIVED-DATE-003", "AC-03",
        "Прийняття внутрішнього переміщення поточною датою",
        "Надіслати ресурс чотири дні тому; передати FINISHED, receivedDate=сьогодні, version зі snapshot. Перевірити persisted GET, журнал, точні залишки та контрольні дані.",
        "FINISHED з поточною датою receivedAt; date лишається датою відправки; рівно +1 у отримувача; контрольний склад і сусідній ресурс незмінні.",
    ),
    case(
        "TC-UI-REL-RECEIVED-DATE-001", "AC-03",
        "Один клік «Прийняти» без модалки та вибору дати",
        "Створити відправку позавчора та контрольну відправку. На локації отримувача у «В дорозі» натиснути «Прийняти» один раз. Перевірити відсутність діалогу, перезавантажити журнал.",
        "Модалка й вибір дати відсутні; FINISHED сьогодні; дата надсилання не змінена; запис у «Отримано», відсутній у «В дорозі»; контрольна відправка CREATED, рівно +1.",
        ui=True,
    ),
    case(
        "TC-UI-REL-RECEIVED-DATE-002", "AC-01",
        "Дата з UI-форми «Отримано»",
        "У формі зовнішнього отримання вибрати вчорашню дату й підтвердити операцію.",
        "Запис журналу «Отримано» має вчорашню дату, а не дату створення запису.",
        ui=True,
    ),
    case(
        "TC-UI-REL-RECEIVED-DATE-003", "AC-02",
        "Дата з UI-форми видачі назовні",
        "У формі видачі зовнішньому отримувачу вибрати вчорашню дату й підтвердити операцію.",
        "Автоматично завершене переміщення показує в журналі «Отримано» вибрану дату.",
        ui=True,
    ),
    case("TC-REL-RECEIVED-DATE-004", "AC-03", "Повтор прийняття не дублює залишок",
         "Прийняти переміщення, повторити збережений FINISHED payload/version, повторно прочитати запис і залишок.",
         "Повтор відхилений 4xx; дата незмінна; рівно +1 у отримувача; контрольні дані незмінні."),
    case("TC-REL-RECEIVED-DATE-005", "AC-03", "Конкурентне прийняття одного переміщення",
         "Два FINISHED зі спільного snapshot/version через barrier; зафіксувати перекриття, GET та залишки.",
         "Один 200, одна контрольована 4xx; FINISHED сьогодні, рівно +1; контрольні дані незмінні."),
    {
        **case("TC-REL-RECEIVED-DATE-006", "AC-03",
               "Конкурентне прийняття двох переміщень із повтором користувачем після 409",
               "Конкурентний PUT resolve; після 409 користувач оновлює дані та повторює прийняття.",
               "Допустимі 200 + 409 з подальшим повтором користувачем або 200 + 200 без повтору. "
               "При 409 відхилене переміщення CREATED без receivedAt і без зарахування; recipient +1. "
               "Після оновлення даних і повтору тільки відхиленого ID з актуальною version — HTTP 200. "
               "Зрештою обидва FINISHED, receivedAt — день кожного успішного прийняття Europe/Kyiv; "
               "date відправлення незмінна; recipient сумарно рівно +2, sender і контроль незмінні. "
               "5xx, дублювання та часткове збереження відхиленої операції неприпустимі."),
        "description": "Погоджений 31.10.2026 бізнес-процес: після конкурентного 409 користувач оновлює дані "
                       "та повторює прийняття. Джерело: docs/RECEIVED_DATE_TEST_PLAN.md, TC-REL-RECEIVED-DATE-006. "
                       "Автотест src/test/java/com/erp/tests/functional/relocation/RelocationReceivedDateTest.java"
                       "#concurrentDifferentTransfersBothPersist реалізує проміжний GET/залишки, окреме оновлення "
                       "даних та повторний PUT лише відхиленого ID, фінальні GET/журнал, два FINISHED і +2. "
                       "До трьох власних конкурентних пар для отримання 409; якщо всі відповіли 200 + 200, "
                       "гілка повтору SKIP. Історичний FAIL збережено; новий результат — окремий dev-прогін. "
                       "Suites: received-date, relocations, regression.",
        "preconditions": "ERP dev; ADMIN створює власні parent/sender/recipient/control і ресурс; два різні "
                         "CREATED-переміщення одного ресурсу по 1 одиниці між sender і recipient. "
                         "Прийняття і повтор у межах одного дня Europe/Kyiv; авторизовані клієнти мають право прийняття.",
        "steps": [
            {"stepOrder": 1, "actionText": "GET обох переміщень; зберегти актуальні ID/version і snapshot залишків після відправлення.",
             "expectedText": "Обидва CREATED, receivedAt порожня; відомі баланси sender/recipient/control та сусіднього ресурсу."},
            {"stepOrder": 2, "actionText": "Прогріти два окремі клієнти; через barrier одночасно PUT resolve з власними ID/version, FINISHED і поточною receivedDate; зберегти перекриття й відповіді.",
             "expectedText": "200 + 409 або 200 + 200. 5xx неприпустимі. Для 200 + 200 перейти до фінального GET; гілка повтору в цьому виконанні неперевірена."},
            {"stepOrder": 3, "actionText": "Для 200 + 409 повторним GET прочитати обидва записи і всі контрольні залишки до повтору.",
             "expectedText": "Один FINISHED із receivedAt, інший CREATED без receivedAt; recipient +1. Sender/control/сусідній ресурс незмінні; відхилена операція не має часткового зарахування."},
            {"stepOrder": 4, "actionText": "Користувач оновлює дані відхиленого переміщення: GET актуальної version; повторно приймає тільки цей ID новим PUT FINISHED + version + поточна receivedDate.",
             "expectedText": "Повтор повертає HTTP 200. Перший успішний ID не приймається повторно. Автоматичний повтор системою не потрібний."},
            {"stepOrder": 5, "actionText": "Повторним GET обох записів, журналу «Отримано» і залишків перевірити підсумок до cleanup.",
             "expectedText": "Два FINISHED; receivedAt відповідає дню успіху, date відправлення незмінна; recipient сумарно рівно +2 від snapshot, без дублювання; sender і контроль незмінні. Cleanup не замінює повтор користувача."},
        ],
    },
    case("TC-REL-RECEIVED-DATE-007", "AC-03", "Лише власник отримувача приймає переміщення",
         "Створити власника сторонньої локації й власника отримувача. Перевірити відмову за ID та наступне дозволене прийняття.",
         "Сторонній 403, стан/дата/залишок незмінні; отримувач 200 FINISHED сьогодні, рівно +1; контрольні дані незмінні."),
    case("TC-REL-RECEIVED-DATE-008", "AC-03", "Автоматична дата без receivedDate у запиті",
         "ADMIN створює власні локації та відправку чотири дні тому у CREATED. Створити власника отримувача; "
         "GET актуальної version. Від його імені PUT resolve?storageId=recipientId з FINISHED + version; "
         "перевірити відсутність receivedDate в JSON. Зберегти відповідь, GET і залишки також при 500, до cleanup.",
         "200 FINISHED, receivedAt сьогодні Europe/Kyiv, date відправки збережена, отримувач рівно +1; "
         "відправник без повторного списання, контрольний склад і сусідній ресурс незмінні; журнал підтверджує успіх."),
    {
        **case(
            "TC-REL-DATE-017", "AC-08",
            "Прийняття давнього переміщення поточною датою",
            "Створити внутрішнє переміщення у TSUK-ієрархії датою 30 днів тому й прийняти його поточною датою.",
            "Вік переміщення не забороняє прийняття; «Надіслано» зберігає стару дату, а «Отримано» показує сьогоднішню дату прийому.",
        ),
        "_ownerFeatureId": "REQ-EDIT_REL",
        "_ownerAcKey": "AC-08",
    },
]


if __name__ == "__main__":
    raise SystemExit(core.main())
