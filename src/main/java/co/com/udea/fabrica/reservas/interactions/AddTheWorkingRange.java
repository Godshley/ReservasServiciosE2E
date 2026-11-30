package co.com.udea.fabrica.reservas.interactions;

import co.com.udea.fabrica.reservas.models.WorkingHours;
import co.com.udea.fabrica.reservas.utils.MaximumWaitTime;
import co.com.udea.fabrica.reservas.utils.WaitLittleBitTime;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.SelectFromOptions;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static co.com.udea.fabrica.reservas.userinterfaces.AgendaPage.ADD_RANGE_BUTTON;
import static co.com.udea.fabrica.reservas.userinterfaces.AgendaPage.LAST_RANGE_END_INPUT;
import static co.com.udea.fabrica.reservas.userinterfaces.AgendaPage.LAST_RANGE_START_INPUT;
import static co.com.udea.fabrica.reservas.userinterfaces.AgendaPage.SCHEDULE_DAY_SELECT;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class AddTheWorkingRange implements Interaction {

    private final String weekday;
    private final WorkingHours hours;

    public AddTheWorkingRange(String weekday, WorkingHours hours) {
        this.weekday = weekday;
        this.hours = hours;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(SelectFromOptions.byValue(weekday).from(SCHEDULE_DAY_SELECT));
        WaitLittleBitTime.waitLittleBitTime();
        actor.attemptsTo(
                Click.on(ADD_RANGE_BUTTON),
                WaitUntil.the(LAST_RANGE_START_INPUT, isVisible()).forNoMoreThan(MaximumWaitTime.inSeconds()).seconds());
        WaitLittleBitTime.waitLittleBitTime();
        actor.attemptsTo(SetTheFieldValue.of(LAST_RANGE_START_INPUT, hours.getStartTime()));
        actor.attemptsTo(SetTheFieldValue.of(LAST_RANGE_END_INPUT, hours.getEndTime()));
    }

    public static AddTheWorkingRange onTheWeekday(String weekday, WorkingHours hours) {
        return Tasks.instrumented(AddTheWorkingRange.class, weekday, hours);
    }
}
