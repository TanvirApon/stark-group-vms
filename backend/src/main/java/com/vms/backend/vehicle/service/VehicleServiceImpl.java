package com.vms.backend.vehicle.service;

import com.vms.backend.common.exception.DuplicateResourceException;
import com.vms.backend.vehicle.dto.*;
import com.vms.backend.vehicle.entity.Vehicle;
import com.vms.backend.vehicle.mapper.VehicleMapper;
import com.vms.backend.vehicle.repository.VehicleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class VehicleServiceImpl implements VehicleService {

    private final VehicleRepository vehicleRepository;
    private final VehicleMapper vehicleMapper;


    @Override
    public VehicleResponse createVehicle(VehicleCreateRequest request) {

        if(vehicleRepository.existsByVehicleNumberIgnoreCase(
                request.getVehicleNumber().trim())) {

            throw new DuplicateResourceException
                    ("Vehicle number already exists: " +
                            request.getVehicleNumber());
        }

        Vehicle vehicle = vehicleMapper.toEntity(request);
        Vehicle savedVehicle = vehicleRepository.save(vehicle);

        return vehicleMapper.toResponse(savedVehicle);
    }


    @Override
    public VehicleResponse getVehicleById(String id) {
        return null;
    }


    @Override
    public Page<VehicleResponse> getAllVehicles(VehicleFilterRequest filter) {
        return null;
    }


    @Override
    public VehicleResponse updateVehicle(Long id, VehicleUpdateRequest request) {
        return null;
    }


    @Override
    public VehicleResponse updateVehicleStatus(Long id, VehicleStatusUpdateRequest request) {
        return null;
    }


    @Override
    public void deleteVehicle(Long id) {

    }
}
