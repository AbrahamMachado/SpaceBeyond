package io.testim.demo.userinterface;

import net.serenitybdd.screenplay.targets.Target;

public class CheckoutInterface {
    public static final Target TXT_NOMBRE = Target.the("Campo para diligenciar nombre")
            .locatedBy("//span[contains(text(),'Name')]/preceding::input[1]");
    public static final Target TXT_CORREO = Target.the("Campo para diligenciar correo")
            .locatedBy("//span[contains(text(),'Email Address')]/preceding::input[1]");
    public static final Target TXT_NUMERO_SEGURIDAD_SOCIAL = Target.the("Campo para diligenciar seguridad social")
            .locatedBy("//span[contains(text(),'Social Security Number')]/preceding::input[1]");
    public static final Target TXT_TELEFONO = Target.the("Campo para diligenciar telefono")
            .locatedBy("//span[contains(text(),'Phone Number')]/preceding::input[1]");
    public static final Target TXT_CUPON = Target.the("Campo para diligenciar codigo de cupon")
            .locatedBy("//span[contains(text(),'I have a promo code')]/preceding::input[1]");
    public static final Target CHECK_TERMINOS_CONDICIONES = Target.the("Check para terminos y condiciones")
            .locatedBy("//span[contains(text(),'I agree to the terms and conditions')]");
    public static final Target INPUT_UPLOAD = Target.the("Input para subir el archivo")
            .locatedBy("//input[@type='file']");
    public static final Target BTN_APLICAR_CUPON = Target.the("Boton para aplicar el cupon")
            .locatedBy("//button[contains(text(),'Apply')]");
    public static final Target BTN_PAGAR = Target.the("Boton para completar el pago")
            .locatedBy("//button[contains(text(),'Pay now')]");
}
