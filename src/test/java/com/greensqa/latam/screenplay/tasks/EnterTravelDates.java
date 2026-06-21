package com.greensqa.latam.screenplay.tasks;

import com.greensqa.latam.screenplay.ui.HomePage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class EnterTravelDates implements Task {

    private final String departureDate;
    private final String returnDate;

    public EnterTravelDates(String departureDate, String returnDate) {
        this.departureDate = departureDate;
        this.returnDate = returnDate;
    }

    public static EnterTravelDates with(String departureDate, String returnDate) {
        return instrumented(EnterTravelDates.class, departureDate, returnDate);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {

        String dep = LocalDate.parse(departureDate).format(DateTimeFormatter.ISO_LOCAL_DATE);
        String ret = LocalDate.parse(returnDate).format(DateTimeFormatter.ISO_LOCAL_DATE);

        actor.attemptsTo(

                // abrir calendario
                Click.on(HomePage.DATE_INPUT),

                // seleccionar ida
                WaitUntil.the(
                        net.serenitybdd.screenplay.targets.Target.the("departure day")
                                .locatedBy("//button[contains(@data-testid,'date-" + dep + "')]"),
                        isVisible()
                ).forNoMoreThan(20).seconds(),

                Click.on(
                        net.serenitybdd.screenplay.targets.Target.the("departure day")
                                .locatedBy("//button[contains(@data-testid,'date-" + dep + "')]")
                ),

                // seleccionar vuelta
                Click.on(
                        net.serenitybdd.screenplay.targets.Target.the("return day")
                                .locatedBy("//button[contains(@data-testid,'date-" + ret + "')]")
                )
        );
    }
}