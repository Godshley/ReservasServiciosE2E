package co.com.udea.fabrica.reservas.tasks;

import co.com.udea.fabrica.reservas.interactions.OpenTheServiceDetails;
import co.com.udea.fabrica.reservas.interactions.PickTheBookingDate;
import co.com.udea.fabrica.reservas.utils.BookingDate;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;

public class CheckTheAvailability implements Task {

    private final String serviceName;

    public CheckTheAvailability(String serviceName) {
        this.serviceName = serviceName;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                OpenTheServiceDetails.of(serviceName),
                PickTheBookingDate.on(BookingDate.tomorrowAsIsoDate()));
    }

    public static CheckTheAvailability ofTheServiceForTomorrow(String serviceName) {
        return Tasks.instrumented(CheckTheAvailability.class, serviceName);
    }
}
