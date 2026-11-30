package co.com.udea.fabrica.reservas.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

import static co.com.udea.fabrica.reservas.userinterfaces.AgendaPage.RESERVATION_STATE;

public class AgendaReservationState implements Question<String> {

    private final String serviceName;

    public AgendaReservationState(String serviceName) {
        this.serviceName = serviceName;
    }

    @Override
    public String answeredBy(Actor actor) {
        return RESERVATION_STATE.of(serviceName).resolveFor(actor).waitUntilVisible().getText();
    }

    public static AgendaReservationState of(String serviceName) {
        return new AgendaReservationState(serviceName);
    }
}
