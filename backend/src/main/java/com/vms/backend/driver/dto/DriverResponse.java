package com.vms.backend.driver.dto;

import com.vms.backend.driver.entity.DriverStatus;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class DriverResponse {
    private Long id;

    private String fullName;

    private String phoneNumber;

    private String licenseNumber;

    private LocalDate licenseExpiryDate;

    private String address;

    private DriverStatus status;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}
