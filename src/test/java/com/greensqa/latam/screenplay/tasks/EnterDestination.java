package com.greensqa.latam.screenplay.tasks;

import com.greensqa.latam.screenplay.ui.HomePage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.actions.Enter.theValue;
import static net.serenitybdd.screenplay.actions.Click.on;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isNotVisible;
import static net.serenitybdd.screenplay.waits.WaitUntil.the;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;
import static com.greensqa.latam.screenplay.ui.HomePage.DESTINATION_INPUT;

public class EnterDestination implements Task {

    private final String destination;

    public EnterDestination(String destination) {
        this.destination = destination;
    }

    public static EnterDestination now(String destination) {
        return instrumented(EnterDestination.class, destination);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {

        actor.attemptsTo(

                WaitUntil.the(HomePage.DESTINATION_INPUT, isVisible()).forNoMoreThan(20).seconds(),
                Click.on(HomePage.DESTINATION_INPUT),
                Enter.theValue(destination).into(HomePage.DESTINATION_INPUT),

                WaitUntil.the(HomePage.DESTINATION_FIRST_SUGGESTION, isVisible()).forNoMoreThan(10).seconds(),
                Click.on(HomePage.DESTINATION_FIRST_SUGGESTION),

                // 🔥 IMPORTANTE TAMBIÉN
                WaitUntil.the(HomePage.AUTOCOMPLETE_BACKDROP, isNotVisible())
                        .forNoMoreThan(15).seconds()
        );
    }
}