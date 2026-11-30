package co.com.udea.fabrica.reservas.interactions;

import co.com.udea.fabrica.reservas.utils.MaximumWaitTime;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static co.com.udea.fabrica.reservas.userinterfaces.CatalogPage.BOOKING_SUCCESS_MESSAGE;
import static co.com.udea.fabrica.reservas.userinterfaces.CatalogPage.CONFIRM_BOOKING_BUTTON;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

/**
 * There is no pause after the click: the page closes the booking panel about two seconds
 * after showing the success message, so the next step must continue right away.
 */
public class ConfirmTheBooking implements Interaction {

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(CONFIRM_BOOKING_BUTTON),
                WaitUntil.the(BOOKING_SUCCESS_MESSAGE, isVisible()).forNoMoreThan(MaximumWaitTime.inSeconds()).seconds());
    }

    public static ConfirmTheBooking inThePanel() {
        return Tasks.instrumented(ConfirmTheBooking.class);
    }
}
