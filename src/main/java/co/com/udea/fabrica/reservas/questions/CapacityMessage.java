package co.com.udea.fabrica.reservas.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

import static co.com.udea.fabrica.reservas.userinterfaces.ServicesPage.PAGE_MESSAGE;

public class CapacityMessage implements Question<String> {

    @Override
    public String answeredBy(Actor actor) {
        return PAGE_MESSAGE.resolveFor(actor).waitUntilVisible().getText();
    }

    public static CapacityMessage text() {
        return new CapacityMessage();
    }
}
