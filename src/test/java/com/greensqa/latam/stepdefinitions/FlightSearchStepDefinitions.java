package com.greensqa.latam.stepdefinitions;

import com.greensqa.latam.screenplay.questions.TheFlightResults;
import com.greensqa.latam.screenplay.questions.TheValidationMessage;
import com.greensqa.latam.screenplay.tasks.AttemptSearchWithSameOriginAndDestination;
import com.greensqa.latam.screenplay.tasks.NavigateToLatamHome;
import com.greensqa.latam.screenplay.tasks.SearchForOneWayFlight;
import com.greensqa.latam.screenplay.tasks.SearchForRoundTripFlight;
import com.greensqa.latam.screenplay.ui.HomePage;
import com.greensqa.latam.utils.TestDataReader;
import io.cucumber.java.Before;
import io.cucumber.java.es.*;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import net.serenitybdd.screenplay.waits.WaitUntil;

import java.time.LocalDate;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;
import static org.hamcrest.Matchers.*;

public class FlightSearchStepDefinitions {

    private final TestDataReader testDataReader = new TestDataReader();

    private String originCity;
    private String destinationCity;
    private String sharedCity;

    @Before
    public void setStage() {
        OnStage.setTheStage(new OnlineCast());
    }

    // =========================
    // NAVIGATE
    // =========================
    @Dado("que Marina ha navegado hasta la página principal de LATAM Airlines")
    public void marina_navega_a_latam() {
        OnStage.theActorCalled("Marina")
                .attemptsTo(NavigateToLatamHome.thePage());
    }

    // =========================
    // DATA
    // =========================
    @Dado("que el registro con documento {string} indica la ciudad de origen")
    public void registro_indica_origen(String documento) {
        originCity = testDataReader.findByDocumento(documento).ciudadResidencia;
    }

    @Y("el registro con documento {string} indica la ciudad de destino")
    public void registro_indica_destino(String documento) {
        destinationCity = testDataReader.findByDocumento(documento).ciudadResidencia;
    }

    @Dado("que el registro con documento {string} indica tanto el origen como el destino")
    public void registro_indica_origen_y_destino(String documento) {
        sharedCity = testDataReader.findByDocumento(documento).ciudadResidencia;
    }

    // =========================
    // ONE WAY
    // =========================
    @Cuando("Marina busca un vuelo solo ida desde el origen hacia el destino para una fecha futura válida")
    public void marina_busca_vuelo_solo_ida() {

        Actor marina = OnStage.theActorInTheSpotlight();

        LocalDate fechaSalida = LocalDate.now().plusDays(30);

        marina.attemptsTo(
                NavigateToLatamHome.thePage(),

                net.serenitybdd.screenplay.waits.WaitUntil.the(
                        com.greensqa.latam.screenplay.ui.HomePage.ORIGIN_INPUT,
                        isVisible()
                ).forNoMoreThan(30).seconds(),

                SearchForOneWayFlight.from(originCity, destinationCity, fechaSalida)
        );
    }

    // =========================
    // ROUND TRIP
    // =========================
    @Cuando("Marina busca un vuelo de ida y vuelta desde el origen hacia el destino para fechas futuras válidas")
    public void marina_busca_vuelo_ida_y_vuelta() {

        Actor marina = OnStage.theActorInTheSpotlight();

        LocalDate fechaSalida = LocalDate.now().plusDays(30);
        LocalDate fechaRegreso = LocalDate.now().plusDays(37);

        marina.attemptsTo(
                SearchForRoundTripFlight.from(
                        originCity,
                        destinationCity,
                        fechaSalida,
                        fechaRegreso
                )
        );
    }

    // =========================
    // NEGATIVE CASE
    // =========================
    @Cuando("Marina intenta buscar un vuelo usando la misma ciudad como origen y destino")
    public void marina_intenta_buscar_con_misma_ciudad() {

        Actor marina = OnStage.theActorInTheSpotlight();

        marina.attemptsTo(
                new AttemptSearchWithSameOriginAndDestination()
        );
    }

    // =========================
    // ASSERT RESULTS
    // =========================
    @Entonces("el sitio debe mostrar al menos un resultado de vuelo disponible")
    public void debe_mostrar_resultados() {

        Actor marina = OnStage.theActorInTheSpotlight();

        marina.should(
                seeThat(
                        TheFlightResults.count(),
                        greaterThan(0)
                )
        );
    }

    // =========================
    // VALIDATION MESSAGE
    // =========================
    @Entonces("el sitio debe mostrar un mensaje de validación indicando que el origen y destino no pueden ser iguales")
    public void debe_mostrar_mensaje_validacion() {

        Actor marina = OnStage.theActorInTheSpotlight();

        marina.attemptsTo(
                WaitUntil.the(HomePage.VALIDATION_ERROR_MESSAGE, isVisible())
                        .forNoMoreThan(10).seconds()
        );

        marina.should(
                seeThat(TheValidationMessage.displayed(),
                        not(isEmptyOrNullString()))
        );
    }

    // =========================
    // BLOCK NAVIGATION
    // =========================
    @Y("no debe permitir continuar con la búsqueda")
    public void no_debe_permitir_continuar() {

        Actor marina = OnStage.theActorInTheSpotlight();

        marina.should(
                seeThat(TheFlightResults.count(), equalTo(0))
        );

        marina.should(
                seeThat(TheValidationMessage.displayed(), not(isEmptyOrNullString()))
        );
    }
}