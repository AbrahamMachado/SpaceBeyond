package io.testim.demo.interactions;

import io.testim.demo.questions.ValidarTexto;
import io.testim.demo.userinterface.InicioInterface;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.questions.Attribute;
import net.serenitybdd.screenplay.targets.Target;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Map;

import static io.testim.demo.utils.DateUtils.compararMesConActual;
import static io.testim.demo.utils.DateUtils.optenerLaFechaPorPartes;
import static io.testim.demo.utils.DateUtils.validarFechaSuperiorAlDiaActual;

public class IngresarFecha implements Interaction {

    private static final Logger LOGGER = LoggerFactory.getLogger(IngresarFecha.class);
    private final Target TXT_FECHA;
    private final Target LBL_YEAR;
    private final Target LBL_YEAR_VALOR;
    private final Target LBL_MES;
    private final Target LBL_SELECCION_MES_MENOR;
    private final Target LBL_SELECCION_MES_MAYOR;
    private final Target LBL_DIA;
    private final Target BTN_SELECCION_FECHA;
    private final String fecha;

    public IngresarFecha(Target TXT_FECHA,Target LBL_YEAR, Target LBL_YEAR_VALOR, Target LBL_MES, Target LBL_SELECCION_MES_MENOR,
                         Target LBL_SELECCION_MES_MAYOR, Target LBL_DIA, Target BTN_SELECCION_FECHA, String fecha) {
        this.TXT_FECHA = TXT_FECHA;
        this.LBL_YEAR = LBL_YEAR;
        this.LBL_YEAR_VALOR = LBL_YEAR_VALOR;
        this.LBL_MES = LBL_MES;
        this.LBL_SELECCION_MES_MENOR = LBL_SELECCION_MES_MENOR;
        this.LBL_SELECCION_MES_MAYOR = LBL_SELECCION_MES_MAYOR;
        this.LBL_DIA = LBL_DIA;
        this.BTN_SELECCION_FECHA = BTN_SELECCION_FECHA;
        this.fecha = fecha;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        Map<String, String> splitFecha = optenerLaFechaPorPartes(fecha);
        String fechaIngresada = String.format("%s %s %s",
                splitFecha.get("day"),
                splitFecha.get("month"),
                splitFecha.get("year"));

        if (!validarFechaSuperiorAlDiaActual(fecha)){
            LOGGER.error("Test fallido la fecha es menor a la actual.", fecha);
            throw new AssertionError("La fecha " + fecha + " esta en el pasado!");
        } else {
            if (!ValidarTexto.isEqualTo(InicioInterface.LBL_YEAR,splitFecha.get("year").toString()).answeredBy(actor)) {
                actor.attemptsTo(
                        Click.on(LBL_YEAR),
                        Click.on(LBL_YEAR_VALOR.of(splitFecha.get("year").toString()))
                );
            }
            if (!ValidarTexto.contains(LBL_MES,splitFecha.get("month").toString()).answeredBy(actor)) {

                if (compararMesConActual(fecha).equals("menor")) {
                    while (!ValidarTexto.contains(LBL_MES,splitFecha.get("month").toString()).answeredBy(actor)){
                        actor.attemptsTo(
                                Click.on(LBL_SELECCION_MES_MENOR)
                        );
                    }
                }else {
                    while (!ValidarTexto.contains(LBL_MES,splitFecha.get("month").toString()).answeredBy(actor)){
                        actor.attemptsTo(
                                Click.on(LBL_SELECCION_MES_MAYOR)
                        );
                    }
                }
            }
            actor.attemptsTo(
                    Click.on(LBL_DIA.of(splitFecha.get("day").toString())),
                    Click.on(BTN_SELECCION_FECHA)
            );
        }

        String valorFechaSeleccionada = Attribute.of(TXT_FECHA).named("value").answeredBy(actor).toString();

        if (!valorFechaSeleccionada.equals(fechaIngresada)){
            LOGGER.error("Test fallido la fecha ingresada y seleccionada no coinciden.");
            throw new AssertionError("La fecha ingresada: " + fechaIngresada +
                    " no es la misma a la seleccionada: " + valorFechaSeleccionada);
        }
    }

    public static IngresarFecha diligenciarCampoFecha(Target TXT_FECHA, Target LBL_YEAR, Target LBL_YEAR_VALOR, Target LBL_MES,
                                                      Target LBL_SELECCION_MES_MENOR, Target LBL_SELECCION_MES_MAYOR,
                                                      Target LBL_DIA, Target BTN_SELECCION_FECHA, String fecha){
        return Tasks.instrumented(IngresarFecha.class, TXT_FECHA, LBL_YEAR, LBL_YEAR_VALOR, LBL_MES, LBL_SELECCION_MES_MENOR,
                LBL_SELECCION_MES_MAYOR, LBL_DIA, BTN_SELECCION_FECHA, fecha);
    }
}
