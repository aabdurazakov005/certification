package com.gridnine.testing.utils;

import com.gridnine.testing.model.Flight;
import com.gridnine.testing.model.Segment;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;


public class FlightUtils {

    public static long calculateTotalGroundTimeMinutes(Flight flight) {
        List<Segment> segments = flight.getSegments();
        if (segments.size() <= 1) {
            return 0;
        }

        long totalGroundTime = 0;
        for (int i = 0; i < segments.size() - 1; i++) {
            LocalDateTime arrival = segments.get(i).getArrivalDate();
            LocalDateTime nextDeparture = segments.get(i + 1).getDepartureDate();

            if (nextDeparture.isAfter(arrival)) {
                Duration groundTime = Duration.between(arrival, nextDeparture);
                totalGroundTime += groundTime.toMinutes();
            }
        }
        return totalGroundTime;
    }


    public static boolean hasArrivalBeforeDeparture(Flight flight) {
        for (Segment segment : flight.getSegments()) {
            if (segment.getArrivalDate().isBefore(segment.getDepartureDate())) {
                return true;
            }
        }
        return false;
    }


    public static boolean departsBefore(Flight flight, LocalDateTime time) {
        if (flight.getSegments().isEmpty()) {
            return false;
        }
        return flight.getSegments().get(0).getDepartureDate().isBefore(time);
    }
}