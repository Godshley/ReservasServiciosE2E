package co.com.udea.fabrica.reservas.tasks;

import co.com.udea.fabrica.reservas.interactions.SearchTheServiceInTheCatalog;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;

public class FindTheService implements Task {

    private final String serviceName;

    public FindTheService(String serviceName) {
        this.serviceName = serviceName;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(SearchTheServiceInTheCatalog.named(serviceName));
    }

    public static FindTheService inTheCatalog(String serviceName) {
        return Tasks.instrumented(FindTheService.class, serviceName);
    }
}
