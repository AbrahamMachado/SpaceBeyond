package io.testim.demo.tasks;

import io.testim.demo.interactions.IngresarFecha;
import io.testim.demo.userinterface.InicioInterface;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Scroll;

public class FiltrarViajes implements Task {

    private final String fechaPartida;
    private final String fechaRegreso;
    private final Integer cantAdultos;
    private final Integer cantNinos;

    public FiltrarViajes(String fechaPartida, String fechaRegreso, Integer cantAdultos, Integer cantNinos) {
        this.fechaPartida = fechaPartida;
        this.fechaRegreso = fechaRegreso;
        this.cantAdultos = cantAdultos;
        this.cantNinos = cantNinos;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(InicioInterface.TXT_FECHA_PARTIDA),
                //Diligenciar fecha partida
                IngresarFecha.diligenciarCampoFecha(InicioInterface.TXT_FECHA_PARTIDA,
                        InicioInterface.LBL_YEAR,
                        InicioInterface.LBL_YEAR_VALOR,
                        InicioInterface.LBL_MES,
                        InicioInterface.LBL_SELECCION_MES_MENOR,
                        InicioInterface.LBL_SELECCION_MES_MAYOR,
                        InicioInterface.LBL_DIA,
                        InicioInterface.BTN_SELECCION_FECHA,
                        fechaPartida),
                Click.on(InicioInterface.TXT_FECHA_REGRESO),
                //Diligenciar fecha regreso
                IngresarFecha.diligenciarCampoFecha(InicioInterface.TXT_FECHA_REGRESO,
                        InicioInterface.LBL_YEAR,
                        InicioInterface.LBL_YEAR_VALOR,
                        InicioInterface.LBL_MES,
                        InicioInterface.LBL_SELECCION_MES_MENOR,
                        InicioInterface.LBL_SELECCION_MES_MAYOR,
                        InicioInterface.LBL_DIA,
                        InicioInterface.BTN_SELECCION_FECHA,
                        fechaRegreso),
                Click.on(InicioInterface.TXT_CANTIDAD_ADULTOS),
                Click.on(InicioInterface.LI_SELECCION_CANTIDAD_ADULTOS.of(cantAdultos.toString())),
                Click.on(InicioInterface.TXT_CANTIDAD_NINOS),
                Click.on(InicioInterface.LI_SELECCION_CANTIDAD_NINOS.of(cantNinos.toString())),
                Click.on(InicioInterface.BTN_BOTON_SELECCIONAR_DESTINO)
        );
    }

    public static FiltrarViajes filtrar(String fechaPartida, String fechaRegreso,
                                        Integer cantAdultos, Integer cantNinos) {
        return Tasks.instrumented(FiltrarViajes.class, fechaPartida, fechaRegreso, cantAdultos, cantNinos);
    }
}
