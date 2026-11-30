package co.com.udea.fabrica.reservas.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class NavigationBar {

    public static final Target GUEST_MENU = Target.the("guest navigation menu")
            .located(By.id("nav-guest"));
    public static final Target PROVIDER_MENU = Target.the("provider navigation menu")
            .located(By.id("nav-provider"));
    public static final Target CLIENT_MENU = Target.the("client navigation menu")
            .located(By.id("nav-client"));

    public static final Target ACTIVE_USER_MENU = Target.the("navigation menu of the signed in user")
            .located(By.xpath("//ul[(@id='nav-provider' or @id='nav-client') "
                    + "and not(contains(concat(' ', normalize-space(@class), ' '), ' hidden '))]"));
    public static final Target LOGOUT_BUTTON = Target.the("logout button of the signed in user")
            .located(By.xpath("//ul[not(contains(concat(' ', normalize-space(@class), ' '), ' hidden '))]"
                    + "//button[starts-with(@id,'logout-')]"));

    public static final Target REGISTER_LINK = Target.the("register link")
            .located(By.cssSelector("#nav-guest a[href='/register']"));
    public static final Target LOGIN_LINK = Target.the("login link")
            .located(By.cssSelector("#nav-guest a[href='/login']"));

    public static final Target PROVIDER_SERVICES_LINK = Target.the("provider services link")
            .located(By.cssSelector("#nav-provider a[href='/dashboard/servicios']"));
    public static final Target PROVIDER_AGENDA_LINK = Target.the("provider agenda link")
            .located(By.cssSelector("#nav-provider a[href='/dashboard/agenda']"));
    public static final Target PROVIDER_NOTIFICATIONS_LINK = Target.the("provider notifications link")
            .located(By.cssSelector("#nav-provider a[href='/dashboard/notificaciones']"));
    public static final Target CLIENT_RESERVATIONS_LINK = Target.the("client reservations link")
            .located(By.cssSelector("#nav-client a[href='/dashboard/reservas']"));

    private NavigationBar() {
    }
}
