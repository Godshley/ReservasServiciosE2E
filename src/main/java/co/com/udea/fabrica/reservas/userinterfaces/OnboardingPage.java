package co.com.udea.fabrica.reservas.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class OnboardingPage {

    public static final Target PROVIDER_TYPE_SELECT = Target.the("provider type select")
            .located(By.id("ob-provider-type"));
    public static final Target PHONE_INPUT = Target.the("phone input")
            .located(By.id("ob-phone"));
    public static final Target SPECIAL_NOTES_TEXTAREA = Target.the("special notes text area")
            .located(By.id("ob-description"));
    public static final Target SAVE_PROFILE_BUTTON = Target.the("save profile button")
            .located(By.id("ob-submit"));

    private OnboardingPage() {
    }
}
