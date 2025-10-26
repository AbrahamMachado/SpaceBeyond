package io.testim.demo.tasks;

import io.testim.demo.userinterface.InicioInterface;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Scroll;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class SeleccionarDestino implements Task {

    private final String destino;

    public SeleccionarDestino(String destino) {
        this.destino = destino;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Scroll.to(InicioInterface.CRD_CARD_DESTINO.of(destino)),
                WaitUntil.the(InicioInterface.CRD_CARD_DESTINO.of(destino), isVisible()).forNoMoreThan(10).seconds()
        );
        actor.remember("precioDestino", InicioInterface.CRD_CARD_PRECIO_DESTINO.of(destino).resolveFor(actor).getText());
        actor.attemptsTo(
                Click.on(InicioInterface.CRD_CARD_DESTINO.of(destino))
        );
    }

    public static SeleccionarDestino seleccionarCard(String destino){
        return Tasks.instrumented(SeleccionarDestino.class, destino);
    }
}
