package com.greensqa.latam.screenplay.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static com.greensqa.latam.screenplay.ui.HomePage.SEARCH_BUTTON;

public class ClickSearchButton implements Task {

    public static ClickSearchButton now() {
        return instrumented(ClickSearchButton.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(SEARCH_BUTTON)
        );
    }
}