package com.hotel.backend.dto;

import lombok.Data;
import java.time.LocalDate;

@Data
public class ReservationDTO {
    private Long id;
    private String customerName;
    private LocalDate checkInDate;
    private LocalDate checkOutDate;
    private RoomDTO room;
}