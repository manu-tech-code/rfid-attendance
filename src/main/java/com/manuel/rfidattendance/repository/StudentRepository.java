package com.manuel.rfidattendance.repository;

import com.manuel.rfidattendance.entity.Rfid;
import com.manuel.rfidattendance.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
    Optional<Student> findByEmail(String email);

    List<Student> findAllByDeletedIsNullOrDeletedIsFalse();

    List<Student> findAllByRfidIsNull();

    List<Student> findAllByRfidIdIsNotNull();
}
