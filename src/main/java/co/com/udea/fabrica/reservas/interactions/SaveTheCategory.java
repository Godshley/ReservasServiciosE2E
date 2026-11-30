package co.com.udea.fabrica.reservas.interactions;

import co.com.udea.fabrica.reservas.utils.MaximumWaitTime;
import co.com.udea.fabrica.reservas.utils.WaitLittleBitTime;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static co.com.udea.fabrica.reservas.userinterfaces.ServicesPage.CATEGORIES_LIST;
import static co.com.udea.fabrica.reservas.userinterfaces.ServicesPage.CATEGORY_NAME_INPUT;
import static co.com.udea.fabrica.reservas.userinterfaces.ServicesPage.CREATE_CATEGORY_BUTTON;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.containsText;

public class SaveTheCategory implements Interaction {

    private final String categoryName;

    public SaveTheCategory(String categoryName) {
        this.categoryName = categoryName;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(Enter.theValue(categoryName).into(CATEGORY_NAME_INPUT));
        WaitLittleBitTime.waitLittleBitTime();
        actor.attemptsTo(
                Click.on(CREATE_CATEGORY_BUTTON),
                WaitUntil.the(CATEGORIES_LIST, containsText(categoryName))
                        .forNoMoreThan(MaximumWaitTime.inSeconds()).seconds());
        WaitLittleBitTime.waitLittleBitTime();
    }

    public static SaveTheCategory named(String categoryName) {
        return Tasks.instrumented(SaveTheCategory.class, categoryName);
    }
}
