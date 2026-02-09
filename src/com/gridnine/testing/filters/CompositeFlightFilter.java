package com.gridnine.testing.filters;

import com.gridnine.testing.model.Flight;
import java.util.ArrayList;
import java.util.List;

public class CompositeFlightFilter extends AbstractFlightFilter {
    private final List<FlightFilter> filters;

    public CompositeFlightFilter(FlightFilter... filters) {
        this.filters = new ArrayList<>();
        for (FlightFilter filter : filters) {
            this.filters.add(filter);
        }
    }

    @Override
    public boolean test(Flight flight) {
        for (FlightFilter filter : filters) {
            if (!filter.test(flight)) {
                return false;
            }
        }
        return true;
    }
}