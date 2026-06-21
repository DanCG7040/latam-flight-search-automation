package com.greensqa.latam.screenplay.tasks;

import com.greensqa.latam.screenplay.ui.HomePage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.actions.Click.on;
import static net.serenitybdd.screenplay.waits.WaitUntil.the;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class ForceFlightContext implements Task {

    public static ForceFlightContext now() {
        return instrumented(ForceFlightContext.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {

        actor.attemptsTo(
                the(HomePage.ORIGIN_INPUT, isVisible())
                        .forNoMoreThan(20).seconds(),
                on(HomePage.ORIGIN_INPUT)
        );
    }
}