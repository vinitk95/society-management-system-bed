package com.society.management.service;

import com.society.management.entity.Amenity;
import com.society.management.entity.Amenity.AmenityType;
import com.society.management.repository.AmenityRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
public class AmenityService {
    
    @Autowired
    private AmenityRepository amenityRepository;
    
    public List<Amenity> getAllAmenities() {
        return amenityRepository.findByIsActiveTrue();
    }
    
    public Optional<Amenity> getAmenityById(Long id) {
        return amenityRepository.findById(id);
    }
    
    public List<Amenity> getAmenitiesByType(AmenityType type) {
        return amenityRepository.findByType(type);
    }
    
    public List<Amenity> getAmenitiesByName(String name) {
        return amenityRepository.findByNameContaining(name);
    }
    
    public Amenity createAmenity(String name, String description, AmenityType type, 
                               Integer maxCapacity, BigDecimal hourlyRate, 
                               Integer advanceBookingDays, Integer bookingDurationHours) {
        Amenity amenity = new Amenity(name, description, type, maxCapacity, hourlyRate);
        amenity.setAdvanceBookingDays(advanceBookingDays);
        amenity.setBookingDurationHours(bookingDurationHours);
        amenity.setIsActive(true);
        
        return amenityRepository.save(amenity);
    }
    
    public Amenity updateAmenity(Long id, String name, String description, AmenityType type,
                               Integer maxCapacity, BigDecimal hourlyRate,
                               Integer advanceBookingDays, Integer bookingDurationHours) {
        Amenity amenity = amenityRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Amenity not found with id: " + id));
        
        if (name != null) {
            amenity.setName(name);
        }
        
        if (description != null) {
            amenity.setDescription(description);
        }
        
        if (type != null) {
            amenity.setType(type);
        }
        
        if (maxCapacity != null) {
            amenity.setMaxCapacity(maxCapacity);
        }
        
        if (hourlyRate != null) {
            amenity.setHourlyRate(hourlyRate);
        }
        
        if (advanceBookingDays != null) {
            amenity.setAdvanceBookingDays(advanceBookingDays);
        }
        
        if (bookingDurationHours != null) {
            amenity.setBookingDurationHours(bookingDurationHours);
        }
        
        return amenityRepository.save(amenity);
    }
    
    public void deleteAmenity(Long id) {
        Amenity amenity = amenityRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Amenity not found with id: " + id));
        
        amenity.setIsActive(false);
        amenityRepository.save(amenity);
    }
}
