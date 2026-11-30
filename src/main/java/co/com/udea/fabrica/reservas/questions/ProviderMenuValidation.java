package co.com.udea.fabrica.reservas.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

import static co.com.udea.fabrica.reservas.userinterfaces.NavigationBar.PROVIDER_MENU;

public class ProviderMenuValidation implements Question<Boolean> {

    @Override
    public Boolean answeredBy(Actor actor) {
        return PROVIDER_MENU.resolveFor(actor).waitUntilVisible().isVisible();
    }

    public static ProviderMenuValidation isDisplayed() {
        return new ProviderMenuValidation();
    }
}
