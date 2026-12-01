package com.natanasrat.yilmasystems.numbering.model.numberassignment;

import com.natanasrat.yilmasystems.numbering.model.numberrangeinterval.NumberRangeIntervalCode;
import com.natanasrat.yilmasystems.numbering.model.numberrangeobject.NumberRangeObjectCode;

import java.util.Objects;

public record NumberAssignmentResult(
        NumberRangeObjectCode objectCode,
        String scopeKey,
        Integer fiscalYear,
        NumberRangeIntervalCode intervalCode,
        long numericValue,
        String formattedNumber,
        NumberAssignmentMode assignmentMode
) {
    public NumberAssignmentResult {
        Objects.requireNonNull(objectCode, "objectCode must not be null");
        Objects.requireNonNull(intervalCode, "intervalCode must not be null");
        Objects.requireNonNull(assignmentMode, "assignmentMode must not be null");
        if (formattedNumber == null || formattedNumber.isBlank()) {
            throw new IllegalArgumentException("formattedNumber must not be blank");
        }
    }
}
