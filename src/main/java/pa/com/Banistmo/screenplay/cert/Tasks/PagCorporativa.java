package pa.com.Banistmo.screenplay.cert.Tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.JavaScriptClick;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pa.com.Banistmo.screenplay.cert.Userinterface.MenuCorporativa;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isCurrentlyVisible;

public class PagCorporativa implements Task {

    public  static PagCorporativa clickopcion () {
        return Tasks.instrumented(PagCorporativa.class);
    }

    @Override
    public <T extends Actor> void performAs(T Actor) {

        Actor.attemptsTo(
                JavaScriptClick.on(MenuCorporativa.BOTON_CORPORATIVA),

                WaitUntil.the(MenuCorporativa.BOTON_CAPITAL, isCurrentlyVisible()).forNoMoreThan(45).seconds(),
                JavaScriptClick.on(MenuCorporativa.BOTON_CAPITAL)
        );

    }
}