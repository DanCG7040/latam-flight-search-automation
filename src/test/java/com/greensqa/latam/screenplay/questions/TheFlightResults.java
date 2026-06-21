package com.greensqa.latam.screenplay.questions;

import com.greensqa.latam.screenplay.ui.HomePage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

public class TheFlightResults {

    public static Question<Integer> count() {
        return actor ->
                HomePage.FLIGHT_RESULTS_LIST.resolveAllFor(actor).size();
    }
}