package co.com.udea.fabrica.reservas.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

import static co.com.udea.fabrica.reservas.userinterfaces.CatalogPage.AVAILABLE_TIME_SLOT;

public class TimeSlotValidation implements Question<Boolean> {

    private final String startTime;

    public TimeSlotValidation(String startTime) {
        this.startTime = startTime;
    }

    @Override
    public Boolean answeredBy(Actor actor) {
        return AVAILABLE_TIME_SLOT.of(startTime).resolveFor(actor).waitUntilVisible().isVisible();
    }

    public static TimeSlotValidation isAvailable(String startTime) {
        return new TimeSlotValidation(startTime);
    }
}
