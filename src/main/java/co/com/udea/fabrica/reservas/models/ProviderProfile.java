package co.com.udea.fabrica.reservas.models;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class ProviderProfile {
    private final String providerType;
    private final String phone;
    private final String specialNotes;
}
