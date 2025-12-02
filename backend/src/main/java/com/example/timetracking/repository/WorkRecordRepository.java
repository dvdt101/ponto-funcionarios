package com.example.timetracking.repository;

import com.example.timetracking.model.WorkRecord;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface WorkRecordRepository extends JpaRepository<WorkRecord, UUID> {

    @Query("SELECT w FROM WorkRecord w WHERE w.employee.id = :employeeId AND w.checkOutTime IS NULL")
    Optional<WorkRecord> findOpenRecordByEmployeeId(@Param("employeeId") UUID employeeId);

    @Query("SELECT w FROM WorkRecord w WHERE LOWER(w.employee.name) LIKE :namePattern AND w.checkInTime >= :startDate AND w.checkInTime <= :endDate")
    Page<WorkRecord> findAllByFilters(@Param("namePattern") String namePattern,
            @Param("startDate") LocalDateTime startDate, @Param("endDate") LocalDateTime endDate, Pageable pageable);
}
