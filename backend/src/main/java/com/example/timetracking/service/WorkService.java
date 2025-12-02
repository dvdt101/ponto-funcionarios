package com.example.timetracking.service;

import com.example.timetracking.dto.CheckInRequest;
import com.example.timetracking.dto.CheckOutRequest;
import com.example.timetracking.dto.WorkRecordResponse;
import com.example.timetracking.model.Employee;
import com.example.timetracking.model.WorkRecord;
import com.example.timetracking.repository.EmployeeRepository;
import com.example.timetracking.repository.WorkRecordRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class WorkService {

    private final WorkRecordRepository workRecordRepository;
    private final EmployeeRepository employeeRepository;

    @Transactional
    public WorkRecordResponse checkIn(CheckInRequest request) {
        Employee employee = employeeRepository.findById(request.getEmployeeId())
                .orElseThrow(() -> new RuntimeException("Funcionário não encontrado"));

        Optional<WorkRecord> openRecord = workRecordRepository.findOpenRecordByEmployeeId(employee.getId());
        if (openRecord.isPresent()) {
            throw new RuntimeException("Funcionário já registrou entrada");
        }

        WorkRecord record = WorkRecord.builder()
                .employee(employee)
                .checkInTime(LocalDateTime.now())
                .build();

        WorkRecord savedRecord = workRecordRepository.save(record);
        return mapToResponse(savedRecord);
    }

    @Transactional
    public WorkRecordResponse checkOut(CheckOutRequest request) {
        WorkRecord record = workRecordRepository.findOpenRecordByEmployeeId(request.getEmployeeId())
                .orElseThrow(
                        () -> new RuntimeException("Nenhum registro de entrada aberto encontrado para o funcionário"));

        LocalDateTime now = LocalDateTime.now();
        record.setCheckOutTime(now);
        record.setDurationMinutes(Duration.between(record.getCheckInTime(), now).toMinutes());

        WorkRecord savedRecord = workRecordRepository.save(record);
        return mapToResponse(savedRecord);
    }

    @Transactional(readOnly = true)
    public Page<WorkRecordResponse> getRecords(String employeeName, LocalDateTime startDate, LocalDateTime endDate,
            Pageable pageable) {
        String namePattern = employeeName != null ? "%" + employeeName.toLowerCase() + "%" : "%";
        LocalDateTime start = startDate != null ? startDate : LocalDateTime.of(1900, 1, 1, 0, 0);
        LocalDateTime end = endDate != null ? endDate : LocalDateTime.of(2100, 1, 1, 0, 0);

        return workRecordRepository.findAllByFilters(namePattern, start, end, pageable)
                .map(this::mapToResponse);
    }

    @Transactional(readOnly = true)
    public WorkRecordResponse getCurrentStatus(UUID employeeId) {
        return workRecordRepository.findOpenRecordByEmployeeId(employeeId)
                .map(this::mapToResponse)
                .orElse(null);
    }

    private WorkRecordResponse mapToResponse(WorkRecord record) {
        return WorkRecordResponse.builder()
                .id(record.getId())
                .employeeName(record.getEmployee().getName())
                .checkInTime(record.getCheckInTime())
                .checkOutTime(record.getCheckOutTime())
                .durationMinutes(record.getDurationMinutes())
                .build();
    }
}
