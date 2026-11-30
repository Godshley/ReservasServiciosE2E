package co.com.udea.fabrica.reservas.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class ServicesPage {

    public static final Target NEW_CATEGORY_BUTTON = Target.the("new category button")
            .located(By.id("open-category-modal"));
    public static final Target CATEGORY_NAME_INPUT = Target.the("category name input")
            .located(By.id("cat-name"));
    public static final Target CREATE_CATEGORY_BUTTON = Target.the("create category button")
            .located(By.id("category-submit"));
    public static final Target CATEGORIES_LIST = Target.the("categories list")
            .located(By.id("categories-list"));
    public static final Target NEW_SERVICE_LINK = Target.the("new service link")
            .located(By.cssSelector("a[href='/dashboard/servicios/nuevo']"));
    public static final Target PAGE_MESSAGE = Target.the("services page message")
            .located(By.id("page-message"));

    public static final Target SERVICE_NAME_IN_TABLE = Target.the("service name in the services table")
            .locatedBy("//tbody[@id='services-table-body']//p[normalize-space()='{0}']");
    public static final Target CAPACITY_INPUT = Target.the("capacity input of the service")
            .locatedBy("//tbody[@id='services-table-body']//tr[.//p[normalize-space()='{0}']]"
                    + "//input[contains(@class,'aforo-input')]");
    public static final Target CAPACITY_SAVE_BUTTON = Target.the("capacity save button of the service")
            .locatedBy("//tbody[@id='services-table-body']//tr[.//p[normalize-space()='{0}']]"
                    + "//button[contains(@class,'aforo-save')]");

    private ServicesPage() {
    }
}
