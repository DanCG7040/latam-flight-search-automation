package com.greensqa.latam.screenplay.questions;

import com.greensqa.latam.screenplay.ui.HomePage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;

public class TheValidationMessage {

    public static Question<String> displayed() {
        return actor -> Text.of(HomePage.VALIDATION_ERROR_MESSAGE)
                .answeredBy(actor)
                .trim();
    }
}