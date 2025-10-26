package io.testim.demo.tasks;

import io.testim.demo.userinterface.CheckoutInterface;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.Upload;
import net.serenitybdd.screenplay.waits.WaitUntil;

import java.nio.file.Paths;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class DiligenciarFormulario implements Task {

    private final String nombre;
    private final String correo;
    private final String seguridadSocial;
    private final String telefono;

    private final String codigoPromocional;
    private final String pathArchivo;

    public DiligenciarFormulario(String nombre, String correo,
                                 String seguridadSocial, String telefono,
                                 String codigoPromocional, String pathArchivo) {
        this.nombre = nombre;
        this.correo = correo;
        this.seguridadSocial = seguridadSocial;
        this.telefono = telefono;
        this.codigoPromocional = codigoPromocional;
        this.pathArchivo = pathArchivo;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(CheckoutInterface.TXT_NOMBRE, isVisible()).forNoMoreThan(10).seconds(),
                Enter.theValue(nombre).into(CheckoutInterface.TXT_NOMBRE),
                Enter.theValue(correo).into(CheckoutInterface.TXT_CORREO),
                Enter.theValue(seguridadSocial).into(CheckoutInterface.TXT_NUMERO_SEGURIDAD_SOCIAL),
                Enter.theValue(telefono).into(CheckoutInterface.TXT_TELEFONO),
                Upload.theFile(Paths.get(pathArchivo)).to(CheckoutInterface.INPUT_UPLOAD),
                Enter.theValue(codigoPromocional).into(CheckoutInterface.TXT_CUPON),
                Click.on(CheckoutInterface.BTN_APLICAR_CUPON),
                Click.on(CheckoutInterface.CHECK_TERMINOS_CONDICIONES),
                Click.on(CheckoutInterface.BTN_PAGAR)
        );
    }

    public static DiligenciarFormulario diligenciarFormulario(String nombre, String correo,
                                                              String seguridadSocial,
                                                              String telefono, String codigoPromocional,
                                                              String pathArchivo) {
        return Tasks.instrumented(DiligenciarFormulario.class, nombre, correo, seguridadSocial,
                telefono, codigoPromocional, pathArchivo);
    }
}
