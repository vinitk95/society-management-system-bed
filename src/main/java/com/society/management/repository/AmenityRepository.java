package com.society.management.repository;

import com.society.management.entity.Amenity;
import com.society.management.entity.Amenity.AmenityType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AmenityRepository extends JpaRepository<Amenity, Long> {
    
    List<Amenity> findByType(AmenityType type);
    
    List<Amenity> findByIsActiveTrue();
    
    @Query("SELECT a FROM Amenity a WHERE a.name LIKE %:name% AND a.isActive = true")
    List<Amenity> findByNameContaining(@Param("name") String name);
    
    @Query("SELECT COUNT(a) FROM Amenity a WHERE a.isActive = true")
    Long countActiveAmenities();
}
