package co.com.udea.fabrica.reservas.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class CatalogPage {

    public static final Target SEARCH_INPUT = Target.the("catalog search input")
            .located(By.id("filter-search"));
    public static final Target BOOKING_DATE_INPUT = Target.the("booking date input")
            .located(By.id("booking-date"));
    public static final Target CONFIRM_BOOKING_BUTTON = Target.the("confirm booking button")
            .located(By.id("booking-submit"));
    public static final Target BOOKING_SUCCESS_MESSAGE = Target.the("booking success message")
            .located(By.id("booking-success"));

    public static final Target SERVICE_CARD = Target.the("service card of the catalog")
            .locatedBy("//div[contains(@class,'detail-target')][.//h3[normalize-space()='{0}']]");
    public static final Target AVAILABLE_TIME_SLOT = Target.the("available time slot")
            .locatedBy("//div[@id='booking-slots']//button[@data-hora='{0}' and not(@disabled)]");

    private CatalogPage() {
    }
}
