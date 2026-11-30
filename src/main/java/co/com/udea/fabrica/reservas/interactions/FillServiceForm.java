package co.com.udea.fabrica.reservas.interactions;

import co.com.udea.fabrica.reservas.models.ServiceOffer;
import co.com.udea.fabrica.reservas.utils.WaitLittleBitTime;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.SelectFromOptions;

import static co.com.udea.fabrica.reservas.userinterfaces.NewServicePage.CATEGORY_INPUT;
import static co.com.udea.fabrica.reservas.userinterfaces.NewServicePage.DESCRIPTION_TEXTAREA;
import static co.com.udea.fabrica.reservas.userinterfaces.NewServicePage.DURATION_INPUT;
import static co.com.udea.fabrica.reservas.userinterfaces.NewServicePage.PRICE_INPUT;
import static co.com.udea.fabrica.reservas.userinterfaces.NewServicePage.RESOURCE_SELECT;
import static co.com.udea.fabrica.reservas.userinterfaces.NewServicePage.SERVICE_NAME_INPUT;

public class FillServiceForm implements Interaction {

    private final ServiceOffer offer;

    public FillServiceForm(ServiceOffer offer) {
        this.offer = offer;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(Enter.theValue(offer.getName()).into(SERVICE_NAME_INPUT));
        WaitLittleBitTime.waitLittleBitTime();
        actor.attemptsTo(Enter.theValue(offer.getDescription()).into(DESCRIPTION_TEXTAREA));
        WaitLittleBitTime.waitLittleBitTime();
        actor.attemptsTo(Enter.theValue(offer.getCategory()).into(CATEGORY_INPUT));
        WaitLittleBitTime.waitLittleBitTime();
        actor.attemptsTo(Enter.theValue(offer.getDurationInMinutes()).into(DURATION_INPUT));
        WaitLittleBitTime.waitLittleBitTime();
        actor.attemptsTo(Enter.theValue(offer.getPrice()).into(PRICE_INPUT));
        WaitLittleBitTime.waitLittleBitTime();
        actor.attemptsTo(SelectFromOptions.byVisibleText(offer.getResource()).from(RESOURCE_SELECT));
        WaitLittleBitTime.waitLittleBitTime();
    }

    public static FillServiceForm with(ServiceOffer offer) {
        return Tasks.instrumented(FillServiceForm.class, offer);
    }
}
