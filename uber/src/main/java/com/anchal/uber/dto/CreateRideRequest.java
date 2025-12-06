package com.anchal.uber.dto;

import jakarta.validation.constraints.NotBlank;

public class CreateRideRequest {
    @NotBlank(message = "Pickup is required")
    private String pickupLocation;
    @NotBlank(message = "Drop is required")
    private String dropLocation;
    // getters/setters
}
