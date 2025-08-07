package co.sqasa.tasks;

import net.serenitybdd.core.steps.Instrumented;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Open;

public class AbrirPagina implements Task {

    private static final String URL = "https://jqueryui.com/datepicker/";

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(Open.url(URL));
    }

    public static AbrirPagina datepicker() {
        return Instrumented.instanceOf(AbrirPagina.class).newInstance();
    }
}
