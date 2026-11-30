package co.com.udea.fabrica.reservas.tasks;

import co.com.udea.fabrica.reservas.interactions.LoadTheHomePage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;

public class OpenTheBrowser implements Task {

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(LoadTheHomePage.ofThePlatform());
    }

    public static OpenTheBrowser onThePlatformHomePage() {
        return Tasks.instrumented(OpenTheBrowser.class);
    }
}
