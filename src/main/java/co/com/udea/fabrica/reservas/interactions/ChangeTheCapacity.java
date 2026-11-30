package co.com.udea.fabrica.reservas.interactions;

import co.com.udea.fabrica.reservas.utils.MaximumWaitTime;
import co.com.udea.fabrica.reservas.utils.WaitLittleBitTime;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static co.com.udea.fabrica.reservas.userinterfaces.ServicesPage.CAPACITY_INPUT;
import static co.com.udea.fabrica.reservas.userinterfaces.ServicesPage.CAPACITY_SAVE_BUTTON;
import static co.com.udea.fabrica.reservas.userinterfaces.ServicesPage.PAGE_MESSAGE;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class ChangeTheCapacity implements Interaction {

    private final String serviceName;
    private final String capacity;

    public ChangeTheCapacity(String serviceName, String capacity) {
        this.serviceName = serviceName;
        this.capacity = capacity;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(CAPACITY_INPUT.of(serviceName), isVisible())
                        .forNoMoreThan(MaximumWaitTime.inSeconds()).seconds(),
                Enter.theValue(capacity).into(CAPACITY_INPUT.of(serviceName)));
        WaitLittleBitTime.waitLittleBitTime();
        actor.attemptsTo(
                Click.on(CAPACITY_SAVE_BUTTON.of(serviceName)),
                WaitUntil.the(PAGE_MESSAGE, isVisible()).forNoMoreThan(MaximumWaitTime.inSeconds()).seconds());
        WaitLittleBitTime.waitLittleBitTime();
    }

    public static ChangeTheCapacity ofTheService(String serviceName, String capacity) {
        return Tasks.instrumented(ChangeTheCapacity.class, serviceName, capacity);
    }
}
