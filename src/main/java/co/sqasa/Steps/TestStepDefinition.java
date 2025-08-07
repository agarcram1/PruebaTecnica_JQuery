package co.sqasa.Steps;

import co.sqasa.tasks.SeleccionarDiaEnCalendario;
import co.sqasa.tasks.AbrirPagina;
import co.sqasa.tasks.EscribirFecha;
import co.sqasa.questions.LaEdicionManual;
import co.sqasa.questions.LaFechaSeleccionada;
import cucumber.api.java.es.Cuando;
import cucumber.api.java.es.Dado;
import cucumber.api.java.es.Entonces;
import net.serenitybdd.screenplay.actors.OnStage;
import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.is;

public class TestStepDefinition {

    @Dado("^que el usuario abre la página del Datepicker$")
    public void queElUsuarioAbreLaPáginaDelDatepicker() {
        OnStage.setTheStage(new net.serenitybdd.screenplay.actors.OnlineCast());
        OnStage.theActorCalled("Alexis Garcia").attemptsTo(
            AbrirPagina.datepicker()
        );
    }

    @Cuando("^selecciona el día (\\d+) del mes actual$")
    public void seleccionaElDíaDelMesActual(int dia) {
        OnStage.theActorInTheSpotlight().attemptsTo(
            SeleccionarDiaEnCalendario.delMesActual(dia)
        );
    }

    @Entonces("^debería ver la fecha seleccionada como el día (\\d+) del mes actual$")
    public void deberíaVerLaFechaSeleccionadaComoElDíaDelMesActual(int dia) {
        OnStage.theActorInTheSpotlight().should(
            seeThat(LaFechaSeleccionada.es(String.valueOf(dia)), is(true))
        );
    }

    @Cuando("^selecciona el día (\\d+) del próximo mes$")
    public void seleccionaElDíaDelPróximoMes(int dia) {
        OnStage.theActorInTheSpotlight().attemptsTo(
            SeleccionarDiaEnCalendario.delProximoMes(dia)
        );
    }

    @Entonces("^debería ver la fecha seleccionada como el día (\\d+) del próximo mes$")
    public void deberíaVerLaFechaSeleccionadaComoElDíaDelPróximoMes(int dia) {
        OnStage.theActorInTheSpotlight().should(
            seeThat(LaFechaSeleccionada.es(String.valueOf(dia)), is(true))
        );
    }

    @Cuando("^intenta escribir una fecha manualmente$")
    public void intentaEscribirUnaFechaManualmente() {
        OnStage.theActorInTheSpotlight().attemptsTo(
            EscribirFecha.enCampoBloqueado()
        );
    }

    @Entonces("^no debería poder modificar el campo manualmente$")
    public void noDeberíaPoderModificarElCampoManualmente() {
        OnStage.theActorInTheSpotlight().should(
            seeThat(LaEdicionManual.noEsEditable(), is(true))
        );
    }
}