package co.com.udea.fabrica.reservas.interactions;

import co.com.udea.fabrica.reservas.utils.MaximumWaitTime;
import co.com.udea.fabrica.reservas.utils.WaitLittleBitTime;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static co.com.udea.fabrica.reservas.userinterfaces.AgendaPage.ADD_SCHEDULE_BUTTON;
import static co.com.udea.fabrica.reservas.userinterfaces.AgendaPage.SCHEDULE_DAY_SELECT;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class OpenTheSchedulePanel implements Interaction {

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(ADD_SCHEDULE_BUTTON),
                WaitUntil.the(SCHEDULE_DAY_SELECT, isVisible()).forNoMoreThan(MaximumWaitTime.inSeconds()).seconds());
        WaitLittleBitTime.waitLittleBitTime();
    }

    public static OpenTheSchedulePanel ofTheCalendar() {
        return Tasks.instrumented(OpenTheSchedulePanel.class);
    }
}
