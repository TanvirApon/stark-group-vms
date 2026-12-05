package com.vms.backend.assignment.entity;

import com.vms.backend.driver.entity.Driver;
import com.vms.backend.vehicle.entity.Vehicle;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
@Table( name = "assignments",
        indexes = {
                @Index(name = "idx_assignment_driver",
                        columnList = "driver_id"),
                @Index( name = "idx_assignment_vehicle",
                        columnList = "vehicle_id"),
                @Index( name = "idx_assignment_status",
                        columnList = "status" ) }
        )
public class Assignment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn( name = "driver_id", nullable = false,
            foreignKey = @ForeignKey(name = "fk_assignment_driver") )
    private Driver driver;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn( name = "vehicle_id", nullable = false,
            foreignKey = @ForeignKey(name = "fk_assignment_vehicle") )
    private Vehicle vehicle;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private AssignmentStatus status = AssignmentStatus.ACTIVE;

    @Column(name = "assigned_at", nullable = false)
    private LocalDateTime assignedAt;

    @Column(name = "unassigned_at")
    private LocalDateTime unassignedAt;

    @Column(length = 500)
    private String notes;

    @PrePersist
    protected void onCreate() {
        this.assignedAt = LocalDateTime.now();
    }
}
