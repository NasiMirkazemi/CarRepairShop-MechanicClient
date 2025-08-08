package com.example.mymechanic.service.impl;

import com.example.mymechanic.dto.ItemDetailDto;
import com.example.mymechanic.dto.ServiceDetailDto;
import com.example.mymechanic.dto.TotalHoursForWorkLog;
import com.example.mymechanic.dto.WorkLogDto;
import com.example.mymechanic.service.RedisService;
import com.example.mymechanic.service.WorkLogService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDate;
import java.util.List;


@Service
@RequiredArgsConstructor
public class WorkLogServiceImpl implements WorkLogService {
    @Qualifier("authenticatedRestTemplate")
    private final RestTemplate authenticatedRestTemplate;
    private final RedisService tokenService;
    @Value("${core.add-work-log.url}")
    private String addWorkLogUrl;
    @Value("${core.start-work-log.url}")
    private String startWorkLogUrl;
    @Value("${core.pause-work-log.url}")
    private String pauseWorkLogUrl;
    @Value("${core.resume-work-log.url}")
    private String resumeWorkLogUrl;
    @Value("${core.complete-work-log.url}")
    private String completeWorkLogUrl;
    @Value("${core.cancel-work-log.url}")
    private String cancelWorkLogUrl;
    @Value("${core.add-to-used-item.url}")
    private String addToUsedItemUrl;
    @Value("${core.add-to-performed-services.url}")
    private String addToPerformedServicesUrl;
    @Value("&{core.calculate-total-hour.url}")
    private String calculateTotalHourUrl;
    @Value("${core.List-work-log-by-mechanicId.url}")
    private String listWorkLogsByMechanicUrl;
    @Value("${core.get-work-log-by-id.url}")
    private String getWorkLogById;
    @Value("${core.list-work-logs-by-dateRang.url}")
    private String listWorkLogsByDateRange;


    public WorkLogDto addWorkLog(WorkLogDto workLogDto) {
        ResponseEntity<WorkLogDto> response = authenticatedRestTemplate.postForEntity(
                addWorkLogUrl,
                workLogDto,
                WorkLogDto.class);
        return response.getBody();

    }

    @Override
    public String startWorkLog(Integer workLogId) {
        String url = startWorkLogUrl + "/" + workLogId;
        ResponseEntity<String> response = authenticatedRestTemplate.exchange(
                url, HttpMethod.PUT, null, String.class);
        return response.getBody();
    }

    @Override
    public String pauseWorkLog(Integer workLogId) {
        String url = pauseWorkLogUrl + "/" + workLogId;
        ResponseEntity<String> response = authenticatedRestTemplate.exchange(
                url, HttpMethod.PUT, null, String.class);
        return response.getBody();
    }

    @Override
    public String resumeWorkLog(Integer workLogId) {
        String url = resumeWorkLogUrl + "/" + workLogId;
        ResponseEntity<String> response = authenticatedRestTemplate.exchange(
                url, HttpMethod.PUT, null, String.class);
        return response.getBody();

    }

    @Override
    public String completeWorkLog(Integer workLogId) {
        String url = completeWorkLogUrl + "/" + workLogId;
        ResponseEntity<String> response = authenticatedRestTemplate.exchange(
                url, HttpMethod.PUT, null, String.class);
        return response.getBody();

    }

    @Override
    public String cancelWorkLog(Integer workLogId) {
        String url = cancelWorkLogUrl + "/" + workLogId;
        ResponseEntity<String> response = authenticatedRestTemplate.exchange(
                url, HttpMethod.PUT, null, String.class);
        return response.getBody();

    }

    @Override
    public ItemDetailDto addToUsedItem(Integer workLogId, ItemDetailDto itemDetailDto) {
        String url = addToUsedItemUrl + "/" + workLogId+"/used-item";
        ResponseEntity<ItemDetailDto> response = authenticatedRestTemplate.postForEntity(
                url, itemDetailDto, ItemDetailDto.class);
        return response.getBody();

    }

    @Override
    public ServiceDetailDto addServiceToPerformedServices(Integer workLogId, ServiceDetailDto serviceDetailDto) {
        String url = addToPerformedServicesUrl + "/" + workLogId;
        ResponseEntity<ServiceDetailDto> response = authenticatedRestTemplate.postForEntity(
                url, serviceDetailDto, ServiceDetailDto.class);
        return response.getBody();

    }


    @Override
    public List<WorkLogDto> listWorkLogsByMechanic(Integer mechanicId) {
        String url = listWorkLogsByMechanicUrl + "/" + mechanicId;
        ResponseEntity<List<WorkLogDto>> response = authenticatedRestTemplate.exchange(
                url, HttpMethod.GET, null, new ParameterizedTypeReference<List<WorkLogDto>>() {
                });
        return response.getBody();

    }

    @Override
    public WorkLogDto getWorkLogById(Integer workLogId) {
        String url = getWorkLogById + "/" + workLogId;
        ResponseEntity<WorkLogDto> response = authenticatedRestTemplate.getForEntity(
                url, WorkLogDto.class);
        return response.getBody();
    }

    @Override
    public List<WorkLogDto> listWorkLogsByDateRange(LocalDate from, LocalDate to) {
        String url = listWorkLogsByDateRange + "?from=" + from.toString() + "&to" + to.toString();
        ResponseEntity<List<WorkLogDto>> response = authenticatedRestTemplate.exchange(
                url, HttpMethod.GET, null
                , new ParameterizedTypeReference<List<WorkLogDto>>() {
                }
        );
        return response.getBody();
    }

    @Override
    public TotalHoursForWorkLog calculateTotalHourForView(Integer workLogId) {
        String url = calculateTotalHourUrl + "/" + workLogId;
        ResponseEntity<TotalHoursForWorkLog> response = authenticatedRestTemplate.exchange(
                url, HttpMethod.GET, null, TotalHoursForWorkLog.class);
        return response.getBody();
    }
}
