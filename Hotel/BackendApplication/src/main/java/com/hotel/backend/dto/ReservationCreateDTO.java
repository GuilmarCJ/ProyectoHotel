package com.hotel.backend.dto;

import jakarta.validation.constraints.*;
import lombok.Data;
import java.time.LocalDate;

@Data
public class ReservationCreateDTO {
    @NotBlank(message = "El nombre del cliente es obligatorio")
    private String customerName;

    @NotNull(message = "La fecha de entrada es obligatoria")
    private LocalDate checkInDate;

    @NotNull(message = "La fecha de salida es obligatoria")
    private LocalDate checkOutDate;

    @NotNull(message = "El ID de la habitación es obligatorio")
    private Long roomId;
}