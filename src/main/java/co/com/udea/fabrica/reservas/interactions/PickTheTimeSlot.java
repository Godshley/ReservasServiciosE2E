package co.com.udea.fabrica.reservas.interactions;

import co.com.udea.fabrica.reservas.utils.MaximumWaitTime;
import co.com.udea.fabrica.reservas.utils.WaitLittleBitTime;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static co.com.udea.fabrica.reservas.userinterfaces.CatalogPage.AVAILABLE_TIME_SLOT;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isClickable;

public class PickTheTimeSlot implements Interaction {

    private final String startTime;

    public PickTheTimeSlot(String startTime) {
        this.startTime = startTime;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(AVAILABLE_TIME_SLOT.of(startTime), isClickable())
                        .forNoMoreThan(MaximumWaitTime.inSeconds()).seconds(),
                Click.on(AVAILABLE_TIME_SLOT.of(startTime)));
        WaitLittleBitTime.waitLittleBitTime();
    }

    public static PickTheTimeSlot startingAt(String startTime) {
        return Tasks.instrumented(PickTheTimeSlot.class, startTime);
    }
}
