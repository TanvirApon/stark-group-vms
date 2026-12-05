package com.vms.backend.driver.service;

import com.vms.backend.driver.dto.DriverCreateRequest;
import com.vms.backend.driver.dto.DriverFilterRequest;
import com.vms.backend.driver.dto.DriverResponse;
import com.vms.backend.driver.dto.DriverUpdateRequest;
import org.springframework.data.domain.Page;

public interface DriverService {

    DriverResponse createDriver(DriverCreateRequest request);

    DriverResponse getDriverById(Long id);

    Page<DriverResponse> getAllDrivers(DriverFilterRequest filter);

    DriverResponse updateDriver(Long id, DriverUpdateRequest request);

    void deleteDriver(Long id);
}
