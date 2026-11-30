package co.com.udea.fabrica.reservas.utils;

import co.com.udea.fabrica.reservas.models.Account;
import co.com.udea.fabrica.reservas.models.ServiceOffer;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public final class UniqueData {

    private static final DateTimeFormatter TIMESTAMP_FORMAT = DateTimeFormatter.ofPattern("MMddHHmmss");
    private static final String EMAIL_SEPARATOR = "@";
    private static final String WORD_SEPARATOR = " ";

    private UniqueData() {
    }

    public static Account makeUnique(Account account) {
        return new Account(account.getName(), account.getLastName(), emailWithTimestamp(account.getEmail()),
                account.getPassword(), account.getProviderType());
    }

    public static ServiceOffer makeUnique(ServiceOffer offer, String category) {
        return new ServiceOffer(withTimestamp(offer.getName()), offer.getDescription(), category,
                offer.getDurationInMinutes(), offer.getPrice(), offer.getResource());
    }

    public static String withTimestamp(String baseValue) {
        return baseValue + WORD_SEPARATOR + timestamp();
    }

    private static String emailWithTimestamp(String email) {
        int separatorIndex = email.indexOf(EMAIL_SEPARATOR);
        return email.substring(0, separatorIndex) + timestamp() + email.substring(separatorIndex);
    }

    private static String timestamp() {
        return LocalDateTime.now().format(TIMESTAMP_FORMAT);
    }
}