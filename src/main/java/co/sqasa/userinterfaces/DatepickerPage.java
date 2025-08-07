package co.sqasa.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;

public class DatepickerPage {
    public static final Target IFRAME = Target.the("iframe del datepicker")
            .locatedBy(".demo-frame");
    public static final Target INPUT_FECHA = Target.the("campo de fecha")
            .locatedBy("#datepicker");
    public static final Target BOTON_SIGUIENTE_MES = Target.the("botón siguiente mes")
            .locatedBy(".ui-datepicker-next");
    public static Target diaCalendario(int dia) {
        return Target.the("día " + dia + " del calendario")
                .locatedBy("//a[text()='" + dia + "']");
    }
}