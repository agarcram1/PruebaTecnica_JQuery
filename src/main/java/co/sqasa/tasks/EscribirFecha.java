package co.sqasa.tasks;

        import co.sqasa.userinterfaces.DatepickerPage;
        import net.serenitybdd.screenplay.Actor;
        import net.serenitybdd.screenplay.Task;
        import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
        import org.openqa.selenium.By;
        import org.openqa.selenium.WebDriver;
        import org.openqa.selenium.WebElement;

        public class EscribirFecha implements Task {

            @Override
            public <T extends Actor> void performAs(T actor) {
                WebDriver driver = BrowseTheWeb.as(actor).getDriver();
                WebElement iframe = driver.findElement(By.cssSelector(DatepickerPage.IFRAME.getCssOrXPathSelector()));
                driver.switchTo().frame(iframe);

                WebElement campoFecha = driver.findElement(
                    By.cssSelector(DatepickerPage.INPUT_FECHA.getCssOrXPathSelector())
                );
                campoFecha.clear();
                campoFecha.sendKeys("08/01/2025");

                driver.switchTo().defaultContent();
            }

            public static EscribirFecha enCampoBloqueado() {
                return new EscribirFecha();
            }
        }