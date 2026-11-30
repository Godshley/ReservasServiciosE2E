package co.com.udea.fabrica.reservas.models;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class WorkingHours {
    private final String startTime;
    private final String endTime;
}
