package co.com.udea.fabrica.reservas.tasks;

import co.com.udea.fabrica.reservas.interactions.AddTheResource;
import co.com.udea.fabrica.reservas.interactions.FillServiceForm;
import co.com.udea.fabrica.reservas.interactions.OpenTheNewServiceForm;
import co.com.udea.fabrica.reservas.interactions.SaveTheService;
import co.com.udea.fabrica.reservas.models.ServiceOffer;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;

public class CreateTheService implements Task {

    private final ServiceOffer offer;

    public CreateTheService(ServiceOffer offer) {
        this.offer = offer;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                OpenTheNewServiceForm.fromTheServicesPage(),
                AddTheResource.named(offer.getResource()),
                FillServiceForm.with(offer),
                SaveTheService.offer(offer));
    }

    public static CreateTheService withTheInformationOf(ServiceOffer offer) {
        return Tasks.instrumented(CreateTheService.class, offer);
    }
}
