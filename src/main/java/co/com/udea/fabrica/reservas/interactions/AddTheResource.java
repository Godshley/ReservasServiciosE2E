package co.com.udea.fabrica.reservas.interactions;

import co.com.udea.fabrica.reservas.utils.MaximumWaitTime;
import co.com.udea.fabrica.reservas.utils.WaitLittleBitTime;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static co.com.udea.fabrica.reservas.userinterfaces.NewServicePage.ADD_RESOURCE_BUTTON;
import static co.com.udea.fabrica.reservas.userinterfaces.NewServicePage.NEW_RESOURCE_INPUT;
import static co.com.udea.fabrica.reservas.userinterfaces.NewServicePage.RESOURCE_OPTION;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isPresent;

public class AddTheResource implements Interaction {

    private final String resourceName;

    public AddTheResource(String resourceName) {
        this.resourceName = resourceName;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(Enter.theValue(resourceName).into(NEW_RESOURCE_INPUT));
        WaitLittleBitTime.waitLittleBitTime();
        actor.attemptsTo(
                Click.on(ADD_RESOURCE_BUTTON),
                WaitUntil.the(RESOURCE_OPTION.of(resourceName), isPresent())
                        .forNoMoreThan(MaximumWaitTime.inSeconds()).seconds());
        WaitLittleBitTime.waitLittleBitTime();
    }

    public static AddTheResource named(String resourceName) {
        return Tasks.instrumented(AddTheResource.class, resourceName);
    }
}
