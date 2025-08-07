package co.sqasa.tasks;

import co.sqasa.userinterfaces.DatepickerPage;
import net.serenitybdd.core.steps.Instrumented;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;

public class SeleccionarFecha implements Task {

    private final int dia;
    private final boolean siguienteMes;

    public SeleccionarFecha(int dia, boolean siguienteMes) {
        this.dia = dia;
        this.siguienteMes = siguienteMes;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        WebDriver driver = BrowseTheWeb.as(actor).getDriver();

        WebElement iframe = driver.findElement(By.cssSelector(".demo-frame"));
        driver.switchTo().frame(iframe);

        actor.attemptsTo(
                Click.on(DatepickerPage.INPUT_FECHA)
        );

        if (siguienteMes) {
            actor.attemptsTo(Click.on(DatepickerPage.BOTON_SIGUIENTE_MES));
        }

        actor.attemptsTo(Click.on(DatepickerPage.diaCalendario(dia)));

        driver.switchTo().defaultContent();
    }

}
