package com.natanasrat.yilmasystems.numbering.port;

import com.natanasrat.yilmasystems.numbering.model.numberrangeinterval.NumberRangeInterval;
import com.natanasrat.yilmasystems.numbering.model.numberrangeinterval.NumberRangeIntervalCode;
import com.natanasrat.yilmasystems.numbering.model.numberrangeobject.NumberRangeObject;
import com.natanasrat.yilmasystems.numbering.model.numberrangeobject.NumberRangeObjectCode;
import java.util.List;
import java.util.Optional;

public interface NumberRangeAdmin {

    void registerObject(NumberRangeObject object);

    Optional<NumberRangeObject> findObject(NumberRangeObjectCode objectCode);

    void registerInterval(NumberRangeInterval interval);

    Optional<NumberRangeInterval> findInterval(
            NumberRangeObjectCode objectCode,
            String scopeKey,
            Integer fiscalYear,
            NumberRangeIntervalCode intervalCode
    );

    List<NumberRangeInterval> listIntervals(
            NumberRangeObjectCode objectCode,
            String scopeKey,
            Integer fiscalYear
    );
}
