package co.com.udea.fabrica.reservas.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class RegisterPage {

    public static final Target NAME_INPUT = Target.the("name input")
            .located(By.id("register-name"));
    public static final Target LAST_NAME_INPUT = Target.the("last name input")
            .located(By.id("register-lastname"));
    public static final Target EMAIL_INPUT = Target.the("email input")
            .located(By.id("register-email"));
    public static final Target PASSWORD_INPUT = Target.the("password input")
            .located(By.id("register-password"));
    public static final Target ROLE_SELECT = Target.the("role select")
            .located(By.id("register-role"));
    public static final Target PROVIDER_TYPE_SELECT = Target.the("provider type select")
            .located(By.id("register-provider-type"));
    public static final Target CREATE_ACCOUNT_BUTTON = Target.the("create account button")
            .located(By.id("register-submit"));

    private RegisterPage() {
    }
}
