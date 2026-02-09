package com.gridnine.testing.filters;

import com.gridnine.testing.model.Flight;
import com.gridnine.testing.model.Segment;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;


public class LongGroundTimeFilter extends AbstractFlightFilter {
    private final long maxGroundTimeHours;

    public LongGroundTimeFilter(long maxGroundTimeHours) {
        this.maxGroundTimeHours = maxGroundTimeHours;
    }

    @Override
    public boolean test(Flight flight) {
        List<Segment> segments = flight.getSegments();
        if (segments.size() <= 1) {
            return true; // Single segment - no ground time
        }

        long totalGroundTimeMinutes = 0;
        for (int i = 0; i < segments.size() - 1; i++) {
            LocalDateTime arrival = segments.get(i).getArrivalDate();
            LocalDateTime nextDeparture = segments.get(i + 1).getDepartureDate();

            if (nextDeparture.isAfter(arrival)) {
                Duration groundTime = Duration.between(arrival, nextDeparture);
                totalGroundTimeMinutes += groundTime.toMinutes();
            }

            if (totalGroundTimeMinutes > maxGroundTimeHours * 60) {
                return false;
            }
        }
        return true;
    }
}