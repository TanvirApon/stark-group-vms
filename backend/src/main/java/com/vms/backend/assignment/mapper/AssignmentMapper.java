package com.vms.backend.assignment.mapper;

import com.vms.backend.assignment.dto.AssignmentCreateRequest;
import com.vms.backend.assignment.dto.AssignmentResponse;
import com.vms.backend.assignment.entity.Assignment;
import org.springframework.stereotype.Component;

@Component
public class AssignmentMapper {

    public Assignment toEntity(AssignmentCreateRequest request)
    {
        Assignment assignment = new Assignment();

        assignment.setNotes( request.getNotes() == null ?
                null : request.getNotes().trim() );

        return assignment;
    }

    public AssignmentResponse toResponse(Assignment assignment)
    {
        return new AssignmentResponse(
                assignment.getId(),
                assignment.getDriver().getId(),
                assignment.getDriver().getFullName(),
                assignment.getVehicle().getId(),
                assignment.getVehicle().getVehicleNumber(),
                assignment.getStatus(),
                assignment.getAssignedAt(),
                assignment.getUnassignedAt(),
                assignment.getNotes() );
    }
}
