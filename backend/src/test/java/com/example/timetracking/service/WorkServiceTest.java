package com.example.timetracking.service;

import com.example.timetracking.dto.CheckInRequest;
import com.example.timetracking.dto.CheckOutRequest;
import com.example.timetracking.dto.WorkRecordResponse;
import com.example.timetracking.model.Employee;
import com.example.timetracking.model.WorkRecord;
import com.example.timetracking.repository.EmployeeRepository;
import com.example.timetracking.repository.WorkRecordRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class WorkServiceTest {

    @Mock
    private WorkRecordRepository workRecordRepository;

    @Mock
    private EmployeeRepository employeeRepository;

    @InjectMocks
    private WorkService workService;

    private Employee employee;
    private UUID employeeId;

    @BeforeEach
    void setUp() {
        employeeId = UUID.randomUUID();
        employee = Employee.builder()
                .id(employeeId)
                .name("Test Employee")
                .email("test@example.com")
                .build();
    }

    @Test
    void checkIn_ShouldCreateRecord_WhenNoOpenRecordExists() {
        CheckInRequest request = new CheckInRequest();
        request.setEmployeeId(employeeId);

        when(employeeRepository.findById(employeeId)).thenReturn(Optional.of(employee));
        when(workRecordRepository.findOpenRecordByEmployeeId(employeeId)).thenReturn(Optional.empty());
        when(workRecordRepository.save(any(WorkRecord.class))).thenAnswer(invocation -> {
            WorkRecord record = invocation.getArgument(0);
            record.setId(UUID.randomUUID());
            return record;
        });

        WorkRecordResponse response = workService.checkIn(request);

        assertNotNull(response);
        assertEquals(employee.getName(), response.getEmployeeName());
        assertNotNull(response.getCheckInTime());
        assertNull(response.getCheckOutTime());
        verify(workRecordRepository).save(any(WorkRecord.class));
    }

    @Test
    void checkIn_ShouldThrowException_WhenOpenRecordExists() {
        CheckInRequest request = new CheckInRequest();
        request.setEmployeeId(employeeId);

        when(employeeRepository.findById(employeeId)).thenReturn(Optional.of(employee));
        when(workRecordRepository.findOpenRecordByEmployeeId(employeeId)).thenReturn(Optional.of(new WorkRecord()));

        assertThrows(RuntimeException.class, () -> workService.checkIn(request));
        verify(workRecordRepository, never()).save(any(WorkRecord.class));
    }

    @Test
    void checkOut_ShouldUpdateRecord_WhenOpenRecordExists() {
        CheckOutRequest request = new CheckOutRequest();
        request.setEmployeeId(employeeId);

        LocalDateTime checkInTime = LocalDateTime.now().minusHours(2);
        WorkRecord openRecord = WorkRecord.builder()
                .id(UUID.randomUUID())
                .employee(employee)
                .checkInTime(checkInTime)
                .build();

        when(workRecordRepository.findOpenRecordByEmployeeId(employeeId)).thenReturn(Optional.of(openRecord));
        when(workRecordRepository.save(any(WorkRecord.class))).thenAnswer(invocation -> invocation.getArgument(0));

        WorkRecordResponse response = workService.checkOut(request);

        assertNotNull(response);
        assertNotNull(response.getCheckOutTime());
        assertEquals(120, response.getDurationMinutes(), 1); // Allow small delta
        verify(workRecordRepository).save(any(WorkRecord.class));
    }

    @Test
    void checkOut_ShouldThrowException_WhenNoOpenRecordExists() {
        CheckOutRequest request = new CheckOutRequest();
        request.setEmployeeId(employeeId);

        when(workRecordRepository.findOpenRecordByEmployeeId(employeeId)).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class, () -> workService.checkOut(request));
        verify(workRecordRepository, never()).save(any(WorkRecord.class));
    }
}
