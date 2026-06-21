package com.greensqa.latam.screenplay.interactions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.Hit;
import net.serenitybdd.screenplay.waits.WaitUntil;
import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.Keys;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class SelectFromAutocomplete implements Interaction {

    private final Target input;
    private final String value;

    public SelectFromAutocomplete(Target input, String value) {
        this.input = input;
        this.value = value;
    }

    public static SelectFromAutocomplete forField(Target input, String value) {
        return new SelectFromAutocomplete(input, value);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {

        actor.attemptsTo(
                WaitUntil.the(input, isVisible()).forNoMoreThan(20).seconds(),
                Enter.theValue(value).into(input),

                // comportamiento humano estable
                Hit.the(Keys.ARROW_DOWN).into(input),
                Hit.the(Keys.ENTER).into(input)
        );
    }
}