package com.society.management.repository;

import com.society.management.entity.Tower;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TowerRepository extends JpaRepository<Tower, Long> {
    
    List<Tower> findByIsActiveTrue();
    
    @Query("SELECT t FROM Tower t WHERE t.name LIKE %:name% AND t.isActive = true")
    List<Tower> findByNameContaining(@Param("name") String name);
    
    @Query("SELECT COUNT(t) FROM Tower t WHERE t.isActive = true")
    Long countActiveTowers();
}
