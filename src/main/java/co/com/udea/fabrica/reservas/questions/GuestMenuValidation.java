package co.com.udea.fabrica.reservas.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

import static co.com.udea.fabrica.reservas.userinterfaces.NavigationBar.GUEST_MENU;

public class GuestMenuValidation implements Question<Boolean> {

    @Override
    public Boolean answeredBy(Actor actor) {
        return GUEST_MENU.resolveFor(actor).waitUntilVisible().isVisible();
    }

    public static GuestMenuValidation isDisplayed() {
        return new GuestMenuValidation();
    }
}
