package co.com.udea.fabrica.reservas.interactions;

import co.com.udea.fabrica.reservas.models.ServiceOffer;
import co.com.udea.fabrica.reservas.utils.MaximumWaitTime;
import co.com.udea.fabrica.reservas.utils.WaitLittleBitTime;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static co.com.udea.fabrica.reservas.userinterfaces.NewServicePage.CREATE_SERVICE_BUTTON;
import static co.com.udea.fabrica.reservas.userinterfaces.ServicesPage.SERVICE_NAME_IN_TABLE;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class SaveTheService implements Interaction {

    private final ServiceOffer offer;

    public SaveTheService(ServiceOffer offer) {
        this.offer = offer;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(CREATE_SERVICE_BUTTON),
                WaitUntil.the(SERVICE_NAME_IN_TABLE.of(offer.getName()), isVisible())
                        .forNoMoreThan(MaximumWaitTime.inSeconds()).seconds());
        WaitLittleBitTime.waitLittleBitTime();
    }

    public static SaveTheService offer(ServiceOffer offer) {
        return Tasks.instrumented(SaveTheService.class, offer);
    }
}
