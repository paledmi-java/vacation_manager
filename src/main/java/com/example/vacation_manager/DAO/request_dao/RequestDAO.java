package com.example.vacation_manager.DAO.request_dao;

import com.example.vacation_manager.entity.VacationRequest;

import java.util.List;

public interface RequestDAO {
    VacationRequest getRequest(int id);
    VacationRequest addOrUpdateRequest(VacationRequest vacationRequest);
    void deleteRequest(int id);
    List<VacationRequest> getAllRequests();
}
