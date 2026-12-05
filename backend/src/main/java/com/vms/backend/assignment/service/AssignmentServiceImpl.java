package com.vms.backend.assignment.service;

import com.vms.backend.assignment.dto.AssignmentCreateRequest;
import com.vms.backend.assignment.dto.AssignmentResponse;
import com.vms.backend.assignment.entity.Assignment;
import com.vms.backend.assignment.entity.AssignmentStatus;
import com.vms.backend.assignment.mapper.AssignmentMapper;
import com.vms.backend.assignment.repository.AssignmentRepository;
import com.vms.backend.common.exception.DuplicateResourceException;
import com.vms.backend.common.exception.ResourceNotFoundException;
import com.vms.backend.driver.entity.Driver;
import com.vms.backend.driver.entity.DriverStatus;
import com.vms.backend.driver.repository.DriverRepository;
import com.vms.backend.vehicle.entity.Vehicle;
import com.vms.backend.vehicle.entity.VehicleStatus;
import com.vms.backend.vehicle.repository.VehicleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AssignmentServiceImpl implements AssignmentService {

    private final AssignmentRepository assignmentRepository;
    private final DriverRepository driverRepository;
    private final VehicleRepository vehicleRepository;
    private final AssignmentMapper assignmentMapper;

    // Assign a vehicle to a driver
    @Override
    @Transactional
    public AssignmentResponse assignVehicle(
            AssignmentCreateRequest request
    ) {

        Driver driver = findDriverById(request.getDriverId());

        Vehicle vehicle = findVehicleById(request.getVehicleId());

        // Driver must be active
        if (driver.getStatus() != DriverStatus.ACTIVE) {
            throw new IllegalArgumentException(
                    "Cannot assign an inactive driver"
            );
        }

        // Vehicle must be active
        if (vehicle.getStatus() != VehicleStatus.ACTIVE) {
            throw new IllegalArgumentException(
                    "Cannot assign an inactive or maintenance vehicle"
            );
        }

        // Check driver's existing active assignment
        boolean driverAlreadyAssigned =
                assignmentRepository.existsByDriver_IdAndStatus(
                        driver.getId(),
                        AssignmentStatus.ACTIVE
                );

        if (driverAlreadyAssigned) {
            throw new DuplicateResourceException(
                    "This driver already has an active vehicle assignment"
            );
        }

        // Check vehicle's existing active assignment
        boolean vehicleAlreadyAssigned =
                assignmentRepository.existsByVehicle_IdAndStatus(
                        vehicle.getId(),
                        AssignmentStatus.ACTIVE
                );

        if (vehicleAlreadyAssigned) {
            throw new DuplicateResourceException(
                    "This vehicle is already assigned to another driver"
            );
        }

        Assignment assignment = assignmentMapper.toEntity(request);

        assignment.setDriver(driver);
        assignment.setVehicle(vehicle);
        assignment.setStatus(AssignmentStatus.ACTIVE);

        Assignment savedAssignment =
                assignmentRepository.save(assignment);

        return assignmentMapper.toResponse(savedAssignment);
    }

    // Get assignment by ID
    @Override
    @Transactional(readOnly = true)
    public AssignmentResponse getAssignmentById(Long id) {

        Assignment assignment = findAssignmentById(id);

        return assignmentMapper.toResponse(assignment);
    }

    // Get all active assignments
    @Override
    @Transactional(readOnly = true)
    public List<AssignmentResponse> getAllActiveAssignments() {

        return assignmentRepository
                .findByStatusOrderByAssignedAtDesc(
                        AssignmentStatus.ACTIVE)
                .stream()
                .map(assignmentMapper::toResponse)
                .toList();
    }

    // Get driver's assignment history
    @Override
    @Transactional(readOnly = true)
    public List<AssignmentResponse> getDriverAssignmentHistory( Long driverId)
    {
        findDriverById(driverId);
        return assignmentRepository
                .findByDriver_IdOrderByAssignedAtDesc(driverId)
                .stream()
                .map(assignmentMapper::toResponse)
                .toList();
    }

    // Get vehicle's assignment history
    @Override
    @Transactional(readOnly = true)
    public List<AssignmentResponse> getVehicleAssignmentHistory(Long vehicleId)
    {
        findVehicleById(vehicleId);
        return assignmentRepository
                .findByVehicle_IdOrderByAssignedAtDesc(vehicleId)
                .stream()
                .map(assignmentMapper::toResponse)
                .toList();
    }

    // Unassign a vehicle
    @Override
    @Transactional
    public AssignmentResponse unassignVehicle(Long assignmentId) {

        Assignment assignment = findAssignmentById(assignmentId);

        // If already completed, return the existing result
        if (assignment.getStatus() == AssignmentStatus.COMPLETED) {
            return assignmentMapper.toResponse(assignment);
        }

        assignment.setStatus(AssignmentStatus.COMPLETED);
        assignment.setUnassignedAt(LocalDateTime.now());

        Assignment updatedAssignment =
                assignmentRepository.save(assignment);

        return assignmentMapper.toResponse(updatedAssignment);
    }

    // Find driver
    private Driver findDriverById(Long id) {

        return driverRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Driver not found with ID: " + id
                ));
    }

    // Find vehicle
    private Vehicle findVehicleById(Long id) {
        return vehicleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Vehicle not found with ID: " + id
                ));
    }

    // Find assignment
    private Assignment findAssignmentById(Long id) {

        return assignmentRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("Assignment not found with ID: " + id ));
    }
}
