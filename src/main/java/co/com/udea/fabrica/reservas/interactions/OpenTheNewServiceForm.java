package co.com.udea.fabrica.reservas.interactions;

import co.com.udea.fabrica.reservas.utils.MaximumWaitTime;
import co.com.udea.fabrica.reservas.utils.WaitLittleBitTime;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static co.com.udea.fabrica.reservas.userinterfaces.NewServicePage.RESOURCE_OPTION;
import static co.com.udea.fabrica.reservas.userinterfaces.NewServicePage.SERVICE_NAME_INPUT;
import static co.com.udea.fabrica.reservas.userinterfaces.ServicesPage.NEW_SERVICE_LINK;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isClickable;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isPresent;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class OpenTheNewServiceForm implements Interaction {

    private static final String RESOURCES_LOADED_OPTION = "Select a resource";

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(NEW_SERVICE_LINK, isClickable()).forNoMoreThan(MaximumWaitTime.inSeconds()).seconds(),
                Click.on(NEW_SERVICE_LINK),
                WaitUntil.the(SERVICE_NAME_INPUT, isVisible()).forNoMoreThan(MaximumWaitTime.inSeconds()).seconds(),
                WaitUntil.the(RESOURCE_OPTION.of(RESOURCES_LOADED_OPTION), isPresent())
                        .forNoMoreThan(MaximumWaitTime.inSeconds()).seconds());
        WaitLittleBitTime.waitLittleBitTime();
    }

    public static OpenTheNewServiceForm fromTheServicesPage() {
        return Tasks.instrumented(OpenTheNewServiceForm.class);
    }
}
