package co.com.udea.fabrica.reservas.interactions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.Tasks;

import static co.com.udea.fabrica.reservas.userinterfaces.CatalogPage.BOOKING_DATE_INPUT;

public class PickTheBookingDate implements Interaction {

    private final String isoDate;

    public PickTheBookingDate(String isoDate) {
        this.isoDate = isoDate;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(SetTheFieldValue.of(BOOKING_DATE_INPUT, isoDate));
    }

    public static PickTheBookingDate on(String isoDate) {
        return Tasks.instrumented(PickTheBookingDate.class, isoDate);
    }
}
