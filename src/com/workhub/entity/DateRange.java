package com.workhub.entity;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public record DateRange(LocalDate start, LocalDate end) {

    /** Compact constructor: runs before the fields are assigned. */
    public DateRange {
        if (start == null || end == null) {
            throw new IllegalArgumentException("start and end dates are required");
        }
        if (end.isBefore(start)) {
            throw new IllegalArgumentException("endDate must not be before startDate");
        }
    }

    /** Number of days including both the first and the last day. */
    public long days() {
        return ChronoUnit.DAYS.between(start, end) + 1;
    }

    /** True if the two ranges share at least one day. */
    public boolean overlaps(DateRange other) {
        return !end.isBefore(other.start) && !start.isAfter(other.end);
    }
}