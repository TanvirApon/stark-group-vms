package com.vms.backend.driver.dto;

import com.vms.backend.driver.entity.DriverStatus;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;


@Getter
@Setter
@NoArgsConstructor

public class DriverFilterRequest {

    private String search;

    private DriverStatus status;

    private LocalDate licenseExpiryBefore;

    private LocalDate licenseExpiryAfter;

    private Integer page = 0;

    private Integer size = 10;

    private String sortBy = "createdAt";

    private String direction = "DESC";
}
