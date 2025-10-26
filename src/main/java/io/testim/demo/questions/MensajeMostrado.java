package io.testim.demo.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.targets.Target;

public class MensajeMostrado implements Question<String> {

    private final Target elemento;

    public MensajeMostrado(Target elemento) {
        this.elemento = elemento;
    }

    @Override
    public String answeredBy(Actor actor) {
        return elemento.resolveFor(actor).getText().trim();
    }

    public static MensajeMostrado enPantalla(Target elemento) {
        return new MensajeMostrado(elemento);
    }
}
