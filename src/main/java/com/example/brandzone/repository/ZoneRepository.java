package com.example.brandzone.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.brandzone.model.Zone;

public interface ZoneRepository extends JpaRepository<Zone, Long> {
}