package co.com.udea.fabrica.reservas.interactions;

import co.com.udea.fabrica.reservas.models.ProviderProfile;
import co.com.udea.fabrica.reservas.utils.MaximumWaitTime;
import co.com.udea.fabrica.reservas.utils.WaitLittleBitTime;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.SelectFromOptions;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static co.com.udea.fabrica.reservas.userinterfaces.OnboardingPage.PHONE_INPUT;
import static co.com.udea.fabrica.reservas.userinterfaces.OnboardingPage.PROVIDER_TYPE_SELECT;
import static co.com.udea.fabrica.reservas.userinterfaces.OnboardingPage.SPECIAL_NOTES_TEXTAREA;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class FillProfileForm implements Interaction {

    private final ProviderProfile profile;

    public FillProfileForm(ProviderProfile profile) {
        this.profile = profile;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(PROVIDER_TYPE_SELECT, isVisible()).forNoMoreThan(MaximumWaitTime.inSeconds()).seconds(),
                SelectFromOptions.byVisibleText(profile.getProviderType()).from(PROVIDER_TYPE_SELECT));
        WaitLittleBitTime.waitLittleBitTime();
        actor.attemptsTo(Enter.theValue(profile.getPhone()).into(PHONE_INPUT));
        WaitLittleBitTime.waitLittleBitTime();
        actor.attemptsTo(Enter.theValue(profile.getSpecialNotes()).into(SPECIAL_NOTES_TEXTAREA));
        WaitLittleBitTime.waitLittleBitTime();
    }

    public static FillProfileForm with(ProviderProfile profile) {
        return Tasks.instrumented(FillProfileForm.class, profile);
    }
}
