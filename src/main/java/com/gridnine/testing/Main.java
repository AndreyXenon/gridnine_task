package com.gridnine.testing;

import java.util.List;

public class Main {

    public static void main(String[] args) {

        List<Flight> flights = FlightBuilder.createFlights();

        System.out.println("Все перелеты:");
        flights.forEach(System.out::println);

        // 1. Вылет в прошлом
        System.out.println("\nИсключаем вылеты в прошлом:");
        print(flights, List.of(new DepartureBeforeNowFilter()));

        // 2. Некорректные сегменты
        System.out.println("\nИсключаем некорректные сегменты:");
        print(flights, List.of(new ArrivalBeforeDepartureFilter()));

        // 3. Время на земле > 2 часов
        System.out.println("\nИсключаем длительное время на земле:");
        print(flights, List.of(new GroundTimeFilter()));

        // 🔥 пример динамической комбинации (очень важно)
        System.out.println("\nКомбинация всех фильтров:");
        print(flights, List.of(
                new DepartureBeforeNowFilter(),
                new ArrivalBeforeDepartureFilter(),
                new GroundTimeFilter()
        ));
    }

    private static void print(List<Flight> flights, List<FlightFilter> filters) {
        List<Flight> result = FlightFilterService.filterFlights(flights, filters);
        result.forEach(System.out::println);
    }
}