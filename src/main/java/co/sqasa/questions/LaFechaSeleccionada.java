package co.sqasa.questions;

import co.sqasa.userinterfaces.DatepickerPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class LaFechaSeleccionada implements Question<Boolean> {

    private final String diaEsperado;

    public LaFechaSeleccionada(String diaEsperado) {
        this.diaEsperado = diaEsperado;
    }

    @Override
    public Boolean answeredBy(Actor actor) {
        WebDriver driver = BrowseTheWeb.as(actor).getDriver();
        WebElement iframe = driver.findElement(By.cssSelector(DatepickerPage.IFRAME.getCssOrXPathSelector()));
        driver.switchTo().frame(iframe);

        String valor = driver.findElement(By.cssSelector(DatepickerPage.INPUT_FECHA.getCssOrXPathSelector())).getAttribute("value");

        driver.switchTo().defaultContent();
        return valor.contains(diaEsperado);
    }

    public static LaFechaSeleccionada es(String dia) {
        return new LaFechaSeleccionada(dia);
    }
}