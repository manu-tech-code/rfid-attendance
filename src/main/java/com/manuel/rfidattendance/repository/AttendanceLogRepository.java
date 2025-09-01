package com.manuel.rfidattendance.repository;

import com.manuel.rfidattendance.entity.AttendanceLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface AttendanceLogRepository extends JpaRepository<AttendanceLog, Long> {
    Optional<AttendanceLog> findAttendanceLogsByRfidCodeAndDateOfAttendanceEqualsAndTimeOutIsNull(String rfidCode, LocalDateTime dateOfAttendance);

    Optional<AttendanceLog> findByRfidCodeEqualsAndTimeInBetweenAndTimeOutIsNull(String rfidCode, LocalDateTime timeInAfter, LocalDateTime timeInBefore);

    Optional<AttendanceLog> findByRfidCode(String rfidCode);

    Optional<Object> findByRfidCodeAndTimeOutIsNotNull(String rfidCode);

    Optional<AttendanceLog> findByRfidCodeEqualsAndTimeOutIsNull(String rfidCode);

    Optional<Object> findByRfidCodeEqualsAndTimeOutIsNotNull(String rfidCode);
}
