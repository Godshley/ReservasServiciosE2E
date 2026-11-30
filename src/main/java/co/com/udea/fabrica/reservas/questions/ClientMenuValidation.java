package co.com.udea.fabrica.reservas.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

import static co.com.udea.fabrica.reservas.userinterfaces.NavigationBar.CLIENT_MENU;

public class ClientMenuValidation implements Question<Boolean> {

    @Override
    public Boolean answeredBy(Actor actor) {
        return CLIENT_MENU.resolveFor(actor).waitUntilVisible().isVisible();
    }

    public static ClientMenuValidation isDisplayed() {
        return new ClientMenuValidation();
    }
}
