package io.testim.demo.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Open;
import net.thucydides.core.webdriver.ThucydidesWebDriverSupport;
import org.openqa.selenium.WebDriver;

public class AbrirNavegador implements Task {
    private final String url;

    public AbrirNavegador(String url) {
        this.url = url;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        WebDriver facade = ThucydidesWebDriverSupport.getProxiedDriver();
        facade.manage().window().maximize();
        actor.attemptsTo(
                Open.url(url)
        );
    }

    public static AbrirNavegador at(String url) {
        return Tasks.instrumented(AbrirNavegador.class, url);
    }
}
