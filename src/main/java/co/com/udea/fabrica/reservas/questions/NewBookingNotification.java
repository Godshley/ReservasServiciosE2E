package co.com.udea.fabrica.reservas.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

import static co.com.udea.fabrica.reservas.userinterfaces.NotificationsPage.NEW_BOOKING_NOTIFICATION;

public class NewBookingNotification implements Question<String> {

    @Override
    public String answeredBy(Actor actor) {
        return NEW_BOOKING_NOTIFICATION.resolveFor(actor).waitUntilVisible().getText();
    }

    public static NewBookingNotification label() {
        return new NewBookingNotification();
    }
}
