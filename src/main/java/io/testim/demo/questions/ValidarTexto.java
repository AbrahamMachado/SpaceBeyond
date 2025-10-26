package io.testim.demo.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.targets.Target;

public class ValidarTexto implements Question<Boolean> {

    private final Target campoDeTexto;
    private final String textoEsperado;
    private final boolean exactMatch;

    public ValidarTexto(Target campoDeTexto, String textoEsperado, boolean exactMatch) {
        this.campoDeTexto = campoDeTexto;
        this.textoEsperado = textoEsperado;
        this.exactMatch = exactMatch;
    }

    @Override
    public Boolean answeredBy(Actor actor) {
        String textoActual = campoDeTexto.resolveFor(actor).getText().trim();

        if (exactMatch) {
            return textoActual.equals(textoEsperado);
        } else {
            return textoActual.contains(textoEsperado);
        }
    }

    public static ValidarTexto isEqualTo(Target campoDeTexto, String textoEsperado) {
        return new ValidarTexto(campoDeTexto, textoEsperado, true);
    }

    public static ValidarTexto contains(Target campoDeTexto, String textoEsperado) {
        return new ValidarTexto(campoDeTexto, textoEsperado, false);
    }
}
