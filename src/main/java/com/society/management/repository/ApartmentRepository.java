package com.society.management.repository;

import com.society.management.entity.Apartment;
import com.society.management.entity.Apartment.ApartmentStatus;
import com.society.management.entity.Apartment.ApartmentType;
import com.society.management.entity.Tower;
import com.society.management.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ApartmentRepository extends JpaRepository<Apartment, Long> {
    
    List<Apartment> findByTower(Tower tower);
    
    List<Apartment> findByStatus(ApartmentStatus status);
    
    List<Apartment> findByType(ApartmentType type);
    
    List<Apartment> findByOwner(User owner);
    
    List<Apartment> findByTenant(User tenant);
    
    List<Apartment> findByIsActiveTrue();
    
    @Query("SELECT a FROM Apartment a WHERE a.tower = :tower AND a.isActive = true")
    List<Apartment> findActiveApartmentsByTower(@Param("tower") Tower tower);
    
    @Query("SELECT a FROM Apartment a WHERE a.status = :status AND a.isActive = true")
    List<Apartment> findActiveApartmentsByStatus(@Param("status") ApartmentStatus status);
    
    @Query("SELECT COUNT(a) FROM Apartment a WHERE a.isActive = true")
    Long countActiveApartments();
    
    @Query("SELECT COUNT(a) FROM Apartment a WHERE a.status = :status AND a.isActive = true")
    Long countApartmentsByStatus(@Param("status") ApartmentStatus status);
    
    @Query("SELECT a FROM Apartment a WHERE a.tower.id = :towerId AND a.floorNumber = :floorNumber AND a.unit = :unit")
    Apartment findByTowerAndFloorAndUnit(@Param("towerId") Long towerId, @Param("floorNumber") Integer floorNumber, @Param("unit") String unit);
}
