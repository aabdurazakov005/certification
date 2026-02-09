package com.gridnine.testing.output;

import com.gridnine.testing.model.Flight;
import com.gridnine.testing.model.Segment;
import com.gridnine.testing.utils.FlightUtils;
import java.time.LocalDateTime;
import java.util.List;


public class FlightPrinter {
    public static void printFlights(String title, List<Flight> flights) {
        System.out.println("\n" + "=".repeat(50));
        System.out.println(title);
        System.out.println("=".repeat(50));

        if (flights.isEmpty()) {
            System.out.println("Нет перелётов для отображения.");
            return;
        }

        for (int i = 0; i < flights.size(); i++) {
            System.out.printf("Перелёт #%d:%n", i + 1);
            Flight flight = flights.get(i);

            List<Segment> segments = flight.getSegments();
            for (int j = 0; j < segments.size(); j++) {
                Segment segment = segments.get(j);
                System.out.printf("  Сегмент %d: %s -> %s%n",
                        j + 1,
                        segment.getDepartureDate(),
                        segment.getArrivalDate());
            }

            if (segments.size() > 1) {
                long groundTime = FlightUtils.calculateTotalGroundTimeMinutes(flight);
                System.out.printf("  Общее наземное время: %d часов %d минут%n",
                        groundTime / 60, groundTime % 60);
            }

            System.out.println();
        }
        System.out.printf("Всего перелётов: %d%n", flights.size());
        System.out.println("=".repeat(50));
    }

    public static void printFlightDetails(Flight flight, int index) {
        System.out.printf("Детали перелёта #%d:%n", index);
        System.out.println("Сегменты:");

        List<Segment> segments = flight.getSegments();
        for (int i = 0; i < segments.size(); i++) {
            Segment segment = segments.get(i);
            System.out.printf("  [%d] Вылет: %s, Прилёт: %s%n",
                    i + 1, segment.getDepartureDate(), segment.getArrivalDate());
        }

        System.out.println("Проверки:");
        System.out.printf("  - Есть прилёт раньше вылета: %s%n",
                FlightUtils.hasArrivalBeforeDeparture(flight) ? "ДА" : "нет");
        System.out.printf("  - Вылет в прошлом: %s%n",
                FlightUtils.departsBefore(flight, LocalDateTime.now()) ? "ДА" : "нет");

        if (segments.size() > 1) {
            long groundTime = FlightUtils.calculateTotalGroundTimeMinutes(flight);
            System.out.printf("  - Общее наземное время: %d ч %d мин%n",
                    groundTime / 60, groundTime % 60);
        }
        System.out.println();
    }
}