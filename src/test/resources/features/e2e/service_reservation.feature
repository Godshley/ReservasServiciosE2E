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

    # The client finds the service and books it (HU-01, HU-03, HU-09, HU-14, HU-15, HU-16)
    When the client registers an account
      | name   | lastName | email                | password   |
      | Camilo | Torres   | camilo@reservas.test | Camilo123! |
    And he logs in with his new account
    Then he should see the client menu
    When he searches the service in the catalog
    Then he should see the service card in the catalog
    When he checks the availability of the service for tomorrow
    Then he should see the time slot "09:00" available
    When he books the time slot "09:00"
    And he views his reservations
    Then he should see his reservation with the state "Active"
    When he logs out of the platform
    Then he should see the guest menu

    # The provider receives the notification and confirms the reservation (HU-03, HU-15, HU-16, HU-18)
    When she logs in again with her account
    And she reviews her notifications
    Then she should see the notification "New booking"
    When she views her agenda
    And she confirms the reservation of the client
    Then she should see the status message containing "is now Confirmed"
    And she should see the reservation with the state "Confirmed"
    When she logs out of the platform
    Then she should see the guest menu