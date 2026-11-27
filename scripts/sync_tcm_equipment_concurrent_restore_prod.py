"""Use the configured production MCP over stdio when the desktop transport is unavailable."""
import argparse
import json
import os
from pathlib import Path
import queue
import subprocess
import threading
import tomllib

ROOT = Path(__file__).resolve().parents[1]
AUDIT = ROOT / 'docs/audits/2026-10-29'


class ProductionMcp:
    def __init__(self):
        config = tomllib.loads((Path.home() / '.codex/config.toml').read_text(encoding='utf-8'))
        server = config['mcp_servers']['tcm-ai-prod']
        assert server['env']['TCM_BASE_URL'] == 'http://tcm.lab'
        self.process = subprocess.Popen([server['command'], *server['args']],
            env={**os.environ, **server['env']}, stdin=subprocess.PIPE, stdout=subprocess.PIPE,
            stderr=subprocess.DEVNULL, text=True, encoding='utf-8')
        self.messages = queue.Queue()
        threading.Thread(target=self._read, daemon=True).start()
        self.request_id = 0
        self.request('initialize', {'protocolVersion': '2024-11-05', 'capabilities': {},
                                  'clientInfo': {'name': 'erp-equipment-retest', 'version': '1.0'}})
        self.send({'jsonrpc': '2.0', 'method': 'notifications/initialized'})

    def _read(self):
        for line in self.process.stdout:
            self.messages.put(json.loads(line))

    def send(self, message):
        self.process.stdin.write(json.dumps(message, ensure_ascii=False) + '\n')
        self.process.stdin.flush()

    def request(self, method, params):
        self.request_id += 1
        self.send({'jsonrpc': '2.0', 'id': self.request_id, 'method': method, 'params': params})
        while True:
            result = self.messages.get(timeout=45)
            if result.get('id') == self.request_id:
                if 'error' in result:
                    raise RuntimeError(result['error'])
                return result['result']

    def call(self, name, **arguments):
        result = self.request('tools/call', {'name': name, 'arguments': {'projectId': 1, **arguments}})
        if result.get('isError'):
            raise RuntimeError(result['content'][0]['text'])
        return json.loads(result['content'][0]['text'])

    def close(self):
        self.process.terminate()
        self.process.wait(timeout=10)


def main():
    parser = argparse.ArgumentParser()
    parser.add_argument('--results', type=Path)
    parser.add_argument('--read-only', action='store_true')
    args = parser.parse_args()
    payload = json.loads((AUDIT / 'equipment-concurrent-restore-tcm-payload.json').read_text(encoding='utf-8'))
    mcp = ProductionMcp()
    try:
        feature = mcp.call('get_feature', featureId=payload['feature']['featureId'])
        case = mcp.call('get_test_case', testId='TC-EQRH-API-005')
        before_path = AUDIT / 'equipment-concurrent-restore-tcm-prod-before.json'
        if not before_path.exists():
            before_path.write_text(json.dumps(dict(feature=feature, case=case), ensure_ascii=False, indent=2), encoding='utf-8')
        if args.read_only:
            print(json.dumps(dict(baseUrl='http://tcm.lab', featureId=feature['id'], caseId=case['id'],
                                  testId=case['testId'], automation=case['automation'])))
            return
        mcp.call('update_feature', featureId=feature['featureId'], documentation=payload['feature']['documentation'])
        for ac in payload['acs']:
            saved_ac = next(a for a in feature['acceptanceCriteria'] if a['acId'] == ac['acKey'])
            mcp.call('update_acceptance_criterion', id=saved_ac['id'], text=ac['text'])
        mcp.call('update_test_case', **payload['cases'][0])
        saved_feature = mcp.call('get_feature', featureId=feature['featureId'])
        saved_case = mcp.call('get_test_case', testId=case['testId'])
        assert saved_feature['documentation'] == payload['feature']['documentation']
        for ac in payload['acs']:
            assert next(a['text'] for a in saved_feature['acceptanceCriteria'] if a['acId'] == ac['acKey']) == ac['text']
        expected = payload['cases'][0]
        for key in ('title', 'description', 'expectedResult', 'apiAutomationIds', 'uiAutomationIds', 'status'):
            assert saved_case[key] == expected[key], key
        assert saved_case['automation'] and saved_case['acId'] == expected['acKey']
        assert [(s['actionText'], s['expectedText']) for s in saved_case['steps']] == [(s['actionText'], s['expectedText']) for s in expected['steps']]
        report = dict(baseUrl='http://tcm.lab', transport='configured tcm-ai-prod stdio',
                      feature=saved_feature, case=saved_case)
        output_name = 'equipment-concurrent-restore-tcm-prod-definitions.json'
        if args.results:
            body = json.loads(args.results.read_text(encoding='utf-8'))
            body['featureId'] = feature['id']
            imported = mcp.call('import_test_run', **body)
            saved_run = mcp.call('get_test_run', runId=imported['runId'])
            assert saved_run['environment'] == 'dev'
            assert {i['testId']: i['status'] for i in saved_run['items']} == {i['testCaseId']: i['status'] for i in body['results']}
            assert imported['matched'] == len(body['results']) and not imported['unmatched']
            report['run'] = dict(importResponse=imported, readback=saved_run)
            output_name = body['remoteRunId'] + '-tcm-prod-run.json'
        (AUDIT / output_name).write_text(json.dumps(report, ensure_ascii=False, indent=2), encoding='utf-8')
        print(json.dumps(dict(baseUrl=report['baseUrl'], featureId=feature['id'], caseId=case['id'],
                              runId=report.get('run', {}).get('importResponse', {}).get('runId'))))
    finally:
        mcp.close()


if __name__ == '__main__':
    main()
