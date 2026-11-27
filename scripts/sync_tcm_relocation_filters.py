#!/usr/bin/env python3
"""Idempotent local TCM sync; production writes use tcm-ai-prod MCP with payload()."""
from pathlib import Path
import re

import sync_tcm_relocation_batch_accounting as core

ROOT = Path(__file__).resolve().parent.parent
core.FEATURE_ID = "REQ-REL-FILTERS"
core.FEATURE_PARENT_ID = "REQ-WMS-006"
core.FEATURE_TITLE = "Спільні фільтри Видано/Отримано та відфільтрований Excel"
core.FEATURE_DESCRIPTION = "Чотири вкладки, піддерева локацій, точні позиції вантажу й актуальні довідники."
core.FEATURE_MODULE = "WMS"
core.FEATURE_PRIORITY = "HIGH"
core.DOCUMENTATION_PATH = ROOT / "docs/REQ-REL-FILTERS.md"

core.ACCEPTANCE_CRITERIA = re.findall(
    r"^- \*\*(AC-\d+)\.\*\* (.+)$", core.DOCUMENTATION_PATH.read_text(encoding="utf-8"), re.M
)

METHODS = {
    "API": [
        "categoryTrimsMixedCargo", "productsUseOrAndIntersectCategory", "locationParentsAndBothDirectionsAreAnd",
        "shippingDateBoundsAreInclusive", "equipmentTypeAndModelTrimMixedEquipment",
        "excelUsesFullFilteredItemSetAndEmptyResult", "senderSubtreeFollowsReparentedLocation",
        "recipientSubtreeFollowsReparentedLocation", "resourceRenameKeepsIdentityAndRefreshesListAndExcel",
        "resourceCategoryChangeMovesOnlyMatchingItemAcrossAllTabs",
    ],
    "UI": [
        "sharedFiltersAndCategoryTrimTableAndDownload", "productAndCategoryIntersectionAndEmptyExport",
        "toggleSwitchesFieldsAndExcludesInactiveFilterParameters", "shippingDateChangesResultAndExport",
        "refreshedLocationTreeFollowsReparentingBothSides", "refreshedProductSearchUsesRenamedResource",
        "reopeningJournalUsesCurrentResourceCategory",
    ],
}

def cases():
    source = (ROOT / "docs/RELOCATION_FILTERS_TEST_CASES.md").read_text(encoding="utf-8")
    result = []
    for match in re.finditer(
        r"^### (TC-REL-FLT-(API|UI)-(\d+)) — (.+?) \((AC-[^)]+)\)\n(.*?)(?=\n### |\n## |\Z)",
        source, re.M | re.S,
    ):
        test_id, layer, number, title, acs, body = match.groups()
        method = METHODS[layer][int(number) - 1]
        class_name = f"RelocationFilters{'Api' if layer == 'API' else 'Ui'}Test"
        package = "functional.relocation" if layer == "API" else "ui"
        expected = re.search(r"Очікується: (.+)", body).group(1)
        actions = re.findall(r"^\d+\. (.+)$", body, re.M)
        assert actions and expected, test_id
        java = ROOT / f"src/test/java/com/erp/tests/{package.replace('.', '/')}/{class_name}.java"
        java_source = java.read_text(encoding="utf-8")
        assert test_id in java_source and f"void {method}(" in java_source, test_id
        result.append({
            "testId": test_id, "featureId": core.FEATURE_ID, "acKey": acs.split(",")[0],
            "title": title, "status": "ACTIVE", "priority": "HIGH", "severity": "MAJOR",
            "testType": "FUNCTIONAL" if layer == "API" else "UI",
            "description": f"Автотест: com.erp.tests.{package}.{class_name}#{method}. "
                           f"Критерії: {acs}. Suites: relocation-filters, relocations, regression. "
                           "Вимоги: docs/REQ-REL-FILTERS.md; повні кейси: docs/RELOCATION_FILTERS_TEST_CASES.md.",
            "preconditions": "ERP dev; ADMIN; Chromium; ізольовані дані RelocationFiltersFixture.",
            "testData": "Власні parent/child локації; ресурси A1=2, A2=3 у A, B1=5 у B; "
                        "CREATED/CANCELLED/FINISHED/RETURNED/LOST, sibling і стара дата; дві моделі обладнання.",
            "expectedResult": expected, "tags": "relocation,filters,excel,automated,catalog-mutation",
            "apiAutomationIds": [test_id] if layer == "API" else [],
            "uiAutomationIds": [test_id] if layer == "UI" else [],
            "steps": [dict(stepOrder=i, actionText=action, expectedText=expected)
                      for i, action in enumerate(actions, 1)],
        })
    assert len(result) == 17, len(result)
    return result

core.CASES = cases()

def payload():
    return {
        "feature": dict(featureId=core.FEATURE_ID, parentFeatureId=core.FEATURE_PARENT_ID,
                        title=core.FEATURE_TITLE, description=core.FEATURE_DESCRIPTION,
                        documentation=core.DOCUMENTATION_PATH.read_text(encoding="utf-8"),
                        module=core.FEATURE_MODULE, priority=core.FEATURE_PRIORITY),
        "criteria": [dict(acKey=key, text=text, featureId=core.FEATURE_ID) for key, text in core.ACCEPTANCE_CRITERIA],
        "cases": core.CASES,
    }

if __name__ == "__main__":
    raise SystemExit(core.main())
