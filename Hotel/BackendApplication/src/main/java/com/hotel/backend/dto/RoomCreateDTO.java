package com.hotel.backend.dto;

import jakarta.validation.constraints.*;
import lombok.Data;
import java.math.BigDecimal;

@Data
public class RoomCreateDTO {
    @NotBlank(message = "El número de habitación es obligatorio")
    private String number;

    @NotBlank(message = "El tipo de habitación es obligatorio")
    private String type;

    @NotNull(message = "El precio es obligatorio")
    @DecimalMin(value = "0.0", inclusive = false, message = "El precio debe ser mayor que cero")
    private BigDecimal price;
}