package co.com.udea.fabrica.reservas.tasks;

import co.com.udea.fabrica.reservas.interactions.AddTheWorkingRange;
import co.com.udea.fabrica.reservas.interactions.ChooseTheServiceInTheCalendar;
import co.com.udea.fabrica.reservas.interactions.OpenTheAgenda;
import co.com.udea.fabrica.reservas.interactions.OpenTheCalendarTab;
import co.com.udea.fabrica.reservas.interactions.OpenTheSchedulePanel;
import co.com.udea.fabrica.reservas.interactions.SaveTheWeek;
import co.com.udea.fabrica.reservas.models.WorkingHours;
import co.com.udea.fabrica.reservas.utils.BookingDate;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;

public class DefineTheSchedule implements Task {

    private final String serviceName;
    private final WorkingHours hours;

    public DefineTheSchedule(String serviceName, WorkingHours hours) {
        this.serviceName = serviceName;
        this.hours = hours;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                OpenTheAgenda.fromTheProviderMenu(),
                OpenTheCalendarTab.ofTheAgenda(),
                ChooseTheServiceInTheCalendar.named(serviceName),
                OpenTheSchedulePanel.ofTheCalendar(),
                AddTheWorkingRange.onTheWeekday(BookingDate.tomorrowAsWeekdayNumber(), hours),
                SaveTheWeek.schedule());
    }

    public static DefineTheSchedule ofTheService(String serviceName, WorkingHours hours) {
        return Tasks.instrumented(DefineTheSchedule.class, serviceName, hours);
    }
}
