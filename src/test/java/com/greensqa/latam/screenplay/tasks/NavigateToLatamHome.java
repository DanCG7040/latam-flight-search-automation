package com.greensqa.latam.screenplay.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Open;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class NavigateToLatamHome implements Task {

    private static final String URL = "https://www.latamairlines.com/co/es";

    public static NavigateToLatamHome thePage() {
        return instrumented(NavigateToLatamHome.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Open.url(URL)
        );
    }
}