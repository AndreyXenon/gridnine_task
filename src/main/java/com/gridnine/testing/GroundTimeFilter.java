package com.gridnine.testing;

import java.time.Duration;
import java.util.List;

public class GroundTimeFilter implements FlightFilter {

    @Override
    public boolean test(Flight flight) {
        List<Segment> segments = flight.getSegments();

        long totalGroundMinutes = 0;

        for (int i = 0; i < segments.size() - 1; i++) {
            Segment current = segments.get(i);
            Segment next = segments.get(i + 1);

            long minutes = Duration.between(
                    current.getArrivalDate(),
                    next.getDepartureDate()
            ).toMinutes();

            totalGroundMinutes += minutes;
        }

        return totalGroundMinutes <= 120;
    }
}