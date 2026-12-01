package com.natanasrat.yilmasystems.numbering.port;

import com.natanasrat.yilmasystems.numbering.model.numberassignment.NumberAssignmentResult;
import com.natanasrat.yilmasystems.numbering.model.numberrangeinterval.NumberRangeIntervalCode;
import com.natanasrat.yilmasystems.numbering.model.numberrangeobject.NumberRangeObjectCode;

public interface NumberRangeAllocator {

    NumberAssignmentResult nextNumber(
            NumberRangeObjectCode objectCode,
            String scopeKey,
            Integer fiscalYear,
            NumberRangeIntervalCode intervalCode
    );

    NumberAssignmentResult validateExternalNumber(
            NumberRangeObjectCode objectCode,
            String scopeKey,
            Integer fiscalYear,
            NumberRangeIntervalCode intervalCode,
            long candidateNumber
    );
}
