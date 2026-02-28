package com.example.brandzone.service;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.brandzone.model.Zone;
import com.example.brandzone.repository.ZoneRepository;

@Service
public class ZoneService {

 @Autowired
 private ZoneRepository repo;

 public List<Zone> getAllZones() {
   return repo.findAll();
 }

 public Zone getZone(Long id) {
   return repo.findById(id).orElse(null);
 }

 public void saveZone(Zone zone) {
   zone.setUpdatedAt(java.time.LocalDateTime.now());
   repo.save(zone);
 }

 public void deleteZone(Long id) {
   repo.deleteById(id);
 }
}