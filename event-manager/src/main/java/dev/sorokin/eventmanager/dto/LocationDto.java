package dev.sorokin.eventmanager.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import dev.sorokin.eventmanager.validation.ValidationGroups;
import jakarta.validation.constraints.*;
import lombok.Builder;
import lombok.Data;


public record LocationDto (
        @JsonProperty(access = JsonProperty.Access.READ_ONLY)
        Long id,
        @NotBlank(groups = ValidationGroups.OnCreate.class, message = "name cannot be empty")
        String name,
        @NotBlank(groups = ValidationGroups.OnCreate.class, message = "address cannot be empty")
        String address,
        @NotNull(groups = ValidationGroups.OnCreate.class, message = "capacity cannot be empty")
        @PositiveOrZero(message = "capacity must be >= 0")
        Integer capacity
    ){}
