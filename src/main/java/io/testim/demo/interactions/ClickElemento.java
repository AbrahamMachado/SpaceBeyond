package io.testim.demo.interactions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Scroll;
import net.serenitybdd.screenplay.targets.Target;

public class ClickElemento implements Interaction {

    private final Target ELEMENT_CLICK;

    public ClickElemento(Target ELEMENT_CLICK) {
        this.ELEMENT_CLICK = ELEMENT_CLICK;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Scroll.to(ELEMENT_CLICK),
                Click.on(ELEMENT_CLICK)
        );
    }

    public static ClickElemento en(Target ELEMENT_CLICK){
        return Tasks.instrumented(ClickElemento.class, ELEMENT_CLICK);
    }
}
