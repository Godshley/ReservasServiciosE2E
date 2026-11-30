package co.com.udea.fabrica.reservas.tasks;

import co.com.udea.fabrica.reservas.interactions.EndTheSession;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;

public class LogOut implements Task {

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(EndTheSession.fromTheNavigationMenu());
    }

    public static LogOut ofThePlatform() {
        return Tasks.instrumented(LogOut.class);
    }
}
