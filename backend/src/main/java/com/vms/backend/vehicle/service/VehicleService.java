package com.vms.backend.vehicle.service;

import com.vms.backend.vehicle.dto.*;
import org.springframework.data.domain.Page;

public interface VehicleService {

    VehicleResponse createVehicle(VehicleCreateRequest request);

    VehicleResponse getVehicleById(String id);

    Page<VehicleResponse> getAllVehicles(VehicleFilterRequest filter);

    VehicleResponse updateVehicle(Long id, VehicleUpdateRequest request);

    VehicleResponse updateVehicleStatus(Long id, VehicleStatusUpdateRequest request);

    void deleteVehicle(Long id);
}
