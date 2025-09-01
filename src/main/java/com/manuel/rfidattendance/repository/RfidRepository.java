package com.manuel.rfidattendance.repository;

import com.manuel.rfidattendance.entity.Rfid;
import com.manuel.rfidattendance.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

@Repository
public interface RfidRepository extends JpaRepository<Rfid, Long> {
    Optional<Rfid> findByCode(String code);

    List<Rfid> findAllByStudentIsNull();
}
