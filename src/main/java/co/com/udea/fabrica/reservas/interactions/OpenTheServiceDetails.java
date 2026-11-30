package co.com.udea.fabrica.reservas.interactions;

import co.com.udea.fabrica.reservas.utils.MaximumWaitTime;
import co.com.udea.fabrica.reservas.utils.WaitLittleBitTime;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static co.com.udea.fabrica.reservas.userinterfaces.CatalogPage.BOOKING_DATE_INPUT;
import static co.com.udea.fabrica.reservas.userinterfaces.CatalogPage.SERVICE_CARD;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isClickable;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class OpenTheServiceDetails implements Interaction {

    private final String serviceName;

    public OpenTheServiceDetails(String serviceName) {
        this.serviceName = serviceName;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(SERVICE_CARD.of(serviceName), isClickable())
                        .forNoMoreThan(MaximumWaitTime.inSeconds()).seconds(),
                Click.on(SERVICE_CARD.of(serviceName)),
                WaitUntil.the(BOOKING_DATE_INPUT, isVisible()).forNoMoreThan(MaximumWaitTime.inSeconds()).seconds());
        WaitLittleBitTime.waitLittleBitTime();
    }

    public static OpenTheServiceDetails of(String serviceName) {
        return Tasks.instrumented(OpenTheServiceDetails.class, serviceName);
    }
}
