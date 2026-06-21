package com.greensqa.latam.screenplay.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class SearchForRoundTripFlight implements Task {

    private final String origin;
    private final String destination;
    private final LocalDate departure;
    private final LocalDate arrival;

    public SearchForRoundTripFlight(String origin, String destination, LocalDate departure, LocalDate arrival) {
        this.origin = origin;
        this.destination = destination;
        this.departure = departure;
        this.arrival = arrival;
    }

    public static SearchForRoundTripFlight from(String origin, String destination,
                                                LocalDate departure, LocalDate arrival) {
        return instrumented(SearchForRoundTripFlight.class, origin, destination, departure, arrival);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {

        String dep = departure.format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        String ret = arrival.format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));

        actor.attemptsTo(
                new EnterOrigin(origin),
                new EnterDestination(destination),
                EnterTravelDates.with(dep, ret),
                ClickSearchButton.now()
        );
    }
}