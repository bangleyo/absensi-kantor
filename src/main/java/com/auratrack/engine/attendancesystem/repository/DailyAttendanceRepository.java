package com.auratrack.engine.attendancesystem.repository;

import com.auratrack.engine.attendancesystem.entity.DailyAttendance;
import com.auratrack.engine.attendancesystem.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface DailyAttendanceRepository extends JpaRepository<DailyAttendance, Long> {
    Optional<DailyAttendance> findByEmployeeAndAttendanceDate(Employee employee, LocalDate attendanceDate);
    List<DailyAttendance> findAllByAttendanceDateBetween(LocalDate startDate, LocalDate endDate);
    List<DailyAttendance> findAllByEmployee_EmployeeCodeAndAttendanceDateBetween(String employeeCode, LocalDate startDate, LocalDate endDate);
}
