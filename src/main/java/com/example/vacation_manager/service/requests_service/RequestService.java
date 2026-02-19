package com.example.vacation_manager.service.requests_service;

import com.example.vacation_manager.entity.VacationRequest;

import java.util.List;

public interface RequestService {
    VacationRequest getRequest(int id);
    VacationRequest addOrUpdateRequest(VacationRequest vacationRequest);
    void deleteRequest(int id);
    List<VacationRequest> getAllRequests();
}
