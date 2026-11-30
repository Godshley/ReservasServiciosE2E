package co.com.udea.fabrica.reservas.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

import static co.com.udea.fabrica.reservas.userinterfaces.ServicesPage.SERVICE_NAME_IN_TABLE;

public class ServiceInTheServicesTable implements Question<Boolean> {

    private final String serviceName;

    public ServiceInTheServicesTable(String serviceName) {
        this.serviceName = serviceName;
    }

    @Override
    public Boolean answeredBy(Actor actor) {
        return SERVICE_NAME_IN_TABLE.of(serviceName).resolveFor(actor).waitUntilVisible().isVisible();
    }

    public static ServiceInTheServicesTable isListed(String serviceName) {
        return new ServiceInTheServicesTable(serviceName);
    }
}
