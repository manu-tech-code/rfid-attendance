package com.manuel.rfidattendance.repository;

import com.manuel.rfidattendance.entity.Rfid;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RfidRepository extends JpaRepository<Rfid, Long> {
    Optional<Rfid> findByCode(String code);
}
