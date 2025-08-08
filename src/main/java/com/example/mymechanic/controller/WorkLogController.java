package com.example.mymechanic.controller;

import com.example.mymechanic.dto.ItemDetailDto;
import com.example.mymechanic.dto.ServiceDetailDto;
import com.example.mymechanic.dto.TotalHoursForWorkLog;
import com.example.mymechanic.dto.WorkLogDto;
import com.example.mymechanic.service.WorkLogService;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@Controller
@RequiredArgsConstructor
@RequestMapping("/workLog")
public class WorkLogController {
    private final WorkLogService workLogService;

    @PostMapping("/add")
    public ResponseEntity<WorkLogDto> add(@RequestBody WorkLogDto workLogDto) {
        WorkLogDto workLogDto1 = workLogService.addWorkLog(workLogDto);
        return ResponseEntity.ok(workLogDto1);
    }

    @PutMapping("/start/{workLogId}")
    public ResponseEntity<String> startWorkLog(@PathVariable("workLogId") Integer workLogId) {
        workLogService.startWorkLog(workLogId);
        return ResponseEntity.ok().body(" Work Log Successfully started ");
    }

    @PutMapping("/pause/{workLogId}")
    public ResponseEntity<String> pauseWorkLog(@PathVariable("workLogId") Integer workLogId) {
        workLogService.pauseWorkLog(workLogId);
        return ResponseEntity.ok().body("Work Log Successfully paused");
    }

    @PutMapping("/resume/{workLogId}")
    public ResponseEntity<String> resumeWorkLog(@PathVariable("workLogId") Integer workLogId) {
        workLogService.resumeWorkLog(workLogId);
        return ResponseEntity.ok().body("Work Log Successfully resume");
    }

    @PutMapping("/complete/{workLogId}")
    public ResponseEntity<String> completeWorkLog(@PathVariable("workLogId") Integer workLogId) {
        workLogService.completeWorkLog(workLogId);
        return ResponseEntity.ok().body("Work Log Successfully complete");
    }

    @PutMapping("/cancel/{workLogId}")
    public ResponseEntity<String> cancelWorkLog(@PathVariable("workLogId") Integer workLogId) {
        workLogService.cancelWorkLog(workLogId);
        return ResponseEntity.ok().body("Work Log Successfully canceled");
    }

    @PostMapping("/addItem/{workLogId}/used-item")
    public ResponseEntity<ItemDetailDto> addUsedItem(@PathVariable("workLogId") Integer workLogId
            , @RequestBody ItemDetailDto itemDetailDto) {
        ItemDetailDto itemDetailDto1 = workLogService.addToUsedItem(workLogId, itemDetailDto);
        return ResponseEntity.ok(itemDetailDto1);
    }

    @PutMapping("/addService/{workLogId}/add-service")
    public ResponseEntity<ServiceDetailDto> addServiceToPerformedServices(@PathVariable("workLogId") Integer workLogId
            , @RequestBody ServiceDetailDto serviceDetailDto) {
        ServiceDetailDto serviceDetailDto1 = workLogService.addServiceToPerformedServices(workLogId, serviceDetailDto);
        return ResponseEntity.ok(serviceDetailDto1);
    }

    @GetMapping("/get/{workLogId}")
    public ResponseEntity<WorkLogDto> getWorkLogById(@PathVariable("workLogId") Integer workLogId) {
        WorkLogDto workLogDto = workLogService.getWorkLogById(workLogId);
        return ResponseEntity.ok(workLogDto);
    }

    @GetMapping("/getByMechanicId/{mechanicId}")
    public ResponseEntity<List<WorkLogDto>> listWorkLogsByMechanic(@PathVariable("mechanicId") Integer mechanicId) {
        List<WorkLogDto> workLogDtoList = workLogService.listWorkLogsByMechanic(mechanicId);
        return ResponseEntity.ok(workLogDtoList);
    }
    @GetMapping("/getByDateRange")
    public ResponseEntity<List<WorkLogDto>> listWorkLogsByDateRange(
            @RequestParam("from") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate from
            , @RequestParam("to") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate to) {
        List<WorkLogDto> workLogDtoList = workLogService.listWorkLogsByDateRange(from, to);
        return ResponseEntity.ok(workLogDtoList);
    }
    @GetMapping("/getTotalHours/{workLogId}")
    public ResponseEntity<TotalHoursForWorkLog> getTotalHours(@PathVariable("workLogId") Integer workLogId) {
        TotalHoursForWorkLog totalHoursForWorKLog = workLogService.calculateTotalHourForView(workLogId);
        return ResponseEntity.ok(totalHoursForWorKLog);

    }




}
