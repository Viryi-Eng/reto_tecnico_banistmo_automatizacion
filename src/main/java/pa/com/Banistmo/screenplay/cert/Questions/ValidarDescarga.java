package pa.com.Banistmo.screenplay.cert.Questions;


import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;
import pa.com.Banistmo.screenplay.cert.Userinterface.MenuCorporativa;


public class ValidarDescarga implements Question<String> {

    public static ValidarDescarga Visible(){

        return new ValidarDescarga();

    }

    @Override
    public String answeredBy(Actor actor) {

        System.out.println("Menu Elements: "+actor.asksFor(Text.of(MenuCorporativa.Elements_Menu)));
        return actor.asksFor(Text.of(MenuCorporativa.BOTON_CORPORATIVA));
    }
}
