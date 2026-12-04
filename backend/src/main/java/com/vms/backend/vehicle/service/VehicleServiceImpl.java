package com.vms.backend.vehicle.service;

import com.vms.backend.common.exception.DuplicateResourceException;
import com.vms.backend.common.exception.ResourceNotFoundException;
import com.vms.backend.vehicle.dto.*;
import com.vms.backend.vehicle.entity.Vehicle;
import com.vms.backend.vehicle.mapper.VehicleMapper;
import com.vms.backend.vehicle.repository.VehicleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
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
                request.getVehicleNumber().trim()) )
        {
            throw new DuplicateResourceException("Vehicle number already exists: " +
                            request.getVehicleNumber());
        }

        Vehicle vehicle = vehicleMapper.toEntity(request);
        Vehicle savedVehicle = vehicleRepository.save(vehicle);

        return vehicleMapper.toResponse(savedVehicle);
    }


    @Override
    @Transactional(readOnly = true)
    public VehicleResponse getVehicleById(Long id) {

        Vehicle vehicle = findVehicleById(id);

        return vehicleMapper.toResponse(vehicle);
    }


    @Override
    @Transactional(readOnly = true)
    public Page<VehicleResponse> getAllVehicles(VehicleFilterRequest filter) {

        Sort.Direction direction;

        try {
            direction = Sort.Direction.fromString(filter.getDirection());
        } catch (IllegalArgumentException exception) {
            direction = Sort.Direction.DESC;
        }

        String sortBy = filter.getSortBy();

        if (sortBy == null || !sortBy.matches(
                "id|vehicleNumber|brand|model|manufacturingYear|createdAt|updatedAt")) {
            sortBy = "createdAt";
        }

        int page = filter.getPage() == null || filter.getPage() < 0 ?
                0 : filter.getPage();

        int size = filter.getSize() == null || filter.getSize() < 1 ?
                10 : Math.min(filter.getSize(), 100);

        Pageable pageable = PageRequest.of( page, size,
                Sort.by(direction, sortBy)
        );

        return vehicleRepository.findAll(pageable)
                .map(vehicleMapper::toResponse);
    }


    @Override
    public VehicleResponse updateVehicle(Long id, VehicleUpdateRequest request) {
        Vehicle vehicle = findVehicleById(id);

        boolean duplicateVehicleNumber = vehicleRepository.existsByVehicleNumberIgnoreCase(
                        request.getVehicleNumber().trim());

        if (duplicateVehicleNumber && !vehicle.getVehicleNumber().equalsIgnoreCase(
                        request.getVehicleNumber().trim()))
        {

            throw new DuplicateResourceException("Vehicle number already exists: "
                            + request.getVehicleNumber());
        }

        vehicleMapper.updateEntity(request, vehicle);
        Vehicle updatedVehicle = vehicleRepository.save(vehicle);

        return vehicleMapper.toResponse(updatedVehicle);
    }

    @Override
    public VehicleResponse updateVehicleStatus(Long id, VehicleStatusUpdateRequest request) {

        Vehicle vehicle = findVehicleById(id);

        vehicle.setStatus(request.getStatus());
        Vehicle updatedVehicle = vehicleRepository.save(vehicle);

        return vehicleMapper.toResponse(updatedVehicle);
    }


    @Override
    public void deleteVehicle(Long id) {
        Vehicle vehicle = findVehicleById(id);

        vehicleRepository.delete(vehicle);
    }

    private Vehicle findVehicleById(Long id) {
        return vehicleRepository.findById(id).
                orElseThrow(() ->
                        new ResourceNotFoundException("Vehicle not found with ID: " + id));
    }
}
