"""Extract actual TestNG results and retain only XLSX/PNG evidence for inventory Excel."""
import argparse
from collections import Counter
import json
from pathlib import Path
import re
import shutil
import xml.etree.ElementTree as ET

ROOT = Path(__file__).resolve().parents[1]


def report(build: Path, destination: Path):
    methods = {}
    for relative in ('functional/inventory/InventoryExcelExportApiTest.java', 'ui/InventoryExcelExportUiTest.java'):
        source = ROOT / 'src/test/java/com/erp/tests' / relative
        for case_id, method in re.findall(r'@TestCaseId\("([^"]+)"\)(?:(?!@TestCaseId)[\s\S])*?public void (\w+)\(', source.read_text(encoding='utf-8')):
            methods[(source.stem, method)] = case_id
    tree = ET.parse(build / 'surefire-reports/testng-results.xml').getroot()
    results = []
    configurations = []
    for suite in tree.findall('suite'):
        for test in suite.findall('test'):
            for klass in test.findall('class'):
                for method in klass.findall('test-method'):
                    if method.get('is-config') == 'true':
                        if method.get('status') != 'PASS':
                            configurations.append(dict(method=method.get('name'), status=method.get('status'),
                                                       message=method.findtext('exception/message', '').strip()))
                        continue
                    key = (klass.get('name').split('.')[-1], method.get('name'))
                    case_id = methods[key]
                    results.append(dict(testCaseId=case_id, method='#'.join(key),
                                        status={'PASS': 'PASS', 'FAIL': 'FAIL', 'SKIP': 'SKIPPED'}[method.get('status')],
                                        durationMs=int(method.get('duration-ms')),
                                        executedAt=method.get('started-at').split(' ')[0],
                                        errorMessage=method.findtext('exception/message', '').strip() or None))
    assert len(results) == len(methods) == 9, 'Incomplete run cannot be published as nine results'
    destination.mkdir(parents=True, exist_ok=True)
    evidence = destination / 'inventory-excel-evidence'
    evidence.mkdir(exist_ok=True)
    retained = []

    def attachments(node):
        yield from node.get('attachments', [])
        for step in node.get('steps', []):
            yield from attachments(step)

    for file in (build / 'allure-results').glob('*-result.json'):
        result = json.loads(file.read_text(encoding='utf-8'))
        for item in attachments(result):
            if item.get('type') not in ('image/png', 'application/vnd.openxmlformats-officedocument.spreadsheetml.sheet'):
                continue
            source = build / 'allure-results' / item['source']
            if source.is_file():
                shutil.copy2(source, evidence / source.name)
                retained.append(dict(test=result.get('name'), name=item.get('name'), path=str(source.name)))
    data = dict(environment='dev', suite='inventory-excel-export',
                counts=dict(Counter(item['status'] for item in results)),
                configurationFailures=configurations, results=results, evidence=retained)
    path = destination / 'inventory-excel-dev-results.json'
    path.write_text(json.dumps(data, ensure_ascii=False, indent=2) + '\n', encoding='utf-8')
    print(json.dumps(dict(counts=data['counts'], configurationFailures=len(configurations), evidence=len(retained))))
    return data


if __name__ == '__main__':
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument('--build', type=Path, required=True)
    parser.add_argument('--destination', type=Path, required=True)
    args = parser.parse_args()
    report(args.build, args.destination)
