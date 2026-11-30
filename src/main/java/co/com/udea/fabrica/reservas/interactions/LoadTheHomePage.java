package co.com.udea.fabrica.reservas.interactions;

import co.com.udea.fabrica.reservas.utils.MaximumWaitTime;
import co.com.udea.fabrica.reservas.utils.WaitLittleBitTime;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Open;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static co.com.udea.fabrica.reservas.userinterfaces.NavigationBar.GUEST_MENU;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class LoadTheHomePage implements Interaction {

    private static final String PLATFORM_URL_PROPERTY = "pages.reservationsPlatformUrl";

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Open.browserOn().thePageNamed(PLATFORM_URL_PROPERTY),
                WaitUntil.the(GUEST_MENU, isVisible()).forNoMoreThan(MaximumWaitTime.inSeconds()).seconds());
        WaitLittleBitTime.waitLittleBitTime();
    }

    public static LoadTheHomePage ofThePlatform() {
        return Tasks.instrumented(LoadTheHomePage.class);
    }
}
