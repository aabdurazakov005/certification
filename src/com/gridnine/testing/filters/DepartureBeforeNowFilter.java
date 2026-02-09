package com.gridnine.testing.filters;

import com.gridnine.testing.model.Flight;
import com.gridnine.testing.model.Segment;
import java.time.LocalDateTime;


public class DepartureBeforeNowFilter extends AbstractFlightFilter {
    private final LocalDateTime now;

    public DepartureBeforeNowFilter() {
        this.now = LocalDateTime.now();
    }

    public DepartureBeforeNowFilter(LocalDateTime now) {
        this.now = now;
    }

    @Override
    public boolean test(Flight flight) {
        if (flight.getSegments().isEmpty()) {
            return false;
        }
        return !flight.getSegments().get(0).getDepartureDate().isBefore(now);
    }
}