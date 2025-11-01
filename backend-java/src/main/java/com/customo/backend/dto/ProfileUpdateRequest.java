package com.customo.backend.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class ProfileUpdateRequest {
    @NotBlank(message = "First name is required")
    @Size(max = 50, message = "First name must not exceed 50 characters")
    public String firstName;

    @NotBlank(message = "Last name is required")
    @Size(max = 50, message = "Last name must not exceed 50 characters")
    public String lastName;

    @Size(max = 20, message = "Phone must not exceed 20 characters")
    public String phone;

    @Size(max = 100, message = "Company must not exceed 100 characters")
    public String company;
}
