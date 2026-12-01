package com.natanasrat.yilmasystems.calendar.port.workingday;

import com.natanasrat.yilmasystems.calendar.model.factory.FactoryCalendarCode;
import java.time.LocalDate;

public interface WorkingDayPort {

    boolean isWorkingDay(FactoryCalendarCode factoryCalendarCode, LocalDate date);

    LocalDate addWorkingDays(FactoryCalendarCode factoryCalendarCode, LocalDate startDate, int workingDaysToAdd);
}
