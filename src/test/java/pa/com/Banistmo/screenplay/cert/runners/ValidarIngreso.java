package pa.com.Banistmo.screenplay.cert.runners;

import io.cucumber.junit.CucumberOptions;
import net.serenitybdd.cucumber.CucumberWithSerenity;
import org.junit.runner.RunWith;

@RunWith(CucumberWithSerenity.class)
@CucumberOptions(
        features = {"src\\test\\resources\\feature\\validar.feature"},
        glue = "pa.com.Banistmo.screenplay.cert.stepsdefinitions",
        snippets = CucumberOptions.SnippetType.CAMELCASE,
        tags = "@UserHistory=mitest123"
)
public class ValidarIngreso {
}
