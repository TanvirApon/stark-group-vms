package com.vms.backend.vehicle.repository;

import com.vms.backend.vehicle.entity.Vehicle;
import com.vms.backend.vehicle.entity.VehicleStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;


@Repository
public interface VehicleRepository extends
        JpaRepository<Vehicle,Long> ,
        JpaSpecificationExecutor<Vehicle> {

    // Check whether a vehicle number already exists
    boolean existsByVehicleNumberIgnoreCase(String vehicleNumber);

    // Find vehicles by status
    List<Vehicle> findByStatus(VehicleStatus status);

    // Find vehicle using registration number
    Optional<Vehicle> findByVehicleNumberIgnoreCase(String vehicleNumber);

    // Search vehicles by brand
    List<Vehicle> findByBrandContainingIgnoreCase(String brand);

    // Search vehicles by model
    List<Vehicle> findByModelContainingIgnoreCase(String model);

}
