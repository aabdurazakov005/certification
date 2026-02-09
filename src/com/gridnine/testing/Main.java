package com.gridnine.testing;

import com.gridnine.testing.factory.FlightBuilder;
import com.gridnine.testing.factory.FlightFilterFactory;
import com.gridnine.testing.filters.FlightFilter;
import com.gridnine.testing.model.Flight;
import com.gridnine.testing.output.FlightPrinter;
import java.util.List;


public class Main {
    public static void main(String[] args) {
        System.out.println("Система фильтрации авиаперелётов");
        System.out.println("Версия 1.0");

        List<Flight> allFlights = FlightBuilder.createFlights();

        FlightPrinter.printFlights("ВСЕ ПЕРЕЛЁТЫ (исходный набор)", allFlights);

        FlightFilter departureFilter = FlightFilterFactory.createDepartureBeforeNowFilter();
        List<Flight> filtered1 = departureFilter.filter(allFlights);
        FlightPrinter.printFlights(
                "Правило 1: Исключены перелёты с вылетом в прошлом",
                filtered1);

        FlightFilter arrivalFilter = FlightFilterFactory.createArrivalBeforeDepartureFilter();
        List<Flight> filtered2 = arrivalFilter.filter(allFlights);
        FlightPrinter.printFlights(
                "Правило 2: Исключены перелёты с прилётом раньше вылета",
                filtered2);

        FlightFilter groundTimeFilter = FlightFilterFactory.createLongGroundTimeFilter(2);
        List<Flight> filtered3 = groundTimeFilter.filter(allFlights);
        FlightPrinter.printFlights(
                "Правило 3: Исключены перелёты с наземным временем > 2 часов",
                filtered3);

        FlightFilter compositeFilter = FlightFilterFactory.createCompositeFilter(
                departureFilter,
                arrivalFilter,
                groundTimeFilter
        );
        List<Flight> fullyFiltered = compositeFilter.filter(allFlights);
        FlightPrinter.printFlights(
                "КОМБИНИРОВАННЫЙ ФИЛЬТР: Все правила",
                fullyFiltered);

        System.out.println("\n" + "*".repeat(50));
        System.out.println("Демонстрация гибкости системы");
        System.out.println("*".repeat(50));

        FlightFilter customFilter = FlightFilterFactory.createCompositeFilter(
                FlightFilterFactory.createArrivalBeforeDepartureFilter(),
                FlightFilterFactory.createLongGroundTimeFilter(1) // Only 1 hour ground time
        );

        List<Flight> customFiltered = customFilter.filter(allFlights);
        FlightPrinter.printFlights(
                "Пользовательский фильтр: только корректные сегменты и наземное время ≤ 1 час",
                customFiltered);

        System.out.println("\n" + "*".repeat(50));
        System.out.println("АНАЛИЗ ИСХОДНЫХ ПЕРЕЛЁТОВ");
        System.out.println("*".repeat(50));

        for (int i = 0; i < allFlights.size(); i++) {
            FlightPrinter.printFlightDetails(allFlights.get(i), i + 1);
        }
    }
}