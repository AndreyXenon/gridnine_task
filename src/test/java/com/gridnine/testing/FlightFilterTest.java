package com.gridnine.testing;

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class FlightFilterTest {

    private final List<Flight> flights = FlightBuilder.createFlights();

    @Test
    void departureFilterTest() {
        FlightFilter filter = new DepartureBeforeNowFilter();

        List<Flight> result = flights.stream()
                .filter(filter::test)
                .toList();

        assertTrue(result.stream()
                .allMatch(f -> f.getSegments().stream()
                        .allMatch(s -> s.getDepartureDate().isAfter(LocalDateTime.now()))));
    }

    @Test
    void arrivalFilterTest() {
        FlightFilter filter = new ArrivalBeforeDepartureFilter();

        List<Flight> result = flights.stream()
                .filter(filter::test)
                .toList();

        assertTrue(result.stream()
                .allMatch(f -> f.getSegments().stream()
                        .allMatch(s -> !s.getArrivalDate().isBefore(s.getDepartureDate()))));
    }

    @Test
    void groundTimeFilterTest() {
        FlightFilter filter = new GroundTimeFilter();

        List<Flight> result = flights.stream()
                .filter(filter::test)
                .toList();

        assertNotNull(result);
        assertFalse(result.isEmpty());
    }
}
