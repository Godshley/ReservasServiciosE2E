package co.com.udea.fabrica.reservas.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class NotificationsPage {

    public static final Target NEW_BOOKING_NOTIFICATION = Target.the("new booking notification")
            .located(By.xpath("(//ul[@id='notification-list']/li[@data-tipo='NUEVA_RESERVA']//span)[1]"));

    private NotificationsPage() {
    }
}
