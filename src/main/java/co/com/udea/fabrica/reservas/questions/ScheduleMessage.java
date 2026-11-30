package co.com.udea.fabrica.reservas.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

import static co.com.udea.fabrica.reservas.userinterfaces.AgendaPage.SCHEDULE_SUCCESS_MESSAGE;

public class ScheduleMessage implements Question<String> {

    @Override
    public String answeredBy(Actor actor) {
        return SCHEDULE_SUCCESS_MESSAGE.resolveFor(actor).waitUntilVisible().getText();
    }

    public static ScheduleMessage text() {
        return new ScheduleMessage();
    }
}
