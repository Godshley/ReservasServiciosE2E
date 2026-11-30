Feature: Service reservation from the provider's offer to the booking confirmation
  As a service provider and as a client of the reservations platform
  I need a service published by the provider to be booked by the client and confirmed by the provider
  To make sure the whole reservation flow works from the first registration to the confirmation

  Scenario: A client books a published service and the provider confirms the reservation
    # The provider publishes a service that can be booked (HU-01, HU-03, HU-02, HU-07, HU-08, HU-12, HU-21)
    Given that the provider is on the platform home page
    And the provider registers an account
      | name  | lastName | email               | password   | providerType |
      | Paula | Gomez    | paula@reservas.test | Paula1234! | Barbero      |
    And she logs in with her new account
    Then she should see the provider menu
    When she completes her professional profile
      | providerType | phone      | specialNotes            |
      | Barbero      | 3001234567 | Ten years of experience |
    Then she should be able to manage her services
    When she creates the category "Hair care"
    Then she should see the category in her categories list
    When she creates a service in that category
      | name            | description                    | durationInMinutes | price | resource       |
      | Premium haircut | Haircut with wash and styling  | 60                | 50000 | Barber chair 1 |
    Then she should see the service in her services table
    When she defines the working hours of the service for tomorrow's weekday
      | startTime | endTime |
      | 09:00     | 10:00   |
    Then she should see the schedule message "Week saved."
    When she sets the capacity of the service to 2 reservations per time slot
    Then she should see the capacity message "Capacity updated to 2 per time slot."
    When she logs out of the platform
    Then she should see the guest menu