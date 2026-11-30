package co.com.udea.fabrica.reservas.interactions;

import co.com.udea.fabrica.reservas.utils.MaximumWaitTime;
import co.com.udea.fabrica.reservas.utils.WaitLittleBitTime;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static co.com.udea.fabrica.reservas.userinterfaces.CatalogPage.SEARCH_INPUT;
import static co.com.udea.fabrica.reservas.userinterfaces.CatalogPage.SERVICE_CARD;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class SearchTheServiceInTheCatalog implements Interaction {

    private final String serviceName;

    public SearchTheServiceInTheCatalog(String serviceName) {
        this.serviceName = serviceName;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(SEARCH_INPUT, isVisible()).forNoMoreThan(MaximumWaitTime.inSeconds()).seconds(),
                Enter.theValue(serviceName).into(SEARCH_INPUT),
                WaitUntil.the(SERVICE_CARD.of(serviceName), isVisible())
                        .forNoMoreThan(MaximumWaitTime.inSeconds()).seconds());
        WaitLittleBitTime.waitLittleBitTime();
    }

    public static SearchTheServiceInTheCatalog named(String serviceName) {
        return Tasks.instrumented(SearchTheServiceInTheCatalog.class, serviceName);
    }
}
