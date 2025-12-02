package com.example.timetracking.controller;

import com.example.timetracking.dto.CheckInRequest;
import com.example.timetracking.dto.CheckOutRequest;
import com.example.timetracking.dto.WorkRecordResponse;
import com.example.timetracking.service.WorkService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.UUID;

@RestController
@RequestMapping("/work")
@RequiredArgsConstructor
public class WorkController {

    private final WorkService workService;

    @PostMapping("/checkin")
    public ResponseEntity<WorkRecordResponse> checkIn(@Valid @RequestBody CheckInRequest request) {
        return ResponseEntity.ok(workService.checkIn(request));
    }

    @PostMapping("/checkout")
    public ResponseEntity<WorkRecordResponse> checkOut(@Valid @RequestBody CheckOutRequest request) {
        return ResponseEntity.ok(workService.checkOut(request));
    }

    @GetMapping("/list")
    public ResponseEntity<Page<WorkRecordResponse>> list(
            @RequestParam(required = false) String employeeName,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime startDate,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime endDate,
            Pageable pageable) {
        return ResponseEntity.ok(workService.getRecords(employeeName, startDate, endDate, pageable));
    }

    @GetMapping("/status/{employeeId}")
    public ResponseEntity<WorkRecordResponse> getStatus(@PathVariable UUID employeeId) {
        return ResponseEntity.ok(workService.getCurrentStatus(employeeId));
    }
}
