package com.greensqa.latam.screenplay.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class SelectAdults implements Task {

    private final int adults;

    public SelectAdults(int adults) {
        this.adults = adults;
    }

    public static SelectAdults number(int adults) {
        return instrumented(SelectAdults.class, adults);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {

        // EJEMPLO GENÉRICO (ajustable a LATAM UI real)
        for (int i = 1; i < adults; i++) {
            actor.attemptsTo(
                    Click.on("[data-testid='increase-adults']")
            );
        }
    }
}