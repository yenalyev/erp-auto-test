# AC → TC → автотест → фактичний результат

Останній фактичний результат кожного кейсу береться з окремих прогонів; нового штучного сукупного прогону не створювали. Повна відповідність усім деталям AC не випливає з PASS одного тесту. Вторинні зв’язки AC наведено у report.md.

| TC | Основний AC | Метод | Результат / доказ | Production TCM | Stage TCM |
|---|---|---|---|---|---|
| TC-TR-API-001 | AC-02 | `calculatedWeightPersistsWithoutInventoryEffects` | [PASS](transport-requests-dev-r5-evidence.md) | [кейс](http://tcm.local/test-cases/2985) | [кейс](http://localhost:18100/test-cases/1919) |
| TC-TR-API-002 | AC-01 | `requiredFieldsAndInvalidCargoAreRejected` | [FAIL](transport-requests-dev-r2-evidence.md) | [кейс](http://tcm.local/test-cases/2986) | [кейс](http://localhost:18100/test-cases/1920) |
| TC-TR-API-003 | AC-03 | `manualWeightSurvivesPiecesChangeAndResetRecalculates` | [PASS](transport-requests-dev-r2-evidence.md) | [кейс](http://tcm.local/test-cases/2987) | [кейс](http://localhost:18100/test-cases/1921) |
| TC-TR-API-004 | AC-17 | `typedPlacesMixedCargoAndDimensionsPersist` | [PASS](transport-requests-dev-r2-evidence.md) | [кейс](http://tcm.local/test-cases/2988) | [кейс](http://localhost:18100/test-cases/1922) |
| TC-TR-API-005 | AC-07 | `addressesAndResourceChangesDoNotRewriteSubmittedSnapshot` | [PASS](transport-requests-dev-r5-evidence.md) | [кейс](http://tcm.local/test-cases/2989) | [кейс](http://localhost:18100/test-cases/1923) |
| TC-TR-API-006 | AC-15 | `rolesLifecycleAndDeclineReasonAreEnforced` | [PASS](transport-requests-dev-r2-evidence.md) | [кейс](http://tcm.local/test-cases/2990) | [кейс](http://localhost:18100/test-cases/1924) |
| TC-TR-API-007 | AC-10 | `staleDecisionsCannotOverwriteEditedRequest` | [PASS](transport-requests-dev-r2-evidence.md) | [кейс](http://tcm.local/test-cases/2991) | [кейс](http://localhost:18100/test-cases/1925) |
| TC-TR-API-008 | AC-10 | `concurrentEditAndDecisionHaveOneWinner` | [PASS](transport-requests-dev-r2-evidence.md) | [кейс](http://tcm.local/test-cases/2992) | [кейс](http://localhost:18100/test-cases/1926) |
| TC-TR-API-009 | AC-14 | `concurrentCreatesHaveUniqueNumbersAndNoStockEffects` | [FAIL](transport-requests-dev-r6-evidence.md) | [кейс](http://tcm.local/test-cases/2993) | [кейс](http://localhost:18100/test-cases/1927) |
| TC-TR-API-010 | AC-16 | `managerFiltersCountersGroupingAndCargoOptions` | [PASS](transport-requests-dev-r2-evidence.md) | [кейс](http://tcm.local/test-cases/2994) | [кейс](http://localhost:18100/test-cases/1928) |
| TC-TR-UI-001 | AC-01 | `missingFieldsAreHighlightedWithoutSubmitting` | [FAIL](transport-requests-dev-r2-evidence.md) | [кейс](http://tcm.local/test-cases/2995) | [кейс](http://localhost:18100/test-cases/1929) |
| TC-TR-UI-002 | AC-03 | `palletWeightManualOverrideResetAndSave` | [PASS](transport-requests-dev-r5-evidence.md) | [кейс](http://tcm.local/test-cases/2996) | [кейс](http://localhost:18100/test-cases/1930) |
| TC-TR-UI-003 | AC-04 | `typedPlacesAndCargoSubmitAndDatesUseDayFirst` | [PASS](transport-requests-dev-r5-evidence.md) | [кейс](http://tcm.local/test-cases/2997) | [кейс](http://localhost:18100/test-cases/1931) |
| TC-TR-UI-004 | AC-06 | `internalAddressLockedAndExternalAddressReused` | [PASS](transport-requests-dev-r5-evidence.md) | [кейс](http://tcm.local/test-cases/2998) | [кейс](http://localhost:18100/test-cases/1932) |
| TC-TR-UI-005 | AC-12 | `managerGroupsDetailsAndTabletLayout` | [FAIL](transport-requests-dev-r5-evidence.md) | [кейс](http://tcm.local/test-cases/2999) | [кейс](http://localhost:18100/test-cases/1933) |
| TC-TR-UI-006 | AC-10 | `staleManagerDecisionOffersUpdatedRequest` | [PASS](transport-requests-dev-r5-evidence.md) | [кейс](http://tcm.local/test-cases/3000) | [кейс](http://localhost:18100/test-cases/1934) |
| TC-TR-UI-007 | AC-09 | `declineReasonVisibleAndCancellationRequiresConfirmation` | [PASS](transport-requests-dev-r6-evidence.md) | [кейс](http://tcm.local/test-cases/3001) | [кейс](http://localhost:18100/test-cases/1935) |
| TC-TR-UI-008 | AC-17 | `dimensionsDialogPersistsPalletAndLongCargo` | [PASS](transport-requests-dev-r5-evidence.md) | [кейс](http://tcm.local/test-cases/3003) | [кейс](http://localhost:18100/test-cases/1937) |
| TC-TR-UI-009 | AC-18 | `multipleExternalAddressesCanBeManagedInDialog` | [PASS](transport-requests-dev-r5-evidence.md) | [кейс](http://tcm.local/test-cases/3004) | [кейс](http://localhost:18100/test-cases/1938) |
| TC-TR-UI-010 | AC-16 | `managerFiltersAndStatusCountersFollowUiActions` | [PASS](transport-requests-dev-r5-evidence.md) | [кейс](http://tcm.local/test-cases/3005) | [кейс](http://localhost:18100/test-cases/1939) |
| TC-TR-UI-011 | AC-16 | `managerCanFilterLocationBeyondFirstHundred` | [FAIL](transport-requests-dev-r5-evidence.md) | [кейс](http://tcm.local/test-cases/3008) | [кейс](http://localhost:18100/test-cases/1942) |
