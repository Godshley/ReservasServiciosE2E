package co.com.udea.fabrica.reservas.tasks;

import co.com.udea.fabrica.reservas.interactions.FillProfileForm;
import co.com.udea.fabrica.reservas.interactions.OpenTheProfileForm;
import co.com.udea.fabrica.reservas.interactions.SaveTheProfile;
import co.com.udea.fabrica.reservas.models.ProviderProfile;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;

public class CompleteTheProfile implements Task {

    private final ProviderProfile profile;

    public CompleteTheProfile(ProviderProfile profile) {
        this.profile = profile;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                OpenTheProfileForm.ofTheProvider(),
                FillProfileForm.with(profile),
                SaveTheProfile.information());
    }

    public static CompleteTheProfile withTheInformationOf(ProviderProfile profile) {
        return Tasks.instrumented(CompleteTheProfile.class, profile);
    }
}