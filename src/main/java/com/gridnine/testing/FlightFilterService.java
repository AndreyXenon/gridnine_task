package com.gridnine.testing;

import java.util.List;

public class FlightFilterService {

    public static List<Flight> filterFlights(
            List<Flight> flights,
            List<FlightFilter> filters
    ) {
        return flights.stream()
                .filter(flight ->
                        filters.stream().allMatch(filter -> filter.test(flight))
                )
                .toList();
    }
}