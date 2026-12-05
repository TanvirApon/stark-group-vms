package com.vms.backend.driver.mapper;

import com.vms.backend.driver.dto.DriverCreateRequest;
import com.vms.backend.driver.dto.DriverResponse;
import com.vms.backend.driver.dto.DriverUpdateRequest;
import com.vms.backend.driver.entity.Driver;
import lombok.Getter;
import org.springframework.stereotype.Component;

@Component
public class DriverMapper {

    // Create Request DTO -> Driver Entity
    public Driver toEntity(DriverCreateRequest request) {

        Driver driver = new Driver();

        driver.setFullName(request.getFullName().trim());
        driver.setPhoneNumber(request.getPhoneNumber().trim());
        driver.setLicenseNumber(request.getLicenseNumber().trim());
        driver.setLicenseExpiryDate(request.getLicenseExpiryDate());
        driver.setAddress(request.getAddress());

        return driver;
    }

    // Update Request DTO -> Existing Driver Entity
    public void updateEntity( DriverUpdateRequest request, Driver driver)
    {
        driver.setFullName(request.getFullName().trim());
        driver.setPhoneNumber(request.getPhoneNumber().trim());
        driver.setLicenseNumber(request.getLicenseNumber().trim());
        driver.setLicenseExpiryDate(request.getLicenseExpiryDate());
        driver.setAddress(request.getAddress());
    }

    // Driver Entity -> Response DTO
    public DriverResponse toResponse(Driver driver) {

        return new DriverResponse(
                driver.getId(),
                driver.getFullName(),
                driver.getPhoneNumber(),
                driver.getLicenseNumber(),
                driver.getLicenseExpiryDate(),
                driver.getAddress(),
                driver.getStatus(),
                driver.getCreatedAt(),
                driver.getUpdatedAt() );
    }
}
