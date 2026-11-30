package co.com.udea.fabrica.reservas.interactions;

import co.com.udea.fabrica.reservas.utils.MaximumWaitTime;
import co.com.udea.fabrica.reservas.utils.WaitLittleBitTime;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static co.com.udea.fabrica.reservas.userinterfaces.NavigationBar.PROVIDER_SERVICES_LINK;
import static co.com.udea.fabrica.reservas.userinterfaces.ServicesPage.NEW_CATEGORY_BUTTON;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isClickable;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class OpenTheServicesPage implements Interaction {

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(PROVIDER_SERVICES_LINK, isClickable()).forNoMoreThan(MaximumWaitTime.inSeconds()).seconds(),
                Click.on(PROVIDER_SERVICES_LINK),
                WaitUntil.the(NEW_CATEGORY_BUTTON, isVisible()).forNoMoreThan(MaximumWaitTime.inSeconds()).seconds());
        WaitLittleBitTime.waitLittleBitTime();
    }

    public static OpenTheServicesPage fromTheProviderMenu() {
        return Tasks.instrumented(OpenTheServicesPage.class);
    }
}
