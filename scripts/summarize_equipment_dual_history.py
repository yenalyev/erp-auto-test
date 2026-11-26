"""Summarize per-operation evidence from the dual-history test, without inventing missing observations."""
import argparse
import json
import re
from pathlib import Path

def main():
    parser = argparse.ArgumentParser()
    parser.add_argument('--allure', required=True, type=Path)
    parser.add_argument('--output', required=True, type=Path)
    args = parser.parse_args()
    rows = []
    def observations(node):
        for attachment in node.get('attachments', []):
            if attachment.get('name') == 'Equipment dual history observation':
                yield attachment['source']
        for step in node.get('steps', []): yield from observations(step)
    for path in args.allure.glob('*-result.json'):
        result = json.loads(path.read_text(encoding='utf-8'))
        if not result.get('fullName', '').endswith('.operationCommentAppearsInBothHistories'): continue
        params = {p['name']: p['value'] for p in result.get('parameters', [])}
        row = dict(operation=params.get('operation'), status=result['status'], resultFile=path.name,
                   error=(result.get('statusDetails', {}).get('message') or '')[:2500])
        sources = list(observations(result))
        row['observationFiles'] = sources
        if sources:
            value = (args.allure / sources[-1]).read_text(encoding='utf-8')
            match = re.search(r'; expected=(.*?); unitNew=(.*?); globalNew=(.*?); unitUI=', value, re.S)
            assert match, value
            expected, unit, global_rows = match.groups()
            row.update(expected=expected, unitApiRows=unit, globalApiRows=global_rows,
                       unitApiExact=unit.count('EquipmentHistoryResponse(') == 1 and f'comment={expected})' in unit,
                       globalApiExact=global_rows.count('EquipmentHistoryResponse(') == 1 and f'comment={expected})' in global_rows)
            for name in ('unitUI', 'unitReload', 'globalUI', 'globalReload'):
                row[name] = re.search(r'; ' + name + r'=(true|false)', value)[1] == 'true'
        else: row['incompleteObservation'] = True
        rows.append(row)
    rows.sort(key=lambda r: r['operation'] or '')
    args.output.write_text(json.dumps(rows, ensure_ascii=False, indent=2), encoding='utf-8')
    print(json.dumps([dict(operation=r['operation'], status=r['status'],
                          unitApi=r.get('unitApiExact'), globalApi=r.get('globalApiExact'),
                          unitUI=r.get('unitUI'), globalUI=r.get('globalUI'),
                          complete=not r.get('incompleteObservation', False)) for r in rows]))

if __name__ == '__main__': main()
