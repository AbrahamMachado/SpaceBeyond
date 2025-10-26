package io.testim.demo.stepsdefinitions;

import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.testim.demo.interactions.ClickElemento;
import io.testim.demo.questions.MensajeMostrado;
import io.testim.demo.tasks.DiligenciarFormulario;
import io.testim.demo.tasks.FiltrarDestinos;
import io.testim.demo.tasks.FiltrarPrecio;
import io.testim.demo.tasks.FiltrarViajes;
import io.testim.demo.tasks.SeleccionarDestino;
import io.testim.demo.userinterface.InicioInterface;
import net.serenitybdd.screenplay.GivenWhenThen;
import net.serenitybdd.screenplay.actors.OnStage;
import org.junit.Assert;

import static io.testim.demo.utils.DateUtils.calcularPrecioTotal;
import static org.hamcrest.Matchers.equalTo;
import static io.testim.demo.utils.DateUtils.formatearRangoFechas;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class SpaceBeyondStepDefinitions {

    @When("el usuario ingresa los datos del viaje con fecha de partida {string}, fecha de regreso {string}, {int} adultos y {int} ninos")
    public void elUsuarioIngresaLosDatosDelViajeConFechaDePartidaFechaDeRegresoAdultosYNinos(
            String fechaPartida, String fechaRegreso, Integer cantAdultos, Integer cantNinos) {
        Integer cantPasajeros = cantAdultos + cantNinos;
        String fechasFiltro = formatearRangoFechas(fechaPartida, fechaRegreso);
        OnStage.theActorInTheSpotlight().remember("cantPasajeros", cantPasajeros);
        OnStage.theActorInTheSpotlight().remember("fechasFiltro", fechasFiltro);
        theActorInTheSpotlight().attemptsTo(
                FiltrarViajes.filtrar(fechaPartida, fechaRegreso, cantAdultos, cantNinos)
        );
    }

    @When("el usuario carga mas viajes")
    public void elUsuarioCargaMasViajes() {
        theActorInTheSpotlight().attemptsTo(
                ClickElemento.en(InicioInterface.BTN_BOTON_LOAD_MORE)
        );
    }

    @When("el usuario selecciona el destino {string} con el precio maximo {string}")
    public void elUsuarioSeleccionaElDestinoConElPrecioMaximo(String destino, String precioMax) {
        theActorInTheSpotlight().attemptsTo(
                FiltrarPrecio.enElCampoFiltroDePrecio(precioMax),
                SeleccionarDestino.seleccionarCard(destino)
        );
    }

    @When("completa la informacion de pago requerida con nombre {string}, correo {string}, numero de seguridad social {string}, telefono {string}, codigo promocional {string} y carga el archivo {string}")
    public void completaLaInformacionDePagoRequeridaConNombreCorreoNumeroDeSeguridadSocialTelefonoCodigoPromocionalYCargaElArchivo(String nombre, String correo, String seguridadSocial, String telefono, String codigoPromocional, String archivo) {
        String pathArchivo = "src/test/resources/files/" + archivo;
        theActorInTheSpotlight().attemptsTo(
                DiligenciarFormulario.diligenciarFormulario(nombre, correo, seguridadSocial, telefono, codigoPromocional, pathArchivo)
        );
    }
    @When("el usuario aplica el filtro por el destino deseado")
    public void elUsuarioAplicaElFiltroPorElDestinoDeseado() {
        theActorInTheSpotlight().attemptsTo(
                FiltrarDestinos.porCampo()
        );
    }
    @Then("el sistema muestra correctamente el filtro aplicado por destino")
    public void elSistemaMuestraCorrectamenteElFiltroAplicadoPorDestino() {
        String destinoSeleccionado = OnStage.theActorInTheSpotlight().recall("destinoSeleccionado");
        OnStage.theActorInTheSpotlight().should(
                GivenWhenThen.seeThat(
                        MensajeMostrado.enPantalla(InicioInterface.CRD_CARD_NOMBRE_DESTINO.of(destinoSeleccionado)),
                        equalTo(destinoSeleccionado)
                )
        );
    }

    @Then("el sistema muestra el mensaje {string}")
    public void elSistemaMuestraElMensaje(String mensaje) {
        Assert.assertEquals(mensaje, "Destination Booked");
    }

    @Then("el sistema muestra la cantidad de viajeros y fechas correspondiente")
    public void elSistemaMuestraLaCantidadDeViajerosYFechasCorrespondiente() {
        Integer cantPasajeros = OnStage.theActorInTheSpotlight().recall("cantPasajeros");
        String fechasFiltro = OnStage.theActorInTheSpotlight().recall("fechasFiltro");
        String filtroAplicado = "";
        if (cantPasajeros > 1) {
            filtroAplicado = cantPasajeros + " travelers, " + fechasFiltro;
        }else {
            filtroAplicado = cantPasajeros + " traveler, " + fechasFiltro;
        }
        OnStage.theActorInTheSpotlight().should(
                GivenWhenThen.seeThat(
                        MensajeMostrado.enPantalla(InicioInterface.LBL_FILTRO_APLICADO),
                        equalTo(filtroAplicado)
                )
        );
    }

    @Then("el sistema muestra el precio total para el destino seleccionado correctamente sin descuentos")
    public void elSistemaMuestraElPrecioTotalParaElDestinoSeleccionadoCorrectamenteSinDescuentos() {
        String precioCorrecto = calcularPrecioTotal(OnStage.theActorInTheSpotlight().recall("cantPasajeros"),
                OnStage.theActorInTheSpotlight().recall("precioDestino"));
        OnStage.theActorInTheSpotlight().should(
                GivenWhenThen.seeThat(
                        MensajeMostrado.enPantalla(InicioInterface.LBL_PRECIO_TOTAL),
                        equalTo(precioCorrecto)
                )
        );
    }
}
