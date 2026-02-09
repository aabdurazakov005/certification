package com.gridnine.testing.filters;

import com.gridnine.testing.model.Flight;
import java.util.ArrayList;
import java.util.List;


public abstract class AbstractFlightFilter implements FlightFilter {
    @Override
    public List<Flight> filter(List<Flight> flights) {
        List<Flight> result = new ArrayList<>();
        for (Flight flight : flights) {
            if (test(flight)) {
                result.add(flight);
            }
        }
        return result;
    }
}