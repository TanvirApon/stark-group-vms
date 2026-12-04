package com.vms.backend.vehicle.mapper;

import com.vms.backend.vehicle.dto.VehicleCreateRequest;
import com.vms.backend.vehicle.dto.VehicleResponse;
import com.vms.backend.vehicle.dto.VehicleUpdateRequest;
import com.vms.backend.vehicle.entity.Vehicle;
import org.springframework.stereotype.Component;

@Component
public class VehicleMapper {

    // Create Request -> Entity
    public Vehicle toEntity(VehicleCreateRequest request) {
        Vehicle vehicle = new Vehicle();
        vehicle.setVehicleNumber(request.getVehicleNumber().trim());
        vehicle.setBrand(request.getBrand().trim());
        vehicle.setModel(request.getModel().trim());
        vehicle.setManufacturingYear(request.getManufacturingYear());
        vehicle.setColor(request.getColor());
        vehicle.setVehicleType(request.getVehicleType());
        vehicle.setFuelType(request.getFuelType());

        return vehicle;
    }

    // Update Request -> Existing Entity
    public void updateEntity(VehicleUpdateRequest request, Vehicle vehicle) {
        vehicle.setVehicleNumber(request.getVehicleNumber().trim());
        vehicle.setBrand(request.getBrand().trim());
        vehicle.setModel(request.getModel().trim());
        vehicle.setManufacturingYear(request.getManufacturingYear());
        vehicle.setColor(request.getColor());
        vehicle.setVehicleType(request.getVehicleType());
        vehicle.setFuelType(request.getFuelType());
    }

    // Entity -> Response DTO
    public VehicleResponse toResponse(Vehicle vehicle) {
        return new VehicleResponse(
                vehicle.getId(),
                vehicle.getVehicleNumber(),
                vehicle.getBrand(),
                vehicle.getModel(),
                vehicle.getManufacturingYear(),
                vehicle.getColor(),
                vehicle.getVehicleType(),
                vehicle.getFuelType(),
                vehicle.getStatus(),
                vehicle.getCreatedAt(),
                vehicle.getUpdatedAt());
    }

}
