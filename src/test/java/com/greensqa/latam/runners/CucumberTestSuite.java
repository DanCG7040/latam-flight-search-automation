package com.greensqa.latam.runners;

import io.cucumber.junit.CucumberOptions;
import net.serenitybdd.cucumber.CucumberWithSerenity;
import org.junit.runner.RunWith;

@RunWith(CucumberWithSerenity.class)
@CucumberOptions(
        features = "src/test/resources/features",
        glue = {"com.greensqa.latam.stepdefinitions"},
        plugin = {"pretty"}
)
public class CucumberTestSuite {
}
