package co.com.udea.fabrica.reservas.models;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class ServiceOffer {
    private final String name;
    private final String description;
    private final String category;
    private final String durationInMinutes;
    private final String price;
    private final String resource;
}
