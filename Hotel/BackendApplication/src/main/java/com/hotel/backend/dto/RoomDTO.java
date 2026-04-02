package com.hotel.backend.dto;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class RoomDTO {
    private Long id;
    private String number;
    private String type;
    private BigDecimal price;
    private Boolean available;
}