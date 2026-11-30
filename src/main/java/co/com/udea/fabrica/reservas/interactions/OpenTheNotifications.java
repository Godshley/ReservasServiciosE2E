package co.com.udea.fabrica.reservas.interactions;

import co.com.udea.fabrica.reservas.utils.MaximumWaitTime;
import co.com.udea.fabrica.reservas.utils.WaitLittleBitTime;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static co.com.udea.fabrica.reservas.userinterfaces.NavigationBar.PROVIDER_NOTIFICATIONS_LINK;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isClickable;

public class OpenTheNotifications implements Interaction {

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(PROVIDER_NOTIFICATIONS_LINK, isClickable()).forNoMoreThan(MaximumWaitTime.inSeconds()).seconds(),
                Click.on(PROVIDER_NOTIFICATIONS_LINK));
        WaitLittleBitTime.waitLittleBitTime();
    }

    public static OpenTheNotifications fromTheProviderMenu() {
        return Tasks.instrumented(OpenTheNotifications.class);
    }
}
