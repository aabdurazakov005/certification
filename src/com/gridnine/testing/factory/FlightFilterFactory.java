package com.gridnine.testing.factory;

import com.gridnine.testing.filters.ArrivalBeforeDepartureFilter;
import com.gridnine.testing.filters.CompositeFlightFilter;
import com.gridnine.testing.filters.DepartureBeforeNowFilter;
import com.gridnine.testing.filters.FlightFilter;
import com.gridnine.testing.filters.LongGroundTimeFilter;
import java.time.LocalDateTime;

public class FlightFilterFactory {

    public static FlightFilter createDepartureBeforeNowFilter() {
        return new DepartureBeforeNowFilter();
    }

    public static FlightFilter createDepartureBeforeNowFilter(LocalDateTime referenceTime) {
        return new DepartureBeforeNowFilter(referenceTime);
    }

    public static FlightFilter createArrivalBeforeDepartureFilter() {
        return new ArrivalBeforeDepartureFilter();
    }

    public static FlightFilter createLongGroundTimeFilter(long maxGroundTimeHours) {
        return new LongGroundTimeFilter(maxGroundTimeHours);
    }

    public static FlightFilter createCompositeFilter(FlightFilter... filters) {
        return new CompositeFlightFilter(filters);
    }
}