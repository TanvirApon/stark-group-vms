package com.vms.backend.assignment.service;

import com.vms.backend.assignment.dto.AssignmentCreateRequest;
import com.vms.backend.assignment.dto.AssignmentResponse;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public interface AssignmentService {

    AssignmentResponse assignVehicle(AssignmentCreateRequest request);

    AssignmentResponse getAssignmentById(Long id);

    List<AssignmentResponse> getAllActiveAssignments();

    List<AssignmentResponse> getDriverAssignmentHistory(Long driverId);

    List<AssignmentResponse> getVehicleAssignmentHistory(Long vehicleId);

    AssignmentResponse unassignVehicle(Long assignmentId);
}
