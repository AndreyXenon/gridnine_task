package com.gridnine.testing;

import java.time.LocalDateTime;

public class DepartureBeforeNowFilter implements FlightFilter {

    @Override
    public boolean test(Flight flight) {
        return flight.getSegments().stream()
                .allMatch(segment ->
                        segment.getDepartureDate().isAfter(LocalDateTime.now())
                );
    }
}