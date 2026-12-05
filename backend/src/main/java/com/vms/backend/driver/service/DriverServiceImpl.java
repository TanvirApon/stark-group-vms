package com.vms.backend.driver.service;

import com.vms.backend.common.exception.DuplicateResourceException;
import com.vms.backend.common.exception.ResourceNotFoundException;
import com.vms.backend.driver.dto.DriverCreateRequest;
import com.vms.backend.driver.dto.DriverFilterRequest;
import com.vms.backend.driver.dto.DriverResponse;
import com.vms.backend.driver.dto.DriverUpdateRequest;
import com.vms.backend.driver.entity.Driver;
import com.vms.backend.driver.entity.DriverStatus;
import com.vms.backend.driver.mapper.DriverMapper;
import com.vms.backend.driver.repository.DriverRepository;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;

@Service
@RequiredArgsConstructor
public class DriverServiceImpl implements DriverService {

    private final DriverRepository driverRepository;
    private final DriverMapper driverMapper;

    @Override
    @Transactional
    public DriverResponse createDriver(DriverCreateRequest request) {
        String licenseNumber = request.getLicenseNumber().trim();

        if (driverRepository.existsByLicenseNumberIgnoreCase(licenseNumber)) {
            throw new DuplicateResourceException("A driver with this license number already exists");
        }

        Driver driver = driverMapper.toEntity(request);
        Driver savedDriver = driverRepository.save(driver);
        return driverMapper.toResponse(savedDriver);
    }

    @Override
    @Transactional(readOnly = true)
    public DriverResponse getDriverById(Long id) {
        Driver driver = findDriverById(id);
        return driverMapper.toResponse(driver);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<DriverResponse> getAllDrivers(DriverFilterRequest filter) {

        Sort.Direction direction;

        try {
            direction = Sort.Direction.fromString(filter.getDirection());
        }
        catch (IllegalArgumentException exception) {
            direction = Sort.Direction.DESC;
        }

        String sortBy = filter.getSortBy();

        if (sortBy == null || !sortBy.matches(
                "id|fullName|phoneNumber|licenseExpiryDate|createdAt|updatedAt"))
        {
            sortBy = "createdAt";
        }

        int page = filter.getPage() == null || filter.getPage() < 0 ?
                0 : filter.getPage();

        int size = filter.getSize() == null || filter.getSize() < 1 ?
                10 : Math.min(filter.getSize(), 100);

        Pageable pageable = PageRequest.of( page, size, Sort.by(direction, sortBy));

        String search = filter.getSearch() == null ? "" : filter.getSearch().trim();

        DriverStatus status = filter.getStatus();

        LocalDate expiryBefore = filter.getLicenseExpiryBefore();
        LocalDate expiryAfter = filter.getLicenseExpiryAfter();

        Page<Driver> drivers;
        // Search by name, phone or license number
        if (!search.isBlank()) {
            if (status != null || expiryBefore != null || expiryAfter != null) {
                throw new IllegalArgumentException(
                        "Search cannot be combined with other filters yet"
                );
            }
            drivers = driverRepository
                    .findByFullNameContainingIgnoreCaseOrPhoneNumberContainingOrLicenseNumberContainingIgnoreCase(search, search, search, pageable );
        }

        // Status + Expiry date range
        else if (status != null && expiryBefore != null && expiryAfter != null) {

            drivers = driverRepository
                    .findByStatusAndLicenseExpiryDateBetween( status, expiryAfter, expiryBefore, pageable );
        }

        // Status + Expiry before
        else if (status != null && expiryBefore != null) {

            drivers = driverRepository
                    .findByStatusAndLicenseExpiryDateLessThanEqual( status, expiryBefore, pageable );
        }

        // Status + Expiry after
        else if (status != null && expiryAfter != null) {

            drivers = driverRepository
                    .findByStatusAndLicenseExpiryDateGreaterThanEqual( status, expiryAfter, pageable);
        }

        // Expiry date range
        else if (expiryBefore != null && expiryAfter != null) {
            drivers = driverRepository
                    .findByLicenseExpiryDateBetween( expiryAfter, expiryBefore, pageable);
        }
        // Status only
        else if (status != null) {
            drivers = driverRepository.findByStatus(status, pageable);
        }
        // Expiry before only
        else if (expiryBefore != null) {

            drivers = driverRepository .findByLicenseExpiryDateLessThanEqual(
                            expiryBefore, pageable );
        }

        // Expiry after only
        else if (expiryAfter != null) {
            drivers = driverRepository
                    .findByLicenseExpiryDateGreaterThanEqual(expiryAfter, pageable);
        }

        // No filter
        else {
            drivers = driverRepository.findAll(pageable);
        }
        return drivers.map(driverMapper::toResponse);
    }

    @Override
    @Transactional
    public DriverResponse updateDriver(Long id, DriverUpdateRequest request) {

        Driver driver = findDriverById(id);

        String newLicenseNumber = request.getLicenseNumber().trim();

        boolean licenseExists = driverRepository.existsByLicenseNumberIgnoreCase(newLicenseNumber);

        boolean sameLicenseNumber = driver.getLicenseNumber()
                .equalsIgnoreCase(newLicenseNumber);

        if (licenseExists && !sameLicenseNumber) {
            throw new DuplicateResourceException("A driver with this license number already exists");
        }
        driverMapper.updateEntity(request, driver);
        Driver updatedDriver = driverRepository.save(driver);

        return driverMapper.toResponse(updatedDriver);
    }

    @Override
    @Transactional
    public void deleteDriver(Long id) {
        Driver driver = findDriverById(id);
        driverRepository.delete(driver);

    }

    private Driver findDriverById(Long id) {
        return driverRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("Driver not found with ID: " + id));
    }
}
