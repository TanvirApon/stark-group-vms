package com.vms.backend.vehicle.dto;


import com.vms.backend.vehicle.entity.FuelType;
import com.vms.backend.vehicle.entity.VehicleType;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class VehicleCreateRequest {

    @NotBlank(message = "Vehicle number is required")
    @Size(max = 50, message = "Vehicle number cannot exceed 50 characters")
    private String vehicleNumber;

    @NotBlank(message = "Brand is required")
    @Size(max = 100)
    private String brand;

    @NotBlank(message = "Model is required")
    @Size(max = 100)
    private String model;

    @NotNull(message = "Manufacturing year is required")
    @Min(value = 1900, message = "Invalid manufacturing year")
    @Max(value = 2100, message = "Invalid manufacturing year")
    private Integer manufacturingYear;

    @Size(max = 50)
    private String color;

    @NotNull(message = "Vehicle type is required")
    private VehicleType vehicleType;

    private FuelType fuelType;
}
