package co.com.udea.fabrica.reservas.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

import static co.com.udea.fabrica.reservas.userinterfaces.AgendaPage.STATUS_CHANGE_MESSAGE;

public class StatusChangeMessage implements Question<String> {

    @Override
    public String answeredBy(Actor actor) {
        return STATUS_CHANGE_MESSAGE.resolveFor(actor).waitUntilVisible().getText();
    }

    public static StatusChangeMessage text() {
        return new StatusChangeMessage();
    }
}
