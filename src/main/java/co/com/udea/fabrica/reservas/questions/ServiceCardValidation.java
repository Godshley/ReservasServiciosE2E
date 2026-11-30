package co.com.udea.fabrica.reservas.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

import static co.com.udea.fabrica.reservas.userinterfaces.CatalogPage.SERVICE_CARD;

public class ServiceCardValidation implements Question<Boolean> {

    private final String serviceName;

    public ServiceCardValidation(String serviceName) {
        this.serviceName = serviceName;
    }

    @Override
    public Boolean answeredBy(Actor actor) {
        return SERVICE_CARD.of(serviceName).resolveFor(actor).waitUntilVisible().isVisible();
    }

    public static ServiceCardValidation isDisplayed(String serviceName) {
        return new ServiceCardValidation(serviceName);
    }
}
