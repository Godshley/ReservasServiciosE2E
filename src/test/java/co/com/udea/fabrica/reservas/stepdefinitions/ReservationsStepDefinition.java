package co.com.udea.fabrica.reservas.stepdefinitions;

import co.com.udea.fabrica.reservas.models.Account;
import co.com.udea.fabrica.reservas.models.ProviderProfile;
import co.com.udea.fabrica.reservas.models.ServiceOffer;
import co.com.udea.fabrica.reservas.models.WorkingHours;
import co.com.udea.fabrica.reservas.questions.AgendaReservationState;
import co.com.udea.fabrica.reservas.questions.CapacityMessage;
import co.com.udea.fabrica.reservas.questions.CategoriesListText;
import co.com.udea.fabrica.reservas.questions.ClientMenuValidation;
import co.com.udea.fabrica.reservas.questions.ClientReservationState;
import co.com.udea.fabrica.reservas.questions.GuestMenuValidation;
import co.com.udea.fabrica.reservas.questions.NewBookingNotification;
import co.com.udea.fabrica.reservas.questions.ProviderMenuValidation;
import co.com.udea.fabrica.reservas.questions.ScheduleMessage;
import co.com.udea.fabrica.reservas.questions.ServiceCardValidation;
import co.com.udea.fabrica.reservas.questions.ServiceInTheServicesTable;
import co.com.udea.fabrica.reservas.questions.ServicesPageValidation;
import co.com.udea.fabrica.reservas.questions.StatusChangeMessage;
import co.com.udea.fabrica.reservas.questions.TimeSlotValidation;
import co.com.udea.fabrica.reservas.tasks.BookTheTimeSlot;
import co.com.udea.fabrica.reservas.tasks.CheckTheAvailability;
import co.com.udea.fabrica.reservas.tasks.CompleteTheProfile;
import co.com.udea.fabrica.reservas.tasks.ConfirmTheReservation;
import co.com.udea.fabrica.reservas.tasks.CreateTheCategory;
import co.com.udea.fabrica.reservas.tasks.CreateTheService;
import co.com.udea.fabrica.reservas.tasks.DefineTheSchedule;
import co.com.udea.fabrica.reservas.tasks.FindTheService;
import co.com.udea.fabrica.reservas.tasks.LogIn;
import co.com.udea.fabrica.reservas.tasks.LogOut;
import co.com.udea.fabrica.reservas.tasks.OpenTheBrowser;
import co.com.udea.fabrica.reservas.tasks.RegisterAsClient;
import co.com.udea.fabrica.reservas.tasks.RegisterAsProvider;
import co.com.udea.fabrica.reservas.tasks.ReviewTheNotifications;
import co.com.udea.fabrica.reservas.tasks.SetTheCapacity;
import co.com.udea.fabrica.reservas.tasks.ViewMyReservations;
import co.com.udea.fabrica.reservas.tasks.ViewTheAgenda;
import co.com.udea.fabrica.reservas.utils.UniqueData;
import io.cucumber.java.Before;
import io.cucumber.java.DataTableType;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.annotations.Managed;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import org.openqa.selenium.WebDriver;

import java.util.List;
import java.util.Map;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.equalTo;

public class ReservationsStepDefinition {

    @Managed(driver = "chrome")
    WebDriver herBrowser;

    private final Actor provider = Actor.named("Paula");
    private final Actor client = Actor.named("Camilo");

    private Account providerAccount;
    private Account clientAccount;
    private String categoryName;
    private ServiceOffer serviceOffer;

    @Before
    public void setUp() {
        provider.can(BrowseTheWeb.with(herBrowser));
        client.can(BrowseTheWeb.with(herBrowser));
    }

    @DataTableType
    public Account accountEntry(Map<String, String> entry) {
        return new Account(entry.get("name"), entry.get("lastName"), entry.get("email"),
                entry.get("password"), entry.get("providerType"));
    }

    @DataTableType
    public ProviderProfile providerProfileEntry(Map<String, String> entry) {
        return new ProviderProfile(entry.get("providerType"), entry.get("phone"), entry.get("specialNotes"));
    }

    @DataTableType
    public ServiceOffer serviceOfferEntry(Map<String, String> entry) {
        return new ServiceOffer(entry.get("name"), entry.get("description"), null,
                entry.get("durationInMinutes"), entry.get("price"), entry.get("resource"));
    }

    @DataTableType
    public WorkingHours workingHoursEntry(Map<String, String> entry) {
        return new WorkingHours(entry.get("startTime"), entry.get("endTime"));
    }

    // ------------------------------------------------------------------ provider: publishes a service

    @Given("that the provider is on the platform home page")
    public void thatTheProviderIsOnThePlatformHomePage() {
        provider.wasAbleTo(OpenTheBrowser.onThePlatformHomePage());
    }

    @Given("the provider registers an account")
    public void theProviderRegistersAnAccount(List<Account> accounts) {
        providerAccount = UniqueData.makeUnique(accounts.get(0));
        provider.wasAbleTo(RegisterAsProvider.withTheAccount(providerAccount));
    }

    @Given("she logs in with her new account")
    public void sheLogsInWithHerNewAccount() {
        provider.wasAbleTo(LogIn.withTheAccount(providerAccount));
    }

    @Then("she should see the provider menu")
    public void sheShouldSeeTheProviderMenu() {
        provider.should(seeThat(ProviderMenuValidation.isDisplayed()));
    }

    @When("she completes her professional profile")
    public void sheCompletesHerProfessionalProfile(List<ProviderProfile> profiles) {
        provider.attemptsTo(CompleteTheProfile.withTheInformationOf(profiles.get(0)));
    }

    @Then("she should be able to manage her services")
    public void sheShouldBeAbleToManageHerServices() {
        provider.should(seeThat(ServicesPageValidation.isAvailable()));
    }

    @When("she creates the category {string}")
    public void sheCreatesTheCategory(String category) {
        categoryName = UniqueData.withTimestamp(category);
        provider.attemptsTo(CreateTheCategory.named(categoryName));
    }

    @Then("she should see the category in her categories list")
    public void sheShouldSeeTheCategoryInHerCategoriesList() {
        provider.should(seeThat(CategoriesListText.displayed(), containsString(categoryName)));
    }

    @When("she creates a service in that category")
    public void sheCreatesAServiceInThatCategory(List<ServiceOffer> offers) {
        serviceOffer = UniqueData.makeUnique(offers.get(0), categoryName);
        provider.attemptsTo(CreateTheService.withTheInformationOf(serviceOffer));
    }

    @Then("she should see the service in her services table")
    public void sheShouldSeeTheServiceInHerServicesTable() {
        provider.should(seeThat(ServiceInTheServicesTable.isListed(serviceOffer.getName())));
    }

    @When("she defines the working hours of the service for tomorrow's weekday")
    public void sheDefinesTheWorkingHoursOfTheServiceForTomorrowsWeekday(List<WorkingHours> hours) {
        provider.attemptsTo(DefineTheSchedule.ofTheService(serviceOffer.getName(), hours.get(0)));
    }

    @Then("she should see the schedule message {string}")
    public void sheShouldSeeTheScheduleMessage(String expectedMessage) {
        provider.should(seeThat(ScheduleMessage.text(), equalTo(expectedMessage)));
    }

    @When("she sets the capacity of the service to {int} reservations per time slot")
    public void sheSetsTheCapacityOfTheServiceTo(int capacity) {
        provider.attemptsTo(SetTheCapacity.ofTheService(serviceOffer.getName(), String.valueOf(capacity)));
    }

    @Then("she should see the capacity message {string}")
    public void sheShouldSeeTheCapacityMessage(String expectedMessage) {
        provider.should(seeThat(CapacityMessage.text(), equalTo(expectedMessage)));
    }

    @When("she logs out of the platform")
    public void sheLogsOutOfThePlatform() {
        provider.attemptsTo(LogOut.ofThePlatform());
    }

    @Then("she should see the guest menu")
    public void sheShouldSeeTheGuestMenu() {
        provider.should(seeThat(GuestMenuValidation.isDisplayed()));
    }

    // ------------------------------------------------------------------ client: finds and books the service

    @When("the client registers an account")
    public void theClientRegistersAnAccount(List<Account> accounts) {
        clientAccount = UniqueData.makeUnique(accounts.get(0));
        client.attemptsTo(RegisterAsClient.withTheAccount(clientAccount));
    }

    @When("he logs in with his new account")
    public void heLogsInWithHisNewAccount() {
        client.attemptsTo(LogIn.withTheAccount(clientAccount));
    }

    @Then("he should see the client menu")
    public void heShouldSeeTheClientMenu() {
        client.should(seeThat(ClientMenuValidation.isDisplayed()));
    }

    @When("he searches the service in the catalog")
    public void heSearchesTheServiceInTheCatalog() {
        client.attemptsTo(FindTheService.inTheCatalog(serviceOffer.getName()));
    }

    @Then("he should see the service card in the catalog")
    public void heShouldSeeTheServiceCardInTheCatalog() {
        client.should(seeThat(ServiceCardValidation.isDisplayed(serviceOffer.getName())));
    }

    @When("he checks the availability of the service for tomorrow")
    public void heChecksTheAvailabilityOfTheServiceForTomorrow() {
        client.attemptsTo(CheckTheAvailability.ofTheServiceForTomorrow(serviceOffer.getName()));
    }

    @Then("he should see the time slot {string} available")
    public void heShouldSeeTheTimeSlotAvailable(String startTime) {
        client.should(seeThat(TimeSlotValidation.isAvailable(startTime)));
    }

    @When("he books the time slot {string}")
    public void heBooksTheTimeSlot(String startTime) {
        client.attemptsTo(BookTheTimeSlot.startingAt(startTime));
    }

    @When("he views his reservations")
    public void heViewsHisReservations() {
        client.attemptsTo(ViewMyReservations.asClient());
    }

    @Then("he should see his reservation with the state {string}")
    public void heShouldSeeHisReservationWithTheState(String expectedState) {
        client.should(seeThat(ClientReservationState.of(serviceOffer.getName()), equalTo(expectedState)));
    }

    @When("he logs out of the platform")
    public void heLogsOutOfThePlatform() {
        client.attemptsTo(LogOut.ofThePlatform());
    }

    @Then("he should see the guest menu")
    public void heShouldSeeTheGuestMenu() {
        client.should(seeThat(GuestMenuValidation.isDisplayed()));
    }

    // ------------------------------------------------------------------ provider: receives and confirms

    @When("she logs in again with her account")
    public void sheLogsInAgainWithHerAccount() {
        provider.attemptsTo(LogIn.withTheAccount(providerAccount));
    }

    @When("she reviews her notifications")
    public void sheReviewsHerNotifications() {
        provider.attemptsTo(ReviewTheNotifications.asProvider());
    }

    @Then("she should see the notification {string}")
    public void sheShouldSeeTheNotification(String expectedLabel) {
        provider.should(seeThat(NewBookingNotification.label(), equalTo(expectedLabel)));
    }

    @When("she views her agenda")
    public void sheViewsHerAgenda() {
        provider.attemptsTo(ViewTheAgenda.asProvider());
    }

    @When("she confirms the reservation of the client")
    public void sheConfirmsTheReservationOfTheClient() {
        provider.attemptsTo(ConfirmTheReservation.ofTheService(serviceOffer.getName()));
    }

    @Then("she should see the status message containing {string}")
    public void sheShouldSeeTheStatusMessageContaining(String expectedText) {
        provider.should(seeThat(StatusChangeMessage.text(), containsString(expectedText)));
    }

    @Then("she should see the reservation with the state {string}")
    public void sheShouldSeeTheReservationWithTheState(String expectedState) {
        provider.should(seeThat(AgendaReservationState.of(serviceOffer.getName()), equalTo(expectedState)));
    }
}
