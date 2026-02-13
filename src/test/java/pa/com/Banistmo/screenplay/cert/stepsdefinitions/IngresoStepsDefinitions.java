package pa.com.Banistmo.screenplay.cert.stepsdefinitions;

import io.cucumber.java.Before;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import net.serenitybdd.annotations.Managed;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import org.hamcrest.Matchers;
import org.openqa.selenium.WebDriver;
import pa.com.Banistmo.screenplay.cert.Questions.ValidarDescarga;
import pa.com.Banistmo.screenplay.cert.Tasks.AbrirPagina;
import pa.com.Banistmo.screenplay.cert.Tasks.PagCorporativa;


import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;

public class IngresoStepsDefinitions {
    @Managed
    WebDriver driver;
    Actor tester = Actor.named("Usuario");

    @Before
    public void setUp() {
        OnStage.setTheStage(new OnlineCast());
        OnStage.theActor("actor");
    }
    @Dado("que el usuario ingresa a la página bancolombia")
    public void queElUsuarioIngresaALaPáginaBancolombia() {
        tester.can(BrowseTheWeb.with(driver));
        tester.wasAbleTo(AbrirPagina.pagina());

    }
    @Cuando("ingresa a la sección corporativa luego en la sección capital inteligente y selecciona la opcion actualidad económica")
    public void ingresaALaSecciónCorporativaLuegoEnLaSecciónCapitalInteligenteYSeleccionaLaOpcionActualidadEconómica() {

        OnStage.theActorInTheSpotlight().attemptsTo(PagCorporativa.clickopcion());

    }
    @Entonces("debe ver la lista de la información actualizada y validar archivo descargado.")
    public void debeVerLaListaDeLaInformaciónActualizadaYValidarArchivoDescargado() {

        OnStage.theActorInTheSpotlight().should(seeThat(ValidarDescarga.Visible(), Matchers.is("Guía Bancolombia: proyecciones para tomar decisiones informadas")));

    }
}
