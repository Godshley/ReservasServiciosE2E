package co.com.udea.fabrica.reservas.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

import static co.com.udea.fabrica.reservas.userinterfaces.ServicesPage.CATEGORIES_LIST;

public class CategoriesListText implements Question<String> {

    @Override
    public String answeredBy(Actor actor) {
        return CATEGORIES_LIST.resolveFor(actor).waitUntilVisible().getText();
    }

    public static CategoriesListText displayed() {
        return new CategoriesListText();
    }
}
