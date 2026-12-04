package com.vms.backend.vehicle.dto;

import com.vms.backend.vehicle.entity.FuelType;
import com.vms.backend.vehicle.entity.VehicleStatus;
import com.vms.backend.vehicle.entity.VehicleType;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class VehicleResponse {

    private Long id;

    private String vehicleNumber;

    private String brand;

    private String model;

    private Integer manufacturingYear;

    private String color;

    private VehicleType vehicleType;

    private FuelType fuelType;

    private VehicleStatus status;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}
