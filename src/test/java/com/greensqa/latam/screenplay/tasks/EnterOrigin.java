package com.greensqa.latam.screenplay.tasks;

import com.greensqa.latam.screenplay.ui.HomePage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.actions.Enter.theValue;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isNotVisible;
import static net.serenitybdd.screenplay.waits.WaitUntil.the;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;
import static net.serenitybdd.screenplay.actions.Click.on;

import static com.greensqa.latam.screenplay.ui.HomePage.ORIGIN_INPUT;

public class EnterOrigin implements Task {

    private final String origin;

    public EnterOrigin(String origin) {
        this.origin = origin;
    }

    public static EnterOrigin now(String origin) {
        return instrumented(EnterOrigin.class, origin);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {

        actor.attemptsTo(

                WaitUntil.the(HomePage.ORIGIN_INPUT, isVisible()).forNoMoreThan(20).seconds(),
                Click.on(HomePage.ORIGIN_INPUT),
                Enter.theValue(origin).into(HomePage.ORIGIN_INPUT),

                WaitUntil.the(HomePage.ORIGIN_FIRST_SUGGESTION, isVisible()).forNoMoreThan(10).seconds(),
                Click.on(HomePage.ORIGIN_FIRST_SUGGESTION),

                // 🔥 CLAVE
                WaitUntil.the(HomePage.AUTOCOMPLETE_BACKDROP, isNotVisible())
                        .forNoMoreThan(15).seconds()
        );
    }
}