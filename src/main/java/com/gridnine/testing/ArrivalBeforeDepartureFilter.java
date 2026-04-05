package com.gridnine.testing;

public class ArrivalBeforeDepartureFilter implements FlightFilter {

    @Override
    public boolean test(Flight flight) {
        return flight.getSegments().stream()
                .allMatch(segment ->
                        !segment.getArrivalDate().isBefore(segment.getDepartureDate())
                );
    }
}