package com.society.management.service;

import com.society.management.entity.Tower;
import com.society.management.repository.TowerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TowerService {
    
    @Autowired
    private TowerRepository towerRepository;
    
    public List<Tower> getAllTowers() {
        return towerRepository.findByIsActiveTrue();
    }
    
    public Optional<Tower> getTowerById(Long id) {
        return towerRepository.findById(id);
    }
    
    public List<Tower> getTowersByName(String name) {
        return towerRepository.findByNameContaining(name);
    }
    
    public Tower createTower(String name, String description, Integer totalFloors, Integer totalUnits) {
        Tower tower = new Tower(name, description, totalFloors, totalUnits);
        tower.setIsActive(true);
        return towerRepository.save(tower);
    }
    
    public Tower updateTower(Long id, String name, String description, Integer totalFloors, Integer totalUnits) {
        Tower tower = towerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tower not found with id: " + id));
        
        if (name != null) {
            tower.setName(name);
        }
        
        if (description != null) {
            tower.setDescription(description);
        }
        
        if (totalFloors != null) {
            tower.setTotalFloors(totalFloors);
        }
        
        if (totalUnits != null) {
            tower.setTotalUnits(totalUnits);
        }
        
        return towerRepository.save(tower);
    }
    
    public void deleteTower(Long id) {
        Tower tower = towerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tower not found with id: " + id));
        
        tower.setIsActive(false);
        towerRepository.save(tower);
    }
}
