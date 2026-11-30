package co.com.udea.fabrica.reservas.runners.e2e;

import io.cucumber.junit.CucumberOptions;
import net.serenitybdd.cucumber.CucumberWithSerenity;
import org.junit.runner.RunWith;

@RunWith(CucumberWithSerenity.class)
@CucumberOptions(
        features = "src/test/resources/features/e2e/service_reservation.feature",
        glue = "co.com.udea.fabrica.reservas.stepdefinitions",
        snippets = CucumberOptions.SnippetType.CAMELCASE
)
public class ServiceReservationRunner {}
