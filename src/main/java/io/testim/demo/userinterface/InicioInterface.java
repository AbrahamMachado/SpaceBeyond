package io.testim.demo.userinterface;

import net.serenitybdd.screenplay.targets.Target;

public class InicioInterface {
    public static final Target TXT_FECHA_PARTIDA = Target.the("Fecha de partida pasajero")
            .locatedBy("(//div[@data-react-toolbox='date-picker']//div//input)[1]");
    public static final Target TXT_FECHA_REGRESO = Target.the("Fecha de regreso pasajero")
            .locatedBy("(//div[@data-react-toolbox='date-picker']//div//input)[2]");
    public static final Target TXT_CANTIDAD_ADULTOS = Target.the("Campo cantidad de adultos")
            .locatedBy("//input[@value='Adults (18+)']");
    public static final Target TXT_CANTIDAD_NINOS = Target.the("Campo cantidad de ninos")
            .locatedBy("//input[@value='Children (0-7)']");
    public static final Target BTN_BOTON_SELECCIONAR_DESTINO = Target.the("Boton consultar destinos")
            .locatedBy("//button[contains(text(),'Select Destination')]");
    public static final Target BTN_BOTON_LOAD_MORE = Target.the("Boton cargar mas destinos")
            .locatedBy("//button[contains(text(),'Load more')]");

    public static final Target LBL_YEAR = Target.the("campo seleccion año")
            .locatedBy("//span[@id='years']");
    public static final Target LBL_YEAR_VALOR = Target.the("campo seleccion el valor del año")
            .locatedBy("//ul[@data-react-toolbox='years']//li[@id='{0}']");

    public static final Target LBL_MES = Target.the("campo validar mes")
            .locatedBy("//div[@data-react-toolbox='month']//span[@class='theme__title___2Ue3-']");
    public static final Target LBL_SELECCION_MES_MENOR = Target.the("Correr entre meses menores")
            .locatedBy("//button[@id='left']");
    public static final Target LBL_SELECCION_MES_MAYOR = Target.the("Correr entre meses mayores")
            .locatedBy("//button[@id='right']");

    public static final Target LBL_DIA = Target.the("campo seleccion dia")
            .locatedBy("//div[@data-react-toolbox='day']//span[contains(text(),'{0}')]");

    public static final Target BTN_SELECCION_FECHA = Target.the("Boton de seleccion de fecha")
            .locatedBy("//button[text()='Ok']");

    public static final Target LI_SELECCION_CANTIDAD_ADULTOS = Target.the("seleccionar cantidad de adultos")
            .locatedBy("(//ul[contains(@class,'WhiteDropDown__values')]//li[normalize-space()='{0}'])[1]");
    public static final Target LI_SELECCION_CANTIDAD_NINOS = Target.the("seleccionar cantidad de ninos")
            .locatedBy("(//ul[contains(@class,'WhiteDropDown__values')]//li[normalize-space()='{0}'])[2]");

    public static final Target TXT_FILTRO_PRECIO = Target.the("Campo para filtrar el precio")
            .locatedBy("//div[@data-react-toolbox='slider']//input");

    public static final Target CRD_CARD_DESTINO = Target.the("Carta del destino deseado")
            .locatedBy("//div[@data-react-toolbox='card'][.//div[contains(@class,'cardTitle') and contains(.,'{0}')]]//button[@data-react-toolbox='button' and normalize-space()='Book']");

    public static final Target CRD_CARD_PRECIO_DESTINO = Target.the("Carta del destino deseado")
            .locatedBy("//div[@data-react-toolbox='card'][.//div[contains(@class,'cardTitle') and contains(.,'{0}')]]//span[contains(@class,'GalleryItem__price-tag')]");

    public static final Target CRD_CARD_NOMBRE_DESTINO = Target.the("Carta del destino deseado")
            .locatedBy("//div[@data-react-toolbox='card'][.//div[contains(@class,'cardTitle') and contains(.,'{0}')]]//h5");

    public static final Target LBL_FILTRO_APLICADO = Target.the("Etiqueta de filtro aplicado")
            .locatedBy("//h3[@class='Gallery__headline-2___3amRj']");

    public static final Target LBL_PRECIO_TOTAL = Target.the("Etiqueta de filtro aplicado")
            .locatedBy("//strong[@class='OrderSummary__headline-1___1lzsL']");

    public static final Target TXT_DESTINOS = Target.the("Campo filtro por destino")
            .locatedBy("//input[@value='Launch']");

    public static final Target LI_DESTINOS = Target.the("Lista de destino para filtrar")
            .locatedBy("//div[contains(@class,'theme__active___')]//ul[contains(@class,'theme__values___')]//li[not(contains(@class,'theme__selected___'))]");
}
