package pa.com.Banistmo.screenplay.cert.Userinterface;

import net.serenitybdd.screenplay.targets.Target;

public class MenuCorporativa {

    public static final Target BOTON_CORPORATIVA = Target.the("Corporativa Link")
            .locatedBy("//a[contains(@class, 'header-top_link empresas')]");

    public static final Target BOTON_CAPITAL = Target.the("Corporativa Link")
            .locatedBy("//a[contains(@class, 'header-menu_link')]");
}
