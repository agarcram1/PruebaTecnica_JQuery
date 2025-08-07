package co.sqasa.tasks;

import co.sqasa.userinterfaces.DatepickerPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class SeleccionarDiaEnCalendario implements Task {

    private final int dia;
    private final boolean proximoMes;

    public SeleccionarDiaEnCalendario(int dia, boolean proximoMes) {
        this.dia = dia;
        this.proximoMes = proximoMes;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        WebDriver driver = BrowseTheWeb.as(actor).getDriver();

        WebElement iframe = driver.findElement(By.cssSelector(".demo-frame"));
        driver.switchTo().frame(iframe);

        driver.findElement(By.cssSelector(DatepickerPage.INPUT_FECHA.getCssOrXPathSelector())).click();

        if (proximoMes) {
            driver.findElement(By.cssSelector(DatepickerPage.BOTON_SIGUIENTE_MES.getCssOrXPathSelector())).click();
        }

        String diaSelector = String.format("//a[text()='%d']", dia);
        driver.findElement(By.xpath(diaSelector)).click();

        driver.switchTo().defaultContent();
    }

    public static SeleccionarDiaEnCalendario delMesActual(int dia) {
        return new SeleccionarDiaEnCalendario(dia, false);
    }

    public static SeleccionarDiaEnCalendario delProximoMes(int dia) {
        return new SeleccionarDiaEnCalendario(dia, true);
    }
}