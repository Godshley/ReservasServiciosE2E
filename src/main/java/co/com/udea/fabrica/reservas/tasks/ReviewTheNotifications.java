package co.com.udea.fabrica.reservas.tasks;

import co.com.udea.fabrica.reservas.interactions.OpenTheNotifications;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;

public class ReviewTheNotifications implements Task {

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(OpenTheNotifications.fromTheProviderMenu());
    }

    public static ReviewTheNotifications asProvider() {
        return Tasks.instrumented(ReviewTheNotifications.class);
    }
}
