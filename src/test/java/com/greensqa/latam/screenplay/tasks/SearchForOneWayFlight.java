package com.greensqa.latam.screenplay.tasks;

import com.greensqa.latam.screenplay.ui.HomePage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.actions.Click.on;
import static net.serenitybdd.screenplay.actions.Enter.theValue;
import static net.serenitybdd.screenplay.waits.WaitUntil.the;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isNotVisible;

public class SearchForOneWayFlight implements Task {

    private final String origin;
    private final String destination;
    private final LocalDate date;

    public SearchForOneWayFlight(String origin, String destination, LocalDate date) {
        this.origin = origin;
        this.destination = destination;
        this.date = date;
    }

    public static SearchForOneWayFlight from(String origin, String destination, LocalDate date) {
        return instrumented(SearchForOneWayFlight.class, origin, destination, date);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {

        String formattedDate = date.format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));

        actor.attemptsTo(

                // ORIGEN
                the(HomePage.ORIGIN_INPUT, isVisible()).forNoMoreThan(30).seconds(),
                on(HomePage.ORIGIN_INPUT),
                theValue(origin).into(HomePage.ORIGIN_INPUT),

                the(HomePage.ORIGIN_FIRST_SUGGESTION, isVisible()).forNoMoreThan(10).seconds(),
                on(HomePage.ORIGIN_FIRST_SUGGESTION),

                // DESTINO
                the(HomePage.DESTINATION_INPUT, isVisible()).forNoMoreThan(30).seconds(),
                on(HomePage.DESTINATION_INPUT),
                theValue(destination).into(HomePage.DESTINATION_INPUT),

                the(HomePage.DESTINATION_FIRST_SUGGESTION, isVisible()).forNoMoreThan(10).seconds(),
                on(HomePage.DESTINATION_FIRST_SUGGESTION),

                // 🔥 SOLO IDA (IMPORTANTE)
                the(HomePage.ONE_WAY_OPTION, isVisible()).forNoMoreThan(10).seconds(),
                on(HomePage.ONE_WAY_OPTION),

                // 🔥 ABRIR CALENDARIO
                the(HomePage.DATE_INPUT, isVisible()).forNoMoreThan(20).seconds(),
                on(HomePage.DATE_INPUT),

                // (si el calendario ya abre automático, aquí va pausa lógica)
                the(HomePage.DATE_INPUT, isVisible()).forNoMoreThan(5).seconds(),

                // BUSCAR
                the(HomePage.SEARCH_BUTTON, isVisible()).forNoMoreThan(30).seconds(),
                on(HomePage.SEARCH_BUTTON)
        );
    }
}