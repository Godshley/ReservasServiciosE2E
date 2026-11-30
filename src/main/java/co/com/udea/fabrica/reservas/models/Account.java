package co.com.udea.fabrica.reservas.models;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class Account {
    private final String name;
    private final String lastName;
    private final String email;
    private final String password;
    private final String providerType;
}