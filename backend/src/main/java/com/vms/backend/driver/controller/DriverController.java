package com.vms.backend.driver.controller;


import com.vms.backend.driver.dto.DriverCreateRequest;
import com.vms.backend.driver.dto.DriverFilterRequest;
import com.vms.backend.driver.dto.DriverResponse;
import com.vms.backend.driver.dto.DriverUpdateRequest;
import com.vms.backend.driver.service.DriverService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/drivers")
@RequiredArgsConstructor
@Validated
public class DriverController {

    private final DriverService driverService;

    // Create Driver
    @PostMapping
    public ResponseEntity<DriverResponse> createDriver(
            @Valid @RequestBody DriverCreateRequest request)
    {
        DriverResponse response = driverService.createDriver(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    // Get All Drivers with Search, Filter, Sorting and Pagination
    @GetMapping
    public ResponseEntity<Page<DriverResponse>> getAllDrivers(@ModelAttribute DriverFilterRequest filter)
    {
        Page<DriverResponse> response = driverService.getAllDrivers(filter);
        return ResponseEntity.ok(response);
    }

    // Get Driver By ID
    @GetMapping("/{id}")
    public ResponseEntity<DriverResponse> getDriverById(@PathVariable @Positive(message = "ID must be positive") Long id)
    {
        DriverResponse response = driverService.getDriverById(id);
        return ResponseEntity.ok(response);
    }

    // Update Driver
    @PutMapping("/{id}")
    public ResponseEntity<DriverResponse> updateDriver(@PathVariable @Positive(message = "ID must be positive") Long id,
                                                       @Valid @RequestBody DriverUpdateRequest request)
    {
        DriverResponse response = driverService.updateDriver(id, request);
        return ResponseEntity.ok(response);
    }

    // Delete Driver
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDriver(@PathVariable @Positive(message = "ID must be positive") Long id)
    {
        driverService.deleteDriver(id);
        return ResponseEntity.noContent().build();
    }

}
