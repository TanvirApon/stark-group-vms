package com.vms.backend.assignment.repository;

import com.vms.backend.assignment.entity.Assignment;
import com.vms.backend.assignment.entity.AssignmentStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AssignmentRepository extends JpaRepository<Assignment, Long>
{
    // Check whether a driver already has an active assignment
    boolean existsByDriver_IdAndStatus(Long driverId, AssignmentStatus status );

    // Check whether a vehicle already has an active assignment
    boolean existsByVehicle_IdAndStatus( Long vehicleId, AssignmentStatus status );

    // Get driver's complete assignment history
    List<Assignment> findByDriver_IdOrderByAssignedAtDesc(Long driverId);

    // Get vehicle's complete assignment history
    List<Assignment> findByVehicle_IdOrderByAssignedAtDesc(Long vehicleId);

    // Get all active assignments
    List<Assignment> findByStatusOrderByAssignedAtDesc( AssignmentStatus status);
}
