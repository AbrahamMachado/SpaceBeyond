package io.testim.demo.tasks;

import io.testim.demo.userinterface.InicioInterface;
import net.serenitybdd.core.pages.WebElementFacade;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Scroll;
import net.serenitybdd.screenplay.waits.WaitUntil;

import java.util.List;
import java.util.Random;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class FiltrarDestinos implements Task {

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Scroll.to(InicioInterface.TXT_DESTINOS),
                WaitUntil.the(InicioInterface.TXT_DESTINOS, isVisible()).forNoMoreThan(10).seconds(),
                Click.on(InicioInterface.TXT_DESTINOS)
        );

        List<WebElementFacade> listaDestinos = InicioInterface.LI_DESTINOS.resolveAllFor(actor);
        if (listaDestinos.isEmpty()) {
            throw new RuntimeException("No existen destinos dentro del listado");
        }
        WebElementFacade destinoAleatorio = listaDestinos.get(new Random().nextInt(listaDestinos.size()));
        String nombreSeleccionado = destinoAleatorio.getText();
        actor.remember("destinoSeleccionado", nombreSeleccionado);

        actor.attemptsTo(
                Click.on(destinoAleatorio)
        );
    }

    public static FiltrarDestinos porCampo(){
        return instrumented(FiltrarDestinos.class);
    }
}
