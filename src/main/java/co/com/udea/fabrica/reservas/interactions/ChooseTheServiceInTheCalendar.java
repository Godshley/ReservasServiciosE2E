package co.com.udea.fabrica.reservas.interactions;

import co.com.udea.fabrica.reservas.utils.MaximumWaitTime;
import co.com.udea.fabrica.reservas.utils.WaitLittleBitTime;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.SelectFromOptions;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static co.com.udea.fabrica.reservas.userinterfaces.AgendaPage.ADD_SCHEDULE_BUTTON;
import static co.com.udea.fabrica.reservas.userinterfaces.AgendaPage.CALENDAR_SERVICE_OPTION;
import static co.com.udea.fabrica.reservas.userinterfaces.AgendaPage.CALENDAR_SERVICE_SELECT;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isEnabled;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isPresent;

public class ChooseTheServiceInTheCalendar implements Interaction {

    private final String serviceName;

    public ChooseTheServiceInTheCalendar(String serviceName) {
        this.serviceName = serviceName;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(CALENDAR_SERVICE_OPTION.of(serviceName), isPresent())
                        .forNoMoreThan(MaximumWaitTime.inSeconds()).seconds(),
                SelectFromOptions.byVisibleText(serviceName).from(CALENDAR_SERVICE_SELECT),
                WaitUntil.the(ADD_SCHEDULE_BUTTON, isEnabled()).forNoMoreThan(MaximumWaitTime.inSeconds()).seconds());
        WaitLittleBitTime.waitLittleBitTime();
    }

    public static ChooseTheServiceInTheCalendar named(String serviceName) {
        return Tasks.instrumented(ChooseTheServiceInTheCalendar.class, serviceName);
    }
}
