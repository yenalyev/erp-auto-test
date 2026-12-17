"""Compare saved resource XLSX files with a unique reference and a read-only SQL probe."""
import argparse
from collections import defaultdict
from decimal import Decimal
import hashlib
import json
from pathlib import Path
import re
import xml.etree.ElementTree as ET
import zipfile

NS = {'s': 'http://schemas.openxmlformats.org/spreadsheetml/2006/main'}
PAGE_SIZE = 500


def fenced_json(path):
    match = re.search(r'```json\s*(.*?)\s*```', path.read_text(encoding='utf-8'), re.S)
    if not match:
        raise ValueError(f'Missing JSON evidence: {path}')
    return json.loads(match.group(1))


def read_workbook(path):
    with zipfile.ZipFile(path) as archive:
        strings = []
        if 'xl/sharedStrings.xml' in archive.namelist():
            strings = [''.join(item.itertext()) for item in
                       ET.fromstring(archive.read('xl/sharedStrings.xml')).findall('s:si', NS)]
        sheet = ET.fromstring(archive.read('xl/worksheets/sheet1.xml'))
        rows = []
        for row in sheet.findall('s:sheetData/s:row', NS):
            values = []
            for cell in row.findall('s:c', NS):
                column = re.match(r'[A-Z]+', cell.attrib['r']).group(0)
                index = 0
                for char in column:
                    index = index * 26 + ord(char) - ord('A') + 1
                while len(values) < index:
                    values.append('')
                value = cell.find('s:v', NS)
                text = value.text if value is not None else ''
                if cell.get('t') == 's':
                    text = strings[int(text)]
                elif cell.get('t') == 'inlineStr':
                    text = ''.join(cell.find('s:is', NS).itertext())
                values[index - 1] = text
            rows.append((int(row.attrib['r']), values))
        assert rows and rows[0][1][0] == 'Ідентифікатор'
        result = []
        for excel_row, values in rows[1:]:
            number = Decimal(values[0])
            assert number > 0 and number == number.to_integral_value()
            result.append((excel_row, int(number), tuple(values)))
        return result


def analyze(baseline_path, workbook_paths, probe_path):
    baseline = read_workbook(baseline_path)
    baseline_ids = {rid for _, rid, _ in baseline}
    assert len(baseline_ids) == len(baseline), 'Reference workbook must have unique IDs'
    probe = fenced_json(probe_path)
    variant = next(v for v in probe['variants'] if v['name'] == 'current_prepared_default')
    probe_positions = {int(k): v for k, v in variant['duplicatePositionsExcelRows'].items()}
    results = []
    for path in workbook_paths:
        rows = read_workbook(path)
        ids = [rid for _, rid, _ in rows]
        positions = defaultdict(list)
        content = defaultdict(list)
        for excel_row, rid, values in rows:
            positions[rid].append(excel_row)
            content[rid].append(values)
        duplicates = {rid: indices for rid, indices in positions.items() if len(indices) > 1}
        page_results = []
        for number, start in enumerate(range(0, len(ids), PAGE_SIZE)):
            page = ids[start:start + PAGE_SIZE]
            digest = hashlib.sha256(str(page).encode('utf-8')).hexdigest()
            old_page = next((p for p in variant['pages'] if p['page'] == number), None)
            comparable = old_page is not None and old_page['size'] == len(page) == PAGE_SIZE
            page_results.append(dict(page=number, excelRows=[start + 2, start + 1 + len(page)],
                rows=len(page), ascending=page == sorted(page), firstIds=page[:5],
                lastIds=page[-5:], sequenceSha256=digest,
                comparedWithHistoricalProbe=comparable,
                matchesHistoricalProbe=old_page['sequenceSha256'] == digest if comparable else None))
        missing = sorted(baseline_ids - set(ids))
        extra = sorted(set(ids) - baseline_ids)
        result = dict(file=str(path), fileSha256=hashlib.sha256(path.read_bytes()).hexdigest(),
            rows=len(rows), uniqueIds=len(positions), duplicatedIds=len(duplicates),
            duplicateExtraRows=sum(len(v) - 1 for v in duplicates.values()),
            allDuplicateRowsIdentical=all(len(set(content[rid])) == 1 for rid in duplicates),
            duplicatePositions=duplicates, duplicate6346=duplicates.get(6346, []),
            missingAgainstReferenceCount=len(missing), missingAgainstReference=missing,
            newSinceReferenceCount=len(extra), newSinceReference=extra,
            historicalDuplicatePositionsMatch=duplicates == probe_positions,
            historicalMissingIdsMatch=missing == sorted(variant['missingIds']),
            comparedFullPages=sum(p['comparedWithHistoricalProbe'] for p in page_results),
            matchingFullPages=sum(p['matchesHistoricalProbe'] is True for p in page_results),
            pages=page_results)
        results.append(result)
    return dict(reference=str(baseline_path), referenceRows=len(baseline),
                historicalProbe=str(probe_path), historicalProbeDate=probe['startedAtUtc'], results=results)


if __name__ == '__main__':
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument('--reference', type=Path, required=True)
    parser.add_argument('--workbook', type=Path, action='append', required=True)
    parser.add_argument('--probe', type=Path, required=True)
    parser.add_argument('--output', type=Path, required=True)
    args = parser.parse_args()
    evidence = analyze(args.reference, args.workbook, args.probe)
    args.output.parent.mkdir(parents=True, exist_ok=True)
    args.output.write_text('# Saved resource XLSX causal comparison\n\n```json\n'
                           + json.dumps(evidence, ensure_ascii=False, indent=2) + '\n```\n', encoding='utf-8')
    for result in evidence['results']:
        print(json.dumps({key: result[key] for key in ('file', 'rows', 'uniqueIds', 'duplicatedIds',
            'missingAgainstReferenceCount', 'newSinceReferenceCount', 'allDuplicateRowsIdentical',
            'historicalDuplicatePositionsMatch', 'historicalMissingIdsMatch',
            'comparedFullPages', 'matchingFullPages', 'duplicate6346')}))
