package com.vms.backend.driver.repository;

import com.vms.backend.driver.entity.Driver;
import com.vms.backend.driver.entity.DriverStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface DriverRepository extends JpaRepository<Driver,Long>,
        JpaSpecificationExecutor<Driver> {

    // Duplicate license check
    boolean existsByLicenseNumberIgnoreCase(String licenseNumber);

    // Find driver by license number
    Optional<Driver> findByLicenseNumberIgnoreCase(String licenseNumber);

    // Search by name, phone or license number
    Page<Driver> findByFullNameContainingIgnoreCaseOrPhoneNumberContainingOrLicenseNumberContainingIgnoreCase(
            String fullName,
            String phoneNumber,
            String licenseNumber,
            Pageable pageable );

    // Filter by status
    Page<Driver> findByStatus(
            DriverStatus status,
            Pageable pageable );

    // Filter by license expiry date
    Page<Driver> findByLicenseExpiryDateLessThanEqual(
            LocalDate date,
            Pageable pageable );

    Page<Driver> findByLicenseExpiryDateGreaterThanEqual(
            LocalDate date,
            Pageable pageable );

    // Filter by status and expiry date
    Page<Driver> findByStatusAndLicenseExpiryDateLessThanEqual(
            DriverStatus status,
            LocalDate date,
            Pageable pageable );

    Page<Driver> findByStatusAndLicenseExpiryDateGreaterThanEqual(
            DriverStatus status,
            LocalDate date,
            Pageable pageable );

    // Filter by expiry date range
    Page<Driver> findByLicenseExpiryDateBetween(
            LocalDate startDate,
            LocalDate endDate,
            Pageable pageable );

    // Filter by status and expiry date range
    Page<Driver> findByStatusAndLicenseExpiryDateBetween(
            DriverStatus status,
            LocalDate startDate,
            LocalDate endDate,
            Pageable pageable );
}
