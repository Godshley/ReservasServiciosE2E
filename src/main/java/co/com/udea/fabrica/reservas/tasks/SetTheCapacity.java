package co.com.udea.fabrica.reservas.tasks;

import co.com.udea.fabrica.reservas.interactions.ChangeTheCapacity;
import co.com.udea.fabrica.reservas.interactions.OpenTheServicesPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;

public class SetTheCapacity implements Task {

    private final String serviceName;
    private final String capacity;

    public SetTheCapacity(String serviceName, String capacity) {
        this.serviceName = serviceName;
        this.capacity = capacity;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                OpenTheServicesPage.fromTheProviderMenu(),
                ChangeTheCapacity.ofTheService(serviceName, capacity));
    }

    public static SetTheCapacity ofTheService(String serviceName, String capacity) {
        return Tasks.instrumented(SetTheCapacity.class, serviceName, capacity);
    }
}
