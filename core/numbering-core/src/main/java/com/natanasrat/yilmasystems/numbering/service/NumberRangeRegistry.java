package com.natanasrat.yilmasystems.numbering.service;

import com.natanasrat.yilmasystems.numbering.model.numberassignment.NumberAssignmentResult;
import com.natanasrat.yilmasystems.numbering.model.numberrangeinterval.NumberRangeInterval;
import com.natanasrat.yilmasystems.numbering.model.numberrangeinterval.NumberRangeIntervalCode;
import com.natanasrat.yilmasystems.numbering.model.numberrangeobject.NumberRangeObject;
import com.natanasrat.yilmasystems.numbering.model.numberrangeobject.NumberRangeObjectCode;
import com.natanasrat.yilmasystems.numbering.port.NumberRangeAdmin;
import com.natanasrat.yilmasystems.numbering.port.NumberRangeAllocator;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

public final class NumberRangeRegistry implements NumberRangeAllocator, NumberRangeAdmin {

    private record PartitionKey(
            NumberRangeObjectCode objectCode,
            String scopeKey,
            Integer fiscalYear
    ) {}

    private final Map<NumberRangeObjectCode, NumberRangeObject> objects = new ConcurrentHashMap<>();
    private final Map<PartitionKey, Map<NumberRangeIntervalCode, NumberRangeInterval>> partitions = new ConcurrentHashMap<>();

    @Override
    public void registerObject(NumberRangeObject object) {
        Objects.requireNonNull(object, "object must not be null");
        objects.put(object.code(), object);
    }

    @Override
    public Optional<NumberRangeObject> findObject(NumberRangeObjectCode objectCode) {
        Objects.requireNonNull(objectCode, "objectCode must not be null");
        return Optional.ofNullable(objects.get(objectCode));
    }

    @Override
    public synchronized void registerInterval(NumberRangeInterval interval) {
        Objects.requireNonNull(interval, "interval must not be null");
        NumberRangeObject object = objects.get(interval.objectCode());
        if (object == null) {
            throw new IllegalStateException("NumberRangeObject not registered: " + interval.objectCode().value());
        }
        validatePartitionConstraints(object, interval.scopeKey(), interval.fiscalYear());
        if (interval.numberLength() != object.numberLength()) {
            throw new IllegalArgumentException(
                    "Interval numberLength " + interval.numberLength()
                            + " does not match object numberLength " + object.numberLength()
            );
        }

        PartitionKey partitionKey = new PartitionKey(
                interval.objectCode(),
                normalizeScope(interval.scopeKey()),
                interval.fiscalYear()
        );
        Map<NumberRangeIntervalCode, NumberRangeInterval> existingMap =
                partitions.computeIfAbsent(partitionKey, ignored -> new ConcurrentHashMap<>());

        if (existingMap.containsKey(interval.intervalCode())) {
            throw new IllegalArgumentException(
                    "Duplicate interval code " + interval.intervalCode().value() + " in partition " + partitionKey
            );
        }
        for (NumberRangeInterval existing : existingMap.values()) {
            if (existing.overlaps(interval)) {
                throw new IllegalArgumentException(
                        "Interval " + interval.intervalCode().value()
                                + " [" + interval.fromNumber() + ", " + interval.toNumber() + "]"
                                + " overlaps existing interval " + existing.intervalCode().value()
                                + " [" + existing.fromNumber() + ", " + existing.toNumber() + "]"
                );
            }
        }
        existingMap.put(interval.intervalCode(), interval);
    }

    @Override
    public Optional<NumberRangeInterval> findInterval(
            NumberRangeObjectCode objectCode,
            String scopeKey,
            Integer fiscalYear,
            NumberRangeIntervalCode intervalCode
    ) {
        Objects.requireNonNull(objectCode, "objectCode must not be null");
        Objects.requireNonNull(intervalCode, "intervalCode must not be null");
        PartitionKey partitionKey = new PartitionKey(objectCode, normalizeScope(scopeKey), fiscalYear);
        Map<NumberRangeIntervalCode, NumberRangeInterval> map = partitions.get(partitionKey);
        return map == null ? Optional.empty() : Optional.ofNullable(map.get(intervalCode));
    }

    @Override
    public List<NumberRangeInterval> listIntervals(
            NumberRangeObjectCode objectCode,
            String scopeKey,
            Integer fiscalYear
    ) {
        Objects.requireNonNull(objectCode, "objectCode must not be null");
        PartitionKey partitionKey = new PartitionKey(objectCode, normalizeScope(scopeKey), fiscalYear);
        Map<NumberRangeIntervalCode, NumberRangeInterval> map = partitions.get(partitionKey);
        return map == null ? List.of() : List.copyOf(new ArrayList<>(map.values()));
    }

    @Override
    public NumberAssignmentResult nextNumber(
            NumberRangeObjectCode objectCode,
            String scopeKey,
            Integer fiscalYear,
            NumberRangeIntervalCode intervalCode
    ) {
        NumberRangeInterval interval = resolveInterval(objectCode, scopeKey, fiscalYear, intervalCode);
        return interval.allocateNext();
    }

    @Override
    public NumberAssignmentResult validateExternalNumber(
            NumberRangeObjectCode objectCode,
            String scopeKey,
            Integer fiscalYear,
            NumberRangeIntervalCode intervalCode,
            long candidateNumber
    ) {
        NumberRangeInterval interval = resolveInterval(objectCode, scopeKey, fiscalYear, intervalCode);
        return interval.validateExternal(candidateNumber);
    }

    private NumberRangeInterval resolveInterval(
            NumberRangeObjectCode objectCode,
            String scopeKey,
            Integer fiscalYear,
            NumberRangeIntervalCode intervalCode
    ) {
        NumberRangeObject object = objects.get(Objects.requireNonNull(objectCode, "objectCode must not be null"));
        if (object == null) {
            throw new IllegalStateException("NumberRangeObject not registered: " + objectCode.value());
        }
        validatePartitionConstraints(object, scopeKey, fiscalYear);
        return findInterval(objectCode, scopeKey, fiscalYear, intervalCode)
                .orElseThrow(() -> new IllegalStateException(
                        "No interval found for object=" + objectCode.value()
                                + ", scope=" + scopeKey
                                + ", fiscalYear=" + fiscalYear
                                + ", interval=" + intervalCode.value()
                ));
    }

    private static void validatePartitionConstraints(NumberRangeObject object, String scopeKey, Integer fiscalYear) {
        String normalizedScope = normalizeScope(scopeKey);
        if (object.scopeRequired() && normalizedScope == null) {
            throw new IllegalArgumentException("scopeKey is required for object " + object.code().value());
        }
        if (!object.scopeRequired() && normalizedScope != null) {
            throw new IllegalArgumentException("scopeKey must be null for global object " + object.code().value());
        }
        if (object.fiscalYearDependent() && fiscalYear == null) {
            throw new IllegalArgumentException("fiscalYear is required for object " + object.code().value());
        }
        if (!object.fiscalYearDependent() && fiscalYear != null) {
            throw new IllegalArgumentException("fiscalYear must be null for year-independent object " + object.code().value());
        }
    }

    private static String normalizeScope(String scopeKey) {
        return scopeKey == null || scopeKey.isBlank() ? null : scopeKey.trim();
    }
}
