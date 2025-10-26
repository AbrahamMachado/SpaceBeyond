package io.testim.demo.tasks;

import io.testim.demo.userinterface.InicioInterface;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Clear;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.Scroll;
import net.serenitybdd.screenplay.actions.SendKeys;
import org.openqa.selenium.Keys;

public class FiltrarPrecio implements Task {

    private final String precioMax;

    public FiltrarPrecio(String precioMax) {
        this.precioMax = precioMax;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Scroll.to(InicioInterface.TXT_FILTRO_PRECIO),
                Click.on(InicioInterface.TXT_FILTRO_PRECIO),
                SendKeys.of(Keys.chord(Keys.CONTROL, "a", Keys.DELETE)).into(InicioInterface.TXT_FILTRO_PRECIO),
                Enter.theValue(precioMax).into(InicioInterface.TXT_FILTRO_PRECIO).thenHit(Keys.ENTER)
        );
    }

    public static FiltrarPrecio enElCampoFiltroDePrecio(String precioMax){
        return Tasks.instrumented(FiltrarPrecio.class, precioMax);
    }
}
