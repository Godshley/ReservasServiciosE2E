package co.com.udea.fabrica.reservas.interactions;

import co.com.udea.fabrica.reservas.utils.MaximumWaitTime;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static co.com.udea.fabrica.reservas.userinterfaces.AgendaPage.CONFIRM_RESERVATION_BUTTON;
import static co.com.udea.fabrica.reservas.userinterfaces.AgendaPage.STATUS_CHANGE_MESSAGE;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isClickable;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class ClickTheConfirmButton implements Interaction {

    private final String serviceName;

    public ClickTheConfirmButton(String serviceName) {
        this.serviceName = serviceName;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(CONFIRM_RESERVATION_BUTTON.of(serviceName), isClickable())
                        .forNoMoreThan(MaximumWaitTime.inSeconds()).seconds(),
                Click.on(CONFIRM_RESERVATION_BUTTON.of(serviceName)),
                WaitUntil.the(STATUS_CHANGE_MESSAGE, isVisible()).forNoMoreThan(MaximumWaitTime.inSeconds()).seconds());
    }

    public static ClickTheConfirmButton ofTheReservationOf(String serviceName) {
        return Tasks.instrumented(ClickTheConfirmButton.class, serviceName);
    }
}
