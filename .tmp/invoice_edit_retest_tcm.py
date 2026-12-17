import sys
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
sys.path.insert(0, str(ROOT / 'scripts'))
import sync_tcm_supplier_invoice_new_model as sync

sync.AUDIT = ROOT / 'docs/audits/2026-12-16/supplier-invoice-edit-model-20261216-r1'
sync.SPECS[:] = [s for s in sync.SPECS if s[0] in ('API-026', 'UI-017')]
sync.SPECS[:] = [(suffix, title, method,
    'Створити чернетку UNKNOWN з оригінальною бухгалтерською назвою та ресурсним рядком; відкрити картку й редактор; змінити вид на Майно, ввести нову назву й вибрати Створити модель; зберегти; повторно відкрити картку та редактор.' if suffix.startswith('UI') else
    'Створити чернетку UNKNOWN та контрольний ресурсний рядок; отримати повний snapshot із GET; змінити тільки UNKNOWN на EQUIPMENT з equipmentModelName, equipmentModelId=null; PUT із id/version; повторний GET накладної та каталогу.',
    'Успішне збереження; одна нова ACTIVE модель у довіднику, правильний зв’язок із тим самим рядком. Бухгалтерська назва та ресурсний рядок незмінні; повторне відкриття показує збережені дані; запаси незмінні.')
    for suffix, title, method, _, _ in sync.SPECS]
for environment in ('production', 'stage'):
    if len(sys.argv) > 1:
        sync.results.AUDIT = sync.AUDIT
        sync.results.import_results(environment, Path(sys.argv[1]))
    else:
        sync.sync(environment)
