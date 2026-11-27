"""Select the latest actual invocation per scenario; preserve provenance and separate raw attempts."""
import argparse
import json
import re
from collections import Counter
from datetime import datetime, timedelta, timezone
from pathlib import Path


def executed_at(value):
    suffix = re.search(r' (EET|EEST|UTC)$', value)
    parsed = datetime.fromisoformat(re.sub(r' (?:EET|EEST|UTC)$', '', value))
    if parsed.tzinfo: return parsed
    if not suffix: raise ValueError(f'Timestamp has no timezone: {value}')
    offset = {'EET': 2, 'EEST': 3, 'UTC': 0}[suffix[1]]
    return parsed.replace(tzinfo=timezone(timedelta(hours=offset)))


def main():
    parser = argparse.ArgumentParser()
    parser.add_argument('--summaries', nargs='+', required=True, type=Path)
    parser.add_argument('--output', required=True, type=Path)
    parser.add_argument('--run', required=True)
    parser.add_argument('--observations', nargs='+', required=True, type=Path)
    parser.add_argument('--observation-output', required=True, type=Path)
    args = parser.parse_args()
    latest, configuration_failures, sources = {}, [], []
    for path in args.summaries:
        source = json.loads(path.read_text(encoding='utf-8'))
        sources.append(dict(run=source['run'], path=str(path), totals=source['totals']))
        for original in source['methods']:
            method = dict(original, sourceRun=source['run'], sourceSummary=str(path))
            if method['config']:
                if method['status'] != 'PASS': configuration_failures.append(method)
                continue
            key = (method['className'], method['method'], json.dumps(method['parameters'], ensure_ascii=False))
            if key not in latest or executed_at(method['startedAt']) > executed_at(latest[key]['startedAt']):
                latest[key] = method
    methods = sorted(latest.values(), key=lambda method: (method['className'], method['method'], str(method['parameters'])))
    counts = Counter(method['status'] for method in methods)
    output = dict(run=args.run, aggregation='latest actual invocation per class/method/parameters; not a new TestNG execution',
                  sources=sources, configurationFailures=configuration_failures,
                  totals=dict(total=len(methods), passed=counts['PASS'], failed=counts['FAIL'], skipped=counts['SKIP']), methods=methods)
    args.output.write_text(json.dumps(output, ensure_ascii=False, indent=2), encoding='utf-8')
    operations = {}
    for path in args.observations:
        for original in json.loads(path.read_text(encoding='utf-8')):
            assert not original.get('incompleteObservation'), f'Incomplete observation in {path}: {original["operation"]}'
            assert original['operation'] not in operations, f'Duplicate operation: {original["operation"]}'
            operations[original['operation']] = dict(original, sourceObservation=str(path))
    expected = {'ADDED', 'ASSIGNED', 'RETURNED', 'BROKEN', 'REPAIRED', 'WRITE_OFF', 'RESTORED', 'SENT', 'RECEIVED'}
    assert set(operations) == expected, f'Missing/unexpected operations: {set(operations) ^ expected}'
    args.observation_output.write_text(json.dumps(sorted(operations.values(), key=lambda row: row['operation']),
                                                 ensure_ascii=False, indent=2), encoding='utf-8')
    assert not configuration_failures, 'Configuration failure: results are incomplete; do not publish a complete result'
    print(json.dumps(dict(totals=output['totals'], observations=len(operations), sourceAttempts=len(sources))))


if __name__ == '__main__': main()
