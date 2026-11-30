package co.com.udea.fabrica.reservas.interactions;

import co.com.udea.fabrica.reservas.utils.MaximumWaitTime;
import co.com.udea.fabrica.reservas.utils.WaitLittleBitTime;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static co.com.udea.fabrica.reservas.userinterfaces.NavigationBar.GUEST_MENU;
import static co.com.udea.fabrica.reservas.userinterfaces.NavigationBar.LOGOUT_BUTTON;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isClickable;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class EndTheSession implements Interaction {

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(LOGOUT_BUTTON, isClickable()).forNoMoreThan(MaximumWaitTime.inSeconds()).seconds(),
                Click.on(LOGOUT_BUTTON),
                WaitUntil.the(GUEST_MENU, isVisible()).forNoMoreThan(MaximumWaitTime.inSeconds()).seconds());
        WaitLittleBitTime.waitLittleBitTime();
    }

    public static EndTheSession fromTheNavigationMenu() {
        return Tasks.instrumented(EndTheSession.class);
    }
}
