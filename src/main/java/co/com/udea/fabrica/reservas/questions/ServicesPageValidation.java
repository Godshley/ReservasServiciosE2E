package co.com.udea.fabrica.reservas.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

import static co.com.udea.fabrica.reservas.userinterfaces.ServicesPage.NEW_CATEGORY_BUTTON;

public class ServicesPageValidation implements Question<Boolean> {

    @Override
    public Boolean answeredBy(Actor actor) {
        return NEW_CATEGORY_BUTTON.resolveFor(actor).waitUntilVisible().isVisible();
    }

    public static ServicesPageValidation isAvailable() {
        return new ServicesPageValidation();
    }
}
