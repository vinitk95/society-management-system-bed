package com.society.management.service;

import com.society.management.entity.Apartment;
import com.society.management.entity.Apartment.ApartmentStatus;
import com.society.management.entity.Apartment.ApartmentType;
import com.society.management.entity.Tower;
import com.society.management.entity.User;
import com.society.management.repository.ApartmentRepository;
import com.society.management.repository.TowerRepository;
import com.society.management.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
public class ApartmentService {
    
    @Autowired
    private ApartmentRepository apartmentRepository;
    
    @Autowired
    private TowerRepository towerRepository;
    
    @Autowired
    private UserRepository userRepository;
    
    public List<Apartment> getAllApartments() {
        return apartmentRepository.findByIsActiveTrue();
    }
    
    public Optional<Apartment> getApartmentById(Long id) {
        return apartmentRepository.findById(id);
    }
    
    public List<Apartment> getApartmentsByTower(Long towerId) {
        Tower tower = towerRepository.findById(towerId)
                .orElseThrow(() -> new RuntimeException("Tower not found with id: " + towerId));
        return apartmentRepository.findActiveApartmentsByTower(tower);
    }
    
    public List<Apartment> getApartmentsByStatus(ApartmentStatus status) {
        return apartmentRepository.findActiveApartmentsByStatus(status);
    }
    
    public List<Apartment> getApartmentsByType(ApartmentType type) {
        return apartmentRepository.findByType(type);
    }
    
    public List<Apartment> getApartmentsByOwner(Long ownerId) {
        User owner = userRepository.findById(ownerId)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + ownerId));
        return apartmentRepository.findByOwner(owner);
    }
    
    public List<Apartment> getApartmentsByTenant(Long tenantId) {
        User tenant = userRepository.findById(tenantId)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + tenantId));
        return apartmentRepository.findByTenant(tenant);
    }
    
    public Apartment createApartment(Long towerId, Integer floorNumber, String unit, 
                                   ApartmentType type, BigDecimal areaSqft, 
                                   BigDecimal monthlyRent, BigDecimal maintenanceFee) {
        Tower tower = towerRepository.findById(towerId)
                .orElseThrow(() -> new RuntimeException("Tower not found with id: " + towerId));
        
        // Check if apartment already exists
        Apartment existingApartment = apartmentRepository.findByTowerAndFloorAndUnit(towerId, floorNumber, unit);
        if (existingApartment != null) {
            throw new RuntimeException("Apartment already exists with this tower, floor, and unit combination");
        }
        
        Apartment apartment = new Apartment(tower, floorNumber, unit, type, areaSqft);
        apartment.setMonthlyRent(monthlyRent);
        apartment.setMaintenanceFee(maintenanceFee);
        apartment.setIsActive(true);
        
        return apartmentRepository.save(apartment);
    }
    
    public Apartment updateApartment(Long id, Long towerId, Integer floorNumber, String unit,
                                   ApartmentType type, BigDecimal areaSqft, ApartmentStatus status,
                                   Long ownerId, Long tenantId, BigDecimal monthlyRent, BigDecimal maintenanceFee) {
        Apartment apartment = apartmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Apartment not found with id: " + id));
        
        if (towerId != null) {
            Tower tower = towerRepository.findById(towerId)
                    .orElseThrow(() -> new RuntimeException("Tower not found with id: " + towerId));
            apartment.setTower(tower);
        }
        
        if (floorNumber != null) {
            apartment.setFloorNumber(floorNumber);
        }
        
        if (unit != null) {
            apartment.setUnit(unit);
        }
        
        if (type != null) {
            apartment.setType(type);
        }
        
        if (areaSqft != null) {
            apartment.setAreaSqft(areaSqft);
        }
        
        if (status != null) {
            apartment.setStatus(status);
        }
        
        if (ownerId != null) {
            User owner = userRepository.findById(ownerId)
                    .orElseThrow(() -> new RuntimeException("User not found with id: " + ownerId));
            apartment.setOwner(owner);
        }
        
        if (tenantId != null) {
            User tenant = userRepository.findById(tenantId)
                    .orElseThrow(() -> new RuntimeException("User not found with id: " + tenantId));
            apartment.setTenant(tenant);
        }
        
        if (monthlyRent != null) {
            apartment.setMonthlyRent(monthlyRent);
        }
        
        if (maintenanceFee != null) {
            apartment.setMaintenanceFee(maintenanceFee);
        }
        
        return apartmentRepository.save(apartment);
    }
    
    public void deleteApartment(Long id) {
        Apartment apartment = apartmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Apartment not found with id: " + id));
        
        apartment.setIsActive(false);
        apartmentRepository.save(apartment);
    }
    
    public Apartment assignOwner(Long id, Long ownerId) {
        Apartment apartment = apartmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Apartment not found with id: " + id));
        
        User owner = userRepository.findById(ownerId)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + ownerId));
        
        apartment.setOwner(owner);
        apartment.setStatus(ApartmentStatus.OCCUPIED);
        
        return apartmentRepository.save(apartment);
    }
    
    public Apartment assignTenant(Long id, Long tenantId) {
        Apartment apartment = apartmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Apartment not found with id: " + id));
        
        User tenant = userRepository.findById(tenantId)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + tenantId));
        
        apartment.setTenant(tenant);
        apartment.setStatus(ApartmentStatus.OCCUPIED);
        
        return apartmentRepository.save(apartment);
    }
}
