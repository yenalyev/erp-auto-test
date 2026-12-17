package com.erp.data.factories.storage;

import com.erp.data.FakerProvider;
import com.erp.enums.MilUnitType;
import com.erp.enums.LocationFeature;
import com.erp.enums.StorageAccessMode;
import com.erp.enums.StorageKind;
import com.erp.enums.StorageRelation;
import com.erp.enums.UnitType;
import com.erp.models.request.StorageRequest;
import com.erp.models.response.StorageResponse;
import com.erp.utils.data.DataUtils;
import lombok.NonNull;

import java.util.Set;
import java.util.function.Consumer;

public class StorageDataFactory {

    public static final int TEXT_FIELD_MAX_LENGTH = 255;

    /**
     * Infix inserted by {@link #uniqueName(String)} so suite sweep can tell autotest
     * storages/regions from production names ({@code {prefix}-loc_{millis}_T{thread}}).
     */
    public static final String UNIQUE_NAME_INFIX = "-loc";

    public static String exactLengthString(int length) {
        return "x".repeat(Math.max(0, length));
    }

    public static String uniqueNameAtMaxLength() {
        return DataUtils.generateWithUniqueSuffix(TEXT_FIELD_MAX_LENGTH);
    }

    public static String uniqueTextAtMaxLength() {
        return DataUtils.generateWithUniqueSuffix(TEXT_FIELD_MAX_LENGTH);
    }

    /** Короткий alias для функціональних тестів (не length-boundary). */
    public static String shortAlias() {
        String alias = "a" + System.currentTimeMillis();
        int maxShort = 20;
        return alias.length() <= maxShort ? alias : alias.substring(alias.length() - maxShort);
    }

    public static String aliasAtMaxLength() {
        return exactLengthString(TEXT_FIELD_MAX_LENGTH);
    }

    public static String uniqueName(String prefix) {
        return DataUtils.makeUnique(prefix + UNIQUE_NAME_INFIX);
    }

    /**
     * Names produced by {@link #uniqueName(String)} or {@link DataUtils#getUniqueSuffix()}.
     * Used by suite orphan sweep — must not match real org locations.
     */
    public static boolean isAutotestUniqueName(String name) {
        if (name == null || name.isBlank()) {
            return false;
        }
        return name.contains(UNIQUE_NAME_INFIX + "_")
                || DataUtils.UNIQUE_SUFFIX_PATTERN.matcher(name).find();
    }

    public static StorageRequest.StorageRequestBuilder randomStorage() {
        return StorageRequest.builder()
                .name(FakerProvider.ukrainian().company().name());
    }

    public static StorageRequest.StorageRequestBuilder childStorage(@NonNull Long parentId) {
        return StorageRequest.builder()
                .name(FakerProvider.ukrainian().company().name())
                .kind(StorageKind.LOCATION)
                .features(Set.of(LocationFeature.RELOCATIONS, LocationFeature.EQUIPMENT))
                .parentId(parentId)
                .relation(StorageRelation.INTERNAL)
                .accessMode(StorageAccessMode.FULL_ACCESS);
    }

    public static StorageRequest.StorageRequestBuilder childStorage(@NonNull Long parentId, String namePrefix) {
        return childStorage(parentId).name(uniqueName(namePrefix));
    }

    /** Підрозділ (UNIT) для ієрархії екіпажів. */
    public static StorageRequest.StorageRequestBuilder unitStorage(@NonNull Long parentId, String namePrefix) {
        return childStorage(parentId, namePrefix, UnitType.UNIT, StorageRelation.INTERNAL);
    }

    /** Екіпаж (CREW) — отримувач видачі. */
    public static StorageRequest.StorageRequestBuilder crewStorage(@NonNull Long parentId, String namePrefix) {
        return childStorage(parentId, namePrefix, UnitType.CREW, StorageRelation.INTERNAL);
    }

    /** Точка вильоту (FLY_POINT). */
    public static StorageRequest.StorageRequestBuilder flyPointStorage(@NonNull Long parentId, String namePrefix) {
        return childStorage(parentId, namePrefix, UnitType.FLY_POINT, StorageRelation.INTERNAL);
    }

    /** Підрозділ з обмеженою видимістю (accessMode=REGIONS). */
    public static StorageRequest.StorageRequestBuilder restrictedStorage(@NonNull Long parentId, String namePrefix) {
        return childStorage(parentId, namePrefix).accessMode(StorageAccessMode.REGIONS);
    }

    /** UNIT-підрозділ з обмеженою видимістю (accessMode=REGIONS). */
    public static StorageRequest.StorageRequestBuilder restrictedUnitStorage(@NonNull Long parentId, String namePrefix) {
        return unitStorage(parentId, namePrefix).accessMode(StorageAccessMode.REGIONS);
    }

    public static StorageRequest withAccessMode(
            @NonNull StorageResponse existing,
            @NonNull StorageAccessMode accessMode) {
        return fromExisting(existing).accessMode(accessMode).build();
    }

    /** UI default for new locations — EXTERNAL relation, type=STORAGE. */
    public static StorageRequest.StorageRequestBuilder externalStorage(@NonNull Long parentId) {
        return childStorage(parentId).relation(StorageRelation.EXTERNAL);
    }

    public static StorageRequest.StorageRequestBuilder externalStorage(@NonNull Long parentId, String namePrefix) {
        return externalStorage(parentId).name(uniqueName(namePrefix));
    }

    /**
     * Дочірня локація з явними {@code type} та {@code relation} — для тестів незалежності типу від relation.
     */
    public static StorageRequest.StorageRequestBuilder childStorage(
            @NonNull Long parentId,
            String namePrefix,
            @NonNull UnitType type,
            @NonNull StorageRelation relation) {
        return StorageRequest.builder()
                .name(uniqueName(namePrefix))
                .kind(kindFor(type))
                .features(featuresFor(type))
                .parentId(parentId)
                .relation(relation)
                .accessMode(StorageAccessMode.FULL_ACCESS);
    }

    /**
     * Rebuilds a PUT request from an existing storage, preserving fields required by the backend validator.
     */
    public static StorageRequest.StorageRequestBuilder fromExisting(@NonNull StorageResponse existing) {
        StorageRequest.StorageRequestBuilder builder = StorageRequest.builder()
                .name(existing.getName())
                .alias(existing.getAlias())
                .provider(existing.getProvider())
                .identifierNumber(existing.getIdentifierNumber())
                .nameForInvoices(existing.getNameForInvoices());

        if (existing.getParent() != null) {
            builder.parentId(existing.getParent().getId());
        }
        builder.kind(existing.getKind() != null ? existing.getKind() : StorageKind.LOCATION);
        builder.features(existing.getFeatures() != null ? existing.getFeatures() : Set.of());
        if (existing.getRelation() != null) {
            builder.relation(StorageRelation.valueOf(existing.getRelation()));
        } else {
            builder.relation(StorageRelation.INTERNAL);
        }
        if (existing.getAccessMode() != null) {
            builder.accessMode(StorageAccessMode.valueOf(existing.getAccessMode()));
        } else {
            builder.accessMode(StorageAccessMode.FULL_ACCESS);
        }
        builder.orderHub(Boolean.TRUE.equals(existing.getOrderHub()));
        builder.productionGroup(Boolean.TRUE.equals(existing.getProductionGroup()));
        if (existing.getMilUnitType() != null && !existing.getMilUnitType().isBlank()) {
            builder.milUnitType(MilUnitType.valueOf(existing.getMilUnitType()));
        }
        builder.milUnitNumber(existing.getMilUnitNumber());
        return builder;
    }

    public static StorageRequest updateFromExisting(
            @NonNull StorageResponse existing,
            Consumer<StorageRequest.StorageRequestBuilder> customizer) {
        StorageRequest.StorageRequestBuilder builder = fromExisting(existing);
        if (customizer != null) {
            customizer.accept(builder);
        }
        return builder.build();
    }

    public static StorageRequest updateNameFromExisting(
            @NonNull StorageResponse existingStorage,
            String newName) {
        return fromExisting(existingStorage).name(newName).build();
    }

    /**
     * Повне PUT-тіло як у UI: нові значення для всіх полів, крім {@code relation}.
     */
    public static StorageRequest buildUpdateAllExceptRelation(
            @NonNull StorageResponse existing,
            @NonNull Long newParentId) {
        StorageRelation unchangedRelation = existing.getRelation() != null
                ? StorageRelation.valueOf(existing.getRelation())
                : StorageRelation.INTERNAL;
        return StorageRequest.builder()
                .name(uniqueName("upd-"))
                .alias(shortAlias())
                .parentId(newParentId)
                .kind(existing.getKind() != null ? existing.getKind() : StorageKind.LOCATION)
                .features(existing.getFeatures() != null ? existing.getFeatures() : Set.of())
                .relation(unchangedRelation)
                .identifierNumber("111")
                .accessMode(StorageAccessMode.REGIONS)
                .nameForInvoices("Inv-" + shortAlias())
                .build();
    }

    private static StorageKind kindFor(UnitType legacyType) {
        return switch (legacyType) {
            case CREW -> StorageKind.CREW;
            case FLY_POINT -> StorageKind.FLY_POINT;
            default -> StorageKind.LOCATION;
        };
    }

    private static Set<LocationFeature> featuresFor(UnitType legacyType) {
        return switch (legacyType) {
            case UNIT -> Set.of(LocationFeature.RELOCATIONS, LocationFeature.ORDERS);
            case PRODUCTION -> Set.of(LocationFeature.RELOCATIONS, LocationFeature.PRODUCE,
                    LocationFeature.EQUIPMENT);
            case STORAGE -> Set.of(LocationFeature.RELOCATIONS, LocationFeature.EQUIPMENT);
            case CREW, FLY_POINT -> Set.of();
            case SUPPLIER -> Set.of();
        };
    }
}
