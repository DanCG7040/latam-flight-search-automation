package com.greensqa.latam.screenplay.ui;

import net.serenitybdd.screenplay.targets.Target;

public class HomePage {

    public static final Target ONE_WAY_TOGGLE =
            Target.the("One way toggle")
                    .locatedBy("//button[@data-testid='one-way']");

    public static final Target ONE_WAY_OPTION =
            Target.the("one way option")
                    .locatedBy("//span[text()='Solo ida']");

    public static final Target ORIGIN_INPUT =
            Target.the("origin field")
                    .locatedBy("[data-testid='fsb-origin--text-field']");

    public static final Target DESTINATION_INPUT =
            Target.the("destination field")
                    .locatedBy("[data-testid='fsb-destination--text-field']");

    public static final Target DATE_INPUT =
            Target.the("departure date input")
                    .locatedBy("[data-testid='fsb-departure--text-field']");

    public static final Target SEARCH_BUTTON =
            Target.the("search button")
                    .locatedBy("[data-testid='fsb-complete-your-flight-search']");

    public static final Target ORIGIN_FIRST_SUGGESTION =
            Target.the("origin suggestion")
                    .locatedBy("[data-testid='fsb-origin--autocomplete__list'] [role='option']:first-child");

    public static final Target DESTINATION_FIRST_SUGGESTION =
            Target.the("destination suggestion")
                    .locatedBy("[data-testid='fsb-destination--autocomplete__list'] [role='option']:first-child");

    public static final Target ROUND_TRIP_TOGGLE =
            Target.the("round trip toggle")
                    .locatedBy("[data-testid='fsb-journey-type--round-trip']");



    public static final Target FLIGHT_RESULTS_LIST =
            Target.the("flight results")
                    .locatedBy("[data-testid*='flight'], [data-testid*='result'], article");

    public static final Target VALIDATION_ERROR_MESSAGE =
            Target.the("validation error message")
                    .locatedBy("[data-testid='fsb-error-message'], [data-testid='fsb-error-message'] *");

    public static final Target AUTOCOMPLETE_BACKDROP =
            Target.the("autocomplete backdrop")
                    .locatedBy("[data-testid*='autocomplete'][data-testid*='backdrop'], .sc-hCPjZK");
}