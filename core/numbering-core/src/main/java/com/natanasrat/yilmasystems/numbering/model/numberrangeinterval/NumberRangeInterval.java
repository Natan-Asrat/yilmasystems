package com.natanasrat.yilmasystems.numbering.model.numberrangeinterval;

import com.natanasrat.yilmasystems.numbering.model.numberassignment.NumberAssignmentMode;
import com.natanasrat.yilmasystems.numbering.model.numberassignment.NumberAssignmentResult;
import com.natanasrat.yilmasystems.numbering.model.numberrangeobject.NumberRangeObjectCode;

import java.util.Objects;

public final class NumberRangeInterval {

    private final NumberRangeObjectCode objectCode;
    private final String scopeKey;
    private final Integer fiscalYear;
    private final NumberRangeIntervalCode intervalCode;
    private final long fromNumber;
    private final long toNumber;
    private final NumberAssignmentMode assignmentMode;
    private final int numberLength;
    private long currentNumber;

    public NumberRangeInterval(
            NumberRangeObjectCode objectCode,
            String scopeKey,
            Integer fiscalYear,
            NumberRangeIntervalCode intervalCode,
            long fromNumber,
            long toNumber,
            NumberAssignmentMode assignmentMode,
            int numberLength
    ) {
        this(objectCode, scopeKey, fiscalYear, intervalCode, fromNumber, toNumber, assignmentMode, numberLength, fromNumber - 1);
    }

    public NumberRangeInterval(
            NumberRangeObjectCode objectCode,
            String scopeKey,
            Integer fiscalYear,
            NumberRangeIntervalCode intervalCode,
            long fromNumber,
            long toNumber,
            NumberAssignmentMode assignmentMode,
            int numberLength,
            long initialCurrentNumber
    ) {
        this.objectCode = Objects.requireNonNull(objectCode, "objectCode must not be null");
        this.scopeKey = scopeKey == null || scopeKey.isBlank() ? null : scopeKey.trim();
        this.fiscalYear = fiscalYear;
        this.intervalCode = Objects.requireNonNull(intervalCode, "intervalCode must not be null");
        this.assignmentMode = Objects.requireNonNull(assignmentMode, "assignmentMode must not be null");
        if (numberLength < 1 || numberLength > 18) {
            throw new IllegalArgumentException("numberLength must be between 1 and 18");
        }
        if (fromNumber <= 0) {
            throw new IllegalArgumentException("fromNumber must be positive");
        }
        if (toNumber < fromNumber) {
            throw new IllegalArgumentException("toNumber must be >= fromNumber");
        }
        long maxAllowed = maxValueForLength(numberLength);
        if (toNumber > maxAllowed) {
            throw new IllegalArgumentException("toNumber exceeds maximum value for numberLength " + numberLength);
        }
        if (initialCurrentNumber < fromNumber - 1 || initialCurrentNumber > toNumber) {
            throw new IllegalArgumentException("initialCurrentNumber must be between fromNumber - 1 and toNumber");
        }
        this.fromNumber = fromNumber;
        this.toNumber = toNumber;
        this.numberLength = numberLength;
        this.currentNumber = initialCurrentNumber;
    }

    public synchronized NumberAssignmentResult allocateNext() {
        if (assignmentMode != NumberAssignmentMode.INTERNAL) {
            throw new IllegalStateException("Cannot internally allocate from EXTERNAL interval " + intervalCode.value());
        }
        if (currentNumber >= toNumber) {
            throw new IllegalStateException("Number range interval " + intervalCode.value() + " is exhausted");
        }
        currentNumber++;
        return new NumberAssignmentResult(
                objectCode,
                scopeKey,
                fiscalYear,
                intervalCode,
                currentNumber,
                formatNumber(currentNumber),
                NumberAssignmentMode.INTERNAL
        );
    }

    public NumberAssignmentResult validateExternal(long candidateNumber) {
        if (assignmentMode != NumberAssignmentMode.EXTERNAL) {
            throw new IllegalStateException("Interval " + intervalCode.value() + " is not configured for EXTERNAL assignment");
        }
        if (candidateNumber < fromNumber || candidateNumber > toNumber) {
            throw new IllegalArgumentException(
                    "External number " + candidateNumber + " is outside interval [" + fromNumber + ", " + toNumber + "]"
            );
        }
        return new NumberAssignmentResult(
                objectCode,
                scopeKey,
                fiscalYear,
                intervalCode,
                candidateNumber,
                formatNumber(candidateNumber),
                NumberAssignmentMode.EXTERNAL
        );
    }

    public boolean overlaps(NumberRangeInterval other) {
        Objects.requireNonNull(other, "other must not be null");
        return this.fromNumber <= other.toNumber && other.fromNumber <= this.toNumber;
    }

    public NumberRangeObjectCode objectCode() { return objectCode; }
    public String scopeKey() { return scopeKey; }
    public Integer fiscalYear() { return fiscalYear; }
    public NumberRangeIntervalCode intervalCode() { return intervalCode; }
    public long fromNumber() { return fromNumber; }
    public long toNumber() { return toNumber; }
    public NumberAssignmentMode assignmentMode() { return assignmentMode; }
    public int numberLength() { return numberLength; }
    public synchronized long currentNumber() { return currentNumber; }

    private String formatNumber(long value) {
        return String.format("%0" + numberLength + "d", value);
    }

    private static long maxValueForLength(int length) {
        long result = 1L;
        for (int i = 0; i < length; i++) {
            result *= 10L;
        }
        return result - 1L;
    }
}
