package com.greensqa.latam.screenplay.tasks;

import com.greensqa.latam.screenplay.ui.HomePage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;


import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;

import net.serenitybdd.screenplay.actions.Hit;
import net.serenitybdd.screenplay.waits.WaitUntil;
import org.openqa.selenium.Keys;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.*;




public class AttemptSearchWithSameOriginAndDestination implements Task {

    @Override
    public <T extends Actor> void performAs(T actor) {

        actor.attemptsTo(

                // ORIGEN
                Click.on(HomePage.ORIGIN_INPUT),
                Enter.theValue("Bogota").into(HomePage.ORIGIN_INPUT),
                WaitUntil.the(HomePage.ORIGIN_FIRST_SUGGESTION, isVisible()).forNoMoreThan(10).seconds(),
                Click.on(HomePage.ORIGIN_FIRST_SUGGESTION),
                Hit.the(Keys.ENTER).into(HomePage.ORIGIN_INPUT),

                WaitUntil.the(HomePage.AUTOCOMPLETE_BACKDROP, isNotVisible())
                        .forNoMoreThan(10).seconds(),

                // DESTINO (MISMA CIUDAD)
                Click.on(HomePage.DESTINATION_INPUT),
                Enter.theValue("Bogota").into(HomePage.DESTINATION_INPUT),

                // ❌ NO esperar sugerencias aquí (NO EXISTEN)

                Hit.the(Keys.ENTER).into(HomePage.DESTINATION_INPUT),

                // BUSCAR
                Click.on(HomePage.SEARCH_BUTTON)
        );
    }
}