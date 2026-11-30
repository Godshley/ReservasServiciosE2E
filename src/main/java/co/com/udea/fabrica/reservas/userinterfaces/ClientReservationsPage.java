package co.com.udea.fabrica.reservas.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;

public class ClientReservationsPage {

    public static final Target RESERVATION_STATE = Target.the("state of the client reservation")
            .locatedBy("//tbody[@id='reservations-body']//tr[td[normalize-space()='{0}']]"
                    + "//span[@data-estado]");

    private ClientReservationsPage() {
    }
}
