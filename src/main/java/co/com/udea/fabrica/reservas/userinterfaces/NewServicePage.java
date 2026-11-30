package co.com.udea.fabrica.reservas.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class NewServicePage {

    public static final Target SERVICE_NAME_INPUT = Target.the("service name input")
            .located(By.id("svc-name"));
    public static final Target DESCRIPTION_TEXTAREA = Target.the("service description text area")
            .located(By.id("svc-description"));
    public static final Target CATEGORY_INPUT = Target.the("service category input")
            .located(By.id("svc-category"));
    public static final Target DURATION_INPUT = Target.the("service duration input")
            .located(By.id("svc-duration"));
    public static final Target PRICE_INPUT = Target.the("service price input")
            .located(By.id("svc-price"));
    public static final Target RESOURCE_SELECT = Target.the("service resource select")
            .located(By.id("svc-resources"));
    public static final Target NEW_RESOURCE_INPUT = Target.the("new resource name input")
            .located(By.id("new-resource-name"));
    public static final Target ADD_RESOURCE_BUTTON = Target.the("add resource button")
            .located(By.id("add-resource"));
    public static final Target CREATE_SERVICE_BUTTON = Target.the("create service button")
            .located(By.id("submit-btn"));

    public static final Target RESOURCE_OPTION = Target.the("resource option of the service")
            .locatedBy("//select[@id='svc-resources']/option[normalize-space()='{0}']");

    private NewServicePage() {
    }
}
