package co.com.udea.fabrica.reservas.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

import static co.com.udea.fabrica.reservas.userinterfaces.ClientReservationsPage.RESERVATION_STATE;

public class ClientReservationState implements Question<String> {

    private final String serviceName;

    public ClientReservationState(String serviceName) {
        this.serviceName = serviceName;
    }

    @Override
    public String answeredBy(Actor actor) {
        return RESERVATION_STATE.of(serviceName).resolveFor(actor).waitUntilVisible().getText();
    }

    public static ClientReservationState of(String serviceName) {
        return new ClientReservationState(serviceName);
    }
}
