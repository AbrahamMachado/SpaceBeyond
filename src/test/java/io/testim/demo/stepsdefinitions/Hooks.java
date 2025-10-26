package io.testim.demo.stepsdefinitions;

import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.testim.demo.tasks.AbrirNavegador;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;

import static net.serenitybdd.screenplay.actors.OnStage.theActorCalled;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class Hooks {

    @Before
    public void setup(){
        OnStage.setTheStage(new OnlineCast());
        theActorCalled("user");
    }
    @Given("que el usuario ingresa a la pagina web {string}")
    public void queElUsuarioIngresaALaPaginaWeb(String url) {
        theActorInTheSpotlight().attemptsTo(
                AbrirNavegador.at(url)
        );
    }
}
