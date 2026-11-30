package co.com.udea.fabrica.reservas.tasks;

import co.com.udea.fabrica.reservas.interactions.ConfirmTheBooking;
import co.com.udea.fabrica.reservas.interactions.PickTheTimeSlot;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;

public class BookTheTimeSlot implements Task {

    private final String startTime;

    public BookTheTimeSlot(String startTime) {
        this.startTime = startTime;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                PickTheTimeSlot.startingAt(startTime),
                ConfirmTheBooking.inThePanel());
    }

    public static BookTheTimeSlot startingAt(String startTime) {
        return Tasks.instrumented(BookTheTimeSlot.class, startTime);
    }
}
