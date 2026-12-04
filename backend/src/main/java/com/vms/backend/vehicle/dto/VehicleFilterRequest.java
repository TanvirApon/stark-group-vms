package com.vms.backend.vehicle.dto;

import com.vms.backend.vehicle.entity.FuelType;
import com.vms.backend.vehicle.entity.VehicleStatus;
import com.vms.backend.vehicle.entity.VehicleType;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Getter
@Setter
@NoArgsConstructor
public class VehicleFilterRequest {

    private String search;

    private VehicleStatus status;

    private VehicleType vehicleType;

    private FuelType fuelType;

    private Integer page = 0;

    private Integer size = 10;

    private String sortBy = "createdAt";

    private String direction = "DESC";
}
