package com.vms.backend.assignment.controller;

import com.vms.backend.assignment.dto.AssignmentCreateRequest;
import com.vms.backend.assignment.dto.AssignmentResponse;
import com.vms.backend.assignment.service.AssignmentService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/assignments")
@RequiredArgsConstructor
@Validated
public class AssignmentController {

    private final AssignmentService assignmentService;

    // Assign vehicle to driver
    @PostMapping
    public ResponseEntity<AssignmentResponse> assignVehicle(
            @Valid @RequestBody AssignmentCreateRequest request
    ) {
        AssignmentResponse response =
                assignmentService.assignVehicle(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    // Get assignment by ID
    @GetMapping("/{id}")
    public ResponseEntity<AssignmentResponse> getAssignmentById(
            @PathVariable
            @Positive(message = "ID must be positive")
            Long id
    ) {
        AssignmentResponse response =
                assignmentService.getAssignmentById(id);

        return ResponseEntity.ok(response);
    }

    // Get all active assignments
    @GetMapping("/active")
    public ResponseEntity<List<AssignmentResponse>> getAllActiveAssignments() {

        List<AssignmentResponse> response =
                assignmentService.getAllActiveAssignments();

        return ResponseEntity.ok(response);
    }

    // Get driver's assignment history
    @GetMapping("/driver/{driverId}")
    public ResponseEntity<List<AssignmentResponse>> getDriverAssignmentHistory(
            @PathVariable
            @Positive(message = "Driver ID must be positive")
            Long driverId
    ) {
        List<AssignmentResponse> response =
                assignmentService.getDriverAssignmentHistory(driverId);

        return ResponseEntity.ok(response);
    }

    // Get vehicle's assignment history
    @GetMapping("/vehicle/{vehicleId}")
    public ResponseEntity<List<AssignmentResponse>> getVehicleAssignmentHistory(
            @PathVariable
            @Positive(message = "Vehicle ID must be positive")
            Long vehicleId
    ) {
        List<AssignmentResponse> response =
                assignmentService.getVehicleAssignmentHistory(vehicleId);

        return ResponseEntity.ok(response);
    }

    // Unassign vehicle
    @PatchMapping("/{id}/unassign")
    public ResponseEntity<AssignmentResponse> unassignVehicle(
            @PathVariable
            @Positive(message = "Assignment ID must be positive")
            Long id
    ) {
        AssignmentResponse response =
                assignmentService.unassignVehicle(id);

        return ResponseEntity.ok(response);
    }
}
