"""Preserve actual new-model execution and catalogue/cleanup evidence for TCM import."""
import argparse
import collect_supplier_invoice_flow as collector

if __name__ == '__main__':
    p = argparse.ArgumentParser(description=__doc__)
    p.add_argument('prefix')
    p.add_argument('run_id')
    a = p.parse_args()
    collector.AUDIT = collector.ROOT / 'docs/audits/2026-12-15/invoice-new-equipment-20261215-r1'
    collector.collect(a.prefix, a.run_id, 'supplier-invoices', 'TC-SIF-',
                      ('Equipment model catalogue', 'Create model UI', 'Identify model UI', 'Edited invoice UI', 'Unauthorized new model'),
                      include_fixture_evidence=True)
