package com.vms.backend.vehicle.controller;

import com.vms.backend.vehicle.dto.*;
import com.vms.backend.vehicle.repository.VehicleRepository;
import com.vms.backend.vehicle.service.VehicleService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/vehicles")
@RequiredArgsConstructor
@Validated
public class VehicleController {

    private final VehicleService vehicleService;

    @PostMapping
    public ResponseEntity<VehicleResponse> createVehicle(@Valid @RequestBody VehicleCreateRequest request)
    {
        VehicleResponse response = vehicleService.createVehicle(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    // GET ALL VEHICLES - SEARCH, FILTER, SORT, PAGINATION
    @GetMapping
    public ResponseEntity<Page<VehicleResponse>> getAllVehicles(@ModelAttribute VehicleFilterRequest filter)
    {
        Page<VehicleResponse> response = vehicleService.getAllVehicles(filter);
        return ResponseEntity.ok(response);
    }

    // GET VEHICLE BY ID
    @GetMapping("/{id}")
    public ResponseEntity<VehicleResponse> getVehicleById(@PathVariable @Positive(message = "ID must be positive") Long id)
    {
        VehicleResponse response = vehicleService.getVehicleById(id);

        return ResponseEntity.ok(response);
    }

    // UPDATE VEHICLE
    @PutMapping("/{id}")
    public ResponseEntity<VehicleResponse> updateVehicle(@PathVariable @Positive(message = "ID must be positive") Long id, @Valid @RequestBody VehicleUpdateRequest request)
    {
        VehicleResponse response = vehicleService.updateVehicle(id, request);
        return ResponseEntity.ok(response);
    }

    // UPDATE VEHICLE STATUS
    @PatchMapping("/{id}/status")
    public ResponseEntity<VehicleResponse> updateVehicleStatus(@PathVariable @Positive(message = "ID must be positive") Long id, @Valid @RequestBody VehicleStatusUpdateRequest request)
    {
        VehicleResponse response = vehicleService.updateVehicleStatus(id, request);
        return ResponseEntity.ok(response);
    }

    // DELETE VEHICLE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteVehicle(@PathVariable @Positive(message = "ID must be positive") Long id)
    {
        vehicleService.deleteVehicle(id);
        return ResponseEntity.noContent().build();
    }
}
