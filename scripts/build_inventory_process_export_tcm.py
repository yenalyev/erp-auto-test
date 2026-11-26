"""Build inventory history Excel documentation/cases; validate every automation mapping."""
import argparse
import json
from pathlib import Path
import re

ROOT = Path(__file__).resolve().parents[1]
FEATURE_ID = 'REQ-INV-EXPORT'


def payload():
    documentation = (ROOT / 'docs/REQ-INV-EXPORT.md').read_text(encoding='utf-8')
    criteria = [dict(featureId=FEATURE_ID, acKey=key, text=text) for key, text in
                re.findall(r'^- \*\*(AC-\d+):\*\* (.+)$', documentation, re.M)]
    cases = []
    for test_id, layer, title, ac_key, body in re.findall(
            r'^### (TC-INV-EXPORT-(API|UI)-\d+) — (.+?) \[(AC-\d+)\]\n(.*?)(?=^### |^## |\Z)',
            documentation, re.M | re.S):
        class_name, method = re.search(r'Автотест: `(\w+)#(\w+)`', body).groups()
        package = 'functional/inventory' if layer == 'API' else 'ui'
        source = (ROOT / f'src/test/java/com/erp/tests/{package}/{class_name}.java').read_text(encoding='utf-8')
        assert re.search(r'@TestCaseId\("' + re.escape(test_id) + r'"\)(?:(?!@TestCaseId)[\s\S])*?void ' + method + r'\(', source), test_id
        actions = re.findall(r'^\d+\. (.+)$', body, re.M)
        expected = re.search(r'^Очікування: (.+)$', body, re.M).group(1)
        cases.append(dict(projectId=1, featureId=FEATURE_ID, acKey=ac_key, testId=test_id, title=title,
            description=f'{class_name}#{method}; suite inventory-process-export.\n'+body.strip(),
            preconditions='ERP dev або staging; ADMIN; ізольована локація, 3 ресурси, 4 історичні процеси. UI: Chrome. JDBC/SSH не потрібні.',
            testData='InventoryNameFilterFixture з 1000-символьним коментарем: mixed +2.25/-3.5/+4, cableOnly +1, manual/rejected без diff. Власні залишки 12.25/6.5/15; cleanup ресурсів та локації.',
            expectedResult=expected, status='ACTIVE', priority='HIGH', severity='MAJOR',
            testType='FUNCTIONAL' if layer == 'API' else 'UI', tags='inventory,history,excel,automated,dev,staging',
            apiAutomationIds=[test_id] if layer == 'API' else [], uiAutomationIds=[test_id] if layer == 'UI' else [],
            steps=[dict(stepOrder=i, actionText=action, **({'expectedText': expected} if i == len(actions) else {}))
                   for i, action in enumerate(actions, 1)]))
    assert len(criteria) == 3 and len(cases) == 7
    return dict(feature=dict(projectId=1, featureId=FEATURE_ID, parentFeatureId='REQ-WMS-003', module='WMS',
        title='Інвентаризація — експорт в Excel', priority='HIGH',
        description='Історія інвентаризацій у XLSX: метадані, розбіжності, фільтри, об’єднання комірок, повнота вибірки та реальна кнопка Excel.',
        documentation=documentation), criteria=criteria, cases=cases)


if __name__ == '__main__':
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument('--output', type=Path, required=True)
    args = parser.parse_args()
    args.output.parent.mkdir(parents=True, exist_ok=True)
    args.output.write_text(json.dumps(payload(), ensure_ascii=False, indent=2)+'\n', encoding='utf-8')
    print('Validated 3 AC and 7 automated cases')
