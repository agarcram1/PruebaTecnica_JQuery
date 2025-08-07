package co.sqasa.questions;

import co.sqasa.userinterfaces.DatepickerPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class LaEdicionManual implements Question<Boolean> {

    @Override
    public Boolean answeredBy(Actor actor) {
        WebDriver driver = BrowseTheWeb.as(actor).getDriver();
        WebElement iframe = driver.findElement(By.cssSelector(DatepickerPage.IFRAME.getCssOrXPathSelector()));
        driver.switchTo().frame(iframe);

        WebElement campo = driver.findElement(By.cssSelector(DatepickerPage.INPUT_FECHA.getCssOrXPathSelector()));
        boolean readonly = campo.getAttribute("readonly") != null;

        driver.switchTo().defaultContent();
        return readonly;
    }

    public static LaEdicionManual noEsEditable() {
        return new LaEdicionManual();
    }
}