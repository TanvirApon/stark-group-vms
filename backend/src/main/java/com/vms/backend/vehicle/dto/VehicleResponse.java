package com.vms.backend.vehicle.dto;

import com.vms.backend.vehicle.entity.FuelType;
import com.vms.backend.vehicle.entity.VehicleStatus;
import com.vms.backend.vehicle.entity.VehicleType;

import java.time.LocalDateTime;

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
