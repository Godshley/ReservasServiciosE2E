package co.com.udea.fabrica.reservas.utils;

import java.time.LocalDate;

public final class BookingDate {

    private static final int DAYS_AHEAD = 1;

    private BookingDate() {
    }

    public static String tomorrowAsIsoDate() {
        return tomorrow().toString();
    }

    public static String tomorrowAsWeekdayNumber() {
        return String.valueOf(tomorrow().getDayOfWeek().getValue());
    }

    private static LocalDate tomorrow() {
        return LocalDate.now().plusDays(DAYS_AHEAD);
    }
}