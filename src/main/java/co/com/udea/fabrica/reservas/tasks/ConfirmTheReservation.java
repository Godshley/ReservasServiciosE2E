package co.com.udea.fabrica.reservas.tasks;

import co.com.udea.fabrica.reservas.interactions.ClickTheConfirmButton;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;

public class ConfirmTheReservation implements Task {

    private final String serviceName;

    public ConfirmTheReservation(String serviceName) {
        this.serviceName = serviceName;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(ClickTheConfirmButton.ofTheReservationOf(serviceName));
    }

    public static ConfirmTheReservation ofTheService(String serviceName) {
        return Tasks.instrumented(ConfirmTheReservation.class, serviceName);
    }
}
