package co.com.udea.fabrica.reservas.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class AgendaPage {

    public static final Target RESERVATIONS_TAB = Target.the("reservations tab")
            .located(By.id("tab-btn-reservations"));
    public static final Target CALENDAR_TAB = Target.the("calendar tab")
            .located(By.id("tab-btn-calendar"));

    public static final Target CALENDAR_SERVICE_SELECT = Target.the("calendar service select")
            .located(By.id("cal-service"));
    public static final Target ADD_SCHEDULE_BUTTON = Target.the("add schedule button")
            .located(By.id("cal-add-range"));
    public static final Target SCHEDULE_DAY_SELECT = Target.the("schedule day select")
            .located(By.id("sch-day"));
    public static final Target ADD_RANGE_BUTTON = Target.the("add range button")
            .located(By.id("sch-add-range"));
    public static final Target LAST_RANGE_START_INPUT = Target.the("start time of the last range")
            .located(By.xpath("(//input[contains(@class,'sch-start')])[last()]"));
    public static final Target LAST_RANGE_END_INPUT = Target.the("end time of the last range")
            .located(By.xpath("(//input[contains(@class,'sch-end')])[last()]"));
    public static final Target SAVE_WEEK_BUTTON = Target.the("save week button")
            .located(By.id("sch-save"));
    public static final Target SCHEDULE_SUCCESS_MESSAGE = Target.the("schedule success message")
            .located(By.id("sch-success"));

    public static final Target CALENDAR_SERVICE_OPTION = Target.the("service option of the calendar")
            .locatedBy("//select[@id='cal-service']/option[normalize-space()='{0}']");

    public static final Target RESERVATION_STATE = Target.the("state of the reservation")
            .locatedBy("//tbody[@id='reservations-table-body']//tr[td[normalize-space()='{0}']]"
                    + "//span[@data-estado]");
    public static final Target CONFIRM_RESERVATION_BUTTON = Target.the("confirm reservation button")
            .locatedBy("//tbody[@id='reservations-table-body']//tr[td[normalize-space()='{0}']]"
                    + "//button[@data-to='CONFIRMADA']");
    public static final Target STATUS_CHANGE_MESSAGE = Target.the("status change message")
            .located(By.id("status-ok"));

    private AgendaPage() {
    }
}
