package com.vms.backend.assignment.dto;

import com.vms.backend.assignment.entity.AssignmentStatus;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AssignmentResponse {

    private Long id;

    private Long driverId;
    private String driverName;

    private Long vehicleId;
    private String vehicleNumber;

    private AssignmentStatus status;

    private LocalDateTime assignedAt;
    private LocalDateTime unassignedAt;

    private String notes;
}
