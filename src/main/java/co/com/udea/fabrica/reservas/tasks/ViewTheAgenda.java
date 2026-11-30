package co.com.udea.fabrica.reservas.tasks;

import co.com.udea.fabrica.reservas.interactions.OpenTheAgenda;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;

public class ViewTheAgenda implements Task {

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(OpenTheAgenda.fromTheProviderMenu());
    }

    public static ViewTheAgenda asProvider() {
        return Tasks.instrumented(ViewTheAgenda.class);
    }
}
