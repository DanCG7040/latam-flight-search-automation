package com.greensqa.latam.screenplay.tasks;

import com.greensqa.latam.screenplay.ui.HomePage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.actions.Click.on;
import static net.serenitybdd.screenplay.waits.WaitUntil.the;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isClickable;

public class SelectTripType implements Task {

    private final boolean roundTrip;

    public SelectTripType(boolean roundTrip) {
        this.roundTrip = roundTrip;
    }

    public static SelectTripType asRoundTrip(boolean roundTrip) {
        return instrumented(SelectTripType.class, roundTrip);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {

        if (roundTrip) {

            actor.attemptsTo(
                    the(HomePage.ROUND_TRIP_TOGGLE, isClickable())
                            .forNoMoreThan(20).seconds(),
                    on(HomePage.ROUND_TRIP_TOGGLE)
            );

        } else {

            actor.attemptsTo(
                    the(HomePage.ONE_WAY_TOGGLE, isClickable())
                            .forNoMoreThan(20).seconds(),
                    on(HomePage.ONE_WAY_TOGGLE)
            );
        }
    }
}