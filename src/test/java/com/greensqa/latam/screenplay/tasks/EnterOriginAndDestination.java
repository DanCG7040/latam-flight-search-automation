package com.greensqa.latam.screenplay.tasks;

import com.greensqa.latam.screenplay.ui.HomePage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.actions.Click.on;
import static net.serenitybdd.screenplay.actions.Enter.theValue;
import static net.serenitybdd.screenplay.waits.WaitUntil.the;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isNotVisible;


public class EnterOriginAndDestination implements Task {

    private final String originCity;
    private final String destinationCity;

    public EnterOriginAndDestination(String originCity, String destinationCity) {
        this.originCity = originCity;
        this.destinationCity = destinationCity;
    }

    public static EnterOriginAndDestination from(String originCity, String destinationCity) {
        return instrumented(EnterOriginAndDestination.class, originCity, destinationCity);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {

        actor.attemptsTo(

                // ORIGEN
                the(HomePage.ORIGIN_INPUT, isVisible()).forNoMoreThan(20).seconds(),
                on(HomePage.ORIGIN_INPUT),
                theValue(originCity).into(HomePage.ORIGIN_INPUT),

                the(HomePage.ORIGIN_FIRST_SUGGESTION, isVisible()).forNoMoreThan(10).seconds(),
                on(HomePage.ORIGIN_FIRST_SUGGESTION),

                // DESTINO
                the(HomePage.DESTINATION_INPUT, isVisible()).forNoMoreThan(20).seconds(),
                on(HomePage.DESTINATION_INPUT),
                theValue(destinationCity).into(HomePage.DESTINATION_INPUT),

                the(HomePage.DESTINATION_FIRST_SUGGESTION, isVisible()).forNoMoreThan(10).seconds(),
                on(HomePage.DESTINATION_FIRST_SUGGESTION)
        );
    }
    }
