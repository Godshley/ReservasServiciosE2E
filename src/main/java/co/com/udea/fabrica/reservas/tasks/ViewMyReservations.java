package co.com.udea.fabrica.reservas.tasks;

import co.com.udea.fabrica.reservas.interactions.OpenTheClientReservations;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;

public class ViewMyReservations implements Task {

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(OpenTheClientReservations.fromTheClientMenu());
    }

    public static ViewMyReservations asClient() {
        return Tasks.instrumented(ViewMyReservations.class);
    }
}
