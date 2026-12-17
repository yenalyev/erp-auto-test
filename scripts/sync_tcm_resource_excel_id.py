"""Synchronize resource export ID requirement/cases to local TCM, preserving stable IDs."""
import argparse
import json
import tomllib
from pathlib import Path

import sync_tcm_relocation_batch_accounting as core

ROOT = Path(__file__).resolve().parents[1]
AUDIT = ROOT / 'docs/audits/2026-10-28'
core.FEATURE_ID = 'REQ-RES-EXPORT-ID'
core.FEATURE_PARENT_ID = None
core.FEATURE_TITLE = 'Експорт даних — Ресурси: ідентифікатор першою колонкою Excel'
core.FEATURE_DESCRIPTION = 'У Excel експорту довідника ресурсів перша колонка має заголовок «Ідентифікатор». Значення відповідає ідентифікатору ресурсу рядка. Назву явно прийнято користувачем 2026-10-28.'
core.FEATURE_MODULE = 'RES'
core.FEATURE_PRIORITY = 'HIGH'
core.DOCUMENTATION_PATH = ROOT / 'docs/RESOURCE_EXCEL_ID_TEST_PLAN.md'
core.ACCEPTANCE_CRITERIA = [('AC-01', 'У Excel «Ресурси (Довідник)» перша колонка має точний заголовок «Ідентифікатор»; значення відповідає ідентифікатору ресурсу відповідного рядка.')]

SPECS = [
    ('API-001', 'Ідентифікатор — перша колонка, старі заголовки збережено', 'ResourceExcelExportApiTest#idIsFirstColumnAndLegacyHeadersArePreserved',
     'Викликати GET /api/v1/export-analytics/export-resource без query/body як ADMIN.',
     'HTTP 200, XLSX, аркуш Словник ресурсів; заголовки Ідентифікатор, Назва, Одиниця виміру, Категорія, Тип дії, Тип носія, Завод, Вага, гр, Постачальник, Статус, Відповідальна служба. Остання колонка CPMA-1298 не зміщує попередні десять.'),
    ('API-002', 'ID відповідають ресурсам без зміщення метаданих', 'ResourceExcelExportApiTest#idsMatchResourcesAndDoNotShiftMetadata',
     'Створити активний ресурс з п’ятьма властивостями й архівований без властивостей; експортувати як ADMIN; повторити GET обох.',
     'Усі ID позитивні, непорожні та унікальні; два власні рядки точно відповідають реальним ID, назвам, одиницям, категоріям, властивостям/порожнім клітинкам і статусам. Обидва ресурси незмінні.'),
    ('API-003', 'Неавторизований користувач не завантажує ID', 'ResourceExcelExportApiTest#anonymousCannotDownloadResourceIds',
     'GET /api/v1/export-analytics/export-resource без автентифікації; повторний GET власних ресурсів як ADMIN.',
     'HTTP 401/403, без Content-Disposition; контрольні ресурси незмінні.'),
    ('UI-001', 'Реальний Excel ресурсів з UI містить Ідентифікатор першою колонкою', 'ResourceExcelExportUiTest#resourcesDownloadHasIdAsFirstColumn',
     'ADMIN: Експорт даних → Ресурси (Довідник) → Експорт в Excel; дочекатися download, прочитати XLSX; повторний GET власних ресурсів.',
     'GET без query/body, HTTP 200, XLSX; A1=Ідентифікатор, старі колонки зсунуті вправо без втрат; точні ID/метадані активного й архівованого ресурсів, унікальні непорожні ID; ресурси незмінні.'),
]
core.CASES = [dict(testId='TC-RES-XLS-ID-' + suffix, featureId=core.FEATURE_ID, acKey='AC-01',
                   title=title, description=method + '\n' + action, expectedResult=expected,
                   preconditions='ERP dev; ADMIN; існуючі unit/category читаються. ResourceExportFixture створює лише два власні ресурси; локації/залишки не потрібні.',
                   testData='Унікальні RES-XLS-ACT/ARCH; cleanup завжди архівує лише власні ID та перевіряє GET active=false.',
                   priority='HIGH', severity='MAJOR', status='ACTIVE', testType='UI' if suffix.startswith('UI') else 'FUNCTIONAL',
                   tags='resources,excel,id,automated,dev',
                   apiAutomationIds=[] if suffix.startswith('UI') else ['TC-RES-XLS-ID-' + suffix],
                   uiAutomationIds=['TC-RES-XLS-ID-' + suffix] if suffix.startswith('UI') else [],
                   steps=[dict(stepOrder=1, actionText=action, expectedText=expected)])
              for suffix, title, method, action, expected in SPECS]

def payload():
    return dict(feature=dict(featureId=core.FEATURE_ID, title=core.FEATURE_TITLE,
                             description=core.FEATURE_DESCRIPTION,
                             documentation=core.DOCUMENTATION_PATH.read_text(encoding='utf-8'), priority='HIGH'),
                acceptanceCriteria=[dict(acKey=k, text=t) for k,t in core.ACCEPTANCE_CRITERIA], cases=core.CASES)

if __name__ == '__main__':
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument('--payload', action='store_true')
    parser.add_argument('--local', action='store_true')
    parser.add_argument('--audit-prefix', default='resource-id-accepted-20261028')
    args = parser.parse_args()
    if args.payload:
        print(json.dumps(payload(), ensure_ascii=False))
    if args.local:
        cfg = tomllib.loads((Path.home()/'.codex/config.toml').read_text(encoding='utf-8'))
        client = core.TcmClient('http://localhost:18100', cfg['mcp_servers']['tcm-ai']['env']['TCM_AI_TOKEN'])
        report = core.sync(client)
        feature = client.request('GET', '/api/ai/projects/1/features/' + core.FEATURE_ID)
        cases = [client.request('GET', '/api/ai/projects/1/test-cases/' + c['testId']) for c in core.CASES]
        assert feature['documentation'] == payload()['feature']['documentation']
        for expected, actual in zip(core.CASES, cases):
            for key in ('title', 'description', 'expectedResult', 'steps', 'apiAutomationIds', 'uiAutomationIds'):
                if key != 'steps': assert actual[key] == expected[key], (expected['testId'], key)
            assert actual['featureId'] == core.FEATURE_ID and actual['acId'] == 'AC-01'
        AUDIT.mkdir(parents=True, exist_ok=True)
        (AUDIT/(args.audit_prefix+'-tcm-local-sync.json')).write_text(json.dumps(dict(report=report, feature=feature, cases=cases), ensure_ascii=False, indent=2), encoding='utf-8')
        print(json.dumps(dict(endpoint=client.base_url, featureId=feature['id'], cases=len(cases), readbackVerified=True)))
