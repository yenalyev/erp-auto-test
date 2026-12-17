import json
from collections import Counter
from pathlib import Path
import xml.etree.ElementTree as ET

audit = Path('docs/audits/2026-11-25/resource-request-row-r1')
run = audit / 'resource-request-row-dev-20261125-r2'
tree = ET.parse(run/'surefire-reports/testng-results.xml').getroot()
methods = [n for n in tree.findall('.//test-method') if n.get('is-config') != 'true']
configs = [n for n in tree.findall('.//test-method') if n.get('is-config') == 'true']
lines = ['# Фактичний прогін: запити на ресурси, кліки рядка', '',
         'ERP dev: https://dev.cukerochka.sbs. Europe/Kyiv, 25.11.2026.', '',
         '## TestNG', '', f'- Статуси методів: {dict(Counter(n.get("status") for n in methods))}',
         f'- Configuration failures/skips: {len([n for n in configs if n.get("status") != "PASS"])}', '',
         '## Сценарії та cleanup', '']
for n in methods:
    params = [(p.findtext('value') or '').strip() for p in n.findall('./params/param')]
    lines += [f'- `{n.get("name")}{params}` — **{n.get("status")}**, {n.get("duration-ms")} ms.']
    message = (n.findtext('exception/message') or '').strip()
    if message: lines += ['', '```text', message[:7000], '```', '']
for n in configs:
    if n.get('name') == 'cleanup' or n.get('status') != 'PASS':
        lines += [f'- Configuration `{n.get("name")}` — **{n.get("status")}**.']
        message = (n.findtext('exception/message') or '').strip()
        if message: lines += ['', '```text', message[:7000], '```', '']
framework = ET.parse(audit/'framework/surefire-reports/testng-results.xml').getroot()
complete = [n for n in framework.findall('.//test-method')
            if n.get('name') == 'allRunnableErpTestsAreRegisteredInRegressionSuite']
lines += ['', '## Framework', '',
          f'- TestNG: total={framework.get("total")}, PASS={framework.get("passed")}, FAIL={framework.get("failed")}, SKIP={framework.get("skipped")}.',
          f'- RegressionSuiteCompletenessTest: {[n.get("status") for n in complete]}.', '',
          '## Allure та скріншоти', '']
allure_counts = Counter()
screenshots = 0
def images(nodes):
    for node in nodes:
        for a in node.get('attachments', []):
            if a.get('type') == 'image/png': yield a
        yield from images(node.get('steps', []))
for path in sorted((run/'allure-results').glob('*-result.json')):
    result = json.loads(path.read_text(encoding='utf-8'))
    allure_counts[result['status']] += 1
    lines += [f'### {result["name"]}', '', f'- Allure: **{result["status"]}**.', '']
    for a in images([result]):
        source = run/'allure-results'/a['source']
        assert source.is_file(), source
        screenshots += 1
        lines += [f'- [{a["name"]}]({source.relative_to(audit).as_posix()})']
    lines += ['']
lines += [f'Allure statuses: {dict(allure_counts)}. Скріншоти: {screenshots}.', '']
(audit/'evidence-index.md').write_text('\n'.join(lines), encoding='utf-8')
print(dict(testng=dict(Counter(n.get('status') for n in methods)),
           configFailures=sum(n.get('status') != 'PASS' for n in configs),
           cleanup=[n.get('status') for n in configs if n.get('name') == 'cleanup'],
           allure=dict(allure_counts), screenshots=screenshots,
           framework=framework.attrib, completeness=[n.get('status') for n in complete]))
