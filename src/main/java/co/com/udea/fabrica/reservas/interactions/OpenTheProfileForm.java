package co.com.udea.fabrica.reservas.interactions;

import co.com.udea.fabrica.reservas.utils.MaximumWaitTime;
import co.com.udea.fabrica.reservas.utils.WaitLittleBitTime;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.waits.WaitUntil;
import org.openqa.selenium.WebDriver;

import java.net.URI;

import static co.com.udea.fabrica.reservas.userinterfaces.OnboardingPage.PROVIDER_TYPE_SELECT;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

/**
 * Abre el formulario de perfil del proveedor (HU-02) de forma explicita.
 * No depende de que el login redirija al onboarding: la plataforma solo redirige
 * cuando el perfil esta incompleto, y la pagina /dashboard/onboarding tambien
 * permite editar un perfil ya completo.
 */
public class OpenTheProfileForm implements Interaction {

    private static final String ONBOARDING_PATH = "/dashboard/onboarding";

    @Override
    public <T extends Actor> void performAs(T actor) {
        WebDriver driver = BrowseTheWeb.as(actor).getDriver();
        URI current = URI.create(driver.getCurrentUrl());
        String origin = current.getScheme() + "://" + current.getAuthority();
        if (!current.getPath().startsWith(ONBOARDING_PATH)) {
            driver.navigate().to(origin + ONBOARDING_PATH);
        }
        actor.attemptsTo(
                WaitUntil.the(PROVIDER_TYPE_SELECT, isVisible()).forNoMoreThan(MaximumWaitTime.inSeconds()).seconds());
        WaitLittleBitTime.waitLittleBitTime();
    }

    public static OpenTheProfileForm ofTheProvider() {
        return Tasks.instrumented(OpenTheProfileForm.class);
    }
}