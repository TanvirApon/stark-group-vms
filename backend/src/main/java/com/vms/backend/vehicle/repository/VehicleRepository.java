package com.vms.backend.vehicle.repository;

import com.vms.backend.vehicle.entity.Vehicle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.Optional;

public interface VehicleRepository extends
        JpaRepository<Vehicle,Long> ,
        JpaSpecificationExecutor<Vehicle> {

    // Check whether a vehicle number already exists
    boolean existsByVehicleNumberIgnoreCase(String vehicleNumber);

    // Find vehicle using registration number
    Optional<Vehicle> findByVehicleNumberIgnoreCase(String vehicleNumber);

    // Search vehicles by brand
    java.util.List<Vehicle> findByBrandContainingIgnoreCase(String brand);

    // Search vehicles by model
    java.util.List<Vehicle> findByModelContainingIgnoreCase(String model);

}
