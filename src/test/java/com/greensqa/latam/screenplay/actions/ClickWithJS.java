package com.greensqa.latam.screenplay.actions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.targets.Target;
import net.thucydides.core.webdriver.ThucydidesWebDriverSupport;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;

public class ClickWithJS implements Task {

    private final Target target;

    public ClickWithJS(Target target) {
        this.target = target;
    }

    public static ClickWithJS on(Target target) {
        return new ClickWithJS(target);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        WebElement element = target.resolveFor(actor);
        JavascriptExecutor js = (JavascriptExecutor) ThucydidesWebDriverSupport.getDriver();
        js.executeScript("arguments[0].click();", element);
    }
}