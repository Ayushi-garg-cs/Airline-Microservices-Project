package com.ayushi.payload.request;

import com.ayushi.enums.AircraftStatus;
import jakarta.persistence.Column;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.*;

import java.time.LocalDate;

@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AircraftRequest {

    @NotNull(message = "Aircraft code is required")
    private String code;

    @NotNull(message = "Model is required")
    private String model;

    @NotNull(message = "Manufacturer is required")
    private String manufacturer;

    @NotNull(message = "Seating Capacity is required")
    @Positive(message = "Seating capacity must be positive")
    private Integer seatingCapacity;

    @Positive(message = "Economy Seats must be positive")
    private Integer economySeats;

    @Positive(message = "Premium Economy seats must be positive")
    private Integer premiumEconomySeats;

    @Positive(message = "Business Seats must be positive")
    private Integer businessSeats;

    @Positive(message = "First Class Seats must be positive")
    private Integer firstClassSeats;

    @Positive(message = "Range must be positive")
    private Integer rangeKm;

    @Positive(message = "Cruising Speed must be positive")
    private Integer cruisingSpeedKmh;

    @Positive(message = "Max Altitude must be positive")
    private Integer maxAltitudeFt;

    @Positive(message = "Year of Manufacture must be positive")
    private Integer yearOfManufacture;

    private LocalDate registrationDate;
    private LocalDate nextMaintenanceDate;

    @NotNull(message = "Status is required")
    private AircraftStatus status;

    @NotNull(message = "Availability status is required")
    private Boolean isAvailable;

    private Long currentAirportId;
}
