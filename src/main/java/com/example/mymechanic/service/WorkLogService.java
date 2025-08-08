package com.example.mymechanic.service;

import com.example.mymechanic.dto.ItemDetailDto;
import com.example.mymechanic.dto.ServiceDetailDto;
import com.example.mymechanic.dto.TotalHoursForWorkLog;
import com.example.mymechanic.dto.WorkLogDto;
import jakarta.servlet.http.HttpSession;

import java.time.LocalDate;
import java.util.List;

public interface WorkLogService {
    WorkLogDto addWorkLog(WorkLogDto workLogDto);

    String startWorkLog(Integer workLogId);

    String pauseWorkLog(Integer workLogId);

    String resumeWorkLog(Integer workLogId);

    String completeWorkLog(Integer workLogId);

     String cancelWorkLog(Integer workLogId);

    ItemDetailDto addToUsedItem(Integer workLogId, ItemDetailDto itemDetailDto);

    ServiceDetailDto addServiceToPerformedServices(Integer workLogId, ServiceDetailDto serviceDetailDto);


    List<WorkLogDto> listWorkLogsByMechanic(Integer mechanicId);

    WorkLogDto getWorkLogById(Integer workLogId);

    List<WorkLogDto> listWorkLogsByDateRange(LocalDate from, LocalDate to);

    TotalHoursForWorkLog calculateTotalHourForView(Integer workLogId);
}

